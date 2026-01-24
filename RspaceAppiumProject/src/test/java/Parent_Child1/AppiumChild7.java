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

public class AppiumChild7 extends AppiumParentMainPage
{
	@Test
	public void wifiSettingName() throws MalformedURLException, InterruptedException
	{
		//MasterMainPage();
		
				obj1.findElement(AppiumBy.accessibilityId("Views")).click();    //click Views using locator 
				
				obj1.findElement(By.xpath("//android.widget.TextView[@content-desc='Gallery']")).click();
				obj1.findElement(By.xpath("	//android.widget.TextView[@content-desc='1. Photos']")).click();
				Thread.sleep(3000);
				
				//Swaping left to right

				WebElement wc1 = obj1.findElement(By.xpath("(//android.widget.ImageView)[1]"));

				//obj1.findElement(By.xpath("(//android.widget.ImageView)[1]")).getAttribute("focusable");
				//Assert.assertEquals(obj1.findElement(By.xpath("(//android.widget.ImageView)[1]")).getAttribute("focusable"), "true");
				//Swipe action
				// swipeGesture
				
				swipeActionleft(wc1,"left");
				/*((JavascriptExecutor) obj1).executeScript("mobile: swipeGesture", ImmutableMap.of(
				    "elementId", ((RemoteWebElement)wc1).getId(),
				    "direction", "left",
				    "percent", 1.0
				));*/
				
				//Assert.assertEquals(obj1.findElement(By.xpath("(//android.widget.ImageView)[1]")).getAttribute("focusable"), "false");
				
				
				//Swaping left to right
				WebElement wc2 = obj1.findElement(By.xpath("(//android.widget.ImageView)[1]"));
				//Assert.assertEquals(obj1.findElement(By.xpath("(//android.widget.ImageView)[1]")).getAttribute("focusable"), "false");

				//Swipe action
				// swipeGesture
				
				swipeActionright(wc2,"right");
				/*((JavascriptExecutor) obj1).executeScript("mobile: swipeGesture", ImmutableMap.of(
				    "elementId", ((RemoteWebElement)wc2).getId(),
				    "direction", "right",
				    "percent", 1.0
				));*/
				
				//Assert.assertEquals(obj1.findElement(By.xpath("(//android.widget.ImageView)[1]")).getAttribute("focusable"), "true");
				
				//tearDown();
				
			}

		}
