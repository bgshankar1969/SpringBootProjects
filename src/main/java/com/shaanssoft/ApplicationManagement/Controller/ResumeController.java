package com.shaanssoft.ApplicationManagement.Controller;

import com.shaanssoft.ApplicationManagement.Entity.Resume;
import com.shaanssoft.ApplicationManagement.Service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/applicant/v1")
public class ResumeController {
    private final ResumeService resumeService;

    @Autowired
    ResumeController(ResumeService resumeService){
        this.resumeService = resumeService;
    }

    @PostMapping("/{applicantId}/addResume")
    public ResponseEntity<Resume> addResume(@PathVariable long applicantId, @RequestBody Resume resume) {
        return ResponseEntity.ok(resumeService.addResume(applicantId, resume));
    }
}
