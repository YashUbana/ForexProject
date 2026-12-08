package utils;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;

public class ExcelUtil {

    public static Object[][] getTestData(String filePath, String sheetName) {
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = WorkbookFactory.create(fis)) {

                 Sheet sheet = workbook.getSheet(sheetName);
                 int rowCount = sheet.getLastRowNum();
                 int colCount = sheet.getRow(0).getLastCellNum();

                 Object[][] data = new Object[rowCount][colCount];
                 DataFormatter formatter = new DataFormatter();

                 for (int i = 1; i<=rowCount; i++) {
                     Row row = sheet.getRow(i);

                     for (int j = 0; j < colCount; j++) {
                         Cell cell = (row == null) ? null : row.getCell(j);
                         data[i - 1][j] = formatter.formatCellValue(cell);

                     }
                 }
                 return data;

        }catch (Exception e) {
                 throw new RuntimeException("Failed to read file at"+filePath , e);
        }

    }
}
