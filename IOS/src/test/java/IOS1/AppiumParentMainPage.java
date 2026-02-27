package IOS1;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class AppiumParentMainPage 
{
	public IOSDriver obj1;
	public AppiumDriverLocalService Service;
	
	@BeforeClass
	public void MasterMainPage() throws MalformedURLException
	{
		 Service = new AppiumServiceBuilder().withAppiumJS(new File("C:\\Users\\Rohini\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
				.withIPAddress("127.0.0.1").usingPort(4723).build();
		
		Service.start();   
		
		//UiAutomator2Options options = new UiAutomator2Options();
		XCUITestOptions option = new XCUITestOptions();
		option.setDeviceName("iPhone 16 pro");  
		option.setApp("E:\\Save_Project_2025\\Appium Project\\2025\\IOS\\src\\test\\java\\RspaceApkDemo2\\Test.app");
		option.setPlatformVersion("17.5");
		option.setWdaLaunchTimeout(Duration.ofSeconds(20));
		obj1 = new IOSDriver(new URL("http://127.0.0.1:4723"),option);
		
		
		obj1.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	@AfterClass
	public void tearDown() 
	{
		//obj1.quit();
		//Service.stop();
	}
	
}




