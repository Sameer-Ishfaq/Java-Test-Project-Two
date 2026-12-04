package com.sparta.pages;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SignupPage extends PageObject {

    @FindBy(id = "sign-username")
    private WebElementFacade usernameField;

    @FindBy(id = "sign-password")
    private WebElementFacade passwordField;

    @FindBy(xpath = "//*[@id=\"signInModal\"]/div/div/div[3]/button[2]")
    private WebElementFacade signUpBtn;

    @FindBy(xpath = "//*[@id=\"signInModal\"]/div/div/div[3]/button[1]")
    private WebElementFacade closeBtn;

    @FindBy(xpath = "//*[@id=\"signInModal\"]/div/div/div[2]")
    private WebElementFacade formBody;

    public void signUpCredentials(String username, String password){
        formBody.waitUntilVisible();
        enterUsername(username);
        enterPassword(password);
    }

    public void enterUsername(String username){

        usernameField.type(username);
    }
    public void enterPassword(String password){

        passwordField.type(password);
    }
    public void clickSignUp(){
        signUpBtn.waitUntilVisible().waitUntilClickable().click();
    }
    public void closeForm(){

        closeBtn.waitUntilClickable().click();
    }
    public String getAlertMessage(){
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(3));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        return alert.getText();

    }

    public void acceptAlert(){
        Alert alert = getDriver().switchTo().alert();
        alert.accept();
    }

    public boolean isFormPresent(){
        return !formBody.isVisible();
    }
}
