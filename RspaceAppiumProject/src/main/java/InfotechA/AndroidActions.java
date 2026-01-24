package InfotechA;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.PageFactory;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class AndroidActions
{
	AndroidDriver obj1;  //local or global obj---access to all class----androidDriver obj1 :dummy object
	public AndroidActions(AndroidDriver obj1)  //creat one constructor
	{
		//obj1; //androidDriver obj1  : real object
		//assign your local driver
		this.obj1=obj1;   //this.class is current class instance
		PageFactory.initElements(new AppiumFieldDecorator(obj1), this);
		
	}
	
	public Double getProductAmount(String totalAmount)
	{
		Double perfectPrice = Double.parseDouble(totalAmount.substring(1));
		return perfectPrice;
	}
	
	public void longPressAction(WebElement we1)
	{
		
		//long click press gestrue
		((JavascriptExecutor) obj1).executeScript("mobile: longClickGesture", ImmutableMap.of("elementId",((RemoteWebElement) we1).getId(),"duration",2000));
	}
	
	public void scrollToText(String text)
	{
		obj1.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\""+text+"\"));"));
	}
	
	public void ScrollDownAction()
	{
		//scroll down gestrue
		boolean canScrollMore;
		do
		{
			    canScrollMore = (Boolean) ((JavascriptExecutor) obj1).executeScript("mobile: scrollGesture", ImmutableMap.of(
			    "left", 100, "top", 100, "width", 200, "height", 200,
			    "direction", "down",
			    "percent", 1.0
			));
		}while(canScrollMore);
	}
	
	public void swipeActionleft(WebElement wc1, String direction)
	{
		((JavascriptExecutor) obj1).executeScript("mobile: swipeGesture", ImmutableMap.of(
			    "elementId", ((RemoteWebElement)wc1).getId(),
			    "direction", "left",
			    "percent", 1.0
			));
		
	}
	
	public void swipeActionright(WebElement wc2, String direction)
	{
		((JavascriptExecutor) obj1).executeScript("mobile: swipeGesture", ImmutableMap.of(
			    "elementId", ((RemoteWebElement)wc2).getId(),
			    "direction", "right",
			    "percent", 1.0
			));
		
	}
}
