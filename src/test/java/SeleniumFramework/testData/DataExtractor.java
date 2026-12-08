package SeleniumFramework.testData;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

public class DataExtractor {

	public List<HashMap<String,String>> getTestDataFromJSON(String filePath) throws IOException {
		
		// File to String using FileUtils of commons-io dependency
		String jsonContent = FileUtils.readFileToString
		(new File(filePath),StandardCharsets.UTF_8);
	
		// String to HashMap List using Jackson DataBind dependency
		ObjectMapper objectMapper = new ObjectMapper();
		
		List<HashMap<String,String>> data = objectMapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){});
		
		return data;
	}
}
