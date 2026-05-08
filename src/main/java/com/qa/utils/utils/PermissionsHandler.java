package com.qa.utils.utils;
import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
//import org.openqa.selenium.ByAndroidUIAutomator;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.util.Collections;

public class PermissionsHandler {
    private AppiumDriver driver;

    public void grantAndroidPermissions() {
        if (driver instanceof AndroidDriver) {
            AndroidDriver androidDriver = (AndroidDriver) driver;

            // Method 1: Using desired capabilities before starting the session
            DesiredCapabilities capabilities = new DesiredCapabilities();
            capabilities.setCapability("autoGrantPermissions", true);

            // Method 2: Handle permissions during runtime
            try {
                // For Android 6+ (API level 23+)
                // Click "Allow" for camera permission
                androidDriver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Allow\")")).click();

                // Alternatively, use this for handling multiple permission dialogs
                androidDriver.executeScript("mobile: acceptPermissionsAlert");
                androidDriver.fingerPrint(1);

                // For more control, use Android's permission commands
                String[] permissions = {"android.permission.CAMERA", "android.permission.ACCESS_FINE_LOCATION"};
                for (String permission : permissions) {
                    androidDriver.executeScript("mobile: changePermissions",
                            ImmutableMap.of("action", "grant", "appPackage", "your.app.package",
                                    "permissions", Collections.singletonList(permission)));
                }
            } catch (Exception e) {
                System.out.println("Permission dialog not found or already handled");
            }
        }
    }

    public void grantIOSPermissions() {
        if (driver instanceof IOSDriver) {
            IOSDriver iosDriver = (IOSDriver) driver;

            // Method 1: Using desired capabilities
            DesiredCapabilities capabilities = new DesiredCapabilities();
            capabilities.setCapability("autoAcceptAlerts", true);

            // Method 2: Handle permissions during runtime
            try {
                // For camera permission
                iosDriver.switchTo().alert().accept();

                // For more control with iOS predicate string
                iosDriver.findElement(AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeButton' AND name == 'Allow'"))
                        .click();

                // Using iOS permissions API (iOS 15+)
                iosDriver.executeScript("mobile: setPermissions", ImmutableMap.of(
                        "permissions", ImmutableMap.of(
                                "camera", "yes",
                        "location", "always"
                        ),
                "bundleId", "your.app.bundleId"
                ));
            } catch (Exception e) {
                System.out.println("Permission dialog not found or already handled");
            }
        }
    }
}
