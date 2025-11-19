package com.shaanssoft.ApplicationManagement.Service;

import com.shaanssoft.ApplicationManagement.Entity.Applicant;
import com.shaanssoft.ApplicationManagement.Entity.Resume;
import com.shaanssoft.ApplicationManagement.Repository.ApplicantJpaRepo;
import com.shaanssoft.ApplicationManagement.Repository.ResumeJpaRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ResumeService {
    private final ResumeJpaRepo resumeJpaRepo;
    private final ApplicantJpaRepo applicantJpaRepo;

    @Autowired
    ResumeService(ResumeJpaRepo resumeJpaRepo, ApplicantJpaRepo applicantJpaRepo) {
        this.resumeJpaRepo = resumeJpaRepo;
        this.applicantJpaRepo = applicantJpaRepo;
    }

    public Resume addResume(Long applicantId, Resume resume){
        Optional<Applicant> applicant = applicantJpaRepo.findById(applicantId);
        if (applicant.isPresent()) {
            resume.setApplicant(applicant.get());
            return resumeJpaRepo.save(resume);
        } else {
            throw new RuntimeException("Applicant Not Found");
        }
    }

}
