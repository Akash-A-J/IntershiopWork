package pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LatestIctak {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	public LatestIctak(WebDriver driver) {
		this.driver=driver;
		wait=new WebDriverWait(driver,Duration.ofSeconds(40));
		js= (JavascriptExecutor) driver;
	}

	public void digitalmou() {

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//p[text()='/institution/mou']"))).click();
	}
}

