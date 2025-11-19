package com.shaanssoft.ApplicationManagement.Entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.bind.annotation.Mapping;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@Entity
public class Applicant {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;
    private String email;
    private String phone;
    private Integer status;

    @OneToOne(cascade = CascadeType.ALL, mappedBy = "applicant")
    private Resume resume;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "applicant")
    private List<Application> applications = new ArrayList<>();

    @ManyToMany
    @JoinTable(
            name = "applicants_jobs",
            joinColumns = @JoinColumn(name = "applicant_id"),
            inverseJoinColumns = @JoinColumn(name = "job_id")
    )
    private List<Job> jobs = new ArrayList<>();

}
