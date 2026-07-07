package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelReader {

    public static Object[][] getTestData(String sheetName) {
        Object[][] data = null;
        try {
            String filePath = "src/test/resources/testdata.xlsx";
            FileInputStream fis = new FileInputStream(filePath);
            Workbook workbook = WorkbookFactory.create(fis);
            Sheet sheet = workbook.getSheet(sheetName);
            
            int rowCount = sheet.getLastRowNum(); // ഹെഡ്ഡർ ഒഴിവാക്കിയുള്ള റോ എണ്ണം
            int colCount = sheet.getRow(0).getLastCellNum();
            
            data = new Object[rowCount][colCount];
            DataFormatter formatter = new DataFormatter(); // എല്ലാ സെല്ലുകളെയും String ആക്കി മാറ്റാൻ

            for (int i = 0; i < rowCount; i++) {
                Row row = sheet.getRow(i + 1); // 1-ാമത്തെ റോ മുതൽ തുടങ്ങുന്നു (ഹെഡ്ഡർ സ്കിപ്പ് ചെയ്യാൻ)
                for (int j = 0; j < colCount; j++) {
                    Cell cell = row.getCell(j);
                    // എക്സലിലെ ഡാറ്റ റീഡ് ചെയ്ത് അറേയിലേക്ക് മാറ്റുന്നു
                    data[i][j] = formatter.formatCellValue(cell);
                }
            }
            workbook.close();
            fis.close();
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Excel ഫയൽ റീഡ് ചെയ്യാൻ പറ്റിയില്ല!");
        }
        return data;
    }
}