package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Faq {
	WebDriver driver;
	WebDriverWait wait;
	public Faq(WebDriver driver) {
		this.driver=driver;
		wait=new WebDriverWait(driver,Duration.ofSeconds(20));
	}
	public boolean checkFaq() {
		return wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//p[text()='FAQ']"))).isDisplayed();
	}
	public void clickFaq() {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//p[text()='FAQ']"))).click();
	}
	public void questions() {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='How do I sign or view a Memorandum of Understanding (MoU)?']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='What types of training programs are available through ICTAK?']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='How can I nominate faculty or students for ICTAK programs?']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='What is the minimum number of students required for training programs?']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='How do I submit an institution request?']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@alt='ictlogo']"))).click();

	}
}
