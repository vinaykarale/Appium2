package ARspaceApkDemo;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;

import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class Appium3 
{
	@Test
	public void AppiumTest1() throws MalformedURLException
	{
		// AndroidDriver , ISO Driver  All Ready here Automatically 
		// Appium Code ---- Appium Server ---- Mobile Device
		
		AppiumDriverLocalService Service = new AppiumServiceBuilder().withAppiumJS(new File("C:\\\\Users\\\\Rohini\\\\AppData\\\\Roaming\\\\npm\\\\node_modules\\\\appium\\\\build\\\\lib\\\\main.js"))
				.withIPAddress("127.0.0.1").usingPort(4723).build();
		
		Service.start();      // Automatically Appium Server Start
		
		UiAutomator2Options options = new UiAutomator2Options(); // UiAutomator2Options Object Create
		options.setDeviceName("InfoA2");  //  Emulator Device Name -- Your Android Phone Name
		options.setApp("E:\\\\Save_Project_2025\\\\Appium Project\\\\2025\\\\RspaceAppiumProject\\\\src\\\\test\\\\java\\\\RspaceApkDemo2\\\\ApiDemos-debug.apk");
		AndroidDriver obj1 = new AndroidDriver(new URL("http://127.0.0.1:4723"),options);
		obj1.quit();
		
		Service.stop();    // Automatically Appium Server Stop
	}

}




