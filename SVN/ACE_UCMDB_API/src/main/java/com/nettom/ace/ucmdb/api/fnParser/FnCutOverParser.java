package com.nettom.ace.ucmdb.api.fnParser;


import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;

import com.mobinets.nep.client.app.HasLogger;
import com.mobinets.toolbox.ua.ActionEnum;
import com.nettom.ace.ucmdb.domain.dto.CutoverInput;
import com.nettom.ace.ucmdb.domain.dto.FnAutoLoadingModel;
import com.nettom.ace.ucmdb.domain.model.network.Exchange;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Component
public class FnCutOverParser extends FnGenericParser implements HasLogger {
	public static SimpleDateFormat DEFAULT_DATE_FORMAT = new SimpleDateFormat("dd-MM-yyyy");
	
	public FnAutoLoadingModel parseFiles(String folderPath, String versionId) {
		FnAutoLoadingModel FnAutoLoadingModel = new FnAutoLoadingModel();
		try
		{
			getLogger().info("Begin Parsing CutOver From " + folderPath);
			if(null == folderPath || folderPath.isEmpty())
				throw new FileNotFoundException("Missing Folder Path");
			File folder = new File(folderPath);
			if(!folder.exists())
				throw new FileNotFoundException("Folder " + folder.getPath() + " not found");
			int nbOfElements = 0;
			String result = "";
			String files = "";
			File[] fList = folder.listFiles();
			for (File file : fList)
			{
				if(file.isFile())
				{
					FileInputStream fileInput = new FileInputStream(file);
					Workbook workbook = null;
					if(file.getAbsolutePath().endsWith(".xls"))
					{
						workbook = new HSSFWorkbook(fileInput);
					}
					else if(file.getAbsolutePath().endsWith(".xlsx"))
					{
						workbook = new XSSFWorkbook(fileInput);
					}
					else
					{
						getLogger().error("file should be .xsl or .xlsx");
						continue;
					}
					files += file.getName() + ",";
					
					Sheet sheet = workbook.getSheetAt(0);
					Iterator<Row> rowIterator = sheet.iterator();
					Row row = rowIterator.next();
					int rowIndex = 1;
					String userName = "";
					result += getFileTitle(file.getName());
					Boolean isAllowed = true;
					Map<Integer, String> map = new HashMap<>();
					
					List<CutoverInput> cutoverInputs = new ArrayList<CutoverInput>();
					String exchangeCode =null;
					
					while (rowIterator.hasNext())
					{
						// ignore first line
						row = rowIterator.next();
						rowIndex++;
						if(rowIndex == 2)
						{
							Cell cellB = row.getCell(1);
							if(cellB != null)
								userName = cellB.toString().trim();
							
							if(userName.contains(".")){
								try
								{
								  double user = Double.parseDouble(userName);
								  userName = ((int)user) +"";
								}catch (Exception e) {
									// TODO: handle exception
								}
							}
							
							if(!isAllowed(userName,ActionEnum.get("IMPORT_CUT_OVER")))
							{
								result += getUserPermError(userName, "exchange");
								isAllowed = false;
								break;
							}
							else
							{
								result += getTableHeader();
								continue;
							}
						}
						if(rowIndex == 3)
						{
							Iterator<Cell> cellIterator = row.cellIterator();
							Cell cellA = cellIterator.next();
							if(cellA != null)
								if("EXCHANGE".equals(cellA.getStringCellValue()))
								{
									
									Cell cellB = cellIterator.next();
									
									if(cellB != null)
										exchangeCode = cellB.getStringCellValue();
									continue;
								}
						}
						
						if(rowIndex == 4)
						{
							Iterator<Cell> cellIterator = row.cellIterator();
							while (cellIterator.hasNext())
							{
								Cell cell = cellIterator.next();
								map.put(cell.getColumnIndex(), cell.getStringCellValue().trim());
							}
							
							if(map.isEmpty()){
								result+=_appendMessage(ERROR,rowIndex, "CutOver File Template", NOT_IMPORTED, "File Does Not Match The Required Template");
								break;
						}
							
							continue;
						}
						
						String subscriberNumber = null;
						String port = null;
						String subscriberType = null;
						String wire = null;
						String mdfh = null;
						String mdfLine = null;
						String mdfH2 = null;
						String mdfH3 = null;
						String mdfH4 = null;
						String vpi = null;
						String vci = null;
						String vlanId = null;
						String mduSlno = null;
						String deviceOldName = null;
						String deviceNewName = null;
						
						Iterator<Cell> cellIterator = row.cellIterator();
						
						if(isRowEmpty(row))
							break;
						
						while (cellIterator.hasNext())
						{
							Cell cell = cellIterator.next();
							switch (map.get(cell.getColumnIndex()))
							{
								case "SUBNO(Tel. Number)":
									subscriberNumber = ((int)cell.getNumericCellValue())+""; 
									break;
								case "DEV/EQN - TID":
									port = cell.getStringCellValue();
									break;
								case "SUB_TYPE(8)":
									subscriberType = cell.getStringCellValue();
									break;
								case "WIRE(2)":
									wire = cell.getStringCellValue();
									break;
								case "MDFH(10)":
									mdfh = cell.getStringCellValue();
									break;
								case "MDF_LINE(10)":
									mdfLine = cell.getStringCellValue();
									break;
								case "MDF_H2(15)":
									mdfH2 = cell.getStringCellValue();
									break;
								case "MDF_H3(15)":
									mdfH3 = cell.getStringCellValue();
									break;
								case "MDF_H4(15)":
									mdfH4 = cell.getStringCellValue();
									break;
								case "VPI(service V Lan)":
									vpi = cell.getStringCellValue();
									break;
								case "VCI (Customer V-Lan)":
									vci = cell.getStringCellValue();
									break;
								case "VLAN_ID(10)":
									vlanId = cell.getStringCellValue();
									break;
								case "MDU_SLNO(15)":
									mduSlno = cell.getStringCellValue();
									break;
								case "DEVICE_NAMEV":
									deviceOldName = cell.getStringCellValue();
									break;
								case "DEVICE_NAMED":
									deviceNewName = cell.getStringCellValue();
									break;
							}
						}
												
						String identifier = "Exchange: " + exchangeCode + ", Subscriber Number: " + subscriberNumber + ", Port: " + port;
						nbOfElements++;
						
						if(exchangeCode == null || exchangeCode.isEmpty())
						{
							result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "Exchange code is mandatory");
							continue;
						}
						
						if(subscriberNumber == null || subscriberNumber.isEmpty())
						{
							result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "Subscriber Number is mandatory");
							continue;
						}
						
						if(port == null || port.isEmpty())
						{
							result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "Port is mandatory");
							continue;
						}
						
						Exchange exchangeMother =UcmdbServiceProvider.getInstance().getExchangeService().findByCodeAndVersionId(exchangeCode, versionId);
						if(exchangeMother == null)
						{
							result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "Exchange not found in NEP");
							continue;
						}
						
						try
						{
							CutoverInput rowInput = new CutoverInput();
							rowInput.setSubscriberNumber(subscriberNumber);
//							rowInput.setNewMsan(deviceNewName);
//							rowInput.setTid(port);
//
//							String realPortKey = getPortFromTid(port);
//							rowInput.setNewPort(realPortKey);
							
							cutoverInputs.add(rowInput);
							
							UcmdbServiceProvider.getInstance().getServiceTrailService().saveCutoverData( exchangeCode, rowInput,versionId);
							
							result += _appendMessage(INFO, rowIndex, identifier, UPDATED_SUCCESSFULLY, null);
						}
						catch(Exception e)
						{
							getLogger().error(e.getMessage(), e);
							result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, e.getMessage());
						}
					}
					if(isAllowed)
						result += "</table><br><br>";
					fileInput.close();
				}
			}
			FnAutoLoadingModel.setMessage(result);
			FnAutoLoadingModel.setFolder(folderPath);
			FnAutoLoadingModel.setFiles(files);
			FnAutoLoadingModel.setOperation("CutOver Auto-loading");
			FnAutoLoadingModel.setNbOfElements(nbOfElements);
			FnAutoLoadingModel.setImportDate(sdf.format(new Date()));
			getLogger().info("Finish Parsing CutOver !");
		}catch(FileNotFoundException e) {
			getLogger().error("Error while parsing CutOver : "+e.getMessage());
			FnAutoLoadingModel.setMessage(null);
		}
		catch(Exception e)
		{
			getLogger().error("Error while parsing CutOver : " + e.getMessage());
			FnAutoLoadingModel.setMessage(null);
		}
		return FnAutoLoadingModel;
	}
	
	private String getPortFromTid(String port) {
		String realPortKey = "";
		if(port != null)
		{
			String[] ports = port.split("/");
			if(ports != null)
				ports[0] = ports[0].replaceAll("[^0-9]", "");
			
			realPortKey = "1/" + ports[0] + "/" + ports[1] + "/0/" + ports[2];
		}
		return realPortKey;
	}
}