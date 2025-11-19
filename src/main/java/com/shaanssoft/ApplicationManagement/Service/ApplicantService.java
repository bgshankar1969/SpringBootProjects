package com.shaanssoft.ApplicationManagement.Service;

import com.shaanssoft.ApplicationManagement.Entity.Applicant;
import com.shaanssoft.ApplicationManagement.Entity.Application;
import com.shaanssoft.ApplicationManagement.Entity.Job;
import com.shaanssoft.ApplicationManagement.Entity.Resume;
import com.shaanssoft.ApplicationManagement.Repository.ApplicantJpaRepo;
import com.shaanssoft.ApplicationManagement.Repository.ApplicantPageAndSortRepo;
import com.shaanssoft.ApplicationManagement.Repository.ApplicantRepo;
import com.shaanssoft.ApplicationManagement.Repository.JobJpaRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ApplicantService {
    ApplicantRepo applicantRepo;
    ApplicantPageAndSortRepo applicantPageAndSortRepo;
    ApplicantJpaRepo applicantJpaRepo;

    @Autowired
    JobJpaRepo jobJpaRepo;

    @Autowired
    ApplicantService(ApplicantRepo applicantRepo, ApplicantPageAndSortRepo applicantPageAndSortRepo, ApplicantJpaRepo applicantJpaRepo){
        this.applicantRepo = applicantRepo;
        this.applicantPageAndSortRepo = applicantPageAndSortRepo;
        this.applicantJpaRepo = applicantJpaRepo;
    }

    public List<Applicant> getApplicants() {
        return applicantRepo.findAll();
    }

    public List<Applicant> getApplicantsByStatus(int status) {
        return applicantJpaRepo.findByStatus(status);
    }


    public Iterable<Applicant> getApplicantsPageWise(int page, int pageSize) {
        Iterable<Applicant> itrApplicants = applicantPageAndSortRepo.findAll(PageRequest.of(page, pageSize));
        return itrApplicants;
    }


    public Applicant addApplicant(Applicant applicant) {
        Resume resume = applicant.getResume();
        if (resume != null) resume.setApplicant(applicant);

        List<Application> applications = applicant.getApplications();
        if (applications != null) {
            for (Application application: applications) {
                application.setApplicant(applicant);
            }
        }


        return applicantRepo.save(applicant);
    }

    public Applicant applyForJob(long applicantId, long jobId) {
        Optional<Applicant> applicant = applicantJpaRepo.findById(applicantId);
        Optional<Job> job = jobJpaRepo.findById(jobId);
        if(applicant.isPresent() && job.isPresent()) {
            applicant.get().getJobs().add(job.get());
            applicantJpaRepo.save(applicant.get());
            return applicant.get();
        } else {
            throw new RuntimeException("Invalid Arguments");
        }
    }
}
