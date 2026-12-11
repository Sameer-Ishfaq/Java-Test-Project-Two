package com.sparta.pages;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import net.thucydides.core.annotations.findby.By;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage extends PageObject {

    @FindBy(linkText = "Add to cart")
    private WebElementFacade addToCartBtn;
    @FindBy(linkText = "Delete")
    private WebElementFacade deleteBtn;
    //*[@id="page-wrapper"]/div/div[1]/div



    public void addToCart(){
        addToCartBtn.waitUntilClickable().click();
    }
    public void removeFromCart(){
        deleteBtn.waitUntilClickable().click();
    }
    public boolean isProductInCart(){

        return !getDriver().findElement(By.linkText("Delete")).isDisplayed();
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

}
