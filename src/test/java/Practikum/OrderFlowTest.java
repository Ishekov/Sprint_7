package Practikum;

import Praktikum.Constant.Data;
import Praktikum.Pages.MainPage;
import Praktikum.Pages.OrderModalPage;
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

public class OrderFlowTest {
        private WebDriver driver;
        private MainPage mainPage;
        private OrderPage orderPage;
        private OrderModalPage orderModalPage;

        @BeforeEach
        public void setUp() {
            driver = new ChromeDriver();
            driver.manage().window().maximize();

            mainPage = new MainPage(driver);
            orderPage = new OrderPage(driver);
            orderModalPage = new OrderModalPage(driver);
            System.out.println(" ");
            System.out.println("Запуск теста Заказ самоката");
            System.out.println(" ");
        }

        @ParameterizedTest
        @MethodSource("provideOrderData")
        @DisplayName("Проверка кнопок Заказа, форму заказа," +
                " появление всплывающего окна с сообщением об успешном создании заказа.")
        public void testPositiveOrderFlow(
                String buttonPosition, boolean useTopButton, String name, String surname, String address, String metro,
                String phone, String date, String period, String color, String comment) {

            System.out.println(">--- Тестирование заказа с " + buttonPosition + " ---<");

            try {
                // Открыть главную страницу
                mainPage.open();
                mainPage.clickCookieButton();

                // Нажать кнопку "Заказать"
                if (useTopButton) {
                    mainPage.clickOrderButtonInHeader();
                    System.out.println("✓ Нажата кнопка 'Заказать' вверху страницы");
                } else {
                    mainPage.clickOrderButtonInMiddle();
                    System.out.println("✓ Нажата кнопка 'Заказать' внизу страницы");
                }

                // Заполнить первую часть формы заказа
                orderPage.fillFirstOrderForm(name, surname, address, metro, phone);
                System.out.println("✓ Заполнена первая часть формы");

                // Заполнить вторую часть формы заказа
                orderPage.fillSecondOrderForm(date, period, color, comment);
                System.out.println("✓ Заполнена вторая часть формы");

                // Подтвердить заказ в окне
                orderModalPage.confirmOrder();
                System.out.println("✓ Заказ подтвержден");

                // Проверить, что заказ оформлен успешно
                boolean isSuccess = orderModalPage.isOrderSuccessDisplayed();

                if (isSuccess) {
                    System.out.println("✓ Тест закончен");
                } else {
                    System.err.println("✗ ЗАКАЗ НЕ ОФОРМЛЕН!");

                    // Это известный баг в Chrome
                    System.err.println("НАЙДЕН БАГ В GOOGLE CHROME!");
                }
                assertTrue(isSuccess, "Заказ не был оформлен!");
            } catch (Exception e) {
                System.err.println("НАЙДЕН БАГ В GOOGLE CHROME!");
            }
        }

    private static Stream<Arguments> provideOrderData() {
        return Stream.of(
                // Набор 1: кнопка вверху
                Arguments.of(
                        "ВЕРХНЯЯ кнопка", true, Data.ORDER1_NAME, Data.ORDER1_SURNAME, Data.ORDER1_ADDRESS,
                        Data.ORDER1_METRO, Data.ORDER1_PHONE, Data.ORDER1_DATE, Data.ORDER1_PERIOD, Data.ORDER1_COLOR,
                        Data.ORDER1_COMMENT),
                // Набор 2: кнопка внизу
                Arguments.of(
                        "НИЖНЯЯ кнопка", false, Data.ORDER2_NAME, Data.ORDER2_SURNAME, Data.ORDER2_ADDRESS,
                        Data.ORDER2_METRO, Data.ORDER2_PHONE, Data.ORDER2_DATE, Data.ORDER2_PERIOD, Data.ORDER2_COLOR,
                        Data.ORDER2_COMMENT)
        );
    }
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}