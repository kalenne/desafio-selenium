package SeleniumClass;

import java.time.Duration;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import SeleniumClass.pages.BaseTest;
import SeleniumClass.pages.CadastrarPage;
import SeleniumClass.pages.HomePage;
import SeleniumClass.pages.LoginPage;
import SeleniumClass.pages.Validacao;
import junit.framework.Assert;

public class ValidacaoCadastro extends BaseTest {

    private LoginPage loginPage;
    private HomePage homePage;
    private CadastrarPage cadastrarPage;
    private Validacao validacao;

     @Before 
    public void instancia(){
        loginPage = new LoginPage(driver);
        validacao = new Validacao(driver);
        homePage = new HomePage(driver);
        cadastrarPage = new CadastrarPage(driver);
    }

    @Test
    public void abrirTelaCadastro() throws InterruptedException {              
        loginPage.realizarLogin("admin", "123456");

        //carregar a página home-page
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("home-page")));

        homePage.botaoCadastrar();
    }

    @Test
    public void realizarCadastroObrigatorio () throws InterruptedException {
        abrirTelaCadastro();
        cadastrarPage.realizarCadastroObrigatorio("Lulu", "Mateo", "Cachorro");

        validacao.validacaoRetornoAssert("pet-success", "✅ Pet cadastrado com sucesso!");
    }

    @Test
    public void validarSelectEspecies() throws InterruptedException{
        abrirTelaCadastro();
        WebElement selectEspecies = driver.findElement(By.id("pet-species"));
        Select selectOpcao = new Select(selectEspecies);
        selectOpcao.selectByValue("Cachorro");
    }

    @Test
    public void validarErroNoCadastroSemCampoObrigatorioEspecies() throws InterruptedException{
        abrirTelaCadastro();
        
        cadastrarPage.realizarCadastroObrigatorio("Nina","Alex","");

        Alert alert = driver.switchTo().alert();
        Assert.assertEquals("⚠️ Preencha: Nome do Pet, Dono e Espécie (obrigatórios).", alert.getText());
        alert.accept();
    }

    @Test
    public void validarErroNoCadastroSemCampoObrigatorioNome() throws InterruptedException{
        abrirTelaCadastro();
        
        cadastrarPage.realizarCadastroObrigatorio("","Alex","Cachorro");

        Alert alert = driver.switchTo().alert();
        Assert.assertEquals("⚠️ Preencha: Nome do Pet, Dono e Espécie (obrigatórios).", alert.getText());
        alert.accept();
    }

     @Test
    public void validarErroNoCadastroSemCampoObrigatorioDono() throws InterruptedException{
        abrirTelaCadastro();
        
        cadastrarPage.realizarCadastroObrigatorio("Nina","","Cachorro");

        Alert alert = driver.switchTo().alert();
        Assert.assertEquals("⚠️ Preencha: Nome do Pet, Dono e Espécie (obrigatórios).", alert.getText());
        alert.accept();
    }
}
