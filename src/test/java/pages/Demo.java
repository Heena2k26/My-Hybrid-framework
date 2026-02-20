package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Demo {
	WebDriver driver;
	@FindBy(xpath = "//input[@value='Male']")
	WebElement radiobutton;

	@FindBy(id = "checkbox1")
	WebElement check;

	public Demo(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void entertext(String locatorname, String value) {
		driver.findElement(By.xpath("//*[@ng-model='" + locatorname + "']")).sendKeys(value);
	}

	public void radio() {
		radiobutton.click();
	}

	public void clickcheckbox() {
		check.click();
	}

}
