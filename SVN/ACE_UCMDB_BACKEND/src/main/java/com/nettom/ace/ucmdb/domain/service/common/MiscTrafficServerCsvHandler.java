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
import com.nettom.ace.ucmdb.domain.model.catalog.BoardType;
import com.nettom.ace.ucmdb.domain.model.network.MiscTraffic;
import com.nettom.ace.ucmdb.domain.model.network.QAdm;
import com.nettom.ace.ucmdb.domain.model.network.QMiscTraffic;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMiscTraffic;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.BoardTypeService;
import com.nettom.ace.ucmdb.domain.service.network.MiscTrafficService;

public class MiscTrafficServerCsvHandler extends ServerCsvHandler{
	private static final Log log = LogFactory.getLog(MiscTrafficServerCsvHandler.class);
	
	private SiteService siteService;
	private MiscTrafficService miscTrafficService;
	private BoardTypeService boardTypeService;
	
	public MiscTrafficServerCsvHandler(Attribute[] attribute, String versionId, SiteService siteService, MiscTrafficService miscTrafficService, BoardTypeService boardTypeService) {
		super(attribute, versionId);
		this.siteService = siteService;
		this.miscTrafficService = miscTrafficService;
		this.boardTypeService = boardTypeService;
	}
//	
//	@Override
//	public void line(Object object, int lineNumber) {
//		String[] cols =  new String[0];
//		if(object instanceof ElementMiscTraffic){
//			 cols = buildValues((ElementMiscTraffic)object);
//		}
//		line(cols, lineNumber);
//	}
//	
//	
//	protected String[] buildValues(ElementMiscTraffic element){
//		String[] cols = new String[5];
//				
//		cols[0] = strValue(element.getId());
//		cols[1] = strValue(element.getName());
//		cols[2] = strValue(element.getSite());
//		cols[3] = strValue(element.getBoardTypeCode());
//		cols[4] = strValue(element.getModel());
//
//		
//		if(attribute == null || attribute.length == 0){
//			attribute = new Attribute[9];
//			for(int i=0; i<attribute.length;i++){
//				attribute[i] = new Attribute("");
//				attribute[i].setCol(i);
//			}
//		}
//		
//		return cols;
//	}	
//	
	
	@Override
	public void line(String[] _cols, int _lineNumber) {
		
		super.line(_cols, _lineNumber);
		
		if(valueTab != null)
		{
			try
			{
				String id = valueTab[0];
				String name = valueTab[1];
				String siteid = valueTab[2];
				String boardTypeCode = valueTab[3];
				String model = valueTab[4];
				
				
				Site aSite = siteService.findByObjectIdAndVersionId(siteid, versionId);
				StringBuffer message = new StringBuffer();
				boolean result = true;
				boolean isOk = true;
				if(miscTrafficService.findByObjectIdAndVersionId(id, versionId) == null)
				{
					if(aSite == null)
					{
						isOk = false;
						message.append(UcmdbI18nManager.getTextParam("ucmdb.exception.miscTraffic.site.not.found", siteid, id));
						addError("ucmdb.exception.miscTraffic.site.not.found", Category.MISSING_SITE, _lineNumber, siteid, id);
					}
					else
					{
						try
						{
							testMiscTraffic(id, name, aSite, versionId);
						}
						catch(UcmdbException e)
						{
							
							isOk = false;
							message.append(e.getMessage());
							addError("ucmdb.exception.miscTraffic.importerror", e.getCat(), _lineNumber, e.getMessage());
						}
					}
					result = isOk && test(id, name, message);
				}
				
				if(!result && isOk)
					addError("ucmdb.error.handler.miscTraffic.exist", Category.NE_AlREADY_EXIST, _lineNumber, id, name);
				
				if (result)
				{
					List<String> aMiscTraffic = new ArrayList<String>();
					aMiscTraffic.add(0, id);
					aMiscTraffic.add(1, name);
					aMiscTraffic.add(2, siteid);
					aMiscTraffic.add(3, boardTypeCode);
					aMiscTraffic.add(4, model);
					lineList.add(aMiscTraffic);
				}
			}
			catch(Exception e)
			{
				log.error(e);
			}
		}
		
	}
	
	@Override
	public void endDocument() {
		
		if(lineList.size() != 0)
		{
			for (int i = 0; i < lineList.size(); i++)
			{
				try
				{
					List<String> link = lineList.get(i);
					if(link != null)
					{
						MiscTraffic miscTraffic = miscTrafficService.findByObjectIdAndVersionId(link.get(0), versionId);
						if(miscTraffic == null)
						{
							try
							{
								Site site = siteService.findByObjectIdAndVersionId(link.get(2), versionId);
								BoardType type = boardTypeService.findByBoardTypeCode(link.get(3));
								
								InvMiscTraffic invMiscTraffic = new InvMiscTraffic();
								
								invMiscTraffic.setObjectId(link.get(0));
								invMiscTraffic.setName(link.get(1));
								
								String model = link.get(4);
								
								if(model == null || model.isEmpty() || model.equals("none"))
									invMiscTraffic.setModel(null);
								else
									invMiscTraffic.setModel(model);
								
								if (type != null)
									invMiscTraffic.setBoardTypeId(type.getBoardTypeId());
								
								if (site != null) {
									invMiscTraffic.setSiteId(site.getID_NPT());
									invMiscTraffic.setSiteName(site.getName());
									invMiscTraffic.setSiteObjectId(site.getObjectId());
								}
								
								invMiscTraffic.setVersionId(versionId);
								invMiscTraffic.setNetStatus(getDefaultManual(PointElementType.Misc_Traffic));
								
								miscTrafficService.saveMiscTraffic(invMiscTraffic, versionId, true);
//								String generatedId = "";
//								String objectName = "";
								
								
//								CreateNodeParameters createNodeParameters = new CreateNodeParameters();
//								MiscTraffic addedObject = addService.createMiscTraffic(link.get(0), link.get(1), link.get(2), link.get(3), link.get(4), createNodeParameters, versionId);
//								if(addedObject != null)
//								{
//									generatedId = addedObject.getID_NPT();
//									objectName = addedObject.getName();
//								}
//								
							}
							catch(NumberFormatException e)
							{
								addError("ucmdb.exception.miscTraffic.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
							}
							catch(UcmdbException e)
							{
								addError("ucmdb.exception.miscTraffic.importerror", e.getCat(), e.getMessage());
							}
						}
						else
						{
							if(miscTraffic != null)
							{
								Site site = null;
								if(link.get(2).equals(""))
								{
									if(miscTraffic.getSite() != null)
										site = siteService.findByIdAndVersionId(miscTraffic.getSite(), versionId);
								}
								else
								{
									site = siteService.findByObjectIdAndVersionId(link.get(2), versionId);
								}
																
								try
								{
									BoardType type = boardTypeService.findByBoardTypeCode(link.get(3));
									
									InvMiscTraffic invMiscTraffic = new InvMiscTraffic();
									
									invMiscTraffic.setId(miscTraffic.getID_NPT());
									invMiscTraffic.setObjectId(link.get(0));
									invMiscTraffic.setName((link.get(1).equals("")) ? miscTraffic.getName() : link.get(1));
									
									String model = link.get(4);
									
									invMiscTraffic.setModel(model);
									
									if (type != null)
										invMiscTraffic.setBoardTypeId(type.getBoardTypeId());
									
									if (site != null) {
										invMiscTraffic.setSiteId(site.getID_NPT());
										invMiscTraffic.setSiteName(site.getName());
										invMiscTraffic.setSiteObjectId(site.getObjectId());
									}
									
									invMiscTraffic.setNetStatus(getDefaultManual(PointElementType.Misc_Traffic));
									invMiscTraffic.setVersionId(versionId);
									
									miscTrafficService.saveMiscTraffic(invMiscTraffic, versionId, true);

//									if(editNetworkManager.editMisc(aMiscTraffic.getID_NPT(), data, true, versionId, getDefaultManual(PointElementType.Misc_Traffic), null))
//										modifiedNodes.add(miscTraffic.getID_NPT());
								}
								catch(UcmdbException e)
								{
									addError("ucmdb.exception.miscTraffic.importerror", e.getCat(), e.getMessage());								}
							}
						}
					}
				}
				catch(Exception e)
				{
					addError("ucmdb.exception.miscTraffic.importerror", Category.UNKNOUWN_TECHNOLOGY, e.getMessage());		
				}
			}
			
		}
		
		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}
	
	public void testMiscTraffic(String id, String name, Site aSite, String versionId) throws UcmdbException {
		
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.misc.missing.data", name);
		boolean added = true;
		if(name == null || name.trim().isEmpty() || id == null || id.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		if(miscTrafficService.countAnyMatching(QMiscTraffic.miscTraffic.versionId.eq(versionId)
				.and(QMiscTraffic.miscTraffic.name.eq(name).or(QMiscTraffic.miscTraffic.objectId.eq(id)))) > 0)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.misc.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}
		if(aSite == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage("", name, NeTypes.Misc_Traffic);
			cat = Category.MISSING_SITE;
			added = false;
		}
		else if(siteService.findByIdAndVersionId(aSite.getID_NPT(), versionId) == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.Misc_Traffic);
			cat = Category.MISSING_SITE;
			added = false;
		}
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.misc.traffic.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(id != null && id.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.misc.traffic.id.less.characters");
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
