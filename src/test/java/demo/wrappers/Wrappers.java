package demo.wrappers;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.time.format.DateTimeFormatter;

import java.util.List;
import java.util.ArrayList;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.Select;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */

    // for opening form
    public static void openGoogleForm(ChromeDriver driver){
        try {
        driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
        System.out.println("Opening Google Forms.....");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // to send input in text form.
    public static void sendTextInput(ChromeDriver driver, WebElement element, String input) {
        try{
            element.sendKeys(input);
            System.out.println("Sent input successfully.....");
        } catch (Exception e) {
            e.printStackTrace();
        }
        }

    // selecting radio button
    public static void selectRadioandCheckbox(ChromeDriver driver, String value){
        try{
        WebElement option = driver.findElement(By.xpath("//span[text()='"+value+"']/parent::div/parent::div/preceding-sibling::div"));
        option.click();
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeSelected(option));
        System.out.println("Selected option successfully.....");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Clicking drop down option button 
    public static void clickDropDownButton(ChromeDriver driver){
        try {
        WebElement dropDownButton = driver.findElement(By.xpath("//div[@role='listbox']"));
        dropDownButton.click();
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeSelected(dropDownButton));
        System.out.println("Clicked on drop down button successfully......");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

        // Drop down options 
    public static void selectDropDownOption(ChromeDriver driver, List<WebElement> dropDownOptions, String value){
        try{
        for(WebElement dropDownOption : dropDownOptions){
            String text = dropDownOption.getText();
            if(text.equals(value)){
                dropDownOption.click();
                WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
                wait.until(ExpectedConditions.elementToBeSelected(dropDownOption));
                System.out.println("Selected the option successfully......");
                break;
            }
        }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // submitting form
    public static void submitForm(ChromeDriver driver)throws InterruptedException{
        try {
        WebElement submit = driver.findElement(By.xpath("//span[text()='Submit']"));
        submit.click();
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeSelected(submit));
        System.out.println("Submitted form successfully......");
        Thread.sleep(5000);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // submission message 
    public static void checkMessage(ChromeDriver driver, WebElement message){
        try{
        if(message.isDisplayed()){
            System.out.println("Message is getting displayed ......");
            String messageText = message.getText();
            System.out.println(messageText);
        } else {
            System.out.println("Message not displayed ......");
        }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // computing date 7 days ago
    public static String computeDate(int days){
        LocalDate today = LocalDate.now();
        LocalDate targetDate = today.minusDays(days);
        // int targetDay = targetDate.getDayOfMonth();
        // int targetMonth = targetDate.getMonthValue();
        // int targetYear = targetDate.getYear();
        // formatting date
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String date = targetDate.format(fmt);
        return date;
    }

    // epoch time converting
    public static String epochTime(){
        long epoch = System.currentTimeMillis()/1000;
        String time = epoch + "";
        return time;
    }

}
