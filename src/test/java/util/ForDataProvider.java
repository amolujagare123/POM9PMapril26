package util;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class ForDataProvider {

    public static Object[][] getMyData(String filePath,String sheetName) throws IOException {
        // 1. Read the file
        FileInputStream fis = new FileInputStream(filePath);

        // 2. create the Workbook Object
        XSSFWorkbook workbook = new XSSFWorkbook(fis);

        // 3. choose the sheet
        XSSFSheet sheet = workbook.getSheet(sheetName);

        // 4. count the active rows
        int rowCount = sheet.getPhysicalNumberOfRows();

        int colCount = sheet.getRow(0).getLastCellNum();

        Object[][] data = new Object[rowCount-1][colCount];

        for(int i=0 ; i<rowCount-1 ; i++)
        {
            XSSFRow row = sheet.getRow(i+1); // 1

            for (int j=0;j<colCount;j++) {
                XSSFCell cell = row.getCell(j);
                cell.setCellType(CellType.STRING);
                data[i][j] = cell.toString();
            }

        }


        return data;

    }
}
