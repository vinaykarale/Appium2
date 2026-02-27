package IOSReadDevice;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.remote.AutomationName;
import io.appium.java_client.remote.MobileCapabilityType;

import org.openqa.selenium.remote.DesiredCapabilities;

public class IOSReal 
{
	public static void main(String[] args)
	{
		// IOSDriver<IOSElement>driver;

		 DesiredCapabilities d = new DesiredCapabilities();
	     d.setCapability(MobileCapabilityType.DEVICE_NAME, "iPhone");
	     d.setCapability(MobileCapabilityType.PLATFORM_NAME, "IOS");
	     d.setCapability(MobileCapabilityType.AUTOMATION_NAME, AutomationName.IOS_XCUI_TEST);

	     d.setCapability("xcodeOrgid", "XXXXXXX");
	     d.setCapability("xcodeSigningId", "iPhone Developer");
	     d.setCapability("udid", "XXXXXXXXXX");  // udid is Tried up to Real Device
	     d.setCapability("updateWDABundleId", "XXXXXXXXXX");  // udid is Tried up to Real Device
	}
}

