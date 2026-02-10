package com.revworkforce.model;

public class PerformanceReview {

    private int reviewId;
    private int empId;
    private String selfReview;
    private String managerFeedback;
    private int rating;

    public PerformanceReview() {}

    public PerformanceReview(int empId, String selfReview) {
        this.empId = empId;
        this.selfReview = selfReview;
    }

    // getters & setters
    public int getReviewId() { return reviewId; }
    public void setReviewId(int reviewId) { this.reviewId = reviewId; }

    public int getEmpId() { return empId; }
    public void setEmpId(int empId) { this.empId = empId; }

    public String getSelfReview() { return selfReview; }
    public void setSelfReview(String selfReview) { this.selfReview = selfReview; }

    public String getManagerFeedback() { return managerFeedback; }
    public void setManagerFeedback(String managerFeedback) {
        this.managerFeedback = managerFeedback;
    }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }
}
