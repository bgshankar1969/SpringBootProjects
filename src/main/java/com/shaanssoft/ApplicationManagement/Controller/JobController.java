package com.shaanssoft.ApplicationManagement.Controller;

import com.shaanssoft.ApplicationManagement.Entity.Job;
import com.shaanssoft.ApplicationManagement.Service.JobService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/applicant/v1")
public class JobController {
    private final JobService jobService;

    JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @PostMapping("/addJob")
    public ResponseEntity<Job> addJob(@RequestBody Job job) {
        return ResponseEntity.ok(jobService.addJob(job));
    }
}
