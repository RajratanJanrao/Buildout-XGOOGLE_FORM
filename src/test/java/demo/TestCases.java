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

import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;
    Wrappers wrappers;


    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */

    @Test
    public void testCase01() throws InterruptedException {
        //1.Navigate to this google form. 
            //https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform
        wrappers.openUrl("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
        System.out.println("Google Form Opened");

        
        //2. Fill in Crio Learner in the 1st text box
        wrappers.type(By.xpath("//div[normalize-space()='Your answer']/preceding-sibling::input"), "Crio Learner");
        System.out.println("Learner Name Entered");

        //3. Write down "I want to be the best QA Engineer! 1710572021'' where 1710572021 is variable - needs to be the current epoch time.
        String epochTime = wrappers.getEpochTime();
        wrappers.type(By.xpath("//textarea"), "I want to be the best QA Engineer! " + epochTime);
        System.out.println("Learner Reason Entered");


        //4. Enter your Automation Testing experience in the next radio button
        wrappers.selectRadioButton(By.xpath("(//div[contains(@class,'AB7Lab')])[1]"));
        System.out.println("Experience Radio button selected");


        //5. Select Java, Selenium and TestNG from the next check-box
        wrappers.selectCheckbox(By.xpath("//div[@role='checkbox' and @aria-label='Java']"));
        wrappers.selectCheckbox(By.xpath("//div[@role='checkbox' and @aria-label='Selenium']"));
        wrappers.selectCheckbox(By.xpath("//div[@role='checkbox' and @aria-label='TestNG']"));
        System.out.println("Checkboxes selected");


        //6. Provide how you would like to be addressed in the next dropdown
        wrappers.click(By.xpath("//div[@role='option']//span[text()='Choose']"));
        Thread.sleep(1000);
        wrappers.click(By.xpath("//div[@role='option']//span[text()='Mr']"));
        Thread.sleep(1000);

        
        //7. Provided the current date minus 7 days in the next date field, it should be dynamically calculated and not hardcoded.
        wrappers.enterDate(By.xpath("//input[@type='date']"), 7);

        // //8. Provide the time 07:30 in the next field (Can also be in 24 hour clock)
        wrappers.click(By.xpath("//input[@type='text' and @aria-label='Hour']"));
        wrappers.type(By.xpath("//input[@type='text' and @aria-label='Hour']"), "07");
        wrappers.click(By.xpath("//input[@type='text' and @aria-label='Minute']"));
        wrappers.type(By.xpath("//input[@type='text' and @aria-label='Minute']"), "30");

        // //9. You will see a success message on the website. Print the same message on the console upon successful completion
        wrappers.click(By.xpath("//div[@role='button']//span[text()='Submit']"));

        String message = wrappers.getText(By.xpath("//div[@role='heading']/following-sibling::div[contains(text(),'Thanks for your response')]"));
        System.out.println("Form Submitted Successfully. " +message);
    }
     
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
        wrappers= new Wrappers(driver);
    }

   

    @AfterTest
    public void endTest()
    {
        driver.close();
       driver.quit();

    }
}