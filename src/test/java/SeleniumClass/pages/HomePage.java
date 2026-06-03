package SeleniumClass.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

    public WebDriver driver;

    @FindBy(xpath = "//button[@id='logout-button']")
    public WebElement btnSair;

    @FindBy(xpath = "//button[@id='promotion-button']")
    public WebElement btnPromocao;

    @FindBy(xpath = "//button[@id='open-register-page']")
    public WebElement btnCadastrar;

    public HomePage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void botaoSair(){
       btnSair.click();
    }

    public void botaoPromocao(){
        btnPromocao.click();
    }

    public void botaoCadastrar() {
        btnCadastrar.click();
    }
    
}
