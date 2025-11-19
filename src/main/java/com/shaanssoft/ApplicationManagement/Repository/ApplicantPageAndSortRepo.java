package com.shaanssoft.ApplicationManagement.Repository;

import com.shaanssoft.ApplicationManagement.Entity.Applicant;
import org.springframework.data.repository.ListPagingAndSortingRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface ApplicantPageAndSortRepo  extends ListPagingAndSortingRepository<Applicant, Long> {
}
