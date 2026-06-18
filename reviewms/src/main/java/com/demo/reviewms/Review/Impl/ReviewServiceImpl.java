package com.demo.reviewms.Review.Impl;

import com.demo.reviewms.Review.Review;
import com.demo.reviewms.Review.ReviewRepository;
import com.demo.reviewms.Review.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {
    private final ReviewRepository reviewrepo;

    @Override
    public List<Review> getAllReviews(Long companyId) {
       List<Review> reviews=reviewrepo.getByCompanyId(companyId);
       return reviews;
    }

    @Override
    public Review getReviewById(Long reviewId) {
        return reviewrepo.findById(reviewId).orElse(null);
    }

    @Override
    public boolean addReview(Long companyId,Review review) {
        if(companyId != null && review != null) {
            review.setCompanyId(companyId);
            reviewrepo.save(review);
            return true;
        }else{
            return false;
        }
    }

    @Override
    public boolean deleteReviewById(Long reviewId) {
        Review review=reviewrepo.findById(reviewId).orElse(null);
       if(review != null){
           reviewrepo.delete(review);
           return true;
       }else{
           return false;
       }
    }

    @Override
    public boolean updateReview(Long reviewId, Review updatedreview) {
        Review review=reviewrepo.findById(reviewId).orElse(null);
        if(review != null){
            review.setTitle(updatedreview.getTitle());
            review.setDescription(updatedreview.getDescription());
            review.setRating(updatedreview.getRating());
            review.setCompanyId(updatedreview.getCompanyId());
            reviewrepo.save(updatedreview);
            return true;
        }else{
            return false;
        }
    }
}
