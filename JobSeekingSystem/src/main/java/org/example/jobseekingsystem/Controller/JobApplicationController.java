package org.example.jobseekingsystem.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.jobseekingsystem.Api.ApiResponse;
import org.example.jobseekingsystem.Model.JobApplication;
import org.example.jobseekingsystem.Service.JobApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/job-application")
@RequiredArgsConstructor
public class JobApplicationController {

    private final JobApplicationService jobApplicationService;

    @GetMapping("/get")
    public ResponseEntity<?> getJobApplications(){
        return ResponseEntity.status(200).body(jobApplicationService.getJobApplications());
    }

    @PostMapping("/apply")
    public ResponseEntity<?> applyForJob(@RequestBody @Valid JobApplication jobApplication, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        jobApplicationService.applyForJob(jobApplication);
        return ResponseEntity.status(200).body(new ApiResponse("Job Application was submitted successfully"));

    }

    @DeleteMapping("/withdraw/{id}")
    public ResponseEntity<?> withDrawJobApplication(@PathVariable Integer id){
        jobApplicationService.withdrawJobApplication(id);
        return ResponseEntity.status(200).body(new ApiResponse("Job Application was withdrawn successfully"));
    }


}
