package Practikum;

import Praktikum.Constant.Data;
import Praktikum.Pages.MainPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FaqPageTest {
    private WebDriver driver;
    private MainPage mainPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        mainPage = new MainPage(driver);
    }

    @ParameterizedTest
    @MethodSource("provideFaqData")
    @DisplayName("Проверка текста ответов в разделе 'Вопросы о важном'")
    public void testFaqQuestionAnswer(int questionNumber, String faqAnswer, String faqQuestion){
        System.out.println(" ");
        System.out.println("Запуск теста FAQ (Вопросы о важном)");
        System.out.println(" ");
        System.out.println(">--- Тест вопроса " + (questionNumber+1) + ": " + "\"" + faqQuestion + "\"" + " ---<");
        // Открыть страницу и принять куки
        mainPage.open();
        mainPage.clickCookieButton();
        // Кликнуть на вопрос
        mainPage.clickFaqQuestion(questionNumber);
        System.out.println("✓ Нашел и кликнул на вопрос: \"" + faqQuestion + "\"");
        //получить текст вопроса
        String actualAnswer = mainPage.getFaqAnswerText(questionNumber);
        System.out.println("✓ Получили ответ: " + "\"" + actualAnswer + "\"");
        //Проверка ОР и ФР
        assertEquals(faqAnswer, actualAnswer, "Текст ответа на вопрос: \"" + faqQuestion + " не соответствует ожидаемому");
        System.out.println("✓ ОФ и ОР совпали");
        System.out.println("✓ Тест закончен");
    }
    private static Stream<Arguments> provideFaqData() {
        return Stream.of(
                Arguments.of(0, Data.FAQ_DATA_QUESTION[0], Data.FAQ_DATA_ANSWER[0]),
                Arguments.of(1, Data.FAQ_DATA_QUESTION[1], Data.FAQ_DATA_ANSWER[1]),
                Arguments.of(2, Data.FAQ_DATA_QUESTION[2], Data.FAQ_DATA_ANSWER[2]),
                Arguments.of(3, Data.FAQ_DATA_QUESTION[3], Data.FAQ_DATA_ANSWER[3]),
                Arguments.of(4, Data.FAQ_DATA_QUESTION[4], Data.FAQ_DATA_ANSWER[4]),
                Arguments.of(5, Data.FAQ_DATA_QUESTION[5], Data.FAQ_DATA_ANSWER[5]),
                Arguments.of(6, Data.FAQ_DATA_QUESTION[6], Data.FAQ_DATA_ANSWER[6]),
                Arguments.of(7, Data.FAQ_DATA_QUESTION[7], Data.FAQ_DATA_ANSWER[7])
        );
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
