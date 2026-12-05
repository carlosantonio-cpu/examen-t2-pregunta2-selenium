
package pe.cibertec;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class WebDriverConfig {

    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            System.out.println("WebDriver de Chrome inicializado correctamente");
            driver.manage().window().maximize();
            System.out.println("Ventana maximizada");
            driver.manage().deleteAllCookies();
            System.out.println("Cookies eliminadas");
            driver.manage().timeouts()
                    .implicitlyWait(Duration.ofSeconds(10));
            System.out.println("Implicit Wait de 10 segundos configurado");
            driver.get(
                    "file:///F:/Charlie/ESTUDIOS/CIBERTEC/Ciclo%207/Modulo%201/Pruebas%20de%20Software/T2/t2/login_acmebank.html"
            );
            System.out.println("Página ACME Bank abierta correctamente");
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("La espera fue interrumpida: " + e.getMessage());
        } finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Sesión de Chrome cerrada");
            }
        }
    }
}
