package com.sparta.steps;

import com.sparta.pages.ContactPage;
import com.sparta.pages.HomePage;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import org.hamcrest.Matchers;

import static org.hamcrest.MatcherAssert.assertThat;

public class ContactStepDefs {
    @Managed
    HomePage homePage;
    ContactPage contactPage;



    @Given("i have clicked contacts")
    public void iHaveClickedContacts() {
        homePage.open();
        contactPage.navToContactForm();
    }

    @When("i enter my {string} {string} and {string}")
    public void iEnterMyEmailNameAndMessage(String email, String name, String message) {
        contactPage.formContents(email, name, message);
    }

    @And("click submit")
    public void clickSubmit() {
        contactPage.submitForm();
    }

    @When("i click the close button")
    public void iClickTheCloseButton() {
        contactPage.closeForm();
    }

    @Then("an alert should appear")
    public void anAlertShouldAppear() {
        assertThat(contactPage.getAlertMessage(), Matchers.is("Thanks for the message!!"));
        contactPage.acceptAlert();
    }

    @Then("the form should disappear")
    public void theFormShouldDisappear() {
        assertThat(contactPage.isFormPresent(), Matchers.is(true));
    }
}
