package com.revworkforce.dao;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class LoginDaoImplTest {

    private LoginDao dao = new LoginDaoImpl();

    @Test
    void testValidateLoginSuccess() {

        // Make sure this EMP_ID & password exist in DB
        int empId = 20;
        String password = "amit123";

        String role = dao.validateLogin(empId, password);

        assertNotNull(role);
        assertTrue(role.equals("EMPLOYEE") || role.equals("MANAGER"));
    }


@Test
void testValidateLoginWrongPassword() {

    int empId = 101;          // existing EMP_ID
    String password = "wrongPass";

    String role = dao.validateLogin(empId, password);

    assertNull(role);
}

@Test
void testValidateLoginInvalidEmpId() {

    int empId = 999999;       // non-existing EMP_ID
    String password = "pass123";

    String role = dao.validateLogin(empId, password);

    assertNull(role);
}

}

