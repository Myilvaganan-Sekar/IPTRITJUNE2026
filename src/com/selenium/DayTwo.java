package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DayTwo {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");

        WebElement header = driver.findElement(By.xpath("/html/body/div[4]/div[2]/div[2]/div[2]/header/div/div[2]/div[2]/div/div/div/div[1]/h1"));
        String headingTitle = header.getText();
        System.out.println("headingTitle: "+headingTitle);


        WebElement headerOne = driver.findElement(By.xpath("//h1[@class='title']"));
        String headerTitleOne = headerOne.getText();
        System.out.println("headerTitleOne: "+headerTitleOne);

        WebElement nameLabel = driver.findElement(By.xpath("(//label[@for='textbox'])[1]"));
        String name = nameLabel.getText();
        System.out.println("name: "+name);

//        WebElement udemyCourseLink = driver.findElement(By.linkText("Udemy Courses"));
//        udemyCourseLink.click();

        WebElement udemyCourseLink = driver.findElement(By.partialLinkText("Udemy"));
        udemyCourseLink.click();


        driver.close();
    }
}
