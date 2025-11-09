package io.atlasrobotics.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private final WebDriver driver;
    private final By username = By.id("username");
    private final By password = By.id("password");
    private final By submit = By.cssSelector("button[type='submit']");

    public LoginPage(WebDriver driver){ this.driver = driver; }
    public LoginPage open(String url){ driver.get(url); return this; }
    public LoginPage fill(String user, String pass){
        if(driver.findElements(username).size()>0){
            driver.findElement(username).sendKeys(user);
            driver.findElement(password).sendKeys(pass);
        }
        return this;
    }
    public void submit(){ if(driver.findElements(submit).size()>0) driver.findElement(submit).click(); }
}
