package com.orangehrm.test;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.HomePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utilities.DataProviders;
import com.orangehrm.utilities.ExtentManager;

public class LoginPageTestDDT extends BaseClass {
	private LoginPage loginpage;
	private HomePage homepage;

	@BeforeMethod
	public void setupPage() {
		loginpage = new LoginPage(getDriver());
		homepage = new HomePage(getDriver());
	}

	@Test(dataProvider="ValidLoginData", dataProviderClass = DataProviders.class)
	public void verifyValidLoginTest(String username, String password) {
		// ExtentManager.startTest("Valid ligin test");--This has been implemented in
		// TestListener
		System.out.println("Running testMethod1 on thread: " + Thread.currentThread().getId());
		ExtentManager.logStep("Navigating to Login Page entering username and password");
		loginpage.loginTest(username, password);
		loginpage.login();
		ExtentManager.logStep("Verifying Admin tab is visible or not");
		ExtentManager.logStep("Validation Successful"); //
		Assert.assertTrue(homepage.isAdminTabVisible(), "AdminTab should be visible");
		// after successful login"); homepage.logout();
		ExtentManager.logStep("Logged out Successfully!");
		staticWait(2);
	}

	@Test(dataProvider="InValidLoginData", dataProviderClass = DataProviders.class)
	public void verifyinvalidLoginTest(String username, String password) {
		// ExtentManager.startTest("Valid ligin test");--This has been implemented in
		// TestListener
		System.out.println("Running testMethod1 on thread: " + Thread.currentThread().getId());
		ExtentManager.logStep("Navigating to Login Page entering username and password");
		loginpage.loginTest(username, password);
		loginpage.login();
		String expectedErrorMessage = "Invalid credentials";
		Assert.assertTrue(loginpage.verifyErrorMEssage(expectedErrorMessage), "Test Failed: Invalid error message");
		ExtentManager.logStep("Validation Successful");
	}
}
