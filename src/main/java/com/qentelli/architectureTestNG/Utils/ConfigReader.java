package com.qentelli.architectureTestNG.Utils;
 
import java.io.InputStream;
import java.util.Properties;
 
public class ConfigReader {
 
    static Properties prop;
 
    public static void loadconfig() {
 
        try {
 
            InputStream inputStream = ConfigReader
                    .class
                    .getClassLoader()
                    .getResourceAsStream("config.properties");
 
            if (inputStream == null) {
                throw new RuntimeException("config file is null");
            }
 
            prop = new Properties();   
            prop.load(inputStream);
            inputStream.close();
        } catch (Exception e) {
        	 throw new RuntimeException("unable to load config file");
        }
    }
 
    public static String getProperty(String key) {
       if(prop == null) {
    	   loadconfig();
    	   
       }
       String value= prop.getProperty(key);
    
      if(value==null) {
    	throw new RuntimeException("property not found");
    }
      return value;
    }  
}
 
