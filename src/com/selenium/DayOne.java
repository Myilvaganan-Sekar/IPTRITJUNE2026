package com.selenium;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DayOne {

    public static void main(String[] args){
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.selenium.dev/documentation/webdriver/getting_started/first_script/");
        String title = driver.getTitle();
        System.out.println("Title: "+title);
        String currentURL = driver.getCurrentUrl();
        System.out.println("currentURL: "+currentURL);

        String pageSource = driver.getPageSource();
       // System.out.println("pageSource: "+pageSource);

        driver.navigate().to("https://www.google.com/");
        System.out.println("navigated to: "+driver.getTitle());

        driver.navigate().back();
        System.out.println("navigated back: "+driver.getTitle());

        driver.navigate().forward();
        System.out.println("navigated forward: "+driver.getTitle());

        driver.navigate().refresh();

        //driver.close(); // It will close the current tab alone
        driver.quit(); // when multiple tabs are open have to close all the tabs or complete browser

    }
}
