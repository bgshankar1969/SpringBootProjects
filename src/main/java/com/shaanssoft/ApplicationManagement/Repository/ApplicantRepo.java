package com.shaanssoft.ApplicationManagement.Repository;

import com.shaanssoft.ApplicationManagement.Entity.Applicant;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApplicantRepo extends ListCrudRepository<Applicant, Long> {

}
