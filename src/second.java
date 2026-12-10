import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class second {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            driver.manage().window().maximize();

            driver.get("https://automationexercise.com/products");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".features_items")));
            JavascriptExecutor js = (JavascriptExecutor) driver;

            WebElement tarjeta = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".productinfo")));

            js.executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", tarjeta);
            wait.until(ExpectedConditions.visibilityOf(tarjeta));

            File carpeta = new File("capturas_componentes");
            if (!carpeta.exists()) {
                carpeta.mkdirs();
            }

            File captura_tarjeta = tarjeta.getScreenshotAs(OutputType.FILE);
            File destino_tarjeta = new File(carpeta, "tarjeta_producto.png");
            FileHandler.copy(captura_tarjeta, destino_tarjeta);

            WebElement campo_busqueda = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));

            File captura_busqueda = campo_busqueda.getScreenshotAs(OutputType.FILE);
            File destino_busqueda = new File(carpeta, "campo_busqueda.png");
            FileHandler.copy(captura_busqueda, destino_busqueda);

            if (destino_tarjeta.exists() && destino_busqueda.exists()) {
                System.out.println("Archivos creados correctamente:");
                System.out.println("- " + destino_tarjeta.getName());
                System.out.println("- " + destino_busqueda.getName());
            } else {
                System.out.println("No se encontraron ambos archivos en la carpeta.");
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            driver.quit();
        }
    }
}