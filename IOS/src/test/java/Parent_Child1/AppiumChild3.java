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

public class AppiumChild3 extends AppiumParentMainPage
{
	@Test
	public void wifiSettingName() throws MalformedURLException
	{
		//MasterMainPage();
		obj1.findElement(By.xpath("//android.widget.TextView[@content-desc=\'Views\']")).click();
		
		obj1.findElement(By.xpath("//android.widget.TextView[@content-desc=\'Expandable Lists\']")).click();
		
		obj1.findElement(By.xpath("//android.widget.TextView[@content-desc=\'1. Custom Adapter\']")).click();
		
		WebElement we1 = obj1.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"People Names\")"));
		//long click press 
		((JavascriptExecutor) obj1).executeScript("mobile: longClickGesture", ImmutableMap.of("elementId",((RemoteWebElement) we1).getId(),"duration",2000));
	}
}
