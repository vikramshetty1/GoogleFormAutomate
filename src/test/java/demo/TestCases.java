package demo;

import demo.wrappers.Wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;

public class TestCases {
    ChromeDriver driver;

    @Test
    public void testCase01() throws InterruptedException
    {
        System.out.println("Starting execution of Test Case 01");
        Wrappers wrappers = new Wrappers();
        wrappers.openForm(driver);
        System.out.println("Opened the correct URL");
        wrappers.verifyFormOpened(driver);
        System.out.println("Verified correct form was opened");
        wrappers.fillNameGForm(driver);
        System.out.println("Name filled successfully");
        wrappers.fillAutomateReasonGForm(driver);
        System.out.println("Reason filled successfully");
        wrappers.fillExpGForm(driver);
        System.out.println("Radio button successful");
        wrappers.fillCheckBoxGForm(driver);
        System.out.println("Checkbox successful");
        wrappers.fillDropdownGForm(driver);
        System.out.println("Dropdown successful");
        wrappers.fillDateGForm(driver);
        System.out.println("Date successfully Entered");
        wrappers.fillTimeGForm(driver);
        System.out.println("Time successsfully entered");
        wrappers.submitGForm(driver);
        System.out.println("Form successfully submitted");
        wrappers.verifyGFormSubmitted(driver);
        System.out.println("Form submission successfully verified");
    }
    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */

     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}