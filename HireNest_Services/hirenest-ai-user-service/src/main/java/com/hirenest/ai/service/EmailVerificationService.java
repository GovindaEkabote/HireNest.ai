package com.hirenest.ai.service;

import com.hirenest.ai.dto.request.EmailChangeRequest;
import com.hirenest.ai.dto.request.VerifyEmailOtpRequest;
import org.apache.coyote.BadRequestException;

public interface EmailVerificationService {

    void sendEmailChangeOtp(String currentEmail, EmailChangeRequest request) throws BadRequestException;

    void varifyEmailChangeOtp(String currentEmail, VerifyEmailOtpRequest request) throws BadRequestException;

    void sendTestOtp(String email);
}
