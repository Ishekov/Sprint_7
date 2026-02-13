package Practikum;

import Praktikum.Constant.Data;
import Praktikum.Pages.MainPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScooterLogoTest {
    private WebDriver driver;
    private MainPage mainPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        mainPage = new MainPage(driver);
        System.out.println(" ");
        System.out.println("Запуск теста логотипа \"Самокат\"");
        System.out.println(" ");
    }

    @Test
    @DisplayName("Проверка при клике на логотип «Самоката», переход на главную страницу «Самоката»")
    public void clickScooterLogoRedirectsToMainPage() {
        // Открыть страницу и принять куки
        mainPage.open();
        mainPage.clickCookieButton();
        // Перейти на страницу заказа
        mainPage.clickOrderButtonInHeader();
        // Клик по лого "Самокат"
        mainPage.clickScooterLogo();
        // Получить текущий URL
        String currentUrl = driver.getCurrentUrl();
        // Проверить точное совпадение
        assertEquals(Data.URL_SCOOTER, currentUrl, "Ожидалось что будет переход на главную страницу");
        System.out.println("✓ Переход на главную страницу");
        System.out.println("✓ Тест закончен");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}