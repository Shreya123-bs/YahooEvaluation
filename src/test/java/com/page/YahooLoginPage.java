package com.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class YahooLoginPage {
    WebDriver driver;

    @FindBy(id = "login-username")
    WebElement usernameField;

    @FindBy(name = "persistent")
    WebElement staySignedInCheckbox;

    @FindBy(id = "login-signin")
    WebElement nextButton;

    public YahooLoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void enterUsername(String username) {
        usernameField.sendKeys(username);
    }

    public void selectStaySignedIn() {
        if (!staySignedInCheckbox.isSelected()) {
            staySignedInCheckbox.click();
        }
    }

    public boolean isStaySignedInSelected() {
        return staySignedInCheckbox.isSelected();
    }

    public void clickNext() { 
    	
    	
        nextButton.click();
    }
}