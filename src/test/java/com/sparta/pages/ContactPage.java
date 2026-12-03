package com.sparta.pages;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;


@DefaultUrl("https://demoblaze.com/")
public class ContactPage extends PageObject {

    @FindBy(id="recipient-email")
    private WebElementFacade recipientEmailField;

    @FindBy(id="recipient-name")
    private WebElementFacade recipientNameField;

    @FindBy(id="message-text")
    private WebElementFacade messageField;

    @FindBy(className="btn-primary")
    private WebElementFacade submitBtn;

    @FindBy(className="btn-secondary")
    private WebElementFacade closeFormBtn;

    @FindBy(linkText = "Contact")
    private WebElement contactLink;

    @FindBy(className = "modal-body")
    private WebElementFacade formBody;

    public void formContents(String email, String name, String message){
        enterEmail(email);
        enterName(name);
        enterMessage(message);
    }

    public void enterEmail(String email){
        recipientEmailField.type(email);
    }
    public void enterName(String name){
        recipientNameField.type(name);
    }
    public void enterMessage(String message){
        messageField.type(message);
    }
    public void submitForm(){
        submitBtn.waitUntilClickable().click();
    }
    public void closeForm(){
        closeFormBtn.click();
    }
    public void navToContactForm(){
        contactLink.click();
    }
    public String getAlertMessage(){
        Alert alert = getDriver().switchTo().alert();
        return alert.getText();
    }
    public void acceptAlert(){
        getAlert().accept();
    }
    public boolean isFormPresent(){
        return formBody.isVisible();
    }

}
