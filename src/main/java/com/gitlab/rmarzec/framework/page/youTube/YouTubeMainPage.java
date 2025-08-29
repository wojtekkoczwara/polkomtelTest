package com.gitlab.rmarzec.framework.page.youTube;

import com.gitlab.rmarzec.framework.page.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;

public class YouTubeMainPage extends BasePage {

    private final By shortsLink = By.cssSelector("[title='Shorts']");

    public YouTubeMainPage(WebDriver webDriver) {
        super(webDriver);
    }

    public YouTubeShortsPage goToShorts() {
        for (int i = 0; i < 10; i++) {
            try {
                getVisibleElement(shortsLink);
                clickElement(shortsLink);
                break;
            } catch (StaleElementReferenceException e) {
                System.out.println("Stale element. Retrying");
            } catch (ElementClickInterceptedException e) {
                System.out.println("Click intercepted. retrying");
            }
        }
        return new YouTubeShortsPage(webDriver);
    }
}
