package com.example.demo.actions;

import com.example.demo.utils.DbConnection;
import com.microsoft.playwright.Page;
import com.example.demo.assets.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class LoginActions {
    private final Page page;

    public LoginActions(Page page) {
        this.page = page;
    }

    public void enterUsername(String username) {
        page.fill(LoginPage.USERNAME_FIELD, username);
    }

    public void enterPassword(String password) {
        page.fill(LoginPage.PASSWORD_FIELD, password);
    }

    public void clickLoginButton() {
        page.click(LoginPage.LOGIN_BUTTON);
    }

    public void headerProductVisible() {
        page.waitForSelector(ProductPage.PRODUCT_HEADER);
        assertTrue(page.isVisible(ProductPage.PRODUCT_HEADER));
    }

    public void errorLoginVisible() {
        page.waitForSelector(LoginPage.ERROR_MESSAGE);
        assertTrue(page.isVisible(LoginPage.ERROR_MESSAGE));
    }

    public List<String> getProductItemName() {
        page.waitForSelector(ProductPage.ITEMS_NAMES);
        return page.locator(ProductPage.ITEMS_NAMES).allTextContents();
    }

    public String getDbSingleItemNameById(int id) {
        String query = "SELECT * FROM item_list WHERE id = " + id;
        return DbConnection.getValueDatabase(query, "item");
    }

    public List<String> getColumnItemName() {
        String query = "SELECT * FROM item_list";
        return DbConnection.getOneColumnDatabase(query,"item");
    }

    public void compareItems(List<String> expected, List<String> actual) {
        assertEquals(expected, actual);
    }

    public void updateEmployeeIsActiveById(int id, int is_active) {
        String query = "UPDATE employees SET is_active = " + is_active + " WHERE id = " + id;
        DbConnection.updateValueDatabase(query);
    }

    public String getEmployeeIsActiveById(int id) {
        String query = "SELECT * FROM employees WHERE id = " + id;
        return DbConnection.getValueDatabase(query, "is_active");
    }
}
