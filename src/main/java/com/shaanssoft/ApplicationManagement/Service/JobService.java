package com.shaanssoft.ApplicationManagement.Service;

import com.shaanssoft.ApplicationManagement.Entity.Job;
import com.shaanssoft.ApplicationManagement.Repository.ApplicantRepo;
import com.shaanssoft.ApplicationManagement.Repository.JobJpaRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class JobService {
    private final ApplicantRepo applicantRepo;
    private final JobJpaRepo jobJpaRepo;

    @Autowired
    JobService(ApplicantRepo applicantRepo, JobJpaRepo jobJpaRepo) {
        this.applicantRepo = applicantRepo;
        this.jobJpaRepo = jobJpaRepo;
    }

    public Job addJob(Job job) {
        return jobJpaRepo.save(job);
    }

}
