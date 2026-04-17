package RegesterPage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class loginPage {
	 WebDriver driver;

	    @FindBy(name = "Email")
	    WebElement emailField;

	    @FindBy(name = "Password")
	    WebElement passwordField;
	    
	    @FindBy(name = "RememberMe")
	    WebElement remb;

	    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[2]/div/div[2]/div[1]/div[2]/div[2]/form/div[5]/input")
	    WebElement loginButton;

	    public loginPage(WebDriver driver)
	    {
	        this.driver = driver;
	    }

	    public void loginUser(String em, String ps) 
	    {
	        emailField.sendKeys(em);
	        passwordField.sendKeys(ps);
	        remb.click();
	        loginButton.click();
	    }
	}