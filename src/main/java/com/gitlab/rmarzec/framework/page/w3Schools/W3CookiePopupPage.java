package com.gitlab.rmarzec.framework.page.w3Schools;

import com.gitlab.rmarzec.framework.page.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class W3CookiePopupPage extends BasePage {

    private final By cookieAcceptButton = By.id("accept-choices");

    public W3CookiePopupPage(WebDriver webDriver) {
        super(webDriver);
    }

    public void clickAcceptCookieButton() {
        clickElement(cookieAcceptButton);
    }
}
