package com.revworkforce.dao;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
        EmployeeDaoImplTest.class,
        LoginDaoImplTest.class,
        PerformanceDaoImplTest.class
})
public class DaoTestSuite {
    // No code needed here
}
