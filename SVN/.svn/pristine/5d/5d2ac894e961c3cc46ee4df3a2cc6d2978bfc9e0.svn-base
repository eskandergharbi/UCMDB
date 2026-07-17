package com.nettom.ace.ucmdb.api.fnParser;

import java.io.File;
import java.io.FileNotFoundException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.stereotype.Component;

import com.mobinets.toolbox.ua.ActionEnum;
import com.nettom.ace.ucmdb.domain.dto.FnAutoLoadingModel;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.FnGPONHeader;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Component
public class FnGPONHeaderParser extends FnGenericParser  {
	
	private static final Log log = LogFactory.getLog(FnGPONHeaderParser.class);
	
	public static SimpleDateFormat DEFAULT_DATE_FORMAT = new SimpleDateFormat("dd-MM-yyyy");

	public FnAutoLoadingModel parseFiles(String folderPath, String versionId) {
		FnAutoLoadingModel fnAutoLoadingModel = new FnAutoLoadingModel();
		try
		{
			File folder = getFolder(folderPath);
			
			File[] fList = folder.listFiles();
			
			int nbOfElements = 0;
			String result = "";
			String files = "";
			Map<Integer, String> map = new HashMap<>();
			
			for (File file : fList)
			{
				
				Workbook workbook = null;
				
				try
				{
					workbook = getWorkBook(file);
				}
				catch(Exception io)
				{
					continue;
				}
				
				if(workbook == null)
					continue;
				
				String[] columns = { "OLT Equipment details (Rack no-GPON Card No-Slot no-Port no )", "OLT Card type", "OLT ODF Terminal detail Info (Rack no-ODF no -Port no)",
				        "Connectivity between ODF Terminal and ODF spliter connected", "ODF Spliter RACK Rack id-Sub rack id-Spliter No-port no", "Connectivity between ODF Terminal and ODF Fiber",
				        "ODF fiber type (ODF000)", "ODF Fiber Rack details (Rack no-ODF no-port no)", "ODF Fiber Rack details (Connection Status Connected / Not Connected)",
				        "FDH Cabinet Type (Spliter (S) or MDU (M))", "zone/project phase", "FDH id (OLT id-FDH No)", "FDH spliter detail Info(FDH No:Splitter No:Sub Rack id:Port No)",
				        "Access Point NO (FDH No: AP No: Port No)", "FTP NUM(FDH-AP-FTP)", "ATB Num (FHD-AP-FTP -ATB No is same as FTP)", "MDU Id info (FDH No-site id-MDU Cab no)",
				        "MDU Location Name", "ONT MDU SLNO START (top8 digits -static Batch No)", "ONT MDU SLNO END(end8 digits)", "Subno",
				        "Subscriber Info","SVLAN SIP","SVLAN IP (Internet)","SVLAN - IPTV","CVLAN_SIP","CVLAN_IP","CVLAN_IPTV","GPON_WIRE",	
				        "SIP_IP","MDU_EID","ONT_CONN_STATUS","MDU_TID","MDU_EQN","MDU_MDFH","DEVICE_NAME"};
				
				files += file.getName() + ",";
				
				Sheet sheet = workbook.getSheetAt(0);
				Iterator<Row> rowIterator = sheet.iterator();
				Row row = rowIterator.next();
				String userName = "";
				
				result += getFileTitle(file.getName());
				Boolean isAllowed = true;
				String exchange = null;
				
				while (rowIterator.hasNext())
				{
					// ignore first line
					row = rowIterator.next();
					
					if(row.getRowNum() < 1)
						continue;
					
					if(row.getRowNum() == 1)
					{
						Cell cellB = row.getCell(1);
						if(cellB != null)
							exchange = cellB.toString().trim();
						continue;
					}
					
					if(row.getRowNum() == 2)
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
						
						if(!isAllowed(userName, ActionEnum.get("IMPORT_GPON_HEADER_ACTION")))
						{
							result += getUserPermError(userName, "GPON HEADER");
							isAllowed = false;
							break;
						}
						else
						{
							result += getTableHeader();
							continue;
						}
					}
					
					if(row.getRowNum() == 3){
						
						Iterator<Cell> cellIterator = row.cellIterator();
						while (cellIterator.hasNext())
						{
							Cell cell = cellIterator.next();
							map.put(cell.getColumnIndex(), cell.getStringCellValue().trim());
						}
												
						continue;
					}
					
					String oltEquipmentDetails = null;
					String oltCardType = null;
					String odfTerminalDetailInfo = null;
					String connectivityOdfTerminalOdfSpliterConnected = null;
					String odfSpliterRACKNo = null;
					String connectivityOdfTerminalOdfFiber = null;
					String odfFiberType = null;
					String odfFiberRackDetails = null;
					String odfFiberRackDetailstatus= null;
					String fdhCabinetType = null;
					String zonePhase = null;
					String fdhId = null;
					String fdhSpliterDetailInfo = null;
					String accessPointNO = null;
					String ftpNum = null;
					String atbNum = null;
					String mduIdInfo = null;
					String mduLocationName = null;
					String ontMduSlnoStart = null;
					String ontMduSlnoEnd = null;
					String subNo = null;
					String subscriberInfo = null;
					String svlanSip = null;
					String svlanIp = null;
					String svlanIptv = null;
					String cvlanSip = null;
					String cvlanIp = null;
					String cvlanIptv = null;
					String gponWire = null;
					String sipIp = null;
					String mduEid = null;
					String ontConnStatus = null;
					String mduTid = null;
					String mduEqn = null;
					String mduMdfh = null;
					String deviceName = null;
					
					Iterator<Cell> cellIterator = row.cellIterator();
					
					if(isRowEmpty(row))
						break;
					
					while (cellIterator.hasNext())
					{
						Cell cell = cellIterator.next();
						switch (map.get(cell.getColumnIndex()))
						{
							case "OLT Equipment details (Rack no-GPON Card No-Slot no-Port no )":
								oltEquipmentDetails = cell.getStringCellValue();
								break;
							case "OLT Card type":
								oltCardType = cell.getStringCellValue();
								break;
							case "OLT ODF Terminal detail Info (Rack no-ODF no -Port no)":
								odfTerminalDetailInfo = cell.getStringCellValue();
								break;
							case "Connectivity between ODF Terminal and ODF spliter connected":
								connectivityOdfTerminalOdfSpliterConnected = cell.getStringCellValue();
								break;
							case "ODF Spliter RACK Rack id-Sub rack id-Spliter No-port no":
								odfSpliterRACKNo = cell.getStringCellValue();
								break;
							case "Connectivity between ODF Terminal and ODF Fiber":
								connectivityOdfTerminalOdfFiber = cell.getStringCellValue();
								break;
							case "ODF fiber type (ODF000)":
								odfFiberType = cell.getStringCellValue();
								break;
							case "ODF Fiber Rack details (Rack no-ODF no-port no)":
								odfFiberRackDetails = cell.getStringCellValue();
								break;
							case "ODF Fiber Rack details (Connection Status Connected / Not Connected)":
								odfFiberRackDetailstatus = cell.getStringCellValue();
								break;
							case "FDH Cabinet Type (Spliter (S) or MDU (M))":
								fdhCabinetType = cell.getStringCellValue();
								break;
							case "zone/project phase":
								zonePhase = cell.getStringCellValue();
								break;
							case "FDH id (OLT id-FDH No)":
								fdhId = cell.getStringCellValue();
								break;
							case "FDH spliter detail Info(FDH No:Splitter No:Sub Rack id:Port No)":
								fdhSpliterDetailInfo = cell.getStringCellValue();
								break;
							case "Access Point NO (FDH No: AP No: Port No)":
								accessPointNO = cell.getStringCellValue();
								break;
							case "FTP NUM(FDH-AP-FTP)":
								ftpNum = cell.getStringCellValue();
								break;
							case "ATB Num (FHD-AP-FTP -ATB No is same as FTP)":
								atbNum = cell.getStringCellValue();
								break;
							case "MDU Id info (FDH No-site id-MDU Cab no)":
								mduIdInfo = cell.getStringCellValue();
								break;
							case "MDU Location Name":
								mduLocationName = cell.getStringCellValue();
								break;
							case "ONT MDU SLNO START (top8 digits -static Batch No)":
								ontMduSlnoStart = String.valueOf(cell.getNumericCellValue());
								break;
							case "ONT MDU SLNO END(end8 digits)":
								ontMduSlnoEnd = cell.getStringCellValue();
								break;
							case "Subno":
								subNo  = String.valueOf(cell.getNumericCellValue());
								break;
							case "Subscriber Info":
								subscriberInfo = cell.getStringCellValue();
								break;	
							case "SVLAN SIP":
								svlanSip = String.valueOf(cell.getNumericCellValue());
								break;	
							case "SVLAN IP (Internet)":
								svlanIp = String.valueOf(cell.getNumericCellValue());
								break;	
							case "SVLAN - IPTV":
								svlanIptv =  String.valueOf(cell.getNumericCellValue());
								break;	
							case "CVLAN_SIP":
								cvlanSip  = String.valueOf(cell.getNumericCellValue());
								break;	
							case "CVLAN_IP":
								cvlanIp  = String.valueOf(cell.getNumericCellValue());
								break;	
							case "CVLAN_IPTV":
								cvlanIptv  = String.valueOf(cell.getNumericCellValue());
								break;	
							case "GPON_WIRE":
								gponWire = cell.getStringCellValue();
								break;	
							case "SIP_IP":
								sipIp = cell.getStringCellValue();
								break;	
							case "MDU_EID":
								mduEid = cell.getStringCellValue();
								break;	
							case "ONT_CONN_STATUS":
								ontConnStatus = cell.getStringCellValue();
								break;	
							case "MDU_TID":
								mduTid = cell.getStringCellValue();
								break;	
							case "MDU_EQN":
								mduEqn = cell.getStringCellValue();
								break;	
							case "MDU_MDFH":
								mduMdfh = cell.getStringCellValue();
								break;	
							case "DEVICE_NAME":
								deviceName = cell.getStringCellValue();
								break;	
						}
					}
				
					
					FnGPONHeader gponHeader = new FnGPONHeader(exchange, oltEquipmentDetails, oltCardType, odfTerminalDetailInfo, connectivityOdfTerminalOdfSpliterConnected, odfSpliterRACKNo, connectivityOdfTerminalOdfFiber, odfFiberType, odfFiberRackDetails, odfFiberRackDetailstatus, fdhCabinetType, zonePhase, fdhId, fdhSpliterDetailInfo, accessPointNO, ftpNum, atbNum, mduIdInfo, mduLocationName, ontMduSlnoStart, ontMduSlnoEnd, subNo, subscriberInfo, svlanSip, svlanIp, svlanIptv, cvlanSip, cvlanIp, cvlanIptv, gponWire, sipIp, mduEid, ontConnStatus, mduTid, mduEqn, mduMdfh, deviceName);
					
					
					try
					{
					UcmdbServiceProvider.getInstance().getFnGPONHeaderService().saveOrUpdateFnGPONHeader(gponHeader, versionId);
					result+=_appendMessage(INFO,row.getRowNum(), oltEquipmentDetails,CREATED_SUCCESSFULLY, null);

					}catch(Exception e)
					{
						log.error(e.getMessage(),e);
						result+=_appendMessage(ERROR,row.getRowNum(), oltEquipmentDetails, NOT_IMPORTED, e.getMessage());
					}
					nbOfElements++;
				}
				
			}
			
			fnAutoLoadingModel.setMessage(result);
			fnAutoLoadingModel.setFolder(folderPath);
			fnAutoLoadingModel.setFiles(files);
			fnAutoLoadingModel.setOperation("GPON HEADER Auto-loading");
			fnAutoLoadingModel.setNbOfElements(nbOfElements);
			
			fnAutoLoadingModel.setImportDate(sdf.format(new Date()));
			
		}catch(FileNotFoundException e) {
			log.error("Error while parsing GPON Header information: "+e.getMessage());
			fnAutoLoadingModel.setMessage(null);
		}
		catch(Exception e)
		{
			log.error("Error while parsing GPON Header information: " + e.getMessage(),e);
			fnAutoLoadingModel.setMessage(null);
		}
		return fnAutoLoadingModel;
		
	}

	
	
	
	
	
}
