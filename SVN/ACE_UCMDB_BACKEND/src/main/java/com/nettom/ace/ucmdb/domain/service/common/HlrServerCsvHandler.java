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
import com.nettom.ace.ucmdb.domain.model.catalog.HlrType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;
import com.nettom.ace.ucmdb.domain.model.view.network.InvHlr;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.service.HlrService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class HlrServerCsvHandler extends ServerCsvHandler {
	private static final Log log = LogFactory.getLog(HlrServerCsvHandler.class);

	private List<InvHlr>valideLine=new ArrayList<InvHlr>();
	private HlrService hlrService;
	
	public HlrServerCsvHandler(Attribute[] attributes, String versionId,HlrService hlrService) {
		super(attributes, versionId);
		this.hlrService=hlrService;
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {
		super.line(_cols, _lineNumber);
		if (valueTab != null) {
			try {
				String objectId = NptUtils.trimAll(valueTab[0]);
				String name = NptUtils.trimAll(valueTab[1]);
				String elementId = NptUtils.trimAll(valueTab[2]);
				String siteId = NptUtils.trimAll(valueTab[3]);
				String type = NptUtils.trimAll(valueTab[4]);
				String rawValue = valueTab[5];
				Integer nbsubs = (rawValue != null && !NptUtils.trimAll(rawValue).isEmpty())
				    ? Integer.parseInt(NptUtils.trimAll(rawValue))
				    : 0;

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
					addError("ucmdb.exception.site.hlr.doesntExist",Category.INVALID_SITE, siteId, objectId);
				}
				
				HlrType hlrType = UcmdbServiceProvider.getInstance().getHlrTypeService().findByName(type);
				if (findHlrByObjectId(objectId, versionId) == null) {
					try {
						testHlr(objectId, name, type, siteId, versionId);
					} catch (UcmdbException e) {

						isOk = false;
						addError(e.getMessage(), e.getCat());
					}
				}
				if(isOk)
				{	
					InvHlr invHlr = new InvHlr();
					invHlr.setObjectId(objectId);
					invHlr.setName(name);
					invHlr.setElementNodeId(elementId);
					invHlr.setInvSite(asite);
					invHlr.setType(hlrType);
					invHlr.setTypeId(hlrType.getId());
					invHlr.setTypeName(type);
					if(nbsubs !=null) {
						invHlr.setMaxNbSubscribers(nbsubs);
					}
					invHlr.setNetStatus(getDefaultManual(PointElementType.HLR));
					valideLine.add(invHlr);
				}
				else {
					addError("ucmdb.error.handler.hlr.exist", Category.NE_AlREADY_EXIST, objectId);
				}
			} catch (Exception e) {
				log.error(e);
				System.out.println("error");
			}
		}
	}
	
	@Override
	public void endDocument() {
		if (valideLine.size() != 0) {
			for(InvHlr hlr : valideLine) {
				
				if(hlr != null) {
					InvHlr aHlr = UcmdbServiceProvider.getInstance().getInvHlrService().findByObjectIdAndVersionId(hlr.getObjectId(), versionId);
						if(aHlr == null) {
							try {
								hlrService.saveHlr(hlr, versionId, true);
							} catch (UcmdbException e) {
								addError("ucmdb.exception.errorsaving", Category.UNSUCCESSFULLY_SAVED, hlr.getName());
							}
						}else {
							try {
								hlr.setId(aHlr.getId());
								hlrService.saveHlr(hlr, versionId, true);
							} catch (UcmdbException e) {
								addError("ucmdb.exception.errorsaving", Category.UNSUCCESSFULLY_SAVED, hlr.getName());
							}
						}
				}
 			}
			
		}
		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}
	
	public InvHlr findHlrByObjectId(String objectId, String versionId) {
		return UcmdbServiceProvider.getInstance().getInvHlrService().findByObjectIdAndVersionId(objectId, versionId);
	}
	
	public void testHlr(String id, String name, String type, String siteId, String versionId) throws UcmdbException {
		Category cat = null;
		boolean added = true;
		String message = "";
		if(name == null || name.trim().isEmpty() || id == null || id.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		if(UcmdbServiceProvider.getInstance().getHlrService().hlrExist(versionId, name, id))
		{
			message = UcmdbI18nManager.getTextParam("exception.hlr.same.nameOrId", id);
			cat = Category.SAME_DATA;
			added = false;
		}
		if(type == null || type.isEmpty())
		{
			message += ImporterErrorTemplate.getMissingTypeMessage(name, type, NeTypes.HLR);
			cat = Category.MISSING_TYPE;
			added = false;
		}
		else
		{
			HlrType hlrType = UcmdbServiceProvider.getInstance().getHlrTypeService().findByName(type);
			if(hlrType == null)
			{
				message += ImporterErrorTemplate.getMissingTypeMessage(name, type, NeTypes.HLR);
				cat = Category.MISSING_TYPE;
				added = false;
			}
		}
		
		if(siteId == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage(siteId, name, NeTypes.HLR);
			cat = Category.MISSING_SITE;
			added = false;
		}
		else if(findSiteByObjectId(siteId,versionId) == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage(siteId, name, NeTypes.HLR);
			cat = Category.MISSING_SITE;
			added = false;
		}
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("exception.hlr.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(id != null && id.length() > 100)
		{
			message = UcmdbI18nManager.getText("exception.hlr.id.less.characters");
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
