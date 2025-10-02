package com.example.demo.tests;

import com.example.demo.BaseTest;
import com.example.demo.controller.LoginController;
import org.junit.jupiter.api.*;

public class LoginClassTest extends BaseTest {
    @Test
    @DisplayName("Login Scenario")
    void RunLoginSuite() {
        LoginController loginController = new LoginController(page);

        loginController.PositiveLogin("standard_user", "secret_sauce");
        loginController.NegativeLogin();
    }
}
