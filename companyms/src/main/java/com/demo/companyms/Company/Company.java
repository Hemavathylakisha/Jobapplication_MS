package com.demo.companyms.Company;

//import JobApplication.Job.Job;
//import JobApplication.Review.Review;
//import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private Double rating;

//    @JsonIgnore
//    @OneToMany(mappedBy="company", fetch = FetchType.EAGER)
//    private List<Job> jobs;
//
//    @OneToMany(mappedBy = "company", fetch = FetchType.EAGER)
//    private List<Review> reviews;
}
