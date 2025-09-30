package Java;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DeleteDocFolder {

	public static void main(String[] args) {
		// Set the path to your WebDriver executable
		System.setProperty("webdriver.chrome.driver", "/home/excellarate/Documents/chromedriver");

		// Initialize the WebDriver
		WebDriver driver = new ChromeDriver();

		try {
			// Navigate to OneDrive login page
			driver.get("https://onedrive.live.com/?id=root&cid=94EB4790D5043580");

			// Wait for the page to load
			Thread.sleep(2000); // Adjust the sleep time as needed
			driver.findElement(By.xpath("//input[@type=\"email\"]")).sendKeys("sachin.ghare@synerzip.com");
			driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
			// Check if the "Documents" folder exists
			List<WebElement> documentsFolder = driver.findElements(By.xpath("//div[text()='Documents']"));

			if (documentsFolder.size() > 0) {
				// Click the "Documents" folder
				documentsFolder.get(0).click();

				// Wait for the folder to open
				Thread.sleep(2000);

				// Select the "Documents" folder
				WebElement selectFolderCheckbox = driver.findElement(By.xpath("//span[@aria-label='Documents']"));
				selectFolderCheckbox.click();

				// Click the delete button
				WebElement deleteButton = driver.findElement(By.xpath("//span/i[@data-icon-name='delete']"));
				deleteButton.click();

				// Confirm the deletion
				WebElement confirmDeleteButton = driver.findElement(By.xpath("//button[@id='YesButton345']"));
				confirmDeleteButton.click();

				// Wait for the deletion to complete
				Thread.sleep(2000);
			}

			// Continue with the rest of your automation
			// For example, opening and downloading the file

		} catch (InterruptedException e) {
			e.printStackTrace();
		} finally {
			// Close the browser
			// driver.quit();
		}
	}

}
