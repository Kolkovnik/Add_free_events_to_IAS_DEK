package pages;

import io.github.cdimascio.dotenv.Dotenv;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.Optional;

public class EventPage {
    private final WebDriver driver;
    private WebDriverWait wait;
    Dotenv dotenv = Dotenv.load();
    String responsiblePerson = dotenv.get("RESPONSIBLE_PERSON");

    public EventPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    //Поле "Наименование мероприятия"
    private final By eventNameField = By.xpath("//input[@name='name']");
    //Поле "Наименование учреждения"
    private final By organizationNameField = By.xpath("//span[contains(text(),'Наименование учреждения')]/ancestor::div[3]/div[@class='select-wrapper']/div[@class='input-field bottom untouched pristine required changed']/input");
    //"ОКЦ ЗАО" в выпадающем списке "Наименование учреждение"
    private final By organizationNameOkcZao = By.xpath(".//span[contains(text(),' Государственное бюджетное учреждение города Москвы «Объединение культурных и досуговых центров Западного административного округа» ')]");
    //Поле "Структурное подразделение"
    private final By organizationBranch = By.xpath("//span[contains(text(),'Структурное подразделение')]/ancestor::div[3]//input");
    //"Культурный центр 'Рублёво'" в выпадающем списке "Структурное подразделение"
    private final By organizationBranchRublevo = By.xpath(".//span[contains(text(),' Культурный центр «Рублево» ')]");
    //Поле "Основной тип финансирования"
    private final By financingField = By.xpath("//span[contains(text(),'Основной тип финансирования')]/ancestor::div[3]//input");
    //"Государственное задание" в выпадающем списке "Основной тип финансирования"
    private final By financingStateTask = By.xpath(".//span[contains(text(),' Государственное задание ')]");
    //Поле "Плановый объем финансирования"
    private final By financingAmountField = By.xpath("//input[@name='plannedFunding']");
    //Чекбокс "Организатор" в "Статус участия"
    private final By organizerStatusCheckbox = By.xpath("//input[@name='participationStatusId_2_name']");
    //Радиокнопка "Бесплатное"
    private final By freeStatusRadioButton = By.xpath("//label[contains(text(),' Бесплатное ')]");

    //Поле "Формат мероприятия"
    private final By formatEventField = By.xpath("//span[contains(text(),'Формат мероприятия')]/ancestor::div[3]//input");
    //"Экспозиция" в выпадающем списке "Формат мероприятия"
    private final By expositionFormat = By.xpath(".//span[contains(text(),' экспозиция ')]");
    //"Экскурсия" в выпадающем списке "Формат мероприятия"
    private final By excursionFormat = By.xpath(".//span[contains(text(),' экскурсия ')]");
    //"Публичные выступления" в выпадающем списке "Формат мероприятия"
    private final By publicSpeakingFormat = By.xpath(".//span[contains(text(),' публичные выступления ')]");
    //"Показы и живые исполнения художественных произведений" в выпадающем списке "Формат мероприятия"
    private final By concertFormat = By.xpath(".//span[contains(text(),' показы и живые исполнения художественных произведений ')]");
    //"Обучающие и профессиональные мероприятия" в выпадающем списке "Формат мероприятия"
    private final By educationFormat = By.xpath(".//span[contains(text(),' обучающие и профессиональные мероприятия ')]");
    //"Комплексное мероприятие, тематическая программа" в выпадающем списке "Формат мероприятия"
    private final By complexEvenFormat = By.xpath(".//span[contains(text(),' комплексное мероприятие, тематическая программа ')]");
    //"Интерактивные форматы с игровой и/или конкурсной механикой" в выпадающем списке "Формат мероприятия"
    private final By playBasedFormat = By.xpath(".//span[contains(text(),' интерактивные форматы с игровой и/или конкурсной механикой ')]");


    // Количество локаторов для "Типа мероприятия" можно было сократить. Например "//span[contains(text(),'" + eventName + "')]" и принимать 'eventName' из теста, так как "типы мероприятий" есть в исходной гугл-таблице.
    // Но хотелось немного усложнить и попрактиковаться с Map :)


    //Поле "Тип мероприятия"
    private final By eventTypeField = By.xpath("//span[contains(text(),'Тип мероприятия')]/ancestor::div[3]//input");
    //"Выставка" в выпадающем списке "Тип мероприятия"
    private final By expositionEventType = By.xpath(".//span[text()=' Выставка ']");
    //"Экскурсия" в выпадающем списке "Тип мероприятия"
    private final By excursionEventType = By.xpath(".//span[contains(text(),' Экскурсия ')]");
    //"Встреча, творческий вечер" в выпадающем списке "Тип мероприятия"
    private final By meetEventType = By.xpath(".//span[contains(text(),' Встреча, творческий вечер ')]");
    //"Лекция" в выпадающем списке "Тип мероприятия"
    private final By lectureEventType = By.xpath(".//span[contains(text(),' Лекция ')]");
    //"Концерт, музыкальное представление" в выпадающем списке "Тип мероприятия"
    private final By concertEventType = By.xpath(".//span[contains(text(),' Концерт, музыкальное представление ')]");
    //"Литературные чтения" в выпадающем списке "Тип мероприятия"
    private final By literaryReadingEventType = By.xpath(".//span[contains(text(),' Литературные чтения, декламация стихов, литературно-музыкальная программа, художественная читка, поэтический вечер ')]");
    //"Просмотр фильмов" в выпадающем списке "Тип мероприятия"
    private final By cinemaEventType = By.xpath(".//span[contains(text(),' Просмотр фильмов, мультфильмов, кинолекторий, кинопоказ ')]");
    //"Представление, спектакль" в выпадающем списке "Тип мероприятия"
    private final By performanceEventType = By.xpath(".//span[contains(text(),' Представление, спектакль, инсценировка, перфоманс, театрализованное представление ')]");
    //"Интерактивное занятие, мастер класс, урок" в выпадающем списке "Тип мероприятия"
    private final By masterClassEventType = By.xpath(".//span[contains(text(),' Интерактивное занятие, мастер класс, урок ')]");
    //"Акция" в выпадающем списке "Тип мероприятия"
    private final By promotionEventType = By.xpath(".//span[contains(text(),' Акция ')]");
    //"День открытых дверей" в выпадающем списке "Тип мероприятия"
    private final By openDayEventType = By.xpath(".//span[contains(text(),' День открытых дверей ')]");
    //"Комплексное мероприятие, тематическая программа" в выпадающем списке "Тип мероприятия"
    private final By complexEventType = By.xpath(".//span[contains(text(),' Комплексное мероприятие, тематическая программа ')]");
    //"Праздник, праздничная программа, утренник" в выпадающем списке "Тип мероприятия"
    private final By holidayEventType = By.xpath(".//span[contains(text(),' Праздник, праздничная программа, утренник ')]");
    //"Спортивное соревнование, турнир" в выпадающем списке "Тип мероприятия"
    private final By sportEventType = By.xpath(".//span[contains(text(),' Спортивное соревнование, турнир ')]");
    //"Танцевальный вечер, бал" в выпадающем списке "Тип мероприятия"
    private final By danceEventType = By.xpath(".//span[contains(text(),' Танцевальный вечер, бал ')]");
    //"Фестиваль" в выпадающем списке "Тип мероприятия"
    private final By festivalEventType = By.xpath(".//span[contains(text(),' Фестиваль ')]");
    //"Фольклорный праздник, народные гуляния" в выпадающем списке "Тип мероприятия"
    private final By folkEventType = By.xpath(".//span[contains(text(),' Фольклорный праздник, народные гуляния ')]");
    //"Викторина" в выпадающем списке "Тип мероприятия"
    private final By quizEventType = By.xpath(".//span[contains(text(),' Викторина ')]");
    //"Игра, игровая программа" в выпадающем списке "Тип мероприятия"
    private final By playEventType = By.xpath(".//span[contains(text(),' Игра, игровая программа ')]");
    //"Квест" в выпадающем списке "Тип мероприятия"
    private final By questEventType = By.xpath(".//span[contains(text(),' Квест ')]");
    //"Конкурс, соревнование" в выпадающем списке "Тип мероприятия"
    private final By competitionEventType = By.xpath(".//span[contains(text(),' Конкурс, соревнование ')]");
    //"Прослушивание, смотр" в выпадающем списке "Тип мероприятия"
    private final By auditionEventType = By.xpath(".//span[contains(text(),' Прослушивание, смотр ')]");
    //"Флэшмоб" в выпадающем списке "Тип мероприятия"
    private final By flashMobEventType = By.xpath(".//span[contains(text(),' Флэшмоб ')]");

    //Поле "Направленность мероприятия"
    private final By focusedEventField = By.xpath("//span[contains(text(),'Направленность мероприятия')]/ancestor::div[3]//input");
    //"Патриотическое" в выпадающем списке "Направленность мероприятия"
    private final By patrioticFocusedEvent = By.xpath(".//span[contains(text(),' Патриотическое ')]");
    //"Антитеррор" в выпадающем списке "Направленность мероприятия"
    private final By antiTerrorFocusedEvent = By.xpath(".//span[contains(text(),' Антитеррор ')]");
    //"Спортивное, пропаганда здорового образа жизни" в выпадающем списке "Направленность мероприятия"
    private final By sportFocusedEvent = By.xpath(".//span[contains(text(),' Спортивное, пропаганда здорового образа жизни ')]");
    //"Профилактика правонарушений среди несовершеннолетних" в выпадающем списке "Направленность мероприятия"
    private final By crimePreventionFocusedEvent = By.xpath(".//span[contains(text(),' Профилактика правонарушений среди несовершеннолетних ')]");
    //"Просветительское" в выпадающем списке "Направленность мероприятия"
    private final By educationalFocusedEvent = By.xpath(".//span[contains(text(),' Просветительское ')]");
    //"Антинаркотическое" в выпадающем списке "Направленность мероприятия"
    private final By antiDrugFocusedEvent = By.xpath(".//span[contains(text(),' Антинаркотическое ')]");
    //"Сохранение семейных ценностей" в выпадающем списке "Направленность мероприятия"
    private final By familyFocusedEvent = By.xpath(".//span[contains(text(),' Сохранение семейных ценностей ')]");
    //"Культурно-досуговое" в выпадающем списке "Направленность мероприятия"
    private final By culturalFocusedEvent = By.xpath(".//span[contains(text(),' Культурно-досуговое ')]");

    //Радиокнопка "Нет" в "Мероприятие относится к ежегодным праздникам?"
    private final By isHolidayEventNoRadioButton = By.xpath("//label[contains(text(),'Нет')]");
    //Поле "Дата начала"
    private final By startsDateField = By.xpath("//input[@name='startDate']");
    //Поле "Время начала"
    private final By startsTimeField = By.xpath("//input[@name='startTime']");
    //Поле "Дата окончания"
    private final By endsDateField = By.xpath("//input[@name='endDate']");
    //Поле "Время окончания"
    private final By endsTimeField = By.xpath("//input[@name='endTime']");

    //Поле "Запланированное число посетителей"
    private final By audienceAmountField = By.xpath("//input[@name='numberOfVisitors']");
    //Поле "Краткое описание"
    private final By briefDescriptionField = By.xpath("//textarea[@name='shortDescription']");
    //Поле "Полное описание"
    private final By fullDescriptionField = By.xpath("//textarea[@name='description']");


    //Также можно было сократить количество локаторов для "Тегов". Например "//span[contains(text(),'" + actualEventType + "')]" и принимать часть значения 'actualEventType' из теста, так как "теги" определяются в зависимости от 'actualEventType'.


    //Поле "Теги"
    private final By tagsField = By.xpath("//span[contains(text(),'Теги')]/ancestor::div[3]/div/div/input");
    //"концерты" в выпадающем списке "Теги"
    private final By concertTag = By.xpath(".//span[contains(text(),' концерты ')]");
    //"мастер-классы" в выпадающем списке "Теги"
    private final By masterClassTag = By.xpath(".//span[contains(text(),' мастер-классы ')]");
    //"просмотры фильмов" в выпадающем списке "Теги"
    private final By cinemaTag = By.xpath(".//span[contains(text(),' просмотры фильмов ')]");
    //"игровые программы" в выпадающем списке "Теги"
    private final By playTag = By.xpath(".//span[contains(text(),' игровые программы ')]");
    //"спектакли" в выпадающем списке "Теги"
    private final By performanceTag = By.xpath(".//span[contains(text(),' спектакли ')]");
    //"творческие вечера" в выпадающем списке "Теги"
    private final By meetTag = By.xpath(".//span[contains(text(),' творческие вечера ')]");
    //"танцевальные вечера" в выпадающем списке "Теги"
    private final By danceTag = By.xpath(".//span[contains(text(),' танцевальные вечера ')]");
    //"выставки" в выпадающем списке "Теги"
    private final By expositionTag = By.xpath(".//span[text()=' выставки ']");
    //"фестивали" в выпадающем списке "Теги"
    private final By festivalTag = By.xpath(".//span[contains(text(),' фестивали ')]");
    //"квесты" в выпадающем списке "Теги"
    private final By questTag = By.xpath(".//span[contains(text(),' квесты ')]");
    //"экскурсии" в выпадающем списке "Теги"
    private final By excursionTag = By.xpath(".//span[contains(text(),' экскурсии ')]");
    //"лекции" в выпадающем списке "Теги"
    private final By lectureTag = By.xpath(".//span[contains(text(),' лекции ')]");
    //"конкурсы" в выпадающем списке "Теги"
    private final By competitionTag = By.xpath(".//span[contains(text(),' конкурсы ')]");
    //"спорт" в выпадающем списке "Теги"
    private final By sportTag = By.xpath(".//span[contains(text(),' спорт ')]");
    //"фольклорные праздники" в выпадающем списке "Теги"
    private final By folkTag = By.xpath(".//span[contains(text(),' фольклорные праздники ')]");
    //"комплексные программы мероприятий" в выпадающем списке "Теги"
    private final By complexTag = By.xpath(".//span[contains(text(),' комплексные программы мероприятий ')]");
    //"викторины" в выпадающем списке "Теги"
    private final By quizTag = By.xpath(".//span[contains(text(),' викторины ')]");
    //"акции" в выпадающем списке "Теги"
    private final By promotionTag = By.xpath("(.//span[contains(text(),' акции ')] )[2]");
    //"книги" в выпадающем списке "Теги"
    private final By literaryReadingTag = By.xpath(".//span[text()=' книги ']");
    //"день открытых дверей" в выпадающем списке "Теги"
    private final By openDayTag = By.xpath(".//span[contains(text(),' день открытых дверей ')]");
    //"прослушивания" в выпадающем списке "Теги"
    private final By auditionTag = By.xpath(".//span[contains(text(),' прослушивания ')]");
    //"флешмобы" в выпадающем списке "Теги"
    private final By flashMobTag = By.xpath(".//span[contains(text(),' флешмобы ')]");
    //"праздники" в выпадающем списке "Теги"
    private final By holidayTag = By.xpath(".//span[text()=' праздники ']");

    //Радиокнопка "Не планируется" в "Планируется ли присутствие СМИ"
    private final By isMediaPlanedNoRadioButton = By.xpath("//input[@name='smi']/ancestor::div[1]/label[contains(text(), 'Не планируется')]");
    //Радиокнопка "Не планируется" в "Планируется ли проведение PR кампании"
    private final By isPRCompanyNoRadioButton = By.xpath("//input[@name='prCampaignPlanned']/ancestor::div[1]/label[contains(text(), 'Не планируется')]");
    //Радиокнопка "Не доступно" в "Доступность мероприятия для лиц с ОВЗ"
    private final By isInvalidNoRadioButton = By.xpath("//label[contains(text(), 'Не доступно')]");

    //Кнопка "Добавить площадку"
    private final By addLocationButton = By.xpath("//button[contains(text(),' Добавить площадку ')]");
    //Поле "Тип местоположения"
    private final By typeLocationField = By.xpath("//span[contains(text(),'Тип местоположения')]/ancestor::div[3]/div/div[@class='input-field bottom untouched pristine required changed']");
    //"На площадке учреждения" в выпадающем списке "Тип местоположения"
    private final By onTheSiteOfInstituteLocation = By.xpath(".//span[contains(text(),' На площадке учреждения ')]");
    //"Выездное" в выпадающем списке "Тип местоположения"
    private final By outdoorLocation = By.xpath("//span/span[contains(text(),' Выездное ')]");
    //Поле "Здание"
    private final By houseAddressField = By.xpath("//span[contains(text(),'Здание')]/ancestor::div[3]/div/div/input");
    //"Василия Ботылёва, д. 43" в выпадающем списке "Здание"
    private final By houseAddressCultureCenter = By.xpath("//span[contains(text(),' 121500, г. Москва, улица Василия Ботылева, д. 43 ')]");
    //"Набережная, д. 19" в выпадающем списке "Здание"
    private final By houseAddressRiverside = By.xpath("//span[contains(text(),' 121500, г. Москва, поселок Рублево, улица Набережная, д. 19 ')]");
    //"Закрытая" радиокнопка в "Вид площадки"
    private final By closedRadioButton = By.xpath("//label[contains(text(), 'Закрытая')]");
    //Поле "Адрес" при выездном
    private final By outdoorAddressLocation = By.xpath("//span[contains(text(),'Адрес')]/ancestor::div[3]/div/div/input");
    //"Василия Ботылёва, д. 14" в выпадающем списке "Адрес"
    private final By outdoorAddress = By.xpath("//span[contains(text(),' Российская Федерация, город Москва, внутригородская территория муниципальный округ Кунцево, улица Василия Ботылёва, дом 14 ')]");

    //Поле "Возраст участников"
    private final By ageLimitField = By.xpath("//span[contains(text(),'Возрастной ценз участников мероприятия ')]/ancestor::div[3]/div[@class='select-wrapper']/div/input");
    //"18+" в выпадающем списке "Возраст участников"
    private final By eighteenAgeLimit = By.xpath("//span[contains(text(),'18+')]");
    //"16+" в выпадающем списке "Возраст участников"
    private final By sixteenAgeLimit = By.xpath("//span[contains(text(),'16+')]");
    //"6+" в выпадающем списке "Возраст участников"
    private final By sixAgeLimit = By.xpath("//span[text()=' 6+ ']");
    //"12+" в выпадающем списке "Возраст участников"
    private final By twelveAgeLimit = By.xpath("//span[contains(text(),'12+')]");
    //"0+" в выпадающем списке "Возраст участников"
    private final By zeroAgeLimit = By.xpath("//span[text()=' 0+ ']");

    //Поле "От" в "Возраст участников"
    private final By ageFrom = By.xpath("//input[@name='age_fromAge']");
    //Поле "До" в "Возраст участников"
    private final By ageTo = By.xpath("//input[@name='age_toAge']");

    //Чекбокс "Дети 0-3" в "Возраст участников"
    private final By childZeroThreeCheckbox = By.xpath("//input[@name='age_targetAudienceId_0_name']");
    //Чекбокс "Дошкольники 3-6" в "Возраст участников"
    private final By preschoolersThreeSixCheckbox = By.xpath("//input[@name='age_targetAudienceId_1_name']");
    //Чекбокс "Школьники младших классов 7-10" в "Возраст участников"
    private final By primarySevenTenCheckbox = By.xpath("//input[@name='age_targetAudienceId_2_name']");
    //Чекбокс "Школьники средних классов 10-14" в "Возраст участников"
    private final By middleTenFourteenCheckbox = By.xpath("//input[@name='age_targetAudienceId_3_name']");
    //Чекбокс "Школьники старших классов 14-18" в "Возраст участников"
    private final By highFourteenEighteenCheckbox = By.xpath("//input[@name='age_targetAudienceId_4_name']");
    //Чекбокс "Студенты 18-22" в "Возраст участников"
    private final By studentsEighteenTwentyTwoCheckbox = By.xpath("//input[@name='age_targetAudienceId_5_name']");
    //Чекбокс "Молодежь 23-35" в "Возраст участников"
    private final By youthTwentyThreeThirtyFiveCheckbox = By.xpath("//input[@name='age_targetAudienceId_6_name']");
    //Чекбокс "Взрослые 35-60" в "Возраст участников"
    private final By adultsThirtyFiveSixtyCheckbox = By.xpath("//input[@name='age_targetAudienceId_7_name']");
    //Чекбокс "Пенсионеры 60+" в "Возраст участников"
    private final By pensionersSixtyPlusCheckbox = By.xpath("//input[@name='age_targetAudienceId_8_name']");

    //Поле "Ответственное лицо"
    private final By responsiblePersonField = By.xpath("//span[contains(text(),'Ответственное лицо')]/ancestor::div[3]/div/div/input");
    //Выбрать ответственное лицо в "Ответственное лицо"
    private final By selectResponsiblePerson = By.xpath("//span[contains(text(),'" + responsiblePerson + "')]");
    //Кнопка "Добавить мероприятие"
    private final By addEventButtonInEventPage = By.xpath("//button[contains(text(),'Добавить мероприятие')]");

    //Кнопка "Запланировать"
    private final By planEventButton = By.xpath("//button[contains(text(),'Запланировать')]");
    //Кнопка "Утвердить"
    private final By approveEventButton = By.xpath("//button[contains(text(),'Утвердить')]");
    //Кнопка "Удалить" не отображается*
    private final By deleteEventButton = By.xpath("//button[contains(text(),'Удалить')]");

    //Мапа типов мероприятий
    private final Map<String, By[]> eventTypeMap = Map.ofEntries(
            Map.entry("концерт", new By[]{concertFormat, concertEventType}),
            Map.entry("мастер класс", new By[]{educationFormat, masterClassEventType}),
            Map.entry("просмотр фильмов", new By[]{concertFormat, cinemaEventType}),
            Map.entry("игровая программа", new By[]{playBasedFormat, playEventType}),
            Map.entry("спектакль", new By[]{concertFormat, performanceEventType}),
            Map.entry("встреча, творческий вечер", new By[]{publicSpeakingFormat, meetEventType}),
            Map.entry("танцевальный вечер, бал", new By[]{complexEvenFormat, danceEventType}),
            Map.entry("выставка", new By[]{expositionFormat, expositionEventType}),
            Map.entry("фестиваль", new By[]{complexEvenFormat, festivalEventType}),
            Map.entry("квест", new By[]{playBasedFormat, questEventType}),
            Map.entry("экскурсия", new By[]{excursionFormat, excursionEventType}),
            Map.entry("лекция", new By[]{publicSpeakingFormat, lectureEventType}),
            Map.entry("конкурс, соревнование", new By[]{playBasedFormat, competitionEventType}),
            Map.entry("спортивное", new By[]{complexEvenFormat, sportEventType}),
            Map.entry("фольклорный праздник, народные гуляния", new By[]{complexEvenFormat, folkEventType}),
            Map.entry("комплексное мероприятие, тематическая программа", new By[]{complexEvenFormat, complexEventType}),
            Map.entry("викторина", new By[]{playBasedFormat, quizEventType}),
//            Map.entry("праздник двора", new By[]{complexEvenFormat, streetPromotionEventType}), //У нас в учреждении нет такого типа мероприятий, но если Вам нужно - уберите "//"
            Map.entry("акция", new By[]{complexEvenFormat, promotionEventType}),
            Map.entry("литературные чтения", new By[]{concertFormat, literaryReadingEventType}),
            Map.entry("день открытых дверей", new By[]{complexEvenFormat, openDayEventType}),
            Map.entry("прослушивание, смотр", new By[]{playBasedFormat, auditionEventType}),
            Map.entry("флэшмоб", new By[]{playBasedFormat, flashMobEventType}),
            Map.entry("праздник, праздничная программа", new By[]{complexEvenFormat, holidayEventType})
    );

    //Мапа направленностей мероприятий
    private final Map<String, By> eventFocusedMap = Map.ofEntries(
            Map.entry("культурно-досуговое", culturalFocusedEvent),
            Map.entry("спортивное", sportFocusedEvent),
            Map.entry("патриотическое", patrioticFocusedEvent),
            Map.entry("антитеррор", antiTerrorFocusedEvent),
            Map.entry("профилактика правонарушений", crimePreventionFocusedEvent),
            Map.entry("антинаркотическое", antiDrugFocusedEvent),
            Map.entry("просветительское", educationalFocusedEvent),
            Map.entry("сохранение семейных ценностей", familyFocusedEvent)
    );

    //Мапа тегов мероприятий
    private final Map<String, By> eventTagMap = Map.ofEntries(
            Map.entry("концерт", concertTag),
            Map.entry("мастер", masterClassTag),
            Map.entry("просмотр", cinemaTag),
            Map.entry("игров", playTag),
            Map.entry("спектакл", performanceTag),
            Map.entry("творческ", meetTag),
            Map.entry("танцевальн", danceTag),
            Map.entry("выставк", expositionTag),
            Map.entry("фестивал", festivalTag),
            Map.entry("квест", questTag),
            Map.entry("экскурси", excursionTag),
            Map.entry("лекци", lectureTag),
            Map.entry("конкурс", competitionTag),
            Map.entry("спорт", sportTag),
            Map.entry("фольклорн", folkTag),
            Map.entry("комплексн", complexTag),
            Map.entry("викторин", quizTag),
//            Map.entry("праздник", streetPromotionTag), //У нас в учреждении не используется данный тег, но если Вам нужно - уберите "//"
            Map.entry("акци", promotionTag),
            Map.entry("литературные чтения", literaryReadingTag),
            Map.entry("день открытых дверей", openDayTag),
            Map.entry("прослушивание, смотр", auditionTag),
            Map.entry("флэшмоб", flashMobTag),
            Map.entry("праздник, праздничная программа", holidayTag)
    );

    //Мапа возрастных ограничений мероприятий
    private final Map<String, By> ageLimitMap = Map.of(
            "0+", zeroAgeLimit,
            "6+", sixAgeLimit,
            "12+", twelveAgeLimit,
            "16+", sixteenAgeLimit,
            "18+", eighteenAgeLimit
    );

    @Step("Дождаться загрузки поля 'Наименование мероприятия'")
    public void waitEventNameField() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(eventNameField));
    }

    @Step("Ввести название, выбрать ОКЦ ЗАО и Рублёво")
    public void setOrganization(String eventName) throws InterruptedException {
        Thread.sleep(1000);
        driver.findElement(eventNameField).click();
        driver.findElement(eventNameField).sendKeys(eventName);
        Thread.sleep(800);
        driver.findElement(organizationNameField).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(organizationNameOkcZao)).click();
        driver.findElement(organizationBranch).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(organizationBranchRublevo)).click();
    }

    @Step("Выбрать ГЗ, объём финансирования 0, организатор, бесплатное")
    public void setFinancing() {
        driver.findElement(financingField).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(financingStateTask)).click();
        driver.findElement(financingAmountField).click();
        driver.findElement(financingAmountField).sendKeys("0");
        driver.findElement(organizerStatusCheckbox).click();
        driver.findElement(freeStatusRadioButton).click();
    }

    @Step("Выбрать формат и тип мероприятия")
    public void setEventTypeAndEventFormat(String actualEventType) {
        String eventType = actualEventType.toLowerCase().trim();
        if (eventTypeMap.containsKey(eventType)) {
            By[] locators = eventTypeMap.get(eventType);
            By formatLoc = locators[0];
            By typeLoc = locators[1];

            //Выбор формата в соответствии с таблицей
            driver.findElement(formatEventField).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(formatLoc)).click();

            //Выбор типа в соответствии с таблицей
            driver.findElement(eventTypeField).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(typeLoc)).click();

        } else {
            throw new RuntimeException("Формат мероприятия '" + actualEventType + "' не описан в системе.");
        }
    }

    @Step("Выбрать направленность мероприятия и убрать фокус")
    public void setFocusedEvent(String actualFocusedEvent) {
        String focusedEvent = actualFocusedEvent.toLowerCase().trim();
        if (eventFocusedMap.containsKey(focusedEvent)) {
            By targetLocator = eventFocusedMap.get(focusedEvent);
            driver.findElement(focusedEventField).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(targetLocator)).click();
            driver.findElement(freeStatusRadioButton).click();
        } else {
            throw new RuntimeException("Направленность '" + actualFocusedEvent + "' не найдена в eventFocusedMap.");
        }
    }

    @Step("Нажать чекбокс и назначить дату и время")
    public void setCheckboxDateAndTime(String startsDate, String startsTime, String currentEventType) throws InterruptedException {
        String finalStartsDate;
        String endsDate;

        if (currentEventType.toLowerCase().contains("выставка")) {
            //Если ВЫСТАВКА, то берем диапазон и делим на 2 даты
            if (startsDate.contains("-")) {
                String[] dates = startsDate.split("-");
                finalStartsDate = dates[0].trim();
                endsDate = dates[1].trim();
            } else {
                finalStartsDate = startsDate;
                endsDate = startsDate; //Если нет тире, дублируем дату
            }
        } else {
            //Если не ВЫСТАВКА, то берем только первую дату, а дату окончания приравниваем
            if (startsDate.contains("-")) {
                finalStartsDate = startsDate.split("-")[0].trim();
            } else {
                finalStartsDate = startsDate;
            }
            endsDate = finalStartsDate;
        }

        String cleanStartsDate = finalStartsDate.replace(".", "").replace(":", "");
        String cleanEndsDate = endsDate.replace(".", "").replace(":", "");

        LocalTime time = LocalTime.parse(startsTime);
        LocalTime plusOneHour = time.plusHours(1);

        String cleanStartsTime = time.format(DateTimeFormatter.ofPattern("HHmm"));
        String endsTime = plusOneHour.format(DateTimeFormatter.ofPattern("HHmm"));

        driver.findElement(isHolidayEventNoRadioButton).click();
        Thread.sleep(600);
        driver.findElement(startsDateField).click();
        driver.findElement(startsDateField).sendKeys(cleanStartsDate);
        driver.findElement(startsTimeField).click();
        driver.findElement(startsTimeField).sendKeys(cleanStartsTime);

        Thread.sleep(600);
        driver.findElement(endsDateField).click();
        driver.findElement(endsDateField).sendKeys(cleanEndsDate);

        driver.findElement(endsTimeField).click();
        driver.findElement(endsTimeField).sendKeys(endsTime);
    }

    @Step("Заполнить количество людей и описания")
    public void setAudienceAmountAndDescriptions(String audienceAmount, String briefDescription, String fullDescription) {
        driver.findElement(audienceAmountField).click();
        driver.findElement(audienceAmountField).sendKeys(audienceAmount);
        driver.findElement(briefDescriptionField).click();
        driver.findElement(briefDescriptionField).sendKeys(briefDescription);
        driver.findElement(fullDescriptionField).click();
        driver.findElement(fullDescriptionField).sendKeys(fullDescription);
    }

    @Step("Выбрать тег")
    public void setTag(String actualEventType) {
        String eventType = actualEventType.toLowerCase().trim();
        Optional<String> matchedKey = eventTagMap.keySet().stream()
                .filter(eventType::contains)
                .findFirst();

        if (matchedKey.isPresent()) {
            String keyToType = matchedKey.get();
            By targetLocator = eventTagMap.get(matchedKey.get());
            driver.findElement(tagsField).sendKeys(keyToType);
            wait.until(ExpectedConditions.visibilityOfElementLocated(targetLocator)).click();
        } else {
            throw new RuntimeException("Тег '" + actualEventType + "' не найдена в eventTagMap.");
        }
    }

    @Step("Нажать 3 радиокнопки")
    public void setRadioButtons() {
        driver.findElement(isMediaPlanedNoRadioButton).click();
        driver.findElement(isPRCompanyNoRadioButton).click();
        driver.findElement(isInvalidNoRadioButton).click();
    }

    @Step("Назначить место проведения")
    public void setLocation(String address) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.findElement(addLocationButton).click();
        driver.findElement(typeLocationField).click();

        switch (address) {
            case "Василия Ботылева, д. 43":
                driver.findElement(onTheSiteOfInstituteLocation).click();
                driver.findElement(houseAddressField).click();
                driver.findElement(houseAddressField).sendKeys(address);
                wait.until(ExpectedConditions.visibilityOfElementLocated(houseAddressCultureCenter)).click();
                break;
            case "Набережная, д. 19":
                driver.findElement(onTheSiteOfInstituteLocation).click();
                driver.findElement(houseAddressField).click();
                driver.findElement(houseAddressField).sendKeys(address);
                wait.until(ExpectedConditions.visibilityOfElementLocated(houseAddressRiverside)).click();
                break;
            case "Василия Ботылева, дом 14":
                driver.findElement(outdoorLocation).click();
                driver.findElement(outdoorAddressLocation).click();
                driver.findElement(outdoorAddressLocation).sendKeys(address);
                wait.until(ExpectedConditions.visibilityOfElementLocated(outdoorAddress)).click();
                break;
            default:
                System.out.println("Такой адрес '" + address + "' Никита не предусмотрел :( Пожалуйста, добавь это мероприятие вручную (и убери его из диапазона сверху вкладки 'addEventsToIasDecTest')");
                break;
        }
        driver.findElement(closedRadioButton).click();
    }

    @Step("Установить возрастное ограничение")
    public void setAgeLimit(String ageLimit) {
        String cleanAge = ageLimit.trim();

        if (ageLimitMap.containsKey(cleanAge)) {
            By targetLocator = ageLimitMap.get(cleanAge);

            driver.findElement(ageLimitField).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(targetLocator)).click();
        } else {
            throw new RuntimeException("Возрастной ценз '" + ageLimit + "' не найден в ageLimitMap");
        }
    }

    @Step("Выбрать возрастную категорию на основе данных из таблицы")
    public void selectAgeCategory(String child, String youth, String adult, String ageLimit) {
        driver.findElement(ageFrom).click();
        driver.findElement(ageFrom).sendKeys(ageLimit);
        driver.findElement(ageTo).click();
        if (!child.isEmpty() && ageLimit.equals("0+")) {
            driver.findElement(ageTo).sendKeys("10");
            driver.findElement(childZeroThreeCheckbox).click();
            driver.findElement(preschoolersThreeSixCheckbox).click();
            driver.findElement(primarySevenTenCheckbox).click();
        } else if (!child.isEmpty() && ageLimit.equals("6+")) {
            driver.findElement(ageTo).sendKeys("14");
            driver.findElement(preschoolersThreeSixCheckbox).click();
            driver.findElement(primarySevenTenCheckbox).click();
            driver.findElement(middleTenFourteenCheckbox).click();
        } else if (!youth.isEmpty()) {
            driver.findElement(ageTo).sendKeys("35");
            driver.findElement(highFourteenEighteenCheckbox).click();
            driver.findElement(studentsEighteenTwentyTwoCheckbox).click();
            driver.findElement(youthTwentyThreeThirtyFiveCheckbox).click();
        } else if (!adult.isEmpty()) {
            driver.findElement(ageTo).sendKeys("99");
            driver.findElement(adultsThirtyFiveSixtyCheckbox).click();
            driver.findElement(pensionersSixtyPlusCheckbox).click();
        } else {
            throw new RuntimeException("Ошибка: Все возрастные категории пусты");
        }
    }

    @Step("Выбрать ответственно лицо и нажать кнопку 'Добавить мероприятие'")
    public void setResponsiblePerson() throws InterruptedException {
        driver.findElement(responsiblePersonField).sendKeys(responsiblePerson);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(selectResponsiblePerson)).click();
        Thread.sleep(1000);
        driver.findElement(addEventButtonInEventPage).click();
    }

    @Step("Нажать все оставшиеся кнопки")
    public void finishAddingEvent() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(planEventButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(approveEventButton)).click();
        boolean deleteEventButtonIsNotVisible = wait.until(ExpectedConditions.invisibilityOfElementLocated(deleteEventButton));
        if (!deleteEventButtonIsNotVisible) {
            throw new AssertionError("Элемент " + deleteEventButton + " все еще отображается на странице! Мероприятие не добавлено :(");
        }
    }
}