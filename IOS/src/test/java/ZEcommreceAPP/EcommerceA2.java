package ZEcommreceAPP;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class EcommerceA2 extends AppiumParentMainPage
{
	
	@Test
	public void FillFrom1()
	{
		//after click empty text box and all select your prefect toast
		 obj1.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
		 String TM = obj1.findElement(By.xpath("(//android.widget.Toast)[1]")).getAttribute("name");
		 Assert.assertEquals(TM, "Please enter your name");
		 
	}
	
}
