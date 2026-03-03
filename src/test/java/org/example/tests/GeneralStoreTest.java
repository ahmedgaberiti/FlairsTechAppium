package org.example.tests;

import org.example.base.BaseTest;
import org.example.models.GeneralStoreTestData;
import org.example.pages.CartPage;
import org.example.pages.LandingPage;
import org.example.pages.ProductListPage;
import org.example.utils.JsonDataProvider;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GeneralStoreTest extends BaseTest {

    @Test(dataProvider = "generalStoreData", dataProviderClass = JsonDataProvider.class)
    public void shouldAddProductToCartAndVerify(GeneralStoreTestData data) {
        LandingPage landingPage = new LandingPage(getDriver());

        landingPage
                .selectCountry(data.getCountry())
                .enterName(data.getName())
                .selectGender(data.getGender());

        ProductListPage productListPage = landingPage.tapLetsShop();

        productListPage.addProductToCartByName(data.getProductName());

        CartPage cartPage = productListPage.goToCart();

        String actualProductName = cartPage.getFirstCartProductName();
        Assert.assertEquals(actualProductName, data.getProductName(), "Product name in cart did not match expected.");
    }
}

