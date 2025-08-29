package org.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import io.qameta.allure.Step;

public class AccountPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//b[contains(text(),'Account Created!')]")
    private WebElement accountCreatedMessage;

    @FindBy(xpath = "//a[@data-qa='continue-button']")
    private WebElement continueButton;

    @FindBy(xpath = "//b[contains(text(),'Account Deleted!')]")
    private WebElement accountDeletedMessage;

    @FindBy(xpath = "//a[contains(text(),'Continue')]")
    private WebElement continueAfterDeleteButton;

    public AccountPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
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

    @Step("Click continue button after account creation")
    public void clickContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton));
        continueButton.click();
    }

    @Step("Verify account deleted message is displayed")
    public boolean isAccountDeletedMessageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(accountDeletedMessage));
            return accountDeletedMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Click continue button after account deletion")
    public void clickContinueAfterDelete() {
        wait.until(ExpectedConditions.elementToBeClickable(continueAfterDeleteButton));
        continueAfterDeleteButton.click();
    }
}
