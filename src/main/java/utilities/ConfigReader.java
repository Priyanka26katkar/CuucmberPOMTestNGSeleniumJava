package utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
	private Properties prop;

	public Properties init_prop() {
		
		prop = new Properties();
		try {
			FileInputStream fs = new FileInputStream("./resources//config//config.properties");
			prop.load(fs);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return prop;
	}

	
}
