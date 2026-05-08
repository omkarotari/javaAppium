package com.qa.utils.utils;

public class GlobalParams {
    private static ThreadLocal<String> platformName = new ThreadLocal<>();
    private static ThreadLocal<String> udid = new ThreadLocal<>();
    private static ThreadLocal<String> deviceName = new ThreadLocal<>();
    private static ThreadLocal<String> systemPort = new ThreadLocal<>();
    private static ThreadLocal<String> chromeDriverPort = new ThreadLocal<>();
    private static ThreadLocal<String> wdaLocalPort = new ThreadLocal<>();
    private static ThreadLocal<String> webkitDebugProxyPort = new ThreadLocal<>();


    public static String getPlatformName() {
        return platformName.get();
    }

    public static void setPlatformName(String platformName1) {
        platformName.set(platformName1);
    }

    public static String getUdid() {
        return udid.get();
    }

    public static void setUdid(String udid1) {
        udid.set(udid1);
    }

    public static String getDeviceName() {
        return deviceName.get();
    }

    public static void setDeviceName(String deviceName1) {
        deviceName.set(deviceName1);
    }

    public static String getSystemPort() {
        return systemPort.get();
    }

    public static void setSystemPort(String systemPort1) {
        systemPort.set(systemPort1);
    }

    public static String getChromeDriverPort() {
        return chromeDriverPort.get();
    }

    public static void setChromeDriverPort(String chromeDriverPort1) {
        chromeDriverPort.set(chromeDriverPort1);
    }

    public static String getWdaLocalPort() {
        return wdaLocalPort.get();
    }

    public static void setWdaLocalPort(String wdaLocalPort1) {
        wdaLocalPort.set(wdaLocalPort1);
    }

    public static String getWebkitDebugProxyPort() {
        return webkitDebugProxyPort.get();
    }

    public static void setWebkitDebugProxyPort(String webkitDebugProxyPort1) {
        webkitDebugProxyPort.set(webkitDebugProxyPort1);
    }

    public void initializeGlobalPrams(){
        GlobalParams params = new GlobalParams();
        params.setPlatformName(System.getProperty("platformName","Android"));
        params.setUdid(System.getProperty("udid","emulator-5554"));
        params.setDeviceName(System.getProperty("deviceName","Pixel_5_API_30"));

        switch(params.getPlatformName()) {
            case "Android":
                params.setSystemPort(System.getProperty("systemPort","10000"));
                params.setChromeDriverPort(System.getProperty("ChromeDriverPort","11000"));
                break;

            case "iOS":
                params.setWdaLocalPort(System.getProperty("WdaLocalPort","10001"));
                params.setWebkitDebugProxyPort(System.getProperty("WebkitDebugProxyPort","11001"));
                break;
            default:
                throw new IllegalStateException("Invalid platform name");
        }

    }




}
