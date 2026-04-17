package RegesterPage;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class registerTest {
	WebDriver driver;
	Properties prop=new Properties();
	@BeforeSuite
	public void openbrowser() throws IOException
	{
		System.setProperty("webdriver.chrome.driver", "D:\\131\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		driver=new ChromeDriver();
		
		FileInputStream fis=new FileInputStream("C:\\Users\\Admin\\OneDrive\\Desktop\\PropertiesFiles\\Register_page.properties");
		prop.load(fis);
	}
	
	@BeforeTest
	public void getUrl()
	{
		driver.get(prop.getProperty("url"));
	}
	@BeforeClass
	public void m1()
	{
		driver.manage().window().maximize();
	}
	@BeforeMethod
	public void m2()
	{
		System.out.println("Before Method");
	}
//	@Test(priority = 1)
//    public void registerUser() throws IOException 
//	{
//        Register rp = PageFactory.initElements(driver, Register.class);
//        rp.registerUser();
//    }

//	@Test(priority = 2, dataProvider = "getData" )  
//    public void login(String em, String ps) {
//        loginPage lp= PageFactory.initElements(driver, loginPage.class);
//        lp.loginUser(em, ps);
//	}
	
	
	@Test(priority = 3)   
	public void book() throws InterruptedException
	{
		driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div[1]/div[1]/div[2]/ul/li[1]/a")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div[2]/div[2]/div[2]/div[3]/div[1]/div/div[2]/h2/a")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"add-to-cart-button-13\"]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"topcartlink\"]/a/span[1]")).click();
		Thread.sleep(2000);
		WebElement w = driver.findElement(By.xpath("//*[@id=\"CountryId\"]"));
		Select s= new Select(w);
		s.selectByIndex(98);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"ZipPostalCode\"]")).sendKeys("54686");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"termsofservice\"]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"checkout\"]")).click();
	}
	
	@Test(priority = 4)
	@Parameters({"cityname", "address1", "address2" , "zipcode", "phone"})
	public void address(String city, String add1, String add2, String zp, String phn) throws InterruptedException
	{
		WebElement w = driver.findElement(By.xpath("//*[@id=\"BillingNewAddress_CountryId\"]"));
		Select s= new Select(w);
		s.selectByIndex(98);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"BillingNewAddress_City\"]")).sendKeys(city);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"BillingNewAddress_Address1\"]")).sendKeys(add1);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"BillingNewAddress_Address2\"]")).sendKeys(add2);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"BillingNewAddress_ZipPostalCode\"]")).sendKeys(zp);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"BillingNewAddress_PhoneNumber\"]")).sendKeys(phn);
		
		
	}
	@Test(priority = 5)
	public void con() throws InterruptedException
	{
	 driver.findElement(By.xpath("//*[@id=\"billing-buttons-container\"]/input")).click();
	 Thread.sleep(2000);
	 driver.findElement(By.xpath("//*[@id=\"PickUpInStore\"]")).click();
	 Thread.sleep(2000);
	 driver.findElement(By.xpath("//*[@id=\"shipping-buttons-container\"]/input")).click();
	 Thread.sleep(2000);
	 driver.findElement(By.xpath("//*[@id=\"payment-method-buttons-container\"]/input")).click();
	 Thread.sleep(2000);
	 driver.findElement(By.xpath("//*[@id=\"payment-info-buttons-container\"]/input")).click();
	 Thread.sleep(2000);
	 driver.findElement(By.xpath("//*[@id=\"confirm-order-buttons-container\"]/input")).click();
	 Thread.sleep(2000);
     driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div/div/div[2]/div/div[2]/input")).click();
	}
	
	
	@DataProvider
    public Object[][] getData() {
        return new Object[][] 
        		{
            new Object[] { "satorugojo75@gmail.com", "08798675" }
        };

}
}