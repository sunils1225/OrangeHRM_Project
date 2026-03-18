package com.orangehrm.test;

import org.testng.SkipException;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.ExtentManager;

public class DummyClass extends BaseClass {

	@Test
	public void DummyTest() {
		String title = getDriver().getTitle();
		//ExtentManager.logStep("verifying the title");--This has been implemented in TestListener
		SoftAssert softAssert = getSoftAssert();
		assert title.equals("OrangeHRM");
		System.out.println("Title is Passing:");
		// ExtentManager.logSkip("This case is skipped");
		// to skip the test, uncomment below line
		throw new SkipException("Skipping the test as part of Testing");	
	}
}
