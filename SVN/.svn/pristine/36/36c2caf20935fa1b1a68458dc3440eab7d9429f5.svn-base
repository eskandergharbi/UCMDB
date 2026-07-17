package com.nettom.ace.ucmdb.api.fnParser;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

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
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.OpticalSplitterType;
import com.nettom.ace.ucmdb.domain.model.catalog.template.InvPhysConfTemplate;
import com.nettom.ace.ucmdb.domain.model.network.Exchange;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.OpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.CustomizableAttributesConstants;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrame;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOpticalSplitter;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;

import java.util.Arrays;
import java.util.Date;
import java.io.File;
import java.io.FileInputStream;
@Component
public class FnFDHParser extends FnGenericParser{
	
	private static final Log log = LogFactory.getLog(FnFDHParser.class);
	
	public FnAutoLoadingModel parseFiles(String folderPath, Set<String> cabinetTypes,String versionId){
		FnAutoLoadingModel FnAutoLoadingModel = new FnAutoLoadingModel();
		try {
			log.info("Begin Parsing FDHs From "+folderPath);
			

			if (null == folderPath || folderPath.isEmpty()) 
				throw new FileNotFoundException ("Missing Folder Path");


			File folder = new File(folderPath);
			if (!folder.exists()) 
				throw new FileNotFoundException ("Folder " + folder.getPath() + " not found");

			int nbOfElements = 0;
			String result ="";
			String files="";
			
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
						log.error("file should be .xls or .xlsx");
						continue;
					}
					
					files += file.getName() + ",";
					
//					Map<String, ElementCustomizedAttribute> customizedAttributes = _loadCustomizableAttributes(PossibleNodeType.Optical_Splitter);
					
					Sheet sheet = workbook.getSheetAt(0);
					Iterator<Row> rowIterator = sheet.iterator();
					Row row = rowIterator.next();
					Map<Integer, String> map = new HashMap<>();
					int rowIndex = 1;
					String userName = "";
					String exchangeCode = null;
					
					result += getFileTitle(file.getName());
					Boolean isAllowed = true;
					
					Exchange exchange = null;
					
					while (rowIterator.hasNext())
					{
						// ignore first line
						row = rowIterator.next();
						rowIndex++;
						Iterator<Cell> cellIterator = row.cellIterator();
						
						if(rowIndex == 2)
						{
							Cell cellA = cellIterator.next();
							if(cellA != null)
							{
								if("Exchange".equalsIgnoreCase(cellA.getStringCellValue().trim()))
								{
									
									Cell cellB = cellIterator.next();
									
									if(cellB != null)
										exchangeCode = cellB.getStringCellValue();
									
									if(exchangeCode == null || exchangeCode.isEmpty())
									{
										result += _appendMessage(ERROR, rowIndex, "Exchange Code", NOT_IMPORTED, "Exchange Code is mandatory");
										break;
									}
									
									exchange =  UcmdbServiceProvider.getInstance().getExchangeService().findByCodeAndVersionId(exchangeCode, versionId);
									
									if(exchange == null)
									{
										result += _appendMessage(ERROR, rowIndex, "Exchange Code: " + exchangeCode, NOT_IMPORTED, "Exchange not found");
										break;
									}
									
									continue;
								}
							}
							else
							{
								result += _appendMessage(ERROR, rowIndex, "Exchange Code", NOT_IMPORTED, "Exchange Code is mandatory");
								break;
							}
						}
						
						if(rowIndex == 3)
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
							
							if(!isAllowed(userName, ActionEnum.get("IMPORT_OPTICAL_SPLITTER")))
							{
								result += getUserPermError(userName, "FDH");
								isAllowed = false;
								break;
							}
							else
							{
								result += getTableHeader();
								continue;
							}
							
						}
						
						if(map == null || map.isEmpty())
						{
							if(isRowEmpty(row))
								continue;
							while (cellIterator.hasNext())
							{
								Cell cell = cellIterator.next();
								map.put(cell.getColumnIndex(), cell.toString().trim());
							}
							
							if(map != null && !map.isEmpty())
								if(!map.containsValue("FDH id (OLT id-FDH No)"))
									map.clear();
								
							continue;
						}
						
						String objectId = null;
						String splitterDetails = null;
						String fdhCode = null;
						String oltName = null;
						String odfType = null;
						String odfRackNo = null;
						String fdhType = null;
						String fdhCabinetType = null;
						String apCode = null;
						String apType = null;

						if(isRowEmpty(row))
							break;
						
						while (cellIterator.hasNext())
						{
							Cell cell = cellIterator.next();
							switch (map.get(cell.getColumnIndex()))
							{
								case "FDH id (OLT id-FDH No)":
									objectId = cell.getStringCellValue();
									break;
								case "FDH splitter detail Info(FDH No:Splitter No:Sub Rack id:Port No)":
									splitterDetails = cell.getStringCellValue();
									break;
								case "DEVICE_NAME":
									oltName = cell.getStringCellValue();
									break;
								case "ODF fiber type (ODF000)":
									odfType = cell.toString().trim();
									break;
								case "ODF Fiber Rack details (Rack no-ODF no-port no)":
									odfRackNo = cell.toString().trim();
									break;
								case "FDH CAPACITY (OPTICAL_SPLITTER_1:16)":
									fdhType = cell.toString().trim();
									break;
								case "FDH Cabinet Type":
									fdhCabinetType = cell.toString().trim();
									break;
								case "AP CODE":
									apCode = cell.toString().trim();
									break;
								case "AP TYPE (INTERNAL_8 , INTERNAL_16 , INTERNAL_32 , EXTERNAL_8 , EXTERNAL_16 ,  EXTERNAL_32 )":
									apType = cell.toString().trim();
									break;
									
							}
							
						}
						
						String identifier = "FDH ID: " + objectId + ", FDH splitter detail Info: " + splitterDetails;
						
						nbOfElements++;
						
						if(objectId == null || objectId.isEmpty())
						{
							result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "FDH ID is mandatory");
							continue;
						}
						
						if(splitterDetails == null || splitterDetails.isEmpty())
						{
							result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "FDH splitter detail Info is mandatory");
							continue;
						}
						if(fdhCabinetType == null || fdhCabinetType.isEmpty())
						{
							result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "FDH cabinet type is mandatory");
							continue;
						}
				        if (fdhCabinetType != null && !fdhCabinetType.isEmpty() && !cabinetTypes.contains(fdhCabinetType)) {
							result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "FDH cabinet type must be one of the follwoing valid values : " +  String.join(";", cabinetTypes));
							continue;
				        } 
						
						
						Site site = UcmdbServiceProvider.getInstance().getSiteService().loadById(exchange.getSite());
						
						String[] oltIdFdhCodePair = objectId.split("-");
						int slot = 0;
						
						if(oltIdFdhCodePair.length == 2 && !oltIdFdhCodePair[1].trim().isEmpty())
							fdhCode = oltIdFdhCodePair[1];
						else
						{
							fdhCode = objectId;
						}
						
						String fdhName = exchangeCode+"_"+fdhCode+"_"+"FD";

						
						String[] splitterDetailsPair = splitterDetails.split("-");
						
						try
						{
							if(splitterDetailsPair.length == 2 && !splitterDetailsPair[1].trim().isEmpty())
								slot = Integer.parseInt(splitterDetailsPair[1]);
							else
								slot = Integer.parseInt(splitterDetails);
						}
						catch(NumberFormatException numberFormatException)
						{
							result += _appendMessage(WARNING, rowIndex, identifier, NOT_SAVED, "Invalid Format for Port No");
							continue;
						}
						
						try
						{
//							Map<String, ElementAdditionalInfo> existingAddInfos = new HashMap<>();
							
							OpticalSplitter existingFDH = UcmdbServiceProvider.getInstance().getOpticalSplitterService().getOpticalSplitterByCode(versionId, fdhCode, exchangeCode);
							
							boolean fdhExists = (existingFDH != null);
							
							InvPhysConfTemplate autoLoadingTemplate = null;
							InvOpticalSplitter op = new InvOpticalSplitter();
						
							if(!fdhExists)
							{
								existingFDH = new OpticalSplitter();
								OpticalSplitterType type = UcmdbServiceProvider.getInstance().getOpticalSplitterTypeService().getDefaultOpticalSplitterType();
								existingFDH.setType(type.getId());
								op.setTypeId(type.getId());
								autoLoadingTemplate = UcmdbServiceProvider.getInstance().getInvPhysConfTemplateService().getPhysicalConfigurationTemplateByName("AUTO_LOADING");
								
								if(autoLoadingTemplate == null)
									result += _appendMessage(WARNING, rowIndex, identifier, "Board Not Saved", "Auto-Loading Template not found");
							}
							
							existingFDH.setObjectId(fdhName);
							existingFDH.setName(fdhName);
							existingFDH.setSite(site.getId());
							existingFDH.setExchangeCode(exchangeCode);
							existingFDH.setCode(fdhCode);
							
							op.setObjectId(fdhName);
							op.setName(fdhName);
							op.setSiteId(site.getId());
							op.setExchangeCode(exchangeCode);
							op.setCode(fdhCode);
							op.setVersionId(versionId);
							if(fdhType != null && !fdhType.isEmpty())
							existingFDH = UcmdbServiceProvider.getInstance().getOpticalSplitterService().saveOpticalSplitter(op,versionId) ;
							else
								existingFDH =	UcmdbServiceProvider.getInstance().getOpticalSplitterService().createOpticalSplitterWithSpecifiedTemplate(existingFDH,autoLoadingTemplate,versionId);
							if(existingFDH!=null && apCode!=null && !apCode.trim().isEmpty()) {
								String apIdentifier = "FDH ID: " + objectId + ", AP CODE " + apCode + ", AP TYPE: " + apType;
									
								try {
									
									if(apType == null || apType.trim().isEmpty())
										result += _appendMessage(WARNING, rowIndex, apIdentifier, NOT_SAVED, "AP not saved : missing mandatory field : AP TYPE");

										else {
											if(apCode.length()<4) {
												for (int i = 0; i < 4 - apCode.length(); i++)
													apCode = "0" + apCode;
											}

											Odf existingAp = UcmdbServiceProvider.getInstance().getOdfService().findAPByCode(versionId, apCode, existingFDH.getID_NPT(), exchangeCode);
											String apName =  exchangeCode+"_"+fdhCode+"_"+apCode+"_AP";

											boolean apExists = (existingAp != null);

											if(apExists)
												result += _appendMessage(WARNING, rowIndex, apIdentifier, "Already Exists", "AP with Code: "+ apCode + " on FDH : " + fdhCode + " already exists");
											else {
												InvFiberDistributionFrame invFiberDistributionFrame = new InvFiberDistributionFrame();
												invFiberDistributionFrame.setName(apName);
												invFiberDistributionFrame.setObjectId(apName);
												invFiberDistributionFrame.setTypeId(apType);
												invFiberDistributionFrame.setSiteId(site.getId());
												invFiberDistributionFrame.setSiteObjectId(site.getObjectId());
												invFiberDistributionFrame.setSiteName(site.getName());
												invFiberDistributionFrame.setChangedby(userName);
												invFiberDistributionFrame.setCode(apCode);
												invFiberDistributionFrame.setExchangeCode(exchangeCode);
												
												invFiberDistributionFrame.setParentType(OspParentType.OPTICALSPLITTER);
												invFiberDistributionFrame.setParentNodeId(existingFDH.getID_NPT());
												existingAp =UcmdbServiceProvider.getInstance().getOdfService()
														.saveOdf(invFiberDistributionFrame,versionId,false);
												result+=_appendMessage(INFO,rowIndex, apIdentifier, CREATED_SUCCESSFULLY, null);
											}
										}
								}catch (Exception e) {
									result+=_appendMessage(ERROR,rowIndex, apIdentifier, NOT_SAVED, e.getMessage());
								}
							}
							int slotStartIndex = 1;
							
							try
							{
								//change opticalsplitter to op
								slotStartIndex = UcmdbServiceProvider.getInstance().getNodeShelfService().getShefldStartRu(op);
							}
							catch(Exception e)
							{
								log.error(e.getMessage(), e);
							}
							
							
							for (int slotindex = slotStartIndex; slotindex <= slot; slotindex++)
							{
								try
								{
									UcmdbServiceProvider.getInstance().getNodeBoardService().addBoard(op, UcmdbServiceProvider.getInstance().getNodeBoardService().getFdhBoardBeanToSave(op, slotindex, versionId), versionId);
								}
								catch(UcmdbException nptexception)
								{
									String message = nptexception.getMessage();
									
									if(nptexception.getMessage().equals("Already Exists..."))
										message = "Board at index "+slotindex+ " already exists on the specified slot";
									
									result += _appendMessage(WARNING, rowIndex, identifier, "Board  at index "+slotindex+ " Not Saved", message);
								}
								
							}
							Map<String, String> additionalInfos = new HashMap<String, String>();
							additionalInfos.put("FDH_CABINET_TYPE", fdhCabinetType);
							UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
							.addOrUpdateElementAdditionalInfos(versionId, userName, existingFDH.getID_NPT(), ElementType.Optical_Splitter, additionalInfos);
							
							result += _appendMessage(INFO, rowIndex, identifier, fdhExists ? UPDATED_SUCCESSFULLY : CREATED_SUCCESSFULLY, null);
							
							String odfIdentifier = "Exchange : " + exchangeCode + ", ODF ID" + oltName + "_ODF";
							if(oltName == null || oltName.isEmpty())
							{
								result += _appendMessage(ERROR, rowIndex, odfIdentifier, "ODF Not Saved", "Device Name is mandatory");
								continue;
							}
							if(odfType == null || odfType.isEmpty())
							{
								result += _appendMessage(ERROR, rowIndex, odfIdentifier, "ODF Not Saved", "ODF fiber type is mandatory");
								continue;
							}
							
							try
							{
								autoCreateOdf(oltName, odfType, odfRackNo, site, versionId, userName, exchangeCode);
								result += _appendMessage(INFO, rowIndex, odfIdentifier, CREATED_SUCCESSFULLY, null);

							}
							catch(Exception e)
							{
								log.error(e.getMessage(), e);
								result += _appendMessage(ERROR, rowIndex, odfIdentifier, "ODF Not Saved", e.getMessage());
							}
							
							// TODO Check if physical configuration exists, 
//							if(fdhExists)
//							{
//								List<ElementAdditionalInfo> existingAddInfosList = autoLoadingDataLoader.getElementAdditionalInfo(existingFDH.getID_NPT(), versionName);
//								if(existingAddInfosList != null)
//									for (ElementAdditionalInfo elementAdditionalInfo : existingAddInfosList)
//										existingAddInfos.put(elementAdditionalInfo.getAttribute().toLowerCase(), elementAdditionalInfo);
//							}
//							
//							String fdhCabinetType = null;
//							String info = null;
//							String info2 = null;
//							String fdhSize = null;
//							String address2 = null;
//							String address = null;
//							String workedDate = null;
//							String workedBy = null;
//							String gLat = null;
//							String gLong = null;
//							String city = null;
//							String wilayat = null;
//							String governorate = null;
//							
//							result += _processAdditionalInfo(versionName, customizedAttributes, rowIndex, userName, fdhCabinetType, info, info2, fdhSize, address2, address, workedDate, workedBy, gLat,
//							        gLong, city, wilayat, governorate, identifier, existingAddInfos, existingFDH);
							
						}
						catch(Exception e)
						{
							log.error(e.getMessage(), e);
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
			FnAutoLoadingModel.setOperation("FDHs Auto-loading");
			FnAutoLoadingModel.setNbOfElements(nbOfElements);
			
			FnAutoLoadingModel.setImportDate(sdf.format(new Date()));
			
			log.info("Finish Parsing FDHs !");
			
		}catch(FileNotFoundException e) {
			log.error("Error while parsing FDHs : "+e.getMessage());
			FnAutoLoadingModel.setMessage(null);
		}
		catch (Exception e) {
			log.error("Error while parsing FDHs : "+e.getMessage(),e);
			FnAutoLoadingModel.setMessage(null);
		}
		return FnAutoLoadingModel;
	}


	
	
	
	public Map<String, ElementCustomizedAttribute> _loadCustomizableAttributes(PossibleNodeType nodeType){

		Map<String, ElementCustomizedAttribute> customizedAttributes = new HashMap<>();
		
		Set<String> elementCustomizedAttributesNamesLowerCase = new HashSet<>(Arrays.asList(new String[] {
				CustomizableAttributesConstants.FDH_CABINET_TYPE.toLowerCase(), CustomizableAttributesConstants.ADDRESS.toLowerCase(),
				CustomizableAttributesConstants.ADDRESS_2.toLowerCase(),
				CustomizableAttributesConstants.INFO.toLowerCase(), CustomizableAttributesConstants.INFO2.toLowerCase(),
				CustomizableAttributesConstants.FDH_SIZE.toLowerCase(),
				CustomizableAttributesConstants.WORKED_DATE.toLowerCase(),
				CustomizableAttributesConstants.WORKED_BY.toLowerCase(),
				CustomizableAttributesConstants.GLAT.toLowerCase(), CustomizableAttributesConstants.GLONG.toLowerCase(),
				CustomizableAttributesConstants.CITY.toLowerCase(),
				CustomizableAttributesConstants.WILAYAT.toLowerCase(),
				CustomizableAttributesConstants.GOVERNORATE.toLowerCase() }));

		try {
			customizedAttributes.putAll(UcmdbServiceProvider.getInstance().getElementCustomizedAttributeService().getExistingCustomizedAttributesByTypes(elementCustomizedAttributesNamesLowerCase, nodeType));
		} catch (Exception e) {
			log.error("Error while loading customizable attributes : "+e.getMessage(),e);
		}
		
		return customizedAttributes;
	}

	private void autoCreateOdf(String oltName, String odfType, String odfRackNo, Site site, String versionId, String userName, String exchangeCode) throws UcmdbException {
		
		String odfId = oltName.trim() + "_ODF";
		
		Odf odf = UcmdbServiceProvider.getInstance().getOdfService().findByObjectIdAndVersionId(odfId, versionId);
		if(odf != null)
			throw new UcmdbException("ODF Already Exists");
		InvFiberDistributionFrame invFiberDistributionFrame = new InvFiberDistributionFrame();
		invFiberDistributionFrame.setName(odfId);
		invFiberDistributionFrame.setObjectId(odfId);
		invFiberDistributionFrame.setSiteObjectId(site.getObjectId());
		invFiberDistributionFrame.setSiteId(site.getId());
		invFiberDistributionFrame.setSiteLat(site.getLatitude());
		invFiberDistributionFrame.setSiteLong(site.getLongitude());
		invFiberDistributionFrame.setSiteName(site.getName());
		invFiberDistributionFrame.setTypeId(odfType);
		invFiberDistributionFrame.setExchangeCode(exchangeCode);
		invFiberDistributionFrame.setCode(oltName.trim()); 
		odf = UcmdbServiceProvider.getInstance().getOdfService().saveOdf(invFiberDistributionFrame, versionId,false);
		
	}
}
