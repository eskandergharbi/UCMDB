package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.MmeType;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.fourg.MME;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMme;
import com.nettom.ace.ucmdb.domain.service.MMEService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.MmeTypeService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class MmeServerCsvHandler extends ServerCsvHandler{
	
	private SiteService siteService;
	private MmeTypeService mmeTypeService;
	private MMEService mmeService;
	private InvMme invMme;
	
	public MmeServerCsvHandler(Attribute[] attributes, String versionId, SiteService siteService,MmeTypeService mmeTypeService, MMEService mmeService) {
		super(attributes, versionId);
		this.siteService = siteService;
		this.mmeTypeService = mmeTypeService;
		this.mmeService = mmeService;
	}
	
	@Override
	public void line(String[] _cols, int _lineNumber) {

		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				// String operator = valueTab[4];
				// String parent = valueTab[5];
				
				String objectId = valueTab[0]; 
				String mmeName  = valueTab[1]; 
				String siteId   = valueTab[2]; 
				String typeName = valueTab[3]; 


				List<String> eb = new ArrayList<>();

				boolean result = true;
				boolean isOk = true;
				try {
					StringBuffer message = new StringBuffer();

					if (objectId == null || mmeName == null) {
						addError("ucmdb.exception.node.fillNameAndId.notfilled", Category.MANDATORY_FIELD_MISSING,
								_lineNumber);
						return;
					}

					Site aSite = siteService.findByObjectIdAndVersionId(siteId, versionId);
					MME mme = mmeService.findByObjectIdAndVersionId(objectId, versionId);

					if (mme == null) {
						if (aSite == null) {
							isOk = false;
							addError("ucmdb.exception.mme.site.not.found", Category.MISSING_SITE, _lineNumber, siteId,
									objectId + " , " + mmeName);
							return;
						}

						if (mme == null) {
							try {
								UcmdbServiceProvider.getInstance().getMmeService().testMme(objectId, mmeName, aSite,typeName,
										versionId);
							} catch (UcmdbException e) {
								isOk = false;
								message.append(e.getMessage());
							}
						}
						result = isOk && test(objectId, mmeName, message);
					}

					if (!result && isOk)
						addError("ucmdb.error.handler.mme.exist", Category.NE_AlREADY_EXIST, _lineNumber, objectId,
								mmeName);

					if (result) {
						Collections.addAll(eb, objectId, mmeName, siteId, typeName);
						lineList.add(eb);
					}
				} catch (Exception e) {
					addError("ucmdb.exception.mme.importerror", Category.UNKNOWN_CATEGORY, _lineNumber,
							e.getMessage());
				}
			} catch (Exception e) {
				addError("ucmdb.exception.mme.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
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
	                	MME mmeBean = UcmdbServiceProvider.getInstance().getMmeService().findByObjectIdAndVersionId(link.get(0), versionId);
	                	invMme = new InvMme();
	                	if(mmeBean == null){
	                        try {
	                        	invMme.setObjectId(link.get(0));
	                        	invMme.setName(link.get(1));
	                        	invMme.setNetStatus(getDefaultManual(PointElementType.MME));
	                        	invMme.setSiteObjectId(link.get(2));
	                        	invMme.setTypeName(link.get(3));
	                           
	                            MmeType mmeType = mmeTypeService.findMmeTypeByName(link.get(3));
	                            invMme.setTypeId(mmeType.getId());
	                            Site site = siteService.findByObjectIdAndVersionId(link.get(2),versionId);
	                            invMme.setSiteId(site.getId());
	                            UcmdbServiceProvider.getInstance().getMmeService().saveMme(invMme, versionId, true);
	                        } catch(UcmdbException e) {
	                            addError("ucmdb.exception.mme.importerror", e.getCat(), e.getMessage());
	                        }
	                    }else {
	                    	invMme = UcmdbServiceProvider.getInstance().getInvMmeService().findByObjectIdAndVersionId(link.get(0), versionId);
	                    	invMme.setObjectId(link.get(0));
	                    	invMme.setName(link.get(1));
	                    	invMme.setSiteObjectId(link.get(2));
	                    	invMme.setTypeName(link.get(3));
	                    	MmeType mmeType = mmeTypeService.findMmeTypeByName(link.get(3));
	                        invMme.setTypeId(mmeType.getId());
	                    	Site site = siteService.findByObjectIdAndVersionId(link.get(2),versionId);
	                        invMme.setSiteId(site.getId());
	                    	UcmdbServiceProvider.getInstance().getMmeService().saveMme(invMme, versionId, true);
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
