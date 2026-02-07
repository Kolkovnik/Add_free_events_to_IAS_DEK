import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.EventPage;
import pages.HomePage;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class AddEventsToIasDecTest {
    int year = 2026; //Какой год ГЗ КЦ используем
    int startSheetRow = 108; //С какой строки начинаем
    int endSheetRow = 112; //Какой строкой заканчиваем

    String range;
    WebDriver driver;
    WebDriverWait wait;

    @Before
    public void setUp() {
        range = "ГЗ КЦ " + year + "!A" + startSheetRow + ":X" + endSheetRow;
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
    public void AddEventsToIasDec() throws Exception {
        HomePage homePage = new HomePage(driver);
        EventPage eventPage = new EventPage(driver);
        SheetData sheetData = new SheetData();
        List<Map<String, String>> allRows = sheetData.getSheetData(range);

        Assert.assertNotNull("Список данных не должен быть null", allRows);
        System.out.println("Всего строк в задаче: " + allRows.size());

        List<String> failedEvents = new ArrayList<>();

        homePage.openMainPageAndLogin();
        for (int i = 0; i < allRows.size(); i++) {
            Map<String, String> data = allRows.get(i);

            //Порядковый номер, дата и время
            String number = data.getOrDefault("number", "");
            String date = data.getOrDefault("date", "");
            String time = data.getOrDefault("time", "");

            //Название мероприятия
            String cultureEvent = data.getOrDefault("cultureEvent", "");
            String informationChildEvent = data.getOrDefault("informationChildEvent", "");
            String informationAdultsEvent = data.getOrDefault("informationAdultsEvent", "");
            String eventName = "";
            if (!cultureEvent.isEmpty()) {
                eventName = cultureEvent;
            } else if (!informationChildEvent.isEmpty()) {
                eventName = informationChildEvent;
            } else if (!informationAdultsEvent.isEmpty()) {
                eventName = informationAdultsEvent;
            }
            if (eventName.isEmpty()) {
                failedEvents.add("Строка №" + number + ": Отсутствует название");
                continue;
            }

            //Возрастные категории
            String childAmount = data.getOrDefault("childAmount", "");
            String youthAmount = data.getOrDefault("youthAmount", "");
            String adultsAmount = data.getOrDefault("adultsAmount", "");

            //Тип, направленность и возрастное ограничение
            String actualEventType = data.getOrDefault("typeOfEvent", "");
            String actualFocusedEvent = data.getOrDefault("focusEvent", "");
            String ageLimit = data.getOrDefault("ageLimit", "");

            //Количество участников, описания и адрес
            String audienceAmount = data.getOrDefault("audienceAmount", "");
            String briefDescription = data.getOrDefault("briefDescription", "");
            String fullDescription = data.getOrDefault("fullDescription", "");
            String address = data.getOrDefault("address", "");

            try {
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
                eventPage.selectAgeCategory(childAmount, youthAmount, adultsAmount, ageLimit);
                eventPage.setResponsiblePerson();
                eventPage.finishAddingEvent();

                sheetData.updateStatusToApproved(range, i);
                System.out.println("Мероприятие с номером '" + number + "' и названием '" + eventName + "' успешно добавлено и утверждено в таблице.");

            } catch (Exception e) {
                String errorEntry = "- Порядковый № в таблице " + number + " с названием " + eventName;
                failedEvents.add(errorEntry);

                System.err.println("ОШИБКА на " + errorEntry + ": " + e.getMessage());

                driver.navigate().refresh();
            }
        }

        if (!failedEvents.isEmpty()) {
            String allErrors = String.join("\n- ", failedEvents);
            String summary = String.format("Не удалось добавить строк: %d\nВсего было заявлено строк: %d",
                    failedEvents.size(), allRows.size());

            System.out.println("\n" + "=".repeat(30));
            System.out.println("ОТЧЕТ ПО ОШИБКАМ:");
            System.out.println("-".repeat(30));
            System.out.println("Нужно добавить руками или повторить тест с этими строками: ");
            for (String fail : failedEvents) {
                System.out.println(fail);
            }

            System.out.println("-".repeat(30));
            System.out.println(summary);
            System.out.println("=".repeat(30));

            Assert.fail(String.format(
                    "\nОблом :(\nНе удалось добавить строк (%d из %d):\n%s",
                    failedEvents.size(),
                    allRows.size(),
                    allErrors
            ));
        } else {
            System.out.println("\nВсе мероприятия успешно добавлены. Можно попить кофе и сказать 'Я ещё делаю' :)");
        }
    }
}