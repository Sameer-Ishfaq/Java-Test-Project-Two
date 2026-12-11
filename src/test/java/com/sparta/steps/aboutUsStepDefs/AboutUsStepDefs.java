package com.sparta.steps.aboutUsStepDefs;

import com.sparta.pages.AboutUsPage;
import com.sparta.pages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.hamcrest.Matchers;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AboutUsStepDefs {
    HomePage homePage;
    AboutUsPage aboutUsPage;

    @Given("i am on the about us Page")
    public void iAmOnTheAboutUsPage() {
        homePage.open();
        homePage.navToAboutUs();
    }

    @When("i click anywhere on the video")
    public void iClickAnywhereOnTheVideo() {
        aboutUsPage.watchVideo();
    }

    @Then("the video should start playing")
    public void theVideoShouldStartPlaying() {
        assertTrue(aboutUsPage.isVideoPlaying());
    }

    @When("i press the close button")
    public void iPressTheCloseButton() {
        aboutUsPage.closePage();
    }

    @Then("the page should no longer be visible")
    public void thePageShouldNoLongerBeVisible() {
        assertThat(aboutUsPage.isPageVisible(), Matchers.equalTo(false));
    }
}
