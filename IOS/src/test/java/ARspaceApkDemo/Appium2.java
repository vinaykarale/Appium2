package ARspaceApkDemo;

import java.net.MalformedURLException;
import java.net.URL;

import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class Appium2 
{
	@Test
	public void AppiumTest1() throws MalformedURLException
	{
		// AndroidDriver , ISO Driver  All Ready here Automatically 
		// Appium Code ---- Appium Server ---- Mobile Device
		
		UiAutomator2Options options = new UiAutomator2Options(); // UiAutomator2Options Object Create
		options.setDeviceName("InfoA2");  //  Emulator Device Name -- Your Android Phone Name
		options.setApp("E:\\\\Save_Project_2025\\\\Appium Project\\\\2025\\\\RspaceAppiumProject\\\\src\\\\test\\\\java\\\\RspaceApkDemo2\\\\ApiDemos-debug.apk");
		AndroidDriver obj1 = new AndroidDriver(new URL("http://127.0.0.1:4723"),options);
		obj1.quit();
		
	}
	
}




