package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.Operator;
import com.nettom.ace.ucmdb.domain.model.UserTypes.ElementState;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.ENodeBType;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.fourg.ENodeB;
import com.nettom.ace.ucmdb.domain.model.network.fourg.MME;
import com.nettom.ace.ucmdb.domain.model.network.fourg.QENodeB;
import com.nettom.ace.ucmdb.domain.model.network.fourg.Role4G;
import com.nettom.ace.ucmdb.domain.model.network.fourg.SGW;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bts;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QBts;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Role2G;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvENodeB;
import com.nettom.ace.ucmdb.domain.service.ENodeBService;
import com.nettom.ace.ucmdb.domain.service.OperatorService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.ENodeBTypeService;
import com.nettom.ace.ucmdb.domain.utils.FieldValidator;

public class ENodeBServerCsvHandler extends ServerCsvHandler {
	
	private SiteService siteService;
	private ENodeBService eNodeBService;
	private ENodeBTypeService eNodeBTypeService;
	private OperatorService operatorService;
		
	public ENodeBServerCsvHandler(Attribute[] attribute, String versionId, SiteService siteService, ENodeBService eNodeBService, ENodeBTypeService eNodeBTypeService,
				OperatorService operatorService) {
		super(attribute, versionId);
		this.siteService = siteService;
		this.eNodeBService = eNodeBService;
		this.eNodeBTypeService = eNodeBTypeService;
		this.operatorService = operatorService;
	}
		
	@Override
	public void line(String[] _cols, int _lineNumber) {
		
		super.line(_cols, _lineNumber);
		
		if(valueTab != null)
		{
			try
			{
				String id = valueTab[0];
				String name = valueTab[1];
				String siteId = valueTab[2];
				String type = valueTab[3];
				String operator = valueTab[4];
				String parentMME = valueTab[5];
				String parentSGW = valueTab[6];
				
				String maxCells = valueTab[7];
				String maxPorts = valueTab[8];
				String maxUsers = valueTab[9];
				String uplinkPeak = valueTab[10];
				String downlinkPeak = valueTab[11];
				String maxPower = valueTab[12];
				
				boolean result = true;
				try
				{
					StringBuffer message = new StringBuffer();
					
					if(id == null || name == null)
					{
						addError("ucmdb.exception.node.fillNameAndId.notfilled", Category.MANDATORY_FIELD_MISSING, _lineNumber);
						return;
					}
					
					Site asite = siteService.findSiteByObjectId(siteId, versionId);
					
					if(asite == null)
					{
						addError("ucmdb.exception.enodeb.site.not.found", Category.MISSING_SITE, _lineNumber, siteId, id + " , " + name);
						return;
					}
					else
					{
						if(asite.getElementState() != ElementState.NONE)
						{
							addError("ucmdb.exception.site.siteState", Category.UNKNOWN_CATEGORY, _lineNumber, asite.getObjectId());
							return;
						}
					}
					boolean isOk = true;
					
					ENodeB enodeb = eNodeBService.findByObjectIdAndVersionId(id, versionId);
					
					if(enodeb == null)
					{
						try
						{
							testENodeB(id, name, asite, versionId);
						}
						catch(UcmdbException e)
						{
							
							isOk = false;
							addError("ucmdb.exception.enodeb.importerror", e.getCat(), _lineNumber, e.getMessage());
							
						}
						result = isOk && test(id, name, message);
					}
					else if(enodeb instanceof Role4G)
					{
						addError("ucmdb.error.handler.enodeB.role4g.exist", Category.DUPLICATE_NETWORK_ELEMENT, _lineNumber, enodeb.getObjectId());
						return;
					}
					
					if(!result && isOk) 
						addError("ucmdb.error.handler.enodeb.exist", Category.NE_AlREADY_EXIST, _lineNumber, id, name);
				
					if(result)
					{
						List<String> eb = new ArrayList<>();
						eb.add(0, id);
						eb.add(1, name);
						eb.add(2, siteId);
						eb.add(3, type);
						eb.add(4, operator);
						eb.add(5, parentMME);
						eb.add(6, parentSGW);
						eb.add(7, maxCells);
						eb.add(8, maxPorts);
						eb.add(9, maxUsers);
						eb.add(10, uplinkPeak);
						eb.add(11, downlinkPeak);
						eb.add(12, maxPower);
						
						lineList.add(eb);
					}
				}
				catch(Exception e)
				{
					addError("ucmdb.exception.enodeb.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
				}
			}
			catch(Exception e)
			{
				addError("ucmdb.exception.enodeb.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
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
					List<String> link = lineList.get(0);
					
					if(link != null)
					{
						ENodeB enodeb = eNodeBService.findByObjectIdAndVersionId(link.get(0), versionId);
						
						if(enodeb == null) {
	                        try
                            {
	                        	InvENodeB invENodeB = new InvENodeB();	
	                        	invENodeB.setObjectId(link.get(0));
	                        	invENodeB.setName(link.get(1));
	                        	invENodeB.setNetStatus(getDefaultManual(PointElementType.eNodeB));
	                        	
	                        	Site site = siteService.findByObjectIdAndVersionId(link.get(2), versionId);
	                        	if (site != null) invENodeB.setSiteId(site.getID_NPT());
	                        	
	                        	ENodeBType type = eNodeBTypeService.findByName(link.get(3));
	                        	if (type != null) invENodeB.setType(type);
	                        	
	                        	if(type == null || !type.getTddSupported())
								{
									invENodeB.setTddSupported(false);
								}
								if(type == null || !type.getUplink64QAMSupported())
								{
									invENodeB.setUplink64QAMSupported(false);
								}
								if(type == null || !type.getIcicSupported())
								{
									invENodeB.setIcicSupported(false);
								}
	                        	
	                        	Operator operator = operatorService.findByName(link.get(4));
	                        	if (operator != null) invENodeB.setOperator(operator);
	                        	
	                        	enodeb = eNodeBService.saveENodeB(invENodeB, versionId, true);
	                        	
	                        	invENodeB.setId(enodeb.getID_NPT());
	                        
	                        	invENodeB.setMaxNbOfCells(Long.parseLong(link.get(7)));
	                        	invENodeB.setMaxNbOutgoingsPorts(Long.parseLong(link.get(8)));
	                        	invENodeB.setMaxNbUsersSupported(Long.parseLong(link.get(9)));
	                        	invENodeB.setUplinkPeakThroughput(Float.parseFloat(link.get(10)));
	                        	invENodeB.setDownlinkPeakThroughput(Float.parseFloat(link.get(11)));
	    						invENodeB.setMaxPowerInDownlink(Float.parseFloat(link.get(12)));
	                        	
	    						eNodeBService.saveDimensioningENodeB(invENodeB, versionId);
	    						
	                        	String message = verifyENodeBDimensionInput(enodeb);
	    						if (!message.isEmpty()) {
	    							addError("ucmdb.exception.enodeb.importerror", Category.UNKNOWN_CATEGORY, message);
	    						}
	                        
                            }
                            catch(UcmdbException e)
                            {
                            	addError("ucmdb.exception.enodeb.importerror", e.getCat(), e.getMessage());
            				}}
                        else
						{                        								
                        	try
							{
                        		String message = verifyENodeBDimensionInput(enodeb);
                        		if (!message.isEmpty()) {
	    							addError("ucmdb.exception.enodeb.importerror", Category.UNKNOWN_CATEGORY, message);
	    						}
                        		
								if(enodeb.getNetStatus() == null)
									enodeb.getNptView().setNetStatus(getDefaultManual(PointElementType.eNodeB));
								
								InvENodeB invENodeB = new InvENodeB();	
								invENodeB.setId(enodeb.getID_NPT());
	                        	invENodeB.setObjectId(link.get(0));
	                        	invENodeB.setName(link.get(1));
	                        	invENodeB.setNetStatus(enodeb.getNetStatus());
	                        	
	                        	Site site = siteService.findByObjectIdAndVersionId(link.get(2), versionId);
	                        	if (site != null) invENodeB.setSiteId(site.getID_NPT());
	                        	
	                        	ENodeBType type = eNodeBTypeService.findByName(link.get(3));
	                        	if (type != null) invENodeB.setType(type);
	                        	
								if(type == null || !type.getTddSupported())
								{
									invENodeB.setTddSupported(false);
								}
								if(type == null || !type.getUplink64QAMSupported())
								{
									invENodeB.setUplink64QAMSupported(false);
								}
								if(type == null || !type.getIcicSupported())
								{
									invENodeB.setIcicSupported(false);
								}
	                        	
	                        	Operator operator = operatorService.findByName(link.get(4));
	                        	if (operator != null) invENodeB.setOperator(operator);
	                        	
	                        	enodeb = eNodeBService.saveENodeB(invENodeB, versionId, true);
	                        	
	                        	invENodeB.setMaxNbOfCells(Long.parseLong(link.get(7)));
	                        	invENodeB.setMaxNbOutgoingsPorts(Long.parseLong(link.get(8)));
	                        	invENodeB.setMaxNbUsersSupported(Long.parseLong(link.get(9)));
	                        	invENodeB.setUplinkPeakThroughput(Float.parseFloat(link.get(10)));
	                        	invENodeB.setDownlinkPeakThroughput(Float.parseFloat(link.get(11)));
	    						invENodeB.setMaxPowerInDownlink(Float.parseFloat(link.get(12)));
	                        	
	    						eNodeBService.saveDimensioningENodeB(invENodeB, versionId);
	    						
							}
                            catch(UcmdbException e)
                            {
                            	addError("ucmdb.exception.enodeb.importerror", e.getCat(), e.getMessage());
            				}
						}
					}
				}
				catch(Exception e)
				{
					addError("ucmdb.exception.enodeb.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
				}
			}
		}
		
		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}
	
	protected static String verifyENodeBDimensionInput(ENodeB enodebbean){
		String errormessage = "";
		String VALIDATED = "validated";
		String validation = "";
		String error = "";		
		
		if(enodebbean.getMaxnbofcells() != null && enodebbean.getMaxnbofcells().toString().length() > 0)
		{
			validation = FieldValidator.checkIntegerValue(enodebbean.getMaxnbofcells().toString());
			if(!VALIDATED.equals(validation))
			{
				error = UcmdbI18nManager.getTextParam("ucmdb.exception.BtsConfiguration.MaxnumCells",enodebbean.getName(),validation) + "\n";
				errormessage += error;
//				ErrorHandler.getInstance().addImportError(error, NeTypes.ENODEB, Category.WRONG_DIMENSION_VALUE);
				enodebbean.setMaxnbofcells(null);
			}
		}
		
		if(enodebbean.getMaxnbofusersSupp() != null && enodebbean.getMaxnbofusersSupp().toString().length() > 0)
		{
			validation = FieldValidator.checkIntegerValue(enodebbean.getMaxnbofusersSupp().toString());
			if(!VALIDATED.equals(validation))
			{
				error = UcmdbI18nManager.getTextParam("ucmdb.exception.EnodeBConfiguration.MaxnbofusersSupp",enodebbean.getName(),validation) + "\n";
				errormessage += error;
//				ErrorHandler.getInstance().addImportError(error, NeTypes.ENODEB, Category.WRONG_DIMENSION_VALUE);
				enodebbean.setMaxnbofusersSupp(null);
			}
		}
		
		if(enodebbean.getMaxnbOutgoingsPorts() != null && enodebbean.getMaxnbOutgoingsPorts().toString().length() > 0)
		{
			validation = FieldValidator.checkIntegerValue(enodebbean.getMaxnbOutgoingsPorts().toString());
			if(!VALIDATED.equals(validation))
			{
				error = UcmdbI18nManager.getTextParam("ucmdb.exception.EnodeBConfiguration.MaxnbOutgoingsPorts",enodebbean.getName(),validation) + "\n";
				errormessage += error;
//				ErrorHandler.getInstance().addImportError(error, NeTypes.ENODEB, Category.WRONG_DIMENSION_VALUE);
				enodebbean.setMaxnbOutgoingsPorts(null);
			}
		}
		
		if(enodebbean.getUplinkPeakThroughput() != null && enodebbean.getUplinkPeakThroughput().toString().length() > 0)
		{
			validation = FieldValidator.checkRealValue(enodebbean.getUplinkPeakThroughput().toString());
			if(!VALIDATED.equals(validation))
			{
				error = UcmdbI18nManager.getTextParam("ucmdb.exception.EnodeBConfiguration.UplinkPeakThroughput",enodebbean.getName(),validation) + "\n";
				errormessage += error;
//				ErrorHandler.getInstance().addImportError(error, NeTypes.ENODEB, Category.WRONG_DIMENSION_VALUE);
				enodebbean.setUplinkPeakThroughput(null);
			}
		}
		
		if(enodebbean.getDownlinkPeakThroughput() != null && enodebbean.getDownlinkPeakThroughput().toString().length() > 0)
		{
			validation = FieldValidator.checkRealValue(enodebbean.getDownlinkPeakThroughput().toString());
			if(!VALIDATED.equals(validation))
			{
				error = UcmdbI18nManager.getTextParam("ucmdb.exception.EnodeBConfiguration.DownlinkPeakThroughput",enodebbean.getName(),validation) + "\n";
				errormessage += error;
//				ErrorHandler.getInstance().addImportError(error, NeTypes.ENODEB, Category.WRONG_DIMENSION_VALUE);
				enodebbean.setDownlinkPeakThroughput(null);
			}
		}
		
		return errormessage;
	}
	
	
	public void testENodeB(String id, String name, Site aSite, String versionId) throws UcmdbException {
		
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.enodeB.missing.data", name);
		boolean added = true;
		if(name == null || name.trim().isEmpty() || id == null || id.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		if(eNodeBService.countAnyMatching(QENodeB.eNodeB.versionId.eq(versionId).and(QENodeB.eNodeB.name.eq(name).or(QENodeB.eNodeB.objectId.eq(id)))) > 0)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.enodeB.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}
		if(aSite == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage("", name, NeTypes.ENODEB);
			cat = Category.MISSING_SITE;
			added = false;
		}
		else if(siteService.findByIdAndVersionId(aSite.getID_NPT(), versionId) == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.ENODEB);
			cat = Category.MISSING_SITE;
			added = false;
		}
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.enodeB.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(id != null && id.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.enodeB.id.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(!added)
		{
			UcmdbException e = new UcmdbException(message  + ": " + name + "/ " + id);
			e.setCat(cat);
			throw e;
		}
		
	}
	
}
