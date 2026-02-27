package IOS1;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class IOSGesture extends AppiumParentMainPage
{
	@Test
	public void LongPressAction()
	{
		obj1.findElement(AppiumBy.accessibilityId("Steppers")).click();
		obj1.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeButton[~lable == 'Incerment'~]"));
		WebElement we1 = obj1.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeButton[~lable == 'Incerment'~]"));
		Map <String,Object> LP1 = new HashMap<>();
		LP1.put("element", ((RemoteWebElement)we1).getId());
		LP1.put("duration", 5);
		obj1.executeScript("mobile:touchAndHold", LP1);
		
		//obj1.executeScript("mobile:touchAndHold", null);
	}
}
