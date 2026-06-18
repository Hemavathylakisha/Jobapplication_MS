package com.demo.companyms.Company;

import com.demo.companyms.Company.dto.ReviewMessage;

import java.util.List;

public interface CompanyService {
    List<Company> getAllCompanies();

    void createCompany(Company company);

    boolean updateCompanyById(Long id, Company company);

    boolean deleteCompanyById(Long id);

    Company getCompanyById(Long id);

    void updateCompanyRating(ReviewMessage reviewMessage);
}
