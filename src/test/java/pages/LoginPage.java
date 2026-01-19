package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	
	WebDriver driver;
	WebDriverWait wait;
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		wait=new WebDriverWait(driver,Duration.ofSeconds(40));
	}
	public boolean checkText() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Institution Login']"))).isDisplayed();
	}
	public void email(String mail) {
		WebElement name=driver.findElement(By.id("email"));
		name.clear();
		name.sendKeys(mail);
	}
	public void pass(String passw) {
		WebElement password=driver.findElement(By.id("password"));
		password.clear();
		password.sendKeys(passw);
	}
	public void signin() {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']"))).click();
	}
	public boolean failedlogin() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'text-red-600') and contains(.,'Login failed')]"))).isDisplayed();
	}
}
