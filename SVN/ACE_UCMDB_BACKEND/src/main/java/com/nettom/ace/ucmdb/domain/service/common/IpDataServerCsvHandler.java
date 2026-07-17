package com.nettom.ace.ucmdb.domain.service.common;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPData;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvIPData;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class IpDataServerCsvHandler extends ServerCsvHandler{
	
	private SiteService siteService;
	private InvIPData invIPData;
	
	
	public IpDataServerCsvHandler(Attribute[] attributes, String versionId, SiteService siteService) {
		super(attributes, versionId);
		this.siteService = siteService;
	}
	
	@Override
	public void line(String[] _cols, int _lineNumber) {

		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				String ipAddress = valueTab[0];
				String nodeType = valueTab[1];
				String interfaceName = valueTab[2];
				String subinterfaceIndex = valueTab[3];
				String subnetMask = valueTab[4];
				String gateway = valueTab[5];
				String ipStatus = valueTab[6];
				String description = valueTab[7];
				String requester = valueTab[8];
				String assignedBy = valueTab[9];
				String zone = valueTab[10];
				String date = valueTab[11];
				String siteId = valueTab[12];
						
				
				
				

				List<String> eb = new ArrayList<>();

				boolean result = true;
				boolean isOk = true;
				try {
					StringBuffer message = new StringBuffer();

					if (ipAddress == null || interfaceName == null) {
						addError("ucmdb.exception.node.fillNameAndId.notfilled", Category.MANDATORY_FIELD_MISSING,
								_lineNumber);
						return;
					}

					Site aSite = siteService.findByObjectIdAndVersionId(siteId, versionId);
					IPData ipData = UcmdbServiceProvider.getInstance().getIpDataService().findByVersionIdAndIpAddress(versionId,ipAddress);

					if (ipData == null) {
						if (aSite == null) {
							isOk = false;
							addError("ucmdb.exception.ip-data.site.not.found", Category.MISSING_SITE, _lineNumber, siteId,
									ipAddress + " , " + interfaceName);
							return;
						}

						if (ipData == null) {
							try {
								UcmdbServiceProvider.getInstance().getIpDataService().testIPData(nodeType, interfaceName, subinterfaceIndex,
										ipAddress,subnetMask,gateway,ipStatus);
							} catch (UcmdbException e) {
								isOk = false;
								message.append(e.getMessage());
							}
						}
					}
					IPStatus status = null;
					boolean isUsedIp = false;
					if(ipData != null) {
						if(!isEmpty(ipData.getIpStatus()))
						{
							try{
								status = ipData.getIpStatus();
							}
							catch(Exception e){
								//try another change to have string instead of enum Value
								e.printStackTrace();
							}
							
							if(status == null)
							{
								message.append(ipData.getIpStatus() + ": Status not recognized\n");
								isOk = false;
							}
							else if(status.equals(IPStatus.UsedByNetwork))
								isUsedIp = true;
						}
					}

					if(requester == null || requester.isEmpty())
					{
						message.append(UcmdbI18nManager.getTextParam("Requester should be filled") + "\n");
						isOk = false;
					}
					
					if(assignedBy == null || assignedBy.isEmpty())
					{
						message.append(UcmdbI18nManager.getTextParam("Assigned By should be filled") + "\n");
						isOk = false;
					}
					result = isOk && test(ipAddress, subnetMask, message);
					
					if (!result && isOk)
						addError("ucmdb.error.handler.ip-data.exist", Category.NE_AlREADY_EXIST, _lineNumber, ipAddress,
								interfaceName);

					if (result) {
						Collections.addAll(eb, ipAddress,nodeType,interfaceName,subinterfaceIndex,subnetMask,gateway,ipStatus,
								description,requester,assignedBy,zone,date,siteId);
						lineList.add(eb);
					}
				} catch (Exception e) {
					addError("ucmdb.exception.ip-data.importerror", Category.UNKNOWN_CATEGORY, _lineNumber,
							e.getMessage());
				}
			} catch (Exception e) {
				addError("ucmdb.exception.ip-data.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
			}
		}
	}
	
	@Override
	public void endDocument() {
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
	    if(lineList.size() != 0) {
	        for (int i = 0; i < lineList.size(); i++) {
	            try {
	                List<String> link = lineList.get(i);
	                if(link != null) {
	                	IPData ipData = UcmdbServiceProvider.getInstance().getIpDataService().findByVersionIdAndIpAddress(versionId,link.get(0));
	                	invIPData = new InvIPData();
	                	if(ipData == null){
	                        try {
	                        	invIPData.setIpAddress(link.get(0));
	                        	try {
	                        		invIPData.setNodeType(PossibleNodeType.valueOf(link.get(1)));
								} catch (Exception e) {
									e.printStackTrace();
								}
	                        	invIPData.setInterfaceName(link.get(2));
	                        	invIPData.setResultSubInterfaceIndex(link.get(3));
	                        	invIPData.setMask(link.get(4));
	                        	invIPData.setGateway(link.get(5));
	                        	invIPData.setIpStatus(IPStatus.valueOf(link.get(6)));
	                        	invIPData.setDescription(link.get(7));
	                        	invIPData.setRequester(link.get(8));
	                        	invIPData.setAssignedBy(link.get(9));
	                        	invIPData.setZoneName(link.get(10));
	                        	
	                        	LocalDateTime ipDate = LocalDateTime.parse(link.get(11), formatter);
	                        	invIPData.setIpDate(ipDate);
	                        	
	                        	NpsZone zone = UcmdbServiceProvider.getInstance().getNpsZoneService().findByName(link.get(10));
	                        	invIPData.setZoneId(zone.getId());
	                        	invIPData.setSiteObjectId(link.get(12));
	  
	                            Site site = siteService.findByObjectIdAndVersionId(link.get(12),versionId);
	                            invIPData.setSiteId(site.getId());
	                            invIPData.setVersionId(versionId);
	                            UcmdbServiceProvider.getInstance().getInvIPDataService().save(invIPData);
	                        } catch( Exception e) {
	                        	e.printStackTrace();
	                        }
	                    }else {
	                    	
	                    	invIPData = UcmdbServiceProvider.getInstance().getInvIPDataService().findByIpAddressAndVersionId(link.get(0), versionId);
	                    	invIPData.setIpAddress(link.get(0));
                        	invIPData.setNodeType(PossibleNodeType.valueOf(link.get(1)));
                        	invIPData.setInterfaceName(link.get(2));
                        	invIPData.setResultSubInterfaceIndex(link.get(3));
                        	
                        	invIPData.setMask(link.get(4));
                        	invIPData.setGateway(link.get(5));
                        	invIPData.setIpStatus(IPStatus.valueOf(link.get(6)));
                        	invIPData.setDescription(link.get(7));
                        	invIPData.setRequester(link.get(8));
                        	invIPData.setAssignedBy(link.get(9));
                        	invIPData.setZoneName(link.get(10));
                        	
                        	LocalDateTime ipDate = LocalDateTime.parse(link.get(11), formatter);
                        	invIPData.setIpDate(ipDate);
                        	
                        	NpsZone zone = UcmdbServiceProvider.getInstance().getNpsZoneService().findByName(link.get(10));
                        	invIPData.setZoneId(zone.getId());
                        	invIPData.setSiteObjectId(link.get(12));
  
                            Site site = siteService.findByObjectIdAndVersionId(link.get(12),versionId);
                            invIPData.setSiteId(site.getId());
                            invIPData.setVersionId(versionId);
                        	UcmdbServiceProvider.getInstance().getInvIPDataService().save(invIPData);
	                    }
	                }
	            } catch(Exception e) {
	                addError("ucmdb.exception.ip-data.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
	            }
	        }
	    }
		
		if (!getErrorList().isEmpty() && getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}



}
