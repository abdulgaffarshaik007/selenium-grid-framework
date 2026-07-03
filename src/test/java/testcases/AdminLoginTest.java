package testcases;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.Platform;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class AdminLoginTest 
{

	
//	@Parameters({"browser"})
//	@Test
//	//public void checkAdminLogin(String br) throws MalformedURLException
//	{
//		
//		DesiredCapabilities cap = new DesiredCapabilities();
//		cap.setBrowserName(br);		
//		
//		URL huburl = new URL("http://192.168.1.73:4444/wd/hub");
//		
//		RemoteWebDriver driver = new RemoteWebDriver(huburl, cap);
//				
//		driver.get("http://orangehrm.qedgetech.com");		
//		driver.findElement(By.id("txtUsername")).sendKeys("Admin");		
//		driver.findElement(By.id("txtPassword")).sendKeys("Qedge123!@#");		
//		driver.findElement(By.id("btnLogin")).click();
//		
//	}
//	

	@Test
	@Parameters("browser")
	public void checkAdminLogin(@Optional("chrome") String br) throws MalformedURLException {

	    System.out.println("Browser = " + br);

	    DesiredCapabilities cap = new DesiredCapabilities();
	    cap.setBrowserName(br);

	    URL huburl = new URL("http://192.168.1.73:4444/wd/hub");

	    RemoteWebDriver driver = new RemoteWebDriver(huburl, cap);

	    driver.get("http://orangehrm.qedgetech.com");
	}}

