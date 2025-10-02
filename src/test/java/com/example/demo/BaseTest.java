package com.example.demo;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.*;

//import java.io.FileInputStream;
import java.nio.file.Files;
//import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class BaseTest {

    protected static Playwright pw;
    protected static Browser browser;
    protected static BrowserContext context;
    protected static Page page;
    protected static Properties config;

    private static Properties loadConfig() {
        try {
            Properties p = new Properties();
            p.load(Files.newInputStream(Paths.get("src/test/resources/environments/default.properties")));
            return p;
        } catch (Exception e) {
            throw new RuntimeException("Cannot load default.properties", e);
        }
    }

    @BeforeAll
    static void beforeAll() {
//        new java.io.File("target/traces").mkdir();

        config = loadConfig();
        boolean headed = Boolean.parseBoolean(System.getProperty("headed","false"));
//        int slowMo = Integer.parseInt(System.getProperty("slowMo", "0"));

        pw = Playwright.create();
        browser = pw.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(headed)
//                        .setSlowMo(slowMo)
        );

        context = browser.newContext(
                new Browser.NewContextOptions()
                        .setBaseURL(config.getProperty("baseUrl"))
        );

        page = context.newPage();
    }

//    @BeforeEach
//    void beforeEach() {
//        context = browser.newContext(
//                new Browser.NewContextOptions()
//                        .setBaseURL(config.getProperty("baseUrl"))
//        );
//
//        page = context.newPage();
//    }

    @AfterAll
    static void afterAll() {
        browser.close();
        pw.close();
    }
}
