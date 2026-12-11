package com.sparta.steps.homeStepDefs;

import com.sparta.pages.HomePage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.hamcrest.Matchers;

import static org.hamcrest.MatcherAssert.assertThat;

public class carouselStepDefs {
        HomePage homePage;

    @When("i click the next arrow on the carousel")
    public void iClickTheNextArrowOnTheCarousel() {
        homePage.nextCaroselImg();
    }

    @When("i click the previous arrow on the carousel")
    public void iClickThePreviousArrowOnTheCarousel() {
        homePage.prevCaroselImg();
    }

    @Then("i should see the next image")
    public void iShouldSeeTheNextImage() {
        assertThat(homePage.doesCaroselWork(), Matchers.is(true));
    }

    @Then("i should see the previous image")
    public void iShouldSeeThePreviousImage() {
        assertThat(homePage.doesCaroselWork(), Matchers.is(true));
    }
}
