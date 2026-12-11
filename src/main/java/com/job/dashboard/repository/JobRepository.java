package com.job.dashboard.repository;

import com.job.dashboard.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JobRepository extends JpaRepository<Job,Long> {

    Optional<Job> findByPublicToken(String publicToken);

}
