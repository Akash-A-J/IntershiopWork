package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UpcomingPrgm {
	WebDriver driver;
	WebDriverWait wait;
	public UpcomingPrgm(WebDriver driver) {
		this.driver=driver;
		wait=new WebDriverWait(driver,Duration.ofSeconds(20));
	}
	public void viewAll() {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='View All']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='✖']"))).click();
	}

}
