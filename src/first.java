    import org.openqa.selenium.*;
    import org.openqa.selenium.chrome.ChromeDriver;
    import org.openqa.selenium.edge.EdgeDriver;
    import org.openqa.selenium.io.FileHandler;
    import org.openqa.selenium.support.ui.ExpectedConditions;
    import org.openqa.selenium.support.ui.WebDriverWait;
    
    import java.io.File;
    import java.time.Duration;
    
    public class first {
        public static void main (String[] args){
            WebDriver driver = new ChromeDriver();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            try{
                driver.manage().window().maximize();
                driver.get("https://www.demoblaze.com/");
    
                File carpeta = new File("evidencias_consulta");
                if(!carpeta.exists()){
                    carpeta.mkdirs();
                }

                wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("#tbodyid .card")));

                File primera_captura = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                File destino_uno = new File(carpeta, "01_catalogo.png");
                FileHandler.copy(primera_captura, destino_uno);
    
                WebElement producto = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Nokia lumia 1520']")));
                producto.click();

                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[@class='name' and text()='Nokia lumia 1520']")));
    
                File segunda_captura = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                File destino_dos = new File(carpeta, "02_catalogo.png");
                FileHandler.copy(segunda_captura, destino_dos);

                WebElement carrito = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Add to cart']")));
                carrito.click();

                Alert alerta = wait.until(ExpectedConditions.alertIsPresent());
                alerta.accept();

                File tercera_captura = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                File destino_tres = new File(carpeta, "03_catalogo.png");
                FileHandler.copy(tercera_captura, destino_tres);

                System.out.println("Captura 1: " + destino_uno.getAbsolutePath());
                System.out.println("Captura 2: " + destino_dos.getAbsolutePath());
                System.out.println("Captura 3: " + destino_tres.getAbsolutePath());
    
            } catch (Exception e) {
                throw new RuntimeException(e);
            } finally {
                driver.quit();
            }
        }
    }
