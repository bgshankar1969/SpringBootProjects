package com.shaanssoft.ApplicationManagement.Controller;

import com.shaanssoft.ApplicationManagement.Entity.Applicant;
import com.shaanssoft.ApplicationManagement.Service.ApplicantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.web.config.EnableSpringDataWebSupport;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.data.web.config.EnableSpringDataWebSupport.PageSerializationMode.VIA_DTO;

@RestController
@RequestMapping("/applicant/v1")
@EnableSpringDataWebSupport(pageSerializationMode = VIA_DTO)
public class ApplicantController {
    @Autowired
    private ApplicantService applicantService;

    @GetMapping("/getApplicants")
    public ResponseEntity<List<Applicant>> getList() {
        return ResponseEntity.ok(applicantService.getApplicants());
    }

    @GetMapping("/getApplicantsByStatus")
    public ResponseEntity<List<Applicant>> getListByStatus(@RequestParam int status) {
        return ResponseEntity.ok(applicantService.getApplicantsByStatus(status));
    }


    @GetMapping("/getApplicantsPageWise")
    public ResponseEntity<Iterable<Applicant>> getListPageWise(@RequestParam int page, @RequestParam int pageSize) {
        return ResponseEntity.ok(applicantService.getApplicantsPageWise(page, pageSize));
    }


    @PostMapping("/addApplicant")
    public ResponseEntity<Applicant> addApplicant(@RequestBody Applicant applicant) {
        Applicant added = applicantService.addApplicant(applicant);
        return ResponseEntity.ok(added);
    }

    @PostMapping("/{applicantId}/applyForJob/{jobId}")
    public ResponseEntity<Applicant> applyForJob(@PathVariable long applicantId, @PathVariable long jobId) {
        return ResponseEntity.ok(applicantService.applyForJob(applicantId, jobId));
    }
}
