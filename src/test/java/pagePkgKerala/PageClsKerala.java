package pagePkgKerala;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PageClsKerala 
{
  WebDriver driver;
  @FindBy(xpath="/html/body/header/div[1]/div/a[1]") WebElement lgClick;
  @FindBy(xpath="//*[@id=\"ulogin\"]")WebElement username;
  @FindBy(xpath="//*[@id=\"upass\"]") WebElement password;
  @FindBy(xpath="//*[@id=\"sub_logbtn\"]")WebElement lg;
  public PageClsKerala(WebDriver driver)
  {
	this.driver=driver;
	PageFactory.initElements( driver,this);
  }
  public void loginClick()
  {
	  lgClick.click();
  }
  public void setval(String user,String pass)
  {
	  username.clear();
	  username.sendKeys(user);
      password.clear();
	  password.sendKeys(pass);
  }
  public void click()
  {
	  lg.click();
  }
}
