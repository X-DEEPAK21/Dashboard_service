package com.job.dashboard.repository;

import com.job.dashboard.model.Recruiter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RecruiterRepository extends JpaRepository<Recruiter,Long> {

    public boolean existsByEmail(String email);



    Optional<Recruiter> findByEmail(String email);

    Optional<Recruiter> findById(Long id);

}
