package com.sparta.steps;

import com.sparta.pages.HomePage;
import com.sparta.pages.LoginPage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.hamcrest.Matchers;

import static org.hamcrest.MatcherAssert.assertThat;

public class LoginSetpDefs {
    HomePage homePage;
    LoginPage loginPage;

    @Given("i am on the login page")
    public void iAmOnTheLoginPage() {
    homePage.open();
    homePage.navToLogin();
    }

    @When("i enter a {string} and {string} that already exists")
    public void iEnterAAndThatAlreadyExists(String username, String password) {
        loginPage.loginCredentials(username,password);
    }

    @When("i enter the valid username {string}")
    public void iEnterTheValidUsernameJohnsmith(String validUsername) {
        loginPage.enterUsername(validUsername);
    }

    @When("i enter an invalid {string} and invalid {string}")
    public void iEnterAnInvalidAndInvalid(String username, String password) {
        loginPage.loginCredentials(username, password);
    }

    @When("i click close")
    public void iClickClose() {
        loginPage.closeForm();
    }

    @And("i enter an invalid password {string}")
    public void iEnterAnInvalidPassword(String invalidPassword) {

        loginPage.enterPassword(invalidPassword);
    }

    @And("click login")
    public void clickLogin() {
        loginPage.login();
    }

    @Then("i should see welcome {string} in the navbar")
    public void iShouldSeeWelcomeInTheNavbar(String username) {
        assertThat(loginPage.getWelcomeUsername(), Matchers.is("Welcome" + username));
        loginPage.logout();
    }

    @Then("i should see an alert saying wrong password")
    public void iShouldSeeAnAlertSayingWrongPassword() {
        assertThat(loginPage.getAlertMessage(), Matchers.is("Wrong password."));
        loginPage.acceptAlert();
    }

    @Then("i should see an alert saying the user doesnt exist")
    public void iShouldSeeAnAlertSayingTheUserDoesntExist() {
        assertThat(loginPage.getAlertMessage(), Matchers.is("User does not exist."));
        loginPage.acceptAlert();
    }

    @Then("the form should no longer be visible")
    public void theFormShouldNoLongerBeVisible() {
        assertThat(loginPage.isFormPresent(), Matchers.equalTo(false));
    }
}
