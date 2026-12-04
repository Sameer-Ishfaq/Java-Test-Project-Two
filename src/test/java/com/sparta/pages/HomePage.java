package com.sparta.pages;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.WebElement;

@DefaultUrl("https://demoblaze.com/")
public class HomePage extends PageObject {

    @FindBy(id = "signin2")
    private WebElementFacade signUpLink;

    @FindBy(linkText = "Contact")
    private WebElement contactLink;

    @FindBy(id = "login2")
    private WebElementFacade loginLink;

    @FindBy(linkText = "About us")
    private WebElementFacade aboutUsLink;

    @FindBy(id = "cartur")
    private WebElementFacade cartLink;

    public void navToSignUp(){
        signUpLink.click();
    }
    public void navToContactForm(){
        contactLink.click();
    }
    public void navToLogin(){
        loginLink.click();
    }
    public void navToAboutUs(){
        aboutUsLink.click();
    }
    public void navToCart(){
        cartLink.click();
    }


}
