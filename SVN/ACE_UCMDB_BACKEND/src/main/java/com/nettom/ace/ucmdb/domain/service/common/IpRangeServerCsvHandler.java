package com.nettom.ace.ucmdb.domain.service.common;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPRange;
import com.nettom.ace.ucmdb.domain.model.ipaddress.QIPRange;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIPRange;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvIPRange;
import com.nettom.ace.ucmdb.utils.IPAddressValidation;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class IpRangeServerCsvHandler extends ServerCsvHandler{
	
	private StringBuffer buffer = new StringBuffer();
	private InvIPRange invIPRange;
	public IpRangeServerCsvHandler(Attribute[] attributes, String versionId) {
		super(attributes, versionId);
		buffer = new StringBuffer();
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {

	    super.line(_cols, _lineNumber);

	    if (valueTab != null) {
	        try {
	            String fromIp = valueTab[0];
	            String toIp = valueTab[1];
	            String mask = valueTab[2];
	            String status = valueTab[3];
	            String description = valueTab[4];
	            String requester = valueTab[5];
	            String assignedBy = valueTab[6];
	            String zone = valueTab[7];
	            String site = valueTab[8];
	            String date = valueTab[9];

	            List<String> eb = new ArrayList<>();
	            if ((fromIp == null || fromIp.isEmpty()) && (toIp == null || toIp.isEmpty())) {
	                buffer.append("Line " + _lineNumber + ": At least from IP or to IP should be filled\n");
	                return;
	            }

	            if (((toIp == null || toIp.isEmpty()) && (fromIp != null && !fromIp.contains("-")))
	                || ((fromIp == null || fromIp.isEmpty()) && (toIp != null && !toIp.contains("-")))) {
	                buffer.append("Line " + _lineNumber + ": From IP or To IP should be filled as range format 'x.x.x.x-y.y.y.y'\n");
	                return;
	            }

	            try {
	                if ((toIp == null || toIp.isEmpty()) && fromIp.contains("-")) {
	                    String[] array = fromIp.trim().split("-");
	                    fromIp = array[0];
	                    toIp = array[1];
	                } else if ((fromIp == null || fromIp.isEmpty()) && toIp.contains("-")) {
	                    String[] array = toIp.trim().split("-");
	                    fromIp = array[0];
	                    toIp = array[1];
	                }
	            } catch (Exception ex) {
	                buffer.append("Line " + _lineNumber + ": From IP or To IP should be filled as range format 'x.x.x.x-y.y.y.y'\n");
	                return;
	            }

	            IPAddressValidation ipAddressValidation = new IPAddressValidation();

	            if (!ipAddressValidation.validateAddressFormat(fromIp)) {
	                buffer.append("Line " + _lineNumber + ": " + UcmdbI18nManager.getTextParam("ucmdb.exception.ipaddress.wrongFormat", fromIp) + "\n");
	                return;
	            }

	            if (mask == null || mask.isEmpty()) {
	                buffer.append("Line " + _lineNumber + ": Mask should be filled\n");
	                return;
	            }

	            if (status == null || status.isEmpty()) {
	                buffer.append("Line " + _lineNumber + ": Status should be filled\n");
	                return;
	            }

	            if (!ipAddressValidation.validateAddressFormat(mask)) {
	                buffer.append("Line " + _lineNumber + ": " + UcmdbI18nManager.getTextParam("ucmdb.exception.ipaddress.wrongFormat", mask) + "\n");
	                return;
	            }

	            IPStatus ipStatus = null;
	            try {
	                ipStatus = IPStatus.valueOf(status);
	            } catch (Exception e2) {
	                ipStatus = IPStatus.fromString(status);
	            }

	            if (ipStatus == null) {
	                buffer.append("Line " + _lineNumber + ": Unknown Status\n");
	                return;
	            }

	            if (requester == null || requester.isEmpty()) {
	                buffer.append("Line " + _lineNumber + ": Requester should be filled\n");
	                return;
	            }

	            if (assignedBy == null || assignedBy.isEmpty()) {
	                buffer.append("Line " + _lineNumber + ": Assigned By should be filled\n");
	                return;
	            }

	            Collections.addAll(eb, fromIp, toIp, mask, status, description, requester, assignedBy, zone, site, date);
	            lineList.add(eb);

	        } catch (Exception e) {
	            addError("ucmdb.exception.ip-range.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
	        }
	    }
	}

	
	
	@Override
	public void endDocument() {
	    if(lineList.size() != 0) {
	        for (int i = 0; i < lineList.size(); i++) {
	            try {
	                List<String> link = lineList.get(i);
	                if(link != null) {
	                	IPRange ipRange = UcmdbServiceProvider.getInstance()
	                			.getIpRangeService()
	                			.findAnyMatching(
	                					QIPRange.iPRange.fromIP.eq(link.get(0))
	                					.and(QIPRange.iPRange.versionId.eq(versionId))
	                					)
	                			.stream()
	                			.findFirst()
	                			.orElse(null);
	                	invIPRange = new InvIPRange();
	                	if(ipRange == null){
	                        try {
	                        	invIPRange.setFromIp(link.get(0));
	                        	invIPRange.setToIp(link.get(1));
	                        	
	                        	invIPRange.setMask(link.get(2));
	                        	invIPRange.setRangeStatus((link.get(3) != null && !link.get(3).isEmpty()) 
	                			        ? IPStatus.valueOf(link.get(3)) 
	                			        : null);
	                        	
	                        	invIPRange.setDescription(link.get(4));
	                        	invIPRange.setRequester(link.get(5));
	                        	invIPRange.setAssignedBy(link.get(6));
	                        	invIPRange.setZoneName(link.get(7));
	                        	invIPRange.setSiteObjectId(link.get(8));
	                        	
	                        	
	                        	if (link.get(9) != null && !link.get(9).isEmpty()) {
	                        	    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yy");
	                        	    try {
	                        	        LocalDate localDate = LocalDate.parse(link.get(9), formatter);
	                        	        LocalDateTime localDateTime = localDate.atStartOfDay(); 
	                        	        invIPRange.setIpRangeDate(localDateTime);
	                        	    } catch (DateTimeParseException e) {
	                        	        
	                        	        System.err.println("Error to parsing date: " + link.get(9));
	                        	    }
	                        	}

	                        	NpsZone zone = null;
	                        	if(link.get(7) != null && !link.get(7).isEmpty()) {
	                        		zone = UcmdbServiceProvider.getInstance().getNpsZoneService().findByName(link.get(7));
	                        	}
	                        	invIPRange.setZoneId(zone.getId());
	                            Site site = null;
	                            if(link.get(8) != null && !link.get(8).isEmpty()) {
	                            	site = UcmdbServiceProvider.getInstance().getSiteService().findByObjectIdAndVersionId(link.get(8),versionId);
	                            }
	                            if(site != null) {
	                            	 invIPRange.setSiteId(site.getId());
	                            }
	                            invIPRange.setVersionId(versionId);
	                            InvIPRange range = UcmdbServiceProvider.getInstance().getInvIPRangeService().save(invIPRange);
	                        } catch( Exception e) {
	                        	e.printStackTrace();
	                        }
	                    }else {
	                    	invIPRange = UcmdbServiceProvider.getInstance().getInvIPRangeService()
	                    			.findAnyMatching(
	                    					QInvIPRange.invIPRange.fromIp.eq(link.get(0))
	                    					.and(QInvIPRange.invIPRange.versionId.eq(versionId))
	                    	)
	                    			.stream()
	                    			.findFirst()
	                    			.orElse(null);
	                    	invIPRange.setFromIp(link.get(0));
                        	invIPRange.setToIp(link.get(1));
                        	
                        	invIPRange.setMask(link.get(2));
                        	invIPRange.setRangeStatus((link.get(3) != null && !link.get(3).isEmpty()) 
                			        ? IPStatus.valueOf(link.get(3)) 
                			        : null);
                        	
                        	invIPRange.setDescription(link.get(4));
                        	invIPRange.setRequester(link.get(5));
                        	invIPRange.setAssignedBy(link.get(6));
                        	invIPRange.setZoneName(link.get(7));
                        	invIPRange.setSiteObjectId(link.get(8));
                        	
                        	if (link.get(9) != null && !link.get(9).isEmpty()) {
                        	    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yy");
                        	    try {
                        	        LocalDate localDate = LocalDate.parse(link.get(9), formatter);
                        	        LocalDateTime localDateTime = localDate.atStartOfDay(); 
                        	        invIPRange.setIpRangeDate(localDateTime);
                        	    } catch (DateTimeParseException e) {
                
                        	    	System.err.println("Error to parsing date: " + link.get(9));
                        	    }
                        	}
                        	NpsZone zone = null;
                        	if(link.get(7) != null && !link.get(7).isEmpty()) {
                        		zone = UcmdbServiceProvider.getInstance().getNpsZoneService().findByName(link.get(7));
                        	}
                        	invIPRange.setZoneId(zone.getId());
                            Site site = null;
                            if(link.get(8) != null && !link.get(8).isEmpty()) {
                            	site = UcmdbServiceProvider.getInstance().getSiteService().findByObjectIdAndVersionId(link.get(8),versionId);
                            }
                            if(site != null) {
                            	 invIPRange.setSiteId(site.getId());
                            }
	                        invIPRange.setVersionId(versionId);
	                        InvIPRange range = UcmdbServiceProvider.getInstance().getInvIPRangeService().save(invIPRange);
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
