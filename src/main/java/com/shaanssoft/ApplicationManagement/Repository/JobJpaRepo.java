package com.shaanssoft.ApplicationManagement.Repository;

import com.shaanssoft.ApplicationManagement.Entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobJpaRepo extends JpaRepository<Job, Long> {
}
