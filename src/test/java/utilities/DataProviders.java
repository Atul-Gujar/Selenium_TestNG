package utilities;

import org.testng.annotations.DataProvider;

import java.io.IOException;

public class DataProviders {

    @DataProvider(name = "LoginData")
    public String[][] getAllData() throws IOException {
       // String path = System.getProperty("user.dir")+"\\testData\\Userdata1.xlsx";
    	String path = ".\\testData\\Userdata1.xlsx";
        XLUtility xl = new XLUtility(path);

        int rowNum = xl.getRowCount("Sheet1");
        int colNum = xl.getCellCount("Sheet1", 1)-2;
        System.out.println(rowNum+"  "+colNum);

        String[][] loginData = new String[rowNum][colNum];

        for (int i = 1; i <= rowNum; i++) {
            for (int j = 0; j < colNum; j++) {
                loginData[i - 1][j] = xl.getCellData("Sheet1", i, j);
            }
        }
             
        for (String[] row : loginData) {
            System.out.println(java.util.Arrays.toString(row));
        }

        return loginData;
    }
    
    @DataProvider(name = "LoginData1")
    public static String[][] getLoginData() {
        String[][] data = {
            { "abcvfg@gmail.com", "abcdefgh", "valid" },
            { "abcvfg1@gmail.com", "sharad", "invalid" },
            { "abcvfg2@gmail.com", "leela", "invalid" }
        };
        return data;
    }

}