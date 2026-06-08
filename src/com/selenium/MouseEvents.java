package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class MouseEvents {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://letcode.in/frame");
/* To switch to frame from main webpage
driver.switchTo.frame(id or name or index or WebElement);
 */
        WebElement firstFr = driver.findElement(By.id("firstFr"));
        driver.switchTo().frame(firstFr);

        WebElement fname = driver.findElement(By.name("fname"));
        fname.sendKeys("Tester");

        WebElement innerFrameEmail = driver.findElement(By.xpath("//iframe[@src='innerframe']"));
        driver.switchTo().frame(innerFrameEmail);

        driver.findElement(By.name("email")).sendKeys("test@gmail.com");

// To move from frame to parent frame or main webpage step by step
      //  driver.switchTo().parentFrame();
        driver.switchTo().defaultContent();
        System.out.println(driver.findElement(By.xpath("//li[text()='Target Locator']")).getText());

// You may be on any nested frame to switch to the main webpage
        //  driver.switchto.defaultContent();
       // driver.switchTo().defaultContent();
    }

}
