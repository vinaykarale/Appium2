package infotechpackage;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import InfotechA.AndroidActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class ProductPageCart extends AndroidActions
{
	AndroidDriver obj1;  //local or global obj---access to all class----androidDriver obj1 :dummy object
	public ProductPageCart(AndroidDriver obj1)  //creat one constructor
	{
		super(obj1);  //using super class
		//obj1; //androidDriver obj1  : real object
		//assign your local driver
		this.obj1=obj1;   //this.class is current class instance
		PageFactory.initElements(new AppiumFieldDecorator(obj1), this);
		
	 }
	
	/***************product list*******************/
	
    @AndroidFindBy(id="com.androidsample.generalstore:id/productPrice")   //identify id
	private List<WebElement> productList; //Storing this element ---- product List 
    
    public List<WebElement> getproductList() 
    {
    	return productList;
    }
    
    /***************totalprice totalsum*******************/
    
    
    @AndroidFindBy(id="com.androidsample.generalstore:id/totalAmountLbl")   //identify id
	private WebElement totalAmount; //Storing this element ---- product List 
    
    public double getProductSum()
    {
      int Pcount = productList.size(); //product list count
		 
		 double totalSum = 0;
		 for(int i=0; i<Pcount; i++)
		 {
			 String totalAmount = productList.get(i).getText();
			// totalAmount.subString(1);
			 Double perfectPrice = getProductAmount(totalAmount);
			 totalSum = totalSum + perfectPrice;
		 }
		 
		 return totalSum;
    }
    
    public Double getFromattedAmount(String amount)
    {
    	Double price = Double.parseDouble(amount.substring(1));
    	return price;
    }
    
    public Double getTotaldAmountDisplayed()
    {
    	return getFromattedAmount(totalAmount.getText());
    }
    
    /***************trems and cond and accept btn*******************/
    
    
    @AndroidFindBy(id="com.androidsample.generalstore:id/termsButton")   //identify id
	private WebElement tremsCond; //Storing this element ---- trems cond 
    
    @AndroidFindBy(id="android:id/button1")   //identify id
   	private WebElement acceptButton; //Storing this element ---- acceptbtn 
       
    public void acceptTearmsConditions()
    {
    	longPressAction(tremsCond);
    	acceptButton.click();
    }
    
    /***************click proceed next and click cheak box*******************/
    
    @AndroidFindBy(id="com.androidsample.generalstore:id/btnProceed")   //identify id
	private WebElement productNext; //Storing this element ---- productNext
    
    @AndroidFindBy(className="android.widget.CheckBox")   //identify id
   	private WebElement checkBox; //Storing this element ---- acceptbtn 
       
    public void submitOrder()
    {
    	checkBox.click();
    	productNext.click();
    } 
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

}
