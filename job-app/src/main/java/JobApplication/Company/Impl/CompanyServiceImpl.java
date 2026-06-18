package JobApplication.Company.Impl;

import JobApplication.Company.Company;
import JobApplication.Company.CompanyRepository;
import JobApplication.Company.CompanyService;
import JobApplication.Job.Job;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {
    private final CompanyRepository companyrepo;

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
            updateTocompany.setJobs(company.getJobs());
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
}
