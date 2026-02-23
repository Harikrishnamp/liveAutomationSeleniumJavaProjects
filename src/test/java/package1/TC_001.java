package package1;

import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_001 {

	@Test
	public void RegisterPage() {
		// TODO Auto-generated method stub
		
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		
		driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
		driver.findElement(By.linkText("Register")).click();
		
		driver.findElement(By.id("input-firstname")).sendKeys("Haritha");
		driver.findElement(By.id("input-lastname")).sendKeys("mous");
		driver.findElement(By.id("input-email")).sendKeys(generateEmail()); //harithamous7@gmail.com
		driver.findElement(By.id("input-telephone")).sendKeys("1234567891");
		driver.findElement(By.id("input-password")).sendKeys("hari");
		driver.findElement(By.id("input-confirm")).sendKeys("hari");
		driver.findElement(By.name("agree")).click();
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		String expectedResut="Your Account Has Been Created!";
		Assert.assertEquals(driver.findElement(By.xpath("//div[@id='common-success']//h1")).getText(), expectedResut);
		
		String AccountCreatedMessage=driver.findElement(By.id("content")).getText();
		
		String AccountcreationOne= "Congratulations! Your new account has been successfully created!";
		String AccountcreationTwo= "You can now take advantage of member privileges to enhance your online shopping experience with us.";
		String AccountcreationThree= "If you have ANY questions about the operation of this online shop, please e-mail the store owner.";
		String AccountcreationFour= "A confirmation has been sent to the provided e-mail address. If you have not received it within the hour, please ";
		
		Assert.assertTrue(AccountCreatedMessage.contains(AccountcreationOne));
		Assert.assertTrue(AccountCreatedMessage.contains(AccountcreationTwo));
		Assert.assertTrue(AccountCreatedMessage.contains(AccountcreationThree));
		Assert.assertTrue(AccountCreatedMessage.contains(AccountcreationFour));
		
		driver.findElement(By.linkText("Continue")).click();
	}
	
	public static String generateEmail() {
		
		return new Date().toString().replaceAll(" ", "").replaceAll(":", "")+"@gmail.com";
	}
}
