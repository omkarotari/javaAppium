package com.qa.stepdef;

import com.qa.pages.LoginPage;
import com.qa.pages.ProductsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

public class LoginStepDef {
    @When("user clicks biometric button")
    public void userClickBiometricButton() throws InterruptedException {
        new LoginPage().clickBiometricButton();
    }

    @When("user touches finger")
    public void userTouchesFinger() throws InterruptedException {
        new LoginPage().touchFInger();
    }

    @When("I enter user name as {string}")
    public void iEnterUserNameAs(String string) throws InterruptedException {
        new LoginPage().enterUserName(string);
    }
    @When("I enter password as {string}")
    public void iEnterPasswordAs(String password) {
        new LoginPage().enterPassword(password);
    }
    @When("I login")
    public void iLogin() {
        new LoginPage().pressLoginBtn();
    }
    @Then("login should fail with an error {string}")
    public void loginShouldFailWithAnError(String errMsg) {
        Assert.assertEquals(new LoginPage().getErrTxt(), errMsg);
    }

    @Then("I should see Product page with title {string}")
    public void iShouldSeeProductPageWithTitle(String title) {
        Assert.assertEquals(new ProductsPage().getTitle(),title);
    }

}
