import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.sheets.v4.Sheets;
import com.google.api.services.sheets.v4.SheetsScopes;
import com.google.api.services.sheets.v4.model.ValueRange;
import com.google.auth.http.HttpCredentialsAdapter;
import com.google.auth.oauth2.GoogleCredentials;
import io.github.cdimascio.dotenv.Dotenv;

import java.io.FileInputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.*;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class SheetData {

    Dotenv dotenv = Dotenv.load();
    String tableId = dotenv.get("TABLE_ID");
    String userDataPath = dotenv.get("USER_DATA_PATH");
    Sheets service;

    public List<Map<String, String>> getSheetData(String range) throws IOException, GeneralSecurityException {

        GoogleCredentials credentials = GoogleCredentials.fromStream(new FileInputStream(userDataPath))
                .createScoped(Collections.singleton(SheetsScopes.SPREADSHEETS));

        service = new Sheets.Builder(
                GoogleNetHttpTransport.newTrustedTransport(),
                GsonFactory.getDefaultInstance(),
                new HttpCredentialsAdapter(credentials))
                .setApplicationName("TestCopyLineFromSheet")
                .build();

        ValueRange response = service.spreadsheets().values()
                .get(tableId, range)
                .execute();

        List<List<Object>> sheetValues = response.getValues();
        List<Map<String, String>> finalResult = new ArrayList<>();

        if (sheetValues == null || sheetValues.isEmpty()) return finalResult;

        //Нельзя оставлять пустые ячейки
        int currentRowIndex = 0;
        for (List<Object> row : sheetValues) {
            if (IntStream.of(0, 1, 2, 17, 18, 19, 20, 21, 22, 23).anyMatch(i -> getSafe(row, i).isEmpty())) {
                throw new RuntimeException("Ошибка в строке индекса " + currentRowIndex + ": Пустое обязательное поле в A-C или R-X");
            }

            if (IntStream.of(3, 4, 5).allMatch(i -> getSafe(row, i).isEmpty())) {
                throw new RuntimeException("Ошибка в строке индекса " + currentRowIndex + ": Не заполнено название мероприятия (столбцы D, E, F)");
            }

            if (IntStream.of(11, 12, 13).allMatch(i -> getSafe(row, i).isEmpty())) {
                throw new RuntimeException("Ошибка в строке индекса " + currentRowIndex + ": Не указан возраст (столбцы L, M, N)");
            }

            Map<String, String> allRowsDataFromRange = new LinkedHashMap<>();

            //Порядковый номер в таблице, дата и время
            allRowsDataFromRange.put("number", getSafe(row, 0));
            allRowsDataFromRange.put("date", getSafe(row, 1));
            allRowsDataFromRange.put("time", getSafe(row, 2));

            //Выбор одного мероприятия из трёх столбцов D, E, F (в таблице должен быть заполнен только один из столбцов)
            String eventName = Stream.of(getSafe(row, 3), getSafe(row, 4), getSafe(row, 5))
                    .filter(s -> !s.isEmpty())
                    .findFirst()
                    .orElse("");

            if (!eventName.isEmpty()) {
                allRowsDataFromRange.put("cultureEvent", eventName);
            }

            //Возраста в столбцах L, M, N
            String childAmount = getSafe(row, 11), youthAmount = getSafe(row, 12), adultsAmount = getSafe(row, 13);
            allRowsDataFromRange.put("childAmount", childAmount);
            allRowsDataFromRange.put("youthAmount", youthAmount);
            allRowsDataFromRange.put("adultsAmount", adultsAmount);

            //Остальные столбцы
            allRowsDataFromRange.put("typeOfEvent", getSafe(row, 17));
            allRowsDataFromRange.put("focusEvent", getSafe(row, 18));
            allRowsDataFromRange.put("ageLimit", getSafe(row, 23));
            allRowsDataFromRange.put("audienceAmount", getSafe(row, 19));
            allRowsDataFromRange.put("briefDescription", getSafe(row, 20));
            allRowsDataFromRange.put("fullDescription", getSafe(row, 21));
            allRowsDataFromRange.put("address", getSafe(row, 22));

            finalResult.add(allRowsDataFromRange);
            currentRowIndex++;
        }
        return finalResult;
    }

    private String getSafe(List<Object> row, int index) {
        if (index < row.size() && row.get(index) != null) {
            return row.get(index).toString().trim();
        }
        return "";
    }

    //Добавление статуса "Утверждено" в таблице
    public void updateStatusToApproved(String range, int rowIndex) throws IOException {
        String sheetName = range.contains("!") ? range.split("!")[0] : "";

        int startRow = Integer.parseInt(range.replaceAll(".*!?[A-Z]+([0-9]+):.*", "$1"));
        int targetRow = startRow + rowIndex;

        String cellAddress = sheetName + "!Y" + targetRow;

        ValueRange body = new ValueRange()
                .setValues(Collections.singletonList(Collections.singletonList("Утверждено")));

        service.spreadsheets().values()
                .update(tableId, cellAddress, body)
                .setValueInputOption("USER_ENTERED")
                .execute();
    }
}