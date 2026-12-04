package com.sparta.pages;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.htmlunit.javascript.background.JavaScriptExecutor;
import org.openqa.selenium.JavascriptExecutor;

public class AboutUsPage extends PageObject {

    @FindBy(xpath = "//*[@id=\"videoModal\"]/div/div/div[3]/button")
    private WebElementFacade closeBtn;

    @FindBy(className = "vjs-control-text")
    private WebElementFacade video;

    @FindBy(xpath = "//*[@id=\"videoModal\"]/div/div/div[2]")
    private WebElementFacade aboutUsPage;

    public void closePage(){
        closeBtn.waitUntilClickable().click();
    }
    public void watchVideo(){
        video.waitUntilClickable().click();
    }

    public boolean isVideoPlaying() {

        JavascriptExecutor js = (JavascriptExecutor) getDriver();

        Double startTime = (Double) js.executeScript(
                "return arguments[0].currentTime;",
                video);

        waitABit(2000);

        Double endTime = (Double) js.executeScript(
                "return arguments[0].currentTime;",
                video);

        return endTime > startTime;
    }

    public boolean isPageVisible(){
        return !aboutUsPage.isVisible();
    }
}
