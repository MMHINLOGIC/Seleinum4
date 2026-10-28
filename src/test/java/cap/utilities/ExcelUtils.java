package cap.utilities;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;

public class ExcelUtils {


    public static Map<String, String> getRowData(String filePath, String sheetName, int rowIndex) {
        Map<String, String> data = new HashMap<>();

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            System.out.println("Reading file: " + filePath);
            System.out.println("Reading sheet: " + sheetName);

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                System.out.println("Sheet not found: " + sheetName);
                return data;
            }

            Row header = sheet.getRow(0);
            Row row = sheet.getRow(rowIndex);

            if (header == null || row == null) {
                System.out.println("Header or row is null.");
                return data;
            }

            for (int i = 0; i < header.getLastCellNum(); i++) {
                Cell headerCell = header.getCell(i);
                Cell valueCell = row.getCell(i);

                if (headerCell == null) continue; // Skip if header is missing
                if (valueCell == null) continue;  // Skip if data cell is missing

                String key = headerCell.getStringCellValue().trim();
                String value = valueCell.getStringCellValue().trim();

                System.out.println("Key: " + key + ", Value: " + value);
                data.put(key, value);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return data;
    }

    public static void writeResponseToExcel(String filePath, String sheetName, int rowNum, int cellNum, String responseCode) {
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                sheet = workbook.createSheet(sheetName);
            }

            Row row = sheet.getRow(rowNum);
            if (row == null) {
                row = sheet.createRow(rowNum);
            }

            Cell cell = row.getCell(cellNum);
            if (cell == null) {
                cell = row.createCell(cellNum);
            }

            cell.setCellValue(responseCode); // Write status code or message

            // Write back to file
            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                workbook.write(fos);
            }

            System.out.println("Response written to Excel successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}
