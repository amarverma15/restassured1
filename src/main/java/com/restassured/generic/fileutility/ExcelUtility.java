package com.restassured.generic.fileutility;

import java.io.FileInputStream;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {

	public String getDataFromExcel(String sheetName, int rowNum, int cellNum)
			throws EncryptedDocumentException, IOException {

		FileInputStream fis = new FileInputStream("./testdata/testScriptDatanew.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(sheetName).getRow(rowNum).getCell(cellNum).getStringCellValue();

		return data;
	}

	public int getRowCount(String sheetName) throws EncryptedDocumentException, IOException {

		FileInputStream fis = new FileInputStream("./testdata/testScriptDatanew.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		int rowCount = wb.getSheet(sheetName).getLastRowNum();
		return rowCount;
	}

	public void setDataIntoExcel(String sheetName, int rowNum, int cellNum, String data)
			throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("./testdata/testScriptDatanew.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		wb.getSheet(sheetName).getRow(rowNum).createCell(cellNum);
		FileOutputStream fos = new FileOutputStream("./testdata/testScriptDatanew.xlsx");
		wb.write(fos);
		wb.close();
	}

	// 3. Read Multiple Data
	public String[][] getMultipleDataFromExcel(String sheetName) throws IOException {

		FileInputStream fis = new FileInputStream("./testdata/testScriptDatanew.xlsx");
		Workbook wb = WorkbookFactory.create(fis);

		Sheet sheet = wb.getSheet(sheetName);

		if (sheet.getPhysicalNumberOfRows() == 0) {
			wb.close();
			fis.close();
			return new String[0][0];
		}

		int rowCount = sheet.getLastRowNum() + 1;
		int cellCount = 0;

		// Find maximum number of columns
		for (int i = 0; i < rowCount; i++) {
			Row row = sheet.getRow(i);

			if (row != null && row.getLastCellNum() > cellCount) {
				cellCount = row.getLastCellNum();
			}
		}

		String[][] data = new String[rowCount][cellCount];

		DataFormatter formatter = new DataFormatter();

		for (int i = 0; i < rowCount; i++) {
			Row row = sheet.getRow(i);

			for (int j = 0; j < cellCount; j++) {

				Cell cell = (row == null) ? null : row.getCell(j);

				data[i][j] = formatter.formatCellValue(cell);
			}
		}
		return data;
	}

	// 4. Write Multiple Data

	public void setMultipleDataIntoExcel(String sheetName, int rowNum, int cellNum, String[] data) throws IOException {

		FileInputStream fis = new FileInputStream("./testdata/testScriptDatanew.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		fis.close();

		Sheet sheet = wb.getSheet(sheetName);

		Row row = sheet.getRow(rowNum);

		if (row == null) {
			row = sheet.createRow(rowNum);
		}

		for (int i = 0; i < data.length; i++) {

			Cell cell = row.getCell(cellNum + i);

			if (cell == null) {
				cell = row.createCell(cellNum + i);
			}

			cell.setCellValue(data[i]);
		}

		FileOutputStream fos = new FileOutputStream("./testdata//testScriptDatanew.xlsx");

		wb.write(fos);

		fos.close();
		wb.close();
	}
}