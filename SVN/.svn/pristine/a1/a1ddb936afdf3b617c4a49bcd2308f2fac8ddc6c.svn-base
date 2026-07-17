package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.Operator;
import com.nettom.ace.ucmdb.domain.model.UserTypes.SpuType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.RncType;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QRnc;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QSpusForRnc;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Rnc;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Role3GController;
import com.nettom.ace.ucmdb.domain.model.network.threeg.SpusForRnc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRnc;
import com.nettom.ace.ucmdb.domain.service.OperatorService;
import com.nettom.ace.ucmdb.domain.service.RncService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.RncTypeService;
import com.nettom.ace.ucmdb.domain.service.network.threeg.SpusForRncService;

public class RncServerCsvHandler extends ServerCsvHandler {

	private static final Log log = LogFactory.getLog(RncServerCsvHandler.class);
	
	private SiteService siteService;
	private RncService rncService;
	private RncTypeService rncTypeService;
	private OperatorService operatorService;
	private SpusForRncService spusForRncService;
	
	public RncServerCsvHandler(Attribute[] attributes, String versionId, SiteService siteService, RncService rncService, 
									RncTypeService rncTypeService, OperatorService operatorService, SpusForRncService spusForRncService) {
		super(attributes, versionId);
		this.siteService = siteService;
		this.rncService = rncService;
		this.rncTypeService = rncTypeService;
		this.operatorService = operatorService;
		this.spusForRncService = spusForRncService;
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
				String ethMapping = valueTab[5];
				
				/*String rncElementId = valueTab[6];
				String maxNbNodeBs = valueTab[7];
				String maxNbCells = valueTab[8];
				String maxNbEr = valueTab[9];
				String maxNbSu = valueTab[10];
				String maxCsDL = valueTab[11];
				String maxPsDl = valueTab[12];
				String maxDl = valueTab[13];
				String maxCsUl = valueTab[14];
				String maxPsUl = valueTab[15];
				String maxUl = valueTab[16];
				String availableChannelDownLink = valueTab[17];
				String availableChannelUpLink = valueTab[18];
				String maxIubLicense = valueTab[19];
				String maxIubEs = valueTab[20];
				String maxIubMS = valueTab[21];
				String spu = valueTab[22];
				String slot = valueTab[23];
				String bhca = valueTab[24];
				String spuType = valueTab[25];*/
								
				StringBuffer message = new StringBuffer();
				
				boolean isOk = true;
				boolean result = true;
				
				if(id == null || name == null)
				{
					addError("ucmdb.exception.node.fillNameAndId.notfilled", Category.MANDATORY_FIELD_MISSING, _lineNumber);
					return;
				}
				
				Rnc rnc = rncService.findByObjectIdAndVersionId(id, versionId);

				if(rnc == null)
				{
					Site site = siteService.findByObjectIdAndVersionId(siteId, versionId);
					if(site == null)
					{
						isOk = false;
						addError("ucmdb.exception.bsc.site.invalid", Category.MISSING_SITE, _lineNumber);
					}
					else
					{
						try
						{
							testRnc(id, name, site, versionId);
						}
						catch(UcmdbException e)
						{
							isOk = false;
							addError("ucmdb.exception.bsc.importerror", e.getCat(), _lineNumber, e.getMessage());
							message.append(e.getMessage());
						}
					}
					result = isOk && test(id, name, message);
				}
				else if(rnc instanceof Role3GController)
				{
					addError("ucmdb.error.handler.rnc.role3g.exist", Category.DUPLICATE_NETWORK_ELEMENT, _lineNumber, rnc.getObjectId());
					return;
				}
				
				if(!result && isOk)
					addError("ucmdb.error.handler.bsc.exist", Category.NE_AlREADY_EXIST, _lineNumber, id, name);
				
				if (result) {
					 List<String> r = new ArrayList<>();
					 r.add(0, id);
					 r.add(1, name);
					 r.add(2, siteId);
					 r.add(3, typeName);
					 r.add(4, operator);
					 r.add(5, ethMapping);
					/* r.add(6, rncElementId);
					 r.add(7, maxNbNodeBs);
					 r.add(8, maxNbCells);
					 r.add(9, maxNbEr);
					 r.add(10, maxNbSu);
					 r.add(11, maxCsDL);
					 r.add(12, maxPsDl);
					 r.add(13, maxDl);
					 r.add(14, maxCsUl);
					 r.add(15, maxPsUl);
					 r.add(16, maxUl);
					 r.add(17, availableChannelDownLink);
					 r.add(18, availableChannelUpLink);
					 r.add(19, maxIubLicense);
					 r.add(20, maxIubEs);
					 r.add(21, maxIubMS);
					 r.add(22, spu);
					 r.add(23, slot);
					 r.add(24, bhca);
					 r.add(25, spuType);*/
					 lineList.add(r);
					 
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
			String message = "";
			for (int i = 0; i < lineList.size(); i++)
			{
				try
				{
					List<String> link = lineList.get(i);
					
					if(link != null)
					{
						Rnc rnc = rncService.findByObjectIdAndVersionId(link.get(0), versionId);
						
//						boolean fill = link.get("spusForRncs") == null;
						boolean fill = true;
						
						List<SpuType> spuTypes = new ArrayList<SpuType>();
						List<Double> bhcas = new ArrayList<Double>();
						List<String> slots = new ArrayList<String>();
						List<String> mains = new ArrayList<String>();	
						
//						if(fill)
//						{
						if(link.get(25) != null){
    						StringTokenizer strTokenSpuType = new StringTokenizer(link.get(25).toString(), "|");
    						while(strTokenSpuType.hasMoreTokens()){
    							spuTypes.add(SpuType.valueOf(strTokenSpuType.nextToken()));
    						}
						}
						
						if(link.get(24) != null){
							StringTokenizer strTokenBhca = new StringTokenizer(link.get(24).toString(), "|");
    						while(strTokenBhca.hasMoreTokens()){
    							bhcas.add(Double.parseDouble(strTokenBhca.nextToken()));
    						}
						}
						
						if(link.get(23) != null){
    						StringTokenizer strTokenSlot = new StringTokenizer(link.get(23).toString(), "|");
    						while(strTokenSlot.hasMoreTokens()){
    							slots.add(strTokenSlot.nextToken());
    						}
						}
						
						if(link.get(22) != null){
    						StringTokenizer strTokenMain = new StringTokenizer(link.get(22).toString(), "|");
    						while(strTokenMain.hasMoreTokens()){
    							mains.add(strTokenMain.nextToken());
    						}
						}
//						}
						
						if(rnc == null)
						{
							try
							{
								InvRnc invRnc = new InvRnc();
								invRnc.setObjectId(link.get(0));
								invRnc.setName(link.get(1));
								
                                Site site = siteService.findByObjectIdAndVersionId(link.get(2), versionId);
                                invRnc.setSiteId(site.getID_NPT());
 
                            	RncType type = rncTypeService.findByName(link.get(3));
                            	if (type != null) invRnc.setTypeId(type.getId());
                            	
                            	Operator operator = operatorService.findByName(link.get(4));
                            	if (operator != null) invRnc.setOperator(operator);
                            	
                            	invRnc.setEthVCMapping(VCMapping.valueOfVcMapping(link.get(5)));
                            	
                            	invRnc.setNetStatus(getDefaultManual(PointElementType.RNC));
								
                            	invRnc.setElementNodeId(link.get(6));
                            	
                            	invRnc.setMaxNbNodeb(Double.parseDouble(link.get(7)));
                            	invRnc.setMaxNbCells(Double.parseDouble(link.get(8)));
                            	invRnc.setMaxNbErlangs(Double.parseDouble(link.get(9)));
                            	invRnc.setMaxNbSimUser(Double.parseDouble(link.get(10)));
                            	invRnc.setMaxCsDLTrput(Double.parseDouble(link.get(11)));
                            	invRnc.setMaxPsDLTrput(Double.parseDouble(link.get(12)));
                            	invRnc.setMaxDLTrput(Double.parseDouble(link.get(13)));
                            	invRnc.setMaxCsULTrput(Double.parseDouble(link.get(14)));
                            	invRnc.setMaxPsULTrput(Double.parseDouble(link.get(15)));
                            	invRnc.setMaxULTrput(Double.parseDouble(link.get(16)));
                            	invRnc.setAvailableChanelEmentsDownLink(Double.parseDouble(link.get(17)));
                            	invRnc.setAvailableChanelEmentSupLink(Double.parseDouble(link.get(18)));
                            	invRnc.setMaxIubPerLicense(Double.parseDouble(link.get(19)));
                            	invRnc.setMaxIubTrputPerES(Double.parseDouble(link.get(20)));
                            	invRnc.setMaxIubTrputPerMS(Double.parseDouble(link.get(21)));
  
                            	rnc = rncService.saveRnc(invRnc, versionId, true);
                            	
//                            	if(fill)
                            	invRnc.setSpusForRncList(fillSpusForRncs(rnc, spuTypes, bhcas, slots, mains));
                            	invRnc.setId(rnc.getID_NPT());
//								else 
//									fillSpusForRncsAutoImporter(rncBean, (HashSet<SpusForRnc>) link.get("spusForRncs"));
                            	rncService.saveDimensioningRnc(invRnc, versionId);
							}
//							
							catch(UcmdbException e)
							{
								addError("ucmdb.exception.bsc.importerror", e.getCat(), e.getMessage());
							}
						}
						else
						{		
							try
							{
								InvRnc invRnc = new InvRnc();
								invRnc.setId(rnc.getID_NPT());
								invRnc.setObjectId(link.get(0));
								invRnc.setName(link.get(1));
								
                                Site site = siteService.findByObjectIdAndVersionId(link.get(2), versionId);
                                if (site != null) invRnc.setSiteId(site.getID_NPT());
 
                            	RncType type = rncTypeService.findByName(link.get(3));
                            	if (type != null) invRnc.setTypeId(type.getId());
                            	
                            	Operator operator = operatorService.findByName(link.get(4));
                            	if (operator != null) invRnc.setOperator(operator);
                            	
                            	invRnc.setEthVCMapping(VCMapping.valueOfVcMapping(link.get(5)));
                            	
                            	invRnc.setNetStatus(getDefaultManual(PointElementType.RNC));
                            	
                            	invRnc.setElementNodeId(link.get(6));
                            	
                            	invRnc.setMaxNbNodeb(Double.parseDouble(link.get(7)));
                            	invRnc.setMaxNbCells(Double.parseDouble(link.get(8)));
                            	invRnc.setMaxNbErlangs(Double.parseDouble(link.get(9)));
                            	invRnc.setMaxNbSimUser(Double.parseDouble(link.get(10)));
                            	invRnc.setMaxCsDLTrput(Double.parseDouble(link.get(11)));
                            	invRnc.setMaxPsDLTrput(Double.parseDouble(link.get(12)));
                            	invRnc.setMaxDLTrput(Double.parseDouble(link.get(13)));
                            	invRnc.setMaxCsULTrput(Double.parseDouble(link.get(14)));
                            	invRnc.setMaxPsULTrput(Double.parseDouble(link.get(15)));
                            	invRnc.setMaxULTrput(Double.parseDouble(link.get(16)));
                            	invRnc.setAvailableChanelEmentsDownLink(Double.parseDouble(link.get(17)));
                            	invRnc.setAvailableChanelEmentSupLink(Double.parseDouble(link.get(18)));
                            	invRnc.setMaxIubPerLicense(Double.parseDouble(link.get(19)));
                            	invRnc.setMaxIubTrputPerES(Double.parseDouble(link.get(20)));
                            	invRnc.setMaxIubTrputPerMS(Double.parseDouble(link.get(21)));

//                            	if(fill)
//    							{
								invRnc.setSpusForRncList(fillSpusForRncs(rnc, spuTypes, bhcas, slots, mains));
//    							}
//    							else
//    								temp.setSpusForRncs(spus);
                            	
                            	rncService.saveRnc(invRnc, versionId, true);
                            	rncService.saveDimensioningRnc(invRnc, versionId);
  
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
	
	public void testRnc(String id, String name, Site aSite, String versionId) throws UcmdbException {
		
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("exception.rnc.missing.data", name);
		boolean added = true;
		if(name == null || name.trim().isEmpty() || id == null || id.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		
		if(rncService.countAnyMatching(QRnc.rnc.versionId.eq(versionId).and(QRnc.rnc.name.eq(name).or(QRnc.rnc.objectId.eq(id)))) > 0)
		{
			message = UcmdbI18nManager.getText("exception.rnc.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}
		if(aSite == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage("", name, NeTypes.RNC);
			cat = Category.MISSING_SITE;
			added = false;
		}
		else if(siteService.findByIdAndVersionId(aSite.getID_NPT(), versionId) == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.RNC);
			cat = Category.MISSING_SITE;
			added = false;
		}
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("exception.rnc.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(id != null && id.length() > 100)
		{
			message = UcmdbI18nManager.getText("exception.rnc.id.less.characters");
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


	protected Set<SpusForRnc> fillSpusForRncs(Rnc rncBean, List<SpuType> spus, List<Double> bhcas, List<String> slots, List<String> mains) {
		Set<SpusForRnc> spusForRnc = new HashSet<SpusForRnc>();
		for(int i = 0 ; i < spus.size(); i++){
			try{
    			SpusForRnc spu = containSpuForRncOnSlot(rncBean, slots.get(i));
    			if(spu == null)
    				spu = new SpusForRnc();
    			spu.setSpuType(spus.get(i));
    			spu.setBhca(bhcas.get(i));
    			spu.setSlot(slots.get(i));
    			spu.setMainSpu(mains.get(i));
    			spu.setRnc(rncBean.getID_NPT());
    			spu.setVersionId(rncBean.getVersionId());
    			spusForRnc.add(spu);
			}catch (Exception e){
//				buffer.append(I18nManager.getText("exception.rnc.manual.spuForRnc"));
//				ErrorHandler.getInstance().addImportError(I18nManager.getText("exception.rnc.manual.spuForRnc") , NeTypes.RNC,Category.INVALID_FORMAT);
				continue;
			}
		}
//		rncBean.setSpusForRncs(spusForRnc);
		return spusForRnc;
		
	}
	
	protected SpusForRnc containSpuForRncOnSlot(Rnc rncBean, String slot){
		return spusForRncService.findByRncAndSlot(rncBean.getID_NPT(), slot);
//		for(SpusForRnc spuForRnc : rncBean.getSpusForRncs()){
//			if(spuForRnc.getSlot().equals(slot))
//				return spuForRnc;
//		}
//		return null;
	}

}
