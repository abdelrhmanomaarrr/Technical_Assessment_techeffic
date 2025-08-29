package org.example;

import org.example.base.BaseTest;
import org.example.pages.HomePage;
import org.example.pages.SignupPage;
import org.example.pages.AccountPage;
import org.example.utils.ExtentReportManager;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import com.aventstack.extentreports.Status;

@Epic("User Management")
@Feature("User Registration")
public class SignupTest extends BaseTest {

    @Test
    @Story("Complete user signup and logout flow")
    @Description("Test complete user registration process and then logout")
    public void testCompleteSignupAndLogout() {
        ExtentReportManager.getTest().log(Status.INFO, "Starting signup test with unique user data");

        // Initialize page objects
        HomePage homePage = new HomePage(getDriver(), getWait());
        SignupPage signupPage = new SignupPage(getDriver(), getWait());
        AccountPage accountPage = new AccountPage(getDriver(), getWait());

        // Generate unique email using timestamp to avoid "Email already exists" error
        long timestamp = System.currentTimeMillis();
        String name = "testuser" + timestamp;
        String email = "testuser" + timestamp + "@example.com";
        String password = "password123";
        String firstName = "John";
        String lastName = "Doe";
        String company = "Test Company";
        String address = "123 Test Street";
        String address2 = "Apt 1";
        String country = "United States";
        String state = "California";
        String city = "Los Angeles";
        String zipcode = "90210";
        String mobile = "1234567890";

        ExtentReportManager.getTest().log(Status.INFO, "Generated test data - Email: " + email + ", Name: " + name);

        try {
            // Step 1: Navigate to signup page
            ExtentReportManager.getTest().log(Status.INFO, "Step 1: Navigating to signup page");
            homePage.clickSignupLogin();
            ExtentReportManager.getTest().log(Status.PASS, "Successfully navigated to signup page");

            // Step 2: Enter name and email for signup
            ExtentReportManager.getTest().log(Status.INFO, "Step 2: Entering name and email for signup");
            signupPage.enterNameAndEmail(name, email);
            ExtentReportManager.getTest().log(Status.PASS, "Successfully entered name and email");

            // Step 3: Fill registration form
            ExtentReportManager.getTest().log(Status.INFO, "Step 3: Filling registration form with user details");
            signupPage.fillRegistrationForm(
                password,
                firstName,
                lastName,
                company,
                address,
                address2,
                country,
                state,
                city,
                zipcode,
                mobile
            );
            ExtentReportManager.getTest().log(Status.PASS, "Successfully filled registration form");

            // Step 4: Create account
            ExtentReportManager.getTest().log(Status.INFO, "Step 4: Creating account");
            signupPage.clickCreateAccount();
            ExtentReportManager.getTest().log(Status.PASS, "Successfully clicked create account button");

            // Step 5: Verify account creation
            ExtentReportManager.getTest().log(Status.INFO, "Step 5: Verifying account creation");
            Assert.assertTrue(accountPage.isAccountCreatedMessageDisplayed(),
                "Account created message should be displayed");
            ExtentReportManager.getTest().log(Status.PASS, "Account created message is displayed successfully");

            // Step 6: Continue to logged-in state
            ExtentReportManager.getTest().log(Status.INFO, "Step 6: Continuing to logged-in state");
            accountPage.clickContinue();
            ExtentReportManager.getTest().log(Status.PASS, "Successfully continued to home page after account creation");

            // Step 7: Verify user is logged in
            ExtentReportManager.getTest().log(Status.INFO, "Step 7: Verifying user is logged in");
            Assert.assertTrue(homePage.isLogoutLinkVisible(),
                "User should be logged in and logout link should be visible");
            ExtentReportManager.getTest().log(Status.PASS, "User is successfully logged in - logout link is visible");

            // Step 8: Logout from the website
            ExtentReportManager.getTest().log(Status.INFO, "Step 8: Logging out from the website");
            homePage.clickLogout();
            ExtentReportManager.getTest().log(Status.PASS, "Successfully logged out from the website");

            // Additional verification: Check that signup/login link is visible again
            ExtentReportManager.getTest().log(Status.INFO, "Additional verification: Checking signup/login link availability");
            Thread.sleep(2000); // Brief wait for page transition
            homePage.clickSignupLogin(); // This should be available after logout
            ExtentReportManager.getTest().log(Status.PASS, "Signup/Login link is accessible after logout - Test completed successfully");

        } catch (Exception e) {
            ExtentReportManager.getTest().log(Status.FAIL, "Test failed with exception: " + e.getMessage());
            ExtentReportManager.getTest().addScreenCaptureFromBase64String(captureScreenshot(), "Test Failure Screenshot");
            Assert.fail("Test failed: " + e.getMessage());
        }
    }
}
