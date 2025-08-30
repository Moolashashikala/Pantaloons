package genericUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
  public String readDataFromExcelFile(String sheetname,int rownum, int colnum) throws EncryptedDocumentException, IOException {
	  FileInputStream fis = new FileInputStream("./src/test/resources/pantaloonsproducts.xlsx");
	  Workbook wb = WorkbookFactory.create(fis);
	  String data = wb.getSheet(sheetname).getRow(rownum).getCell(colnum).getStringCellValue();
	  return data;
  }
  
  public long readDataFromExcelFileinNumeric(String sheetname,int rownum, int colnum) throws EncryptedDocumentException, IOException {
	  FileInputStream fis = new FileInputStream("./src/test/resources/pantaloonsproducts.xlsx");
	  Workbook wb = WorkbookFactory.create(fis);
	  double data = wb.getSheet(sheetname).getRow(rownum).getCell(colnum).getNumericCellValue();
	  return (long) data;
  }
  
  

}















