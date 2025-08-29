package org.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import io.qameta.allure.Step;

public class HomePage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//a[contains(text(),'Signup / Login')]")
    private WebElement signupLoginLink;

    @FindBy(xpath = "//a[contains(text(),'Logout')]")
    private WebElement logoutLink;

    @FindBy(xpath = "//a[contains(text(),'Delete Account')]")
    private WebElement deleteAccountLink;

    @FindBy(xpath = "//b[contains(text(),'Account Created!')]")
    private WebElement accountCreatedMessage;

    public HomePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    @Step("Click on Signup/Login link")
    public void clickSignupLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(signupLoginLink));
        signupLoginLink.click();
    }

    @Step("Click on Logout link")
    public void clickLogout() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink));
        logoutLink.click();
    }

    @Step("Click on Delete Account link")
    public void clickDeleteAccount() {
        wait.until(ExpectedConditions.elementToBeClickable(deleteAccountLink));
        deleteAccountLink.click();
    }

    @Step("Verify user is logged in")
    public boolean isLogoutLinkVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOf(logoutLink));
            return logoutLink.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Verify account created message is displayed")
    public boolean isAccountCreatedMessageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(accountCreatedMessage));
            return accountCreatedMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
