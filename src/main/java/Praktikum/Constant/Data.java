package Praktikum.Constant;

public class Data {
    //URL
    public static final String URL_SCOOTER = "https://qa-scooter.praktikum-services.ru/";
    public static final String URL_YANDEX = "https://ya.ru";
    // Тестовые данные вопросов FAQ
    public static final String[] FAQ_DATA_QUESTION = {
            "Сутки — 400 рублей. Оплата курьеру — наличными или картой.",
            "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.",
            "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.",
            "Только начиная с завтрашнего дня. Но скоро станем расторопнее.",
            "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.",
            "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится.",
            "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.",
            "Да, обязательно. Всем самокатов! И Москве, и Московской области."
    };
    public static final String[] FAQ_DATA_ANSWER = {
            "Сколько стоит? Как оплатить?",
            "Хочу сразу несколько самокатов! Так можно?",
            "Как рассчитывается время аренды?",
            "Можно ли заказать самокат прямо на сегодня?",
            "Можно ли продлить заказ или вернуть самокат раньше?",
            "Вы привозите зарядку вместе с самокатом?",
            "Можно ли отменить заказ?",
            "Я жизу за МКАДом, привезёте?"
    };
    // Тестовые данные #1
    public static final String ORDER1_NAME = "Иван";
    public static final String ORDER1_SURNAME = "Иванов";
    public static final String ORDER1_ADDRESS = "ул. Ленина, д. 1, кв. 1";
    public static final String ORDER1_METRO = "Сокольники";
    public static final String ORDER1_PHONE = "89001234567";
    public static final String ORDER1_DATE = "25.12.2026";
    public static final String ORDER1_PERIOD = "сутки";
    public static final String ORDER1_COLOR = "black";
    public static final String ORDER1_COMMENT = "Позвонить за час";

    // Тестовые данные #2
    public static final String ORDER2_NAME = "Петр";
    public static final String ORDER2_SURNAME = "Петров";
    public static final String ORDER2_ADDRESS = "пр. Мира, д. 10, кв. 50";
    public static final String ORDER2_METRO = "Комсомольская";
    public static final String ORDER2_PHONE = "89119876543";
    public static final String ORDER2_DATE = "26.12.2026";
    public static final String ORDER2_PERIOD = "двое суток";
    public static final String ORDER2_COLOR = "grey";
    public static final String ORDER2_COMMENT = "Оставить у двери";

    // Ytdfkblysq yjvth pfrfpf
    public static final String NONEXISTENT_ORDER = "123456789";

    // Невалидные данные для проверки полей
    public static final String INVALID_NAME = "И";
    public static final String INVALID_SURNAME = "П";
    public static final String INVALID_ADDRESS = "ул";
    public static final String INVALID_PHONE = "890";
    public static final String NON_EXISTENT_ORDER = "9999999999";
}
