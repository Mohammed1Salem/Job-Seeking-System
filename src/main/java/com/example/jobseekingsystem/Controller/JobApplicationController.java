package com.example.jobseekingsystem.Controller;

import com.example.jobseekingsystem.Api.ApiResponse;
import com.example.jobseekingsystem.Model.JobApplication;
import com.example.jobseekingsystem.Service.JobApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/job-application")
@RequiredArgsConstructor
public class JobApplicationController {
    private final JobApplicationService jobApplicationService;

    @GetMapping("get")
    public ResponseEntity<?> get() {
        return (!jobApplicationService.get().isEmpty()) ? ResponseEntity.status(200).body(jobApplicationService.get())
                : ResponseEntity.status(400).body(new ApiResponse("no job application found"));
    }

    @PostMapping("add")
    public ResponseEntity<?> post(@RequestBody @Valid JobApplication jobApplication , Errors errors) {
        if (errors.hasErrors()) return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());

        String message = jobApplicationService.add(jobApplication);
        return message.contains("successfully") ? ResponseEntity.status(200).body(new ApiResponse(message))
                : ResponseEntity.status(400).body(new ApiResponse(message));
    }

    @DeleteMapping("delete/{userId}/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer userId,@PathVariable Integer id){
        String message = jobApplicationService.delete(userId,id);
        return message.contains("successfully") ? ResponseEntity.status(200).body(new ApiResponse(message))
                : ResponseEntity.status(400).body(new ApiResponse(message));

    }
}
