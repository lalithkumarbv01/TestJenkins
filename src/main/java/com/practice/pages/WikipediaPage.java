package com.practice.pages;

import com.practice.base.BasePage;
import com.practice.utils.ConfigReader;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Wikipedia portal (www.wikipedia.org) and the article page a search opens.
 */
public class WikipediaPage extends BasePage {

    // ===== LOCATORS =====
    @FindBy(id = "searchInput")
    private WebElement searchBox;

    @FindBy(id = "firstHeading")
    private WebElement articleHeading;

    public WikipediaPage(WebDriver driver) {
        super(driver);
    }

    // ===== ACTIONS =====
    public WikipediaPage openPortal() {
        open(ConfigReader.get("wikipedia.url"));
        return this;
    }

    public void searchFor(String term) {
        type(searchBox, term);
        searchBox.sendKeys(Keys.ENTER);
    }

    public String getArticleHeading() {
        return getText(articleHeading);
    }
}
