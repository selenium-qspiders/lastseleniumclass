package com.lifeshield.utilities;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelLibrary 
{
	static String excel_path="./src/test/resources/testdata/LifeShield.xlsx";

	private static FileInputStream fis;
	private static Workbook wb;

	public static String getStringDataFromCell(String sheet, int row, int cell) throws IOException
	{
		fis=new FileInputStream(excel_path);
		wb=new XSSFWorkbook(fis);
		String data=wb.getSheet(sheet).getRow(row).getCell(cell).getStringCellValue();
		wb.close();
		fis.close();
		return data;
	}
}