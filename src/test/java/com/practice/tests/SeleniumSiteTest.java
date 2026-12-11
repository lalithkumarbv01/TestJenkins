package com.practice.tests;

import com.practice.base.BaseTest;
import com.practice.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SeleniumSiteTest extends BaseTest {

    private static final String SMOKE = "Smoke";
    private static final String EXPECTED_TITLE_TEXT = "Selenium";

    @Test(groups = {SMOKE}, description = "selenium.dev home page title")
    public void verifySeleniumHomeTitle() {
        logger.info("Test Started : verifySeleniumHomeTitle");
        getDriver().get(ConfigReader.get("selenium.url"));

        Assert.assertTrue(getDriver().getTitle().contains(EXPECTED_TITLE_TEXT), "selenium.dev title is wrong");
        logger.info("Test Passed : verifySeleniumHomeTitle");
    }
}
