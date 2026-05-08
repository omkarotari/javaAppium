package com.qa.utils.utils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.Properties;

public class DriverManager {

    private static ThreadLocal<AppiumDriver> driver = new ThreadLocal<>();

    TestUtils testUtils = new TestUtils();

    public AppiumDriver getDriver(){
        return driver.get();
    }
    public void setDriver(AppiumDriver driver2){
        driver.set(driver2);
    }

    public void initializeDriver() throws Exception {
        new UiAutomator2Options().setUdid("");
        AppiumDriver driver = null;
        GlobalParams params = new GlobalParams();
        PropertyManager propertyManager = new PropertyManager();
        if(driver==null){
            try{
                DesiredCapabilities caps = new DesiredCapabilities();
                testUtils.log().info("initializing appium driver");
                testUtils.log().info(params.getPlatformName()+"platform");
                switch(params.getPlatformName()){
                    case "Android":
                        driver = new AndroidDriver(
                                new URL(" http://192.168.1.40:4723/"),
//                                new ServerManager().getServer().getUrl(),
                                new CapabilitiesManager().getCaps());
                        System.out.println(driver.getSessionId());
                        setDriver(driver);
                        break;
                    case "iOS":
                        driver = new IOSDriver(new ServerManager().getServer().getUrl(),
                                new CapabilitiesManager().getCaps());
                        break;
                }
                if(driver == null){
                    throw new Exception("driver is null! ABORT!!!");
                }
            } catch (Exception e) {
                e.printStackTrace();
                testUtils.log().fatal("Driver initialization failure! ABORT!!!");
                throw e;
            }
        }
    }

}
