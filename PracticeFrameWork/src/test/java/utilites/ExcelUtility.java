package utilites;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ExcelUtility {

    FileInputStream fi;
    XSSFWorkbook workbook;
    XSSFSheet sheet;
    XSSFRow row;
    String path;
    XSSFCell cell;

    public ExcelUtility(String path){
        this.path=path;
    }
    public int getRowCount(String sheetname) throws IOException {
        fi = new FileInputStream(path);
        workbook= new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetname);
        int rowcount = sheet.getLastRowNum();
        workbook.close();
        fi.close();
        return rowcount;
    }

    public int getCellCount(String sheetname,int rownum) throws IOException {
        fi = new FileInputStream(path);
        workbook= new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetname);
        row =sheet.getRow(rownum);
        int cellCount =row.getLastCellNum();
        workbook.close();
        fi.close();
        return cellCount;
    }

    public  String getCellData(String path,String sheetname,int rownum,int colnum) throws IOException {
        fi = new FileInputStream(path);
        workbook= new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetname);
        row = sheet.getRow(rownum);
        cell = row.getCell(colnum);

        DataFormatter formatter = new DataFormatter();
        String data;
        try {
            data = formatter.formatCellValue(cell);
        }
        catch (Exception e){
            data="";
        }
        workbook.close();
        fi.close();
        return data;




    }



}
