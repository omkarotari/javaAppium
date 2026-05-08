package com.qa.pages;


import com.google.common.collect.ImmutableMap;
import com.qa.utils.utils.TestUtils;
import io.appium.java_client.ios.PerformsTouchID;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

public class SettingsPage extends BasePage {
	TestUtils utils = new TestUtils();
	
	@AndroidFindBy (accessibility="test-LOGOUT") 
	@iOSXCUITFindBy (id = "test-LOGOUT")
	private WebElement logoutBtn;
	
	public LoginPage pressLogoutBtn() {
		click(logoutBtn, "press Logout button");
		utils.log().info("Logout button pressed");
		return new LoginPage();
	}



}
