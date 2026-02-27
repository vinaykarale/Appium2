package infotechpackage;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import InfotechA.AndroidActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class ProductPage extends AndroidActions
{

	AndroidDriver obj1;  //local or global obj---access to all class----androidDriver obj1 :dummy object
	public ProductPage(AndroidDriver obj1)  //creat one constructor
	{
		super(obj1);  //using super class
		//obj1; //androidDriver obj1  : real object
		//assign your local driver
		this.obj1=obj1;   //this.class is current class instance
		PageFactory.initElements(new AppiumFieldDecorator(obj1), this);
		
	 }	
		/***************Search Product List and Add to cart*******************/
		
		//obj1.findElements(By.xpath("//android.widget.TextView[@text='ADD TO CART']")).get(0).click();
		
	    @AndroidFindBy(xpath="//android.widget.TextView[@text='ADD TO CART']")   //identify id
		private List<WebElement> addtoCart; //Storing this element ---- addtocart 	
	    
	    public void addItemtoCart(int index)
	    {
	    	addtoCart.get(0).click();
	    }
	    
	    
	    /***************After addd product to click cart*******************/
	    
	    // obj1.findElement(By.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();
	    @AndroidFindBy(id="com.androidsample.generalstore:id/appbar_btn_cart")   //identify id
		private WebElement Cart; //Storing this element ---- clicktocart 
	    
	    public ProductPageCart gotoCartPage() throws InterruptedException
	    {
	    	Cart.click();
	    	Thread.sleep(3000);
	    	return new ProductPageCart(obj1);
	    }
	    
	    
	    
	    

}
