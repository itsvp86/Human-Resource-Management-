package com.WebTesting;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {

    public static Object[][] getExcelData(String filePath, String sheetName) {
        Object[][] data = null;

        try {
            File f1 = new File(filePath);
            if (!f1.exists()) {
                System.out.println("Excel file not found: " + filePath);
                return new Object[0][0];
            }

            FileInputStream fs = new FileInputStream(f1);
            XSSFWorkbook wb = new XSSFWorkbook(fs);
            Sheet sheet = wb.getSheet(sheetName);

            int rows = sheet.getPhysicalNumberOfRows() - 1; // exclude header
            int cols = sheet.getRow(0).getLastCellNum();

            data = new Object[rows][cols];

            for (int i = 1; i <= rows; i++) { // start from 1 to skip header
                Row row = sheet.getRow(i);
                for (int j = 0; j < cols; j++) {
                    Cell cell = row.getCell(j);
                    if (cell == null)
                        data[i - 1][j] = "";
                    else {
                        cell.setCellType(CellType.STRING);
                        data[i - 1][j] = cell.getStringCellValue();
                    }
                }
            }

            wb.close();
            fs.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return data;
    }
}
