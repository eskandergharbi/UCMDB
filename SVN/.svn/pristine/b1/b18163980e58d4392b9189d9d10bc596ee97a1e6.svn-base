package com.nettom.ace.ucmdb.model.domain.magazin.namingrules;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CabinetsNamingRules {


	public static String getGeneratedPortName(MagazinPortNamingRulesImput imput){
		
		if(imput!=null && imput.getNamingRule()!=null){
			switch (imput.getNamingRule()) {
			case Default:
				return getDefaultNaming(imput);
			case Sequential:
				return getSequentialNaming(imput);
			case Slash_Based:
				return getSlashBasedNaming(imput);
			case PatternBased:
				return getPatternBasedNaming(imput);
			default:
			}
		}
		return "";
	}

	private static String getDefaultNaming(MagazinPortNamingRulesImput imput) {
		if(imput.getPrefix()!=null && imput.getSeperator()!=null&& imput.getSide()!=null &&imput.getRowIndex()!=null && imput.getRowSize()!=null && imput.getColumnIndex() !=null && imput.getColumnSize()!=null)
			return imput.getPrefix()+imput.getSeperator()+imput.getSide()+getDefaultFormatedNumber(imput.getRowIndex(),getNumberLength(imput.getRowSize()))+imput.getSeperator()+getDefaultFormatedNumber(imput.getColumnIndex(),getNumberLength(imput.getColumnSize()));
		return "";
	}

	private static String getSequentialNaming(MagazinPortNamingRulesImput imput) {
		
		Integer sequence = getSequence(imput);
		
		if(sequence != null)
			return sequence + "";
		else
			return "";
	}
	
	private static Integer getSequence(MagazinPortNamingRulesImput imput) {
		
		if(imput.getRowIndex() != null && imput.getColumnIndex() != null && imput.getColumnStartIndex() != null && imput.getColumnStartIndex() != null && imput.getColumnSize() != null)
		{
			if(imput.getRowStartIndex() < 1)
				imput.setRowIndex(imput.getRowIndex() + (1 - imput.getRowStartIndex()));
			else if(imput.getRowStartIndex() > 1)
				imput.setRowIndex(imput.getRowIndex() - (imput.getRowStartIndex() - 1));
			if(imput.getColumnStartIndex() < 1)
				imput.setColumnIndex(imput.getColumnIndex() + (1 - imput.getColumnStartIndex()));
			else if(imput.getColumnStartIndex() > 1)
				imput.setColumnIndex(imput.getColumnIndex() - (imput.getColumnStartIndex() - 1));
			return(((imput.getRowIndex() - 1) * imput.getColumnSize()) + imput.getColumnIndex());
		}
		else
			return null;
	}
	
	private static String getSlashBasedNaming(MagazinPortNamingRulesImput imput) {
		if(imput.getPrefix()!=null && imput.getSeperator()!=null &&imput.getRowIndex()!=null && imput.getRowSize()!=null && imput.getColumnIndex() !=null && imput.getColumnSize()!=null)
			return imput.getPrefix()+imput.getSeperator()+ getDefaultFormatedNumber(imput.getRowIndex(),getNumberLength(imput.getRowSize()))+imput.getSeperator()+getDefaultFormatedNumber(imput.getColumnIndex(),getNumberLength(imput.getColumnSize()));
		return null;
	}

	private static String getDefaultFormatedNumber(Integer number,Integer lenght){
		int nbOfdigits = String.valueOf(number).length();
		String resut=""+number;
		for (int i=0; i<lenght-nbOfdigits ;i++) {
			resut="0"+resut;
		}
		return resut;
	}
	private static Integer getNumberLength(Integer number){
		int length = String.valueOf(number).length();
		if(length==1)
			length=length+1;
		return length;
	}
	
	private static Pattern sequencePattern = Pattern.compile(".*<sequence:([0-9]+):([0-9]+)(:([0-9])+)*>.*");
	
	private static String getPatternBasedNaming(MagazinPortNamingRulesImput input) {
		
		//TODO
		if(input != null && input.getPattern() != null && !input.getPattern().trim().isEmpty())
		{
			String result = input.getPattern();
			
			result = result.replace("<ne_code>", input.getNeCode() != null ? input.getNeCode() : "");
			result = result.replace("<ne_code2>", input.getNeCode2() != null ? input.getNeCode2() : "");
			result = result.replace("<cabinet>", input.getCabinetName() != null ? input.getCabinetName() : "");
			result = result.replace("<magazine>", input.getCabinetName() != null ? input.getMagazineName() : "");
			
			Integer row = input.getRowIndex();
			result = result.replace("<row>", row != null ? (row + "") : "");
			result = result.replace("<row:2>", row != null ? String.format("%02d", row) : "");
			result = result.replace("<row:3>", row != null ? String.format("%03d", row) : "");
			result = result.replace("<row:4>", row != null ? String.format("%04d", row) : "");
			
			Integer column = input.getColumnIndex();
			result = result.replace("<column>", row != null ? (column + "") : "");
			result = result.replace("<column:2>", row != null ? String.format("%02d", column) : "");
			result = result.replace("<column:3>", row != null ? String.format("%03d", column) : "");
			result = result.replace("<column:4>", row != null ? String.format("%04d", column) : "");
			
			Integer sequence = getSequence(input);
			Matcher matcher = sequencePattern.matcher(result);
			
			if(matcher.matches() && sequence != null)
			{
				Integer start = Integer.valueOf(matcher.group(1));
				Integer inc = Integer.valueOf(matcher.group(2));
				
				Integer format = 1;
				if(matcher.groupCount() > 3 && matcher.group(4) != null)
					format = Integer.valueOf(matcher.group(4));
				
				Integer key = start + (sequence - 1) * inc;
				
				result = result.replaceAll("<sequence:([0-9]+):([0-9]+)(:[0-9]+)*>", String.format("%0" + format + "d", key));
			}
			
			return result;
		}
		
		return null;
	}
	
	public static void main(String[] args) {
		
		String result = "blabla<sequence:1:2>blabla";
		
		Matcher matcher = sequencePattern.matcher(result);
		
		int sequence = 2;
		
		if(matcher.matches())
		{
			Integer start = Integer.valueOf(matcher.group(1));
			Integer inc = Integer.valueOf(matcher.group(2));
			
			Integer format = 1;
			if(matcher.groupCount() > 3 && matcher.group(4) != null)
				format = Integer.valueOf(matcher.group(4));
			
			Integer key = start + (sequence - 1) * inc;
			
			System.out.println(result.replaceAll("<sequence:([0-9]+):([0-9]+)(:[0-9]+)*>", String.format("%0" + format + "d", key)));
		}
		
	}
	
}
