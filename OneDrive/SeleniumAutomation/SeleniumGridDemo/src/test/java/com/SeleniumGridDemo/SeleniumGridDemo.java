package com.SeleniumGridDemo;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class SeleniumGridDemo {

	@Test
	public void test1() throws InterruptedException {
		try {
			System.out.println("Test1 started...");
			DesiredCapabilities desiredCapabilities = new DesiredCapabilities();
			desiredCapabilities.setBrowserName("chrome");
			desiredCapabilities.setPlatform(Platform.WIN11);
			
			WebDriver driver = new RemoteWebDriver(new URL("http://192.168.0.105:4444/wd/hub"),desiredCapabilities);
			driver.manage().window().maximize();
			driver.get("https://www.google.com/");
			System.out.println("Title of the page is: "+driver.getTitle());
			Thread.sleep(5000);
			driver.quit();
			System.out.println("Test1 Ended...");
		} catch (MalformedURLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	@Test
	public void test2() throws InterruptedException {
		try {
			System.out.println("Test2 started...");
			DesiredCapabilities desiredCapabilities = new DesiredCapabilities();
			desiredCapabilities.setBrowserName("chrome");
			desiredCapabilities.setPlatform(Platform.WIN11);
			
			WebDriver driver = new RemoteWebDriver(new URL("http://192.168.0.105:4444/wd/hub"),desiredCapabilities);
			driver.manage().window().maximize();
			driver.get("https://www.google.com/");
			System.out.println("Title of the page is: "+driver.getTitle());
			Thread.sleep(5000);
			driver.quit();
			System.out.println("Test2 Ended...");
		} catch (MalformedURLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	@Test
	public void test3() throws InterruptedException {
		try {
			System.out.println("Test1 started...");
			DesiredCapabilities desiredCapabilities = new DesiredCapabilities();
			desiredCapabilities.setBrowserName("chrome");
			desiredCapabilities.setPlatform(Platform.WIN11);
			
			WebDriver driver = new RemoteWebDriver(new URL("http://192.168.0.105:4444/wd/hub"),desiredCapabilities);
			driver.manage().window().maximize();
			driver.get("https://www.google.com/");
			System.out.println("Title of the page is: "+driver.getTitle());
			Thread.sleep(5000);
			driver.quit();
			System.out.println("Test3 Ended...");
		} catch (MalformedURLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
