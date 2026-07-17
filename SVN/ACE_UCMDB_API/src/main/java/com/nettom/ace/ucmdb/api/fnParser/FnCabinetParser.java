package com.nettom.ace.ucmdb.api.fnParser;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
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
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.CopperDistributionFrameType;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;
import com.nettom.ace.ucmdb.domain.model.network.Exchange;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.CustomizableAttributesConstants;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperDistributionFrame;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
@Component
public class FnCabinetParser extends FnGenericParser{
	private static final Log log = LogFactory.getLog(FnCabinetParser.class);
	public FnAutoLoadingModel parseFiles(String folderPath, String versionId) throws UcmdbException{
			FnAutoLoadingModel FnAutoLoadingModel = new FnAutoLoadingModel();
			try {
					

				if (null == folderPath || folderPath.isEmpty()) 
					throw new FileNotFoundException ("Missing Folder Path");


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
						
						Map<String, ElementCustomizedAttribute> customizedAttributes = _loadCustomizableAttributes(PossibleNodeType.MDF);
						
						Sheet sheet = workbook.getSheetAt(0);
						Iterator<Row> rowIterator = sheet.iterator();
						Row row = rowIterator.next();
						int rowIndex = 1;
						String userName="";
						
						result+=getFileTitle(file.getName());
						Boolean isAllowed = true;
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
								
								if(!isAllowed(userName,ActionEnum.get("IMPORT_COPPER_DISTRIBUTION_FRAME_ACTION"))){
									result+=getUserPermError(userName,"cabinets");
									isAllowed = false;
									break;
								}
								else{
									result+=getTableHeader();
									continue;
								}
							}

							if(rowIndex==3)
								continue;
							
							String code = row.getCell(0)!=null?row.getCell(0).toString():null;
							String type = row.getCell(1)!=null?row.getCell(1).toString():null;
							String exchangeCode = row.getCell(2)!=null?row.getCell(2).toString():null;
							String size = row.getCell(3)!=null?row.getCell(3).toString():null;
							String info = row.getCell(4)!=null?row.getCell(4).toString():null;
							String info2 = row.getCell(5)!=null?row.getCell(5).toString():null;
							String exchDivision = row.getCell(6)!=null?row.getCell(6).toString():null;
							String exchWArea= row.getCell(7)!=null?row.getCell(7).toString():null;
							String address2= row.getCell(8)!=null?row.getCell(8).toString():null;
							String address= row.getCell(9)!=null?row.getCell(9).toString():null;
							String workedDate= row.getCell(10)!=null?row.getCell(10).toString():null;
							String workedBy= row.getCell(11)!=null?row.getCell(11).toString():null;
							String gLat= row.getCell(12)!=null?row.getCell(12).toString():null;
							String gLong= row.getCell(13)!=null?row.getCell(13).toString():null;
							String city= row.getCell(14)!=null?row.getCell(14).toString():null;
							String wilayat= row.getCell(15)!=null?row.getCell(15).toString():null;
							String governorate= row.getCell(16)!=null?row.getCell(16).toString():null;

							String identifier = "Cabinet: "+code+", Exchange: "+exchangeCode;
							nbOfElements++;
							
							if(exchangeCode ==null || exchangeCode.isEmpty()){
								result+=_appendMessage(ERROR,rowIndex, identifier, NOT_IMPORTED, "Exchange code is mandatory");
								continue;
							}

							if(code ==null || code.isEmpty()){
								result+=_appendMessage(ERROR,rowIndex, identifier, NOT_IMPORTED, "Cabinet code is mandatory");
								continue;
							}

							String cabinetName = exchangeCode+"_"+code;
							if(type==null || type.isEmpty())
								type ="IDF";

							Exchange exchange = UcmdbServiceProvider.getInstance().getExchangeService().findByCodeAndVersionId(exchangeCode, versionId);
							if(exchange ==null){
								result+=_appendMessage(ERROR,rowIndex, identifier, NOT_IMPORTED, "Exchange not found in NEP");
								continue;
							}

							CopperDistributionFrameType mdfType = UcmdbServiceProvider.getInstance().getCopperDistributionFrameTypeService().findByName(type);
							if(mdfType ==null){
								result+=_appendMessage(ERROR,rowIndex, identifier, NOT_IMPORTED, "Type not found in NEP");
								continue;
							}

							
							try{
								Map<String,ElementAdditionalInfo> existingAddInfos = new HashMap<>();
								Mdf existingMdf = UcmdbServiceProvider.getInstance().getMdfService().findByObjectIdAndVersionId(cabinetName, versionId);
								InvCopperDistributionFrame invCopperDistributionFrame = new InvCopperDistributionFrame();
								Site site = UcmdbServiceProvider.getInstance().getSiteService().findByObjectIdAndVersionId(Site.DEFAULT_SITE, versionId);
								
								if(existingMdf==null){
									invCopperDistributionFrame.setName(cabinetName);
									invCopperDistributionFrame.setObjectId(cabinetName);
									invCopperDistributionFrame.setSiteId(site.getId());
									invCopperDistributionFrame.setSiteObjectId(site.getObjectId());
									invCopperDistributionFrame.setSiteName(site.getName());
									invCopperDistributionFrame.setInsertBy(userName);
									invCopperDistributionFrame.setVersionId(versionId);
									invCopperDistributionFrame.setType(mdfType);
									invCopperDistributionFrame.setChangedby(userName);
									invCopperDistributionFrame.setCode(code);
									invCopperDistributionFrame.setExchangeCode(exchangeCode);
									existingMdf= UcmdbServiceProvider.getInstance().getMdfService().saveMdf(invCopperDistributionFrame,versionId,false);
									result+=_appendMessage(INFO,rowIndex, identifier, CREATED_SUCCESSFULLY, null);
								}
								else{
									invCopperDistributionFrame = invCopperDistributionFrame.toInvCopperDistributionFrame(existingMdf);
									invCopperDistributionFrame.setName(cabinetName);
									invCopperDistributionFrame.setObjectId(cabinetName);
									invCopperDistributionFrame.setType(mdfType);
									invCopperDistributionFrame.setSiteId(site.getId());
									invCopperDistributionFrame.setSiteObjectId(site.getObjectId());
									invCopperDistributionFrame.setSiteName(site.getName());
									invCopperDistributionFrame.setChangedby(userName);
									//invCopperDistributionFrame.setWorkBy(workBy);
									invCopperDistributionFrame.setCode(code);
									//invCopperDistributionFrame.setCode2(code2);
									invCopperDistributionFrame.setExchangeCode(exchangeCode);
									
									//invCopperDistributionFrame.setParentType(ospParentType);
									
									 
									existingMdf = UcmdbServiceProvider.getInstance().getMdfService().saveMdf(invCopperDistributionFrame,versionId,false);
									result+=_appendMessage(INFO,rowIndex, identifier, UPDATED_SUCCESSFULLY, null);
									List<ElementAdditionalInfo>existingAddInfosList = UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
											.getElementAdditionalInfo(versionId,existingMdf.getID_NPT()).stream().collect(Collectors.toList());
									if(existingAddInfosList!=null && !existingAddInfosList.isEmpty())
										for (ElementAdditionalInfo elementAdditionalInfo : existingAddInfosList) {
											existingAddInfos.put(elementAdditionalInfo.getAttribute().toLowerCase(), elementAdditionalInfo);
										}
								}

								
								result+= _processAdditionalInfo(versionId, customizedAttributes, rowIndex,
										userName, size, info, info2, exchDivision, exchWArea, address2, address, workedDate,
										workedBy, gLat, gLong, city, wilayat, governorate, identifier, existingAddInfos,
										existingMdf);

							}
							catch(Exception e){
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
				FnAutoLoadingModel.setOperation("Cabinets Auto-loading");
				FnAutoLoadingModel.setNbOfElements(nbOfElements);
				
				FnAutoLoadingModel.setImportDate(sdf.format(new Date()));
				
				log.info("Finish Parsing Cabinets !");
				
			}catch(FileNotFoundException e) {
				log.error("Error while parsing cabinets : "+e.getMessage());
				FnAutoLoadingModel.setMessage(null);
			}
			catch (Exception e) {
				log.error("Error while parsing cabinets : "+e.getMessage());
				FnAutoLoadingModel.setMessage(null);
			}
			return FnAutoLoadingModel;
		
	}
	public Map<String, ElementCustomizedAttribute> _loadCustomizableAttributes(PossibleNodeType nodeType){

		Map<String, ElementCustomizedAttribute> customizedAttributes = new HashMap<>();
		
		Set<String> elementCustomizedAttributesNamesLowerCase = new HashSet<>(Arrays.asList(new String[] {
				CustomizableAttributesConstants.SIZE.toLowerCase(), CustomizableAttributesConstants.ADDRESS.toLowerCase(),
				CustomizableAttributesConstants.ADDRESS_2.toLowerCase(),
				CustomizableAttributesConstants.INFO.toLowerCase(), CustomizableAttributesConstants.INFO2.toLowerCase(),
				CustomizableAttributesConstants.EXCH_DIVISION.toLowerCase(),
				CustomizableAttributesConstants.EXCH_WAREA.toLowerCase(),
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
	private String _processAdditionalInfo(String versionId, Map<String, ElementCustomizedAttribute> customizedAttributes, int rowIndex, String userName, String size,
			String info, String info2, String exchDivision, String exchWArea, String address2, String address,
			String workedDate, String workedBy, String gLat, String gLong, String city, String wilayat,
			String governorate, String identifier, Map<String, ElementAdditionalInfo> existingAddInfos,
			Mdf existingMdf) {
		
		String addInfoResult="";
		addInfoResult+=_addFixedAddInfo(versionId, identifier,rowIndex,userName,existingMdf.getID_NPT(),ElementType.MDF, customizedAttributes,CustomizableAttributesConstants.INFO, info, existingAddInfos);
		addInfoResult+=_addFixedAddInfo(versionId, identifier,rowIndex,userName,existingMdf.getID_NPT(),ElementType.MDF, customizedAttributes,CustomizableAttributesConstants.INFO2, info2, existingAddInfos);
		addInfoResult+=_addFixedAddInfo(versionId, identifier,rowIndex,userName,existingMdf.getID_NPT(),ElementType.MDF, customizedAttributes,CustomizableAttributesConstants.SIZE, size, existingAddInfos);
		addInfoResult+=_addFixedAddInfo(versionId, identifier,rowIndex,userName,existingMdf.getID_NPT(),ElementType.MDF, customizedAttributes,CustomizableAttributesConstants.EXCH_DIVISION, exchDivision, existingAddInfos);
		addInfoResult+=_addFixedAddInfo(versionId, identifier,rowIndex,userName,existingMdf.getID_NPT(),ElementType.MDF, customizedAttributes,CustomizableAttributesConstants.EXCH_WAREA, exchWArea, existingAddInfos);
		addInfoResult+=_addFixedAddInfo(versionId, identifier,rowIndex,userName,existingMdf.getID_NPT(),ElementType.MDF, customizedAttributes,CustomizableAttributesConstants.ADDRESS, address, existingAddInfos);
		addInfoResult+=_addFixedAddInfo(versionId, identifier,rowIndex,userName,existingMdf.getID_NPT(),ElementType.MDF, customizedAttributes,CustomizableAttributesConstants.ADDRESS_2, address2, existingAddInfos);
		addInfoResult+=_addFixedAddInfo(versionId, identifier,rowIndex,userName,existingMdf.getID_NPT(),ElementType.MDF, customizedAttributes,CustomizableAttributesConstants.WORKED_DATE, workedDate, existingAddInfos);
		addInfoResult+=_addFixedAddInfo(versionId, identifier,rowIndex,userName,existingMdf.getID_NPT(),ElementType.MDF, customizedAttributes,CustomizableAttributesConstants.WORKED_BY, workedBy, existingAddInfos);
		addInfoResult+=_addFixedAddInfo(versionId, identifier,rowIndex,userName,existingMdf.getID_NPT(),ElementType.MDF, customizedAttributes,CustomizableAttributesConstants.GLONG, gLong, existingAddInfos);
		addInfoResult+=_addFixedAddInfo(versionId, identifier,rowIndex,userName,existingMdf.getID_NPT(),ElementType.MDF, customizedAttributes,CustomizableAttributesConstants.GLAT, gLat, existingAddInfos);
		addInfoResult+=_addFixedAddInfo(versionId, identifier,rowIndex,userName,existingMdf.getID_NPT(),ElementType.MDF, customizedAttributes,CustomizableAttributesConstants.CITY, city, existingAddInfos);
		addInfoResult+=_addFixedAddInfo(versionId, identifier,rowIndex,userName,existingMdf.getID_NPT(),ElementType.MDF, customizedAttributes,CustomizableAttributesConstants.WILAYAT, wilayat, existingAddInfos);
		addInfoResult+=_addFixedAddInfo(versionId, identifier,rowIndex,userName,existingMdf.getID_NPT(),ElementType.MDF, customizedAttributes,CustomizableAttributesConstants.GOVERNORATE, governorate, existingAddInfos);
		return addInfoResult;
	}
}