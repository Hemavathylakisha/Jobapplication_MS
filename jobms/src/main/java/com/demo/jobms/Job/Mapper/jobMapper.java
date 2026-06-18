package com.demo.jobms.Job.Mapper;

import com.demo.jobms.Job.Job;
import com.demo.jobms.Job.dto.JobDTO;
import com.demo.jobms.Job.external.Company;
import com.demo.jobms.Job.external.Review;

import java.util.List;

public class jobMapper {
    public static JobDTO mapToJobWithCompanyDTO(Job job, Company company, List<Review> reviews){
        JobDTO jobDTO =new JobDTO();
        jobDTO.setId(job.getId());
        jobDTO.setTitle(job.getTitle());
        jobDTO.setDescription(job.getDescription());
        jobDTO.setMinSalary(job.getMinSalary());
        jobDTO.setMaxSalary(job.getMaxSalary());
        jobDTO.setLocation(job.getLocation());
        jobDTO.setCompany(company);
        jobDTO.setReviews(reviews);

        return jobDTO;
    }
}
