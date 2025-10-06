package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LearningMaterialPage {
    WebDriver driver;
    @FindBy (id = "practice-heading")
    WebElement learningMaterialPageTitle_id;
    @FindBy (xpath= "//*[@id=\"tab-btn-web\"]/span[2]")
    WebElement WebAutomation_xpath;
    @FindBy (id = "deviceType")
    WebElement deviceType_id;
    @FindBy(xpath = "//*[@id=\"deviceType\"]/option[2]")
    WebElement mobileOption;
    @FindBy(id = "brand")
    WebElement brand_id;
    @FindBy(xpath = "//*[@id=\"brand\"]/option[2]")
    WebElement brandOption_id;
    @FindBy (xpath = "//*[@id=\"storage-256GB\"]")
    WebElement storageOption_id;
    @FindBy (id = "quantity")
    WebElement quantity_id;
    @FindBy(id = "address")
    WebElement addressField_id;
    @FindBy (id = "inventory-next-btn")
    WebElement Next_id;




    public LearningMaterialPage(WebDriver driver) {
        this.driver = driver;
    }

        public void verifyLearningMaterialPageIsDisplayed() {
            learningMaterialPageTitle_id.isDisplayed();
        }

        public void clickWebAutomation() {
            WebAutomation_xpath.click();
        }

       public void clickDivicetypeDropdown() {
        deviceType_id.click();
    mobileOption.click();
       }
    public void clickBrandDropdown() {
        brand_id.click();
        brandOption_id.click();
    }

    public void clickStorage() {
        storageOption_id.click();

    }
    public void clickQuantity() throws InterruptedException {
        quantity_id.clear();
        quantity_id.sendKeys("1");
    }

    public void enterAddress() {
        addressField_id.sendKeys("Gauteng 1223");

    }

    public void clickNext() {
        Next_id.click();
    }

}

