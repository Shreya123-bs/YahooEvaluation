package com.step;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.page.YahooLoginPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StaySignedInStep {
    WebDriver driver;
    YahooLoginPage yahoo;
    
    @Given("user is on the Yahoo login page")
    public void user_is_on_the_yahoo_login_page() {
    	 driver = new ChromeDriver();
    	 driver.get("https://login.yahoo.com/");
    	 yahoo = new YahooLoginPage(driver);
    }

    @When("user enters username {string}")
    public void user_enters_username(String username) {
		yahoo.enterUsername(username);
    }

    @When("user selects the Stay Signed In checkbox")
    public void user_selects_the_stay_signed_in_checkbox() {
    	yahoo.selectStaySignedIn();
    }

    @When("user clicks on Next button")
    public void user_clicks_on_next_button() {
    	yahoo.clickNext();
    }

    @Then("Stay Signed In option should be selected")
    public void stay_signed_in_option_should_be_selected() {
    	System.out.println("Stay Signed In option should be selected");
    	        driver.quit();

    }
}
