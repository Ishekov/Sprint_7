package Practikum;

import Praktikum.Constant.Data;
import Praktikum.Pages.MainPage;
import Praktikum.Pages.OrderStatusPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class WrongOrderNumberTest {
    private WebDriver driver;
    private MainPage mainPage;
    private OrderStatusPage oderStatusPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        mainPage = new MainPage(driver);
        oderStatusPage = new OrderStatusPage(driver);
        System.out.println(" ");
        System.out.println("Запуск теста неправильного номера заказа");
        System.out.println(" ");
    }
    @Test
    public void testNonexistentOrderShowsNotFound(){
        boolean foundError;
        // Открыть страницу и принять куки
        mainPage.open();
        mainPage.clickCookieButton();

        // Ввод несуществующего заказа
        mainPage.checkOrderStatus(Data.NONEXISTENT_ORDER);
        // Найти сообщение об ошибке
        foundError = oderStatusPage.isNotFoundDisplayed();

        assertTrue(foundError,
                "Не найдено сообщение об ошибке для несуществующего заказа: ");
        System.out.println("✓ Сообщение такого заказа нет");
        System.out.println("✓ Тест закончен");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
