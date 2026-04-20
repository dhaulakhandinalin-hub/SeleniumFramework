package nalindhaulakhandi.data;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataReader {
	
	public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException {
		//read json to string
		//String jsonContent=FileUtils.readFileToString(new File("path"),"encoding value of the string");//depricated method
		String jsonContent = Files.readString(Paths.get(System.getProperty("user.dir")+"\\src\\test\\java\\nalindhaulakhandi\\data\\PurchaseOrder.json"));
			
		//String to hashmap- use jackson databind dependency
		ObjectMapper mapper=new ObjectMapper();
		List<HashMap<String, String>> data=mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>() {
		});
		return data;
		
	}

}
