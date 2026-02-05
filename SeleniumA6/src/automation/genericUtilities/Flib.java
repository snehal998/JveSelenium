package automation.genericUtilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.hssf.usermodel.HSSFWorkbookFactory;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

//Static import used to access constants directly
//Avoids hard-coding file paths so thats why we use import static 
//directly access static constants (like file paths, URLs, timeouts) without using the class name repeatedly.
import static automation.genericUtilities.FrameWorkConstants.*;
/**
 * 	The class flib is mainly used to intract with the file and fetch the test data needed for Automating Application
 * 
 * @author sneha
 */
//Method Flib(File Library)
public class Flib 
{
	/**
	 * This method accepts key and it will fetch the value of the respective key in the given properties file
	 * @param key[String]
	 * @return value [String]
	 */
//1.Fetching DataFromPoperties file
	public static String getPropertyValue(String key) // to avoid this Properties prop = new  Properties(); we directly fetch the value from .property file 
	{
		//insted of file path ("./TestData/DWS.properties") i store this path (PROPERTIES_PATH) in ->genericUtilities->FrameWorkConstant so i cant write this manually again n again
	  //File file = new File("./TestData/DWS.properties");
		File file = new File(PROPERTIES_PATH);//with static import no class name nedded //without using the class name repeatedly. ex-(FrameWorkConstants.PROPERTIES_PATH);
		FileInputStream fis = null;
	   try{
			 fis = new FileInputStream(file);
		  }
	   catch(FileNotFoundException e)
	   {
		   e.printStackTrace();
	   }
	   
	   Properties prop = new Properties();
	   
	   try{
			 prop.load(fis);
		  }
	   catch(IOException e)
	   {
		   e.printStackTrace();
	   }
	   
	   String value = prop.getProperty(key);
		return value;
	}
/**
 * This method accepts the sheetName, rowIndex,cellIndex to fetch a cell value from the given workbook 
 * @param sheetName[String]
 * @param rowIndex[Index]
 * @param cellIndex[Index]
 * @return value[String]
 */

//2.FetchingDataFromExcel code
public static String getWorkbookCellValue(String sheetName, int rowIndex, int cellIndex)
{
	File file = new File(EXCEL_PATH);
	FileInputStream fis = null;
	Workbook wb = null;
	try
	{
		fis = new FileInputStream(file);
		wb =  WorkbookFactory.create(fis);
	}
	catch(FileNotFoundException e)
	{
		e.printStackTrace();
	}
	catch(IOException e)
	{
		e.printStackTrace();
	}
	catch(EncryptedDocumentException e)
	{
		e.printStackTrace();
	}
	String value = wb.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex).toString();
	return value;
}
}

