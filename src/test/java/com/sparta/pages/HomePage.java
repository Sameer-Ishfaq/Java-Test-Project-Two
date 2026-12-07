package com.sparta.pages;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import net.thucydides.core.annotations.findby.By;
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

    @FindBy(linkText = "Phones")
    private WebElementFacade phoneLink;

    @FindBy(linkText = "Laptops")
    private WebElementFacade laptopLink;

    @FindBy(linkText = "Monitors")
    private WebElementFacade monitorLink;

    @FindBy(xpath = "/html/body")
    private WebElementFacade background;

    @FindBy(className = "carousel-control-next-icon")
    private WebElementFacade next;

    @FindBy(className = "carousel-control-prev-icon")
    private WebElementFacade prev;

    @FindBy(xpath = "//*[@id=\"carouselExampleIndicators\"]/div/div[1]/img\n")
    private WebElementFacade caroselImageOne;

    @FindBy(xpath = "//*[@id=\"carouselExampleIndicators\"]/div/div[2]/img\n")
    private WebElementFacade caroselImageTwo;

    @FindBy(xpath = "//*[@id=\"carouselExampleIndicators\"]/div/div[3]/img\n")
    private WebElementFacade caroselImageThree;

    @FindBy(linkText = "Samsung galaxy s6")
    private WebElementFacade samsungGalaxyS6;

    @FindBy(linkText = "Sony vaio i5")
    private WebElementFacade sonyVaioI5;

    @FindBy(linkText = "Apple monitor 24")
    private WebElementFacade appleMonitor24;

    @FindBy(id = "cat")
    private WebElementFacade categories;

    @FindBy(id = "nava")
    private WebElementFacade productLogo;

    private String home = "https://www.demoblaze.com/index.html";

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
    public void navToPhones(){
        phoneLink.click();
    }
    public void navToLaptops(){
        laptopLink.click();
    }
    public void navToMonitors(){
        monitorLink.click();
    }
    public void navToCategories(){
        categories.click();
    }
    public void clickProductLogo(){
        productLogo.click();
    }
    public boolean isOnPhonePage(){
        samsungGalaxyS6.waitUntilVisible();
        return samsungGalaxyS6.isVisible();

    }
    public boolean isOnLaptopPage(){
        sonyVaioI5.waitUntilVisible();
        return sonyVaioI5.isVisible();
    }
    public boolean isOnMonitorPage(){
        appleMonitor24.waitUntilVisible();
        return appleMonitor24.isVisible();

    }
    public void nextCaroselImg(){
        next.click();
    }
    public void prevCaroselImg(){
        prev.click();
    }
    public boolean doesCaroselWork(){
        //returns true
        return caroselImageOne.isVisible()||caroselImageTwo.isVisible()||caroselImageThree.isVisible();
    }

    public void clickProduct(String productName){

        WebElementFacade product = find(By.linkText(productName));
        //evaluateJavascript("arguments[0].scrollIntoView(true);", product);
        product.waitUntilVisible();
        product.click();
    }


    public String getHomePage() {
        return home;
    }
}
