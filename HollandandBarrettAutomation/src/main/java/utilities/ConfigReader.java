package utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    Properties prop = new Properties();

    public ConfigReader() throws Exception {

        FileInputStream fis =
                new FileInputStream(
                        "src/test/resources/config.properties");

        prop.load(fis);

    }

    public String getURL() {

        return prop.getProperty("url");

    }

    public String getBrowser() {

        return prop.getProperty("browser");

    }

}