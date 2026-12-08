package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static Properties prop;

    public static Properties initProperties() {
        if (prop == null) {
            prop = new Properties();
            String filePath = "src/main/resources/config.properties";

            try (FileInputStream fis = new FileInputStream(filePath)) {
                prop.load(fis);
            }catch (IOException e){
                throw new RuntimeException("Could not load config file");
            }
        }
        return prop;
    }
    public static String get(String key){
        if(prop == null){
            initProperties();
        }

        //For Local IDE sysProp will be NULL for config.properties will be used
        String sysProp = System.getProperty(key);
        return (sysProp != null) ? sysProp : prop.getProperty(key); // condition ? true:false;
    }
}
