package com.practice.tests;

import com.practice.base.BaseTest;
import com.practice.pages.WikipediaPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WikipediaTest extends BaseTest {

    private static final String WIKIPEDIA = "Wikipedia";
    private static final String SMOKE = "Smoke";

    private static final String SEARCH_TERM = "Selenium (software)";

    @Test(priority = 1, groups = {WIKIPEDIA, SMOKE}, description = "Wikipedia portal loads with the right title")
    public void verifyWikipediaHomeTitle() {
        logger.info("Test Started : verifyWikipediaHomeTitle");
        WikipediaPage wiki = new WikipediaPage(getDriver()).openPortal();

        Assert.assertTrue(wiki.getTitle().contains(WIKIPEDIA), "Wikipedia title not found");
        logger.info("Test Passed : verifyWikipediaHomeTitle");
    }

    @Test(priority = 2, groups = {WIKIPEDIA}, description = "Searching opens the matching article")
    public void verifySearchOpensArticle() {
        logger.info("Test Started : verifySearchOpensArticle");
        WikipediaPage wiki = new WikipediaPage(getDriver()).openPortal();
        wiki.searchFor(SEARCH_TERM);

        Assert.assertTrue(wiki.getArticleHeading().contains("Selenium"),
                "Article heading does not mention Selenium");
        logger.info("Test Passed : verifySearchOpensArticle");
    }
}
