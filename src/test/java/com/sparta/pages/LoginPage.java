package com.sparta.pages;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends PageObject {

    @FindBy(id = "loginusername")
    private WebElementFacade usernameField;

    @FindBy(id = "loginpassword")
    private WebElementFacade passwordField;

    @FindBy(id = "nameofuser")
    private WebElementFacade welcomeText;

    @FindBy(id = "logout2")
    private WebElementFacade logoutBtn;

    @FindBy(xpath = "//*[@id=\"logInModal\"]/div/div/div[3]/button[2]")
    private WebElementFacade loginBtn;

    @FindBy(xpath = "//*[@id=\"logInModal\"]/div/div/div[3]/button[1]")
    private WebElementFacade closeBtn;

    @FindBy(xpath = "//*[@id=\"logInModal\"]/div/div/div[2]")
    private WebElementFacade formBody;

    public void loginCredentials(String username, String password){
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
    public void login(){
        loginBtn.waitUntilClickable().click();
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
    public void logout(){
        logoutBtn.waitUntilClickable().click();
    }
    public boolean isFormPresent(){
        return !formBody.isVisible();
    }
    public String getWelcomeUsername(){
            welcomeText.waitUntilPresent();
        return welcomeText.getText();
    }
}
