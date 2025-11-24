package com.example.jobseekingsystem.Service;

import com.example.jobseekingsystem.Model.JobPost;
import com.example.jobseekingsystem.Model.User;
import com.example.jobseekingsystem.Repository.JobPostRepository;
import com.example.jobseekingsystem.Repository.UserRepository;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class JobPostService {

    private final JobPostRepository jobPostRepository;
    private final UserRepository userRepository;
    public List<JobPost> get(){
        return jobPostRepository.findAll();
    }

    public String add(Integer userId,JobPost jobPost){
        User oldUser = userRepository.getById(userId);
        if (oldUser == null) return "User doesn't not found with id: "+ userId;

        if (!oldUser.getRole().equals("Employer")) return "User does not have permission to post jobs";

        jobPost.setPostingData(LocalDateTime.now());
        jobPostRepository.save(jobPost);
        return "Job posted successfully";
    }

    public String  update(Integer userId,Integer id, JobPost jobPost){
        User oldUser = userRepository.getById(userId);
        if (oldUser == null) return "User doesn't not found with id: "+ userId;

        if (oldUser.getRole().equals("JOB_SEEKER")) return "User does not have permission to post jobs";

        JobPost oldJobPost = jobPostRepository.getById(id);
        if (oldJobPost == null) return "Post not found with id: "+id;

        oldJobPost.setDescription(jobPost.getDescription());
        oldJobPost.setTitle(jobPost.getTitle());
        oldJobPost.setSalary(jobPost.getSalary());
        oldJobPost.setLocation(jobPost.getLocation());

        jobPostRepository.save(oldJobPost);
        return "Job post updated successfully";
    }

    public String  delete(Integer userId,Integer id){
        User oldUser = userRepository.getById(userId);
        if (oldUser == null) return "User doesn't not found with id: "+ userId;

        if (oldUser.getRole().equals("JOB_SEEKER")) return "User does not have permission to post jobs";

        JobPost oldJobPost = jobPostRepository.getById(id);
        if (oldJobPost == null) return "Post not found with id: "+id;

        jobPostRepository.delete(oldJobPost);
         return "Job post deleted successfully";

    }
}
