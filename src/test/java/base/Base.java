package base;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.UnexpectedAlertBehaviour;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class Base {
	
	protected WebDriver driver;
	Properties prop;
	public void readProp() throws IOException {
		FileReader f1=new FileReader("C:\\Users\\ajaka\\OneDrive\\Desktop\\intership\\automation\\Institution\\src\\test\\resources\\config.properties");
		prop=new Properties();
		prop.load(f1);
	}
	@BeforeTest
	public void driverSetup() throws IOException {
		readProp();
		ChromeOptions options=new ChromeOptions();
//		options.setUnhandledPromptBehaviour(UnexpectedAlertBehaviour.ACCEPT);
		driver=new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(prop.getProperty("url"));
		
	}
//	@AfterTest
	public void driverclose() {
	if (driver!=null){
		driver.close();
	}
	}

}
