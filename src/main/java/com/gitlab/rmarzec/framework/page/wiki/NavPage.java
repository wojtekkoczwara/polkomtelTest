package com.gitlab.rmarzec.framework.page.wiki;

import com.gitlab.rmarzec.framework.page.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class NavPage extends BasePage {

    private final By selectLanguageDropdown = By.id("p-lang-btn");
    private final By languageListPosition = By.cssSelector(".interlanguage-link");

    private By getSpecificLanguage(String languageName) {
        return By.cssSelector(String.format("[title=%s]", languageName));
    }

    public NavPage(WebDriver webDriver) {
        super(webDriver);
    }

    public void clickSelectLanguageDropdown() {
       clickElement(selectLanguageDropdown);
    }

    public List<String> getAllLanguageStrings() {
        return getAllElements(languageListPosition)
                .stream()
                .map(WebElement::getText).collect(Collectors.toList());
    }

    public void clickSpecificLanguage(String language) {
        clickElement(getSpecificLanguage(language));
    }
}
