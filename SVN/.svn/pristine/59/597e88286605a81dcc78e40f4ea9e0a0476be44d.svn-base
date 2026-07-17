package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.TrauType;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Trau;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrau;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.TrauService;
import com.nettom.ace.ucmdb.domain.service.catalog.TrauTypeService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class TrauServerCsvHandler extends ServerCsvHandler{
	
	private SiteService siteService;
	private TrauTypeService trauTypeService;
	private TrauService trauService;
	private InvTrau invTrau;
	
	public TrauServerCsvHandler(Attribute[] attributes, String versionId, SiteService siteService,TrauTypeService trauTypeService, TrauService trauService) {
		super(attributes, versionId);
		this.siteService = siteService;
		this.trauTypeService = trauTypeService;
		this.trauService = trauService;
	}
	
	@Override
	public void line(String[] _cols, int _lineNumber) {

		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				String objectId = valueTab[0];
				String trauName = valueTab[1];
				String siteId = valueTab[2];
				String typeName = valueTab[3];
				

				List<String> eb = new ArrayList<>();

				boolean result = true;
				boolean isOk = true;
				try {
					StringBuffer message = new StringBuffer();

					if (objectId == null || trauName == null) {
						addError("ucmdb.exception.node.fillNameAndId.notfilled", Category.MANDATORY_FIELD_MISSING,
								_lineNumber);
						return;
					}

					Site aSite = siteService.findByObjectIdAndVersionId(siteId, versionId);
					Trau trau = trauService.findByObjectIdAndVersionId(objectId, versionId);

					if (trau == null) {
						if (aSite == null) {
							isOk = false;
							addError("ucmdb.exception.trau.site.not.found", Category.MISSING_SITE, _lineNumber, siteId,
									objectId + " , " + trauName);
							return;
						}

						if (trau == null) {
							try {
								UcmdbServiceProvider.getInstance().getTrauService().testTrau(objectId, trauName, aSite,
										versionId);
							} catch (UcmdbException e) {
								isOk = false;
								message.append(e.getMessage());
							}
						}
						result = isOk && test(objectId, trauName, message);
					}

					if (!result && isOk)
						addError("ucmdb.error.handler.trau.exist", Category.NE_AlREADY_EXIST, _lineNumber, objectId,
								trauName);

					if (result) {
						Collections.addAll(eb, objectId, trauName, siteId, typeName);
						lineList.add(eb);
					}
				} catch (Exception e) {
					addError("ucmdb.exception.trau.importerror", Category.UNKNOWN_CATEGORY, _lineNumber,
							e.getMessage());
				}
			} catch (Exception e) {
				addError("ucmdb.exception.trau.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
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
	                	Trau trauBean = UcmdbServiceProvider.getInstance().getTrauService().findByObjectIdAndVersionId(link.get(0), versionId);
	                	invTrau = new InvTrau();
	                	if(trauBean == null){
	                        try {
	                        	invTrau.setObjectId(link.get(0));
	                        	invTrau.setName(link.get(1));
	                        	invTrau.setNetStatus(getDefaultManual(PointElementType.TRAU));
	                        	invTrau.setSiteObjectId(link.get(2));
	                        	invTrau.setTypeName(link.get(3));
	                           
	                            TrauType trauType = trauTypeService.findTrauTypeByName(link.get(3));
	                            invTrau.setTypeId(trauType.getId());
	                            Site site = siteService.findByObjectIdAndVersionId(link.get(2),versionId);
	                            invTrau.setSiteId(site.getId());
	                            UcmdbServiceProvider.getInstance().getTrauService().saveTrau(invTrau, versionId, true);
	                        } catch(UcmdbException e) {
	                            addError("ucmdb.exception.mme.importerror", e.getCat(), e.getMessage());
	                        }
	                    }else {
	                    	invTrau = UcmdbServiceProvider.getInstance().getInvTrauService().findByObjectIdAndVersionId(link.get(0),versionId);
	                    	invTrau.setObjectId(link.get(0));
                        	invTrau.setName(link.get(1));
                        	invTrau.setNetStatus(getDefaultManual(PointElementType.TRAU));
                        	invTrau.setSiteObjectId(link.get(2));
                        	invTrau.setTypeName(link.get(3));
                           
                            TrauType trauType = trauTypeService.findTrauTypeByName(link.get(3));
                            invTrau.setTypeId(trauType.getId());
                            Site site = siteService.findByObjectIdAndVersionId(link.get(2),versionId);
                            invTrau.setSiteId(site.getId());
	                    	 UcmdbServiceProvider.getInstance().getTrauService().saveTrau(invTrau, versionId, true);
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
