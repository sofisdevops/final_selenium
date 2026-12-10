import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class third {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            driver.manage().window().maximize();

            driver.get("https://www.demoblaze.com/");

            File carpeta = new File("evidencias_fecha");
            if (!carpeta.exists()) {
                carpeta.mkdirs();
            }

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
            String fechaHora = LocalDateTime.now().format(formatter);

            String nombreInicio = "inicio_" + fechaHora + ".png";

            File capturaInicio = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destinoInicio = new File(carpeta, nombreInicio);
            FileHandler.copy(capturaInicio, destinoInicio);

            WebElement producto = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#tbodyid .hrefch")));
            String nombreProducto = producto.getText().trim();
            producto.click();

            WebElement tituloDetalle = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#tbodyid .name")));
            wait.until(ExpectedConditions.textToBePresentInElement(tituloDetalle, nombreProducto));

            String nombreDetalle = "detalle_" + fechaHora + ".png";

            File capturaDetalle = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destinoDetalle = new File(carpeta, nombreDetalle);
            FileHandler.copy(capturaDetalle, destinoDetalle);

            System.out.println("Fecha y hora de ejecución: " + fechaHora);
            System.out.println("Archivo inicial: " + destinoInicio.getName());
            System.out.println("Archivo detalle: " + destinoDetalle.getName());

        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            driver.quit();
        }
    }
}