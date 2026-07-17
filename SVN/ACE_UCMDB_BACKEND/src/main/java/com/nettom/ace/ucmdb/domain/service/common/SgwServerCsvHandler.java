package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.Operator;
import com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.SgwType;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.fourg.SGW;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgw;
import com.nettom.ace.ucmdb.domain.service.SGWService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.SgwTypeService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class SgwServerCsvHandler extends ServerCsvHandler{
	
	private SiteService siteService;
	private SgwTypeService sgwTypeService;
	private SGWService sgwService;
	InvSgw invSgw = null;
	
	public SgwServerCsvHandler(Attribute[] attributes, String versionId, SiteService siteService,SgwTypeService sgwTypeService, SGWService sgwService) {
		super(attributes, versionId);
		this.siteService = siteService;
		
		this.sgwTypeService = sgwTypeService;
		this.sgwService = sgwService;
		
	}
	
	@Override
	public void line(String[] _cols, int _lineNumber) {
		super.line(_cols, _lineNumber);
		
		if(valueTab != null)
		{
			try
			{
				String objectId         = valueTab[0];
				String name             = valueTab[1];
				String maxNbThroughput = valueTab[2];
				String siteId     = valueTab[3];
				String type         = valueTab[4];
				String operator     = valueTab[5];
				String ethVcMapping     = valueTab[6];

				boolean result = true;
				boolean isOk = true;
				try
				{
					StringBuffer message = new StringBuffer();
					
					if(objectId == null || name == null)
					{
						addError("ucmdb.exception.node.fillNameAndId.notfilled", Category.MANDATORY_FIELD_MISSING, _lineNumber);
						return;
					}
					
					Site aSite = siteService.findByObjectIdAndVersionId(siteId,versionId);
					SGW sgwBean = sgwService.findByObjectIdAndVersionId(objectId, versionId);
					
					if(sgwBean == null) {
						if(aSite == null)
						{
							isOk = false;
							addError("ucmdb.exception.sgw.site.not.found", Category.MISSING_SITE, _lineNumber, siteId, objectId + " , " + name);
							return;
						}else {
						
							try
							{
								UcmdbServiceProvider.getInstance().getSGWService().testSgw(objectId, name, aSite,type, versionId);
							}
							catch(UcmdbException e)
							{
								isOk = false;
								message.append(e.getMessage());
								//ErrorHandler.getInstance().addImportError(e.getMessage(), NeTypes.SGSN, e.getCat());
								
							}
						}
						result = isOk && test(objectId, name, message);
					}
					
					
					
					
					if(!result && isOk) 
						addError("ucmdb.error.handler.sgw.exist", Category.NE_AlREADY_EXIST, _lineNumber, objectId, name);
				
					if(result)
					{
						List<String> eb = new ArrayList<>();
						eb.add(0, objectId);
						eb.add(1, name);
						eb.add(2,maxNbThroughput);
						eb.add(3, siteId);
						eb.add(4, type);
						eb.add(5, operator);
						eb.add(6, ethVcMapping);
						
						lineList.add(eb);
					}
				}
				catch(Exception e)
				{
					addError("ucmdb.exception.sgw.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
				}
			}
			catch(Exception e)
			{
				addError("ucmdb.exception.sgw.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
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
	                	SGW sgwBean = UcmdbServiceProvider.getInstance().getSGWService().findByObjectIdAndVersionId(link.get(0), versionId);
	                    if(sgwBean == null){
	                        try {
	                        	
	                            invSgw = new InvSgw();
	                            invSgw.setObjectId(link.get(0));
	                            invSgw.setName(link.get(1));
	                            invSgw.setNetStatus(getDefaultManual(PointElementType.SGSN));
	                            invSgw.setMaxNbThroughput(Double.parseDouble(link.get(2)));
	                            invSgw.setSiteObjectId(link.get(3));
	                            invSgw.setTypeName(link.get(4));
	                            
	                            SgwType sgwType = sgwTypeService.findSgwTypeByName(link.get(4));
	                            invSgw.setTypeId(sgwType.getId());
	                            Site site = siteService.findByObjectIdAndVersionId(link.get(3),versionId);
	                            invSgw.setSiteId(site.getId());
	                            Operator operator = UcmdbServiceProvider.getInstance().getOperatorService().findByName(link.get(5));
	                            if(operator != null)
	                            invSgw.setOperatorId(operator.getId());
	                            invSgw.setOperatorName(operator.getName());
	                            invSgw.setEthVCMapping(VCMapping.valueOfVcMapping(link.get(6)));

	                            UcmdbServiceProvider.getInstance().getSGWService().saveSgw(invSgw, versionId, true);
	                        } catch(UcmdbException e) {
	                            addError("ucmdb.exception.sgw.importerror", e.getCat(), e.getMessage());
	                        }
	                    }else {
	                    	 UcmdbServiceProvider.getInstance().getSGWService().saveSgw(invSgw, versionId,true);
	                    }
	                }
	            } catch(Exception e) {
	                addError("ucmdb.exception.sgw.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
	            }
	        }
	    }
		
		if (!getErrorList().isEmpty() && getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

}
