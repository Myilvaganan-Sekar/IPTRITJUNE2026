package com.selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitMechanism {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); // global level access
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10)); // specific to the element
        driver.get("https://letcode.in/waits");

        WebElement alertBtn = driver.findElement(By.id("accept"));
        alertBtn.click();
        // After clicking it takes sometime t display the alert
        wait.until(ExpectedConditions.alertIsPresent());
        Alert simpleAlert = driver.switchTo().alert(); // msg and Ok button
        String text = simpleAlert.getText();
        System.out.println("text: "+text);

        simpleAlert.accept();
        driver.close();

        /*getText(), accept(),dismiss(),sendKeys()
         */

        //Alert and wait mechanism
        //windowHandle(),Actions(),webTables(),frames()
    }
}
