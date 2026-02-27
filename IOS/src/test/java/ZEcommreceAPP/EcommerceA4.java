package ZEcommreceAPP;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class EcommerceA4 extends AppiumParentMainPage
{
	
	@Test
	public void FillFrom1() throws InterruptedException
	{
         //add to cart one product
		 obj1.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Rsapce");
		 obj1.hideKeyboard();   //hide keyboard------ keyboard hide and open
		 obj1.findElement(By.id("com.androidsample.generalstore:id/radioFemale")).click();
		 obj1.findElement(By.id("com.androidsample.generalstore:id/spinnerCountry")).click();
		 //scrolling
		 obj1.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Belgium\"));")); 
		 obj1.findElement(By.xpath("//android.widget.TextView[@text=\'Belgium']")).click();	
		 obj1.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
		 
		 obj1.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Nike SFB Jungle\"));")); //scroll down
		// obj1.findElements(By.id("com.androidsample.generalstore:id/productAddCart")).size();
			
		 int PC = obj1.findElements(By.id("com.androidsample.generalstore:id/productName")).size();//convert string to int ----total size
		 
		 for(int i=0; i<PC; i++)//using for loop
		 {
			 String PN = obj1.findElements(By.id("com.androidsample.generalstore:id/productName")).get(i).getText();//convert int to string
	         if(PN.equalsIgnoreCase("Nike SFB Jungle"))//condition match
		     {
			       obj1.findElements(By.id("com.androidsample.generalstore:id/productAddCart")).get(i).click();//add to cart
		     }
		 
		 }
		 
		 obj1.findElement(By.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();//click on basket button cart
		
		 WebDriverWait ww = new  WebDriverWait(obj1,Duration.ofSeconds(5)); //Solve issue ----using Explicit wait
		 ww.until(ExpectedConditions.attributeContains(obj1.findElement(By.id("com.androidsample.generalstore:id/toolbar_title")),"text","Cart"));
		 
		 String PLP =obj1.findElement(By.id("com.androidsample.generalstore:id/productName")).getText();
		 Assert.assertEquals(PLP, "Nike SFB Jungle");
	}
	
}
