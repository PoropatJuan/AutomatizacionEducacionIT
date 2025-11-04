package edit.EducacionIT_78338;

import org.testng.annotations.Test;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.github.javafaker.Faker;

public class PracticaM2 {
	
	@Test
	public void registrarUsuario() {
		// (1) Definir navegador
		WebDriver driver = new EdgeDriver();
		
		// (2) Acceder a la página
		driver.navigate().to("http://www.automationpractice.pl/");
		
		// (3) Maximizar ventana
		driver.manage().window().maximize();
		
		// (4) Hacer clic en 'Sign In'
		WebElement lnkSignIn = driver.findElement(By.partialLinkText("Sign"));
		lnkSignIn.click();
		
		// (5) Escribir el correo
		WebElement txtEmail = driver.findElement(By.cssSelector("#email_create"));
		txtEmail.sendKeys("clase03Sep25@gmail.com");
		
		// (6) Hacer clic en el botón 'Create An Account'
		WebElement btnCreate = driver.findElement(By.xpath("//button[@id='SubmitCreate']"));
		btnCreate.click();
		
		// (Extra) Hay que agregar una espera	
		WebDriverWait espera = new WebDriverWait(driver, Duration.ofSeconds(15));
		espera.until(ExpectedConditions.elementToBeClickable(By.id("id_gender1")));
		
		// (7) Seleccionar el Título
		WebElement radTitle = driver.findElement(By.id("id_gender1"));
		radTitle.click();
		
		/* Otra forma de localizar elementos 
		driver.findElement(By.id("id_gender1")).click();
		*/
		
		// (8) Completar el nombre
		WebElement txtName = driver.findElement(By.name("customer_firstname"));
		txtName.sendKeys("Arturo");
		
		// (9) Completar el apellido
		WebElement txtLastName = driver.findElement(By.xpath("/html[1]/body[1]/div[1]/div[2]/div[1]/div[3]/div[1]/div[1]/form[1]/div[1]/div[3]/input[1]"));
		txtLastName.sendKeys("Perez");
		
		// (10) Modificar el correo
		WebElement txtEmailForm = driver.findElement(By.cssSelector("#email"));
		txtEmailForm.clear(); // Limpiar el valor anterior
		
		// Opción 1: Generar el valor del correo con un número aleatorio
		//String valorCorreo = "correo" + Math.random() + "@gmail.com";
		
		// Opción 2: Generar un dato de correo aleatorio
		Faker faker = new Faker();
		String valorCorreo = faker.internet().emailAddress();
		
		/*
		faker.address().cityName();
		faker.address().firstName();
		*/
		
		txtEmailForm.sendKeys(valorCorreo);
		
		// (11) Completar la contraseña
		WebElement txtPassword = driver.findElement(By.id("passwd"));
		txtPassword.sendKeys("1q2w3e4r5t");
		
		// (12) Seleccionar la fecha de nacimiento (dia, mes, año)
		Select lstDias = new Select(driver.findElement(By.name("days")));
		lstDias.selectByValue("18"); // día 18
		
		Select lstMeses = new Select(driver.findElement(By.cssSelector("#months")));
		lstMeses.selectByVisibleText("November "); // mes noviembre
		
		Select lstAnios = new Select(driver.findElement(By.xpath("//select[@id='years']")));
		lstAnios.selectByIndex(29); 
		
		// (13) Hacer clic en 'Recibir novedades'
		WebElement chkNovedades = driver.findElement(By.id("newsletter"));
		chkNovedades.click();
		
		// (14) Hacer clic en 'Registrar'
		WebElement btnRegistrar = driver.findElement(By.name("submitAccount"));
		btnRegistrar.click();
	}
}
