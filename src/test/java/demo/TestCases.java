package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.WebElement;

import java.beans.Transient;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;

import javax.naming.directory.SearchResult;

import static org.testng.Assert.assertTrue;
import static org.testng.Assert.*;
import org.openqa.selenium.interactions.Actions;
//import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

import org.openqa.selenium.Keys;

public class TestCases {
    ChromeDriver driver;
    Wrappers wrapObj=new Wrappers();

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */

     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }


    @Test
    public void testCase01()throws InterruptedException{
        //Open Flipkart
        
        String url="https://www.flipkart.com/";
        assertTrue(wrapObj.OpenURL(driver,url),"Flipkart is not open");  
        System.out.println("Flipkart Opened");  

        Actions actions = new Actions(driver);
        actions.moveByOffset(10, 10).click().perform();
        //Enter Search Text
        WebElement searchBox=driver.findElement(By.xpath("//input[@title='Search for Products, Brands and More']"));
        String searchText="Washing Machine";
        searchBox.sendKeys(searchText,Keys.ENTER); 

        //Validate Search Text
        WebElement searchBox2=driver.findElement(By.xpath("//input[@title='Search for products, brands and more']"));     
        assertTrue(searchText.equalsIgnoreCase(searchBox2.getAttribute("value")),"Search Test is not as Expected");
        System.out.println("Search Text Entered and Validated");

        //Sort by Popularity
        WebElement popularity=driver.findElement(By.xpath("//div[contains(text(),'Popularity')]"));
        assertTrue(wrapObj.ClickElement(driver, popularity));
        System.out.println("Search Results sorted by Popularity");

        //Count of Items
        List<WebElement> ratingList=driver.findElements(By.xpath("//span[starts-with(@id,'productRating_')]//div"));
        int count=0;
        for(WebElement rating:ratingList){
            if(Double.parseDouble(rating.getText())<=4.0)
                count++;
        }
        System.out.println("Count of Items with rating less than or equal to 4 stars - "+count);
    }


    @Test
    public void testCase02()throws InterruptedException{
        //Open Flipkart
        System.out.println("Start of Test Case 02");
        String url="https://www.flipkart.com/";
        assertTrue(wrapObj.OpenURL(driver,url),"iPhone");  
        System.out.println("Flipkart Opened");  
            
        Actions actions = new Actions(driver);
        actions.moveByOffset(10, 10).click().perform();
        //Enter Search Text
        WebElement searchBox=driver.findElement(By.xpath("//input[@title='Search for Products, Brands and More']"));
        String searchText="iPhone";
        searchBox.sendKeys(searchText,Keys.ENTER); 

        //Validate Search Text
        WebElement searchBox2=driver.findElement(By.xpath("//input[@title='Search for products, brands and more']"));     
        assertTrue(searchText.equalsIgnoreCase(searchBox2.getAttribute("value")),"Search Test is not as Expected");
        System.out.println("Search Text Entered and Validated");

        //GetTitle and Discount
        Map<String, Integer> ProductDetails=new HashMap<>();
        List<WebElement> products=driver.findElements(By.xpath("//div[contains(@class,'ZFwe0M')]"));

        for(WebElement product:products){
             String prodtitle = product.findElement(By.xpath(".//div[contains(@class,'RG5Slk')]")).getText();
             List<WebElement> discountList=product.findElements(By.xpath(".//div[contains(@class,'HQe8jr')]/span"));
             int discount;
            if(!discountList.isEmpty()){
                String discountText= discountList.get(0).getText();
                discount = Integer.parseInt(discountText.replace("% off", "").trim());
            }
            else{
                discount=0;
            }
              ProductDetails.put(prodtitle, discount);
        }
        Map<String, Integer> filteredProducts = new HashMap<>();
        for(Map.Entry<String, Integer> entry : ProductDetails.entrySet()) {
        if(entry.getValue() > 1) {
            filteredProducts.put(entry.getKey(), entry.getValue());
        }
        }
        for (Map.Entry<String, Integer> entry : filteredProducts.entrySet()) {
                System.out.println("Product: " + entry.getKey()+ " | Discount: " + entry.getValue() + "%");
        }

        System.out.println("End of Test Case 02");
    }

    @Test
    public void testCase03()throws InterruptedException{
        //Open Flipkart
        System.out.println("Start of Test Case 03");
        String url="https://www.flipkart.com/";
        assertTrue(wrapObj.OpenURL(driver,url),"Coffee Mug");  
        System.out.println("Flipkart Opened");  
            
        Actions actions = new Actions(driver);
        actions.moveByOffset(10, 10).click().perform();
        //Enter Search Text
        WebElement searchBox=driver.findElement(By.xpath("//input[@title='Search for Products, Brands and More']"));
        String searchText="Coffee Mug";
        searchBox.sendKeys(searchText,Keys.ENTER); 

        //Validate Search Text
        WebElement searchBox2=driver.findElement(By.xpath("//input[@title='Search for products, brands and more']"));     
        assertTrue(searchText.equalsIgnoreCase(searchBox2.getAttribute("value")),"Search Test is not as Expected");
        System.out.println("Search Text Entered and Validated");

       //Filtering based on Star Rating
       WebElement rating =driver.findElement(By.xpath("//input[@type='checkbox']/following-sibling::div[contains(text(), '4')]"));
       
       assertTrue(wrapObj.ClickElement(driver,rating),"Not able to select rating Checkbox");
       
       Thread.sleep(3000);
       List<Map<String, Object>> productList = new ArrayList<>();
       List<WebElement> SearchResults=driver.findElements(By.xpath("//div[@class='RGLWAk']"));       
       for(WebElement result:SearchResults){
        String title=result.findElement(By.xpath("./child::a[2]")).getAttribute("title");
        String imgURL=result.findElement(By.xpath(".//img")).getAttribute("src");
            List<WebElement> ratings = result.findElements(By.xpath(".//span[@class='PvbNMB']"));
            int reviewCount = 0;
            if (!ratings.isEmpty()) {
                reviewCount = Integer.parseInt(ratings.get(0).getText().replaceAll("[^0-9]", ""));
            }
            Map<String, Object> product = new HashMap<>();
            product.put("title", title);
            product.put("imageUrl", imgURL);
            product.put("reviewCount", reviewCount);
            productList.add(product);
       }
       productList.sort((p1, p2) -> Integer.compare((int) p2.get("reviewCount"),(int) p1.get("reviewCount") ) );
       for (int i = 0; i < Math.min(5, productList.size()); i++) {
        Map<String, Object> product = productList.get(i);        
        System.out.println("Title: " + product.get("title"));
        System.out.println("Image URL: " + product.get("imageUrl"));
    }


        System.out.println("End of Test Case 03");
    }
    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}