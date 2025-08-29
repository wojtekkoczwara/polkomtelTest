package com.gitlab.rmarzec.framework.page.google;

import com.gitlab.rmarzec.framework.page.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class GoogleCookiePopupPage extends BasePage {

    private final By cookieAcceptButton = By.xpath("//button/*[contains(text(), 'Zaakceptuj wszystko')]");

    public GoogleCookiePopupPage(WebDriver webDriver) {
        super(webDriver);
    }

    public void clickAcceptCookieButton() {
        clickElement(cookieAcceptButton);
    }
}
