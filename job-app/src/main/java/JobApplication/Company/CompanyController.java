package JobApplication.Company;

import JobApplication.Job.Job;
import jakarta.persistence.GeneratedValue;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/companies")
@RequiredArgsConstructor
public class CompanyController {

    private final CompanyService companyservice;

    @GetMapping
    public ResponseEntity<List<Company>> findAll(){
        return ResponseEntity.ok(companyservice.getAllCompanies());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Company> getCompanyById(@PathVariable Long id){
        Company company=companyservice.getCompanyById(id);
        if(company !=null)
            return ResponseEntity.ok(company);
        return ResponseEntity.notFound().build();
    }
    @PostMapping
    public ResponseEntity<String> createCompany(@RequestBody Company company){
        companyservice.createCompany(company);
        return ResponseEntity.status(HttpStatus.CREATED).body("Company added successfully");
    }
    @PutMapping("/{id}")
    public ResponseEntity<String> updateCompany(@PathVariable Long id, @RequestBody Company company){
        boolean updated=companyservice.updateCompanyById(id,company);
        if(updated)
            return new ResponseEntity<>("company updated successfully",HttpStatus.OK);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteJob(@PathVariable Long id){
        boolean deleted=companyservice.deleteCompanyById(id);
        if(deleted)
            return new ResponseEntity<>("Company deleted successfully",HttpStatus.OK);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
