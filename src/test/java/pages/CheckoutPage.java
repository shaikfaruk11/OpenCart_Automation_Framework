package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {
	WebDriver driver;

    @FindBy(id = "collapse-payment-method")
    WebElement paymentSection;

    public CheckoutPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public boolean isPaymentPageDisplayed() {
        return paymentSection.isDisplayed();
    }
}

