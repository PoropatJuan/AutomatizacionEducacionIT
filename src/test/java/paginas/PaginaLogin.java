package paginas;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PaginaLogin {
	
	// Elementos
	@FindBy(css="#email")
	WebElement txtEmail;
	
	@FindBy(xpath="//input[@id='passwd']")
	WebElement txtPassword;
	
	@FindBy(name="SubmitLogin")
	WebElement btnEnter;
		
	// Constructor
	public PaginaLogin(WebDriver navegador) {
		PageFactory.initElements(navegador, this);
	}
	
	// Acciones
	public void escribirEmail(String email) {
		txtEmail.sendKeys(email);
	}
	
	public void escribirPassword(String password) {
		txtPassword.sendKeys(password);
	}
	
	public void hacerClicEnEnter() {
		btnEnter.click();
	}
}
