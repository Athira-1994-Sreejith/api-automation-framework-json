package tests;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import io.restassured.RestAssured;
import utils.ConfigReader;

public class BaseTest {

    @BeforeSuite
    public void globalSetup() {
        System.out.println("=== INITIALIZING GLOBAL API CONFIGURATION ===");
        
        // Defining the base URI globally so we don't have to hardcode it everywhere
        RestAssured.baseURI = ConfigReader.getProperty("baseURI");
        
        // You can also add global configuration for Extent Reports here 
        // if you aren't handling it completely inside the Listener class.
    }

    @AfterSuite
    public void globalTeardown() {
        System.out.println("=== CLEANING UP SUITE CONFIGURATIONS ===");
        // Code to flush reports or close open connections if any
    }
}