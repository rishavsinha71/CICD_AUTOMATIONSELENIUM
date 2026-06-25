package Rishabhframworkddesigndata;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;


public class DataReader {

	public List<HashMap<String, String>> getjsondatatomap() throws IOException {
		//read json to String
	String Jsoncontent=FileUtils.readFileToString(new File("G:\\Seleniumframworkdesign\\src\\test\\java\\Rishabhframworkddesigndata\\purchaseorder.Json"),StandardCharsets.UTF_8);
	
	//String to hashmap
			
	ObjectMapper mapper = new ObjectMapper();

	List<HashMap<String, String>> data =
	   mapper.readValue(Jsoncontent,
	        new TypeReference<List<HashMap<String, String>>>() {});
	return data;
	
	}
}
