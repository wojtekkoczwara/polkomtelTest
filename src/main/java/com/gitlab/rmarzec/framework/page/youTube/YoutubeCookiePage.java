package com.gitlab.rmarzec.framework.page.youTube;

import com.gitlab.rmarzec.framework.page.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class YoutubeCookiePage extends BasePage {

    private final By cookieAcceptButton = By.xpath("//button[.//*[text()='Zaakceptuj wszystko']]");

    public YoutubeCookiePage(WebDriver webDriver) {
        super(webDriver);
    }

    public void clickAcceptCookieButton() {
        clickElement(cookieAcceptButton);
    }
}
