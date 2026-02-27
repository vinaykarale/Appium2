package FramWork_A;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import infotechpackage.FormPage1;
import infotechpackage.ProductPage;
import infotechpackage.ProductPageCart;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.options.UiAutomator2Options;

public class EcommerceA8 extends AppiumParentMainPage
{
	
	private static final String AndroiKey = null;

	@Test
	public void FillFrom1() throws InterruptedException
	{
		// 1 page : From Page 
		FormPage1 FP = new FormPage1(obj1);
		
		FP.setNameField("Rsapce");
		FP.setGender("Female");
		FP.setCoyntrySelect("Benin");
		//FP.submitFrome();   //call to method ------click submit button
	
		ProductPage pp = FP.submitFrome();  // 2 page : Product  Page 		
		
		
        pp.addItemtoCart(0);
        pp.addItemtoCart(0);  
        //pp.gotoCartPage();
        
     // 3 page : Product list  Page 
        ProductPageCart ppc = pp.gotoCartPage();
       // ProductPageCart ppc = new ProductPageCart(obj1);
        
        double totalSum = ppc.getProductSum();
        System.out.println("totalsum =="+ totalSum);
        
        double getTotaldAmountDisplayed = ppc.getTotaldAmountDisplayed();
        System.out.println( getTotaldAmountDisplayed);
        
        Assert.assertEquals(totalSum, getTotaldAmountDisplayed);
        
        ppc.acceptTearmsConditions();
        ppc.submitOrder();
        
        
		 /* obj1.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Rsapce");
		 obj1.hideKeyboard();   //hide keyboard------ keyboard hide and open
		 obj1.findElement(By.id("com.androidsample.generalstore:id/radioFemale")).click();
		 obj1.findElement(By.id("com.androidsample.generalstore:id/spinnerCountry")).click();
		 //scrolling
		 obj1.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Belgium\"));")); 
		 obj1.findElement(By.xpath("//android.widget.TextView[@text=\'Belgium']")).click();	
		 obj1.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
		 
		 
		 //multiple product add
		 obj1.findElements(By.xpath("//android.widget.TextView[@text='ADD TO CART']")).get(0).click();
		 obj1.findElements(By.xpath("//android.widget.TextView[@text='ADD TO CART']")).get(0).click();
		 Thread.sleep(3000);
		 
		 obj1.findElement(By.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();	
		 
		 WebDriverWait ww = new  WebDriverWait(obj1,Duration.ofSeconds(5)); //Solve issue ----using Explicit wait
		 ww.until(ExpectedConditions.attributeContains(obj1.findElement(By.id("com.androidsample.generalstore:id/toolbar_title")),"text","Cart"));
		
		 List<WebElement> Price = obj1.findElements(By.id("com.androidsample.generalstore:id/productPrice")); //total product list
		 int Pcount = Price.size(); //product list count
		 
		 double totalSum = 0;
		 for(int i=0; i<Pcount; i++)
		 {
			 String totalAmount = Price.get(i).getText();
			// totalAmount.subString(1);
			 Double perfectPrice = getProductAmount(totalAmount);
			 totalSum = totalSum + perfectPrice;
		 }
		 System.out.println("Toatl Price = " +totalSum);
		 
		String purchaseAmount = obj1.findElement(By.id("com.androidsample.generalstore:id/totalAmountLbl")).getText();
		//Double purchaseDouble(totalAmount.substring(1));
		Double purchaseTotalAmount = getProductAmount(purchaseAmount); //Reuse data Calling appium parent page 
		System.out.println("Toatl Purchase Price = " +purchaseTotalAmount);
		Assert.assertEquals(totalSum, purchaseTotalAmount);
		
	    WebElement we1 = obj1.findElement(By.id("com.androidsample.generalstore:id/termsButton"));
	    longPressAction(we1);
	    obj1.findElement(By.id("android:id/button1")).click();
	    obj1.findElement(By.className("android.wi dget.CheckBox")).click();
	    obj1.findElement(By.id("com.androidsample.generalstore:id/btnProceed")).click();
	    Thread.sleep(3000);
	    
	    //hybrid browser ----- google page open ----search schin temdulakar
	     Set<String>  contexts = obj1.getContextHandles();
	     
	     for(String contextsName:contexts)
	     {
	    	 System.out.println(contextsName);
	     }
	    // obj1.contexts("WebView")
	     obj1.context("WEBVIEW_com.androidsample.generalstore");
	     obj1.findElement(By.cssSelector(".truncate")).sendKeys("Sachin Tendulkar");
	     obj1.findElement(By.cssSelector(".truncate")).sendKeys(Keys.ENTER);
	     obj1.pressKey(new KeyEvent(AndroidKey.BACK));
	     obj1.context("NATIVE_APP");*/
	}
	
	
}
