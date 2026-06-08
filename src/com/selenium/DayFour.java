package com.selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;

public class DayFour {
    /* WebDriver methods,locators,WebElement methods
     */
    public static void main(String[] args) throws IOException {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        TakesScreenshot ts = (TakesScreenshot)driver;
        driver.get("https://testautomationpractice.blogspot.com/");

        File source = ts.getScreenshotAs(OutputType.FILE);
        File desc = new File("./ScreenShot/TAPHomePage.png");
        FileHandler.copy(source,desc);

        driver.navigate().to("https://www.google.com/");
        File sourceOne = ts.getScreenshotAs(OutputType.FILE);
        File descOne = new File("./ScreenShot/GooglePage.png");
        FileHandler.copy(sourceOne,descOne);

        driver.navigate().back();
        FileHandler.copy(ts.getScreenshotAs(OutputType.FILE),new File("./ScreenShot/AutomationPracticePage.png"));

        JavascriptExecutor js = (JavascriptExecutor)driver;
        WebElement startBtn = driver.findElement(By.name("start"));
       // startBtn.click(); //if it's not working

        js.executeScript("arguments[0].click()",startBtn);

        WebElement name = driver.findElement(By.id("name"));
        js.executeScript("arguments[0].value='AutomationTesting'",name);

        js.executeScript("window.scrollBy(0,1000)");//downward

        js.executeScript("window.scrollBy(0,-500)");//upward

        WebElement singleFileInput = driver.findElement(By.id("singleFileInput"));
        js.executeScript("arguments[0].scrollIntoView(true)",singleFileInput);
    }
}