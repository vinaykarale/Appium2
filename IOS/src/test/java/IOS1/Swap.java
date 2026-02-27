package IOS1;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class Swap extends AppiumParentMainPage
{
	@Test
	public void SwipeAction()
	{
		Map<String,String> LP3 = new HashMap<String,String>();
		LP3.put("bundleID", "Map<String,String>");
		obj1.executeScript("mobile:launchApp", LP3);
		obj1.findElement(AppiumBy.iOSNsPredicateString("lable == 'All Photos")).click();
		//obj1.findElements(AppiumBy.iOSClassChain("**/XCUTElementTypeCell"));
		List<WebElement> allPhotos = obj1.findElements(AppiumBy.iOSClassChain("**/XCUTElementTypeCell"));
		allPhotos.size();
		System.out.println(allPhotos.size());
		
		for(int i =0; i<allPhotos.size(); i++);
		{
		obj1.findElement(By.xpath("**/XCUTElementTypeCell[1]")).click();
		Map<String,String> LP4 = new HashMap<String,String>();
		LP4.put("direction", "left");
		obj1.executeScript("mobile:ewipe", LP4);
		
		}
		
		obj1.navigate().back();
		obj1.findElement(AppiumBy.accessibilityId("Albums")).click();
	}
}
