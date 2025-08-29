package com.gitlab.rmarzec.framework.page.google;

import com.gitlab.rmarzec.framework.page.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class GoogleMainPage extends BasePage {

    private final By queryInput = By.name("q");
    private final By luckyGuessButton = By.name("btnI");

    public GoogleMainPage(WebDriver webDriver) {
        super(webDriver);
    }

    public void findByLuckyGuess(String textToFind) {
        getVisibleElement(queryInput).sendKeys(textToFind);
        getVisibleElement(luckyGuessButton).click();
    }
}
