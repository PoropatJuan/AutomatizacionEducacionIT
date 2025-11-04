package paginas;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


// https://demoqa.com/alerts  ¡ Es un nuevo proyecto !

public class PaginaAlerta {
	@FindBy(id="alertButton")
	WebElement btnAlerta;
	
	@FindBy(css="#timerAlertButton")
	WebElement btnAlertaConDemora;
	
	@FindBy(xpath="//button[@id='confirmButton']")
	WebElement btnAlertaConOpciones;
	
	@FindBy(css="#promtButton")
	WebElement btnAlertaParaCompletar;
	
	public PaginaAlerta(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void hacerClicEnAlerta() {
		btnAlerta.click();
	}
	
	public void hacerClicEnAlertaConDemora() {
		btnAlertaConDemora.click();
	}
	
	public void hacerClicEnAlertaConOpciones() {
		btnAlertaConOpciones.click();
	}
	
	public void hacerClicEnAlertaParaCompletar() {
		btnAlertaParaCompletar.click();
	}
}
