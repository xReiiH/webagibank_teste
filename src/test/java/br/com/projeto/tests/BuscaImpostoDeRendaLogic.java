package br.com.projeto.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BuscaImpostoDeRendaLogic {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    public void deveRetornarResultadosParaImpostoDeRenda() {

        // 1. Acessa o site
        driver.get("https://blog.agibank.com.br");

        // 2. Clica na lupa do canto superior direito
        WebElement lupa = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//span[@class='ast-icon icon-search icon-search']"))
        );
        lupa.click();

        // 3. Digita o texto e pressiona ENTER
        WebElement campoBusca = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("search-field"))
        );

        campoBusca.sendKeys("Imposto de renda");
        campoBusca.sendKeys(Keys.ENTER);

        // 4. Aguarda os resultados aparecerem
        List<WebElement> resultados = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.xpath("//h1[@class='page-title ast-archive-title']"))
        );

        // 5. Valida que retornou pelo menos 1 resultado
        Assertions.assertTrue(
                resultados.size() > 0,
                "'Resultados encontrados para: Imposto de Renda'"
        );
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
