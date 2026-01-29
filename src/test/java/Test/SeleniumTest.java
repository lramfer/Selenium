package Test;

import Pages.HomePage;
import Pages.ProductsPage;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;

public class SeleniumTest {

    public static WebDriver driver;
    public static ExtentTest test;
    public static ExtentReports extent = new ExtentReports();



    @BeforeTest
    public static void Setup (){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://anupdamoda.github.io/AceOnlineShoePortal/index.html");

        ExtentSparkReporter spark = new ExtentSparkReporter("target/Spark.html");
        extent.attachReporter(spark);

        HomePage.click_hamburger_menu();
        HomePage.click_onlineProducts();


    }

    @Test
    public void ValidateTitles_OnlineProducts() {
        String description = "This test validates tha the different shoe types are correct on Online Products Page";
        test = extent.createTest("Validate Shoe Titles on Products Page",description);
        ProductsPage.formalShoes_verifyTitle();
        ProductsPage.sportShoes_verifyTitle();
        ProductsPage.sneakersShoes_verifyTitle();
    }


    @Test
    public void validateFirstFormalShoes() {
        String description = "This test validates first formal shoes on Product page";
        test = extent.createTest("Validate First Formal Shoes",description);
        ProductsPage.formalShoesdropdown_click();
        ProductsPage.formalFirstShoes_verifyValue();
    }


    @Test
    public void validateFirstSportShoes() {
        String description = "This test validates first sport shoes on Product page";
        test = extent.createTest("Validate First Sport Shoes",description);
        ProductsPage.sportShoesdropdown_click();
        ProductsPage.sportFirstShoes_verifyValue();
    }

    @Test
    public void validateFirstSneakersShoes() {
        String description = "This test validates first sneakers shoes on Product page";
        test = extent.createTest("Validate First Sneakers Shoes",description);
        ProductsPage.sneakersShoesdropdown_click();
        ProductsPage.sneakerFirstShoes_verifyValue();

    }


    @AfterTest
    public static void clean(){
        extent.flush();
        driver.quit();
    }


}


