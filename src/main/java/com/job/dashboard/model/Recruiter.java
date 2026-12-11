package com.job.dashboard.model;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table(
        //name = "",
         indexes = {
        @Index(name = "idx_user_email", columnList = "email")
}
)
public class Recruiter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
   private Long id;

    @Column(nullable = false)
   private String name;

   @Column(nullable = false,unique = true)
   private  String email;

   @Enumerated(EnumType.STRING)
   private Role role;

   @Column(nullable = false)
   private String password;

   @Column(name = "created_at")
   private LocalDateTime created_at;

   @Column(name = "updated_at")
   private Boolean isActive;

    @OneToMany(mappedBy = "recruiter",fetch = FetchType.LAZY)
    private List<Job> jobList;

   @PrePersist
   public void createdAt(){
       this.created_at=LocalDateTime.now();
   }
}
