package com.gitlab.rmarzec.task;

import com.gitlab.rmarzec.framework.page.google.GoogleCookiePopupPage;
import com.gitlab.rmarzec.framework.page.google.GoogleMainPage;
import com.gitlab.rmarzec.framework.page.w3Schools.TryItYourselfPage;
import com.gitlab.rmarzec.framework.page.w3Schools.W3CookiePopupPage;
import com.gitlab.rmarzec.framework.page.w3Schools.W3MainPage;
import com.gitlab.rmarzec.framework.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Arrays;

public class Task3Test {

    private static final String GOOGLE_BASE_URL = "https://www.google.com";
    private static final String W3_URL = "https://www.w3schools.com/tags/tag_select.asp";

    @Test
    public void Task3Test() {

        DriverFactory driverFactory = new DriverFactory();
        WebDriver webDriver = driverFactory.initDriver();
        webDriver.get(GOOGLE_BASE_URL);

        GoogleCookiePopupPage googleCookiePopupPage = new GoogleCookiePopupPage(webDriver);
        googleCookiePopupPage.clickAcceptCookieButton();

        String textToFind = "HTML select tag - W3Schools";
        GoogleMainPage googleMainPage = new GoogleMainPage(webDriver);

        googleMainPage.findByLuckyGuess(textToFind);

        String expectedTitle = "HTML select tag";

        if(!webDriver.getTitle().equals(expectedTitle)) webDriver.get(W3_URL);

        W3CookiePopupPage w3CookiePopupPage = new W3CookiePopupPage(webDriver);
        w3CookiePopupPage.clickAcceptCookieButton();

        TryItYourselfPage tryItYourselfPage = new W3MainPage(webDriver).clickTryItYourselfButton();

        ArrayList<String> tabs = new ArrayList<String>(webDriver.getWindowHandles());
        webDriver.switchTo().window(tabs.get(1));

        WebElement iFrameElement = tryItYourselfPage.getIFrame();
        WebDriver alternateDriver = webDriver.switchTo().frame(iFrameElement);

        TryItYourselfPage tryItYourselfPageAlternate = new TryItYourselfPage(alternateDriver);
        String h1FrameText = tryItYourselfPageAlternate.getH1IframeHeaderText();

        System.out.println(h1FrameText);
        String carValue = "opel";
        String[] carValues = tryItYourselfPageAlternate.selectAndGetDemandedCarValues(carValue);

        for (String car : carValues) {
            System.out.println(car);
        }
    }
}
