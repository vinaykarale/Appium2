package Parent_Child1;

import java.net.MalformedURLException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;

public class AppiumChild5 extends AppiumParentMainPage
{
	@Test
	public void wifiSettingName() throws MalformedURLException, InterruptedException
	{
	   /* // click views using locator
		obj1.findElement(By.xpath("//android.widget.TextView[@content-desc=\'Views']")).click();
		//scroll down
		obj1.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"WebView\"));"));*/
	
	obj1.findElement(By.xpath("//android.widget.TextView[@content-desc=\'Views']")).click();	
	
	ScrollDownAction();
	
	/*boolean canScrollMore;
	do
	{
		    canScrollMore = (Boolean) ((JavascriptExecutor) obj1).executeScript("mobile: scrollGesture", ImmutableMap.of(
		    "left", 100, "top", 100, "width", 200, "height", 200,
		    "direction", "down",
		    "percent", 1.0
		));
	}while(canScrollMore);*/	
	
	Thread.sleep(2000);
	}
}
