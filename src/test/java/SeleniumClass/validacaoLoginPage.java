package SeleniumClass;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import SeleniumClass.pages.BaseTest;
import SeleniumClass.pages.LoginPage;
import SeleniumClass.pages.Validacao;
import junit.framework.Assert;

public class validacaoLoginPage extends BaseTest {
    
    private LoginPage loginPage;
    private Validacao validacao;

    @Before 
    public void instancia(){
        loginPage = new LoginPage(driver);
        validacao = new Validacao(driver);
    }

    @Test
    public void validarLoginSucesso() throws InterruptedException{ 
        loginPage.realizarLogin("admin","123456");   
        validacao.validacaoRetornoAssert("login-success", "✅ Login realizado! Redirecionando...");
    }

    @Test
    public void validarLoginErro() throws InterruptedException{ 
        loginPage.realizarLogin("admin","123457");   
        validacao.validacaoRetornoAssert("login-error", "❌ Usuário ou senha inválidos. Use admin / 123456");
    }

    @Test
    public void validarStatusLogin() throws InterruptedException {
        validarLoginSucesso();
        validacao.validacaoRetornoAssert("user-status", "✅ Admin logado");
    }

    @Test
    public void validarStatusLoginDeslogadoComLoginErrado() throws InterruptedException {
        validarLoginErro();
        validacao.validacaoRetornoAssert("user-status", "🔒 Deslogado");
    }

    @Test
    public void validarErroBotaoHomeSemAutenticao() {
        driver.findElement(By.id("nav-home")).click();
        validacao.validacaoRetornoAssert("login-global-error", "⚠️ É necessário estar logado para acessar esta página. Faça login.");  
    }

     @Test
    public void validarErroBotaoCadastroSemAutenticao() {
        driver.findElement(By.id("nav-register")).click();
        validacao.validacaoRetornoAssert("login-global-error", "⚠️ É necessário estar logado para acessar esta página. Faça login.");          
    }
}
