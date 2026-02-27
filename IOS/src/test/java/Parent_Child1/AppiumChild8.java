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

public class AppiumChild8 extends AppiumParentMainPage
{
	@Test
	public void wifiSettingName() throws MalformedURLException, InterruptedException
	{
		//MasterMainPage();
		//Drag and Drop
		
				obj1.findElement(AppiumBy.accessibilityId("Views")).click();    //click Views using locator 
				
				obj1.findElement(AppiumBy.accessibilityId("Drag and Drop")).click(); 
				
				WebElement source1 = obj1.findElement(By.id("io.appium.android.apis:id/drag_dot_1"));
				
				((JavascriptExecutor) obj1).executeScript("mobile: dragGesture", ImmutableMap.of(
					    "elementId", ((RemoteWebElement) source1).getId(),
					    "endX", 611,
					    "endY", 558
					));
				
				Thread.sleep(3000);
				
				String result1 = obj1.findElement(By.id("io.appium.android.apis:id/drag_result_text")).getText();
				Assert.assertEquals(result1, "Dropped!");
				
			}

		}
