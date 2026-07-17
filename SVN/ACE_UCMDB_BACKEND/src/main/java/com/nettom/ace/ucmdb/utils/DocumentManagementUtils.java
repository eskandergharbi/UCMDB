package com.nettom.ace.ucmdb.utils;

import java.io.File;

public class DocumentManagementUtils {
	
/*	public static Color getDarkerColor(Color color) {
		int red = color.getRed();
		int green = color.getGreen();
		int blue = color.getBlue();
		return new Color(red * 3 / 4, green * 3 / 4, blue * 3 / 4);
	}
	
	public static File bytesToFile(byte[] bytes) throws DocumentManagementException {
		File f = new File("imp");
		return bytesToFile(bytes, f);
		
	}
	
	public static File bytesToFile(byte[] bytes, File f) throws DocumentManagementException {
		FileOutputStream fileOutputStream;
		try
		{
			fileOutputStream = new FileOutputStream(f);
			fileOutputStream.write(bytes);
			fileOutputStream.flush();
			fileOutputStream.close();
		}
		catch(FileNotFoundException e)
		{
			throw new DocumentManagementException(e);
		}
		catch(IOException e)
		{
			throw new DocumentManagementException(e);
		}
		
		return f;
		
	}
	
	public static byte[] fileToBytes(File file) throws DocumentManagementException {
		byte[] b = new byte[(int) file.length()];
		try
		{
			FileInputStream fileInputStream = new FileInputStream(file);
			fileInputStream.read(b);
			fileInputStream.close();
		}
		catch(FileNotFoundException e)
		{
			throw new DocumentManagementException(e);
		}
		catch(IOException e1)
		{
			throw new DocumentManagementException(e1);
		}
		return b;
	}
	
	public static byte[] inputStreamToBytes(InputStream inputStream) throws DocumentManagementException {
		
		byte[] resultBuff = new byte[0];
		byte[] buff = new byte[1024];
		int k = -1;
		try
		{
			while ((k = inputStream.read(buff, 0, buff.length)) > -1)
			{
				byte[] tbuff = new byte[resultBuff.length + k]; // temp buffer size = bytes already read + bytes last read
				System.arraycopy(resultBuff, 0, tbuff, 0, resultBuff.length); // copy previous bytes
				System.arraycopy(buff, 0, tbuff, resultBuff.length, k);  // copy current lot
				resultBuff = tbuff; // call the temp buffer as your result buff
			}
		}
		catch(IOException e1)
		{
			throw new DocumentManagementException(e1);
		}
		return resultBuff;
	}*/
	
	public static void deleteDirectory(File file) {
		if(file.isDirectory())
		{
			
			// directory is empty, then delete it
			if(file.list().length == 0)
			{
				
				file.delete();
			}
			else
			{
				
				// list all the directory contents
				String files[] = file.list();
				
				for (String temp : files)
				{
					// construct the file structure
					File fileDelete = new File(file, temp);
					
					// recursive delete
					deleteDirectory(fileDelete);
				}
				
				// check the directory again, if empty then delete it
				if(file.list().length == 0)
				{
					file.delete();
				}
			}
			
		}
		else
		{
			// if file, then delete it
			file.delete();
		}
	}
	
/*	public static LinkedHashMap<FileInformation, List<FileInformation>> buildLinkedMapFileInformations(Collection<FileInformation> filesInformationforNode)
	{
		Map<FileInformation, List<FileInformation>> map = new HashMap<>();
		
		FileInformation root = buildAdjacentFileMap(filesInformationforNode, map);
		
		LinkedHashMap<FileInformation, List<FileInformation>> linkedMap = new LinkedHashMap<>();
		
		fillLinkedMap(root, linkedMap, map);
		
		return linkedMap;
	}
	
	
	public static FileInformation buildAdjacentFileMap(Collection<FileInformation> filesInformationforNode, Map<FileInformation, List<FileInformation>> map)
	{
		FileInformation root = null;
		for(FileInformation info : filesInformationforNode)
		{
			if(info.getParentFolder() == null)
				root = info;
			else
			{
				List<FileInformation> values = map.get(info.getParentFolder());
				if(values == null)
				{
					values = new ArrayList<>();
					map.put(info.getParentFolder(), values);
				}
				values.add(info);
			}
		}
		return root;
	}
	
	private static void fillLinkedMap(FileInformation root, LinkedHashMap<FileInformation, List<FileInformation>> linkedMap, Map<FileInformation, List<FileInformation>> map)
	{
		List<FileInformation> values = map.get(root);
		if(values != null)
		{
			for(FileInformation info : values)
			{
				List<FileInformation> list = linkedMap.get(root);
                if(list == null)
                {
                   list = new ArrayList<>();
                   linkedMap.put(root, list);
                }

				if(info.isDirectory())
				{
					list.add(info);
					fillLinkedMap(info, linkedMap, map);
				}
				else
				{
					list.add(info);
				}
			}
		}else
		{
			linkedMap.put(root, new ArrayList<>());
		}
	}
	
	public static List<FileInformation> getAllChilrenFiles(FileInformation root, LinkedHashMap<FileInformation, List<FileInformation>> linkedMap)
	{
		 List<FileInformation> childrenFiles = new ArrayList<>();
		 childrenFiles.add(root);
		 fillListFileInfos(root, childrenFiles, linkedMap);
		 
		 return childrenFiles;
	}
	
	private static void fillListFileInfos(FileInformation root, List<FileInformation> result, LinkedHashMap<FileInformation, List<FileInformation>> linkedMap)
	{
		List<FileInformation> values = linkedMap.get(root);
		if(values != null)
		{
			for(FileInformation info : values)
			{
				if(info.isDirectory())
				{
					result.add(info);
					fillListFileInfos(info, result, linkedMap);
				}
				else
				{
					result.add(info);
				}
			}
		}
	}*/
}
