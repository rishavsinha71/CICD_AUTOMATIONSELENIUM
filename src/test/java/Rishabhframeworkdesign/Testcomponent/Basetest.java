package Rishabhframeworkdesign.Testcomponent;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Basetest {
	WebDriver driver;

	public WebDriver Basetest() throws IOException {
		Properties prop = new Properties();

		FileInputStream fis = new FileInputStream(
				"G:\\Seleniumframworkdesign\\src\\main\\java\\Resources\\GlobalDtata.properties");

		prop.load(fis);
	String browser=	System.getProperty("browser")!=null ? System.getProperty("browser") :prop.getProperty("browser");
		//String browser = prop.getProperty("browser");
	
		if (browser.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equals("firefox")) {

			driver = new FirefoxDriver();

			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		}
		return driver;
	}

	public List<HashMap<String, String>> getjsondatatomap(String Filepath) throws IOException {
		// read json to String
		String Jsoncontent = FileUtils.readFileToString(new File(Filepath), StandardCharsets.UTF_8);

		// String to hashmap

		ObjectMapper mapper = new ObjectMapper();

		List<HashMap<String, String>> data = mapper.readValue(Jsoncontent,
				new TypeReference<List<HashMap<String, String>>>() {
				});
		return data;

		
	
		}
	public String getscreenshot(String testCaseName,WebDriver driver ) throws IOException {
		
		TakesScreenshot ts=(TakesScreenshot)driver;
	File Source=	ts.getScreenshotAs(OutputType.FILE);
		File file= new File(System.getProperty("user.dir")+"\\reports\\"+testCaseName +".png");
		FileUtils.copyFile(Source, file);
		return System.getProperty("user.dir")+"\\reports\\"+testCaseName +".png";
	}
}
