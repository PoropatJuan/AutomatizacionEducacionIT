package edit.EducacionIT_78338;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import Utilidades.CapturaEvidencia;

public class PracticaM3 {
	String url = "http://www.automationpractice.pl";
	WebDriver navegador;
	String directorioEvidencias = "..\\EducacionIT-78338\\Evidencias\\";
	String nombreDocumento = "Evidencias - AutomationPractice.docx";
	File captura; 
	
	/*
	@Before...(Suite, Test, Method, Class...)
	@After...
	*/
	
	@BeforeSuite
	public void abrirNavegador() {
		// (1) Definir el navegador
		navegador = new EdgeDriver();
				
		// (2) Acceder a la página de prueba
		navegador.get(url);
		navegador.manage().window().maximize();
	}
	
	@Test(priority=150, description="CP01 - Ir a Contactanos - Caso Positivo")
	public void irAContactanos() throws InvalidFormatException, IOException, InterruptedException {
		// Captura de Evidencia
		CapturaEvidencia.capturarPantallaEnDocumento(
				navegador,
				directorioEvidencias + "img.jpg",
				directorioEvidencias + nombreDocumento,
				"Paso 1 - Pantalla Inicial");
		
		
		// (3) Hacer clic en 'Contact Us'
		WebElement lnkContact = navegador.findElement(By.linkText("Contact us"));
		lnkContact.click();
		
		// Captura de Evidencia
		CapturaEvidencia.capturarPantallaEnDocumento(
				navegador,
				directorioEvidencias + "img.jpg",
				directorioEvidencias + nombreDocumento,
				"Paso 2 - Al hacer clic en Contáctanos");
		
		// (4) Completar el formulario 
		// (4.1) Seleccionar un valor en la lista 'Subject'
		Select lstSubject = new Select(navegador.findElement(By.cssSelector("#id_contact")));
		lstSubject.selectByVisibleText("Webmaster");
		
		// (4.2) Email
		WebElement txtEmail = navegador.findElement(By.xpath("//input[@id='email']"));
		txtEmail.sendKeys("correo@gmail.com");
		
		// (4.3) Número de Orden
		WebElement txtOrder = navegador.findElement(By.id("id_order"));
		txtOrder.sendKeys("ABC-123456");
		
		// (4.4) Mensaje
		WebElement msgMensaje = navegador.findElement(By.tagName("textarea"));
		msgMensaje.sendKeys("Mensaje de Contacto con la Tienda.");
		
		// (4.5) Adjuntar Archivo
		WebElement archArchivo = navegador.findElement(By.cssSelector("#fileUpload"));
		archArchivo.sendKeys("C:\\asda.txt"); //Adjuntar el txt
		
		// Captura de Evidencia
		CapturaEvidencia.capturarPantallaEnDocumento(
				navegador,
				directorioEvidencias + "img.jpg",
				directorioEvidencias + nombreDocumento,
				"Paso 3 - Después de completar el formulario");
		
		// (5) Hacer clic en 'Send'
		WebElement btnSend = navegador.findElement(By.xpath("//button[@id='submitMessage']"));
		btnSend.click();
		
		// Captura de Evidencia
		CapturaEvidencia.capturarPantallaEnDocumento(
				navegador,
				directorioEvidencias + "img.jpg",
				directorioEvidencias + nombreDocumento,
				"Paso 4 - Al enviar el formulario de contacto");
		
		// Validar que aparezca el mensaje 'Your message has been successfully sent to our team.'
		try {
			WebDriverWait wait = new WebDriverWait(navegador, Duration.ofSeconds(60));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Your message has been successfully sent to our team.']")));
			
			navegador.findElement(By.xpath("//*[text()='Your message has been successfully sent to our team.']"));
		} catch (Exception e) {
			Assert.assertTrue(false, "ERROR - No aparece el mensaje esperado de envío de la solicitud de contacto");
		}	
	}
	
	@Test(priority=400, description="CP02 - Buscar Palabra - Caso Positivo")
	public void buscarPalabra() throws IOException {
		// Captura de Evidencia
		captura = ((TakesScreenshot)navegador).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(captura, new File(directorioEvidencias + "01_PantallaInicial.jpg"));
		
		// (3) Escribir la palabra
		WebElement txtBuscador = navegador.findElement(By.id("search_query_top"));
		txtBuscador.sendKeys("dress");
		
		// Captura de Evidencia
		captura = ((TakesScreenshot)navegador).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(captura, new File(directorioEvidencias + "02_PalabraABuscar.jpg"));
		
		// (4) Hacer clic en el botón (Lupa)
		WebElement btnBuscar = navegador.findElement(By.name("submit_search"));
		btnBuscar.click();
		
		// Captura de Evidencia
		captura = ((TakesScreenshot)navegador).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(captura, new File(directorioEvidencias + "03_ResultadoBusqueda.jpg"));
		
		// Assertions (validaciones) para comprobar que la prueba salió bien
		String tituloEsperado = "Search - My Shop";
		String tituloActual = navegador.getTitle();
		
		Assert.assertEquals(tituloEsperado, tituloActual, "ERROR - El titulo de la pagina no es el que esperabamos");
		
		String urlEsperada = "http://www.automationpractice.pl/index.php?controller=search&orderby=position&orderway=desc&search_query=dress&submit_search=";
		String urlActual = navegador.getCurrentUrl();
		
		Assert.assertEquals(urlActual, urlEsperada, "ERROR - La URL no es la que esperabamos");
		
		/*
		 * Assert.assertEquals - Compara dos cosas
		 * Assert.assertNotEquals - Compara dos cosas, valida que sean distintas
		 * Assert.assertTrue
		 * Assert.assertFalse
		 * Assert.assertNull
		 * Assert.assertNotNull
		 * */
		
	}
	
	@AfterSuite
	public void cerrarNavegador() {
		// (5) Cerrar el navegador
		//navegador.quit();
	}
}
