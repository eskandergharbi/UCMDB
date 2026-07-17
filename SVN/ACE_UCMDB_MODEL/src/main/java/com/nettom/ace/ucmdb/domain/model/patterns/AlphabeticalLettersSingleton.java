package com.nettom.ace.ucmdb.domain.model.patterns;


import java.util.HashMap;
import java.util.Map;

public class AlphabeticalLettersSingleton {

	private static AlphabeticalLettersSingleton instance;
	private Map<String,Integer> lettersNumbers;
	private Map<Integer,String> lettersByNumber;
	
	public static AlphabeticalLettersSingleton getInstance(){
		if(instance==null)
			instance = new AlphabeticalLettersSingleton();
		return instance;
	}
	private AlphabeticalLettersSingleton() {
		lettersNumbers = new HashMap<>();
		lettersByNumber = new HashMap<>();
		fillMaps();
	}
	
	private void fillMaps() {
		String[] letters = new String[]{"A","B","C","D","E","F","G","H","I","J","K","L","M","N","O","P","Q","R","S","T","U","V","W","X","Y","Z"};
		int i = 1;
		for (String letter : letters) {
			lettersNumbers.put(letter, i);
			lettersByNumber.put(i, letter);
			i=i+1;
		}
	}
	
	public Map<String, Integer> getLettersNumbers() {
		return lettersNumbers;
	}
	public void setLettersNumbers(Map<String, Integer> lettersNumbers) {
		this.lettersNumbers = lettersNumbers;
	}
	public Map<Integer, String> getLettersByNumber() {
		return lettersByNumber;
	}
	public void setLettersByNumber(Map<Integer, String> lettersByNumber) {
		this.lettersByNumber = lettersByNumber;
	}
	
	
}
