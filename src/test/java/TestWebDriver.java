import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.EventPage;
import pages.HomePage;

import java.time.Duration;

//Проход сценария без связи с таблицей
public class TestWebDriver {
    WebDriver driver;
    WebDriverWait wait;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().useMirror().setup();
        this.driver = new ChromeDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testWebDriver() throws InterruptedException {
        HomePage homePage = new HomePage(driver);
        EventPage eventPage = new EventPage(driver);

        //Тестовые данные
        String number = "1";
        String date = "30.01.2026";
        String time = "10:00";
        String eventName = "Тестовое мероприятие";
        String actualEventType = "Выставка";
        String actualFocusedEvent = "культурно-досуговое";
        String ageLimit = "0+";
        String audienceAmount = "100";
        String briefDescription = "тестовое описание";
        String fullDescription = "тесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестесттесттестестест";
        String address = "Василия Ботылева, д. 43";
        String child = "100";
        String youth = "0";
        String adult = "0";

        homePage.openMainPageAndLogin();
        homePage.clickEventsLinkAndAddEventButton();
        eventPage.waitEventNameField();
        eventPage.setOrganization(eventName);
        eventPage.setFinancing();
        eventPage.setEventTypeAndEventFormat(actualEventType);
        eventPage.setFocusedEvent(actualFocusedEvent);
        eventPage.setCheckboxDateAndTime(date, time, actualEventType);
        eventPage.setAudienceAmountAndDescriptions(audienceAmount, briefDescription, fullDescription);
        eventPage.setTag(actualEventType);
        eventPage.setRadioButtons();
        eventPage.setLocation(address);
        eventPage.setAgeLimit(ageLimit);
        eventPage.selectAgeCategory(child, youth, adult, ageLimit);
        eventPage.setResponsiblePerson();

        System.out.println("Мероприятие '" + eventName + "' с номером " + number + " добавлено");
    }
}