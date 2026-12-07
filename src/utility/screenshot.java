package utility;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class screenshot {
    WebDriver driver;

    public screenshot(WebDriver driver){
        this.driver= driver;
    }

    public void take_screenshot() throws IOException {

        String projectpath = System.getProperty("user.dir");

        Path folderpath = Paths.get(projectpath, "Screenshots");

       String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

        String fileName = "login_" + timestamp + ".png";

        TakesScreenshot ss = (TakesScreenshot) driver;
        File source =ss.getScreenshotAs(OutputType.FILE);

        File destination =folderpath.resolve(fileName).toFile();

        FileHandler.copy(source, destination);

        System.out.println("Screenshot captured!!! Saved...");
    }

}
