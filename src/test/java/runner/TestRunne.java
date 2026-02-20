package runner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import pages.Demo;

public class TestRunne {
	WebDriver driver;
	Demo h;
	@BeforeTest
	public void setup()
	{
		
		driver=new ChromeDriver();
		 h=new Demo(driver);
	}
  @Test
  public void launch() {
	  driver.get("http://demo.automationtesting.in/Register.html");
  }
  @Test
  public void register() {
	 h.entertext("FirstName", "sam");
	 h.entertext("LastName", "sam");
  }
}
