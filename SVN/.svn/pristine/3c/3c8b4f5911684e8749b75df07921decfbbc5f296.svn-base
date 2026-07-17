package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.HssType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;
import com.nettom.ace.ucmdb.domain.model.view.network.InvHss;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.service.HssService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class HssServerCsvHandler extends ServerCsvHandler{
	
	private static final Log log = LogFactory.getLog(HssServerCsvHandler.class);

	private List<InvHss>valideLine=new ArrayList<InvHss>();
	private HssService hssService;
	
	public HssServerCsvHandler(Attribute[] attributes, String versionId,HssService hssService) {
		super(attributes, versionId);
		this.hssService=hssService;
	}
	
	@Override
	public void line(String[] _cols, int _lineNumber) {
		super.line(_cols, _lineNumber);
		if(valueTab != null)
		{	
			try
			{
				String objectId = NptUtils.trimAll(valueTab[0]);       
				String name = NptUtils.trimAll(valueTab[1]);           
				String siteId = NptUtils.trimAll(valueTab[2]);         
				String type = NptUtils.trimAll(valueTab[3]);           
				String elementId = NptUtils.trimAll(valueTab[4]);      
				String rawValue = valueTab[5];                        
				Integer nbsubs = (rawValue != null && !NptUtils.trimAll(rawValue).isEmpty())
				    ? Integer.parseInt(NptUtils.trimAll(rawValue))
				    : 0;

				boolean isOk = true;
				
				String siteID = "";
				InvSite asite = findInvSiteByObjectId(siteId,versionId);
				
				if(asite != null)
					siteID = asite.getId();
				
				if(siteID.equals(""))
				{
					isOk=false;
					addError("ucmdb.exception.site.ipclk.doesntExist",Category.INVALID_SITE, siteId, objectId);
				}
				
				HssType hssType = UcmdbServiceProvider.getInstance().getHssTypeService().findByName(type);
				if (findHssByObjectId(objectId, versionId) == null) {
					try {
						testHss(objectId, name, asite, versionId);
					} catch (UcmdbException e) {

						isOk = false;
						addError(e.getMessage(), e.getCat());
					}
				}
				
				if(isOk)
				{	
					InvHss invHss = new InvHss();
					invHss.setObjectId(objectId);
					invHss.setName(name);
					invHss.setElementNodeId(elementId);
					invHss.setInvSite(asite);
					invHss.setType(hssType);
					invHss.setTypeId(hssType.getId());
					invHss.setTypeName(type);
					if(nbsubs !=null) {
						invHss.setMaxNbSubscribers(nbsubs);
					}
					invHss.setNetStatus(getDefaultManual(PointElementType.HSS));
					valideLine.add(invHss);
				}
				else {
					addError("ucmdb.error.handler.hss.exist", Category.NE_AlREADY_EXIST, objectId);
				}
				
			} catch (Exception e) {
				log.error(e);
			}
		}
	}
	
	@Override
	public void endDocument() {
		if (valideLine.size() != 0) {
			for(InvHss hss : valideLine) {
				
				if(hss != null) {
					InvHss aHss = UcmdbServiceProvider.getInstance().getInvHssService().findByObjectIdAndVersionId(hss.getObjectId(), versionId);
						if(aHss == null) {
							try {
								hssService.saveHss(hss, versionId, true);
							} catch (UcmdbException e) {
								addError("ucmdb.exception.errorsaving", Category.UNSUCCESSFULLY_SAVED, hss.getName());
							}
						}else {
							try {
								hss.setId(aHss.getId());
								hssService.saveHss(hss, versionId, true);
							} catch (UcmdbException e) {
								addError("ucmdb.exception.errorsaving", Category.UNSUCCESSFULLY_SAVED, hss.getName());
							}
						}
				}
 			}
			
		}
		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}
	
	public InvHss findHssByObjectId(String objectId, String versionId) {
		return UcmdbServiceProvider.getInstance().getInvHssService().findByObjectIdAndVersionId(objectId, versionId);
	}
	
	public void testHss(String id, String name, InvSite aSite, String versionId) throws UcmdbException {
		
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.hss.missing.data", name);
		boolean added = true;
		if(name == null || name.trim().isEmpty() || id == null || id.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		if(UcmdbServiceProvider.getInstance().getHssService().hssExist(versionId, name, id))
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.hss.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}
		if(aSite == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage("", name, NeTypes.HSS);
			cat = Category.MISSING_SITE;
			added = false;
		}
		else if(findInvSiteByObjectId(aSite.getObjectId(),versionId) == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.HSS);
			cat = Category.MISSING_SITE;
			added = false;
		}
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.hss.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(id != null && id.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.hss.id.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(!added)
		{
			UcmdbException e = new UcmdbException(message);
			e.setCat(cat);
			throw e;
		}
		
	}
}
