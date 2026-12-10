package com.comcast.hrm.generic.fileUtility;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class JsonUtility {
	
	public String getDataFromJson(String key) throws IOException, ParseException {
		FileReader fileR=new FileReader("./configAppData/jsonfile.json");
		JSONParser parser=new JSONParser();
		Object obj=parser.parse(fileR);
		
		JSONObject json=(JSONObject) obj;
		String data=(String)json.get(key);
		
		return data;
		
		
	}
}
