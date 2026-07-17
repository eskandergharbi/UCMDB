package com.nettom.ace.ucmdb.domain.utils;

import java.io.Serializable;

import org.apache.commons.codec.binary.Base64;
import org.apache.log4j.Logger;

import com.fasterxml.jackson.databind.ObjectMapper;

public class SerializationUtils {
	private static Logger log = Logger.getLogger(SerializationUtils.class);

	public static String writeJackson(Object student) {
		String jsonElement = null;
		try {
			ObjectMapper mapper = new ObjectMapper();
			jsonElement = mapper.writeValueAsString(student);
		} catch (Exception e) {
			log.error("Error while converting Object " + student.toString() + " to Json element " + e.getMessage());
		}
		return jsonElement;
	}

	public static <T extends Object> T readJackson(String jackson, Class<T> clazz) {
		T jsonObject = null;
		try {
			ObjectMapper mapper = new ObjectMapper();
			T student = mapper.readValue(jackson, clazz);
			jsonObject = student;
		} catch (Exception e) {
			log.error("Error while converting Json element " + jackson + " to Object " + clazz.getName() + "  "
					+ e.getMessage());
		}
		return jsonObject;
	}

	public static String serializeBase64(Serializable object) {
		String s=null;
		if(object!=null){
			byte[] bytes = org.apache.commons.lang3.SerializationUtils.serialize(object);
			s = Base64.encodeBase64String(bytes);
		}
		return s;
	}
	
	
}
