package com.nettom.ace.ucmdb.api.fnParser;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;

import com.mobinets.toolbox.ua.ActionEnum;
import com.nettom.ace.ucmdb.domain.dto.FnAutoLoadingModel;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;
import com.nettom.ace.ucmdb.domain.model.network.Exchange;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.CustomizableAttributesConstants;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvExchange;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Component
public class FnExchangeParser extends FnGenericParser{
	
	private static final Log log = LogFactory.getLog(FnExchangeParser.class);
	
	public static SimpleDateFormat DEFAULT_DATE_FORMAT = new SimpleDateFormat("dd-MM-yyyy");
	
	public FnAutoLoadingModel parseFiles(String folderPath, String versionId){
		FnAutoLoadingModel FnAutoLoadingModel = new FnAutoLoadingModel();
		try {
			log.info("Begin Parsing exchanges From "+folderPath);
			

			if (null == folderPath || folderPath.isEmpty()) 
				throw new FileNotFoundException("Missing Folder Path");


			File folder = new File(folderPath);
			if (!folder.exists()) 
				throw new FileNotFoundException ("Folder " + folder.getPath() + " not found");

			int nbOfElements = 0;
			String result ="";
			String files="";
			
			File[] fList = folder.listFiles();
			for (File file : fList) {
				if (file.isFile()) {

					FileInputStream fileInput = new FileInputStream(file);
					Workbook workbook = null;

					if (file.getAbsolutePath().endsWith(".xls")) {
						workbook = new HSSFWorkbook(fileInput);
					} else if (file.getAbsolutePath().endsWith(".xlsx")) {
						workbook = new XSSFWorkbook(fileInput);
					} else{
						log.error("file should be .xsl or .xlsx");
						continue;
					}

					
					files+=file.getName()+",";
					
					Map<String, ElementCustomizedAttribute> customizedAttributes = _loadCustomizableAttributes(PossibleNodeType.Exchange);
					
					Sheet sheet = workbook.getSheetAt(0);
					Iterator<Row> rowIterator = sheet.iterator();
					Row row = rowIterator.next();
					int rowIndex = 1;
					String userName="";
					
					result+=getFileTitle(file.getName());
					Boolean isAllowed = true;
					Map<Integer, String> map = new HashMap<>();
					while (rowIterator.hasNext()) {
						// ignore first line
						row = rowIterator.next();
						rowIndex++;
						if(rowIndex==2){
							Cell cellB = row.getCell(1);
							if(cellB!=null)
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
							if(!isAllowed(userName, ActionEnum.get("IMPORT_EXCHANGE_ACTION"))){
								result+=getUserPermError(userName,"exchanges");
								isAllowed = false;
								break;
							}
							else{
								result+=getTableHeader();
								continue;
							}
						}

						if(rowIndex==3){
							
							Iterator<Cell> cellIterator = row.cellIterator();
							
							while (cellIterator.hasNext())
							{
								Cell cell = cellIterator.next();
								map.put(cell.getColumnIndex(), cell.getStringCellValue().trim());
								
							}
							
							if(map.isEmpty()){
								result+=_appendMessage(ERROR,rowIndex, "Exchange File Template", NOT_IMPORTED, "File Does Not Match The Required Template");
								break;
							}
							continue;
								
						}
						
						String area = "01";
						String code = null;
						String name = null;
						String type = null;
						String system = null;
						String note1 = null;
						String note2 =null;
						String eid = null;
						String motherExchange = null;
//						String siteId = row.getCell(9) != null ? row.getCell(9).toString() : null;
//						String capacityStr = row.getCell(10) != null ? row.getCell(10).toString() : null;
//						String msan = row.getCell(11) != null ? row.getCell(11).toString() : null;
//						String section = row.getCell(12)!= null ? row.getCell(12).toString() : null;
//						String workArea = row.getCell(13) != null ? row.getCell(13).toString() : null;
//						String note3 = row.getCell(14) != null ? row.getCell(14).toString() : null;
//						String note4 = row.getCell(15) != null ? row.getCell(15).toString() : null;
//						String note5 = row.getCell(16) != null ? row.getCell(16).toString() : null;
//						String networkOrder = row.getCell(17) != null ? row.getCell(17).toString() : null;
//						String singleOrder = row.getCell(18) != null ? row.getCell(18).toString() : null;
//						String region = row.getCell(19) != null ? row.getCell(19).toString() : null;
//						String location = row.getCell(20) != null ? row.getCell(20).toString() : null;
//						String installationDateStr = row.getCell(21) != null ? row.getCell(21).toString() : null;
//						String status = row.getCell(22) != null ? row.getCell(22).toString() : null;
						
						String from =null;
						String to=null;
						String lattitude=null;
						String longitude=null;
						String propertyId = null;
						
						Iterator<Cell> cellIterator = row.cellIterator();
						
						if(isRowEmpty(row))
							break;
						
						while (cellIterator.hasNext())
						{
							Cell cell = cellIterator.next();
							
							switch(map.get(cell.getColumnIndex())){
								case "Exchange Code":
									code = cell.getStringCellValue();
									break;
								case "Exchange Name":
									name = cell.getStringCellValue();
									break;
								case "Exchange Type":
									type = cell.getStringCellValue();
									break;
								case "Exchange System":
									system = cell.getStringCellValue();
									break;
								case "Notes-1":
									note1 = cell.toString();
									break;
								case "Notes-2":
									note2 = cell.toString();
									break;
								case "EID":
									eid = cell.getStringCellValue();
									break;
								case "Mother Exchange":
									motherExchange = cell.getStringCellValue();
									break;
								case "From":
									from = cell.getStringCellValue();
									break;
								case "To":
									to = cell.getStringCellValue();
									break;
								case "Location-N":
									lattitude = cell.toString().trim();
									break;
								case "Location-E":
									longitude = cell.toString().trim();
									break;
								case "Property ID":
									propertyId = cell.toString().trim();
									break;
							}
						}
						
						
						
						
						String identifier = "Exchange: "+code +", Area: "+area;
						nbOfElements++;
						
						if(code == null || code.isEmpty()){
							result+=_appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "Exchange code is mandatory");
							continue;
						}

						/*if(area == null || area.isEmpty()){
							result+=_appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "Area is mandatory");
							continue;
						}*/
						
						/*if(siteId == null || siteId.isEmpty()){
							result+=_appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "Site is mandatory");
							continue;
						}*/

						Exchange exchangeMother = null;
						if(motherExchange!=null && !motherExchange.isEmpty()){
							exchangeMother = UcmdbServiceProvider.getInstance().getExchangeService().findByCodeAndVersionId(motherExchange, versionId);
							if(exchangeMother == null){
								result+=_appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "Mother Exchange not found in NEP");
								continue;
							}	
						}
						
						
						
						if(propertyId == null || propertyId.trim().isEmpty())
						{
							result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "Property ID is missing");
							continue;
						}
						
						Site site = UcmdbServiceProvider.getInstance().getSiteService().getSiteByPropertyId(versionId, propertyId);
						if(site == null)
						{
							Double longitudeF = null, lattitudeF = null;
							if(longitude != null && lattitude != null)
							{
								try
								{
									longitudeF = Double.parseDouble(longitude);
									lattitudeF = Double.parseDouble(lattitude);
								}
								catch(NumberFormatException formatException)
								{
									result += _appendMessage(WARNING, rowIndex, identifier, NOT_SAVED, "Invalid Format for Longitude/Latitude");
								}
							}
							
							site = UcmdbServiceProvider.getInstance().getSiteService().addSite(versionId, propertyId, longitudeF, lattitudeF);
							
							if(site == null)
							{
								result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "Couldn't create Site");
								continue;
							}
						}
						
						LocalDateTime installationDate = null;
						/*if(installationDateStr != null && !installationDateStr.trim().isEmpty())
						{
							try {
								installationDate = DEFAULT_DATE_FORMAT.parse(installationDateStr);
							}catch (Exception e) {
								result+=_appendMessage(ERROR,rowIndex, identifier, NOT_IMPORTED, "Wrong installation date format");
							}
						}*/
						
						NetStatus netStatus = null;
						/*if (status != null && !status.trim().isEmpty()) {

							 netStatus = autoLoadingDataLoader.getNetStatusByName(status);

							if (netStatus == null) {
								result+=_appendMessage(ERROR,rowIndex, identifier, NOT_IMPORTED, "wrong status value '" + status);
							}
						} */
						
						Integer capacity = null;
						/*if(capacityStr != null && capacityStr.isEmpty())
						{
							capacity = Integer.parseInt(capacityStr);
						}*/
						
						try{
							Map<String,ElementAdditionalInfo> existingAddInfos = new HashMap<>();
							InvExchange existingExchange = UcmdbServiceProvider.getInstance().getInvExchangeService().findByCodeAndVersionId(code, versionId);
							Exchange existingExchange1=null;
							if(existingExchange == null){
								
								existingExchange = new InvExchange();
								existingExchange.setArea(area);
								existingExchange.setCode(code);
								existingExchange.setName(name);
								existingExchange.setExchType(type);
								existingExchange.setSystem(system);
								existingExchange.setNote(note1);
								existingExchange.setNote2(note2);
								//existingExchange.setEid(eid);
								existingExchange.setMotherExc(motherExchange);
								existingExchange.setSiteId(site.getId());
								existingExchange.setCapacity(capacity);
							/*	existingExchange.setMsan(msan);
								existingExchange.setDivision(section);
								existingExchange.setWorkArea(workArea);
								existingExchange.setNote3(note3);
								existingExchange.setNote4(note4);
								existingExchange.setNote5(note5);
								existingExchange.setNetworkOrder(networkOrder);
								existingExchange.setSingleOrder(singleOrder);
								existingExchange.setRegion(region);
								existingExchange.setExchangeLocation(location);			*/					
								existingExchange.setInstallationDate(installationDate);
								if(netStatus!=null)
								existingExchange.setNetStatus(netStatus.getId());
								existingExchange.setToSubNo(to);
								existingExchange.setFromSubNo(from);
								existingExchange.setInsertBy(userName);
								 existingExchange1 = UcmdbServiceProvider.getInstance().getExchangeService().saveExchange(existingExchange, versionId);
								result+=_appendMessage(INFO,rowIndex, identifier, CREATED_SUCCESSFULLY, null);
								
							}
							else{
								existingExchange.setArea(area);
								existingExchange.setCode(code);
								existingExchange.setName(name);
								existingExchange.setExchType(type);
								existingExchange.setSystem(system);
								existingExchange.setNote(note1);
								existingExchange.setNote2(note2);
								//existingExchange.setEid(eid);
								existingExchange.setMotherExc(motherExchange);
								existingExchange.setSiteId(site.getId());
								existingExchange.setCapacity(capacity);
//								existingExchange.setMsan(msan);
//								existingExchange.setDivision(section);
//								existingExchange.setWorkArea(workArea);
//								existingExchange.setNote3(note3);
//								existingExchange.setNote4(note4);
//								existingExchange.setNote5(note5);
//								existingExchange.setNetworkOrder(networkOrder);
//								existingExchange.setSingleOrder(singleOrder);
//								existingExchange.setRegion(region);
//								existingExchange.setExchangeLocation(location);								
								existingExchange.setInstallationDate(installationDate);
								if(netStatus!=null)
								existingExchange.setNetStatus(netStatus.getId());
								existingExchange.setToSubNo(to);
								existingExchange.setFromSubNo(from);
								existingExchange.setVersionId(versionId);
								existingExchange.setChangedby(userName);
								existingExchange1 = UcmdbServiceProvider.getInstance().getExchangeService().saveExchange(existingExchange, versionId);
								result+=_appendMessage(INFO,rowIndex, identifier, UPDATED_SUCCESSFULLY, null);
															
								List<ElementAdditionalInfo> existingAddInfosList = UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().
										getElementAdditionalInfo(versionId,existingExchange.getId()).stream().collect(Collectors.toList());
								if (existingAddInfosList != null)
									for (ElementAdditionalInfo elementAdditionalInfo : existingAddInfosList) {
										existingAddInfos.put(elementAdditionalInfo.getAttribute().toLowerCase(), elementAdditionalInfo);
									}
						}

						
						result+= _processAdditionalInfo(versionId, customizedAttributes, rowIndex,
								userName,CustomizableAttributesConstants.EID,  eid, identifier, existingAddInfos, existingExchange);
						result+= _processAdditionalInfo(versionId, customizedAttributes, rowIndex,
								userName,CustomizableAttributesConstants.GLAT,  lattitude, identifier, existingAddInfos, existingExchange);
						result+= _processAdditionalInfo(versionId, customizedAttributes, rowIndex,
								userName,CustomizableAttributesConstants.GLONG,  longitude, identifier, existingAddInfos, existingExchange);

						}
						catch(Exception e){
							log.error(e.getMessage(),e);
							result+=_appendMessage(ERROR,rowIndex, identifier, NOT_IMPORTED, e.getMessage());
						}
					}
					if(isAllowed)
						result+="</table><br><br>";
					fileInput.close();
				}
			}
			FnAutoLoadingModel.setMessage(result);
			FnAutoLoadingModel.setFolder(folderPath);
			FnAutoLoadingModel.setFiles(files);
			FnAutoLoadingModel.setOperation("Exchanges Auto-loading");
			FnAutoLoadingModel.setNbOfElements(nbOfElements);
			
			FnAutoLoadingModel.setImportDate(sdf.format(new Date()));
			
			log.info("Finish Parsing Exchanges !");
			
		}catch(FileNotFoundException e) {
			log.error("Error while parsing exchanges : "+e.getMessage());
			FnAutoLoadingModel.setMessage(null);
		}
		catch (Exception e) {
			log.error("Error while parsing exchanges : "+e.getMessage(),e);
			FnAutoLoadingModel.setMessage(null);
		}
		return FnAutoLoadingModel;
	}
	
	
	private String _processAdditionalInfo(String versionId, Map<String, ElementCustomizedAttribute> customizedAttributes, int rowIndex, String userName, String attribute, String value,
			 String identifier, Map<String, ElementAdditionalInfo> existingAddInfos, InvExchange existingExchange) {
		
		String addInfoResult="";
		addInfoResult+=_addFixedAddInfo(versionId, identifier,rowIndex,userName,existingExchange.getId(),ElementType.Exchange, customizedAttributes,attribute, value, existingAddInfos);
		return addInfoResult;
	}
	
	
	
	public Map<String, ElementCustomizedAttribute> _loadCustomizableAttributes(PossibleNodeType nodeType){

		Map<String, ElementCustomizedAttribute> customizedAttributes = new HashMap<>();
		
		Set<String> elementCustomizedAttributesNamesLowerCase = new HashSet<>(Arrays.asList(new String[] {
				CustomizableAttributesConstants.EID.toLowerCase() , CustomizableAttributesConstants.GLAT.toLowerCase(), CustomizableAttributesConstants.GLONG.toLowerCase()}));

		try {
			customizedAttributes.putAll(UcmdbServiceProvider.getInstance().getElementCustomizedAttributeService().getExistingCustomizedAttributesByTypes(elementCustomizedAttributesNamesLowerCase, nodeType));
		} catch (Exception e) {
			log.error("Error while loading customizable attributes : "+e.getMessage(),e);
		}
		
		return customizedAttributes;
	}


}
