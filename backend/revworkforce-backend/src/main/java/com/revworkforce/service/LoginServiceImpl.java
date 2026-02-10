package com.revworkforce.service;

import com.revworkforce.dao.LoginDao;
import com.revworkforce.dao.LoginDaoImpl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoginServiceImpl implements LoginService {

    private static final Logger logger =
            LogManager.getLogger(LoginServiceImpl.class);

    private LoginDao loginDao = new LoginDaoImpl();

    @Override
    public String login(int empId, String password) {

        logger.info("Login attempt for EMP_ID: {}", empId);

        String role = loginDao.validateLogin(empId, password);

        if (role != null) {
            logger.info("Login successful for EMP_ID: {}", empId);
        } else {
            logger.warn("Invalid login attempt for EMP_ID: {}", empId);
        }

        return role;
    }
}
