package com.oranageHRM.utility;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
//import org.testng.annotations.*;

import org.testng.annotations.DataProvider;

public class DataProviders {

		private static final String FILE_PATH = System.getProperty("user.dir")+"/src/test/resources/TestData/TestData.xlsx";
		
		@DataProvider(name = "validLoginData")
		public static Object[][] validLogindata() throws FileNotFoundException, IOException{
		return getSheetData("validLoginData");
		} 		
		@DataProvider(name = "invalidLoginData")
		public static Object[][] invalidLogindata() throws FileNotFoundException, IOException{
		return getSheetData("invalidLoginData");
		}
		
		@DataProvider(name = "EmpVerification")
		public static Object[][] EmpVerification() throws FileNotFoundException, IOException{
		return getSheetData("EmpVerification");
		}
		private static Object [][] getSheetData(String Sheetname) throws FileNotFoundException, IOException{
			
			List <String[]>Sheetdata=ExcelReaderUtility.getSheetData(FILE_PATH, Sheetname);
			
			Object [][] data = new Object [Sheetdata.size()][Sheetdata.get(0).length];
			
			for (int i =0; i<Sheetdata.size();i++) {
				data [i] = Sheetdata.get(i);
				
				}
			return data;
		}
}
