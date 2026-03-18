package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.base.BaseClass;

public class LoginPage {

	private ActionDriver actionDriver;
	//Define locater using By class
	private By UserNamefield = By.xpath("//input[@name='username']");
	private By PasswordField = By.xpath("//input[@name='password']");
	private By LoginButton = By.xpath("//button[@type='submit']");
	private By errorMessage = By.xpath("//p[text()='Invalid credentials']/preceding-sibling::i");
	
	//Initialize the ActionDriver object by passing WebDriver instance
	/*
	 * public LoginPage(WebDriver driver) { this.actionDriver=new
	 * ActionDriver(driver); }
	 */
	
	public LoginPage(WebDriver driver) {
		this.actionDriver = BaseClass.getActionDriver();
	}
	//Method to perform login
	public void loginTest(String username, String password) {
		actionDriver.enterText(UserNamefield, username);
		actionDriver.enterText(PasswordField, password);
	}
	
	public void login() {
		actionDriver.click(LoginButton);
		
	}
	
	//Method to check error message 
	public boolean isErrorMessageDisplay() {
		return actionDriver.isDisplayed(errorMessage);
	}
	
	//Method to get the text from the Error Message
	public String gerErrorMessage() {
		return actionDriver.getText(errorMessage);
	}
	
	//Verify if error is correct or not
	public boolean verifyErrorMEssage(String ExpectedError) {
		return actionDriver.compareText(errorMessage, ExpectedError);
	}
}
