package com.gitlab.rmarzec.task;

import com.gitlab.rmarzec.framework.page.youTube.YouTubeMainPage;
import com.gitlab.rmarzec.framework.page.youTube.YouTubeNavBarPage;
import com.gitlab.rmarzec.framework.page.youTube.YouTubeSearchResultPage;
import com.gitlab.rmarzec.framework.page.youTube.YoutubeCookiePage;
import com.gitlab.rmarzec.framework.utils.DriverFactory;
import com.gitlab.rmarzec.framework.model.YTTile;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;


public class Task4Test {

    private static final String YT_BASE_URL = "https://www.youtube.com";

    @Test
    public void Task4Test(){
        DriverFactory driverFactory = new DriverFactory();
        WebDriver webDriver = driverFactory.initDriver();

        webDriver.get(YT_BASE_URL);

        YoutubeCookiePage youtubeCookiePage = new YoutubeCookiePage(webDriver);
        youtubeCookiePage.clickAcceptCookieButton();

        YouTubeMainPage youTubeMainPage = new YouTubeMainPage(webDriver);
        String channelName = youTubeMainPage.goToShorts()
                .getChannelName();

        System.out.println(channelName);

        YouTubeNavBarPage youTubeNavBarPage = new YouTubeNavBarPage(webDriver);
        youTubeNavBarPage.goToMainPage();
        youTubeNavBarPage.searchByText("live");

        //Lista kafelkow
        List<YTTile> ytTileList = new YouTubeSearchResultPage(webDriver).get12YtTiles();

        ytTileList.stream().filter(x -> !x.getLength().contains("live")).forEach(System.out::println);
        
    }
}
