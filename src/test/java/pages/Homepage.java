package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Homepage {
	WebDriver driver;

   
    @FindBy(xpath="//img[@title='Your Store']")
    private WebElement title;
    @FindBy(xpath="//div[@class='row row-cols-1 row-cols-sm-2 row-cols-md-3 row-cols-xl-4']")
    private WebElement features;
    @FindBy(xpath="//img[@ title ='MacBook']")
    private WebElement product;
    @FindBy(xpath="//h1")
    private WebElement productName;
    @FindBy(xpath="//span[@class='price-new']")
    private WebElement productprice;
    @FindBy(xpath="//button[contains(@onclick,'cart.add') or contains(text(),'Add to Cart')]")
    private WebElement addtoCartButton;
    @FindBy(xpath="//div[@class='toast-container position-fixed top-0 end-0 p-3']/div")
    private WebElement toastmessage;
    @FindBy(xpath="//button[@data-bs-toggle='dropdown']")
    private WebElement cart;
    public Homepage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    public void verifytheopencarthomepage() {
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(600));
    	wait.until(ExpectedConditions.visibilityOf(title));
    }
    
    public void scroll_uptoproducts() {
    	JavascriptExecutor js=(JavascriptExecutor)driver;
    	js.executeScript("arguments[0].scrollIntoView(true);", features);
    }
    public void selectthe_product() {
    	setdata(product.getText());
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    	wait.until(ExpectedConditions.visibilityOf(product)).click();
    }
    
    String data;
    public String getdata() {
        return data;
    }
    public void setdata(String data) {
        this.data = data;
    }
    public void verify_product() {
    	String actualtext=productName.getText();
    	Assert.assertEquals(actualtext,"MacBook");
    	String productpricetext=productprice.getText();
    	Assert.assertEquals(productpricetext,"$602.00");
    	
    }
    public void productAddToCart() throws InterruptedException {
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
    	Actions ac=new Actions(driver);
    	ac.moveToElement(addtoCartButton).click().perform();
    	if(cart.getText()=="0 item(s) - $0.00") {
    	JavascriptExecutor js= (JavascriptExecutor)driver;
    	js.executeScript("arguments[0].click();",addtoCartButton);
    }
    	
    }
    public void verifytoastmessage() {
    	String actualltext=toastmessage.getText();
    	System.out.println(actualltext);
    }
    public void verify_productaddedtothecart() {
    	JavascriptExecutor js=(JavascriptExecutor)driver;
    	js.executeScript("arguments[0].scrollIntoView(true);", cart);
    	String text=cart.getText();
    	System.out.println(text);
    }
    
}

