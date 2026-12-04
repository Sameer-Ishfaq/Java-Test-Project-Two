package com.sparta.steps;

import com.sparta.pages.HomePage;
import com.sparta.pages.SignupPage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.hamcrest.Matchers;

import static org.hamcrest.MatcherAssert.assertThat;

public class SignUpStepDefs {
    HomePage homepage;
    SignupPage signupPage;


    @Given("i am on the sign up page")
    public void iAmOnTheSignUpPage() {
        homepage.open();
        homepage.navToSignUp();
    }

    @When("i enter my {string} and {string}")
    public void iEnterMyAnd(String username, String password) {

        signupPage.signUpCredentials(username, password);
    }

    @When("i enter an existing {string} and {string}")
    public void iEnterAnExistingAnd(String username, String password) {
        signupPage.signUpCredentials(username, password);
    }

    @When("i click the close button in the form")
    public void iClickTheCloseButtonInTheForm() {

        signupPage.closeForm();

    }

    @And("click sign up")
    public void clickSignUp() {

        signupPage.clickSignUp();
    }

    @Then("i should see a successful account creation alert")
    public void iShouldSeeASuccessfulAccountCreationAlert() {
        assertThat(signupPage.getAlertMessage(), Matchers.is("Sign up successful."));
        signupPage.acceptAlert();
    }

    @Then("i should see an alert to say account already exists")
    public void iShouldSeeAnAlertToSayAccountAlreadyExists() {
        assertThat(signupPage.getAlertMessage(), Matchers.is("This user already exist."));
        signupPage.acceptAlert();
    }

    @Then("the form should not be visible")
    public void theFormShouldNotBeVisible() {
        assertThat(signupPage.isFormPresent(), Matchers.equalTo(false));
    }
}
