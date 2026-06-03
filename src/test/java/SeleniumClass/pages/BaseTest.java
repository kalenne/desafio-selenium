package SeleniumClass.pages;

import java.time.Duration;

import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BaseTest {

    private final String URL = "file:///C://Users//kpsousa//Documents//Treinamentos//workspace_treinamento//Selenium//desafio_final_selenium_java.html";
    protected WebDriver driver;
    protected WebDriverWait wait;

    @Before
    public final void iniciar() {
        driver = new ChromeDriver();
        driver.get(URL);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @After
    public void fechar() throws InterruptedException{
        Thread.sleep(3000);
        driver.quit();
    }
    
    
}
