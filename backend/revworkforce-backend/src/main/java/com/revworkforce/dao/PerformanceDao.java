package com.revworkforce.dao;

import java.util.List;
import com.revworkforce.model.PerformanceReview;

public interface PerformanceDao {

    boolean submitSelfReview(PerformanceReview review);
    List<PerformanceReview> getReviewsForManager(int managerId);
    boolean addManagerFeedback(int reviewId, String feedback, int rating);
}
