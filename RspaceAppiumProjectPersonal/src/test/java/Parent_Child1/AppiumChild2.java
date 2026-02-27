package Parent_Child1;

import java.net.MalformedURLException;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class AppiumChild2 extends AppiumParentMainPage
{
	@Test
	public void wifiSettingName() throws MalformedURLException
	{
		//MasterMainPage();
		obj1.findElement(AppiumBy.accessibilityId("Preference")).click();
		
		obj1.findElement(By.xpath("//android.widget.TextView[@content-desc='3. Preference dependencies']")).click();
		
		obj1.findElement(By.id("android:id/checkbox")).click();
		
		//obj1.findElement(By.xpath("//android.widget.ListView[@resource-id='android:id/list\']/android.widget.LinearLayout[2]/android.widget.RelativeLayout")).click();
		
		obj1.findElement(By.xpath("//andro id.widget.LinearLayout[2]")).click();
		
		//obj1.findElement(By.id("android:id/alertTitle")).getText();
		String alerTitle = obj1.findElement(By.id("android:id/alertTitle")).getText();
		Assert.assertEquals(alerTitle, "WiFi settings");
		
		obj1.findElement(By.id("android:id/edit")).sendKeys("Rspace Infotech ");
		//index check cancel Index 0 and ok Index 1
		obj1.findElements(AppiumBy.className("android.widget.Button")).get(1).click();
	}
}
