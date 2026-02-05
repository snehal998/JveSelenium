package automation.DataProvider;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ToReadMultipleDataFromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
         FileInputStream fis = new FileInputStream("./TestData/DWS.xlsx");
          Workbook wb = WorkbookFactory.create(fis) ;          //class present in apache poi //wb-reference var 
            Sheet sheet = wb.getSheet("invalidcreds"); //sheet interface also present apache poi
            int rowCount = sheet.getPhysicalNumberOfRows()-1; //kitne row jisme data h btayega //return type int -1 isiliye coz ek me data nhi h heading h
            System.out.println(rowCount);
            int cellCount = sheet.getRow(1).getPhysicalNumberOfCells();//getRow(1)-pehle row me jao aur getPhysicalNumberOfCells()- kitne cells me data h btao
            System.out.println(cellCount); //0,0   0,1 aise read krta h  
                                           //1,0   1,1  
                                           //2,0   2,1       
                                                                    //col    //col
            
                                                                     // 0     //1
                                                        //row //0    email    pass
            
                                                        //row //1    //0,0   0,1
                                                        //row //2    //1,0   1,1
                                                        //row //3    //2,0   2,1
            
          String[][] creds = new String [rowCount] [cellCount];    //[3] [2] - if we write this then it will count 3 row, 2 colm but we want all row and cell count so we give this
	      
          for(int i=1; i<=rowCount; i++) //one for to row
          {
        	  for(int j=0; j<cellCount; j++)                             //i=1  //j=0
        	  {
        		  creds [i-1][j]= sheet.getRow(i).getCell(j).toString();  //[i-1]  [j]
        	  }                                                           
          }                                                          //1. //1-1=0   0
                                                                     //2. //2-1=1   1
          for(String [] arr : creds)
          {
        	  for(String data : arr)
        	  {
        		  System.out.println(data+" ,");
        	  }
        	  System.out.println();
          }
	}

}
