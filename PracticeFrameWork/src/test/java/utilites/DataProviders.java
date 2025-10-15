package utilites;

import java.io.IOException;

public class DataProviders {


    @org.testng.annotations.DataProvider(name="LogInData")
    public String[][] getData() throws IOException {

        String path = System.getProperty("user.dir")+"\\testData\\TestDataFramework.xlsx";
        ExcelUtility excel = new ExcelUtility(path);
        int total_row_count = excel.getRowCount("Sheet1");
        int total_cell_count = excel.getCellCount("Sheet1",1);

        String logindata[][] = new String[total_row_count][total_cell_count];

        for(int r=1;r<=total_row_count;r++){

            for(int c=0;c<total_cell_count;c++){
               logindata[r-1][c]= excel.getCellData(path,"Sheet1",r,c);

            }
        }
        return logindata;
    }


}
