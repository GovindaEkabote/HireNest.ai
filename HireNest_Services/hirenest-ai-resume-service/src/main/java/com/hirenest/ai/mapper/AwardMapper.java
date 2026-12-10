package com.hirenest.ai.mapper;


import com.hirenest.ai.dto.request.AwardRequest;
import com.hirenest.ai.dto.response.AwardResponse;
import com.hirenest.ai.model.Award;
import com.hirenest.ai.model.Resume;
import com.hirenest.ai.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class AwardMapper {

    private final ResumeService resumeService;

    public Award toEntity(Long resumeId, AwardRequest request){
        Resume resume = resumeService.getResumeEntity(resumeId);

        if (request == null){
            return null;
        }

        return Award.builder()
                .resume(resume)
                .title(request.getTitle())
                .issuer(request.getIssuer())
                .awardDate(request.getAwardDate())
                .description(request.getDescription())
                .displayOrder(request.getDisplayOrder() != null ? request.getDisplayOrder() : 0)
                .build();
    }

    public AwardResponse toResponse(Award award){
        if (award == null){
            return null;
        }
        return AwardResponse.builder()
                .id(award.getId())
                .title(award.getTitle())
                .issuer(award.getIssuer())
                .awardDate(award.getAwardDate())
                .description(award.getDescription())
                .displayOrder(award.getDisplayOrder())
                .build();
    }

    public Award toUpdate(Award award, AwardRequest request){
        if (request.getTitle() != null){
            award.setTitle(request.getTitle());
        }
        if (request.getIssuer() != null){
            award.setIssuer(request.getIssuer());
        }

        if (request.getIssuer() != null){
            award.setIssuer(request.getIssuer());
        }
        if (request.getAwardDate() != null){
            award.setAwardDate(request.getAwardDate());
        }

        if (request.getDescription() != null){
            award.setDescription(request.getDescription());
        }
        if (request.getDisplayOrder() != null){
            award.setDisplayOrder(request.getDisplayOrder());
        }

        return award;
    }

}
