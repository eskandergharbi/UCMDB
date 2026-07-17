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
import com.nettom.ace.ucmdb.domain.model.catalog.MscType;
import com.nettom.ace.ucmdb.domain.model.network.Msc;
import com.nettom.ace.ucmdb.domain.model.network.QMsc;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMsc;
import com.nettom.ace.ucmdb.domain.service.MscService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.MscTypeService;

public class MscServerCsvHandler extends ServerCsvHandler {
	private static final Log log = LogFactory.getLog(MscServerCsvHandler.class);
	List<InvMsc> mscList;
	
//	protected Map<String, Msc> mscBeanByObjectIdMap;
	private SiteService siteService;
	private MscService mscService;
	private MscTypeService mscTypeService;
	
	public MscServerCsvHandler(Attribute[] attribute, String versionId, SiteService siteService, MscService mscService, MscTypeService mscTypeService) {
		super(attribute, versionId);
		this.siteService = siteService;
		this.mscService = mscService;
		this.mscTypeService = mscTypeService;
		
		this.mscList = new ArrayList<InvMsc>();
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {
		
		super.line(_cols, _lineNumber);
		
		if(valueTab != null)
		{
			try
			{
				boolean result = true;
				try
				{
		
					String id = valueTab[0];                          
					String name = valueTab[1];                       
					String siteId = valueTab[2];                    
					String typeName = valueTab[3];                   

					String poolString = valueTab[4];                  

					String maxErlang = valueTab[5];                  
					String maxSubscribers = valueTab[6];              
					String maxBsc = valueTab[7];                    
					String maxRnc = valueTab[8];                      
					String pagingCapacity = valueTab[9];             
					String bhca = valueTab[10];                       

					String max2GErlang = valueTab[11];               
					String max2GCell = valueTab[12];                  
					String max2GCsSub = valueTab[13];                
					String maxBcch = valueTab[14];                    
					String maxTrx = valueTab[15];                     
					String max2GErlangLocation = valueTab[16];      
					String max2GCellLocation = valueTab[17];         
					String max2GCsSubLocation = valueTab[18];        
					String maxBcchLocation = valueTab[19];           
					String max2GTrxLocation = valueTab[20];           

					String max3GErlang = valueTab[21];                
					String max3GCell = valueTab[22];                 
					String max3GCsSub = valueTab[23];                 
					String max3GErlangLocation = valueTab[24];        
					String max3GCellLocation = valueTab[25];          
					String max3GCsSubLocation = valueTab[26];        

					Site aSite = siteService.findByObjectIdAndVersionId(siteId, versionId);
					
					StringBuffer message = new StringBuffer();
					boolean isOk = true;
					
					if(id == null || name == null)
					{
						addError("ucmdb.exception.node.fillNameAndId.notfilled", Category.MISSING_FIELDS, _lineNumber);
						return;
					}
					
					Msc msc = mscService.findByObjectIdAndVersionId(id, versionId);
					if(msc == null)
					{
						if(aSite == null)
						{
							isOk = false;
							addError("ucmdb.exception.msc.site.not.found", Category.MISSING_SITE, _lineNumber, siteId, id);
						}
						else
						{
							try
							{
								testMsc(id, name, aSite, versionId);
							}
							catch(UcmdbException e)
							{
								isOk = false;
								message.append(e.getMessage());
								addError("ucmdb.exception.msc.importerror", e.getCat(), _lineNumber, e.getMessage());
								
							}
						}
						result = isOk && test(id, name, message);
					}
					
					if(!result && isOk)
						addError("ucmdb.error.handler.msc.exist", Category.NE_AlREADY_EXIST, _lineNumber, id, name);
				
					if (result) {
						InvMsc invMsc = new InvMsc();
						if (aSite != null) invMsc.setSiteId(aSite.getID_NPT());
					
						MscType type = mscTypeService.findByName(typeName);
						if (type != null) invMsc.setType(type);
						
						if (msc != null) invMsc.setId(msc.getID_NPT());

						invMsc.setObjectId(id);
						invMsc.setName(name);
						invMsc.setMscPool(Boolean.parseBoolean(poolString));
						
						invMsc.setMaxNbErlangs(Double.parseDouble(maxErlang));
						invMsc.setMaxNbCsSubscribers(Double.parseDouble(maxSubscribers));
						invMsc.setMaxBscs(Integer.parseInt(maxBsc));
						invMsc.setMaxRncs(Integer.parseInt(maxRnc));
						invMsc.setMaxPagingCap(Integer.parseInt(pagingCapacity));
						invMsc.setMscBhca(Integer.parseInt(bhca));
						
						invMsc.setMax2GNbErlangs(Double.parseDouble(max2GErlang));
						invMsc.setMaxNb2GCells(Double.parseDouble(max2GCell));
						invMsc.setMaxNb2GCsSubscribers(Double.parseDouble(max2GCsSub));
						invMsc.setMaxNbBcchSdcch(Double.parseDouble(maxBcch));
						invMsc.setMaxNbTrxs(Double.parseDouble(maxTrx));
						invMsc.setMaxNbErlangs4each2GLA(Double.parseDouble(max2GErlangLocation));
						invMsc.setMaxNb2GCells4eachLA(Double.parseDouble(max2GCellLocation));
						invMsc.setMaxNbCsSubscribers4each2GLA(Double.parseDouble(max2GCsSubLocation));
						invMsc.setMaxNbBcchSdcch4eachLA(Double.parseDouble(maxBcchLocation));
						invMsc.setMaxNbTrx4eachLA(Double.parseDouble(max2GTrxLocation));
						
						invMsc.setMax3GNbErlangs(Double.parseDouble(max3GErlang));
						invMsc.setMaxNb3GCells(Double.parseDouble(max3GCell));
						invMsc.setMaxNb3GCsSubscribers(Double.parseDouble(max3GCsSub));
						invMsc.setMaxNbErlangs4each3GLA(Double.parseDouble(max3GErlangLocation));
						invMsc.setMaxNb3GCells4eachLA(Double.parseDouble(max3GCellLocation));
						invMsc.setMaxNbCsSubscribers4each3GLA(Double.parseDouble(max3GCsSubLocation));
					
						invMsc.setNetStatus(getDefaultManual(PointElementType.MSC));
						
						mscList.add(invMsc);
					}
				}
				catch(Exception e)
				{
					log.error(e);
					addError("ucmdb.exception.msc.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
				}
			}
			catch(Exception e)
			{
				addError("ucmdb.exception.msc.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
				log.error(e);
			}
		}
	}
	
	@Override
	public void endDocument() {
		
		if(mscList.size() != 0)
		{
			for (InvMsc invMsc : mscList)
			{
				try
				{
					if	(invMsc.getId() == null)
					{
						try
                        {
							Msc msc = mscService.saveMsc(invMsc, versionId, true);
							invMsc.setId(msc.getID_NPT());
							mscService.saveDimensioningMsc(invMsc, versionId);
							mscService.saveNetworkingMsc(invMsc, versionId);
                        }
                        catch(UcmdbException e)
                        {
                        	addError("ucmdb.exception.msc.importerror", e.getCat(), e.getMessage());
        				}
					}
					else
					{
//						TrafficDimensionResult trafficDimensionResult=null;
						try
						{
							mscService.saveMsc(invMsc, versionId, true);
							mscService.saveDimensioningMsc(invMsc, versionId);
							mscService.saveNetworkingMsc(invMsc, versionId);
							result.addNode(invMsc);
						}
						catch (UcmdbException e) {
							addError("ucmdb.exception.msc.importerror", e.getCat(), e.getMessage());
						}
						
//						result.addTraffic(trafficDimensionResult);
					}
				}
				catch(Exception e)
				{
					addError("ucmdb.exception.msc.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
				}
			}
			
			try
			{
				trafficManager.processAfterDimension(result, versionId);
			}
			catch(Exception e)
			{
				addError("ucmdb.exception.unexpectedError.redimension", Category.UNEXPECTED_ERROR_INREDIMENSION);
			}
		}
		
		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}
	
	
	public void testMsc(String id, String name, Site aSite, String versionId) throws UcmdbException {
		
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.msc.missing.data", name);
		boolean added = true;
		if(name == null || name.trim().isEmpty() || id == null || id.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		if(mscService.countAnyMatching(QMsc.msc.versionId.eq(versionId).and(QMsc.msc.name.eq(name).or(QMsc.msc.objectId.eq(id)))) > 0)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.msc.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}
		if(aSite == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage("", name, NeTypes.MSC);
			cat = Category.MISSING_SITE;
			added = false;
		}
		else if(siteService.findByIdAndVersionId(aSite.getID_NPT(), versionId) == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.MSC);
			cat = Category.MISSING_SITE;
			added = false;
		}
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.msc.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(id != null && id.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.msc.id.less.characters");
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
