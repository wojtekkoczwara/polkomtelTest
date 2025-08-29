package com.gitlab.rmarzec.task;

import com.gitlab.rmarzec.framework.page.wiki.NavPage;
import com.gitlab.rmarzec.framework.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Task2Test {

    private static final String WIKI_BASE_URL = "https://pl.wikipedia.org/wiki/Wiki";

    @Test
    public void Task2Test(){
        DriverFactory driverFactory = new DriverFactory();
        WebDriver webDriver = driverFactory.initDriver();

        webDriver.get(WIKI_BASE_URL);
        NavPage navPage = new NavPage(webDriver);
        navPage.clickSelectLanguageDropdown();
        navPage.getAllLanguageStrings().forEach(System.out::println);

        String language = "English";
        navPage.clickSpecificLanguage(language);

        String expectedUrl = "https://en.wikipedia.org";
        Assert.assertTrue(webDriver.getCurrentUrl().contains(expectedUrl));

        webDriver.quit();
    }
}
