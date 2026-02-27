package Parent_Child1;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class AppiumParentMainPage 
{
	public AndroidDriver obj1;
	public AppiumDriverLocalService Service;
	
	@BeforeClass
	public void MasterMainPage() throws MalformedURLException
	{
		 Service = new AppiumServiceBuilder().withAppiumJS(new File("C:\\Users\\lenovo\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
				.withIPAddress("127.0.0.1").usingPort(4723).build();
		
		Service.start();      // Automatically Appium Server Start
		
		UiAutomator2Options options = new UiAutomator2Options(); // UiAutomator2Options Object Create
		options.setDeviceName("InfoA1");  //  Emulator Device Name -- Your Android Phone Name
		options.setApp("D:\\Rspace_All_Project_Save\\Appium_2025\\RspaceAppiumProject\\src\\test\\java\\RspaceApkDemo2\\ApiDemos-debug.apk");
		 obj1 = new AndroidDriver(new URL("http://127.0.0.1:4723"),options);
		
		
		obj1.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	public void longPressAction(WebElement we1)
	{
		
		//long click press gestrue
		((JavascriptExecutor) obj1).executeScript("mobile: longClickGesture", ImmutableMap.of("elementId",((RemoteWebElement) we1).getId(),"duration",2000));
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
	
	@AfterClass
	public void tearDown() 
	{
		//obj1.quit();
		//Service.stop();
	}
	
}




