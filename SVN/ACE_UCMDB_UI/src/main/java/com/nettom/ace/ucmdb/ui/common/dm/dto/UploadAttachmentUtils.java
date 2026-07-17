package com.nettom.ace.ucmdb.ui.common.dm.dto;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

import org.apache.tika.Tika;

public class UploadAttachmentUtils {
	public static boolean isValid(File file) {
		try {
			InputStream inputStream = new FileInputStream(file);
			String fileName = file.getName();
			String realFileType = identifyRealFileType(fileName, inputStream);
			String fileTypeFromFileName = identifyFileTypeFromFileName(fileName);
			Boolean isMatched = compareFileTypes(realFileType, fileTypeFromFileName);
			if (!isMatched) {
				return false;
			}

		} catch (Exception e) {
		}
		return true;
	}
	private static String identifyRealFileType(String fileName, InputStream inputStream) {
		Tika defaultTika = new Tika();
		String fileType;
		try {
			// Convert InputStream to ByteArrayInputStream for multiple reads
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			byte[] buffer = new byte[1024];
			int length;
			while ((length = inputStream.read(buffer)) != -1) {
				baos.write(buffer, 0, length);
			}
			byte[] data = baos.toByteArray();

			// Wrap the data in a ByteArrayInputStream
			InputStream reusableStream = new ByteArrayInputStream(data);

			// Write to a temporary file
			String filePath = System.getProperty("java.io.tmpdir") + File.separator + fileName;
			_createTempFile(new ByteArrayInputStream(data), filePath);

			// Verify file size
			File file = new File(filePath);

			// Detect file type using Tika
			fileType = defaultTika.detect(file);

			// Reset the reusable stream if needed
			reusableStream.reset();
		} catch (Exception e) {
			e.printStackTrace(); // Debugging
			fileType = "Unknown";
		}
		return fileType;
	}


	private static String identifyFileTypeFromFileName(String fileName) {
		Tika defaultTika = new Tika();
		String fileType = defaultTika.detect(fileName);
		return fileType;
	}
	private static Boolean compareFileTypes(String realFileType, String fileTypeFromFileName) {

		if (realFileType == null || fileTypeFromFileName == null)
			return false;

		if (realFileType.equalsIgnoreCase(fileTypeFromFileName))
			return true;

		return false;
	}
	public  static void _createTempFile(InputStream is, String filePath) throws Exception {
		OutputStream outputStream = null;
		try {
			File file = new File(filePath);
			outputStream = new FileOutputStream(file);

			int read = 0;
			byte[] bytes = new byte[1024];
			while ((read = is.read(bytes)) != -1) {
				outputStream.write(bytes, 0, read);
			}
		} finally {
			if (outputStream != null) {
				outputStream.close();
			}
		}
	}
}
