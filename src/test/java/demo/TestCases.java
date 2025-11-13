package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;
    Wrappers wrapper = new Wrappers();
    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */

     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */

    @Test()
    public void testCase01() throws InterruptedException {
        System.out.println("Start TestCase: TestCase01");
        wrapper.openGoogleForm(driver);
        System.out.println("wait 1"); 
        Thread.sleep(3000);
        wrapper.sendTextInput(driver, driver.findElement(By.xpath("//input[@aria-labelledby='i1 i4']")), "Crio Learner");
        System.out.println("wait 2");
        Thread.sleep(3000);
        wrapper.sendTextInput(driver, driver.findElement(By.tagName("textarea")), "I want to be the best QA Engineer! "+wrapper.epochTime());
        System.out.println("wait 3");
        Thread.sleep(3000);
        wrapper.selectRadioandCheckbox(driver, "0 - 2");
        wrapper.selectRadioandCheckbox(driver, "Java");
        wrapper.selectRadioandCheckbox(driver, "Selenium");
        wrapper.selectRadioandCheckbox(driver, "TestNG");
        wrapper.clickDropDownButton(driver);
        wrapper.selectDropDownOption(driver, driver.findElements(By.xpath("//div[contains(@class,'ncFHed')]//span[not(contains(text(),'Choose'))]")), "Ms");
        wrapper.sendTextInput(driver, driver.findElement(By.xpath("//input[@type='date']")),""+wrapper.computeDate(7));
        System.out.println("wait 4");
        Thread.sleep(3000);
        wrapper.sendTextInput(driver, driver.findElement(By.xpath("//input[@aria-label='Hour']")),"07");
        System.out.println("wait 5");
        Thread.sleep(3000);
        wrapper.sendTextInput(driver, driver.findElement(By.xpath("//input[@aria-label='Minute']")),"30");
        System.out.println("wait 6");
        Thread.sleep(3000);
        wrapper.submitForm(driver);
        wrapper.checkMessage(driver, driver.findElement(By.xpath("//div[contains(text(),'Automation Wizard!')]")));
        System.out.println("wait 7");
        Thread.sleep(3000);
        System.out.println("End TestCase: TestCase01");
    }
    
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