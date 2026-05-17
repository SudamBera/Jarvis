package jarvis;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

import org.checkerframework.checker.units.qual.m2;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.jarvis.keywords.Keyword;
import com.jarvis.waits.WaitFor;

public class Testcases {

	@Test
	public void m1() {
		RemoteWebDriver driver = new FirefoxDriver();

		driver.get("https://www.myntra.com/");
		driver.findElement(By.cssSelector("div.desktop-query>input[placeholder*=\"Search for\"]")).sendKeys("levis",
				Keys.ENTER);

		FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
		wait.pollingEvery(Duration.ofMillis(500));
		wait.withTimeout(Duration.ofSeconds(60));
		wait.ignoring(NoSuchElementException.class);
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.cssSelector("h3.product-brand"), 1));

		List<WebElement> productTitles = driver.findElements(By.cssSelector("h3.product-brand"));

		SoftAssert softly = new SoftAssert();

		for (WebElement productTitle : productTitles) {
			String text = productTitle.getText();
			System.out.println("checking+ :" + text);
			softly.assertTrue(text.contains("Levis"));
		}
		softly.assertAll();
		// driver.quit();
	}

	@Test
	public void VerifyTheLevisProductOnMyntra() {
		Keyword keyword = new Keyword();
		keyword.openbrowser("firefox");
		keyword.openUrl("https://www.myntra.com");
		keyword.enterText("CSS", "div.desktop-query>input[placeholder*=\"Search for\"]", "Levis", Keys.ENTER);

		WaitFor.numberOfElementsToBeMoreThan("css", "h3.product-brand", 1);
		List<String> productTitles = keyword.getTexts("css", "h3.product-brand");

		SoftAssert softly = new SoftAssert();

		for (String productTitle : productTitles) {

			System.out.println("checking: " + productTitle);

			softly.assertTrue(productTitle.contains("Levis"));
		}

		keyword.quiteAllWindows();
	}

}
