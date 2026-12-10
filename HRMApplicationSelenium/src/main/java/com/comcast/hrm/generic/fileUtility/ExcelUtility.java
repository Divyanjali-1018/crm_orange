package com.comcast.hrm.generic.fileUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;

//import org.apache.poi.ss.usermodel.Row;
//import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;



public class ExcelUtility {
	
	public String getDataFromExcelFile(String sheetName,int rowNum,int cellNum) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./testData/testdata.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		String data=wb.getSheet(sheetName).getRow(rowNum).getCell(cellNum).getStringCellValue();
		wb.close();
		return data;	
	}
	
	public int getRowNum(String sheetName) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./testData/testdata.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		int lastrow=wb.getSheet(sheetName).getLastRowNum();
		return lastrow;
	}
//	public void getAllDataFromExcelFile(String sheetName) throws EncryptedDocumentException, IOException {
//		FileInputStream fis=new FileInputStream("./testData/testdata.xlsx");
//		Workbook wb=WorkbookFactory.create(fis);
//		Sheet sh=wb.getSheet(sheetName);
//		
//		for(int i=1;i<=sh.getLastRowNum();i++) {
//			Row row=sh.getRow(i);
//			for(int j=0;j<=row.getLastCellNum();j++) {
//				String value=row.getCell(j).getStringCellValue();
//				System.out.print(value+" ");
//			}
//			System.out.println();
//		}
//		wb.close();
//		
//	}
	public void writeDataToExcel(String sheetName,int rowNum,int cellNum,String value) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./testData/testdata.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Cell cell=wb.getSheet(sheetName).getRow(rowNum).getCell(cellNum);
		cell.setCellValue(value);
		
		FileOutputStream fos=new FileOutputStream("./testData/testdata.xlsx");
		wb.write(fos);
		wb.close();
			
	}
	
}
