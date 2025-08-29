package org.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import io.qameta.allure.Step;

public class SignupPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Signup form elements
    @FindBy(xpath = "//input[@data-qa='signup-name']")
    private WebElement nameField;

    @FindBy(xpath = "//input[@data-qa='signup-email']")
    private WebElement emailField;

    @FindBy(xpath = "//button[@data-qa='signup-button']")
    private WebElement signupButton;

    // Registration form elements
    @FindBy(id = "id_gender1")
    private WebElement genderMr;

    @FindBy(id = "id_gender2")
    private WebElement genderMrs;

    @FindBy(xpath = "//input[@data-qa='password']")
    private WebElement passwordField;

    @FindBy(xpath = "//select[@data-qa='days']")
    private WebElement dayDropdown;

    @FindBy(xpath = "//select[@data-qa='months']")
    private WebElement monthDropdown;

    @FindBy(xpath = "//select[@data-qa='years']")
    private WebElement yearDropdown;

    @FindBy(xpath = "//input[@data-qa='first_name']")
    private WebElement firstNameField;

    @FindBy(xpath = "//input[@data-qa='last_name']")
    private WebElement lastNameField;

    @FindBy(xpath = "//input[@data-qa='company']")
    private WebElement companyField;

    @FindBy(xpath = "//input[@data-qa='address']")
    private WebElement addressField;

    @FindBy(xpath = "//input[@data-qa='address2']")
    private WebElement address2Field;

    @FindBy(xpath = "//select[@data-qa='country']")
    private WebElement countryDropdown;

    @FindBy(xpath = "//input[@data-qa='state']")
    private WebElement stateField;

    @FindBy(xpath = "//input[@data-qa='city']")
    private WebElement cityField;

    @FindBy(xpath = "//input[@data-qa='zipcode']")
    private WebElement zipcodeField;

    @FindBy(xpath = "//input[@data-qa='mobile_number']")
    private WebElement mobileNumberField;

    @FindBy(xpath = "//button[@data-qa='create-account']")
    private WebElement createAccountButton;

    public SignupPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    @Step("Enter name and email for signup")
    public void enterNameAndEmail(String name, String email) {
        wait.until(ExpectedConditions.visibilityOf(nameField));
        nameField.clear();
        nameField.sendKeys(name);
        emailField.clear();
        emailField.sendKeys(email);
        signupButton.click();
    }

    @Step("Fill registration form with user details")
    public void fillRegistrationForm(String password, String firstName, String lastName,
                                   String company, String address, String address2,
                                   String country, String state, String city,
                                   String zipcode, String mobile) {
        // Wait for registration form to load
        wait.until(ExpectedConditions.visibilityOf(passwordField));

        // Select gender
        genderMr.click();

        // Fill password
        passwordField.clear();
        passwordField.sendKeys(password);

        // Set date of birth
        Select daySelect = new Select(dayDropdown);
        daySelect.selectByValue("15");

        Select monthSelect = new Select(monthDropdown);
        monthSelect.selectByValue("6");

        Select yearSelect = new Select(yearDropdown);
        yearSelect.selectByValue("1990");

        // Fill personal information
        firstNameField.clear();
        firstNameField.sendKeys(firstName);

        lastNameField.clear();
        lastNameField.sendKeys(lastName);

        companyField.clear();
        companyField.sendKeys(company);

        addressField.clear();
        addressField.sendKeys(address);

        address2Field.clear();
        address2Field.sendKeys(address2);

        // Select country
        Select countrySelect = new Select(countryDropdown);
        countrySelect.selectByValue(country);

        stateField.clear();
        stateField.sendKeys(state);

        cityField.clear();
        cityField.sendKeys(city);

        zipcodeField.clear();
        zipcodeField.sendKeys(zipcode);

        mobileNumberField.clear();
        mobileNumberField.sendKeys(mobile);
    }

    @Step("Click create account button")
    public void clickCreateAccount() {
        wait.until(ExpectedConditions.elementToBeClickable(createAccountButton));
        createAccountButton.click();
    }
}
