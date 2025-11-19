package com.shaanssoft.ApplicationManagement.Controller;

import com.shaanssoft.ApplicationManagement.Entity.Application;
import com.shaanssoft.ApplicationManagement.Service.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/applicant/v1")
public class ApplicationController {
    private final ApplicationService applicationService;

    @Autowired
    ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @PostMapping("/{applicantId}/addApplication")
    public ResponseEntity<Application> addApplication(@PathVariable long applicantId, @RequestBody Application application) {
        return ResponseEntity.ok(applicationService.addApplication(applicantId, application));
    }
}
