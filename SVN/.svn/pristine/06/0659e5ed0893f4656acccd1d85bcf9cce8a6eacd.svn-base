package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.Operator;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.BscType;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bsc;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QBsc;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Role2GController;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBsc;
import com.nettom.ace.ucmdb.domain.service.BscService;
import com.nettom.ace.ucmdb.domain.service.OperatorService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.BscTypeService;

public class BscServerCsvHandler extends ServerCsvHandler {

	private static final Log log = LogFactory.getLog(BscServerCsvHandler.class);

	private SiteService siteService;
	private BscService bscService;
	private BscTypeService bscTypeService;
	private OperatorService operatorService;
	
	public BscServerCsvHandler(Attribute[] attribute, String versionId, SiteService siteService, BscService bscService, BscTypeService bscTypeService, OperatorService operatorService) {
		super(attribute, versionId);
		this.siteService = siteService;
		this.bscService = bscService;
		this.bscTypeService = bscTypeService;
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
				String typeName = valueTab[3];
				String operator = valueTab[4];
				
				String maxCells = valueTab[5];
				String maxErlangs = valueTab[6];
				String maxTRXs = valueTab[7];
				String maxPcu = valueTab[8];
				String maxBTSs = valueTab[9];
				String maxLapd = valueTab[10];
				String maxE1Int = valueTab[11];
				String maxStmInt = valueTab[12];
				String maxEthInt = valueTab[13];
				String maxPsUsers = valueTab[14];
				String maxCsUsers = valueTab[15];
				String maxDownLinkTrhoughput = valueTab[16];
				String maxAbisPorts = valueTab[17];
				String maxAterPorts = valueTab[18];
				String maxGbPorts = valueTab[19];
				String maxUpLinkTrhoughput = valueTab[20];
				
				Site site = siteService.findByObjectIdAndVersionId(siteId, versionId);
				
				StringBuffer message = new StringBuffer();
				boolean isOk = true;
				boolean result = true;
				if(id == null || name == null)
				{
					addError("ucmdb.exception.node.fillNameAndId.notfilled", Category.MANDATORY_FIELD_MISSING, _lineNumber);
					return;
				}
				
				Bsc bsc = bscService.findByObjectIdAndVersionId(id, versionId);
				if(bsc == null)
				{
					if(site == null)
					{
						isOk = false;
						addError("ucmdb.exception.bsc.site.invalid", Category.MISSING_SITE, _lineNumber);
					}
					else
					{
						try
						{
							testBsc(id, name, site, versionId);
							isOk = true;
						}
						catch(UcmdbException e)
						{
							
							isOk = false;
							message.append(e.getMessage());
							addError("ucmdb.exception.bsc.importerror", e.getCat(), _lineNumber, e.getMessage());
						}
					}
					
					result = isOk && test(id, name, message);
				}
				else if(bsc instanceof Role2GController)
				{
					addError("ucmdb.error.handler.bsc.role2g.exist", Category.DUPLICATE_NETWORK_ELEMENT, _lineNumber, bsc.getObjectId());
					return;
				}
				
				if(!result && isOk)
					addError("ucmdb.error.handler.bsc.exist", Category.NE_AlREADY_EXIST, _lineNumber, id, name);
					
				if (result) {
					List<String> b = new ArrayList<String>();
					b.add(0, id);
					b.add(1, name);
					b.add(2, siteId);
					b.add(3, typeName);
					b.add(4, operator);
					b.add(5, maxCells);
					b.add(6, maxErlangs);
					b.add(7, maxTRXs);
					b.add(8, maxPcu);
					b.add(9, maxBTSs);
					b.add(10, maxLapd);
					b.add(11, maxE1Int);
					b.add(12, maxStmInt);
					b.add(13, maxEthInt);
					b.add(14, maxPsUsers);
					b.add(15, maxCsUsers);
					b.add(16, maxDownLinkTrhoughput);
					b.add(17, maxAbisPorts);
					b.add(18, maxAterPorts);
					b.add(19, maxGbPorts);
					b.add(20, maxUpLinkTrhoughput);
					lineList.add(b);
				}
				
			} catch(Exception e)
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
						Bsc bsc = bscService.findByObjectIdAndVersionId(link.get(0), versionId);
						if(bsc == null)
						{
                            try
                            {
                            	InvBsc invBsc = new InvBsc();
                            	invBsc.setObjectId(link.get(0));
                            	invBsc.setName(link.get(1));
                            	 	
                                Site site = siteService.findByObjectIdAndVersionId(link.get(2), versionId);
                                invBsc.setSiteId(site.getID_NPT());
 
                            	BscType type = bscTypeService.findByName(link.get(3));
                            	if (type != null) invBsc.setTypeId(type.getId());
                            	
                            	Operator operator = operatorService.findByName(link.get(4));
                            	if (operator != null) invBsc.setOperator(operator);
                            	
                            	invBsc.setNetStatus(getDefaultManual(PointElementType.BSC));
                            	
                            	bsc = bscService.saveBsc(invBsc, versionId);		
                            	invBsc.setId(bsc.getID_NPT());
                            	
                            	invBsc.setMaxNbCells(Double.parseDouble(link.get(5)));
                            	invBsc.setMaxNbErlangs(Double.parseDouble(link.get(6)));
                            	invBsc.setMaxNbTrxs(Double.parseDouble(link.get(7)));
                            	invBsc.setMaxNbPcuCards(Double.parseDouble(link.get(8)));
                            	invBsc.setMaxNbBts(Double.parseDouble(link.get(9)));
                            	invBsc.setMaxNbLapbdChannels(Double.parseDouble(link.get(10)));
                            	invBsc.setMaxNbE1(Double.parseDouble(link.get(11)));
                            	invBsc.setMaxNbStm(Double.parseDouble(link.get(12)));
                            	invBsc.setMaxNbEth(Double.parseDouble(link.get(13)));
                            	invBsc.setMaxNbPsSubscribers(Double.parseDouble(link.get(14)));
                            	invBsc.setMaxNbcsSubscribers(Double.parseDouble(link.get(15)));
                            	invBsc.setMaxTrPut(Double.parseDouble(link.get(16)));
                            	invBsc.setMaxNbAbisPorts(Double.parseDouble(link.get(17)));
                            	invBsc.setMaxNbAterCsPorts(Double.parseDouble(link.get(18)));
                            	invBsc.setMaxNbAterPsgbPorts(Double.parseDouble(link.get(19)));
                            	invBsc.setMaxUpLinkThroughPut(Double.parseDouble(link.get(20)));
                            	
                            	bscService.saveDimensioningBsc(invBsc, versionId);
                            }
		                    catch(UcmdbException e)
		                    {
		                    	addError("ucmdb.exception.bsc.importerror", e.getCat(), e.getMessage());
		    				}
						}
						else
						{
							try
                            {	
								InvBsc invBsc = new InvBsc();
								invBsc.setId(bsc.getID_NPT());
								
                            	invBsc.setObjectId(link.get(0));
                            	invBsc.setName(link.get(1));
                            	
                            	Site site = siteService.findByObjectIdAndVersionId(link.get(2), versionId);
                            	if (site != null) invBsc.setSiteId(site.getID_NPT());	
                            	
                            	BscType type = bscTypeService.findByName(link.get(3));
                            	if (type != null) invBsc.setTypeId(type.getId());
                            	
                            	Operator operator = operatorService.findByName(link.get(4));
                            	if (operator != null) invBsc.setOperator(operator);
                            	
                            	invBsc.setNetStatus(getDefaultManual(PointElementType.BSC));

                            	bscService.saveBsc(invBsc, versionId);		
								modifiedNodes.add(bsc.getID_NPT());
								
								invBsc.setMaxNbCells(Double.parseDouble(link.get(5)));
                            	invBsc.setMaxNbErlangs(Double.parseDouble(link.get(6)));
                            	invBsc.setMaxNbTrxs(Double.parseDouble(link.get(7)));
                            	invBsc.setMaxNbPcuCards(Double.parseDouble(link.get(8)));
                            	invBsc.setMaxNbBts(Double.parseDouble(link.get(9)));
                            	invBsc.setMaxNbLapbdChannels(Double.parseDouble(link.get(10)));
                            	invBsc.setMaxNbE1(Double.parseDouble(link.get(11)));
                            	invBsc.setMaxNbStm(Double.parseDouble(link.get(12)));
                            	invBsc.setMaxNbEth(Double.parseDouble(link.get(13)));
                            	invBsc.setMaxNbPsSubscribers(Double.parseDouble(link.get(14)));
                            	invBsc.setMaxNbcsSubscribers(Double.parseDouble(link.get(15)));
                            	invBsc.setMaxTrPut(Double.parseDouble(link.get(16)));
                            	invBsc.setMaxNbAbisPorts(Double.parseDouble(link.get(17)));
                            	invBsc.setMaxNbAterCsPorts(Double.parseDouble(link.get(18)));
                            	invBsc.setMaxNbAterPsgbPorts(Double.parseDouble(link.get(19)));
                            	invBsc.setMaxUpLinkThroughPut(Double.parseDouble(link.get(20)));
                            	
                            	bscService.saveDimensioningBsc(invBsc, versionId);
								
								
                            }
                            catch(UcmdbException e)
                            {                            	
            					addError("ucmdb.exception.bsc.importerror", e.getCat(), e.getMessage());
            				}
				
						}
					}
				}
				catch(Exception e)
				{
					addError("ucmdb.exception.bsc.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
				}
			}
			
			try
            {
                redimension();
            }
			catch(UcmdbException e)
			{
				addError("ucmdb.exception.unexpectedError.redimension", Category.UNEXPECTED_ERROR_INREDIMENSION);
			}
			catch(Exception e)
			{
				addError("ucmdb.exception.adm.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
			}
		}
		
		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}
	
	public void testBsc(String id, String name, Site aSite, String versionId) throws UcmdbException {
		
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.bsc.missing.data", name);
		boolean added = true;
		if(name == null || name.trim().isEmpty() || id == null || id.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		if(bscService.countAnyMatching(QBsc.bsc.versionId.eq(versionId).and(QBsc.bsc.name.eq(name).or(QBsc.bsc.objectId.eq(id)))) > 0)
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.bsc.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}
		if(aSite == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage("", name, NeTypes.BSC);
			cat = Category.MISSING_SITE;
			added = false;
		}
		else if(siteService.findByIdAndVersionId(aSite.getID_NPT(), versionId) == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.BSC);
			cat = Category.MISSING_SITE;
			added = false;
		}
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.bsc.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(id != null && id.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.bsc.id.less.characters");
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
