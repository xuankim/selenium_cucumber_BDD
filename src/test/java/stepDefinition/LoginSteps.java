package stepDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;

public class LoginSteps {

    LoginPage loginPage = new LoginPage();

   @Given("user navigates to the login page")
    public void navigateToLoginPage() {
       loginPage.navigateToLoginPages();
    }

    @When("user enters {string} and {string}")
    public void userEntersInvalidUsernameAndPassword(String email, String password ) {
        loginPage.senkeys_email(email);
        loginPage.senkeys_password(password);
    }
    @And("clicks the login button")
    public void clicksTheLoginButton() {
        loginPage.loginButton();
    }

    @Then("user should see {string}")
    public void userShouldSeeAnErrorMessage(String message) {
        loginPage.verifyAfterLogin(message);
    }
//    @After
//    public void tearDown() {
//        if (driver != null) {
//            driver.quit();
//        }
//    }


}
