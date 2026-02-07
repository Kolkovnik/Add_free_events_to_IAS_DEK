package pages;

import io.github.cdimascio.dotenv.Dotenv;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    Dotenv dotenv = Dotenv.load();
    String loginData = dotenv.get("LOGIN_DATA");
    String passwordData = dotenv.get("PASSWORD_DATA");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private static final String URL = "https://dce.mos.ru/auth/";

    //Кнопка "Войти через СУДИР"
    private static final By loginSYDIRButton = By.xpath("//button[@class='base-button default']");
    //Поле "Логин"
    private final By loginField = By.xpath("//input[@name='login']");
    //Поле "Пароль"
    private final By passwordField = By.xpath("//input[@name='password']");
    //Кнопка "Войти"
    private final By loginButton = By.xpath("//button[@class='btn btn-lg btn-primary btn-block bc-form-btn']");
    //Кнопка "Мероприятия"
    private final By eventsLink = By.xpath("//*[local-name()='svg'][*[local-name()='path' and starts-with(@d, 'M20.75 2.25H')]]");
    //Кнопка "Добавить" на странице мероприятий
    private final By addEventButtonInHomePage = By.xpath("//button[contains (text(), 'Добавить')]");

    @Step("Открыть  главную страницу и залогиниться")
    public void openMainPageAndLogin() {
        driver.get(URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginSYDIRButton)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(loginField)).click();
        driver.findElement(loginField).sendKeys(loginData);

        driver.findElement(passwordField).click();
        driver.findElement(passwordField).sendKeys(passwordData);
        driver.findElement(loginButton).click();
    }

    @Step("Нажать на кнопку 'Мероприятия' и на кнопку 'Добавить'")
    public void clickEventsLinkAndAddEventButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(eventsLink)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(addEventButtonInHomePage)).click();
    }
}