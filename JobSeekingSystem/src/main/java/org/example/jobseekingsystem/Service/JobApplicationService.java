package org.example.jobseekingsystem.Service;

import lombok.RequiredArgsConstructor;
import org.example.jobseekingsystem.Api.ApiException;
import org.example.jobseekingsystem.Model.JobApplication;
import org.example.jobseekingsystem.Model.JobPost;
import org.example.jobseekingsystem.Model.User;
import org.example.jobseekingsystem.Repository.JobApplicationRepository;
import org.example.jobseekingsystem.Repository.JobPostRepository;
import org.example.jobseekingsystem.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobApplicationService {

    private final JobApplicationRepository jobApplicationRepository;
    private final JobPostRepository jobPostRepository;
    private final UserRepository userRepository;

    public List<JobApplication> getJobApplications() {
        List<JobApplication> jobApplications = jobApplicationRepository.findAll();

        if (jobApplications.isEmpty()) {
            throw new ApiException("No jobApplications were found!");
        }

        return jobApplications;
    }


    public void applyForJob(JobApplication jobApplication) {
        User user = userRepository.findUserById(jobApplication.getUserId());
        JobPost jobPost = jobPostRepository.findJobPostById(jobApplication.getJobPostId());

        if(user == null){
            throw new ApiException("User was not found!");
        }

        if(jobPost == null){
            throw new ApiException("Job post was not found!");
        }

        jobApplicationRepository.save(jobApplication);
    }


    public void withdrawJobApplication(Integer id) {
        JobApplication jobApplication = jobApplicationRepository.findJobApplicationById(id);

        if (jobApplication == null) {
            throw new ApiException("Job Application was not found!");
        }

        jobApplicationRepository.delete(jobApplication);
    }
}
