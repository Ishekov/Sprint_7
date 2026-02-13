package Praktikum.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderStatusPage {
    private WebDriver driver;
    private WebDriverWait wait;

    //--- Локаторы ---

    // Изображение "Заказ не найден"
    private final By notFoundImage = By.xpath(".//div[contains(@class,'Track_NotFound')]");

    //--- Конструктор класса ---
    public OrderStatusPage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // --- МЕТОДЫ ---
    public boolean isNotFoundDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(notFoundImage)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}


