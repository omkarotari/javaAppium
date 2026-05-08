package com.qa.runners;

import com.qa.utils.utils.DriverManager;
import com.qa.utils.utils.GlobalParams;
import com.qa.utils.utils.ServerManager;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.FeatureWrapper;
import io.cucumber.testng.PickleWrapper;
import io.cucumber.testng.TestNGCucumberRunner;
import org.apache.logging.log4j.ThreadContext;
import org.testng.annotations.*;

@CucumberOptions(plugin={"pretty","summary","html:target/Pixel_5_API_30/cucumber/cucumber.html"},
        dryRun = false,
        monochrome = true,
        features = "src/test/resources",
        glue = "/com/qa/stepdef")
public class RunnerBase {

        private static final ThreadLocal<TestNGCucumberRunner> testNGCucumberRunner = new ThreadLocal<>();

        public static TestNGCucumberRunner getRunner(){
            return testNGCucumberRunner.get();
        }

        private static void setRunner(TestNGCucumberRunner testNGCucumberRunner1){
            testNGCucumberRunner.set(testNGCucumberRunner1);
        }
        @Parameters({"platformName", "udid", "deviceName", "systemPort",
                "chromeDriverPort", "wdaLocalPort", "webkitDebugProxyPort"})
        @BeforeClass(alwaysRun = true)
        public void setUpClass(String platformName, String udid, String deviceName, @Optional("Android") String systemPort,
                               @Optional("Android") String chromeDriverPort,
                               @Optional("iOS") String wdaLocalPort,
                               @Optional("iOS") String webkitDebugProxyPort) throws Exception {

            ThreadContext.put("ROUTINGKEY", platformName + "_" + deviceName);

            GlobalParams params = new GlobalParams();
            params.setPlatformName(platformName);
            params.setUdid(udid);
            params.setDeviceName(deviceName);

            switch(platformName){
                case "Android":
                    params.setSystemPort(systemPort);
                    params.setChromeDriverPort(chromeDriverPort);
                    break;
                case "iOS":
                    params.setWdaLocalPort(wdaLocalPort);
                    params.setWebkitDebugProxyPort(webkitDebugProxyPort);
                    break;
            }
            new ServerManager().startServer();
            new DriverManager().initializeDriver();

            setRunner(new TestNGCucumberRunner(this.getClass()));

        }
        @DataProvider
        public Object[][] scenarios() {
            return getRunner().provideScenarios();
        }

        @Test(groups = "cucumber", description = "Runs Cucumber Scenarios", dataProvider = "scenarios")
        public void scenario(PickleWrapper pickle, FeatureWrapper cucumberFeature) throws Throwable {
            getRunner().runScenario(pickle.getPickle());
        }
        @AfterClass(alwaysRun = true)
        public void tearDownClass() {
            DriverManager driverManager = new DriverManager();
            if(driverManager.getDriver() != null){
                driverManager.getDriver().quit();
                driverManager.setDriver(null);
            }
            ServerManager serverManager = new ServerManager();
            if(serverManager.getServer() != null){
                serverManager.getServer().stop();
            }
            if(testNGCucumberRunner != null){
                getRunner().finish();
            }
        }
}
