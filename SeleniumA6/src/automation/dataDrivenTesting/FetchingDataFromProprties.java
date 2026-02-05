package automation.dataDrivenTesting;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FetchingDataFromProprties {

	public static void main(String[] args) throws IOException {
		File file = new File(".\\TestData\\DWS.properties"); //propertiesFile
        FileInputStream fis = new FileInputStream(file);// read data from proprties file(DWS.properties)(reads bytes)
        Properties prop = new  Properties(); //Used to store data in key–value format..key=url and value=https://demowebshop.tricentis.com/
        prop.load(fis);//in this prop obj load all key–value 
        //Properties does NOT know where the data is fis tells it from which file to read
        System.out.println(prop.getProperty("url")); //fetches the value of that key.
        System.out.println(prop.getProperty("email"));
        System.out.println(prop.getProperty("password"));
        System.out.println(prop.getProperty("browser"));

	}

}

//Properties prop = new Properties(); creates an empty Properties object, and after calling prop.load(fis), it stores all key–value pairs 
//from the properties file.

