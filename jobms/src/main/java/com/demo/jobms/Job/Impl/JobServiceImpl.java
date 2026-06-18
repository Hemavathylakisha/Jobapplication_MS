package com.demo.jobms.Job.Impl;

import com.demo.jobms.Job.Clients.CompanyClient;
import com.demo.jobms.Job.Clients.ReviewClient;
import com.demo.jobms.Job.Job;
import com.demo.jobms.Job.JobRepository;
import com.demo.jobms.Job.JobService;
import com.demo.jobms.Job.Mapper.jobMapper;
import com.demo.jobms.Job.dto.JobDTO;
import com.demo.jobms.Job.external.Company;
import com.demo.jobms.Job.external.Review;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class JobServiceImpl implements JobService {
   private final JobRepository jobrepository;

//   @Autowired
//   RestTemplate restTemplate;
private final CompanyClient companyClient;
private final ReviewClient reviewClient;
int attempt =0;

    @Override
    //@CircuitBreaker(name="companyBreaker",fallbackMethod = "companyBreakerFallback")
    //@Retry(name="companyBreaker",fallbackMethod = "companyBreakerFallback")
    @RateLimiter(name="companyBreaker",fallbackMethod = "companyBreakerFallback")
    public List<JobDTO> findAll() {
        System.out.println("Attempts " +  ++attempt);
        List<Job> jobs=jobrepository.findAll();
        List<JobDTO> jobDTOS =new ArrayList<>();

        return jobs.stream().map(this::convetToDTO).collect(Collectors.toList());
    }
    public List<String> companyBreakerFallback(Exception e){
        List<String> list=new ArrayList<>();
        list.add("dummy data");
        return list;
    }
    private JobDTO convetToDTO(Job job){

//            Company company =
//                    restTemplate.getForObject(
//                            "http://COMPANYMS:8081/companies/" + job.getCompanyId(),
//                            Company.class);
//            ResponseEntity<List<Review>> reviewresponse=restTemplate.exchange("http://REVIEWMS:8083/reviews?companyId=" + job.getCompanyId(),
//                    HttpMethod.GET,
//                    null,
//                    new ParameterizedTypeReference<List<Review>>(){
//                    });
//            List<Review> reviews=reviewresponse.getBody();

            Company company=companyClient.getCompany(job.getCompanyId());
            List<Review> reviews=reviewClient.getReviews(job.getCompanyId());
            JobDTO jobDTO = jobMapper.mapToJobWithCompanyDTO(job,company,reviews);

             return jobDTO;
    }

    @Override
    public void createJob(Job job) {
        jobrepository.save(job);
    }

    @Override
    public JobDTO getJobById(Long id) {
        Job job=jobrepository.findById(id).orElse(null);
        return convetToDTO(job);
    }

    @Override
    public boolean deleteJobById(Long id) {
        try{
        jobrepository.deleteById(id);
        return true;
        }catch(Exception e){
            return false;
        }
    }

    @Override
    public boolean updateJobById(Long id, Job updatedjob) {
        Optional<Job> optionaljob=jobrepository.findById(id);
            if(optionaljob.isPresent()){
                Job job=optionaljob.get();
                job.setTitle(updatedjob.getTitle());
                job.setDescription(updatedjob.getDescription());
                job.setMinSalary(updatedjob.getMinSalary());
                job.setMaxSalary(updatedjob.getMaxSalary());
                job.setLocation(updatedjob.getLocation());
                jobrepository.save(job);
                return true;
            }
        return false;
    }
}
