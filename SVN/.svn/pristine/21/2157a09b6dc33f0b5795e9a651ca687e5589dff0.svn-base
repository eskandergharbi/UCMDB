package com.nettom.ace.ucmdb.api.fnParser;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;

import com.mobinets.nep.client.app.HasLogger;
import com.nettom.ace.ucmdb.domain.dto.FnAutoLoadingModel;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.FnPreConnect;
import com.nettom.ace.ucmdb.domain.model.network.Exchange;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.OpticalSplitter;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
@Component
public class FnPreconnectParser extends FnGenericParser implements HasLogger {
	
	public static SimpleDateFormat DEFAULT_DATE_FORMAT = new SimpleDateFormat("dd-MM-yyyy");
	
	public FnAutoLoadingModel parseFiles(String folderPath, String versionId) {
		FnAutoLoadingModel FnAutoLoadingModel = new FnAutoLoadingModel();
		try
		{
			getLogger().info("Begin Parsing Preconnect From " + folderPath);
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
					Map<Integer, String> map = new HashMap<>();
					String userName = "";
					result += getFileTitle(file.getName());
					Boolean isAllowed = true;
					Iterator<Cell> cellIterator = row.cellIterator();
					while (cellIterator.hasNext())
					{
						Cell cell = cellIterator.next();
						map.put(cell.getColumnIndex(), cell.getStringCellValue().trim());
					}
					
					if(map.isEmpty())
					{
						result += _appendMessage(ERROR, rowIndex, "Preconnect File Template", NOT_IMPORTED, "File Does Not Match The Required Template");
						break;
					}
					
					while (rowIterator.hasNext())
					{
						row = rowIterator.next();
						cellIterator = row.cellIterator();
						String motherExchange = null;
						String olt = null;
						String fdh = null;
						String apDetails = null;
						String accessPointNO = null;
						String ftpNumber = null;
						String atbNumber = null;
						String buildingName = null;
						String buildingNumber = null;
						String floorNumber = null;
						String flatNumber = null;
						
						if(isRowEmpty(row))
							break;
						while (cellIterator.hasNext())
						{
							Cell cell = cellIterator.next();
							switch (map.get(cell.getColumnIndex()))
							{
								case "Mother Exchange":
									motherExchange = cell.getStringCellValue();
									break;
								case "OLT":
									olt = cell.getStringCellValue();
									break;
								case "FDH":
									fdh = cell.getStringCellValue();
									break;
								case "AP splitter detail Info":
									apDetails = cell.getStringCellValue();
									break;
								case "Access Point NO":
									CellType type = cell.getCellType();
									if(CellType.NUMERIC == type)
										accessPointNO = ((int) cell.getNumericCellValue()) + "";
									else
										accessPointNO = cell.toString();
									break;
								case "FTP NUM.":
									ftpNumber = cell.getStringCellValue();
									break;
								case "ATB Num":
									atbNumber = cell.getStringCellValue();
									break;
								case "Building Name":
									buildingName = cell.getStringCellValue();
									break;
								case "Building No":
									buildingNumber = cell.getStringCellValue();
									break;
								case "Floor No":
									floorNumber = cell.getStringCellValue();
									break;
								case "Flat No":
									flatNumber = cell.getStringCellValue();
									break;
							}
						}
						String identifier = "Mother Exchange: " + motherExchange + " , OLT: " + olt + " , FDH: " + fdh;
						nbOfElements++;
						int apcode;
						
						if(accessPointNO != null && !accessPointNO.trim().isEmpty())
						{
							
							String[] split = accessPointNO.split("-");
							
							if(split.length>1)
							{
								accessPointNO = split[split.length-1];
								
							}
							
							 String regex = "[0-9]+";
							  
						        Pattern p = Pattern.compile(regex);
		
						        Matcher m = p.matcher(accessPointNO);
						        if(m.matches()) {
						        	apcode = Integer.parseInt(split[split.length-1]);
						        	accessPointNO = String.format("%04d", apcode);
						        }
						}
						
						if(motherExchange == null || motherExchange.isEmpty())
						{
							result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "Mother Exchange is mandatory");
							continue;
						}
						
						if(olt == null || olt.isEmpty())
						{
							result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "OLT is mandatory");
							continue;
						}
						
						if(fdh == null || fdh.isEmpty())
						{
							result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "FDH is mandatory");
							continue;
						}
						
						Exchange exchangeMother = UcmdbServiceProvider.getInstance().getExchangeService().findByCodeAndVersionId(motherExchange, versionId);
						if(exchangeMother == null)
						{
							result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "Mother Exchange " + motherExchange + " not found in NEP");
							continue;
						}
						
						Exchange exchange = UcmdbServiceProvider.getInstance().getExchangeService().findByCodeAndVersionId(olt, versionId);
						if(exchange == null)
						{
							result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "Exchange " + olt + " not found in NEP");
							continue;
						}
						
						if(!exchange.getMotherExchange().equals(exchangeMother.getCode()))
						{
							result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "Exchange " + olt + " not under the mother exchange " + motherExchange + " in NEP");
							continue;
						}
						
						OpticalSplitter fdhNode = UcmdbServiceProvider.getInstance().getOpticalSplitterService()
								.getOpticalSplitterByCode( olt,fdh.trim(), versionId);
						if(fdhNode == null)
						{
							result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "FDH " + fdh.trim() + " not found in NEP");
							continue;
						}
						
						Odf apNode =  UcmdbServiceProvider.getInstance().getOdfService()
								.findAPByCode( olt, fdhNode.getId(),accessPointNO,versionId);
						if(apNode == null)
						{
							result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "AP " + accessPointNO + " not found in NEP");
							continue;
						}
						
						try
						{
							FnPreConnect preconnect = new FnPreConnect();
							
							preconnect.setOlt(olt);
							preconnect.setFdh(fdh);
							preconnect.setApSplitterInfo(apDetails);
							preconnect.setAp(accessPointNO);
							preconnect.setFtp(ftpNumber);
							preconnect.setAtb(atbNumber);
							preconnect.setBuildingName(buildingName);
							preconnect.setBuildingNo(buildingNumber);
							preconnect.setFloorNo(floorNumber);
							preconnect.setFlatNo(flatNumber);
							
							boolean exists = UcmdbServiceProvider.getInstance().getFnPreConnectService()
							.getIdenticalPreconnect(preconnect);
							if(exists)
								result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "Preconnect Already exists");
							
							else
							{
								preconnect = UcmdbServiceProvider.getInstance().getFnPreConnectService().saveOrUpdatePreconnect(preconnect, userName, versionId);
								result += _appendMessage(INFO, rowIndex, identifier, CREATED_SUCCESSFULLY, null);
							}
							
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
			FnAutoLoadingModel.setOperation("preconnect Auto-loading");
			FnAutoLoadingModel.setNbOfElements(nbOfElements);
			FnAutoLoadingModel.setImportDate(sdf.format(new Date()));
			getLogger().info("Finish Parsing Preconnect !");
			
		}catch(FileNotFoundException e) {
			getLogger().error("Error while parsing preconnect : "+e.getMessage());
			FnAutoLoadingModel.setMessage(null);
		}
		catch(Exception e)
		{
			getLogger().error("Error while parsing preconnect : " + e.getMessage());
			FnAutoLoadingModel.setMessage(null);
		}
		return FnAutoLoadingModel;
	}
}