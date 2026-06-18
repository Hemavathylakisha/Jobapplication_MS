package JobApplication.Company;

import java.util.List;

public interface CompanyService {
    List<Company> getAllCompanies();

    void createCompany(Company company);

    boolean updateCompanyById(Long id, Company company);

    boolean deleteCompanyById(Long id);

    Company getCompanyById(Long id);
}
