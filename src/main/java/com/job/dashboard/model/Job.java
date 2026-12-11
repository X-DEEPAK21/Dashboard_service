package com.job.dashboard.model;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Builder
@Getter
@Setter
@Entity
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 5000)
    private String description;

    @Column
    private String requiredSkills;

    private Integer applicationLimit;

    private Integer applicationCount = 0;

    @Column(unique = true, nullable = false)
    private String publicToken;

    private String status;

    private LocalDateTime createdAt;

    @PrePersist
    public void createdAt(){
        this.createdAt=LocalDateTime.now();
    }

    @OneToMany(mappedBy = "job",fetch = FetchType.LAZY)
    private List<Application> applicationList;

    @ManyToOne
    @JoinColumn(name = "recruiter_id")
    private Recruiter recruiter;
}

