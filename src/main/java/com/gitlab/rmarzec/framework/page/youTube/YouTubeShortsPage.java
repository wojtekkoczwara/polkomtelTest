package com.gitlab.rmarzec.framework.page.youTube;

import com.gitlab.rmarzec.framework.page.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class YouTubeShortsPage extends BasePage {

    private final By shortsChannelName = By.cssSelector(".ytReelChannelBarViewModelChannelName");

    public YouTubeShortsPage(WebDriver webDriver) {
        super(webDriver);
    }

    public String getChannelName() {
        return getVisibleElement(shortsChannelName).getText();
    }
}
