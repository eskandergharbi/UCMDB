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
import com.nettom.ace.ucmdb.domain.model.catalog.IpclkType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIpclk;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.service.network.IpclkService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class IPclkServerCsvHandler extends ServerCsvHandler{
	
	private static final Log log = LogFactory.getLog(IPclkServerCsvHandler.class);
	private List<InvIpclk>valideLine=new ArrayList<InvIpclk>();
	private IpclkService ipclkService;
	
	public IPclkServerCsvHandler(Attribute[] attributes, String versionId,IpclkService ipclkService) {
		super(attributes, versionId);
		this.ipclkService=ipclkService;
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
				String elementId = NptUtils.trimAll(valueTab[2]);
				String siteId = NptUtils.trimAll(valueTab[3]);
				String type = NptUtils.trimAll(valueTab[4]);
				
				boolean isOk = true;
				
				if(objectId == null || name == null)
				{
					isOk=false;
					addError("ucmdb.exception.node.fillNameAndId.notfilled", _lineNumber);
				}
				
				InvSite asite = findInvSiteByObjectId(siteId,versionId);
				
				String siteID = "";
				if(asite != null)
					siteID = asite.getId();
				
				if(siteID.equals(""))
				{
					isOk=false;
					addError("ucmdb.exception.site.ipclk.doesntExist",Category.INVALID_SITE, siteId, objectId);
				}
				
				
				IpclkType ipclkType = UcmdbServiceProvider.getInstance().getIpclkTypeService().findByName(type);
				
				if (findIpclkByObjectId(objectId, versionId) == null) {
					try {
						testIpclk(objectId, name, type, siteId, versionId);
					} catch (UcmdbException e) {

						isOk = false;
						addError(e.getMessage(), e.getCat());
					}
				}
		
				if(isOk)
				{	
					InvIpclk ipclk = new InvIpclk();
					ipclk.setObjectId(objectId);
					ipclk.setName(name);
					ipclk.setElementNodeId(elementId);
					ipclk.setInvSite(asite);
					ipclk.setType(ipclkType);
					ipclk.setTypeId(ipclkType.getId());
					ipclk.setTypeName(type);
					ipclk.setNetStatus(getDefaultManual(PointElementType.IPCLK));
					valideLine.add(ipclk);
				}
				else {
					addError("ucmdb.error.handler.ipclk.exist", Category.NE_AlREADY_EXIST, objectId);
				}
				
			} catch (Exception e) {
				log.error(e);
			}
		}
	}
	
	
	@Override
	public void endDocument() {
		if (valideLine.size() != 0) {
			for(InvIpclk ipclk : valideLine) {
				
				if(ipclk != null) {
					InvIpclk aIpclk = UcmdbServiceProvider.getInstance().getInvIpclkService().findByObjectIdAndVersionId(ipclk.getObjectId(), versionId);
						if(aIpclk == null) {
							try {
								ipclkService.saveIpclk(ipclk, versionId, true);
							} catch (UcmdbException e) {
								addError("ucmdb.exception.errorsaving", Category.UNSUCCESSFULLY_SAVED, ipclk.getName());
							}
						}else {
							try {
								ipclk.setId(aIpclk.getId());
								ipclkService.saveIpclk(ipclk, versionId, true);
							} catch (UcmdbException e) {
								addError("ucmdb.exception.errorsaving", Category.UNSUCCESSFULLY_SAVED, ipclk.getName());
							}
						}
				}
 			}
			
		}
		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}
	
	
	public void testIpclk(String id, String name, String type, String siteId, String versionId) throws UcmdbException {
		Category cat = null;
		boolean added = true;
		String message = "";
		if(name == null || name.trim().isEmpty() || id == null || id.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		if(UcmdbServiceProvider.getInstance().getIpclkService().ipclkExist(versionId, name, id))
		{
			message = UcmdbI18nManager.getTextParam("ucmdb.exception.ipclk.same.nameOrId", id);
			cat = Category.SAME_DATA;
			added = false;
		}
		if(type == null || type.isEmpty())
		{
			message += ImporterErrorTemplate.getMissingTypeMessage(name, type, NeTypes.IPCLK);
			cat = Category.MISSING_TYPE;
			added = false;
		}
		else
		{
			IpclkType ipclkType = UcmdbServiceProvider.getInstance().getIpclkTypeService().findByName(type);
			if(ipclkType == null)
			{
				message += ImporterErrorTemplate.getMissingTypeMessage(name, type, NeTypes.IPCLK);
				cat = Category.MISSING_TYPE;
				added = false;
			}
		}
		
		if(siteId == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage(siteId, name, NeTypes.IPCLK);;
			cat = Category.MISSING_SITE;
			added = false;
		}
		else if(findSiteByObjectId(siteId,versionId) == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage(siteId, name, NeTypes.IPCLK);
			cat = Category.MISSING_SITE;
			added = false;
		}
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.ipclk.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(id != null && id.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.ipclk.id.less.characters");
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

	public InvIpclk findIpclkByObjectId(String objectId, String versionId) {
		return UcmdbServiceProvider.getInstance().getInvIpclkService().findByObjectIdAndVersionId(objectId, versionId);
	}
}
