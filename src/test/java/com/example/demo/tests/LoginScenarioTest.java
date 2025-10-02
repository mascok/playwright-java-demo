package com.example.demo.tests;

import com.example.demo.BaseTest;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class LoginScenarioTest extends BaseTest {
    @Test
    @DisplayName("Positive Login Scenario")
    void LoginPositive() {
        page.navigate("/v1/");
        page.fill("#user-name", "standard_user");
        page.fill("#password", "secret_sauce");
        page.click("#login-button");
        assertTrue(page.isVisible(".product_label"));
        page.waitForTimeout(3000);
        System.out.println("Test Successful");
    }
}
