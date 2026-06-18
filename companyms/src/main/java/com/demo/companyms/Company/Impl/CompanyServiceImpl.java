package com.demo.companyms.Company.Impl;


import com.demo.companyms.Company.Company;
import com.demo.companyms.Company.CompanyRepository;
import com.demo.companyms.Company.CompanyService;
import com.demo.companyms.Company.clients.ReviewClient;
import com.demo.companyms.Company.dto.ReviewMessage;
import jakarta.ws.rs.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {
    private final CompanyRepository companyrepo;
    private final ReviewClient reviewClient;

    @Override
    public List<Company> getAllCompanies() {
        return companyrepo.findAll().stream().toList();
    }

    @Override
    public void createCompany(Company company) {
        companyrepo.save(company);
    }

    @Override
    public boolean updateCompanyById(Long id, Company company) {
        Optional<Company> optionalcompany=companyrepo.findById(id);
        if(optionalcompany.isPresent()){
            Company updateTocompany=optionalcompany.get();
            updateTocompany.setName(company.getName());
            updateTocompany.setDescription(company.getDescription());
            //updateTocompany.setJobs(company.getJobs());
            companyrepo.save(updateTocompany);
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteCompanyById(Long id) {
        if(companyrepo.existsById(id)) {
            companyrepo.deleteById(id);
            return true;
        }else{
            return false;
        }
    }

    @Override
    public Company getCompanyById(Long id) {
        Company company=companyrepo.findById(id).orElse(null);
        return company;
    }

    @Override
    public void updateCompanyRating(ReviewMessage reviewMessage) {
        System.out.println(reviewMessage.getDescription());
        Company company=companyrepo.findById(reviewMessage.getCompanyId()).orElseThrow(()->new NotFoundException("Company not found" + reviewMessage.getCompanyId()));
        Double averageRating=reviewClient.getAverageRating(reviewMessage.getCompanyId());
        company.setRating(averageRating);
        companyrepo.save(company);
    }
}
