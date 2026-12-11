package com.sparta.steps.cartStepDefs;

import com.sparta.pages.CartPage;
import com.sparta.pages.HomePage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.hamcrest.Matchers;

import static org.hamcrest.MatcherAssert.assertThat;

public class AddToCartStepDefs {
    HomePage homePage;
    CartPage cartPage;

    @Given("i have clicked on an item")
    public void iHaveClickedOnAnItem() {
        homePage.open();
        homePage.clickProduct("Samsung galaxy s6");
    }

    @Given("i have added an item to my cart")
    public void iHaveAddedAnItemToMyCart() {
        homePage.open();
        homePage.clickProduct("Samsung galaxy s6");
        cartPage.addToCart();
     }

    @And("i navigate to the cart page")
    public void iNavigateToTheCartPage() {
        homePage.navToCart();
    }

    @When("i click the add to cart button")
    public void iClickTheAddToCartButton() {
        cartPage.addToCart();
    }

    @When("i click delete")
    public void iClickDelete() {
        cartPage.removeFromCart();
    }

    @Then("i should see a successfully added alert")
    public void iShouldSeeASuccessfullyAddedAlert() {
        assertThat(cartPage.getAlertMessage(), Matchers.is("Product added"));
        cartPage.acceptAlert();
    }

    @Then("the item should no longer be in my cart")
    public void theItemShouldNoLongerBeInMyCart() {
        assertThat(cartPage.isProductInCart(), Matchers.is(false));
    }

}
