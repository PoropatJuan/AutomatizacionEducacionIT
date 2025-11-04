package pruebas;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import paginas.PaginaInicio;

public class PracticaM4b {
	String url = "http://www.automationpractice.pl";
	WebDriver driver; 
	
	@BeforeTest
	@Parameters("navegador")
	public void setUp(String navegador) {
		// En función al parametro navegador, inicializarlo
		if (navegador.equalsIgnoreCase("CHROME")) {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
		} else if (navegador.equalsIgnoreCase("EDGE")) {
			driver = new EdgeDriver();
		} else if (navegador.equalsIgnoreCase("FIREFOX")) {
			driver = new FirefoxDriver();
		}
		
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
	}
	
	@Test
	public void buscarProducto() {
		PaginaInicio inicio = new PaginaInicio(driver);
		inicio.escribirPalabraABuscar("dress");
		inicio.hacerClicEnBuscar();
	}
	
	@AfterSuite
	public void tearDown() {
		//driver.quit();
	}
}
