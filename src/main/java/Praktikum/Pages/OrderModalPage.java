package Praktikum.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderModalPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // ============ ЛОКАТОРЫ ЭЛЕМЕНТОВ ============

    // Кнопка «Да» в модальном окне подтверждения
    private final By yesButton = By.xpath(".//button[text()='Да']");

    // Заголовок «Заказ оформлен»
    private final By orderSuccessHeader = By.xpath(".//div[contains(@class,'Order_ModalHeader')]/div[text()='Заказ оформлен']");

    // Текст сообщения об успешном заказе
    private final By orderSuccessMessage = By.xpath(".//div[contains(@class,'Order_ModalHeader')]");

    // ============ КОНСТРУКТОР ============
    public OrderModalPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ============ МЕТОДЫ ============

    // Подтвердить заказ (нажать "Да")
    public void confirmOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(yesButton)).click();
    }

    // Проверить, что заказ успешно оформлен
    public boolean isOrderSuccessDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(orderSuccessHeader)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Получить текст сообщения об успехе
    public String getSuccessMessageText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(orderSuccessMessage)).getText();
    }
}
