package infotechpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import InfotechA.AndroidActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class FormPage1 extends AndroidActions
{
	AndroidDriver obj1;  //local or global obj---access to all class----androidDriver obj1 :dummy object
	public FormPage1(AndroidDriver obj1)  //creat one constructor
	{
		super(obj1);  //using super class
		//obj1; //androidDriver obj1  : real object
		//assign your local driver
		this.obj1=obj1;   //this.class is current class instance
		PageFactory.initElements(new AppiumFieldDecorator(obj1), this);
		
	}
	
	 /*************Enter send key rspace infotech and key word open and hide***************/
	
	//obj1.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Rsapce");
	
    @AndroidFindBy(id="com.androidsample.generalstore:id/nameField")   //identify id
    private WebElement namaeField; 
	//public WebElement namaeField;  //create webelement method 
    
    public void  setNameField(String name)
    {
    	
    	namaeField.sendKeys(name);
    	obj1.hideKeyboard();
    }
    
    
    /*************Select Female / male***************/
    
    //obj1.findElement(By.id("com.androidsample.generalstore:id/radioFemale")).click();
    
    @AndroidFindBy(id="com.androidsample.generalstore:id/radioFemale")   //identify id
   	private WebElement femaleOption;  //Storing this element ---- female option
    
     //obj1.findElement(By.id("com.androidsample.generalstore:id/radioMale")).click();
    
    @AndroidFindBy(id="com.androidsample.generalstore:id/radioMale")   //identify id
   	private WebElement maleOption;  //Storing this element ---- male option   
    
    
    public void  setGender(String gender)
    {
    	if(gender.contains("Female"))
    	{
    		femaleOption.click();
    	}
    	else
    	{
    	   maleOption.click();
    	}
    }	
     
     /*************click dropdown scrolldown, click country name select***************/
    	
      //obj1.findElement(By.id("com.androidsample.generalstore:id/spinnerCountry")).click();
    	
      @AndroidFindBy(id="com.androidsample.generalstore:id/spinnerCountry")   //identify id
      private WebElement countrySelect;  //Storing this element ---- country select 	
      
      public void setCoyntrySelect(String countryName)
      {
    	  countrySelect.click();   //select to country dropdown
    	  scrollToText(countryName); //scroll down to benin
    	  obj1.findElement(By.xpath("//android.widget.TextView[@text=\'"+countryName+"']")).click();
      }
      
    /*************submit button click***************/ 
      
      //obj1.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
      
      @AndroidFindBy(id="com.androidsample.generalstore:id/btnLetsShop")   //identify id
      private WebElement shopButton;  //Storing this element ---- shop button click
      
      public ProductPage submitFrome()
      {
    	  shopButton.click();
    	  //new ProductPage(obj1);
    	  return  new ProductPage(obj1);
      }

}
