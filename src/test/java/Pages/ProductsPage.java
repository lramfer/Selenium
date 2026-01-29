package Pages;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import java.io.IOException;

import static Test.SeleniumTest.driver;
import static Test.SeleniumTest.test;

public class ProductsPage {

    public static String formalShoes_xpath = "//h2[@class='FormalShoesTitle']";
    public static String sportShoes_xpath =  "//h2[@class='SportsShoesTitle']";
    public static String sneakersShoes_xpath =  "//h2[@class='SneakerShoesTitle']";

    public static String formalShoesdropdown_xpath = "//i[contains(@class,'formalshoedropdown')]";
    public static String sportShoesdropdown_xpath = "//i[contains(@class,'sportsshoedropdown')]";
    public static String sneakersShoesdropdown_xpath = "//i[contains(@class,'sneakershoedropdown')]";

    public static String formalShoestablebody_xpath = "//table[contains(@class,'formalshoetable')]/tbody/tr/td[1]";
    public static String sportShoestablebody_xpath = "//table[contains(@class,'sportsshoetable')]/tbody/tr/td[1]";
    public static String sneakerShoestablebody_xpath = "//table[contains(@class,'sneakersshoetable')]/tbody/tr/td[1]";

    public static void formalShoes_verifyTitle(){
        String formalExpectedTitle = "Formal Shoes";
        String formalTitle = driver.findElement(By.xpath(formalShoes_xpath)).getText();
        Assert.assertEquals(formalExpectedTitle,formalTitle);

        if (formalExpectedTitle.equals(formalTitle)){
            test.log(Status.PASS, "Test passed for title verification of Formal Shoes");
        }
    }

    public static void sportShoes_verifyTitle(){
        String sportExpectedTitle = "Sports Shoes";
        String sportTitle = driver.findElement(By.xpath(sportShoes_xpath)).getText();
        Assert.assertEquals(sportExpectedTitle,sportTitle);

        if (sportExpectedTitle.equals(sportTitle)){
            test.log(Status.PASS, "Test passed for title verification of Sports Shoes");
        }
    }

    public static void sneakersShoes_verifyTitle(){
        String sneakerExpectedTitle = "Sneakers";
        String sneakerTitle = driver.findElement(By.xpath(sneakersShoes_xpath)).getText();
        Assert.assertEquals(sneakerExpectedTitle,sneakerTitle);

        if (sneakerExpectedTitle.equals(sneakerTitle)){
            test.log(Status.PASS, "Test passed for title verification of Sneakers Shoes");
        }
    }


    public static void formalShoesdropdown_click(){
        driver.findElement(By.xpath(formalShoesdropdown_xpath)).click();
    }


    public static void sportShoesdropdown_click(){
        driver.findElement(By.xpath(sportShoesdropdown_xpath)).click();
    }

    public static void sneakersShoesdropdown_click(){
        driver.findElement(By.xpath(sneakersShoesdropdown_xpath)).click();
    }


    public static void formalFirstShoes_verifyValue()  {
        String expectedFormalFirstShoes = "Classic Cheltenham ";
        String FormalFirstShoes = driver.findElement(By.xpath(formalShoestablebody_xpath)).getText().trim();
        try {
            Assert.assertEquals(expectedFormalFirstShoes, FormalFirstShoes);
            test.log(Status.PASS, "Test passed for first formal shoe name Classic Cheltenham");
            } catch (AssertionError e) {
            test.log(Status.FAIL, "Test failed for first formal shoe name Classic Cheltenham");
            Assert.fail(e.getMessage());
            }
    }

    public static void sportFirstShoes_verifyValue(){
        String expectedSportFirstShoes = "Ultimate";
        String SportFirstShoes = driver.findElement(By.xpath(sportShoestablebody_xpath)).getText().trim();
        Assert.assertEquals(expectedSportFirstShoes,SportFirstShoes);

        if (expectedSportFirstShoes.equals(SportFirstShoes)){
            test.log(Status.PASS, "Test passed for first sport shoe name Ultimate");
        }
    }

    public static void sneakerFirstShoes_verifyValue(){
        String expectedSneakerFirstShoes = "Archivo";
        String SneakerFirstShoes = driver.findElement(By.xpath(sneakerShoestablebody_xpath)).getText().trim();
        Assert.assertEquals(expectedSneakerFirstShoes,SneakerFirstShoes);

        if (expectedSneakerFirstShoes.equals(SneakerFirstShoes)){
            test.log(Status.PASS, "Test passed for first sneaker shoe name Archivo");
        }
    }

}
