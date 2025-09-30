package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingDropdownCheckbox {

	public static void main(String[] args) {
    System.setProperty("webdriver.chrome.driver", "Path_to_chromedriver");
    WebDriver driver = new ChromeDriver();
    driver.get("URL_to Page");
    driver.manage().window().maximize();
    
    //dropdown select
    WebElement dropdown =  driver.findElement(By.id("id1"));
    Select sel =  new Select(dropdown);
    sel.selectByIndex(0);
    //sel.selectByValue("value");
    //sel.selectByVisibleText("text");
    
    //checkbox select
    WebElement checkEle = driver.findElement(By.xpath("xpath"));
    if(!checkEle.isSelected()) {
    	checkEle.click();
    	System.out.println("Checkbox selected");
    }
	}

}
