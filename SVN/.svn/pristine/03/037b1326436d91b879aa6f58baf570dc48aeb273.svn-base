package com.nettom.ace.ucmdb.ui.csvimport;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.LinkedList;

 
import com.nettom.ace.ucmdb.domain.service.common.ICsvHandler;
import com.nettom.ace.ucmdb.domain.service.common.Tools;

/*
 * Cr�� le 29 sept. 2005
 *
 */

/**
 * @author AJOUZ - parseur fichiers csv - parse chaque ligne de fichier csv ,
 *         d�compose la ligne lu en un ensemble de champs selon le s�parateur
 *         d�finis , puis passe les champs � la classe impl�mentant csv builder
 * 
 */
public class CsvParser {

	/** la classe qui va traiter les lignes du fichier csv */
	public ICsvHandler builder = null;

	/** s�parateur des champs */
	protected String sep = ";";

	/** indicateur d'arr�t du parsing */
	boolean stop = false;

	public static final String DEFAULT_SEP = ";";

	protected boolean parseEmptyResult = false;// added by gladys to read empty result at

	// end of line.

	/**
	 * 
	 * @param _builder
	 */
	public CsvParser(ICsvHandler _builder) {
		this(_builder, DEFAULT_SEP);
	}

	/**
	 * _parseEmptyResult if true , then it return the empty result at end of
	 * line.
	 * 
	 * @param _builder
	 */
	public CsvParser(ICsvHandler _builder, boolean _parseEmptyResult) {
		this(_builder, DEFAULT_SEP);
		parseEmptyResult = _parseEmptyResult;

	}

	/**
	 * Constructeur
	 * 
	 * @param _builder
	 * @param _sep
	 */
	public CsvParser(ICsvHandler _builder, String _sep) {
		super();
		builder = _builder;
		setSep(_sep);
	}

	/**
	 * D�marre le parseur avec le fichier d'entr�e fic
	 * 
	 * On parcours le fichier d'entr�e, on d�compose chaque ligne en champs
	 * suivant le s�parateur d�finis, puis on passe les champs � csv builder
	 * pour le traitement
	 * 
	 * Si l'indicateur stop est positionn� par ICsvBuilder, le parsing est
	 * arr�t�.
	 * 
	 * @param fic
	 */
	public void start(File fic) {
		BufferedReader br = null;
		try {
			builder.startDocument();
			br = new BufferedReader(new InputStreamReader(new FileInputStream(
					fic)));
			String linein;
			int lineNumber = 0;
			while ((linein = br.readLine()) != null && !stop) {
				// System.out.println(i++);
				String[] champs = null;
				String s1 = getSep();
				if(s1.equals("|"))
					s1="\\|";
				// added parseemptyresult by gladys
				if (!parseEmptyResult) {
					champs = linein.split(s1);
				} else {
					champs = splitWithEmptyStr(linein, s1);
				}
				lineNumber++;
				builder.line(champs, lineNumber);
			}
			builder.endDocument();
		} catch (Exception e) {

			e.printStackTrace();
			builder.error(e);

		} finally {
			Tools.closeIn(br);
		}
	}

	public boolean startwithWarning(File fic) {
		BufferedReader br = null;
		try {
			builder.startDocument();
			br = new BufferedReader(new InputStreamReader(new FileInputStream(
					fic)));
			String linein;
			int lineNumber = 0;
			while ((linein = br.readLine()) != null && !stop) {
				// System.out.println(i++);
				String[] champs = null;
				String s1 = getSep();
				if(s1.equals("|"))
					s1="\\|";
				// added parseemptyresult by gladys
				if (!parseEmptyResult) {
					champs = linein.split(s1);
				} else {
					champs = splitWithEmptyStr(linein, s1);
				}
				lineNumber++;
				builder.line(champs, lineNumber);
			}
			builder.endDocument();
			
		} catch (Exception e) {
			e.printStackTrace();
			 

			builder.error(e);
			return false;

		} finally {
			Tools.closeIn(br);
		}
		return true;
	}

	// added by gladys
	public static String[] splitWithEmptyStr(String _str, String _sep) {
		LinkedList<String> list = new LinkedList<String>();
		if (_str != null) {
			String line = _str;

			int i = _str.indexOf(_sep);
			if (i < 0 && line != null) {
				if (line.trim().length() == 0) {
					list.add("");
				} else {
					list.add(line);
				}
			}
			while (i >= 0) {
				String part = line.substring(0, i);
				list.add(part);
				line = line.substring(i + 1);
				i = line.indexOf(_sep);
				if (i < 0 && line != null) {
					if (line.trim().length() == 0) {
						list.add("");
					} else {
						list.add(line);
					}
				}
			}
		}

		return list.toArray(new String[0]);
	}

	/**
	 * pr�pare le parseur � stoper le parsing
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

