package Practikum;

import Praktikum.Constant.Data;
import Praktikum.Pages.MainPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class YandexLogoTest {
    private WebDriver driver;
    private MainPage mainPage;
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        mainPage = new MainPage(driver);
        System.out.println(" ");
        System.out.println("Запуск теста логотипа \"Яндекс\"");
        System.out.println(" ");
    }
    @Test
    @DisplayName("Проверка при клике на логотип \"Яндекс\", в новом окне откроется главная страница Яндекса")
    public void clickScooterLogoRedirectsToMainPage() {
        // Открыть страницу и принять куки
        mainPage.open();
        mainPage.clickCookieButton();
        // Запоминаем количество вкладок до клика и исходную вкладку
        int tabsBefore = driver.getWindowHandles().size();
        String originalWindow = driver.getWindowHandle();
        // Клик по лого "Яндекс"
        mainPage.clickYandexLogo();
        // Проверяем что вкладка открылась
        assertEquals(tabsBefore + 1, driver.getWindowHandles().size(),"Ожидалось открытие новой вкладку, фактически вкладка не открылась");
        System.out.println("✓ Открылась новая вкладка");
        // Переключаемся на новую вкладку
        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
        // Получить текущий URL
        String currentUrl = driver.getCurrentUrl();
        // Проверяем что открылась главная страница "Яндекса"
        //assertEquals (Data.URL_YANDEX,currentUrl,"Ожидаемая главная страница Яндекса не открылась, вместо нее открылась " + currentUrl);
        assertTrue(currentUrl.contains("dzen.ru") || currentUrl.contains(Data.URL_YANDEX),"Открылась неверная страница: " + currentUrl);
        System.out.println("✓ Открылась главная страница \"Яндекс\"");
        System.out.println("✓ Тест закончен");
    }
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}