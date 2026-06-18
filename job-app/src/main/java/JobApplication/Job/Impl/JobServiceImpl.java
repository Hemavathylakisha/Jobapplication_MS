package JobApplication.Job.Impl;

import JobApplication.Job.Job;
import JobApplication.Job.JobRepository;
import JobApplication.Job.JobService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class JobServiceImpl implements JobService {
   private final JobRepository jobrepository;

    @Override
    public List<Job> findAll() {
        return jobrepository.findAll();
    }

    @Override
    public void createJob(Job job) {
        jobrepository.save(job);
    }

    @Override
    public Job getJobById(Long id) {
        Job job=jobrepository.findById(id).orElse(null);
        return job;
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
