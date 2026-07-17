package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.Operator;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.GNodeBType;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.fiveg.GNodeB;
import com.nettom.ace.ucmdb.domain.model.network.fiveg.Role5G;
import com.nettom.ace.ucmdb.domain.model.network.fourg.MME;
import com.nettom.ace.ucmdb.domain.model.network.fourg.SGW;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvGNodeB;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class GNodeBServerCsvHandler extends ServerCsvHandler{

	private SiteService siteService;
	private InvGNodeB invGNodeB;
	
	public GNodeBServerCsvHandler(Attribute[] attributes, String versionId, SiteService siteService) {
		super(attributes, versionId);
		this.siteService = siteService;

	}

	@Override
	public void line(String[] _cols, int _lineNumber) {

	    super.line(_cols, _lineNumber);

	    if (valueTab != null) {
	        try {
	            String objectId = valueTab[0];
	            String name = valueTab[1];
	            String siteId = valueTab[2];
	            String typeName = valueTab[3];
	            String operator = valueTab[4];
	            String parentMme = valueTab[5];
	            String parentSgw = valueTab[6];

	            List<String> eb = new ArrayList<>();
	            boolean result = true;
	            boolean isOk = true;

	            try {
	                StringBuffer message = new StringBuffer();

	                // Checking mandatory fields
	                if (objectId == null || name == null) {
	                    addError("ucmdb.exception.node.fillNameAndId.notfilled",
	                             Category.MANDATORY_FIELD_MISSING, _lineNumber);
	                    return;
	                }

	                //Search for the site and the existing gNodeB
	                Site aSite = siteService.findByObjectIdAndVersionId(siteId, versionId);
	                GNodeB gNodeB = UcmdbServiceProvider.getInstance()
	                                .getGNodeBService()
	                                .findGNodeBByObjectIdAndVersionId(objectId, versionId);

	                //Case 1: gNodeB does not exist yet
	                if (gNodeB == null) {
	                    if (aSite == null) {
	                        isOk = false;
	                        addError("ucmdb.exception.gnodeb.site.not.found",
	                                 Category.MISSING_SITE, _lineNumber,
	                                 siteId, objectId + " , " + name);
	                        return;
	                    }

	                    try {
	                        UcmdbServiceProvider.getInstance()
	                            .getGNodeBService()
	                            .testGNodeB(objectId, name, aSite, versionId);
	                    } catch (UcmdbException e) {
	                        isOk = false;
	                        message.append(e.getMessage());
	                    }

	                    result = isOk && test(objectId, name, message);
	                }

	                //Case 2: gNodeB already exists and is a Role5G
	                else if (gNodeB instanceof Role5G) {
	                    message.append(UcmdbI18nManager.getTextParam(
	                        "ucmdb.error.handler.gnodeB.role5g.exist",
	                        gNodeB.getObjectId()));
	               
	                    return;
	                }

	               
	                if (result) {
	                    Collections.addAll(eb, objectId, name, siteId,typeName,operator,parentMme,parentSgw);
	                    lineList.add(eb);
	                }

	            } catch (Exception e) {
	                addError("ucmdb.exception.gnodeb.importerror",
	                         Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
	            }

	        } catch (Exception e) {
	            addError("ucmdb.exception.gnodeb.importerror",
	                     Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
	        }
	    }
	}

	
	@Override
	public void endDocument() {
	    if (lineList.size() != 0) {
	        for (int i = 0; i < lineList.size(); i++) {
	            try {
	                List<String> link = lineList.get(i);
	                if (link != null) {
	                    GNodeB gNodeBBean = UcmdbServiceProvider.getInstance()
	                            .getGNodeBService()
	                            .findGNodeBByObjectIdAndVersionId(link.get(0), versionId);

	                    invGNodeB = new InvGNodeB();

	                    if (gNodeBBean == null) {
	                        try {
	                            invGNodeB.setObjectId(link.get(0));
	                            invGNodeB.setName(link.get(1));
	                            invGNodeB.setNetStatus(getDefaultManual(PointElementType.gNodeB));
	                            invGNodeB.setSiteObjectId(link.get(2));
	                            invGNodeB.setTypeName(link.get(3));
	                            invGNodeB.setOperatorName(link.get(4));
	                            Operator operator = UcmdbServiceProvider.getInstance().getOperatorService().findByName(link.get(4));
	                        	MME mme = UcmdbServiceProvider.getInstance().getMmeService().findByNameAndVersionId(link.get(5), versionId);
	                        	SGW sgw = UcmdbServiceProvider.getInstance().getSgwService().findByNameAndVersionId(link.get(6), versionId);
	                            if (operator != null) {
	                            	invGNodeB.setOperator(operator);
	                            	
	                            }
	                            if (mme != null) {
	                                HashMap<String, MME> mmeMap = new HashMap<>();
	                                mmeMap.put(mme.getID_NPT(), mme);
	                                invGNodeB.setMmeList(mmeMap);
	                            }
	                            if (sgw != null) {
	                                HashMap<String, SGW> sgwMap = new HashMap<>();
	                                sgwMap.put(sgw.getID_NPT(), sgw);
	                                invGNodeB.setSgwList(sgwMap);
	                            }
	                            GNodeBType gNodeBType = UcmdbServiceProvider.getInstance()
	                                    .getgNodeBTypeService()
	                                    .findGNodeBTypeByName(link.get(3));
	                            invGNodeB.setTypeId(gNodeBType.getId());
	                            Site site = siteService.findByObjectIdAndVersionId(link.get(2), versionId);
	                            invGNodeB.setSiteId(site.getId());

	                            UcmdbServiceProvider.getInstance().getGNodeBService().saveGNodeB(invGNodeB, versionId, true);
	                        } catch (UcmdbException e) {
	                            addError("ucmdb.exception.gnodeb.importerror", e.getCat(), e.getMessage());
	                            e.printStackTrace();
	                        }
	                    } else {
	                        invGNodeB = UcmdbServiceProvider.getInstance()
	                                .getInvGNodeBService()
	                                .findByObjectIdAndVersionId(link.get(0), versionId);

	                        invGNodeB.setObjectId(link.get(0));
	                        invGNodeB.setName(link.get(1));
	                        invGNodeB.setNetStatus(getDefaultManual(PointElementType.gNodeB));
	                        invGNodeB.setObjectId(link.get(2));
	                        invGNodeB.setTypeName(link.get(3));
	                        invGNodeB.setOperatorName(link.get(4));
                            Operator operator = UcmdbServiceProvider.getInstance().getOperatorService().findByName(link.get(4));
                            
	                        MME mme = UcmdbServiceProvider.getInstance().getMmeService().findByNameAndVersionId(link.get(5), versionId);
                        	SGW sgw = UcmdbServiceProvider.getInstance().getSgwService().findByNameAndVersionId(link.get(6), versionId);
                        	
                        	if (operator != null) {
                            	invGNodeB.setOperator(operator);
                            	
                            }
                            if (mme != null) {
                                HashMap<String, MME> mmeMap = new HashMap<>();
                                mmeMap.put(mme.getID_NPT(), mme);
                                invGNodeB.setMmeList(mmeMap);
                            }
                            if (sgw != null) {
                                HashMap<String, SGW> sgwMap = new HashMap<>();
                                sgwMap.put(sgw.getID_NPT(), sgw);
                                invGNodeB.setSgwList(sgwMap);
                            }
                            
	                        GNodeBType gNodeBType = UcmdbServiceProvider.getInstance()
	                                .getgNodeBTypeService()
	                                .findGNodeBTypeByName(link.get(3));
	                        invGNodeB.setTypeId(gNodeBType.getId());
	                        Site site = siteService.findByObjectIdAndVersionId(link.get(2), versionId);
	                        invGNodeB.setSiteId(site.getId());

	                        UcmdbServiceProvider.getInstance()
	                                .getGNodeBService()
	                                .saveGNodeB(invGNodeB, versionId, true);
	                    }
	                }
	            } catch (Exception e) {
	            	e.printStackTrace();
	                addError("ucmdb.exception.gnodeb.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
	            }
	        }
	    }

	    if (!getErrorList().isEmpty() && getErrorList().size() > 0) {
	        ucmdbErrorImportLineService.saveAll(getErrorList());
	    }
	}

}
