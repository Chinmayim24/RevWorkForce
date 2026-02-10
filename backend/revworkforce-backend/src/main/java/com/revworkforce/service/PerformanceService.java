package com.revworkforce.service;

import java.util.List;
import com.revworkforce.model.PerformanceReview;

public interface PerformanceService {

    boolean submitSelfReview(PerformanceReview review);
    List<PerformanceReview> viewTeamReviews(int managerId);
    boolean giveFeedback(int reviewId, String feedback, int rating);
}
