package com.example.jobseekingsystem.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@Entity
@NoArgsConstructor
public class JobApplication {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotNull(message = "user id must be filled")
    @Column(columnDefinition = "int")
    private Integer userId;
    @NotNull(message = "job post id must be filled")
    @Column(columnDefinition = "int")
    private Integer jobPostId;
}
