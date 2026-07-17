package com.nettom.ace.ucmdb.domain.service.common;	

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.LinkedList;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


/**
 * @author mabboud
 * 
 * 
 */
public class ServerCsvParser {
	private static final Log log = LogFactory.getLog(ServerCsvParser.class);

	/** la classe qui va traiter les lignes du fichier csv */
	protected ICsvHandler builder = null;
	
	/** séparateur des champs */
	String sep = ";";
	
	/** indicateur d'arrêt du parsing */
	boolean stop = false;
	
	public static final String DEFAULT_SEP = ";";
	
	/**
	 * 
	 * @param _builder
	 */
	public ServerCsvParser(ICsvHandler _builder) {
		this(_builder, DEFAULT_SEP);
	}
	
	/**
	 * Constructeur
	 * 
	 * @param _builder
	 * @param _sep
	 */
	public ServerCsvParser(ICsvHandler _builder, String _sep) {
		super();
		builder = _builder;
		setSep(_sep);
	}
	
	/**
	 * Démarre le parseur avec le fichier d'entrée fic
	 * 
	 * On parcours le fichier d'entrée, on décompose chaque ligne en champs
	 * suivant le séparateur définis, puis on passe les champs à csv builder
	 * pour le traitement
	 * 
	 * Si l'indicateur stop est positionné par ICsvBuilder, le parsing est
	 * arrêté.
	 * 
	 * @param fic
	 */
	public void start(File fic) {
		BufferedReader br = null;
		try
		{
			builder.startDocument();
			br = new BufferedReader(new InputStreamReader(new FileInputStream(fic)));
			String linein;
			int lineNumber = 0;
			while ((linein = br.readLine()) != null && !stop)
			{
				
				String[] champs = null;
				champs = splitWithEmptyStr(linein, getSep());
				lineNumber++;
				builder.line(champs, lineNumber);
			}
			builder.endDocument();
		} catch(RuntimeException e)
		{
			throw e;
		} catch(Exception e)
		{
			
			log.error(e);
			builder.error(e);
			
		}
		
		finally
		{
			Tools.closeIn(br);
		}
	}
	
	public static String[] splitWithEmptyStr(String _str, String _sep) {
		
		LinkedList<String> list = new LinkedList<String>();
		if(_str != null)
		{
			String line = _str;
			
			int i = _str.indexOf(_sep);
			if(i < 0 && line != null)
			{
				if(line.trim().length() == 0)
				{
					list.add("");
				}
				else
				{
					list.add(line);
				}
			}
			while (i >= 0)
			{
				String part = line.substring(0, i);
				list.add(part);
				line = line.substring(i + 1);
				i = line.indexOf(_sep);
				if(i < 0 && line != null)
				{
					if(line.trim().length() == 0)
					{
						list.add("");
					}
					else
					{
						list.add(line);
					}
				}
			}
		}
		
		return list.toArray(new String[0]);
	}
	
	/**
	 * prépare le parseur à stoper le parsing
	 * 
	 */
	public void stop() {
		stop = true;
	}
	
	public String getSep() {
		return sep;
	}
	
	public void setSep(String _sep) {
		sep = _sep;
	}
}
