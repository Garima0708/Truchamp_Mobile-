package com.truchamp.mobile.driver;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;



public class DriverFactory {
    private static AppiumDriver driver;

    /**
     * Initializes the AppiumDriver with the hard‑coded capabilities required by the user.
     * The server URL is read from the Maven property {@code appium.server.url}.
     */
    public static AppiumDriver getDriver() {
        if (driver == null) {
            UiAutomator2Options options = new UiAutomator2Options();
            options.setPlatformName("Android");
            options.setDeviceName("RZCT30H06GF");
            options.setUdid("adb-RZCT30H06GF-oA4acw._adb-tls-connect._tcp");
            options.setAutomationName("UiAutomator2");
            options.setAppPackage("com.tvs.tvs_pgm_dev");
            options.setAppActivity("com.tvs_pgm.tvs.MainActivity");
            options.setNoReset(true);
            options.setAutoGrantPermissions(true);

            try {
                String serverUrl = System.getProperty("appium.server.url",
                        "http://127.0.0.1:4723/wd/hub");
                java.net.URI uri = new java.net.URI(serverUrl);
                driver = new AndroidDriver(uri.toURL(), options);
            } catch (Exception e) {
                throw new RuntimeException("Invalid Appium server URL", e);
            }
        }
        return driver;
    }

    /**
     * Quits the driver if it is running.
     */
    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
