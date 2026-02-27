package IOS1;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class ScrollDown extends AppiumParentMainPage

{
	@Test
	public void ScrollAction() throws InterruptedException 
	{
		WebElement we2 = obj1.findElement(AppiumBy.accessibilityId("Web View"));
		Map <String,Object> LP2 = new HashMap<>();
		LP2.put("element", ((RemoteWebElement)we2).getId());
		//LP1.put("duration", 5);
		obj1.executeScript("mobile:Scroll", LP2);
		obj1.findElement(AppiumBy.accessibilityId("Web View")).click();
		Thread.sleep(3000);
		obj1.findElement(By.xpath("//XCUIElementTypeButton[@name='UIKitCatalog']")).click();
		obj1.findElement(AppiumBy.accessibilityId("Picker View")).click();
		
		obj1.findElement(AppiumBy.accessibilityId("Red color component value")).sendKeys("80");
		obj1.findElement(AppiumBy.accessibilityId("Green color component value")).sendKeys("220");
		obj1.findElement(AppiumBy.iOSNsPredicateString("lable == 'Blue color component value'")).sendKeys("105");
		
		String number = obj1.findElement(AppiumBy.iOSNsPredicateString("lable == 'Blue color component value'")).getText();
		//Assert.assertEquals(number, "105");
		Assert.assertEquals(number, "200");
	}
	
}
