package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver){
        this.driver= driver;
    }

    public String getusername() {

       // WebElement dropdown= driver.findElement(By.cssSelector("p[class=\"oxd-userdropdown-name\"]"));

       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return  wait.withTimeout(Duration.ofSeconds(80)).ignoring(NoSuchElementException.class).
               pollingEvery(Duration.ofMillis(5)).until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("p[class=\"oxd-userdropdown-name\"]"))).getText();
    }

    public void logout(){
        driver.findElement(By.cssSelector("i[class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Logout"))).click();
    }

}
