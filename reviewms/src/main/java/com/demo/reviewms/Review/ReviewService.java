package com.demo.reviewms.Review;

import java.util.List;

public interface ReviewService {

    List<Review> getAllReviews(Long companyId);
    Review getReviewById(Long reviewId);
    boolean addReview(Long companyId,Review review);
    boolean deleteReviewById(Long reviewId);
    boolean updateReview(Long reviewId, Review updatedreview);

}
