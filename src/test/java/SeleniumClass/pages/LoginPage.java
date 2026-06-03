package SeleniumClass.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    
    public WebDriver driver;

    @FindBy(id = "login-username")
    public WebElement campoUsuario;

    @FindBy(id = "login-password")
    public WebElement campoSenha;

    @FindBy(id = "login-submit")
    public WebElement botaoEntrarSistema;

    public LoginPage (WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void realizarLogin (String user, String pass){
        campoUsuario.sendKeys(user);
        campoSenha.sendKeys(pass);
        botaoEntrarSistema.click();
    }
}
