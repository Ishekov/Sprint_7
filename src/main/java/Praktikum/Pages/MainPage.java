package Praktikum.Pages;

import Praktikum.Constant.Data;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {
    private WebDriver driver;
    private WebDriverWait wait;

    //--- Локаторы ---

    //Кнопка куки
    private final By cookieButton = By.id("rcc-confirm-button");

    // Блок «Вопросы о важном»
    private final By faqBlock = By.className("Home_FAQ__3uVm4");

    // Массив вопросов FAQ (индексы от 0 до 7)
    private final By[] faqQuestions = {
            By.id("accordion__heading-0"),
            By.id("accordion__heading-1"),
            By.id("accordion__heading-2"),
            By.id("accordion__heading-3"),
            By.id("accordion__heading-4"),
            By.id("accordion__heading-5"),
            By.id("accordion__heading-6"),
            By.id("accordion__heading-7")
    };

    // Массив ответов FAQ
    private final By[] faqAnswers = {
            By.id("accordion__panel-0"),
            By.id("accordion__panel-1"),
            By.id("accordion__panel-2"),
            By.id("accordion__panel-3"),
            By.id("accordion__panel-4"),
            By.id("accordion__panel-5"),
            By.id("accordion__panel-6"),
            By.id("accordion__panel-7")
    };

    // Кнопка "Заказать" в шапке страницы (вверху)
    private final By topOrderButton = By.xpath(".//button[@class='Button_Button__ra12g' and text()='Заказать']");

    // Кнопка "Заказать" в середине страницы
    private final By middleOrderButton = By.xpath(".//div[@class='Home_FinishButton__1_cWm']/button[text()='Заказать']");

    // Логотип "Самокат"
    private final By scooterLogo = By.className("Header_LogoScooter__3lsAR");

    // Логотип "Яндекс"
    private final By yandexLogo = By.className("Header_LogoYandex__3TSOI");

    // Кнопка "Статус заказа"
    private final By orderStatusButton = By.xpath(".//button[text()='Статус заказа']");

    // Поле ввода номера заказа
    private final By orderNumberInput = By.xpath(".//input[@placeholder='Введите номер заказа']");

    // Кнопка "Go!"
    private final By orderGoButton = By.xpath(".//button[text()='Go!']");

        //--- Конструктор класса ---
    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // --- МЕТОДЫ ---

    // Открыть страницу
    public void open() {
        driver.get(Data.URL_SCOOTER);
        System.out.println("✓ Открыл главную страницу");
    }

    //Принять куки
    public void clickCookieButton() {
        wait.until(ExpectedConditions.elementToBeClickable(cookieButton)).click();
    }

    //Кликнуть на вопрос FAQ
    public void clickFaqQuestion(int index) {
        WebElement faq = driver.findElement(faqBlock);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView()", faq);
        wait.until(ExpectedConditions.elementToBeClickable(faqQuestions[index])).click();
    }

    //Получить текст ответа
    public String getFaqAnswerText(int index) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(faqQuestions[index]));
        return driver.findElement(faqAnswers[index]).getText();
    }

    //Клик на кнопку "Заказать" в шапке страницы (вверху)
    public void clickOrderButtonInHeader() {
        wait.until(ExpectedConditions.elementToBeClickable(topOrderButton)).click();
        System.out.println("✓ Кликнул по кнопке \"Заказать\" в шапке страницы");
    }

    //Клик на кнопку "Заказать" в середине страницы
    public void clickOrderButtonInMiddle() {
        WebElement placeOrder = driver.findElement(By.id("root"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", placeOrder);
        wait.until(ExpectedConditions.elementToBeClickable(middleOrderButton)).click();
        System.out.println("✓ Кликнул по кнопке \"Заказать\" в середине страницы");
    }

    //Клик по логотипу "Самокат"
    public void clickScooterLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(scooterLogo)).click();
        System.out.println("✓ Кликнул по логотипу \"Самокат\"");
    }

    // Клик на логотип "Яндекс"
    public void clickYandexLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(yandexLogo)).click();
        System.out.println("✓ Кликнул по логотипу \"Яндекс\"");
    }
    //Проверка статуса заказа
    public void checkOrderStatus(String orderNumber){
        wait.until(ExpectedConditions.elementToBeClickable(orderStatusButton)).click();
        System.out.println("✓ Клик по кнопке \"Статус заказа\"");
        wait.until(ExpectedConditions.visibilityOfElementLocated(orderNumberInput));
        System.out.println("✓ Открылось поле ввода заказа");
        driver.findElement(orderNumberInput).clear();
        driver.findElement(orderNumberInput).sendKeys(orderNumber);
        System.out.println("✓ Ввод номера заказа");
        wait.until(ExpectedConditions.elementToBeClickable(orderGoButton)).click();
        System.out.println("✓ Клик по кнопке \"Go\"");
            }
}