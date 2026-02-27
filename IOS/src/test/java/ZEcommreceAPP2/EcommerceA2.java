package ZEcommreceAPP2;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.options.UiAutomator2Options;

public class EcommerceA2 extends AppiumParentMainPage2
{
	
	private static final String AndroiKey = null;

	@Test
	public void bTextT1() throws InterruptedException
	{
         
		 obj1.get("https://www.facebook.com/login.php/");
		 System.out.println(obj1.getTitle());
		 Thread.sleep(4000);
	     obj1.findElement(By.xpath("//input[@id='email']")).sendKeys("Sachin Tendulkar");
	     obj1.findElement(By.xpath("//input[@id='email']")).sendKeys(Keys.ENTER);
	}
	
	
}
