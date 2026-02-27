package Parent_Child1;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.touch.offset.ElementOption;

public class AppiumChild1 extends AppiumParentMainPage
{
	@Test
	public void wifiSettingName() throws MalformedURLException
	{
		// New syntex for Appium 
		obj1.findElement(AppiumBy.accessibilityId("")).click();
		obj1.findElement(AppiumBy.className("")).click();
		obj1.findElement(AppiumBy.androidUIAutomator(""));
		
		
		
		//Gesture
		// 1.Long Press Gesture
		WebElement we1= obj1.findElement(By.xpath(""));
		((JavascriptExecutor) obj1).executeScript("mobile: longClickGesture", ImmutableMap.of("elementID",((RemoteWebElement)we1).getId(),"duration",2000));
		
		WebElement we = obj1.findElement(By.xpath(""));
		((JavascriptExecutor)obj1).executeScript("mobile: longClickGesture", ImmutableMap.of("elementID",((RemoteWebElement)we).getId(),"duration",2000));
		
		WebElement we2=obj1.findElement(By.xpath(""));
		((JavascriptExecutor)obj1).executeScript("mobile: longClickGesture", ImmutableMap.of("elementId",((RemoteWebElement)we2).getId(),"duration",2000));
		
		
		// 2.Scroll Down
		//1 .
		 obj1.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Belgium\"));")); 
		 
		 obj1.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"\"));"));
		 obj1.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollInntoView(text(\"belgium\"));"));
		 obj1.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoVieew(text(\"belgium\"));"));
		 obj1.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"belgium\"));"));
		 
		 
		 
		
		//2. 
		boolean canScrollMore;
		do
		{
		boolean canScrollMore = (Boolen) ((JavascriptExecutor)obj1).executeScript("mobile: scrollGesture", ImmutableMap.of(
				"left",100,"top",100,"width",200,"height",200,
				"direction", "down",
				"persent", 3.0
				));	
		
		}while(canScrollMore);
		
		
		
		
		
		//Type 1 Scroll down
		obj1.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"webView\"));"));
		Thread.sleep(2000);
		
		
		
		// 3. Swipe Gesture 
		((JavascriptExecutor) obj1).executeScript("mobile: swipeGesture", ImmutableMap.of(
				"elementId",((RemoteWebElement)we1).getId(),
				"direction", "left",
				"persent", 0.75
				));	
		
	
		
		// 2.Assertion Validation 
		//	1. Equal
		String sobj = obj1.findElement(By.xpath("")).getText();
		Assert.assertEquals(sobj, " ");
		// 	2.True
		Assert.assertTrue(obj1.findElement(By.id("")).isDisplayed());
		
		//Drag and Drop 
		//Click core Area 
		WebElement source = obj1.findElements(By.id("")).get(2);
		WebElement target = obj1.findElements(By.id("")).get(5);
		TouchAction action = new TouchAction ((MobileDriver) obj1);
		action.longPress(ElementOption.element(Source)).moveTo(ElementOption.element(target)).release().perform();
		
		WebElement source = obj1.findElements(By.id("")).get(2);
		WebElement target = obj1.findElements(By.id("")).get(5);
		TouchAction action = new TouchAction((MobileDriver) obj1);
		action.longPress(ElementOption.element(source)).moveTo(ElementOption.element(target)).release().perform();
		
		
		
		//Horizontal Scrolling 
		WebElement obj = obj1.findElement(By.id(""));
		String val = obj1.findElement(By.id("")).getText();
		TouchAction action1 = new TouchAction ((MobileDriver) obj1);
		action1.longPress(ElementOption.element(obj)).moveTo(ElementOption.element(obj1,250,250)).release().perform();
		
		WebElement obj1 = obj1.findElement(By.id(""));
		String val = obj1.findElement(By.id("")).getText();
		TouchAction action = new TouchAction((MobileDriver)obj1);
		
		
		//Vertical Scorelling 
		
		obj1.findElements(By.id("")).get(10).click();
		//capturing all the list items
		AndroidElement list = (AndroidElement)obj1.findElement(By.id(""));
		//Scrolling Down till we get the Element 
		MobileElement listitem = (MobileElement) obj1.findElement("new Uiscrollable(new Uiselector()).scrollIntoView("+"new UiSelector().description(\"Switches\"));"));
		listitem.click();
		
		// Key Event 
		
		obj1.pressKey(new KeyEvent(AndroidKey.ENTER));
		// Press KeyBack
		obj1.pressKey(new KeyEvent(AndroidKey.BACK));
		// Press Home
		obj1.pressKey(new KeyEvent(AndroidKey.HOME));
		
		// Copy Pest 
		obj1.setClipboardText("Rspace");
		obj1.findElement(By.id("")).sendKeys(obj1.getClipboardText());
		
		obj1.setClipboardText("Rspace");
		obj1.findElement(By.id("")).sendKeys(obj1.getClipboardText());
		
		obj1.setClickBoardText("");
		obj1.findElement(By.xpath("")).sendKeys(obj1.getClickboardText());
			
		
		// Roated Screen 
		DeviceRotion landScape = new DeviceRoation(0,0,90);
		obj1.rotate(landScape);
		DeviceRotion landScape = new DeviceRotion(0,0,90);
		obj1.rotate(landScape);
		DeviceRotation landScape = new DeviceRotation(0,0,90);
		obj1.rotate(landScape);
		
		
		// Index Cancel (0), OK (1)
		obj1.findElements(AppiumBy.className("")).get(1).click();  // OK
		obj1.findElements(AppiumBy.className("")).get(0).click();  // Cancel
		obj1.findElements(AppiumBy.accessibilityId("")).get(0).click();
		obj1.findElements(AppiumBy.name("")).get(1).click();
		obj1.findElements(AppiumBy.className("")).get(0).click();
		obj1.findElements(AppiumBy.className("")).get(0).click();
		
		obj1.findElements(AppiumBy.className("")).get(0).click();
		obj1.findElements(AppiumBy.className("")).get(1).click();
		
		
		
		// Java Collections 
		ArrayList myList= new ArrayList();
		
		
		
	}
	
}	