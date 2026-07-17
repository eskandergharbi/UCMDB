package com.nettom.ace.ucmdb.ui.csvimport;

/**
 * 
 */
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

/**
 * Copyright (C) MobiNetS SAL
 * All Rights Reserved.
 *
 * @author ajouz
 */

public class CsvWriter{

	String sep=";";
	PrintWriter pw = null;
	static final String SEP = ";";
	
	
	public CsvWriter(File _f, String _sep) throws Exception{
		sep = _sep;
		pw = new PrintWriter(new OutputStreamWriter(new FileOutputStream(_f)));
	}
	
	public CsvWriter(File _f) throws Exception{
		this(_f, SEP);
	}
	
	protected String buildCsvLine(Object[] _tokens){
		StringBuffer line = new StringBuffer();
		for(int i=0; i< _tokens.length; i++){
			line.append(_tokens[i]);
			if(i < (_tokens.length - 1)){
				line.append(sep);
			}
		}
		return line.toString();
	}
	
	
	public void println(Object[] _tokens){
		pw.println(buildCsvLine(_tokens));
	}
	
	public void println(String _str){
		pw.println(_str);
	}
	
	public void print(String _str){
		pw.print(_str);
	}
	
	public void print(Object _obj){
		pw.print(_obj);
	}
	
	public void println(){
		pw.println();
	}
	
	public void close(){
		try{
			pw.close();
		}
		catch(Exception e){}
	}
	
	

}

