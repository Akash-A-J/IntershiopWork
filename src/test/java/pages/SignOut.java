package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SignOut {

	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	public SignOut(WebDriver driver) {
		this.driver=driver;
		wait=new WebDriverWait(driver,Duration.ofSeconds(40));
		js= (JavascriptExecutor) driver;
	}
	public boolean sign() {
		return wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@alt='User']"))).isDisplayed();
	}
	public void user() {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@alt='User']"))).click();
	}
	public void signOut() {
		wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Sign Out"))).click();
	}
}
