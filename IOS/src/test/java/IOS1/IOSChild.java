package IOS1;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class IOSChild extends AppiumParentMainPage
{
	@Test
	public void RspaceIOSTest()
	{
		//xpath, classname, IOS, iosClassChain, IOSPredicateStrinng, accessiblity id, id
		obj1.findElement(AppiumBy.accessibilityId("Alert View")).click();
		obj1.findElement(By.xpath("//XCUITElementTypeStaticText[@name='Text Entry']")).click();
		obj1.findElement(AppiumBy.iOSClassChain("/XCUIElementTypeStaticText[~lable =='Test Entry~]")).click();
		obj1.findElement(AppiumBy.iOSClassChain("/XCUIElementTypeCell")).sendKeys("Repace Infotech");
		obj1.findElement(AppiumBy.accessibilityId("OK")).click();
		//obj1.findElement(AppiumBy.iOSNsPredicateString("Type == 'XCUIElementTypeStaticText' AND value == 'Conform / Cancle"));
		obj1.findElement(AppiumBy.iOSNsPredicateString("Type == 'XCUIElementTypeStaticText' AND value == BEGINSWITh[c]  'Confirm'")); 
		//obj1.findElement(AppiumBy.iOSNsPredicateString("Type == 'XCUIElementTypeStaticText' AND value == BEGINSWITh[c]  'Cancle'"));
		obj1.findElement(AppiumBy.iOSNsPredicateString("lable == 'Conform'")).click();
		obj1.findElement(AppiumBy.iOSNsPredicateString("lable == 'Conform'")).getText();
		System.out.println("text");
		obj1.findElement(AppiumBy.iOSNsPredicateString("lable == 'Conform'")).click();
		
		
		
	}
}
