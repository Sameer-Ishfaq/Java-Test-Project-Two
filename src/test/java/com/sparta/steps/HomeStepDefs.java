package com.sparta.steps;

import com.sparta.pages.HomePage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.hamcrest.Matchers;

import static org.hamcrest.MatcherAssert.assertThat;

public class HomeStepDefs {
    HomePage homePage;

    @Given("i am on the home page")
    public void iAmOnTheHomePage() {
        homePage.open();
    }
    @Given("i am on the cart page")
    public void iAmOnTheCartPage() {
        homePage.open();
        homePage.navToCart();
    }

    @When("i click phones")
    public void iClickPhones() {
        homePage.navToPhones();
    }

    @When("i click laptops")
    public void iClickLaptops() {
        homePage.navToLaptops();

    }

    @When("i click monitors")
    public void iClickMonitors() {
        homePage.navToMonitors();

    }
    @When("i click categories")
    public void iClickCategories() {
        homePage.navToCategories();
    }
    @When("i click the product logo")
    public void iClickTheProductLogo() {
        homePage.clickProductLogo();
    }

    @Then("i should be directed to the phones page")
    public void iShouldBeDirectedToThePhonesPage() {
        assertThat(homePage.isOnPhonePage(), Matchers.is(true));
    }

    @Then("i should be directed to the laptops page")
    public void iShouldBeDirectedToTheLaptopsPage() {
        assertThat(homePage.isOnLaptopPage(), Matchers.is(true));
    }

    @Then("i should be directed to the monitors page")
    public void iShouldBeDirectedToTheMonitorsPage() {
        assertThat(homePage.isOnMonitorPage(), Matchers.is(true));
    }

    @Then("i should be taken to the home page")
    public void iShouldBeTakenToTheHomePage() {
        assertThat(homePage.getHomePage(), Matchers.is("https://www.demoblaze.com/index.html"));
    }

    @When("i click on any of the {string}")
    public void iClickOnAnyOfThe(String arg0) {
       // homePage.clickProduct("Samsung galaxy s6");
        homePage.clickProduct("Sony vaio i5");
    }

    @Then("i should be taken to their respective locations")
    public void iShouldBeTakenToTheirRespectiveLocations() {
     //   assertThat(homePage.getDriver().getCurrentUrl(), Matchers.is("https://demoblaze.com/prod.html?idp_=1"));
        assertThat(homePage.getDriver().getCurrentUrl(), Matchers.is("https://demoblaze.com/prod.html?idp_=8"));
    }
}
