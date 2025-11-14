package ru.ozon.tests;

import org.openqa.selenium.WebDriver; // импорт для управления браузером
import org.openqa.selenium.WebElement; // импорт для веб элмементов кнопки и поле поиска
import org.openqa.selenium.By; // способы поиска паф, айди и другие

import org.openqa.selenium.chrome.ChromeDriver; // драйвер для гугл хрома
import org.openqa.selenium.chrome.ChromeOptions; // для зауска гугл хрома

import org.openqa.selenium.support.ui.WebDriverWait; // ожидание выполненных условий
import org.openqa.selenium.support.ui.ExpectedConditions; // готовые проверки, что отображается и кликабелен

import io.github.bonigarcia.wdm.WebDriverManager; // для установки драйвера хрома
import org.junit.jupiter.api.*; // фреймворк для тестирования junit

import java.time.Duration; // для задания времени

import static org.junit.jupiter.api.Assertions.assertEquals; // проверка ОР и ФР
import static org.junit.jupiter.api.Assertions.assertTrue; // проверка на тру

public class OzonTests {

    private static WebDriver driver; // переменная браузера
    private static WebDriverWait wait; // переменная хрома

    @BeforeAll
    static void setup() {
        WebDriverManager.chromedriver().setup(); // скачиваем и установливаем версию хром драйвера

        ChromeOptions options = new ChromeOptions(); // содаем объект
        options.addArguments("--disable-blink-features=AutomationControlled"); // скрываем что тест запускает не человек
        options.addArguments("--disable-notifications"); // выключаем уведомления
        options.addArguments("--start-maximized"); // запуск хрома
        options.addArguments("--disable-infobars"); // скрываем что это автотесты
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"}); // антибот
        options.setExperimentalOption("useAutomationExtension", false); // антибот

        driver = new ChromeDriver(options); // запуск окна хром
        wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // ожидаение 10 секунд
    }

    @AfterAll
    static void teardown() {
        if (driver != null) { // закрываем браузер
            driver.quit();
        }
    }

    @Test
    @DisplayName("1. Открыть главную страницу и проверить title") // первый тест проверка главной страницы
    void testHomePageTitle() {
        driver.get("https://www.ozon.ru/"); // переходим на сайт

        wait.until(d -> !d.getTitle().isEmpty()); // загрузка тайтла

        String actualTitle = driver.getTitle();
        System.out.println("Фактический title главной страницы: " + actualTitle); // получение тайтла

        String expectedTitle = "OZON маркетплейс – миллионы товаров по выгодным ценам"; // ожидаемый тайтл

        assertEquals(expectedTitle, actualTitle, // проверка сравнение заголовков
                "Title главной страницы не совпадает с ожидаемым.");
    }

    @Test
    @DisplayName("2. Поиск товара 'кошелек' и проверка title результатов") // второй тест поиск кошелька
    void testSearchFunction() {
        driver.get("https://www.ozon.ru/"); // открываем озон

        WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable( // ищем поле поиска
                By.cssSelector("input[placeholder*='Искать']") // ЛОКАТОР
        ));
        searchBox.click(); // вводим текст в поле поиска кошелек
        searchBox.clear();
        searchBox.sendKeys("кошелек");

        WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("button[type='submit']") // ЛОКАТОР ждем появления кнопки поиска и нажимаем
        ));
        searchButton.click();

        wait.until(d -> d.getTitle().toLowerCase().contains("кошелек")); // ждем когда обновится тайтл на слово кошелек

        String actualTitle = driver.getTitle();
        System.out.println("Фактический title после поиска: " + actualTitle); // получаем фактический тайтл

        assertTrue(actualTitle.toLowerCase().contains("кошелек"),
                "Title результатов поиска не содержит слово 'кошелек'."); // проверка на совпаение
    }
}