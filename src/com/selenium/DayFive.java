package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class DayFive {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");

        WebElement countryDropDown = driver.findElement(By.id("country"));
        //To handle the dropdown we have pre-defined class in selenium called "Select"
        Select country = new Select(countryDropDown);

        boolean multiple = country.isMultiple();
        System.out.println("multiple: "+multiple); //single - false

        // To get all the option present in the selected dropdown
        // List<WebElement> return type  for findElements()
        List<WebElement> options = country.getOptions();

        int size = options.size();
        System.out.println("size: "+size);

        for(WebElement option:options){
            System.out.println(option.getText());
        }

        country.selectByIndex(4);
        country.selectByValue("china");
        country.selectByVisibleText("India");

        WebElement colorsDropDown = driver.findElement(By.id("colors"));
        Select color = new Select(colorsDropDown);

        boolean multiple1 = color.isMultiple();
        System.out.println("multiple1: "+multiple1);//true

        color.selectByIndex(1);
        color.selectByValue("red");
        color.selectByVisibleText("Green");

        Thread.sleep(2000);
        //color.deselectByIndex(1);
        //color.deselectAll();

        List<WebElement> allSelectedOptions = color.getAllSelectedOptions();

        for(WebElement allSelectedOption:allSelectedOptions){
            System.out.println(allSelectedOption.getText());
        }
    }
}

/* wait mechanism, alert,frame,mouse and keyboard[Actions],WebTable */