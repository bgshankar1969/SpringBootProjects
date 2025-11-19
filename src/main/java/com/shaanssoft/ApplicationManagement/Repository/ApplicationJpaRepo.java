package com.shaanssoft.ApplicationManagement.Repository;

import com.shaanssoft.ApplicationManagement.Entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApplicationJpaRepo extends JpaRepository<Application, Long> {
}
