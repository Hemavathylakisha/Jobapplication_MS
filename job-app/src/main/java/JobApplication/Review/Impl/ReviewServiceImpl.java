package JobApplication.Review.Impl;

import JobApplication.Company.Company;
import JobApplication.Company.CompanyService;
import JobApplication.Job.Job;
import JobApplication.Review.Review;
import JobApplication.Review.ReviewRepository;
import JobApplication.Review.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {
    private final ReviewRepository reviewrepo;
    private final CompanyService companyservice;

    @Override
    public List<Review> getAllReviews(Long companyId) {
       List<Review> reviews=reviewrepo.getByCompanyId(companyId);
       return reviews;
    }

    @Override
    public Review getReviewById(Long companyId,Long reviewId) {
        List<Review> reviews=reviewrepo.getByCompanyId(companyId);
        return reviews.stream().filter(review->review.getId().equals(reviewId))
                .findFirst()
                .orElse(null);
    }

    @Override
    public boolean addReview(Long companyId,Review review) {
        Company company = companyservice.getCompanyById(companyId);
        if(company != null) {
            review.setCompany(company);
            reviewrepo.save(review);
            return true;
        }else{
            return false;
        }
    }

    @Override
    public boolean deleteReviewById(Long companyId,Long reviewId) {
       if(companyservice.getCompanyById(companyId) !=null &&
       reviewrepo.existsById(reviewId)){
           Review review=reviewrepo.findById(reviewId).orElse(null);
           Company company=review.getCompany();
           company.getReviews().remove(review);
           companyservice.updateCompanyById(companyId,company);
           reviewrepo.deleteById(reviewId);
           return true;
       }else{
           return false;
       }
    }

    @Override
    public boolean updateReview(Long companyId, Long reviewId, Review updatedreview) {
        if(companyservice.getCompanyById(companyId)!=null){
            updatedreview.setCompany(companyservice.getCompanyById(companyId));
            updatedreview.setId(reviewId);
            reviewrepo.save(updatedreview);
            return true;
        }else{
            return false;
        }
    }
}
