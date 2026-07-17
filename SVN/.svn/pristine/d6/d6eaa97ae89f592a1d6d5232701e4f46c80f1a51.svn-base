package com.nettom.ace.ucmdb.domain.service.common;

/*
 * Créé le 27 mai 2005
 *
 */

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.RandomAccessFile;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.net.URLConnection;
import java.nio.charset.CharacterCodingException;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.StringTokenizer;
import java.util.Vector;


/**
 * Description:
 * <p>
 * Cette class contient les fonctions <code>static</code> utiles à utiliser.
 * 
 * @author AJOUZ
 */
@SuppressWarnings("unchecked")
public class Tools {

	private static Date date = new Date();
	private static Calendar calendar = Calendar.getInstance();

	/**
	 * 
	 * @param in
	 * @param out
	 * @throws Exception
	 */
	public static void copy(InputStream in, OutputStream out) throws Exception {
		byte buffer[] = new byte[1024];
		int bytes_read = 0;
		while ((bytes_read = in.read(buffer)) != -1) {
			out.write(buffer, 0, bytes_read);
		}
	}

	/**
	 * 
	 * @param file
	 * @return
	 */
	public static boolean lireFichierComplet(File file) {
		boolean flag = false;
		RandomAccessFile random = null;
		try {
			random = new RandomAccessFile(file, "r");
			while (random.read() != -1) {
			}
			try {
				random.close();
			} catch (Exception ex) {
			}
			flag = true;

		} catch (Exception e) {
			flag = false;
			try {
				random.close();
			} catch (Exception ex) {
			}
		}
		return flag;
	}

	/**
	 * 
	 * @param file
	 * @return
	 */
	public synchronized static boolean isFileOk(File file) {
		boolean peutEtreOuvert = false;
		try {
			URL url = file.toURL();
			URLConnection c = url.openConnection();
			if (c.getContentLength() != file.length()) {
				peutEtreOuvert = false;
			} else {
				peutEtreOuvert = true;
			}
			try {
				c.getInputStream().close();
			} catch (Exception e) {
			}

			/*
			 * if(peutEtreOuvert){ peutEtreOuvert=lireFichierComplet(file); }
			 */
		} catch (MalformedURLException ex) {
			ex.printStackTrace();
			peutEtreOuvert = false;
		} catch (IOException io) {
			io.printStackTrace();
			peutEtreOuvert = false;
		} catch (Exception e) {
			e.printStackTrace();
			peutEtreOuvert = false;
		}

		return peutEtreOuvert;

	}

	/**
	 * 
	 * @param in
	 * @return
	 */
	public static boolean closeIn(InputStream in) {
		boolean flag = true;
		try {
			if (in != null)
				in.close();
			in = null;
			flag = true;
		} catch (Exception e) {
			//e.printStackTrace();
			flag = false;
		}
		return flag;
	}

	/**
	 * 
	 * @param in
	 * @return
	 */
	public static boolean closeIn(Reader in) {
		boolean flag = true;
		try {
			if (in != null)
				in.close();
			in = null;
			flag = true;
		} catch (Exception e) {
			//e.printStackTrace();
			flag = false;
		}
		return flag;
	}

	/**
	 * 
	 * @param out
	 * @return
	 */
	public static boolean closeOut(OutputStream out) {
		boolean flag = true;
		try {
			if (out != null) {
				out.close();
			}
			out = null;
			flag = true;
		} catch (Exception e) {
			//e.printStackTrace();
			flag = false;
		}
		return flag;
	}

	/**
	 * 
	 * @param out
	 * @return
	 */
	public static boolean closeOut(Writer out) {
		boolean flag = true;
		try {
			if (out != null) {
				out.close();
			}
			out = null;
			flag = true;
		} catch (Exception e) {
			//e.printStackTrace();
			flag = false;
		}
		return flag;
	}

	/**
	 * 
	 * @param out
	 * @return
	 */
	public static boolean closeOut(RandomAccessFile out) {
		boolean flag = true;
		try {
			if (out != null) {
				out.close();
			}
			out = null;
			flag = true;
		} catch (Exception e) {
			//e.printStackTrace();
			flag = false;
		}
		return flag;
	}

	/**
	 * @deprecated
	 */
	public static boolean canWork(Calendar c, int heure, int minute) {
		return canWork(heure, minute);
	}

	/**
	 * 
	 * @param heure
	 * @param minute
	 * @return
	 */
	public static boolean canWork(int heure, int minute) {
		date.setTime(System.currentTimeMillis());
		calendar.setTime(date);
		int h = calendar.get(Calendar.HOUR_OF_DAY);
		int m = calendar.get(Calendar.MINUTE);
		return !(h >= heure && m >= minute);
	}

	
	/**
	 * 
	 * permet de renvoyer la valeur complétée par des 0 à gauche sous format
	 * d'une chaine
	 * 
	 * @param value
	 * @param taille
	 * @return
	 */
	public static String getString(long value, int taille) {
		String result = "";
		String strLong = String.valueOf(value);
		int length = strLong.length();

		if (taille > length) {
			int nbZero = taille - length;
			String zero = "";
			for (int i = 0; i < nbZero; i++) {
				zero = zero + "0";
			}
			result = zero.concat(strLong);
		} else {
			//on renvoie la même valeur
			result = strLong;
		}

		return result;
	}

	/**
	 * permet de renvoyer la valeur complétée par des 0 à gauche sous format
	 * d'une chaine
	 * 
	 * @param value
	 * @param taille
	 * @return
	 */
	public static String getString(int value, int taille) {
		String result = "";
		String strInt = String.valueOf(value);
		int length = strInt.length();

		if (taille > length) {
			int nbZero = taille - length;
			String zero = "";
			for (int i = 0; i < nbZero; i++) {
				zero = zero + "0";
			}
			result = zero.concat(strInt);
		} else {
			//on renvoie la même valeur
			result = strInt;
		}

		return result;
	}

	/**
	 * fonction utilitaire permettant de renvoyer un tableau de string à partir
	 * d'une chaine de strings séparés par un _separateur ex:',' exemple:
	 * MENU.ITEMS=FILE,PROC,EDIT --> renvoie un tableau contenant
	 * String[]={FILE,PROC,EDIT} ne sait pas traiter les exceptions donc renvoie
	 * Exception
	 */
	public static String[] getStringArray(String _chaine, String _separateur) {
		Vector result = new Vector();
		StringTokenizer st = new StringTokenizer(_chaine, _separateur);
		while (st.hasMoreTokens()) {
			result.addElement(st.nextToken());
		}
		return (String[]) result.toArray(new String[0]);
	}

	/**
	 * 
	 * @param name
	 * @param o
	 * @return
	 */
	public static URL getUrlImage(String name) {
		return getUrlImage(name, null);
	}
	
	/**
	 * 
	 * @param name
	 * @param o
	 * @return
	 */
	public static URL getUrl(String _name) {
		return getUrlImage(_name, null);
	}
	
	/**
	 * 
	 * @param name
	 * @param o
	 * @return
	 */
	public static URL getUrlImage(String name, Object o) {
		URL urlImage = null;
		try {
			Class c = o!= null ? o.getClass() : Tools.class;
			URLClassLoader urlLoader = (URLClassLoader) c.getClassLoader();
			urlImage = urlLoader.findResource(name);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return urlImage;
	}


	/**
	 * 
	 * @param _nombreEspaces
	 * @return
	 */
	public static String getChaineEspaces(int _nombreEspaces) {
		String chaineEspaces = "";
		if (_nombreEspaces > 0) {
			char[] espaces = new char[_nombreEspaces];
			for (int j = 0; j < espaces.length; j++) {
				espaces[j] = ' ';
			}
			chaineEspaces = String.valueOf(espaces);
		}
		return chaineEspaces;
	}

	/**
	 * renvoie une chaine remplie par _nombreCarac de carac
	 * @param _nombreCarac
	 * @param carac
	 * @return
	 */
	public static String getChaineCaractere(int _nombreCarac, char carac) {
		String chaineCarac = "";
		if (_nombreCarac > 0) {
			char[] chaine = new char[_nombreCarac];
			for (int j = 0; j < chaine.length; j++) {
				chaine[j] = carac;
			}
			chaineCarac = String.valueOf(chaine);
		}
		return chaineCarac;
	}


	/**
	 * Permet de compléter la chaine au nombre de longueurDemande par des
	 * caracteres carac
	 * @param chaine
	 * @param longueurDemande
	 * @param carac
	 * @return
	 */
	public static String completerParCaractereADroite(String chaine,
			int longueurDemande, char carac) {
		String value = chaine;
		int lnCaracACompleter = longueurDemande - chaine.length();
		if (lnCaracACompleter > 0) {
			value = chaine + getChaineCaractere(lnCaracACompleter, carac);
		}
		return value;
	}

	/**
	 * Permet de compléter la chaine au nombre de longueurDemande par des
	 * caracteres carac
	 * @param chaine
	 * @param longueurDemande
	 * @param carac
	 * @return
	 */
	public static String completerParCaractereAGauche(String chaine,
			int longueurDemande, char carac) {
		String value = chaine;
		int lnCaracACompleter = longueurDemande - chaine.length();
		if (lnCaracACompleter > 0) {
			value = getChaineCaractere(lnCaracACompleter, carac) + chaine;
		}
		return value;
	}

	/**
	 * permet de renvoyer une chaine de caractère unicode au format byte après
	 * l'avoir encoder au format _encoding C'est surtout utile lorsqu'on veut
	 * écrire dans un flux texte de l'ascii en utilisant les fonctions
	 * d'écriture en byte du flux exemple: write(byte[])
	 * 
	 * @param chaine
	 * @return un tableau de byte
	 * @throws CharacterCodingException
	 */
	public static byte[] getAsciiBytes(String chaine, String encoding)
			throws UnsupportedEncodingException, IOException {//throws
															  // CharacterCodingException{
		/*
		 * Charset asciiCharset = Charset.forName("ISO-8859-1"); CharsetEncoder
		 * encoder = asciiCharset.newEncoder(); ByteBuffer asciiBytes =
		 * encoder.encode(CharBuffer.wrap(chaine.toCharArray())); return
		 * asciiBytes.array();
		 */
		//char[] caracs = chaine.toCharArray();
		OutputStreamWriter writer = null;
		ByteArrayOutputStream out = new ByteArrayOutputStream(chaine.length());
		writer = new OutputStreamWriter(out, encoding);
		writer.write(chaine);
		writer.flush();
		return out.toByteArray();
	}

	/**
	 * Permet de convertir une suite de byte codé en type encoding en format
	 * unicode dans un table char[]
	 * @param bytes
	 * @param encoding
	 * @return
	 * @throws UnsupportedEncodingException
	 * @throws IOException
	 */
	public static char[] getBytesAscii(byte[] bytes, String encoding)
			throws UnsupportedEncodingException, IOException {//CharacterCodingException{
		/*
		 * Charset asciiCharset = Charset.forName("ISO-8859-1"); CharsetDecoder
		 * decoder = asciiCharset.newDecoder(); CharBuffer asciiChar =
		 * decoder.decode(ByteBuffer.wrap(bytes)); return asciiChar.array();
		 */
		char[] ascii = new char[bytes.length];
		ByteArrayInputStream in = new ByteArrayInputStream(bytes);
		InputStreamReader reader = new InputStreamReader(in, encoding);
		int result = 0;
		int i = 0;
		while ((result = reader.read()) != -1) {
			ascii[i++] = (char) result;
		}
		return ascii;
	}

	/**
	 * 
	 * @param tab
	 * @param index
	 * @return
	 */
	public static String[] getColonne(String[][] tab, int index) {
		String[] colonne = new String[tab.length];
		for (int i = 0; i <= tab.length; i++) {
			colonne[i] = tab[i][index];
		}
		return colonne;
	}

	/**
	 * 
	 * @param interfaces
	 * @param pjbClass
	 * @param interfClass
	 * @return
	 */
	public static Object[] getArrayFromInterfaces(Object[] interfaces,
			Class pjbClass, Class interfClass) {
		Object[] pjbs = (Object[]) java.lang.reflect.Array.newInstance(
				pjbClass, interfaces.length);
		try {
			for (int i = 0; i < interfaces.length; i++) {
				pjbs[i] = pjbClass.newInstance();
				setInterfaceToObject(interfaces[i], pjbs[i], interfClass);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return pjbs;
	}

	/**
	 * permet d'invoquer les méthodes setters de la classe de destination
	 * 'classToSet' en fonction des signatures des méthodes définis dans
	 * l'interface 'interfClass' Les valeurs d'origine sont stockés dans une
	 * classe anonyme 'interf'
	 * 
	 * Il invoke la méthode setxxx en fonction des méthode getxxx de l'interface
	 * interfClass
	 * 
	 * @param interf
	 *            Objet anonyme implémentant l'interface 'interfClass'
	 * @param classToSet
	 *            Objet qui implémente 'interfClass' et sur lequel on va
	 *            invoquer les setters des attributs
	 * @param interfClass
	 *            Class de l'interface
	 * @throws Exception
	 */
	public static void setInterfaceToObject(Object anonyme, Object classToSet,
			Class interfClass) {
		try {
			Method[] methodesInterf = interfClass.getMethods();
			for (int i = 0; i < methodesInterf.length; i++) {
				int len = 0;
				if (methodesInterf[i].getName().startsWith("get")) {
					len = 3;
				} else if (methodesInterf[i].getName().startsWith("is")) {
					len = 2;
				}
				if (len > 0) {
					try {
						String attr = methodesInterf[i].getName()
								.substring(len);
						String methodeToInvoke = "set" + attr;
						Object[] values = new Object[1];
						values[0] = methodesInterf[i].invoke(anonyme, null);
						Class[] parametersType = new Class[1];
						parametersType[0] = methodesInterf[i].getReturnType();
						Method method = classToSet.getClass().getMethod(
								methodeToInvoke, parametersType);
						method.invoke(classToSet, values);
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * 
	 * @param v
	 * @param objs
	 */
	public static void addToCollection(Collection v, Object[] objs) {
		for (int i = 0; i < objs.length; i++) {
			v.add(objs[i]);
		}
	}

	/**
	 * 
	 * @param value
	 * @param defaultvalue
	 * @return
	 */
	public static String isNull(String value, String defaultvalue) {
		if (value == null) {
			value = defaultvalue;
		}
		return value;
	}

	/**
	 * 
	 * @param value
	 * @param defaultvalue
	 * @return
	 */
	public static Long isNull(Long value, Long defaultvalue) {
		if (value == null) {
			value = defaultvalue;
		}
		return value;
	}

	/**
	 * 
	 * @param value
	 * @param defaultvalue
	 * @return
	 */
	public static Integer isNull(Integer value, Integer defaultvalue) {
		if (value == null) {
			value = defaultvalue;
		}
		return value;
	}
	
	public static boolean haveExtention(File _f){
		boolean flag = false;

		String s = _f.getName();
		int i = s.lastIndexOf('.');

		if (i > 0 &&  i < s.length() - 1) {
			//ext = s.substring(i+1).toLowerCase();
			flag = true;
		}
		return flag;
	}
	
	public static String getExtention(File _f){
		String ext = "";
		String s = _f.getName();
		int i = s.lastIndexOf('.');
		if (i > 0 &&  i < s.length() - 1) {
			ext = s.substring(i+1).toLowerCase();			
		}
		return ext;
	}
	
	
	/**
	 * return string that have maximum lentgh in _list
	 * @param _list
	 * @return
	 */
	public static String getMaximumLengthString(String[] _list){
		String maximum="";
		for(int i=0;i < _list.length;i++){
			if(_list[i]!=null && (_list[i].length()> maximum.length())){
				maximum = _list[i];
			}
		}
		return maximum;
	}

	/**
	 * return string that have maximum lentgh in _list
	 * @param _list
	 * @return
	 */
	public static String getMaximumLengthOfToString(Object[] _list){
		String maximum="";
		for(int i=0;i < _list.length;i++){
			if(_list[i]!=null && (_list[i].toString().length()> maximum.length())){
				maximum = _list[i].toString();
			}
		}
		return maximum;
	}


}