package ZEcommreceAPP;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class Ecommerce1
{
	
	@Test
	public void FillFrom1() throws MalformedURLException
	{
		// AndroidDriver , ISO Driver  All Ready here Automatically 
		// Appium Code ---- Appium Server ---- Mobile Device
		
		//to download shop app 
		
		UiAutomator2Options options = new UiAutomator2Options(); // UiAutomator2Options Object Create
		options.setDeviceName("InfoA1");  //  Emulator Device Name -- Your Android Phone Name
		options.setApp("D:\\Rspace_All_Project_Save\\Appium_2025\\RspaceAppiumProject\\src\\test\\java\\APK\\General-Store.apk");
		AndroidDriver obj1 = new AndroidDriver(new URL("http://127.0.0.1:4723"),options);
		

	}
	
}
