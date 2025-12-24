package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.HomePagePF;

public class polovniAutomobiliTest extends BaseTest{

    @BeforeMethod
    @Parameters({"browser"})
    public void setup(String browser) throws Exception {
        init(browser);
    }

    @AfterMethod
    @Parameters({"quit"})
    public void tearDown(String quit){
        if(quit.equalsIgnoreCase("Yes")){
            quit();
        }
    }

    @Test
    @Parameters({"env"})
    public void searchCar(String env) throws Exception {
        oppenApp(env);
        HomePagePF homePage = new HomePagePF(driver);
//        homePage.acceptCookies();
//        homePage.selectBrand("Alfa Romeo");
//        homePage.selectModel("145");
//        homePage.endPriceSelect("5000");
//        homePage.clickOnSearchButton();
        homePage.searchCar("Alfa Romeo", "145", "5000"); // objedinjeni svi koraci u jednoj metodi
        Assert.assertEquals(driver.findElement(By.cssSelector(".searchTitle")).getText(), "Alfa Romeo 145 - Cena do 5000€");
    }
}
