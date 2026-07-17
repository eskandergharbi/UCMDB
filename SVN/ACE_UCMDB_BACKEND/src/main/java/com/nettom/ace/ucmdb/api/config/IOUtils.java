package com.nettom.ace.ucmdb.api.config;


/**
 * 
 */

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.io.Reader;
import java.io.Writer;

/**
 * @author majouz
 *
 */
public class IOUtils {
	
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
	
	public static byte[] inputStreamToBytes(InputStream inputStream) throws IOException {
		
		byte[] resultBuff = new byte[0];
		byte[] buff = new byte[1024];
		int k = -1;
		
		while ((k = inputStream.read(buff, 0, buff.length)) > -1)
		{
			byte[] tbuff = new byte[resultBuff.length + k]; // temp buffer size
			                                                // = bytes already
			                                                // read + bytes last
			                                                // read
			System.arraycopy(resultBuff, 0, tbuff, 0, resultBuff.length); // copy
			                                                              // previous
			                                                              // bytes
			System.arraycopy(buff, 0, tbuff, resultBuff.length, k); // copy
			                                                        // current
			                                                        // lot
			resultBuff = tbuff; // call the temp buffer as your result buff
		}
		
		return resultBuff;
	}

}


