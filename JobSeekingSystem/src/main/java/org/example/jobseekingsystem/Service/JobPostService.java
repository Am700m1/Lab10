package org.example.jobseekingsystem.Service;

import lombok.RequiredArgsConstructor;
import org.example.jobseekingsystem.Api.ApiException;
import org.example.jobseekingsystem.Model.JobPost;
import org.example.jobseekingsystem.Repository.JobPostRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class JobPostService {

    private final JobPostRepository jobPostRepository;

    public List<JobPost> getJobPosts() {
        List<JobPost> jobPosts = jobPostRepository.findAll();

        if (jobPosts.isEmpty()) {
            throw new ApiException("No job Posts were found!");
        }

        return jobPosts;
    }


    public void addJobPost(JobPost jobPost) {
        jobPostRepository.save(jobPost);
    }


    public void updateJobPost(Integer id, JobPost jobPost) {
        JobPost oldJobPost = jobPostRepository.findJobPostById(id);

        if (oldJobPost == null) {
            throw new ApiException("Job Post was not found!");
        }

        oldJobPost.setTitle(jobPost.getTitle());
        oldJobPost.setLocation(jobPost.getLocation());
        oldJobPost.setSalary(jobPost.getSalary());
        oldJobPost.setPostingDate(jobPost.getPostingDate());

        jobPostRepository.save(oldJobPost);
    }

    public void deleteJobPost(Integer id) {
        JobPost jobPost = jobPostRepository.findJobPostById(id);

        if (jobPost == null) {
            throw new ApiException("Job Post was not found!");
        }

        jobPostRepository.delete(jobPost);
    }
}
