package com.example.jobseekingsystem.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@AllArgsConstructor
@Entity
@NoArgsConstructor
public class JobPost {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotEmpty(message = "title must be filled")
    @Size(min = 5,message = "title must be more than 4")
    @Column(columnDefinition = "varchar (30)")
    private String title;
    @NotEmpty(message = "description must be filled")
    @Column(columnDefinition = "varchar(200)")
    private String description;
    @NotEmpty(message = "location must be filled")
    @Column(columnDefinition = "varchar(35)")
    private String location;
    @NotNull(message = "salary must be filled")
    @Positive(message = "salary must be positive")
    @Column(columnDefinition = "DOUBLE")
    private Double salary;
    @Column(columnDefinition = "DATE")
    private LocalDateTime postingData;

}
