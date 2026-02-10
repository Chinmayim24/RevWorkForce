package com.revworkforce.dao;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.revworkforce.model.PerformanceReview;

public class PerformanceDaoImplTest {

    private PerformanceDao dao = new PerformanceDaoImpl();

 
    
    @Test
    void testGetReviewsForManager() {

        int managerId = 10; // existing MANAGER_ID

        List<PerformanceReview> reviews = dao.getReviewsForManager(managerId);

        assertNotNull(reviews);
    }

   

}
