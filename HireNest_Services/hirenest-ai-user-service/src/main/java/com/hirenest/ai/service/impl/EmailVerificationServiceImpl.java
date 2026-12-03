package com.hirenest.ai.service.impl;

import com.hirenest.ai.dto.request.EmailChangeRequest;
import com.hirenest.ai.dto.request.VerifyEmailOtpRequest;
import com.hirenest.ai.model.EmailChangeVerification;
import com.hirenest.ai.model.User;
import com.hirenest.ai.repository.EmailChangeVerificationRepository;
import com.hirenest.ai.repository.UserRepository;
import com.hirenest.ai.service.EmailVerificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Locale;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailVerificationServiceImpl implements EmailVerificationService {

    private final UserRepository userRepository;
    private final EmailChangeVerificationRepository emailChangeVerificationRepository;
    private final JavaMailSender javaMailSender;
    private final PasswordEncoder passwordEncoder;
    private final SecureRandom secureRandom = new SecureRandom();

    @Override
    public void sendEmailChangeOtp(String currentEmail, EmailChangeRequest request) throws BadRequestException {
        if (currentEmail == null || currentEmail.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "User is not authenticated"
            );
        }

        User user = userRepository.findByEmail(currentEmail);

        if (user == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User not found: " + currentEmail
            );
        }

        String newEmail = request.getNewEmail()
                .trim()
                .toLowerCase(Locale.ROOT);
        if (newEmail.equalsIgnoreCase(user.getEmail())){
            throw new BadRequestException("Email is already registered");
        }

        if (userRepository.existsByEmail(newEmail)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Email is already registered"
            );
        }

        EmailChangeVerification verification =
                emailChangeVerificationRepository.findByUserId(user.getId())
                        .orElseGet(EmailChangeVerification::new);
        if (verification.getLastSentAt() != null &&
                verification.getLastSentAt().plusSeconds(60).isAfter(LocalDateTime.now())
        ){
            throw new BadRequestException("Please wait 60 seconds before requesting another OTP");
        }

        String otp = String.format(
                "%06d",
                secureRandom.nextInt(1_000_000)
        );
        verification.setUser(user);
        verification.setNewEmail(newEmail);
        verification.setOtpHash(
                passwordEncoder.encode(otp)
        );
        verification.setExpiryTime(LocalDateTime.now().plusMinutes(5));
        verification.setAttempts(0);
        verification.setLastSentAt(LocalDateTime.now());
        emailChangeVerificationRepository.save(verification);

        // Send OTP email
        try {
            sendOtpEmail(newEmail, otp);

        } catch (Exception e) {

            log.error("Failed to send OTP email to: {}", newEmail, e);
            emailChangeVerificationRepository.delete(verification);
            throw new BadRequestException(
                    "Unable to send OTP email. Please try again");
        }
    }

    @Override
    @Transactional(noRollbackFor = BadRequestException.class)
    public void varifyEmailChangeOtp(String currentEmail, VerifyEmailOtpRequest request) throws BadRequestException {
        User user = userRepository.findByEmail(currentEmail);

        EmailChangeVerification verification =
                emailChangeVerificationRepository.findByUserId(
                        user.getId()
                ).orElseThrow(
                        () -> new BadRequestException(
                                "No pending email verification found")
                );

        if (!verification.getExpiryTime().isAfter(LocalDateTime.now())){
            emailChangeVerificationRepository.delete(verification);
            throw new BadRequestException("OTP has Expired");
        }
        // Check maximum attempts
        if (verification.getAttempts() >= 5) {

            emailChangeVerificationRepository.delete(verification);

            throw new BadRequestException(
                    "Maximum OTP attempts exceeded. Request a new OTP");
        }
        verification.setAttempts(
                verification.getAttempts() + 1
        );
        if (!passwordEncoder.matches(
                request.getOtp(),
                verification.getOtpHash()
        )){
            emailChangeVerificationRepository.save(verification);
            throw new BadRequestException("Invalid OTP");
        }

        String newEmail = verification.getNewEmail();
        if (userRepository.existsByEmail(newEmail)){
            emailChangeVerificationRepository.delete(verification);
            throw new BadRequestException(
                    "This email is already registered");
        }
        user.setEmail(newEmail);
        userRepository.save(user);
        emailChangeVerificationRepository.delete(verification);
    }

    @Override
    public void sendTestOtp(String email) {
        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(email);
        message.setSubject("HireNest SMTP Test");
        message.setText("Your email configuration is working!");

        javaMailSender.send(message);
    }


    private void sendOtpEmail(String newEmail, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(newEmail);
        message.setSubject("Email Change Verification");
        message.setText(
                "HireNest.ai,\n\n" +
                "We received a request to change your email address.\n\n" +
                "Your verification OTP is: " + otp + "\n\n" +
                "This OTP is valid for 5 minutes.\n\n" +
                "Please do not share this OTP with anyone.\n\n" +
                "If you did not request this change, please ignore this email."
        );
        javaMailSender.send(message);
    }
}
