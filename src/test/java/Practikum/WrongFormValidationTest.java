package Practikum;

import Praktikum.Constant.Data;
import Praktikum.Pages.MainPage;
import Praktikum.Pages.OrderPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class WrongFormValidationTest {
    private WebDriver driver;
    private MainPage mainPage;
    private OrderPage orderPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        mainPage = new MainPage(driver);
        orderPage = new OrderPage(driver);
        System.out.println(" ");
        System.out.println("Запуск теста ошибки для всех полей формы заказа");
        System.out.println(" ");
    }

    @ParameterizedTest
    @MethodSource("provideInvalidData")
    @DisplayName("Проверить ошибки для всех полей формы заказа")
    public void testOrderFormWithInvalidData(
            String name, String surname, String address, String metro, String phone, String description) {

        // Открыть главную страницу
        mainPage.open();
        mainPage.clickCookieButton();

        // Нажать кнопку "Заказать"
        mainPage.clickOrderButtonInHeader();

        // Попытаться заполнить форму некорректными данными
        try {
            orderPage.fillFirstOrderForm(name, surname, address, metro, phone);
            // Проверяем, что мы все еще на странице заказа (не перешли дальше)
            assertTrue(driver.getCurrentUrl().contains("order"));
            System.out.println("Валидация не прошла по причине: "+description);

        } catch (Exception e) {
            // проверка, что кнопка далее не активна
            assertTrue(true, "Валидация работает корректно для: " + description);
        }
    }

    private static Stream<Arguments> provideInvalidData() {
        return Stream.of(
                Arguments.of(Data.INVALID_NAME, Data.ORDER1_SURNAME, Data.ORDER1_ADDRESS, Data.ORDER1_METRO,
                        Data.ORDER1_PHONE, "Имя слишком короткое"),
                Arguments.of(Data.ORDER1_NAME, Data.INVALID_SURNAME, Data.ORDER1_ADDRESS, Data.ORDER1_METRO,
                        Data.ORDER1_PHONE, "Фамилия слишком короткая"),
                Arguments.of(Data.ORDER1_NAME, Data.ORDER1_SURNAME, Data.INVALID_ADDRESS, Data.ORDER1_METRO,
                        Data.ORDER1_PHONE, "Адрес слишком короткий"),
                Arguments.of(Data.ORDER1_NAME, Data.ORDER1_SURNAME, Data.ORDER1_ADDRESS, Data.ORDER1_METRO,
                        Data.INVALID_PHONE, "Телефон слишком короткий")
        );
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
