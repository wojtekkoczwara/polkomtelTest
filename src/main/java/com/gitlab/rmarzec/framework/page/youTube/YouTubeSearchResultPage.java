package com.gitlab.rmarzec.framework.page.youTube;

import com.gitlab.rmarzec.framework.model.YTTile;
import com.gitlab.rmarzec.framework.page.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

public class YouTubeSearchResultPage extends BasePage {

    private final By videoContainer = By.xpath("//ytd-video-renderer");
    private final By channelName = By.id("channel-name");
    private final By channelTitle = By.id("video-title");
    private final By timeText = By.cssSelector(".yt-badge-shape__text");
    private final By liveBadge = By.cssSelector(".badge-style-type-live-now-alternate");

    public YouTubeSearchResultPage(WebDriver webDriver) {
        super(webDriver);
    }

    public List<YTTile> get12YtTiles() {
        List<WebElement> webElements = getAllElements(videoContainer).stream().limit(12).collect(Collectors.toList());
        List<YTTile> ytTiles = webElements.stream().map(webElement -> {
            YTTile ytTile = new YTTile(webElement.findElement(channelTitle).getText(), webElement
                    .findElement(channelName).findElement(By.tagName("a")).getAttribute("outerText"));

            try {
                webElement.findElement(liveBadge);
                ytTile.setLength("live");
            } catch (Exception e) {
                System.out.println("element not live");
                String timeString = webElement.findElement(timeText).getText();
                ytTile.setLength(timeString);
            }
            return ytTile;
        }).collect(Collectors.toList());
        return ytTiles;
    }
}
