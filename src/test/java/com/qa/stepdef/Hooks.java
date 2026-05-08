package com.qa.stepdef;

import com.qa.utils.utils.DriverManager;
import com.qa.utils.utils.GlobalParams;
import com.qa.utils.utils.ServerManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.ThreadContext;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.openqa.selenium.OutputType;

public class Hooks {
    @Before
    public void initialize(Scenario scenario) throws Exception {
        GlobalParams params = new GlobalParams();
        params.initializeGlobalPrams();
        ThreadContext.put("ROUTINGKEY",params.getPlatformName()+"_"
        + params.getDeviceName());
//        new ServerManager().startServer();
        new DriverManager().initializeDriver();

    }

    @After
    public void quit(Scenario scenario){
        DriverManager driverManager = new DriverManager();
        if(scenario.isFailed()){
            byte[] screenshot = new DriverManager().getDriver().getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot,"image/png",scenario.getName());
        }
        if(driverManager.getDriver()!=null){
            driverManager.getDriver().quit();
            driverManager.setDriver(null);
        }
        ServerManager serverManager = new ServerManager();
        if(serverManager.getServer() != null){
            serverManager.getServer().stop();
        }



    }

}
