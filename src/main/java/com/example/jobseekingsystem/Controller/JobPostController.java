package com.example.jobseekingsystem.Controller;

import com.example.jobseekingsystem.Api.ApiResponse;
import com.example.jobseekingsystem.Model.JobPost;
import com.example.jobseekingsystem.Service.JobPostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/job-post")
@RequiredArgsConstructor
public class JobPostController {
    private final JobPostService jobPostService;

    @GetMapping("get")
    public ResponseEntity<?> get() {
        return (!jobPostService.get().isEmpty()) ? ResponseEntity.status(200).body(jobPostService.get())
                : ResponseEntity.status(400).body(new ApiResponse("jop post not found"));
    }

    @PostMapping("add/{userId}")
    public ResponseEntity<?> post(@PathVariable Integer userId,@RequestBody @Valid JobPost jobPost, Errors errors) {
        if (errors.hasErrors()) return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());

        String message =  jobPostService.add(userId,jobPost);
        return message.contains("successfully") ? ResponseEntity.status(200).body(new ApiResponse(message))
                : ResponseEntity.status(400).body(new ApiResponse(message));
    }

    @PutMapping("update/{userId}/{id}")
    public ResponseEntity<?> put(@PathVariable Integer userId,@PathVariable Integer id,@RequestBody @Valid JobPost jobPost,Errors errors) {
        if (errors.hasErrors()) return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());

        String message = jobPostService.update(userId,id,jobPost);
        return message.contains("successfully") ? ResponseEntity.status(200).body(new ApiResponse(message))
                : ResponseEntity.status(400).body(new ApiResponse(message));
    }

    @DeleteMapping("delete/{userId}/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer userId, @PathVariable Integer id) {
        String message = jobPostService.delete(userId,id);
        return message.contains("successfully") ? ResponseEntity.status(200).body(new ApiResponse(message))
                : ResponseEntity.status(400).body(new ApiResponse(message));

    }
}
