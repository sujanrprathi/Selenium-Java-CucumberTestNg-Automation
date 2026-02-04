package stepdefinitions;

import drivers.DriverFactory;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.LoginPage;

public class LoginSteps {
    private LoginPage loginPage = new LoginPage(DriverFactory.getDriver());

    @When("user logs in with username {string} and password {string}")
    public void login(String user, String pass) {
        loginPage.login(user, pass);
    }

    @Then("dashboard should be displayed")
    public void dashboardDisplayed() {
        Assert.assertTrue(DriverFactory.getDriver().getPageSource().contains("Accounts Overview"));
    }

}
