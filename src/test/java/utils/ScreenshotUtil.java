package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {

    public static void captureScreenshot(WebDriver driver, String testName) {
        try {
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String fileName = "screenshot_" + testName + "_" + timestamp + ".png";
            File destFile = new File("screenshots/" + fileName);

            destFile.getParentFile().mkdirs(); // Crea la carpeta si no existe
            Files.copy(srcFile.toPath(), destFile.toPath());

            System.out.println("[INFO] Captura guardada: " + destFile.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("[ERROR] No se pudo guardar la captura: " + e.getMessage());
        }
    }
}