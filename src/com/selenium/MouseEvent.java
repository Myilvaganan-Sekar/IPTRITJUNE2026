package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class MouseEvent {

    /*
    Mouse event --> Actions [Pre-defined class from selenium]
     */

    public static void main(String[] args) throws InterruptedException {
        /*
        open the browser
        maximize
        implicit wait-10 sec
        open the application
         */

        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        JavascriptExecutor js= (JavascriptExecutor)driver;
        driver.get("https://testautomationpractice.blogspot.com/");

        WebElement mouseHover = driver.findElement(By.xpath("//*[text()='Mouse Hover']"));
        js.executeScript("arguments[0].scrollIntoView(true);",mouseHover);

        Actions act = new Actions(driver);
        /* methods from actions class
        click()
        moveToElement()
        contextClick() --> right click
        doubleClick()
        clickAndHold()
        release()
        perform()
        build()
        dragAndDrop()
         */
        Thread.sleep(2000);
        WebElement pointMeBtn = driver.findElement(By.xpath("//button[@class='dropbtn']"));
        act.moveToElement(pointMeBtn).perform();
        WebElement CopyText = driver.findElement(By.xpath("//*[text()='Copy Text']"));
        act.doubleClick(CopyText).perform();

        WebElement draggable = driver.findElement(By.id("draggable"));
        WebElement droppable = driver.findElement(By.id("droppable"));

        //act.clickAndHold(draggable).moveToElement(droppable).release(droppable).build().perform();

        act.dragAndDrop(draggable,droppable).perform();

        WebElement sliderRange = driver.findElement(By.xpath("//div[@id=\'slider-range\']/span[2]"));
        act.moveToElement(sliderRange,200,0).perform();

        WebElement udemyCourses = driver.findElement(By.linkText("Udemy Courses"));
        act.moveToElement(udemyCourses).perform();
        act.contextClick(udemyCourses).perform();

//keyboard event --> Robot class from Java | Window handling
    }
}
