package com.example.jobseekingsystem.Service;

import com.example.jobseekingsystem.Model.JobApplication;
import com.example.jobseekingsystem.Model.JobPost;
import com.example.jobseekingsystem.Model.User;
import com.example.jobseekingsystem.Repository.JobApplicationRepository;
import com.example.jobseekingsystem.Repository.JobPostRepository;
import com.example.jobseekingsystem.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobApplicationService {
    private final JobApplicationRepository jobApplicationRepository;
    private final UserRepository userRepository;
    private final JobPostRepository jobPostRepository;

    public List<JobApplication> get(){
        return jobApplicationRepository.findAll();
    }

    public String add(JobApplication jobApplication){
        User oldUser = userRepository.getById(jobApplication.getUserId());
        if (oldUser == null) return "User with id: "+ jobApplication.getUserId() + " not found";

        JobPost oldJobPost = jobPostRepository.getById(jobApplication.getJobPostId());
        if (oldJobPost == null) return "Job post with id: "+ jobApplication.getJobPostId() + " not found";

        for(JobApplication existJobApplications : jobApplicationRepository.findAll()){
            if (existJobApplications.getUserId().equals(jobApplication.getUserId()) && existJobApplications.getJobPostId().equals(jobApplication.getJobPostId())){
               return "User with id: " + jobApplication.getUserId() + " already applied for this job";
            }
        }
        if (oldUser.getRole().equals("EMPLOYER")) return "Employer cant applied for jobs";

        jobApplicationRepository.save(jobApplication);
        return "Job applied successfully";
    }
    public String delete(Integer userId,Integer id){
        User user = userRepository.getById(userId);
        if(user == null) return "User with id: "+id + "not found";

        if (!user.getRole().equals("JOB_SEEKER")) return "user with id: " + id + " is not a job seeker";

        JobApplication oldJobApplication = jobApplicationRepository.getById(id);
        if (oldJobApplication == null) return "job not found with id: "+id;

        if (oldJobApplication.getUserId() != userId) return "user id and id are not matched";

        jobApplicationRepository.delete(oldJobApplication);
        return "Job application deleted successfully";
    }
}
