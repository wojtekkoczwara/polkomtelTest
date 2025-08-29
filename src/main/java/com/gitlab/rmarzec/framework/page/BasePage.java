package com.gitlab.rmarzec.framework.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BasePage {

    private WebDriverWait wait;
    private WebDriverWait shortWait;
    protected WebDriver webDriver;

    public BasePage(WebDriver webDriver) {
        this.webDriver = webDriver;
        this.wait = new WebDriverWait(webDriver, Duration.ofSeconds(30));
        this.shortWait = new WebDriverWait(webDriver, Duration.ofSeconds(3));
    }

    protected WebElement getVisibleElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected List<WebElement> getAllElements(By locator) {
       wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
       return webDriver.findElements(locator);
    }

    protected boolean shortCheckVisibleElement(By locator, String locatorNotFoundMessage) {
        try {
            shortWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (Exception e) {
            System.out.println(locatorNotFoundMessage);
            return false;
        }
    }

    protected void clickElement(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }
}
