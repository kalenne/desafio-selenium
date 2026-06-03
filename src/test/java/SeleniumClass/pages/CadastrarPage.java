package SeleniumClass.pages;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CadastrarPage {

    public WebDriver driver;

    @FindBy(id = "pet-name")
    public WebElement campoNomePet;

    @FindBy(id = "pet-owner")
    public WebElement campoDonoPet;

    @FindBy(id = "pet-species")
    public WebElement campoEspeciePet;

    @FindBy(id = "save-pet-button")
    public WebElement botaoCadastroPet;

    public CadastrarPage (WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void realizarCadastroObrigatorio(String nome, String dono, String especies){
        campoNomePet.sendKeys(nome);
        campoDonoPet.sendKeys(dono);

        Select select = new Select(campoEspeciePet);
        select.selectByValue(especies);
                
        botaoCadastroPet.click();
    }
}
