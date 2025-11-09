package io.atlasrobotics.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RobotsPage {
    private final WebDriver driver;
    private final By table = By.cssSelector("table");
    public RobotsPage(WebDriver driver){ this.driver = driver; }
    public boolean isLoaded(){
        return driver.getTitle()!=null && !driver.getTitle().isEmpty();
    }
    public boolean hasTable(){
        return driver.findElements(table).size()>0;
    }
}
