package edit.EducacionIT_78338;

import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class PracticaM1 {

	@Test
	public void buscarProductoEnEdge() {
		//Automatización del caso de prueba posivito "Buscar Productos"
		
		// 1 - Definir en qué navegador vamos a hacer la prueba
		WebDriver navegador = new EdgeDriver() ;
		
		// 2 - Podrias maximizar la ventana y limpiar las cookies
		navegador.manage().window().maximize();
		navegador.manage().deleteAllCookies();
		
		/* Si quisiera agregar algunas mas
		 *navegador.getCurrentUrl();
		 *navegador.getTitle();
		 */
		
		// 3 - Acceder a la URL
		navegador.get("http://www.automationpractice.pl");
		
		// 4 - Escribir el producto que queremos buscar  (Campo de Texto)
		WebElement txtBuscador = navegador.findElement(By.id("search_query_top"));
		txtBuscador.sendKeys("dress");
		
		// 5 - Simulamos que presionamos la tecla Enter
		txtBuscador.sendKeys(Keys.ENTER);
		
		// 6 - Cerrar el navegador 
		//navegador.close();
	}
	
	@Test
	public void buscarProductoEnChrome() {
		//Automatización del caso de prueba posivito "Buscar Productos"
		
		// 1 - Definir en qué navegador vamos a hacer la prueba
		WebDriver navegador = new ChromeDriver() ;
		
		// 2 - Podrias maximizar la ventana y limpiar las cookies
		navegador.manage().window().maximize();
		navegador.manage().deleteAllCookies();
		
		// 3 - Acceder a la URL
		navegador.get("http://www.automationpractice.pl");
		
		// 4 - Escribir el producto que queremos buscar  (Campo de Texto)
		WebElement txtBuscador = navegador.findElement(By.id("search_query_top"));
		txtBuscador.sendKeys("dress");
		
		// 5 - Simulamos que presionamos la tecla Enter
		txtBuscador.sendKeys(Keys.ENTER);
		
		// 6 - Cerrar el navegador 
		//navegador.close();
	}
	
	@Test
	public void buscarProductoEnFirefox() {
		//Automatización del caso de prueba posivito "Buscar Productos"
		
		// 1 - Definir en qué navegador vamos a hacer la prueba
		WebDriver navegador = new FirefoxDriver();
		
		// 2 - Podrias maximizar la ventana y limpiar las cookies
		navegador.manage().window().maximize();
		navegador.manage().deleteAllCookies();
		
		// 3 - Acceder a la URL
		navegador.get("http://www.automationpractice.pl");
		
		// 4 - Escribir el producto que queremos buscar  (Campo de Texto)
		WebElement txtBuscador = navegador.findElement(By.id("search_query_top"));
		txtBuscador.sendKeys("dress");
		
		// 5 - Simulamos que presionamos la tecla Enter
		txtBuscador.sendKeys(Keys.ENTER);
		
		// 6 - Cerrar el navegador 
		//navegador.close();
		
	}
	
	
}
