package IOS1;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class RspaceIOSSlider1 extends AppiumParentMainPage
{
	@Test
	public void AliderAction() throws InterruptedException
	{
		WebElement slider = obj1.findElement(AppiumBy.iOSClassChain("**/XCUTElementTypeSlider[~lable == 'AppElem'~"));
		
		slider.sendKeys("0%");
		System.out.println(slider.getAttribute("value"));
		Assert.assertEquals("0%", slider.getAttribute("value"));
		
		Thread.sleep(3000);
		
		slider.sendKeys("1%");
		System.out.println(slider.getAttribute("value"));
		Assert.assertEquals("1000%", slider.getAttribute("value"));
	}
}
