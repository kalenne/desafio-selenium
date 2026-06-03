package SeleniumClass.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import junit.framework.Assert;

public class Validacao {

    protected WebDriver driver;

    public Validacao (WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void validacaoRetornoAssert(String id, String mensagem) {
        Assert.assertTrue(driver.findElement(By.id(id)).isDisplayed());
        String info = driver.findElement(By.id(id)).getText();
        Assert.assertEquals(mensagem, info);

    }
    
}
