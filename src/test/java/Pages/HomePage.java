package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import static Test.SeleniumTest.driver;

public class HomePage {

    public static String hamburger_menu_xpath = "//div[@id='menuToggle']/input";
    public static String onlineProducts_link_xpath =  "//a[@href='OnlineProducts.html']/li";

    public static void click_hamburger_menu(){
        driver.findElement(By.xpath(hamburger_menu_xpath)).click();
    }

    public static void click_onlineProducts(){
        driver.findElement(By.xpath(onlineProducts_link_xpath)).click();
    }


}
