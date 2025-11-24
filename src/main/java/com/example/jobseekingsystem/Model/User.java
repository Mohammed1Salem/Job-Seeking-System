package com.example.jobseekingsystem.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@Entity
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotEmpty(message = "name must be filled")
    @Size(min = 5,message = "name must be more than 4")
    @Pattern(regexp = "^[a-zA-Z]*$", message = "name must contain letters only")
    @Column(columnDefinition = "varchar(13)")
    private String name;
    @Email
    @Column(columnDefinition = "varchar(30) unique")
    private String email;
    @NotEmpty
    @Column(columnDefinition = "varchar(35)")
    private String password;
    @NotNull(message = "age must be filled")
    @Min(value = 22,message = "must be more than 21")
    @Positive
    @Column(columnDefinition = "int not null")
    private Integer age;
    @NotEmpty(message = "role must be filled")
    @Pattern(regexp = "^(JOB_SEEKER|EMPLOYER)$", message = "Must be JOB_SEEKER or EMPLOYER")
    @Column(columnDefinition = "varchar(10)")
    private String role;
}

