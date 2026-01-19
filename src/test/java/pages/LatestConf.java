package pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LatestConf {
	
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	public LatestConf(WebDriver driver) {
		this.driver=driver;
		wait=new WebDriverWait(driver,Duration.ofSeconds(40));
		js= (JavascriptExecutor) driver;
	}

	public void confirmation() throws InterruptedException {
		Thread.sleep(2000);
		WebElement clicks=driver.findElement(By.xpath("//span[text()='Confirm']"));
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", clicks);
	    js.executeScript("arguments[0].click();", clicks);

	    By agreeLabel = By.xpath("//label[contains(normalize-space(.),'I agree')]");

	    WebElement label = wait.until(ExpectedConditions.visibilityOfElementLocated(agreeLabel));
	    ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView({block:'center'});", label);
	    ((JavascriptExecutor)driver).executeScript("arguments[0].click();", label);

	    
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Send OTP']"))).click();
		
	}
	
	public void otp(String num) {
		WebElement otpnum=driver.findElement(By.xpath("//input[@placeholder='6-digit OTP']"));
		otpnum.sendKeys(num);
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='Verify OTP']"))).click();
		
	}
	public boolean errmsg() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Invalid OTP.']"))).isDisplayed();
	}
	public void back() {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@alt='ictlogo']"))).click();
	}
}


