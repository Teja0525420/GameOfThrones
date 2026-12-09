import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ReadDataFromJson {
	public static void main(String[] args) throws FileNotFoundException, IOException, ParseException {
		//step 1
		JSONParser parser=new JSONParser();
		Object obj=parser.parse(new FileReader("C:\\Users\\Mallagoni samiksha\\OneDrive\\Desktop\\appcommmondata.json"));
		//step-2
		JSONObject map=(JSONObject)obj;
		//step 3
		System.out.println(map.get("Browser"));
		System.out.println(map.get("Url"));
		System.out.println(map.get("Username"));
		System.out.println(map.get("Password"));
		System.err.println(map.get("timeout"));
		
	}

}
