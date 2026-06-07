package demo.wrappers;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import javax.net.ssl.HostnameVerifier;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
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
        System.out.println("Opened successfully the URL: "+url);
    }
    public void verifyFormOpened(ChromeDriver driver) {

        WebElement headerElement = new WebDriverWait(driver,Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"mG61Hd\"]/div[2]/div/div[1]/div/div[2]/div[1]")));
        String textValueHeader = headerElement.getText();
        if (textValueHeader == "QA Assignment - Automate Google Forms") {
            System.out.println("The Google form opened as expected");
        }
    }

    public void fillNameGForm(ChromeDriver driver) throws InterruptedException {
        WebElement nameElement = driver.findElement(By.xpath("//*[@id=\"mG61Hd\"]/div/div/div/div/div/div/div/div/div/div/div/input"));
        nameElement.sendKeys("Crio Learner");
        System.out.println("Name Entered as: Crio Learner");
    }
    
    public void fillAutomateReasonGForm(ChromeDriver driver) throws InterruptedException {
        DateTimeFormatter myFormat = DateTimeFormatter.ofPattern("HHmmssyyyy");
        String currTime = LocalDateTime.now().format(myFormat);
        String toEnter = "I want to be the best QA Engineer! "+currTime;
        WebElement automationReason = driver.findElement(By.tagName("textarea"));
        automationReason.sendKeys(toEnter);
        System.out.println("Reason filled as: "+toEnter);
    }

    public void fillExpGForm(ChromeDriver driver) throws InterruptedException {
        List<WebElement> text = driver.findElements(By.xpath("//div[contains(@class, 'd7L4fc bJNwt  FXLARc aomaEc ECvBRb')]/following-sibling::div/div/span"));
        for (WebElement textVal : text) {
            String val1 = textVal.getText().trim();
            String expected = "0 - 2";
            expected.trim();
            if (val1.equalsIgnoreCase(expected)) {
                System.out.println("The value being selected is: "+textVal.getText());
                textVal.click();
                break;
            }
        }
        Thread.sleep(2000);
    }

    public void fillCheckBoxGForm(ChromeDriver driver) throws InterruptedException {
        List<WebElement> valText = driver.findElements(By.xpath("//div[contains(@class, 'uVccjd')]/following-sibling::div/div/span"));
        for (WebElement textValue : valText) {
            if(textValue.getText().trim().equalsIgnoreCase("Java"))  {
                System.out.println("The value being selected is: "+textValue.getText());
                textValue.click();
            }
            if(textValue.getText().trim().equalsIgnoreCase("Selenium")) {
                System.out.println("The value being selected is: "+textValue.getText());
                textValue.click();
            }
            if (textValue.getText().trim().equalsIgnoreCase("TestNG")) {
                System.out.println("The value being selected is: "+textValue.getText());
                textValue.click();
                break;
            }
        }
        Thread.sleep(2000);
    }

    public void fillDropdownGForm(ChromeDriver driver) throws InterruptedException {
        WebElement address = driver.findElement(By.xpath("//div[contains(@class, 'e2CuFe eU809d')]"));
        address.click();
        WebElement addressElement = new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(@class, 'vRMGwf oJeWuf')]")));
        List <WebElement> addressElements = driver.findElements(By.xpath("//span[contains(@class, 'vRMGwf oJeWuf')]"));
        for (WebElement adrress : addressElements) {
            String expec = "Mr";
            if (adrress.getText().trim().equalsIgnoreCase(expec.trim())){
                System.out.println("Dropdown value being selected is: "+adrress.getText());
                adrress.click();
                break;
            }
        }
        Thread.sleep(2000);
    }

    public void fillDateGForm(ChromeDriver driver) throws InterruptedException {
        WebElement dateElement = driver.findElement(By.xpath("//input[@type = 'date']"));
        LocalDate today = LocalDate.now();
        LocalDate prior = today.minusDays(7);
        DateTimeFormatter formate = DateTimeFormatter.ofPattern("ddMMyyyy");
        String dateToInput = prior.format(formate);
        dateElement.sendKeys(dateToInput);
        System.out.println("Value Entered in date field is: "+dateToInput);
    }

    public void fillTimeGForm(ChromeDriver driver) throws InterruptedException {
        List <WebElement> timeVal = driver.findElements(By.xpath("//*[@id=\"mG61Hd\"]/div[2]/div/div[2]/div[7]/div/div/div[2]/div/div/div/div/div/div/input"));
        String [] myval = {"07","30"};
        for (int i=0; i<2; i++){
            WebElement timers = timeVal.get(i);
            String valEnter = myval[i];
            timers.sendKeys(valEnter);            
        }
        System.out.println("The Time value entered is: "+myval[0]+":"+myval[1]);
    }

    public void submitGForm(ChromeDriver driver) throws InterruptedException {
        WebElement submitForm = driver.findElement(By.xpath("//span[text()='Submit']"));
        submitForm.click();
    }

    public void verifyGFormSubmitted(ChromeDriver driver) throws InterruptedException {
        WebElement thankElement = new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text() = 'Thanks for your response, Automation Wizard!']")));
        String message = thankElement.getText();
        System.out.println("The form submission was verified successfully by getting: "+message+" message");
    }

    /*
     * Write your selenium wrappers here
     */
}
