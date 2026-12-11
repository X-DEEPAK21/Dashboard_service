package com.job.dashboard.repository;

import com.job.dashboard.model.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApplicationRepository extends JpaRepository<Application,Long> {

    boolean existsByJob_IdAndApplicantEmail(Long jobId, String applicantEmail);
}
