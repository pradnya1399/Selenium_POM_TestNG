package Tests;

import Pages.HomePage;
import Pages.LoginPage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utility.screenshot;

import java.io.IOException;
import java.time.Duration;

public class LoginLogout {

    WebDriver driver;
    LoginPage login;
    HomePage home;
    screenshot ss;

    @BeforeTest
    public void launch(){
        driver = new ChromeDriver();
        login = new LoginPage(driver);
        home = new HomePage(driver);
        ss= new screenshot(driver);
        login.openLink();

    }

    @AfterTest
    public void closebrowser(){
        driver.quit();
    }

    @Test(dataProvider = "logindata")
    public void Testlogin(String username, String password) throws IOException, InterruptedException {
        login.getdetails(username,password);
        login.click_login();
        Thread.sleep(2000);
        ss.take_screenshot();
        boolean loginstatus = login.checkloginsuccess();
        if(loginstatus==true){
            String user= home.getusername();
            //Assert.assertEquals(user,"manda user");
            home.logout();
        }
        else {
            login.lookforalert();
        }
    }

    @DataProvider(name = "logindata")
    public Object[][] getlogindetails(){
        return new Object[][]{
                {"Admin", "admin123"},
                {"pradnya","abc123"},
                {"invalid", "invalid123"},
                {"valid", "valid123"}
            };
        }
    }

