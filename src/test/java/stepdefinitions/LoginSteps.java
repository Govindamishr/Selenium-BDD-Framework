package stepdefinitions;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import util.DriverFactory;

public class LoginSteps {
    WebDriver driver = DriverFactory.getDriver();

    @Given("user is on the login page")
    public void user_is_on_login_page() {
        driver.get("https://www.saucedemo.com/");
    }

    @When("user enters username {string} and password {string}")
    public void user_enters_credentials(String username, String password) {
        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
    }

    @When("clicks on login button")
    public void clicks_login_button() {
        driver.findElement(By.id("login-button")).click();
    }

    @Then("user should see homepage")
    public void user_should_see_homepage() {
        boolean isLogoVisible = driver.findElement(By.className("app_logo")).isDisplayed();
        assert isLogoVisible;
    }
}
