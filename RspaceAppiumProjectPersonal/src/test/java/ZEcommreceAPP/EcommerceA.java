package ZEcommreceAPP;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class EcommerceA extends AppiumParentMainPage
{
	
	@Test
	public void FillFrom1()
	{

		 obj1.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Rsapce");
		 obj1.hideKeyboard();   //hide keyboard------ keyboard hide and open
		 obj1.findElement(By.id("com.androidsample.generalstore:id/radioFemale")).click();
		 obj1.findElement(By.id("com.androidsample.generalstore:id/spinnerCountry")).click();
		 //scrolling
		 obj1.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Belgium\"));")); 
		 obj1.findElement(By.xpath("//android.widget.TextView[@text=\'Belgium']")).click();	
		 obj1.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
		
			
		 
	}
	
}
