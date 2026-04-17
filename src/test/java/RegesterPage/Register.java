package RegesterPage;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Register {
	WebDriver driver;
	Properties prop=new Properties();
	 @FindBy(id="gender-male")
	    WebElement gender;

	    @FindBy(name = "FirstName")
	    WebElement fn;

	    @FindBy(name = "LastName")
	    WebElement ln;

	    @FindBy(name = "Email")
	    WebElement em;

	    @FindBy(name = "Password")
	    WebElement ps;

	    @FindBy(name = "ConfirmPassword")
	    WebElement cps;

	    @FindBy(name = "register-button")
	    WebElement register;
	    
	    @FindBy(linkText ="Log in")
	    WebElement log;
	public Register(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public void registerUser() throws IOException
	{
		FileInputStream fis=new FileInputStream("C:\\Users\\Admin\\OneDrive\\Desktop\\PropertiesFiles\\Register_page.properties");
		prop.load(fis);
		gender.click();
		fn.sendKeys(prop.getProperty("fn"));
        ln.sendKeys(prop.getProperty("ln"));
        em.sendKeys(prop.getProperty("em"));
        ps.sendKeys(prop.getProperty("ps"));
        cps.sendKeys(prop.getProperty("cps"));
        register.click();
        log.click();
	}
}

