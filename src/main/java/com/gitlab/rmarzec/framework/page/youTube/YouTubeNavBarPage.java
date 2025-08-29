package com.gitlab.rmarzec.framework.page.youTube;

import com.gitlab.rmarzec.framework.page.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;

public class YouTubeNavBarPage extends BasePage {

    private final By mainPageButton = By.cssSelector("a#logo");
    private final By searchInput = By.name("search_query");
    private final By searchButton = By.cssSelector("button.ytSearchboxComponentSearchButton");

    public YouTubeNavBarPage(WebDriver webDriver) {
        super(webDriver);
    }

    public YouTubeMainPage goToMainPage() {
       clickElement(mainPageButton);
        return new YouTubeMainPage(webDriver);
    }

    public void searchByText(String searchText) {
        getVisibleElement(searchInput).sendKeys(searchText);
        clickElement(searchButton);
    }
}
