package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	WebDriver driver;
	WebDriverWait wait;
	public HomePage(WebDriver driver) {
		this.driver=driver;
		wait=new WebDriverWait(driver,Duration.ofSeconds(20));
	}
	public boolean home() {
		return wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Share Link']"))).isDisplayed();
	}
	//	public void sidebtn() {
//		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@aria-controls='sidebar']"))).click();
//	}
	public void clickmous() {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='MoU']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Mous']"))).click();
	}
	public void viewSignedMou() {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='row-0']//button[@title='View']"))).click();

	}
	
	public boolean checkMou() {
		return wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Download MoU']"))).isDisplayed();
	}
	
	public void back() {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Back']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@alt='ictlogo']"))).click();
	}
	
}
