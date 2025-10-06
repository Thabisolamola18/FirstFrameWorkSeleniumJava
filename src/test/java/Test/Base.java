package Test;

import Pages.HomePage;
import Pages.LearningMaterialPage;
import Pages.LoginPage;
import Utils.ReadFromExcel;
import Utils.TakesScreenshots;
import Utils.browserFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;


public class Base {
    browserFactory browserFactory = new browserFactory();
    final WebDriver driver = browserFactory.startBrowser("chrome", "https://www.ndosiautomation.co.za/");
    HomePage homePage= PageFactory.initElements(driver,HomePage.class);
    LoginPage loginPage= PageFactory.initElements(driver, LoginPage.class);
    LearningMaterialPage learningMaterialPage = PageFactory.initElements(driver, LearningMaterialPage.class);

    TakesScreenshots takesScreenshots = new TakesScreenshots();

    ReadFromExcel readFromExcel;
    {
        try{
            readFromExcel= new ReadFromExcel();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
