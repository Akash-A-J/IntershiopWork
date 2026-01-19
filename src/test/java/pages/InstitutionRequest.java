package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class InstitutionRequest {
	WebDriver driver;
	WebDriverWait wait;
	public InstitutionRequest(WebDriver driver) {
		this.driver=driver;
		wait=new WebDriverWait(driver,Duration.ofSeconds(20));
	}
	public boolean checkInsti() {
		return wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//p[text()='Institution Requests']"))).isDisplayed();
	}
	public void clickinsti() {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//p[text()='Institution Requests']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Pending']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='In Progress']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Completed']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='All']"))).click();
	}
	public void sendReply(String msg) {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@title='View'])[1]"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Send Reply']"))).click();
		WebElement reply=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//textarea[@placeholder='Type your reply here...']")));
		reply.sendKeys(msg);
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Submit Reply']"))).click();
	}
	
	public void createRequests(String name, String mail, String msg) {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Create Request']"))).click();
		WebElement dropdown = driver.findElement(By.xpath("//select[option[normalize-space()='Select Program']]"));
		Select program = new Select(dropdown);
		program.selectByVisibleText("Certified Specialist in Software Testing");
		WebElement uname=driver.findElement(By.xpath("//input[@placeholder='Enter your name']"));
		uname.sendKeys(name);
		WebElement email=driver.findElement(By.xpath("//input[@placeholder='Enter your email']"));
		email.sendKeys(mail);
		WebElement message=driver.findElement(By.xpath("//textarea[@placeholder='Enter your message']"));
		message.sendKeys(msg);
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Submit']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@alt='ictlogo']"))).click();
	}

}
