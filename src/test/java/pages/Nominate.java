package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Nominate {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	public Nominate(WebDriver driver) {
		this.driver=driver;
		wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		js= (JavascriptExecutor) driver;
	}
	public boolean checkButton() {
		return wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//p[text()='Nominate Faculty/Student']"))).isDisplayed();
	}
	public void clickButton() {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//p[text()='Nominate Faculty/Student']"))).click();
	}
	public void register() {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Register Now']"))).click();
		WebElement back=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='<- Back']")));
		js.executeScript("arguments[0].scrollIntoView(true);", back);
		back.click();
	}
	public void nominationHistory() {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Nomination History']"))).click();
		WebElement filter=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Filter']")));
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", filter);
	    js.executeScript("arguments[0].click();", filter);
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Success']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//tr//button[@title='View Details'])[1]"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Close']"))).click();		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//tr//button[@title='Export Participants'])[1]"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Export']"))).click();
		WebElement back=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='<- Back']")));	
		js.executeScript("arguments[0].scrollIntoView(true);", back);
		back.click();
	}
	
}
