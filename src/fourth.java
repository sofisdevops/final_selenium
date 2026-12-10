import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class fourth {

    private static final DateTimeFormatter LOG_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private static void registrarEvento(BufferedWriter writer, String mensaje) throws IOException {
        String marcaTiempo = LocalDateTime.now().format(LOG_FORMAT);
        writer.write("[" + marcaTiempo + "] " + mensaje);
        writer.newLine();
        writer.flush();
    }

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        BufferedWriter writer = null;
        File archivoLog = null;

        try {
            File carpeta = new File("registros");
            if(!carpeta.exists()){
                carpeta.mkdirs();
            }

            archivoLog = new File(carpeta, "prueba_busqueda.log");
            writer = new BufferedWriter(new FileWriter(archivoLog, true));

            String inicio = LocalDateTime.now().format(LOG_FORMAT);
            registrarEvento(writer, "Inicio de prueba: " + inicio);

            driver.manage().window().maximize();

            driver.get("https://automationexercise.com/products");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".features_items")));
            registrarEvento(writer, "Página de productos abierta");

            String terminoBusqueda = "jean";
            WebElement campoBusqueda = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("search_product"))
            );
            campoBusqueda.clear();
            campoBusqueda.sendKeys(terminoBusqueda);
            registrarEvento(writer, "Término buscado: \"" + terminoBusqueda + "\"");

            WebElement botonBuscar = wait.until(ExpectedConditions.elementToBeClickable(By.id("submit_search")));
            botonBuscar.click();

            WebElement encabezadoResultados = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".features_items h2.title")));

            boolean hayResultados = !driver.findElements(By.cssSelector(".features_items .product-image-wrapper")).isEmpty();
            if (encabezadoResultados.isDisplayed() && hayResultados) {
                registrarEvento(writer, "Validación exitosa: resultados encontrados (" + encabezadoResultados.getText().trim() + ")");
            } else {
                registrarEvento(writer, "Validación fallida: no se encontraron resultados o el encabezado no fue visible");
            }

            String fin = LocalDateTime.now().format(LOG_FORMAT);
            registrarEvento(writer, "Fin de prueba: " + fin);

        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            driver.quit();

            if (archivoLog != null) {
                System.out.println("Ubicación del archivo LOG: " + archivoLog.getAbsolutePath());
            }
        }
    }
}