package demo.wrappers;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import javax.net.ssl.HostnameVerifier;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
    
    
    public void openForm(ChromeDriver driver) {
        String url = "https://forms.gle/wjPkzeSEk1CM7KgGA";
        if (!driver.getCurrentUrl().equals(url)) {
            driver.get(url);
        }
    }
    public void verifyFormOpened(ChromeDriver driver) {

        WebElement headerElement = new WebDriverWait(driver,Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"mG61Hd\"]/div[2]/div/div[1]/div/div[2]/div[1]")));
        String textValueHeader = headerElement.getText();
        if (textValueHeader == "QA Assignment - Automate Google Forms") {
            System.out.println("The Google form opened as expected");
        }
    }

    public void fillTheGForm(ChromeDriver driver) throws InterruptedException {
        DateTimeFormatter myFormat = DateTimeFormatter.ofPattern("HHmmssyyyy");
        String currTime = LocalDateTime.now().format(myFormat);
        String toEnter = "I want to be the best QA Engineer! "+currTime;
        WebElement nameElement = driver.findElement(By.xpath("//*[@id=\"mG61Hd\"]/div/div/div/div/div/div/div/div/div/div/div/input"));
        nameElement.sendKeys("Vikram Shetty");
        WebElement automationReason = driver.findElement(By.tagName("textarea"));
        automationReason.sendKeys(toEnter);
        List<WebElement> radioElement = driver.findElements(By.xpath("//div[contains(@class, 'rseUEf nQOrEb')]"));
        for (WebElement radio : radioElement) {
            List<WebElement> text = driver.findElements(By.xpath("//div[contains(@class, 'd7L4fc bJNwt  FXLARc aomaEc ECvBRb')]/following-sibling::div/div/span"));
            for (WebElement textVal : text) {
                if (textVal.getText() == "0 - 2") {
                    System.out.println(textVal);
                    radio.click();
                    break;
                }
            }
            
        }
        Thread.sleep(3000);
        List<WebElement> checkElements = driver.findElements(By.xpath("//div[contains(@class, 'rq8Mwb')]"));
        for (WebElement checkbox : checkElements) {
            List<WebElement> valText = driver.findElements(By.xpath("//div[contains(@class, 'uVccjd')]/following-sibling::div/div/span"));
            for (WebElement textValue : valText) {
                if(textValue.getText() == "Java" || checkbox.getText() == "Selenium" || checkbox.getText() == "TestNG") {
                    System.out.println(textValue);
                    checkbox.click();
                    break;
                }
            } 
        Thread.sleep(2000);    
        }
        WebElement address = driver.findElement(By.xpath("//div[contains(@class, 'e2CuFe eU809d')]"));
        address.click();
        WebElement addressElement = new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(@class, 'vRMGwf oJeWuf')]")));
        List <WebElement> addressElements = driver.findElements(By.xpath("//span[contains(@class, 'vRMGwf oJeWuf')]"));
        for (WebElement adrress : addressElements) {
            WebElement dropElement = driver.findElement(By.xpath("//div[contains(@class, 'kRoyt')]/following-sibling::span[text() = 'Mr']"));
            if (dropElement.getText() == "Mr"){
                adrress.click();
            }    
        }
        Thread.sleep(3000);
        WebElement dateElement = driver.findElement(By.xpath("//input[@type = 'date']"));
        LocalDate today = LocalDate.now();
        LocalDate prior = today.minusDays(7);
        DateTimeFormatter formate = DateTimeFormatter.ofPattern("ddMMyyyy");
        String dateToInput = prior.format(formate);
        dateElement.sendKeys(dateToInput);
        Thread.sleep(3000);
        List <WebElement> timeVal = driver.findElements(By.xpath("//*[@id=\"mG61Hd\"]/div[2]/div/div[2]/div[7]/div/div/div[2]/div/div/div/div/div/div/input"));
        String [] myval = {"07","05"};
        for (int i=0; i<2; i++){
            WebElement timers = timeVal.get(i);
            String valEnter = myval[i];
            timers.sendKeys(valEnter);            
        }
        Thread.sleep(3000);
        WebElement submitForm = driver.findElement(By.xpath("//span[text()='Submit']"));
        submitForm.click();
        WebElement thankElement = new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text() = 'Thanks for your response, Automation Wizard!']")));


    }

    /*
     * Write your selenium wrappers here
     */
}
