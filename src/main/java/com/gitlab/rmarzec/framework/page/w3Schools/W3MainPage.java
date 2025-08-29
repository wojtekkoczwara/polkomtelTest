package com.gitlab.rmarzec.framework.page.w3Schools;

import com.gitlab.rmarzec.framework.page.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class W3MainPage extends BasePage {

    private final By tryItYourselfButton = By.cssSelector("[href=\"tryit.asp?filename=tryhtml_select\"]");

    public W3MainPage(WebDriver webDriver) {
        super(webDriver);
    }

    public TryItYourselfPage clickTryItYourselfButton() {
        clickElement(tryItYourselfButton);
        return new TryItYourselfPage(webDriver);
    }
}
