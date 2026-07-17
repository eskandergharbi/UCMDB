package com.nettom.ace.ucmdb.api.fnParser;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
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

import com.nettom.ace.ucmdb.domain.dto.FnAutoLoadingModel;
import com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.CopperDistributionFrameType;
import com.nettom.ace.ucmdb.domain.model.catalog.MduType;
import com.nettom.ace.ucmdb.domain.model.catalog.MultiTechnologyAccessType;
import com.nettom.ace.ucmdb.domain.model.catalog.OntType;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement.OspConnectionNodeType;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;
import com.nettom.ace.ucmdb.domain.model.network.Exchange;
import com.nettom.ace.ucmdb.domain.model.network.MDU;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.MultiTechnologyAccess;
import com.nettom.ace.ucmdb.domain.model.network.ONT;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.CustomizableAttributesConstants;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinet;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfMagazine;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfPort;
import com.nettom.ace.ucmdb.domain.model.network.mdf.QMdfCabinet;
import com.nettom.ace.ucmdb.domain.model.network.mdf.QMdfMagazine;
import com.nettom.ace.ucmdb.domain.model.network.mdf.QMdfPort;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.CommandInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.ParameterInstance;
import com.nettom.ace.ucmdb.domain.model.view.dwdm.InvOspConnection;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperDistributionFrame;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMdu;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMultiTechnologyAccess;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOnt;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;





@Component
public class FnActiveNodeParser extends FnGenericParser {
	
	private static final Log log = LogFactory.getLog(FnActiveNodeParser.class);
	
	public FnAutoLoadingModel parseFiles(String folderPath, String versionId) {
		FnAutoLoadingModel fnAutoLoadingModel = new FnAutoLoadingModel();
		try
		{
			log.info("Begin Parsing Active Nodes From " + folderPath);
			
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
						log.error("file should be .xls or .xlsx");
						continue;
					}
					
					files += file.getName() + ",";
					
					Map<String, ElementCustomizedAttribute> odfCustomizedAttributes = _loadCustomizableAttributes(PossibleNodeType.ODF);
					
					Sheet sheet = workbook.getSheetAt(0);
					Iterator<Row> rowIterator = sheet.iterator();
					Map<Integer, String> map = new HashMap<>();
					int rowIndex = 0;
					String userName = "";
					
					result += getFileTitle(file.getName());
					Boolean isAllowed = true;
					while (rowIterator.hasNext())
					{
						// ignore first line
						Row row = rowIterator.next();
						rowIndex++;
						Iterator<Cell> cellIterator = row.cellIterator();
						if(map == null || map.isEmpty())
						{
							if(isRowEmpty(row))
								continue;
							while (cellIterator.hasNext())
							{
								Cell cell = cellIterator.next();
								map.put(cell.getColumnIndex(), cell.getStringCellValue().trim());
							}
							
							if(map != null && !map.isEmpty())
								if(!map.containsValue("DEVICE_NAME"))
									map.clear();
								
							continue;
						}
						
						/*if(rowIndex==2){
							Cell cellB = row.getCell(1);
							if(cellB!=null)
								userName = cellB.toString().trim();
						
							if(!isAllowed(userName, ActionEnum.IMPORT_MDU()) && !isAllowed(userName, ActionEnum.IMPORT_MULTI_TECHNOLOGY_ACCESS_ACTION())){
								result+=getUserPermError(userName,"active node");
								isAllowed = false;
								break;
							}
							else{
								result+=getTableHeader();
								continue;
							}
						}*/
						
						if(isRowEmpty(row))
							break;
						
						String objectId = null;
						String name = null;
						String type = null;
						String exchangeCode = null;
						String deviceStatus = null;
						String deviceVersion = null;
						String eid = null;
						String mgid = null;
						String vlanId = null;
						String svlanId = null;
						String adslMin = null;
						String adslMax = null;
						String vdslMin = null;
						String vdslMax = null;
						String defsMin = null;
						String defsMax = null;
						String devFlag = null;
						String sipPeVlan = null;
						String sipCeVlan = null;
						String svlanSip = null;
						String svlanIp = null;
						String svlanIptv = null;
						String landingOuterVlan = null;
						String landingInnerVlan = null;
						String createdOn = null;
						String createdBy = null;
						String neId = null;
						String areaCode = null;
						String deviceId = null;
						String odfId = null;
						String odfType = null;
						String odfRackNo = null;
						
						while (cellIterator.hasNext())
						{
							Cell cell = cellIterator.next();
							
							switch (map.get(cell.getColumnIndex()))
							{
								case "DEVICE_ID":
									deviceId = cell.getStringCellValue();
									break;
								case "DEVICE_IP_ADDR":
									objectId = cell.getStringCellValue();
									break;
								case "DEVICE_NAME":
									name = cell.getStringCellValue();
									break;
								case "DEVICE_STATUS":
									deviceStatus = cell.getStringCellValue();
									break;
								case "DEVICE_TYPE":
									type = cell.getStringCellValue();
									break;
								case "DEVICE_VERSION":
									deviceVersion = cell.toString().trim();
									break;
								case "MSAN_EID":
									eid = cell.toString().trim();
									break;
								case "MG_ID":
									mgid = cell.toString().trim();
									break;
								case "VLAN_ID":
									vlanId = cell.toString().trim();
									break;
								case "SVLAN_ID":
									svlanId = cell.toString().trim();
									break;
								case "ADSL_MIN":
									adslMin = cell.toString().trim();
									break;
								case "ADSL_MAX":
									adslMax = cell.toString().trim();
									break;
								case "VDSL_MIN":
									vdslMin = cell.toString().trim();
									break;
								case "VDSL_MAX":
									vdslMax = cell.toString().trim();
									break;
								case "DEFS_MIN":
									defsMin = cell.toString().trim();
									break;
								case "DEFS_MAX":
									defsMax = cell.toString().trim();
									break;
								case "DEVFLAG":
									devFlag = cell.toString().trim();
									break;
								case "SIP_PE_VLAN":
									sipPeVlan = cell.toString().trim();
									break;
								case "SIP_CE_VLAN":
									sipCeVlan = cell.toString().trim();
									break;
								case "SVLAN_SIP":
									svlanSip = cell.toString().trim();
									break;
								case "SVLAN_IP":
									svlanIp = cell.toString().trim();
									break;
								case "SVLAN_IPTV":
									svlanIptv = cell.toString().trim();
									break;
								case "LANDING_PAGE_OUTER_VLANID":
									landingOuterVlan = cell.toString().trim();
									break;
								case "LANDINGPAGE_INNER_VLANID":
									landingInnerVlan = cell.toString().trim();
									break;
								case "CREATEDON":
									createdOn = cell.toString().trim();
									break;
								case "CREATEDBY":
									createdBy = cell.toString().trim();
									break;
								case "NE_ID":
									neId = cell.toString().trim();
									break;
								case "AREA_CODE":
									areaCode = cell.toString().trim();
									break;
								/*case "ODF fiber type (ODF000)":
									odfType = cell.toString().trim();
									break;
								case "ODF Fiber Rack details (Rack no-ODF no-port no)":
									odfRackNo = cell.toString().trim();
									break;*/
								default:
									break;
							}
						}
						
						if(name != null)
						{
							String[] spl = name.split("_");
							exchangeCode = spl[0];
						}
						String identifier = "Active node: " + name + ", Exchange: " + exchangeCode;
						nbOfElements++;
						
						if(objectId == null || objectId.isEmpty())
						{
							result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "ID is mandatory");
							continue;
						}
						
						if(name == null || name.isEmpty())
						{
							result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "Nama is mandatory");
							continue;
						}
						
						if(exchangeCode == null || exchangeCode.isEmpty())
						{
							result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "Exchange code is mandatory");
							continue;
						}
						
						/*if(siteId == null || siteId.isEmpty()){
							result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "Site is mandatory");
							continue;
						}*/
						
						String mgIp = null;
						String mgport = null;
						
						if(eid != null && !eid.isEmpty())
						{
							String[] splt = eid.split(":");
							mgIp = splt[0];
							mgport = splt[1];
						}
						
						if(type == null || type.isEmpty())
							type = "Active Node";
						
						Exchange exchange =  UcmdbServiceProvider.getInstance().getExchangeService().findByCodeAndVersionId(exchangeCode, versionId);
						if(exchange == null)
						{
							result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "Exchange not found in NEP");
							continue;
						}
						
						Site site =UcmdbServiceProvider.getInstance().getSiteService().loadById(exchange.getSite());
						if(site == null)
						{
							result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "Site not found in NEP");
							continue;
						}
						
						MultiTechnologyAccessType mtanType = UcmdbServiceProvider.getInstance().getMultiTechnologyAccessTypeService().findByName(type);
						MduType mduType = null;
						OntType ontType = null;
						if(mtanType == null)
						{
							mduType = UcmdbServiceProvider.getInstance().getMduTypeService().findMduTypeByName(type);
							if(mduType == null)
							{
								ontType = UcmdbServiceProvider.getInstance().getOntTypeService().findOntTypeByName(type);
								if(ontType == null)
								{
									result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "Type not found in NEP");
									continue;
								}
							}
						}
						
						/*Set<String> elementCustomizedAttributesNamesLowerCase = new HashSet<>(Arrays.asList(new String[] {
								CustomizableAttributesConstants.NE_CATALOGUE_ATTRIBUTE_ACTIVE_INACTIVE_STATUS.toLowerCase() , CustomizableAttributesConstants.GLAT.toLowerCase(), CustomizableAttributesConstants.GLONG.toLowerCase()}));
						_loadCustomizableAttributes(nodeType, elementCustomizedAttributesNamesLowerCase)*/
						String nodeId = null;
						try
						{
							if(mtanType != null)
							{
								
								InvMultiTechnologyAccess existingMultiTechnologyAccess = UcmdbServiceProvider.getInstance().getInvMultiTechnologyAccessService().findByObjectIdAndVersionId(objectId, versionId);
								if(existingMultiTechnologyAccess == null)
								{
									existingMultiTechnologyAccess = new InvMultiTechnologyAccess();
									existingMultiTechnologyAccess.setObjectId(objectId);
									existingMultiTechnologyAccess.setName(name);
									existingMultiTechnologyAccess.setSiteId(site.getId());
									existingMultiTechnologyAccess.setTypeId(mtanType.getId());
									existingMultiTechnologyAccess.setExchangeCode(exchangeCode);
									
									MultiTechnologyAccess existingMultiTechnologyAccess1 = UcmdbServiceProvider.getInstance().getMultiTechnologyAccessService().saveMta(existingMultiTechnologyAccess, versionId,false);
									if(existingMultiTechnologyAccess1 != null)
										nodeId = existingMultiTechnologyAccess1.getId();
									result += _appendMessage(INFO, rowIndex, identifier, CREATED_SUCCESSFULLY, null);
									
									/**if(isOlt)
									{
										try
										{// auto-Create ODF 
											
											odfId = name + "_ODF";
											if(odfType != null)
											{
												Odf odf = autoLoadingDataLoader.createOdf(odfId, odfId, site.getObjectId(), odfType, null, null, versionName, userName, null, null, exchangeCode);
												String odfIdentifer = "ODF : " + odf.getObjectId() + ", Exchange : " + exchangeCode;
												if(odf != null)
												{
													result += _appendMessage(INFO, rowIndex, odfIdentifer, CREATED_SUCCESSFULLY, null);
													List<ElementAdditionalInfo> existingAddInfosList = autoLoadingDataLoader.getElementAdditionalInfo(odf.getId(), versionName);
													
													Map<String, ElementAdditionalInfo> existingAddInfos = new HashMap<>();
													if(existingAddInfosList != null)
													{
														for (ElementAdditionalInfo elementAdditionalInfo : existingAddInfosList)
															existingAddInfos.put(elementAdditionalInfo.getAttribute().toLowerCase(), elementAdditionalInfo);
													}
													result += _processAdditionalInfo(versionName, odfCustomizedAttributes, rowIndex, userName, CustomizableAttributesConstants.ODF_RACK_DETAILS,
													        odfRackNo, odfIdentifer, existingAddInfos, nodeId, ElementType.Odf);
													
												}
											}
										}
										catch(Exception e)
										{
											
										}
									}*/
								}
								else
								{
									result += _appendMessage(INFO, rowIndex, identifier, "Active Node " + name + " already saved", null);
									continue;
								}
							}
							
							else if(mduType != null)
							{
								
								InvMdu existingMdu = UcmdbServiceProvider.getInstance().getInvMduService().findByObjectIdAndVersionId(objectId, versionId);
								if(existingMdu == null)
								{
									existingMdu = new InvMdu();
									existingMdu.setObjectId(objectId);
									existingMdu.setName(name);
									existingMdu.setSiteId(site.getId());
									existingMdu.setType(mduType);
									existingMdu.setExchangeCode(exchangeCode);
									
									MDU existingMdu1 = UcmdbServiceProvider.getInstance().getMduService().saveMdu(existingMdu,false, versionId);
									
									if(existingMdu != null)
										nodeId = existingMdu.getId();
									
									result += _appendMessage(INFO, rowIndex, identifier, CREATED_SUCCESSFULLY, null);
								}
								else
								{
									result += _appendMessage(INFO, rowIndex, identifier, "Active Node " + name + " already saved", null);
									continue;
								}
							}
							
							else if(ontType != null)
							{
								
								String defaultMdfVCode = "001-01";
								String defaultMdfVId = exchangeCode + "_" + defaultMdfVCode + "_MV";
								String defaultCode = "0001";
								String defaultCabinetId = exchangeCode + "_" + defaultCode + "_C";
								String defaultDpId = exchangeCode + "_" + defaultCode + "_" + defaultCode + "_DP";
								boolean mdfvexists = false;
								boolean cabinetexists = false;
								boolean dpexists = false;
								
								InvOnt ont = UcmdbServiceProvider.getInstance().getInvOntService().findByObjectIdAndVersionId(objectId, versionId);
								
								Mdf mdfv =  UcmdbServiceProvider.getInstance().getMdfService().findByObjectIdAndVersionId(defaultMdfVId, versionId);
								mdfvexists =  mdfv!=null;
								Mdf cabinet = UcmdbServiceProvider.getInstance().getMdfService().getCabinetByCode(defaultCode, exchangeCode, versionId);
								cabinetexists =  cabinet!=null;
								Mdf dp = UcmdbServiceProvider.getInstance().getMdfService().getDpByCode(defaultCode, defaultCode, exchangeCode, versionId);
								dpexists = dp!=null;
								
								CopperDistributionFrameType mdfVType = UcmdbServiceProvider.getInstance().getCopperDistributionFrameTypeService().findByName("MDFV");
								CopperDistributionFrameType cabinetType = UcmdbServiceProvider.getInstance().getCopperDistributionFrameTypeService().findByName("INTERNAL CABINET");
								CopperDistributionFrameType dpType = UcmdbServiceProvider.getInstance().getCopperDistributionFrameTypeService().findByName("INTERNAL TYPE");
								
								String mdfVIdentifier = "Exchange Code: " + exchangeCode + " MDFV Code: " + defaultMdfVCode;
								String cabinetIdentifier = "Exchange Code: " + exchangeCode + " Cabinet Code: " + defaultCode;
								String dpIdentifier = "Exchange Code: " + exchangeCode + " Cabinet Code: " + defaultCode + " DP Code: " + defaultCode;
								
								if(ont == null)
								{
									ont = new InvOnt();
									ont.setObjectId(objectId);
									ont.setName(name);
									ont.setSiteId(site.getId());
									ont.setExcCode(exchangeCode);
									ont.setVersionId(versionId);
									ONT ont1 = UcmdbServiceProvider.getInstance().getOntService().saveOnt(ont, userName, false);
									if(ont1 != null)
									{
										nodeId = ont1.getId();
										result += _appendMessage(INFO, rowIndex, identifier, CREATED_SUCCESSFULLY, null);
									}
								}
								else
									result += _appendMessage(INFO, rowIndex, identifier, "Active Node " + name + " already saved", null);
								
								if(mdfv == null)
								{
									try
									{
										InvCopperDistributionFrame invCopperDistributionFrame = new InvCopperDistributionFrame();
										invCopperDistributionFrame.setName(defaultMdfVId);
										invCopperDistributionFrame.setObjectId(defaultMdfVId);
										invCopperDistributionFrame.setSiteId(site.getId());
										invCopperDistributionFrame.setSiteName(site.getName());
										invCopperDistributionFrame.setSiteLat(site.getLatitude());
										invCopperDistributionFrame.setSiteLong(site.getLongitude());
										
										invCopperDistributionFrame.setSiteObjectId(site.getObjectId());
										invCopperDistributionFrame.setVersionId(versionId);
										invCopperDistributionFrame.setInsertBy(userName);
										invCopperDistributionFrame.setTypeId(mdfVType.getId());
										invCopperDistributionFrame.setCode(defaultMdfVCode);
										invCopperDistributionFrame.setExchangeCode(exchangeCode);
										
								        
										mdfv = UcmdbServiceProvider.getInstance().getMdfService().saveMdf(invCopperDistributionFrame,versionId,false);
										
										result += _appendMessage(INFO, rowIndex, mdfVIdentifier, CREATED_SUCCESSFULLY, null);
										
									}
									catch(Exception e)
									{
										result += _appendMessage(ERROR, rowIndex, mdfVIdentifier, NOT_IMPORTED, e.getMessage());
									}
								}
								
								if(cabinet == null)
								{
									try
									{
										InvCopperDistributionFrame invCopperDistributionFrame = new InvCopperDistributionFrame();
										invCopperDistributionFrame.setName(defaultCabinetId);
										invCopperDistributionFrame.setObjectId(defaultCabinetId);
										invCopperDistributionFrame.setSiteId(site.getId());
										invCopperDistributionFrame.setSiteName(site.getName());
										invCopperDistributionFrame.setSiteLat(site.getLatitude());
										invCopperDistributionFrame.setSiteLong(site.getLongitude());
										
										invCopperDistributionFrame.setSiteObjectId(site.getObjectId());
										invCopperDistributionFrame.setVersionId(versionId);
										invCopperDistributionFrame.setInsertBy(userName);
										invCopperDistributionFrame.setTypeId(cabinetType.getId());
										invCopperDistributionFrame.setCode(defaultCode);
										invCopperDistributionFrame.setExchangeCode(exchangeCode);
										cabinet = UcmdbServiceProvider.getInstance().getMdfService().saveMdf(invCopperDistributionFrame,versionId,false);
										result += _appendMessage(INFO, rowIndex, cabinetIdentifier, CREATED_SUCCESSFULLY, null);
										
									}
									catch(Exception e)
									{
										result += _appendMessage(ERROR, rowIndex, cabinetIdentifier, NOT_IMPORTED, e.getMessage());
									}
								}
								
								if(cabinet != null && dp == null)
								{
									try
									{

										InvCopperDistributionFrame invCopperDistributionFrame = new InvCopperDistributionFrame();
										invCopperDistributionFrame.setName(defaultDpId);
										invCopperDistributionFrame.setObjectId(defaultDpId);
										invCopperDistributionFrame.setSiteId(site.getId());
										invCopperDistributionFrame.setSiteName(site.getName());
										invCopperDistributionFrame.setSiteLat(site.getLatitude());
										invCopperDistributionFrame.setSiteLong(site.getLongitude());
										
										invCopperDistributionFrame.setSiteObjectId(site.getObjectId());
										invCopperDistributionFrame.setVersionId(versionId);
										invCopperDistributionFrame.setInsertBy(userName);
										invCopperDistributionFrame.setTypeId(dpType.getId());
										invCopperDistributionFrame.setCode(defaultCode);
										invCopperDistributionFrame.setParentType(OspParentType.CABINET);
										invCopperDistributionFrame.setParentNodeId(cabinet.getId());
										invCopperDistributionFrame.setExchangeCode(exchangeCode);
										dp = UcmdbServiceProvider.getInstance().getMdfService().saveMdf(invCopperDistributionFrame,versionId,false);
										 
										result += _appendMessage(INFO, rowIndex, dpIdentifier, CREATED_SUCCESSFULLY, null);
										
									}
									catch(Exception e)
									{
										result += _appendMessage(ERROR, rowIndex, dpIdentifier, NOT_IMPORTED, e.getMessage());
									}
								}
								
								Iterator<MdfPort> mdfVPorts = getSortedPorts(mdfv, null).iterator();
								Iterator<MdfPort> cabinetPrimaryPorts = getSortedPorts(cabinet, "Principal").iterator();
								Iterator<MdfPort> cabinetSecondaryPorts = getSortedPorts(cabinet, "Secondary").iterator();
								Iterator<MdfPort> dpPorts = getSortedPorts(dp, null).iterator();
								int created = 0;
								int failed =0;
								while (mdfVPorts.hasNext() && cabinetPrimaryPorts.hasNext())
								{
									if(mdfvexists && cabinetexists)
										break;
									MdfPort mdfvPort = mdfVPorts.next();
									MdfPort cabinetPort = cabinetPrimaryPorts.next();
									
									InvOspConnection ospConnection = new InvOspConnection(mdfvPort.getId(), OspConnectionNodeType.MdfPort, OspConnection.BACK, cabinetPort.getId(),
									        OspConnectionNodeType.MdfPort, OspConnection.BACK, mdfv.getID_NPT(), cabinet.getID_NPT(), null);
									try
									{
										OspConnection ospConnection1 = UcmdbServiceProvider.getInstance().getOspConnectionService().saveOspConnection(ospConnection,versionId);
										created++;										
									}
									catch(Exception e)
									{
										failed++;									
									}
								}
								if(created!=0 || failed!=0){
									result += _appendMessage(INFO, rowIndex, "Connections between MDFV "+mdfv.getCode()+" & Cabinet " + cabinet.getCode(), created + " Connections "+CREATED_SUCCESSFULLY , null);
									result += _appendMessage(ERROR, rowIndex, "Connections between MDFV "+mdfv.getCode()+" & Cabinet " + cabinet.getCode(), failed + " Connections "+ NOT_IMPORTED, null);
								}
								created = 0;
								failed = 0;
								while (cabinetSecondaryPorts.hasNext() && dpPorts.hasNext())
								{
									if(cabinetexists && dpexists)
										break;
									
									MdfPort cabinetPort = cabinetSecondaryPorts.next();
									MdfPort dpPort = dpPorts.next();
									
									InvOspConnection ospConnection = new InvOspConnection(cabinetPort.getId(), OspConnectionNodeType.MdfPort, OspConnection.BACK, dpPort.getId(),
									        OspConnectionNodeType.MdfPort, OspConnection.BACK, cabinet.getID_NPT(), dp.getID_NPT(), null);
									
									try
									{
										OspConnection ospConnection1 = UcmdbServiceProvider.getInstance().getOspConnectionService().saveOspConnection(ospConnection,versionId);
										
										created++;										
									}
									catch(Exception e)
									{
										failed++;
									}
								}
								if(created!=0 || failed!=0){
									result += _appendMessage(INFO, rowIndex, "Connections between Cabinet "+cabinet.getCode()+" & DP " + dp.getCode(), created + " Connections "+CREATED_SUCCESSFULLY , null);
									result += _appendMessage(ERROR, rowIndex, "Connections between Cabinet "+cabinet.getCode()+" & DP " + dp.getCode(), failed + " Connections "+ NOT_IMPORTED, null);
								}
							}
							
							if(nodeId != null && mgid != null && !mgid.trim().isEmpty() && mgIp != null && !mgIp.trim().isEmpty() && mgport != null && !mgport.trim().isEmpty())
							{
								Map<CommandInstance, List<ParameterInstance>> commandInstances = UcmdbServiceProvider.getInstance().getCommandInstanceService().getIFH248CommandInstance(mgid, mgport, mgIp);
								//List<CommandInstance> instances = new ArrayList<CommandInstance>();
								//instances.add(instance);
								 UcmdbServiceProvider.getInstance().getCommandInstanceService().saveCommandInstance(commandInstances);
								// nodeId, instance.getCommand().getShortName(), instances, versionId);
							}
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
			fnAutoLoadingModel.setMessage(result);
			fnAutoLoadingModel.setFolder(folderPath);
			fnAutoLoadingModel.setFiles(files);
			fnAutoLoadingModel.setOperation("Active Nodes Auto-loading");
			fnAutoLoadingModel.setNbOfElements(nbOfElements);
			
			fnAutoLoadingModel.setImportDate(sdf.format(new Date()));
			
			log.info("Finish Parsing Active Nodes !");
			
		}
		catch(FileNotFoundException e) {
			log.error("Error while parsing Active Nodes : "+e.getMessage());
			fnAutoLoadingModel.setMessage(null);
		}
		catch(Exception e){
			log.error("Error while parsing Active Nodes : " + e.getMessage(), e);
			fnAutoLoadingModel.setMessage(null);
		}
		return fnAutoLoadingModel;
	}
	
	private String _processAdditionalInfo(String versionId, Map<String, ElementCustomizedAttribute> customizedAttributes, int rowIndex, String userName, String attribute, String value,
	        String identifier, Map<String, ElementAdditionalInfo> existingAddInfos, String nodeId, ElementType nodeType) {
		
		String addInfoResult = "";
		addInfoResult += _addFixedAddInfo(versionId, identifier, rowIndex, userName, nodeId, nodeType, customizedAttributes, attribute, value, existingAddInfos);
		return addInfoResult;
	}
	
	public Map<String, ElementCustomizedAttribute> _loadCustomizableAttributes(PossibleNodeType nodeType) {
		
		Map<String, ElementCustomizedAttribute> customizedAttributes = new HashMap<>();
		
		Set<String> elementCustomizedAttributesNamesLowerCase = new HashSet<>(Arrays.asList(new String[] { CustomizableAttributesConstants.ODF_RACK_DETAILS.toLowerCase() }));
		
		try
		{
			customizedAttributes.putAll(UcmdbServiceProvider.getInstance().getElementCustomizedAttributeService().getExistingCustomizedAttributesByTypes(elementCustomizedAttributesNamesLowerCase, nodeType));
		}
		catch(Exception e)
		{
			log.error("Error while loading customizable attributes : " + e.getMessage(), e);
		}
		
		return customizedAttributes;
	}
	
	private List<MdfPort> getSortedPorts(Mdf mdf, String cabinetName) {
		
		List<MdfPort> ports = new ArrayList<>();
		List<MdfCabinet> mdfCabinets = UcmdbServiceProvider.getInstance().getMdfCabinetService().findAnyMatching(QMdfCabinet.mdfCabinet.mdfId.eq(mdf.getId()));
		for (MdfCabinet mdfCabinet : mdfCabinets)
		{
			if(cabinetName != null && !cabinetName.equals(mdfCabinet.getName()))
				continue;
			List<MdfMagazine> mdfMagazines = UcmdbServiceProvider.getInstance().getMdfMagazineService()
					.findAnyMatching(QMdfMagazine.mdfMagazine.cabinet.eq(mdfCabinet.getId()));
			for (MdfMagazine mdfMagazine : mdfMagazines) {
				
				ports.addAll(UcmdbServiceProvider.getInstance().getMdfPortService()
						.findAnyMatching(QMdfPort.mdfPort.magazine.eq(mdfMagazine.getId()))
						);
			}
			
		}
		
		ports.sort((port1, port2) -> port1.getKey().compareTo(port2.getKey()));
		
		return ports;
		
	}
}
