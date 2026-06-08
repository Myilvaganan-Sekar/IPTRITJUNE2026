package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.Set;

public class WindowHandlesDemo {

    public static void main(String[] args) throws AWTException, InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        Actions act = new Actions(driver);
        WebElement udemyCourses = driver.findElement(By.linkText("Udemy Courses"));
        act.moveToElement(udemyCourses).perform();
        act.contextClick(udemyCourses).perform();
        String parentId = driver.getWindowHandle();
        System.out.println("parentId: "+parentId);

        Robot robo = new Robot();
        Thread.sleep(3000);
        robo.keyPress(KeyEvent.VK_DOWN);
        robo.keyRelease(KeyEvent.VK_DOWN);
        Thread.sleep(3000);
        robo.keyPress(KeyEvent.VK_ENTER);
        robo.keyPress(KeyEvent.VK_ENTER);

        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        Set<String> allWindows = driver.getWindowHandles();
        System.out.println("***** All open tab or window id's *****************");
        for(String window:allWindows){
            System.out.println(window);
            driver.switchTo().window(window);
            String title = driver.getTitle();
            System.out.println(window+ " has a title : "+title);
            if(!window.equals(parentId)){
                driver.close();
            }
        }
    }
}
