package demo.wrappers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.TimeoutException;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */
   

    public Boolean VisibilityWaitMethod(WebDriver driver,WebElement element){
        try{
             WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
             wait.until(ExpectedConditions.visibilityOf(element));
             return true;
        }
       catch(TimeoutException e){
        return false;
       }


    }
    public boolean OpenURL(WebDriver driver, String url){
        driver.get(url);
        if(driver.getCurrentUrl().contains("flipkart"))
            return true;
        else
            return false;
    }
     public Boolean EnterText(WebDriver driver, WebElement element,String text) {      
            Boolean Status = VisibilityWaitMethod(driver, element);    
            if(element.isEnabled()){
                element.sendKeys(text);            
                return true;
            }else{
                return false;
            }   
        } 
    public Boolean ClickElement(WebDriver driver, WebElement element){
        if(VisibilityWaitMethod(driver,element)){
            if(element.isEnabled()){
                element.click();
            return true;
            }            
        }
            return false;
        }

   
}
