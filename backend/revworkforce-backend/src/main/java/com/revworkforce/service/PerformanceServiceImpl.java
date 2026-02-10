package com.revworkforce.service;

import java.util.List;

import com.revworkforce.dao.PerformanceDao;
import com.revworkforce.dao.PerformanceDaoImpl;
import com.revworkforce.model.PerformanceReview;

public class PerformanceServiceImpl implements PerformanceService {

    private PerformanceDao performanceDao = new PerformanceDaoImpl();

    @Override
    public boolean submitSelfReview(PerformanceReview review) {
        return performanceDao.submitSelfReview(review);
    }

    @Override
    public List<PerformanceReview> viewTeamReviews(int managerId) {
        return performanceDao.getReviewsForManager(managerId);
    }

    @Override
    public boolean giveFeedback(int reviewId, String feedback, int rating) {
        return performanceDao.addManagerFeedback(reviewId, feedback, rating);
    }
}
