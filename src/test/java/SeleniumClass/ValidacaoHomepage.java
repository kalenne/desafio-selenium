package SeleniumClass;

import java.time.Duration;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import SeleniumClass.pages.BaseTest;
import SeleniumClass.pages.HomePage;
import SeleniumClass.pages.LoginPage;
import SeleniumClass.pages.Validacao;
import junit.framework.Assert;

public class ValidacaoHomepage extends BaseTest{

    private LoginPage loginPage;
    private HomePage homePage;
    private Validacao validacao;

    @Before 
    public void instancia(){
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        validacao = new Validacao(driver);
    }

    @Test
    public void validarLoginSucesso() throws InterruptedException {
        loginPage.realizarLogin("admin", "123456");

        //esperar carregar a página home-page
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("home-page")));
    }

    @Test
    public void realizarLogout() throws InterruptedException {
        validarLoginSucesso();
        homePage.botaoSair();
        
        Assert.assertTrue(driver.findElement(By.id("login-page")).isDisplayed());
    }

    @Test
    public void validarPromocaoAlert() throws InterruptedException {
        validarLoginSucesso();
        homePage.botaoPromocao();

        Alert alert = driver.switchTo().alert();
        Assert.assertEquals("🎁 Promoção liberada: 20% OFF em banho completo!", alert.getText());
        alert.accept();

        validacao.validacaoRetornoAssert("promotion-message", "🎉 Promoção especial: banho completo com 20% OFF + brinde!");        
    }

    @Test
    public void validarBotaoCadastrar() throws InterruptedException {
        validarLoginSucesso();

        homePage.botaoCadastrar();

        Assert.assertTrue(driver.findElement(By.id("register-page")).isDisplayed());

    }    
}
