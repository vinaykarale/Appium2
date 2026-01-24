package Parent_Child1;

import java.net.MalformedURLException;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class AppiumChild92 extends AppiumParentMainPage
{
	@Test
	public void wifiSettingName() throws MalformedURLException, InterruptedException
	{
		//MasterMainPage();
		//back , home ,enter
		
		obj1.findElement(AppiumBy.accessibilityId("Preference")).click();
		
		obj1.findElement(By.xpath("//android.widget.TextView[@content-desc='3. Preference dependencies']")).click();
		
		obj1.findElement(By.id("android:id/checkbox")).click();
		
		//obj1.findElement(By.xpath("//android.widget.ListView[@resource-id='android:id/list\']/android.widget.LinearLayout[2]/android.widget.RelativeLayout")).click();
		
		obj1.findElement(By.xpath("//android.widget.LinearLayout[2]")).click();
		
		//obj1.findElement(By.id("android:id/alertTitle")).getText();
		String alerTitle = obj1.findElement(By.id("android:id/alertTitle")).getText();
		Assert.assertEquals(alerTitle, "WiFi settings");
		
		obj1.setClipboardText("Rspace Infotech");
		obj1.findElement(By.id("android:id/edit")).sendKeys(obj1.getClipboardText());
		
		Thread.sleep(3000);
		obj1.pressKey(new KeyEvent(AndroidKey.ENTER));//press key enter
		//index check cancel Index 0 and ok Index 1
		obj1.findElements(AppiumBy.className("android.widget.Button")).get(1).click();
	
		Thread.sleep(3000);
		obj1.pressKey(new KeyEvent(AndroidKey.BACK)); //press key back
		
		Thread.sleep(3000);
		obj1.pressKey(new KeyEvent(AndroidKey.HOME)); //press key Home
		
		
	}
}
