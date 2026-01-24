package Parent_Child1;

import java.net.MalformedURLException;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class AppiumChild1 extends AppiumParentMainPage
{
	@Test
	public void wifiSettingName() throws MalformedURLException
	{
		//MasterMainPage();
		obj1.findElement(AppiumBy.accessibilityId("Preference")).click();
		
		obj1.findElement(By.xpath("//android.widget.TextView[@content-desc=\"1. Preferences from XML\"]")).click();
		
		obj1.findElement(By.id("android:id/checkbox")).click();
		
		//obj1.findElement(By.xpath("//android.widget.ListView[@resource-id='android:id/list\']/android.widget.LinearLayout[2]/android.widget.RelativeLayout")).click();
		
		obj1.findElement(By.xpath("//android.widget.LinearLayout[1]")).click();
		obj1.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.RelativeLayout\").instance(1)")).click();
		//obj1.findElement(AppiumBy.xpath("//android.widget.ListView[@resource-id=\"android:id/list\"]/android.widget.LinearLayout[2]/android.widget.RelativeLayout")).click();
		obj1.findElement(By.id("android:id/edit")).sendKeys("Rspace Infotech ");
		//index check cancel Index 0 and ok Index 1
		obj1.findElements(AppiumBy.className("android.widget.Button")).get(1).click();
		
	}	
	
}	






