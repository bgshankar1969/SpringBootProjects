package com.shaanssoft.ApplicationManagement.Service;

import com.shaanssoft.ApplicationManagement.Entity.Applicant;
import com.shaanssoft.ApplicationManagement.Entity.Application;
import com.shaanssoft.ApplicationManagement.Repository.ApplicantJpaRepo;
import com.shaanssoft.ApplicationManagement.Repository.ApplicantRepo;
import com.shaanssoft.ApplicationManagement.Repository.ApplicationJpaRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ApplicationService {

    private final ApplicantJpaRepo applicantJpaRepo;
    private final ApplicationJpaRepo applicationJpaRepo;

    @Autowired
    ApplicationService(ApplicantJpaRepo applicantJpaRepo, ApplicationJpaRepo applicationJpaRepo) {
        this.applicantJpaRepo = applicantJpaRepo;
        this.applicationJpaRepo = applicationJpaRepo;
    }

    public Application addApplication(Long applicantId, Application application) {
        Optional<Applicant> applicant = applicantJpaRepo.findById(applicantId);
        if (applicant.isPresent()) {
            application.setApplicant(applicant.get());
            return applicationJpaRepo.save(application);
        } else {
            throw new RuntimeException("Applicant Not Fount");
        }
    }
}
