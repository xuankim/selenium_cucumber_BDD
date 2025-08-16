package stepDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.DocumentPage;
import pages.LoginPage;


public class DocumentPagei {

    DocumentPage documentPage = new DocumentPage();
    LoginPage loginPage = new LoginPage();
    @Given("user logs in successfully")
    public void userNavigatesToTheLoginPage() {
        loginPage.senkeys_email("admin@example.com");
        loginPage.senkeys_password("1");
        loginPage.loginButton();
        loginPage.verifyAfterLogin("Hello world!");
    }

    @And("user click on Document in side bar")
    public void userClickOnDocumentInSideBar() {
        documentPage.ClickDocumenttab();
    }

    @Then("a folders and a notes should be displayed")
    public void aFoldersAndANotesShouldBeDisplayed() {
        documentPage.VerifyContentDocumentPage();
    }

    @When("user input new note")
    public void inputNewNote() {
        documentPage.inputNewnote();
        documentPage.pressEnter();
    }

    @Then("Name new note should be display below list note")
    public void NameNewNoteShouldBeDisplayBelowListNote() {
        documentPage.verifyListNote();
    }

}
