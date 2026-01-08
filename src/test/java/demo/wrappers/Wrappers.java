package demo.wrappers;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Keys;
import org.openqa.selenium.JavascriptExecutor;



public class Wrappers {
    /*
     * Write your selenium wrappers here
     */
    WebDriver driver;
    WebDriverWait wait;

    public Wrappers(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }   

    
    //To open any url
    public boolean openUrl(String url) {
        try {
            driver.get(url);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // To type text in any text field
    public void type(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }

    //To Select radio button
    public void selectRadioButton(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            element.click();
    }

    //To click on any button or element
    public void click(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.click();
    }

    //To get text of any element
    public String getText(By locator) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return element.getText();
    }

    //To Generate dynamic epoch time
    public String getEpochTime() {
        long epochTime = Instant.now().getEpochSecond();
        return String.valueOf(epochTime);
    }

    //To Select checkbox
    public void selectCheckbox(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            element.click();
        
    }

    //To Select from dropdown
    public void selectFromDropdown(By locator, String visibleText) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        org.openqa.selenium.support.ui.Select dropdown = new org.openqa.selenium.support.ui.Select(element);
        dropdown.selectByVisibleText(visibleText);
    }

    //Enter Date dynamically
    public void enterDate(By locator, int daysToSubtract) {
        LocalDateTime date = LocalDateTime.now().minusDays(daysToSubtract);
        String formattedDate = date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        //element.sendKeys(formattedDate);
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
            "arguments[0].value = arguments[1];" +
            "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));" +
            "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));" +
            "arguments[0].dispatchEvent(new Event('blur', { bubbles: true }));",
            element,
            formattedDate
        );
    }

    //debuger for date input
    public String getInputValue(By locator) {
    WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    return element.getAttribute("value");
    }

    //Enter Time
    public void enterTime(By hourLocator, By minuteLocator, String hour, String minute) {
        WebElement hourInput = wait.until(
            ExpectedConditions.presenceOfElementLocated(hourLocator)
        );
        WebElement minuteInput = wait.until(
            ExpectedConditions.presenceOfElementLocated(minuteLocator)
        );    

       JavascriptExecutor js= (JavascriptExecutor) driver;

       //set hour value
       js.executeScript(
        "arguments[0].value=arguments[1];"+
        "arguments[0].dispatchEvent(new Event('change'));"+
        "arguments[0].dispatchEvent(new Event('blur'));",
        hourInput,
        hour
       );
       //set minute value
       js.executeScript(
        "arguments[0].value=arguments[1];"+
        "arguments[0].dispatchEvent(new Event('change'));"+
        "arguments[0].dispatchEvent(new Event('blur'));",
        minuteInput,
        minute
       );
    }

    //Click on Submit button
    public void submitForm(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.click();
    }

    //Read Success message
    public String readSuccessMessage(By locator) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return element.getText();
    }

    //Print message on console
    public void printMessage(String message) {
        System.out.println(message);
    }

    //debug MR 
    public boolean isDropdownOptionSelected(By optionLocator) {
        WebElement option = wait.until(ExpectedConditions.presenceOfElementLocated(optionLocator));
        return "true".equals(option.getAttribute("aria-selected"));
    }

    //seleting MR
    public void selectDropdownOptionByText(String optionText) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
            "const options = Array.from(document.querySelectorAll(\"div[role='option']\"));" +
            "const target = options.find(o => o.innerText.trim() === arguments[0]);" +
            "if (target) {" +
            "  target.setAttribute('aria-selected', 'true');" +
            "  target.click();" +
            "}",
            optionText
        );
    }

    //wrapper to hanlde google validation
        public void waitForValidationToComplete() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
            .until(ExpectedConditions.invisibilityOfElementLocated(
                By.xpath("//div[contains(text(),'This is a required question')]")
            ));
        }

    //vakudate submission via url
    public void waitForFormSubmission() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
        .until(ExpectedConditions.urlContains("formResponse"));
    }

    //jsSubmit
    public void jsSubmitForm() {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
            "document.querySelector('form').submit();"
        );
    }

    //from gem


}
