package com.sparta.pages;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;

@DefaultUrl("https://demoblaze.com/")
public class HomePage extends PageObject {
    @FindBy(name = "card-img-top img-fluid")
    private WebElementFacade samsungGalaxyPhone;

}
