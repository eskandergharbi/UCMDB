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
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPDataV6;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvIPDataV6;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class IpDataV6ServerCsvHandler extends ServerCsvHandler{
	
	private SiteService siteService;
	private InvIPDataV6 invIPDataV6;
	
	
	public IpDataV6ServerCsvHandler(Attribute[] attributes, String versionId, SiteService siteService) {
		super(attributes, versionId);
		this.siteService = siteService;
	}
	
	@Override
	public void line(String[] _cols, int _lineNumber) {

		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				
				String nodeType = valueTab[0];
				String interfaceName = valueTab[1];
				String subinterfaceIndex = valueTab[2];
				String ipAddressV6 = valueTab[3];
				String prefix = valueTab[4];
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

					if (ipAddressV6 == null || interfaceName == null) {
						addError("ucmdb.exception.node.fillNameAndId.notfilled", Category.MANDATORY_FIELD_MISSING,
								_lineNumber);
						return;
					}

					Site aSite = siteService.findByObjectIdAndVersionId(siteId, versionId);
					IPData ipData = UcmdbServiceProvider.getInstance().getIpDataService().findByVersionIdAndIpAddress(versionId,ipAddressV6);

					if (ipData == null) {
						if (aSite == null) {
							isOk = false;
							addError("ucmdb.exception.ip-data.site.not.found", Category.MISSING_SITE, _lineNumber, siteId,
									ipAddressV6 + " , " + interfaceName);
							return;
						}

						if (ipData == null) {
							try {
								UcmdbServiceProvider.getInstance().getIpDataV6Service().testIPDataV6(nodeType, interfaceName,
										subinterfaceIndex, ipAddressV6, Integer.parseInt(prefix), gateway, ipStatus);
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
					 result = isOk && test(ipAddressV6, prefix, message);
					
					if (!result && isOk)
						addError("ucmdb.error.handler.ip-data-v6.exist", Category.NE_AlREADY_EXIST, _lineNumber, ipAddressV6,
								interfaceName);

					if (result) {
						Collections.addAll(eb, nodeType,interfaceName,subinterfaceIndex,ipAddressV6,prefix,
								gateway,ipStatus,description,requester,assignedBy,zone,date,siteId);
						lineList.add(eb);
					}
				} catch (Exception e) {
					addError("ucmdb.exception.ip-data-v6.importerror", Category.UNKNOWN_CATEGORY, _lineNumber,
							e.getMessage());
				}
			} catch (Exception e) {
				addError("ucmdb.exception.ip-data-v6.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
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
	                	IPDataV6 ipDataV6 = UcmdbServiceProvider.getInstance().getIpDataV6Service().findByVersionIdAndIpAddress(versionId,link.get(0));
	                	invIPDataV6 = new InvIPDataV6();
	                	if(ipDataV6 == null){
	                        try {
	                        	invIPDataV6.setIpAddress(link.get(3));
	                        	invIPDataV6.setNodeType(PossibleNodeType.valueOf(link.get(0)));
	                        	invIPDataV6.setInterfaceName(link.get(1));
	                        	invIPDataV6.setResultSubInterfaceIndex(link.get(2));
	                        	invIPDataV6.setPrefix(Integer.parseInt(link.get(4)));
	                        	invIPDataV6.setGateway(link.get(5));
	                        	invIPDataV6.setIpStatus(IPStatus.valueOf(link.get(6)));
	                        	invIPDataV6.setDescription(link.get(7));
	                        	invIPDataV6.setRequester(link.get(8));
	                        	invIPDataV6.setAssignedBy(link.get(9));
	                        	invIPDataV6.setZoneName(link.get(10));
	                        	
	                        	LocalDateTime ipDate = LocalDateTime.parse(link.get(11), formatter);
	                        	invIPDataV6.setIpDate(ipDate);
	                        	
	                        	NpsZone zone = UcmdbServiceProvider.getInstance().getNpsZoneService().findByName(link.get(10));
	                        	invIPDataV6.setZoneId(zone.getId());
	                        	invIPDataV6.setSiteObjectId(link.get(12));
	  
	                            Site site = siteService.findByObjectIdAndVersionId(link.get(12),versionId);
	                            invIPDataV6.setSiteId(site.getId());
	                            invIPDataV6.setVersionId(versionId);
	                            UcmdbServiceProvider.getInstance().getInvIPDataV6Service().save(invIPDataV6);
	                        } catch( Exception e) {
	                        	e.printStackTrace();
	                        }
	                    }else {
	                    	
	                    	invIPDataV6 = UcmdbServiceProvider.getInstance().getInvIPDataV6Service().findByIpAddressAndVersionId(link.get(3), versionId);
	                    	invIPDataV6.setIpAddress(link.get(3));
                        	invIPDataV6.setNodeType(PossibleNodeType.valueOf(link.get(0)));
                        	invIPDataV6.setInterfaceName(link.get(1));
                        	invIPDataV6.setResultSubInterfaceIndex(link.get(2));
                        	invIPDataV6.setPrefix(Integer.parseInt(link.get(4)));
                        	invIPDataV6.setGateway(link.get(5));
                        	invIPDataV6.setIpStatus(IPStatus.valueOf(link.get(6)));
                        	invIPDataV6.setDescription(link.get(7));
                        	invIPDataV6.setRequester(link.get(8));
                        	invIPDataV6.setAssignedBy(link.get(9));
                        	invIPDataV6.setZoneName(link.get(10));
                        	
                        	LocalDateTime ipDate = LocalDateTime.parse(link.get(11), formatter);
                        	invIPDataV6.setIpDate(ipDate);
                        	
                        	NpsZone zone = UcmdbServiceProvider.getInstance().getNpsZoneService().findByName(link.get(10));
                        	invIPDataV6.setZoneId(zone.getId());
                        	invIPDataV6.setSiteObjectId(link.get(12));
  
                            Site site = siteService.findByObjectIdAndVersionId(link.get(12),versionId);
                            invIPDataV6.setSiteId(site.getId());
                            invIPDataV6.setVersionId(versionId);
                        	UcmdbServiceProvider.getInstance().getInvIPDataV6Service().save(invIPDataV6);
	                    }
	                }
	            } catch(Exception e) {
	                addError("ucmdb.exception.mme.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
	            }
	        }
	    }
		
		if (!getErrorList().isEmpty() && getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}




}
