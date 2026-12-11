package com.job.dashboard.model;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@Entity
@Table(
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_job_applicant_email",
                        columnNames = {"job_id", "applicant_email"}
                )
        }
)
public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String applicantName;

    @Column(nullable = false,unique = true)
    private String applicantEmail;

    private String phone;

    private String resumePath;

    @Column(columnDefinition = "TEXT")
    private String resumeText;

    private Double aiScore;

    @Column(columnDefinition = "TEXT")
    private String aiSummary;

    @Enumerated(EnumType.STRING)
    private ProcessingStatus processingStatus;

    @Enumerated(EnumType.STRING)
    private ApplicationStatus applicationStatus;

    private LocalDateTime appliedAt;


    @ManyToOne
    @JoinColumn(name = "job_id")
    private Job job;
}
