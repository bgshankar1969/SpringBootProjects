package com.shaanssoft.ApplicationManagement.Repository;

import com.shaanssoft.ApplicationManagement.Entity.Applicant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicantJpaRepo extends JpaRepository<Applicant, Long> {
    public List<Applicant> findByStatus(int status);
}
