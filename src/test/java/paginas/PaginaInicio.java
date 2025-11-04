package paginas;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PaginaInicio {
	// Localización de los elementos de la página que voy a usar 
	@FindBy(className="login")
	WebElement lnkSignIn;
	
	@FindBy(id="search_query_top")
	WebElement txtBuscador;
	
	@FindBy(css="button[name='submit_search']")
	WebElement btnBuscar;
	
	// Constructor --> new ChromeDriver(), new WebDriverWait....
	public PaginaInicio(WebDriver navegador) {
		PageFactory.initElements(navegador, this);
	}
	
	// Acciones que se pueden hacer con esos elementos que voy a usar
	public void hacerClicEnSignIn() {
		lnkSignIn.click();
	}
	
	public void escribirPalabraABuscar(String palabra) {
		txtBuscador.sendKeys(palabra);
	}
	
	public void hacerClicEnBuscar() {
		btnBuscar.click();
	}
}
