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
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;

import com.mobinets.toolbox.ua.ActionEnum;
import com.nettom.ace.ucmdb.domain.dto.FnAutoLoadingModel;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;
import com.nettom.ace.ucmdb.domain.model.network.Exchange;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.OpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.CustomizableAttributesConstants;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrame;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
@Component
public class FnFTPParser extends FnGenericParser{

	private static final Log log = LogFactory.getLog(FnFTPParser.class);
	
	
	public FnAutoLoadingModel parseFiles(String folderPath, String versionId){
		FnAutoLoadingModel FnAutoLoadingModel = new FnAutoLoadingModel();
		try {
			log.info("Begin Parsing FTPs From "+folderPath);
			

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
					
					Map<String, ElementCustomizedAttribute> customizedAttributes = _loadCustomizableAttributes(PossibleNodeType.ODF);
					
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
							
							if(!isAllowed(userName, ActionEnum.get("IMPORT_FIBER_DISTRIBUTION_FRAME_ACTION"))){
								result+=getUserPermError(userName,"FTPs");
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
						
						String code = row.getCell(0) != null ? row.getCell(0).toString() : null;
						String type = row.getCell(1) != null ? row.getCell(1).toString() : null;
						String exchangeCode = row.getCell(2)!=null?row.getCell(2).toString() : null;
						String fdh = row.getCell(3)!=null?row.getCell(3).toString() : null;
						String ap = row.getCell(4)!=null?row.getCell(4).toString() : null;
						String size = row.getCell(5)!=null?row.getCell(5).toString() : null;
						String gLat = row.getCell(6)!=null?row.getCell(6).toString() : null;
						String gLong = row.getCell(7)!=null?row.getCell(7).toString() : null;

						String identifier = "FTP: " + code + ", FDH: " + fdh + ", Exchange: "+exchangeCode;
						nbOfElements++;
						
						if(exchangeCode == null || exchangeCode.isEmpty()){
							result+=_appendMessage(ERROR,rowIndex, identifier, NOT_IMPORTED, "Exchange code is mandatory");
							continue;
						}

						if(code == null || code.isEmpty()){
							result+=_appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "FTP code is mandatory");
							continue;
						}
						
						if(fdh == null || fdh.isEmpty()){
							result+=_appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "FDH code is mandatory");
							continue;
						}
						

						String ftpName = exchangeCode + "_" + code;
						if(type == null || type.isEmpty())
							type ="FTP";

						Exchange exchange = UcmdbServiceProvider.getInstance().getExchangeService().findByCodeAndVersionId(exchangeCode, versionId);
						if(exchange == null){
							result+=_appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "Exchange not found in NEP");
							continue;
						}

						OpticalSplitter existingFDH = UcmdbServiceProvider.getInstance().getOpticalSplitterService()
								.findByObjectIdAndVersionId(fdh, versionId);
						if(existingFDH == null){
							result+=_appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "FDH not found in NEP");
							continue;
						}
						
						Odf existingAp = UcmdbServiceProvider.getInstance().getOdfService()
								.findByObjectIdAndVersionId(ap, versionId);
						if(existingAp == null){
							result+=_appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "AP not found in NEP");
							continue;
						}
						
						Site site = UcmdbServiceProvider.getInstance().getSiteService().loadById(exchange.getSite());

						if(site ==null){
							result+=_appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "Site is mandatory");
							continue; 
						}
						InvFiberDistributionFrame invFiberDistributionFrame = new InvFiberDistributionFrame();
						invFiberDistributionFrame.setName(ftpName);
						invFiberDistributionFrame.setObjectId(ftpName);
						try {
							invFiberDistributionFrame.setTypeId(UcmdbServiceProvider.getInstance().getOdfTypeService().findByName(type).getId());
							}catch(Exception e) {
								throw new UcmdbException("ODF type does not exist");
							} 
						invFiberDistributionFrame.setSiteId(site.getId());
						invFiberDistributionFrame.setSiteObjectId(site.getObjectId());
						invFiberDistributionFrame.setSiteName(site.getName());
						invFiberDistributionFrame.setChangedby(userName);
						invFiberDistributionFrame.setCode(code);
						invFiberDistributionFrame.setExchangeCode(exchangeCode);
						invFiberDistributionFrame.setVersionId(versionId);
						invFiberDistributionFrame.setParentType(OspParentType.OPTICALSPLITTER);
						invFiberDistributionFrame.setParentNodeId(existingFDH.getID_NPT());
						 
						try{
							Map<String,ElementAdditionalInfo> existingAddInfos = new HashMap<>();
							Odf existingFtp = UcmdbServiceProvider.getInstance().getOdfService()
									.findByObjectIdAndVersionId(ftpName, versionId);
							if(existingFtp == null){
								
								existingFtp = UcmdbServiceProvider.getInstance().getOdfService()
										.saveOdf(invFiberDistributionFrame,versionId,false);
								
								
								result+=_appendMessage(INFO,rowIndex, identifier, CREATED_SUCCESSFULLY, null);
							}
							else{
								 invFiberDistributionFrame = new InvFiberDistributionFrame();
								 invFiberDistributionFrame= invFiberDistributionFrame.toInvFiberDistributionFrame(existingFtp);
									invFiberDistributionFrame.setName(ftpName);
									invFiberDistributionFrame.setObjectId(ftpName);
									try {
										invFiberDistributionFrame.setTypeId(UcmdbServiceProvider.getInstance().getOdfTypeService().findByName(type).getId());
										}catch(Exception e) {
											throw new UcmdbException("ODF type does not exist");
										} 
									invFiberDistributionFrame.setSiteId(site.getId());
									invFiberDistributionFrame.setSiteObjectId(site.getObjectId());
									invFiberDistributionFrame.setSiteName(site.getName());
									invFiberDistributionFrame.setChangedby(userName);
									invFiberDistributionFrame.setCode(code);
									invFiberDistributionFrame.setExchangeCode(exchangeCode);
									invFiberDistributionFrame.setVersionId(versionId);
									invFiberDistributionFrame.setParentType(OspParentType.OPTICALSPLITTER);
									invFiberDistributionFrame.setParentNodeId(existingFDH.getID_NPT());
									 
									existingFtp = UcmdbServiceProvider.getInstance().getOdfService()
										.saveOdf(invFiberDistributionFrame,versionId,false);
							
								result+=_appendMessage(INFO,rowIndex, identifier, UPDATED_SUCCESSFULLY, null);
								List<ElementAdditionalInfo> existingAddInfosList = UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().getElementAdditionalInfo( versionId,existingFtp.getID_NPT())
										.stream().collect(Collectors.toList())
										;
								if(existingAddInfosList!=null)
									for (ElementAdditionalInfo elementAdditionalInfo : existingAddInfosList) {
										existingAddInfos.put(elementAdditionalInfo.getAttribute().toLowerCase(), elementAdditionalInfo);
									}
							}

							
							result+= _processAdditionalInfo(versionId, customizedAttributes, rowIndex,
									userName, size, gLat, gLong, identifier, existingAddInfos, existingFtp);

						}
						catch(Exception e){
							log.error(e.getMessage(),e);
							result+=_appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, e.getMessage());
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
			FnAutoLoadingModel.setOperation("FTPs Auto-loading");
			FnAutoLoadingModel.setNbOfElements(nbOfElements);
			
			FnAutoLoadingModel.setImportDate(sdf.format(new Date()));
			
			log.info("Finish Parsing FTPs !");
			
		}catch(FileNotFoundException e) {
			log.error("Error while parsing FTPs : "+e.getMessage());
			FnAutoLoadingModel.setMessage(null);
		}catch (Exception e) {
			log.error("Error while parsing FTPs : "+e.getMessage());
			FnAutoLoadingModel.setMessage(null);
		}
		return FnAutoLoadingModel;
	}

	private String _processAdditionalInfo(String versionId, Map<String, ElementCustomizedAttribute> customizedAttributes, int rowIndex, String userName, String size,
			 String gLat, String gLong, String identifier, Map<String, ElementAdditionalInfo> existingAddInfos,	Odf existingFtp) {
		
		String addInfoResult="";
		addInfoResult+=_addFixedAddInfo(versionId, identifier,rowIndex,userName,existingFtp.getID_NPT(),ElementType.Odf, customizedAttributes,CustomizableAttributesConstants.SIZE, size, existingAddInfos);
		addInfoResult+=_addFixedAddInfo(versionId, identifier,rowIndex,userName,existingFtp.getID_NPT(),ElementType.Odf, customizedAttributes,CustomizableAttributesConstants.GLAT, gLat, existingAddInfos);
		addInfoResult+=_addFixedAddInfo(versionId, identifier,rowIndex,userName,existingFtp.getID_NPT(),ElementType.Odf, customizedAttributes,CustomizableAttributesConstants.GLONG, gLong, existingAddInfos);
		return addInfoResult;
	}
	
	
	
	public Map<String, ElementCustomizedAttribute> _loadCustomizableAttributes(PossibleNodeType nodeType){

		Map<String, ElementCustomizedAttribute> customizedAttributes = new HashMap<>();
		
		Set<String> elementCustomizedAttributesNamesLowerCase = new HashSet<>(Arrays.asList(new String[] {
				CustomizableAttributesConstants.SIZE.toLowerCase(), 
				CustomizableAttributesConstants.GLAT.toLowerCase(),
				CustomizableAttributesConstants.GLONG.toLowerCase()
				 }));

		try {
			customizedAttributes.putAll(UcmdbServiceProvider.getInstance().getElementCustomizedAttributeService().getExistingCustomizedAttributesByTypes(elementCustomizedAttributesNamesLowerCase, nodeType));
		} catch (Exception e) {
			log.error("Error while loading customizable attributes : "+e.getMessage(),e);
		}
		
		return customizedAttributes;
	}



	
}

