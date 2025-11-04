package pruebas;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Utilidades.DatosExcel;
import paginas.PaginaInicio;
import paginas.PaginaLogin;

public class PracticaM5 {
	String url = "http://www.automationpractice.pl";
	WebDriver driver;
	
	@BeforeSuite
	public void setUp() {
		driver = new EdgeDriver();
		driver.get(url);
		driver.manage().window().maximize();
	}
	
	@Test(dataProvider="Datos de Prueba Excel")
	public void iniciarSesion(String email, String password) {
		PaginaInicio inicio = new PaginaInicio(driver);
		inicio.hacerClicEnSignIn();
		
		PaginaLogin login = new PaginaLogin(driver);
		login.escribirEmail(email);
		login.escribirPassword(password);
		login.hacerClicEnEnter();
	}
	
	@DataProvider(name="Datos de Prueba Excel")
	public Object[][] obtenerDatosPruebaExcel() throws Exception {
		String ruta = "..\\EducacionIT-78338\\Datos\\";
		String archivo = "PruebaLogin_DataProvider.xlsx";
		String nombreHoja = "Hoja1";
		
		return DatosExcel.leerExcel(ruta + archivo, nombreHoja);
	}
	
	@DataProvider(name="Datos de Prueba")
	public Object[][] obtenerDatosPrueba() {
		Object[][] datos = new Object[4][2];
		
		datos[0][0] = "abc@gmail.com";
		datos[0][1] = "4er4tetste";
		
		datos[1][0] = "def@gmail.com";
		datos[1][1] = "6uu76ur";
		
		datos[2][0] = "ghi@gmail.com";
		datos[2][1] = "7it76tyut";
	
		datos[3][0] = "jkl@gmail.com";
		datos[3][1] = "r4erer4wr";
		
		return datos;
	}
	
	@AfterSuite
	public void tearDown() {
		//driver.quit();
	}
}
