package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class DaySix {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
      //  Thread.sleep(3000); //50*10 = 500s = 1hr + 30
        /* Wait Mechanism:
           1.Implicit Wait [10]
           2.Explicit Wait

         */

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));

        driver.findElement(By.name("start")).click();


        System.out.println("Executed");
        /*Syntax of Explicit wait:
        WebDriverWait wait = new WebDriverWai(Duration.ofSeconds(time),driver);
        wait.until(ExcpectedConditions.listOfMethods(),WebElementRefName);
         */

    }
}
