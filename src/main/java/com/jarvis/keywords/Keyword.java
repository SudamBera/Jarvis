package com.jarvis.keywords;

import java.awt.AWTException;
import java.awt.Robot;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;
import com.jarvis.errors.invalidBrowserError;
import com.jarvis.exceptions.InvalidSelectorException;

public class Keyword {
	private static RemoteWebDriver driver = null;

	/**
	 * This method returns the driver instance. make sure, before calling this
	 * method one should call {@ code openBrwser(String browserName)} method so that
	 * it can be initialize driver instance
	 * 
	 * @return driver instance
	 * 
	 */
	public static RemoteWebDriver getDriver() {
		return driver;
	}

	public void openbrowser(String browserName) {
		if (browserName.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
			System.out.println("openening chrome browser");
		} else if (browserName.equalsIgnoreCase("Firefox")) {
			driver = new FirefoxDriver();
			System.out.println("openening Firefix Driver ");
		} else if (browserName.equalsIgnoreCase("Safari")) {
			driver = new SafariDriver();
			System.out.println("openening Safari browser ");
		} else {
			throw new invalidBrowserError(browserName);
		}
	}

	public void openUrl(String url) {
		driver.get(url);
		System.out.println("launching url");
	}

	public void closeWindow() {
		driver.close();
		System.out.println("closing window");
	}

	public void quiteAllWindows() {
		driver.quit();
		System.out.println("Closing all windows");
	}

	public void clickon(String locatorType, String locatorvalue) {
		if (locatorType.equalsIgnoreCase("id")) {
			driver.findElement(By.id(locatorvalue)).click();

		} else if (locatorType.equalsIgnoreCase("CSS")) {
			driver.findElement(By.cssSelector(locatorvalue)).click();

		} else if (locatorType.equalsIgnoreCase("xpath")) {
			driver.findElement(By.xpath(locatorvalue)).click();

		} else if (locatorType.equalsIgnoreCase("className")) {
			driver.findElement(By.className(locatorvalue)).click();

		} else if (locatorType.equalsIgnoreCase("tagname")) {
			driver.findElement(By.tagName(locatorvalue)).click();

		} else if (locatorType.equalsIgnoreCase("name")) {
			driver.findElement(By.name(locatorvalue)).click();

		} else if (locatorType.equalsIgnoreCase("lintText")) {
			driver.findElement(By.linkText(locatorvalue)).click();

		} else if (locatorType.equalsIgnoreCase("partialLinkText")) {
			driver.findElement(By.partialLinkText(locatorvalue)).click();
		} else {
			throw new InvalidSelectorException(locatorType);
		}
	}

	public void enterText(String locatorType, String locatorvalue, CharSequence... text) {
		if (locatorType.equalsIgnoreCase("id")) {
			driver.findElement(By.id(locatorvalue)).sendKeys(text);

		} else if (locatorType.equalsIgnoreCase("css")) {
			driver.findElement(By.cssSelector(locatorvalue)).sendKeys(text);

		} else if (locatorType.equalsIgnoreCase("xpath")) {
			driver.findElement(By.xpath(locatorvalue)).sendKeys(text);

		} else if (locatorType.equalsIgnoreCase("className")) {
			driver.findElement(By.className(locatorvalue)).sendKeys(text);

		} else if (locatorType.equalsIgnoreCase("tagname")) {
			driver.findElement(By.tagName(locatorvalue)).sendKeys(text);

		} else if (locatorType.equalsIgnoreCase("name")) {
			driver.findElement(By.name(locatorvalue)).sendKeys(text);

		} else if (locatorType.equalsIgnoreCase("lintText")) {
			driver.findElement(By.linkText(locatorvalue)).sendKeys(text);

		} else if (locatorType.equalsIgnoreCase("partialLinkText")) {
			driver.findElement(By.partialLinkText(locatorvalue)).sendKeys(text);
		} else {
			throw new InvalidSelectorException(locatorType);
		}
	}

	public void hitKey(int keycode) {
		try {
			Robot robo = new Robot();
			robo.keyPress(keycode);
			robo.keyRelease(keycode);
		} catch (AWTException e) {
			e.printStackTrace();
		}

	}
	public List<String> getTexts(String locatorType, String locatorvalue) {
		
		
		List<String> texts = new ArrayList<String>();
		List<WebElement> elements = new ArrayList<WebElement>();
		
		
		if (locatorType.equalsIgnoreCase("id")) {
			 elements = driver.findElements(By.id(locatorvalue));

		} else if (locatorType.equalsIgnoreCase("css")) {
			elements = driver.findElements(By.cssSelector(locatorvalue));

		} else if (locatorType.equalsIgnoreCase("xpath")) {
			elements = driver.findElements(By.xpath(locatorvalue));

		} else if (locatorType.equalsIgnoreCase("className")) {
			elements =driver.findElements(By.className(locatorvalue));

		} else if (locatorType.equalsIgnoreCase("tagname")) {
			elements = driver.findElements(By.tagName(locatorvalue));

		} else if (locatorType.equalsIgnoreCase("name")) {
			elements =driver.findElements(By.name(locatorvalue));

		} else if (locatorType.equalsIgnoreCase("lintText")) {
			elements =driver.findElements(By.linkText(locatorvalue));

		} else if (locatorType.equalsIgnoreCase("partialLinkText")) {
			elements =driver.findElements(By.partialLinkText(locatorvalue));
		} else {
			throw new InvalidSelectorException(locatorType);
		}
	
	 for(WebElement element : elements) {
		  
		 texts.add(element.getText());
		 
		  
		
	 }
	
		 return texts;
		 
	}
	
}
