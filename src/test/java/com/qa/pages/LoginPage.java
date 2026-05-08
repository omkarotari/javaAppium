package com.qa.pages;

import com.qa.utils.utils.DriverManager;
import com.qa.utils.utils.TestUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AuthenticatesByFinger;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage {
	TestUtils utils = new TestUtils();

	@AndroidFindBy (accessibility = "test-Username") 
	@iOSXCUITFindBy (id = "test-Username")
	private WebElement usernameTxtFld;

	@AndroidFindBy (accessibility = "test-Password") 
	@iOSXCUITFindBy (id = "test-Password")
	private WebElement passwordTxtFld;
	
	@AndroidFindBy (accessibility = "test-LOGIN") 
	@iOSXCUITFindBy (id = "test-LOGIN")
	private WebElement loginBtn;

	@AndroidFindBy(accessibility = "test-biometry")
	private WebElement biometricButton;
	
	@AndroidFindBy (xpath = "//android.view.ViewGroup[@content-desc=\"test-Error message\"]/android.widget.TextView") 
	@iOSXCUITFindBy (xpath = "//XCUIElementTypeOther[@name=\"test-Error message\"]/child::XCUIElementTypeStaticText")
	private WebElement errTxt;
//	AppiumDriver driver;
	public LoginPage(){
//		this.driver = new DriverManager().getDriver();
//		PageFactory.initElements(new AppiumFieldDecorator(this.driver), LoginPage.class);
	}

public LoginPage enterUserName(String username) throws InterruptedException {
	clear(usernameTxtFld);	
	sendKeys(usernameTxtFld, username, "login with " + username);
	return this;
}

public LoginPage enterPassword(String password) {
	clear(passwordTxtFld);
	sendKeys(passwordTxtFld, password, "password is " + password);
	return this;
}

public void clickBiometricButton() throws InterruptedException {
	click(biometricButton);
	Thread.sleep(2000);
}

public void touchFInger() throws InterruptedException {
	((AuthenticatesByFinger)driver).fingerPrint(1);
	Thread.sleep(1000);
}
public ProductsPage pressLoginBtn() {
	click(loginBtn, "press login button");
	return new ProductsPage();
}

public ProductsPage login(String username, String password) throws InterruptedException {
	enterUserName(username);
	enterPassword(password);
	return pressLoginBtn();
}

public String getErrTxt() {
	String err = getText(errTxt, "error text is - ");
	return err;
}

}
