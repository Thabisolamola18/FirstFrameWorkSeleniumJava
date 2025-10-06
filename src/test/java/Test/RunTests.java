package Test;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class RunTests extends Base {

    @Test
    public void verifyHomePageIsDisplayedTests() {
        homePage.verifyHomePageIsDisplayed();
        takesScreenshots.takesSnapShot(driver, "Home Page");
    }

    @Test(dependsOnMethods = "verifyHomePageIsDisplayedTests")
    public void clickLearningMaterialTests() {
        homePage.clickLearningMaterial();
    }

    @Test(dependsOnMethods = "clickLearningMaterialTests")
    public void verifyLoginPageIsDisplayedTests() {
        loginPage.verifyLoginPageIsDisplayed();
    }

    @Test(dependsOnMethods = "verifyLoginPageIsDisplayedTests")
    public void enterEmailAddressTests() {
        loginPage.enterEmailAddress(readFromExcel.username);

    }

    @Test(dependsOnMethods = "enterEmailAddressTests")
    public void enterPasswordTests() throws InterruptedException {
        loginPage.enterPassword(readFromExcel.password);
        Thread.sleep(4000);
    }

    @Test(dependsOnMethods = "enterPasswordTests")
    public void clickLoginButtonTests() throws InterruptedException {
        loginPage.clickLoginButton();
        Thread.sleep(4000);
    }

    @Test(dependsOnMethods = "clickLoginButtonTests")
    public void takeScreenshotAfterLogin() {
        takesScreenshots.takesSnapShot(driver, "After Login");
    }
    @Test( dependsOnMethods = "takeScreenshotAfterLogin")
    public void verifyLearningMaterialPageIsDisplayedTests() throws InterruptedException {
        learningMaterialPage.verifyLearningMaterialPageIsDisplayed();
        Thread.sleep(2000);
    }
    @Test(dependsOnMethods = "verifyLearningMaterialPageIsDisplayedTests")
    public void clickWebAutomationTests () throws Exception {
        learningMaterialPage.clickWebAutomation();
        Thread.sleep(2000);

    }
@Test (dependsOnMethods = "clickWebAutomationTests")
    public void clickDivicetypeDropdown () throws InterruptedException {
        learningMaterialPage.clickDivicetypeDropdown();
        Thread.sleep(1000);
    }
    @Test (dependsOnMethods = "clickDivicetypeDropdown")
    public void clickBrandDropdown () throws InterruptedException {
        learningMaterialPage.clickBrandDropdown();
        Thread.sleep(2000);
    }
    @Test (dependsOnMethods = "clickBrandDropdown")
    public void clickStorage() throws InterruptedException {
        learningMaterialPage.clickStorage();
        Thread.sleep(1000);
    }


    @Test(dependsOnMethods = "clickStorage")
    public void clickQuantity() throws InterruptedException {
        learningMaterialPage.clickQuantity();
        Thread.sleep(1000);
    }

    @Test (dependsOnMethods = "clickQuantity")
    public void enterAddress() throws InterruptedException {
       learningMaterialPage.enterAddress();
        Thread.sleep(1000);
    }

    @Test (dependsOnMethods = "enterAddress")
    public void clickNext() throws InterruptedException{
        learningMaterialPage.clickNext();}



    //@AfterTest
    //public void closeBrowser() {
        //driver.quit();
    //}
}