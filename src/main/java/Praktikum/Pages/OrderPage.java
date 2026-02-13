package Praktikum.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderPage {
    private WebDriver driver;
    private WebDriverWait wait;
    //--- Локаторы ---

    // Поле "Имя"
    private final By firstNameInput = By.xpath(".//input[@placeholder='* Имя']");

    // Поле "Фамилия"
    private final By lastNameInput = By.xpath(".//input[@placeholder='* Фамилия']");

    // Поле "Адрес"
    private final By addressInput = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");

    // Поле "Станция метро"
    private final By metroStationInput = By.xpath(".//input[@placeholder='* Станция метро']");

    // Поле "Телефон"
    private final By phoneInput = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");

    // Кнопка "Далее"
    private final By nextButton = By.xpath(".//button[text()='Далее']");

    // Поле "Когда привезти самокат"
    private final By deliveryDateInput = By.xpath(".//input[@placeholder='* Когда привезти самокат']");

    // Поле "Срок аренды"
    private final By rentalPeriodDropdown = By.className("Dropdown-placeholder");

    // Опция срока аренды (динамический локатор)
    private final String rentalOptionTemplate = ".//div[@class='Dropdown-menu']/div[text()='%s']";

    // Чекбокс "чёрный жемчуг"
    private final By blackColorCheckbox = By.id("black");

    // Чекбокс "серая безысходность"
    private final By greyColorCheckbox = By.id("grey");

    // Поле "Комментарий для курьера"
    private final By commentInput = By.xpath(".//input[@placeholder='Комментарий для курьера']");

    // Кнопка "Заказать" в Про аренду
    private final By finalOrderButton = By.xpath(".//div[@class='Order_Buttons__1xGrp']/button[text()='Заказать']");
    //--- Конструктор класса ---

    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    // --- МЕТОДЫ ---
    // Заполнить первую часть формы заказа
    public void fillFirstOrderForm(String name, String surname, String address, String metro, String phone) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput)).sendKeys(name);
        driver.findElement(lastNameInput).sendKeys(surname);
        driver.findElement(addressInput).sendKeys(address);

        // Выбор станции метро
        driver.findElement(metroStationInput).click();
        driver.findElement(metroStationInput).sendKeys(metro);
        driver.findElement(metroStationInput).sendKeys(Keys.DOWN, Keys.ENTER);

        driver.findElement(phoneInput).sendKeys(phone);
        driver.findElement(nextButton).click();
    }

    // Заполнить вторую часть формы заказа
    public void fillSecondOrderForm(String date, String period, String color, String comment) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(deliveryDateInput)).sendKeys(date);
        driver.findElement(deliveryDateInput).sendKeys(Keys.ENTER);

        // Выбор срока аренды
        driver.findElement(rentalPeriodDropdown).click();
        driver.findElement(By.xpath(String.format(rentalOptionTemplate, period))).click();

        // Выбор цвета
        if (color.equals("black")) {
            driver.findElement(blackColorCheckbox).click();
        } else if (color.equals("grey")) {
            driver.findElement(greyColorCheckbox).click();
        }

        // Комментарий
        driver.findElement(commentInput).sendKeys(comment);

        // Финальная кнопка "Заказать"
        driver.findElement(finalOrderButton).click();
    }}
