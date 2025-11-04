package pruebas;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import paginas.PaginaAlerta;

public class PracticaM5b {
	String url = "https://demoqa.com/alerts";
	WebDriver driver;
	PaginaAlerta pagina;
	
	@BeforeSuite
	public void setUp() {
		// Simular un Zoom-Out 67%
		double zoom = 0.67; // Cuanto zoom vamos a hacer
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--force-device-scale-factor=" + zoom);
		
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver(options);
		driver.get(url);
		driver.manage().window().maximize();
		
		pagina = new PaginaAlerta(driver);
	}
	
	@Test
	public void probarAlerta() {
		pagina.hacerClicEnAlerta();
		
		Alert alerta = driver.switchTo().alert();
		alerta.accept(); // Simular Clic en Aceptar/OK 
	}
	
	@Test
	public void probarAlertaConDemora() {
		pagina.hacerClicEnAlertaConDemora();
		
		// Hace falta una espera
		WebDriverWait espera = new WebDriverWait(driver, Duration.ofSeconds(20));
		espera.until(ExpectedConditions.alertIsPresent());
		
		Alert alerta = driver.switchTo().alert();
		alerta.accept();
	}
	
	@Test
	public void probarAlertaConOpciones() {
		pagina.hacerClicEnAlertaConOpciones();
		
		Alert alerta = driver.switchTo().alert();
		alerta.dismiss(); // Simular Clic en Cancelar
	}
	
	@Test
	public void probarAlertaParaCompletar() {
		pagina.hacerClicEnAlertaParaCompletar();
		
		Alert alerta = driver.switchTo().alert();
		alerta.sendKeys("Clase de Automatizadores!!!");
		alerta.accept();
	}
	
	@AfterSuite
	public void tearDown() {
		//driver.quit();
	}
}
