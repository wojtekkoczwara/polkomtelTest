package com.gitlab.rmarzec.framework.page.w3Schools;

import com.gitlab.rmarzec.framework.page.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;

public class TryItYourselfPage extends BasePage {

    private final By iframe = By.cssSelector("#iframeResult");
    private final By h1Header = By.tagName("h1");
    private final By carDropdownId = By.id("cars");

    public TryItYourselfPage(WebDriver webDriver) {
        super(webDriver);
    }

    public WebElement getIFrame() {
        return getVisibleElement(iframe);
    }

    public String getH1IframeHeaderText() {
        return getVisibleElement(h1Header).getText();
    }

    public String[] selectAndGetDemandedCarValues(String carValue) {
        Select select = new Select(getVisibleElement(carDropdownId));
        select.selectByValue(carValue);
        String[] carValues = new String[2];
        carValues[0] = select.getFirstSelectedOption().getText();
        carValues[1] = getVisibleElement(carDropdownId).getAttribute("value");
        return carValues;
    }
}
