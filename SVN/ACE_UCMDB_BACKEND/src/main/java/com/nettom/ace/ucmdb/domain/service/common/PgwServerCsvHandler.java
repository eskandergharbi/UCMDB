package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.PgwType;
import com.nettom.ace.ucmdb.domain.model.network.Pgw;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;
import com.nettom.ace.ucmdb.domain.model.view.network.InvPgw;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class PgwServerCsvHandler extends ServerCsvHandler{

	private InvPgw invPgw = null;
	
	public PgwServerCsvHandler(Attribute[] attributes, String versionId) {
		super(attributes, versionId);
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {
		super.line(_cols, _lineNumber);
		if (valueTab != null) {
			try {
				boolean isOk = true;
				boolean result = true;
				StringBuffer message = new StringBuffer();

				String objectId = NptUtils.trimAll(valueTab[0]);
				String pgwName = NptUtils.trimAll(valueTab[1]);
				String pgwId = NptUtils.trimAll(valueTab[2]);
				String siteId = NptUtils.trimAll(valueTab[3]);
				String pgwType = NptUtils.trimAll(valueTab[4]);
				String maxThroughput = NptUtils.trimAll(valueTab[5]);
				
				
				List<String> eb = new ArrayList<String>();
				if (objectId == null || objectId.isEmpty()) {
					isOk = false;
					message.append("PGW Object ID is mandatory.\n");
				}

				if (pgwName == null || pgwName.isEmpty()) {
					isOk = false;
					message.append("PGW Name is mandatory.\n");
				}

				InvSite aSite = findInvSiteByObjectId(siteId,versionId);
				Pgw pgw = UcmdbServiceProvider.getInstance().getPgwService().findByObjectIdAndVersionId(objectId, versionId);
				if(pgw == null) {
					if (aSite == null) {
						isOk = false;
						addError("ucmdb.exception.pgw.site.not.found",Category.INVALID_SITE, siteId, objectId);
						return;
					}
				}

				
				if (findPgwByObjectId(objectId, versionId) == null) {
					try {
						UcmdbServiceProvider.getInstance().getPgwService().testPgw(objectId, pgwName, aSite, versionId);
					} catch (UcmdbException e) {

						isOk = false;
						message.append(e.getMessage());
					}
				}
				result = isOk && test(objectId, pgwName, message);
				if(!result && isOk) {
					addError("ucmdb.error.handler.pgw.exist", Category.NE_AlREADY_EXIST, _lineNumber, objectId,
							pgwName);
				}
				if(result) {
					Collections.addAll(eb, objectId,pgwName,pgwId,siteId,pgwType,maxThroughput);
					lineList.add(eb);
				}
			} catch (Exception e) {
				addError("ucmdb.exception.pgw.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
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
	                	Pgw pgwBean = UcmdbServiceProvider.getInstance().getPgwService().findByObjectIdAndVersionId(link.get(0), versionId);
	                	invPgw = new InvPgw();
	                	if(pgwBean == null){
	                        try {
	                        	invPgw.setObjectId(link.get(0));
	                        	invPgw.setName(link.get(1));
	                        	String defaultStatus = getDefaultManual(PointElementType.PGW);
	                        	if(defaultStatus != null)
	                        	invPgw.setNetStatus(defaultStatus);
	                        	invPgw.setElementNodeId(link.get(2));
	                        	invPgw.setSiteObjectId(link.get(3));
	                        	invPgw.setTypeName(link.get(4));
	                        	Integer maxThroughputValue = (link.get(5) != null && !link.get(5).isEmpty())
	            					    ? Integer.parseInt(link.get(5))
	            					    : 0;
	                        	if(maxThroughputValue != null)
	            					invPgw.setMaxNbThroughput(maxThroughputValue);
	                        	
	                        	PgwType pgwType = UcmdbServiceProvider.getInstance().getPgwTypeService().findPgwTypeByName(link.get(4));
	                        	if(pgwType != null)
	                        	invPgw.setTypeId(pgwType.getId());
	                            Site site = UcmdbServiceProvider.getInstance().getSiteService().findByObjectIdAndVersionId(link.get(3),versionId);
	                            if(site != null)
	                            invPgw.setSiteId(site.getId());
	                            UcmdbServiceProvider.getInstance().getPgwService().savePgw(invPgw, versionId, true);
	                        } catch(UcmdbException e) {
	                            addError("ucmdb.exception.pgw.importerror", e.getCat(), e.getMessage());
	                        }
	                    }else {
	                    	invPgw = UcmdbServiceProvider.getInstance().getInvPgwService().findByObjectIdAndVersionId(link.get(0),versionId);
	                    	invPgw.setObjectId(link.get(0));
	                    	invPgw.setName(link.get(1));
	                    	invPgw.setNetStatus(getDefaultManual(PointElementType.PGW));
	                    	invPgw.setElementNodeId(link.get(2));
                        	invPgw.setSiteObjectId(link.get(3));
                        	invPgw.setTypeName(link.get(4));
                        	Integer maxThroughputValue = (link.get(5) != null && !link.get(5).isEmpty())
            					    ? Integer.parseInt(link.get(5))
            					    : 0;
                        	if(maxThroughputValue != null)
            					invPgw.setMaxNbThroughput(maxThroughputValue);
                        	
                        	PgwType pgwType = UcmdbServiceProvider.getInstance().getPgwTypeService().findPgwTypeByName(link.get(4));
                        	if(pgwType != null)
	                        	invPgw.setTypeId(pgwType.getId());
	                            Site site = UcmdbServiceProvider.getInstance().getSiteService().findByObjectIdAndVersionId(link.get(3),versionId);
	                            if(site != null)
	                            invPgw.setSiteId(site.getId());
	                            UcmdbServiceProvider.getInstance().getPgwService().savePgw(invPgw, versionId, true);
	                    }
	                }
	            } catch(Exception e) {
	                addError("ucmdb.exception.pgw.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
	            }
	        }
	    }
		
		if (!getErrorList().isEmpty() && getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}
	
	
	public InvPgw findPgwByObjectId(String objectId, String versionId) {
		return UcmdbServiceProvider.getInstance().getInvPgwService().findByObjectIdAndVersionId(objectId, versionId);
	}
}
