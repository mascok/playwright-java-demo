package com.example.demo.controller;

import com.microsoft.playwright.Page;
import com.example.demo.actions.LoginActions;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

public class LoginController {
    private final Page page;
    private final LoginActions login;

    public LoginController(Page page) {
        this.page = page;
        this.login = new LoginActions(page);
    }

    public void PositiveLogin(String Username, String Password) {
        page.navigate("/v1/");
        login.enterUsername(Username);
        login.enterPassword(Password);
        login.clickLoginButton();
        login.headerProductVisible();
        List<String> test = login.getColumnItemName();
        List<String> name = login.getProductItemName();
        login.compareItems(test,name);
        page.waitForTimeout(3000);
    }

    public void NegativeLogin() {
        page.navigate("/v1/");
        login.enterUsername("wrong_user");
        login.enterPassword("wrong_password");
        login.clickLoginButton();
        login.errorLoginVisible();
//        login.updateEmployeeIsActiveById(5, 0);
        page.waitForTimeout(3000);
    }
}
