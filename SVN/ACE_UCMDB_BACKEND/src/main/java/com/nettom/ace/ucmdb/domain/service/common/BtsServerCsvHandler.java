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
import com.nettom.ace.ucmdb.domain.model.catalog.BtsType;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bsc;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bts;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QBts;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Role2G;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBts;
import com.nettom.ace.ucmdb.domain.service.BTSService;
import com.nettom.ace.ucmdb.domain.service.BscService;
import com.nettom.ace.ucmdb.domain.service.OperatorService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.BtsTypeService;
import com.nettom.ace.ucmdb.domain.utils.FieldValidator;

public class BtsServerCsvHandler extends ServerCsvHandler{
	private static final Log log = LogFactory.getLog(BtsServerCsvHandler.class);

	SiteService siteService;
	BTSService btsService;
	BtsTypeService btsTypeService;
	OperatorService operatorService;
	BscService bscService;
	
	public BtsServerCsvHandler(Attribute[] attribute, String versionId, SiteService siteService, BTSService btsService, BtsTypeService btsTypeService,
			OperatorService operatorService, BscService bscService) {
		super(attribute, versionId);
		this.siteService = siteService;
		this.btsService = btsService;
		this.btsTypeService = btsTypeService;
		this.operatorService = operatorService;
		this.bscService = bscService;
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
				String parent = valueTab[5];

				String maxTrx = valueTab[6];
				String maxCells = valueTab[7];
				String maxTrxCell = valueTab[8];
				String maxPDCHDownlink = valueTab[9];
				String maxPDCHCellDownlink = valueTab[10];
				String maxErlangs = valueTab[11];
				String maxErlangCell = valueTab[12];
				String maxDL = valueTab[13];
				String maxDLCell = valueTab[14];
				String maxUl = valueTab[15];
				String maxUlCell = valueTab[16];
				String lAPD = valueTab[17];
				String oML = valueTab[18];
				String abic = valueTab[19];
				String ports = valueTab[20];
				String maxPDCHUplink = valueTab[21];
				String maxPDCHCellUplink = valueTab[22];
				
				Site aSite = siteService.findByObjectIdAndVersionId(siteId, versionId);
				
				StringBuffer message = new StringBuffer();
				boolean isOk = true;
				boolean result = true;
				
				if(id == null || name == null)
				{
					addError("ucmdb.exception.node.fillNameAndId.notfilled", Category.MISSING_FIELDS, _lineNumber);
					return;
				}
				
				Bts bts = btsService.findByObjectIdAndVersionId(id, versionId);
				
				if(bts == null)
				{
					if(aSite == null)
					{
						isOk = false;
						addError("ucmdb.exception.bts.site.notfound", Category.MISSING_SITE, _lineNumber);
					}
					else
					{
						try
						{
							testBts(id, name, aSite, versionId);
						}
						catch(UcmdbException e)
						{
							
							isOk = false;
							addError("ucmdb.exception.bts.importerror", e.getCat(), _lineNumber, e.getMessage());
						}
					}
					
					result = isOk && test(id, name, message);
				}
				else if(bts instanceof Role2G)
				{
						addError("ucmdb.error.handler.bts.role2g.exist", Category.DUPLICATE_NETWORK_ELEMENT, _lineNumber, bts.getObjectId());
					return;
				}
				
				if(result)
				{
					List<String> b = new ArrayList<>();
					b.add(0, id);
					b.add(1, name);
					b.add(2, siteId);
					b.add(3, typeName);
					b.add(4, operator);
					b.add(5, parent);
					
					b.add(6, maxTrx);
					b.add(7, maxCells);
					b.add(8, maxTrxCell);
					b.add(9, maxPDCHDownlink);
					b.add(10, maxPDCHCellDownlink);
					b.add(11, maxErlangs);
					b.add(12, maxErlangCell);
					b.add(13, maxDL);
					b.add(14, maxDLCell);
					b.add(15, maxUl);
					b.add(16, maxUlCell);
					b.add(17, lAPD);
					b.add(18, oML);
					b.add(19, abic);
					b.add(20, ports);
				 	b.add(21, maxPDCHUplink);
				 	b.add(22, maxPDCHCellUplink);
					
					lineList.add(b);
				}
				
			}
			catch(Exception e)
			{
				addError("ucmdb.exception.bts.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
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
						Bts node = btsService.findByObjectIdAndVersionId(link.get(0), versionId);
						
						if(node == null)
						{
							try
							{
								InvBts invBts = new InvBts();
								invBts.setObjectId(link.get(0));
								invBts.setName(link.get(1));
								invBts.setNetStatus(getDefaultManual(PointElementType.BTS));
								
								invBts.setMaxNbTrx(safeParseLong(link.get(6), 0L));
								invBts.setMaxNbCells(safeParseLong(link.get(7), 0L));
								invBts.setMaxNbTrx4eachCell(safeParseLong(link.get(8), 0L));
								invBts.setMaxNbAssignedPdchDownlink(safeParseLong(link.get(9), 0L));
								invBts.setMaxNbAssignedPdch4eachCellDownlink(safeParseLong(link.get(10), 0L));
								invBts.setMaxNbErlangs(safeParseFloat(link.get(11), 0.f));
								invBts.setMaxNbErlangs4eachCell(safeParseFloat(link.get(12), 0.f));
								invBts.setMaxGprsDLTrput(safeParseFloat(link.get(13), 0.f));
								invBts.setMaxGprsDLTrput4eachCell(safeParseFloat(link.get(14), 0.f));
								invBts.setMaxULThroughput(safeParseFloat(link.get(15), 0.f));
								invBts.setMaxULThroughput4eachCell(safeParseFloat(link.get(16), 0.f));
								invBts.setNbPcmChanPerTrx(Integer.parseInt(link.get(17))); 
								invBts.setNbPcmChan4Bts(Integer.parseInt(link.get(18)));
								invBts.setMaxNbOutgoingPorts(Long.parseLong(link.get(20)));
								invBts.setMaxNbAssignedPdchUplink(Integer.parseInt(link.get(21)));
								invBts.setMaxNbAssignedPdchPerCellUplink(Integer.parseInt(link.get(22)));
								
								Site site = siteService.findByObjectIdAndVersionId(link.get(2), versionId);
								if (site != null) invBts.setSiteId(site.getID_NPT());
							 
								BtsType type = btsTypeService.findByName(link.get(3));

								if (type != null) invBts.setTypeId(type.getId());
								 
								Operator operator = operatorService.findByName(link.get(4));
								if (operator != null) invBts.setOperator(operator);
								 
								Bsc bsc = bscService.findByNameAndVersionId(link.get(5), versionId);
								if (bsc != null) invBts.setParentNodeId(bsc.getID_NPT());
							 
								Bts addedObject = btsService.saveBts(invBts, versionId);
								
								invBts.setId(addedObject.getID_NPT());
								btsService.saveDimensioningBts(invBts, versionId);
								
								if(addedObject.getBsc()==null){
									addError("ucmdb.exception.bts.bscparent.missing", Category.MISSING_PARENT_ELEMENT);
								}
								
								String verifyDimension = verifyDimensionInput(addedObject);
								if (!verifyDimension.isEmpty()) {
									addError("ucmdb.exception.bts.importerror", Category.UNKNOWN_CATEGORY, verifyDimension);
								}
								
								
							}
							catch(UcmdbException e)
							{
								addError("ucmdb.exception.bts.importerror", e.getCat(), e.getMessage());
							}
							catch(Exception e)
							{
								addError("ucmdb.exception.bts.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
							}
						}
						else
						{
							try
							{				
								InvBts invBts = new InvBts();
								invBts.setId(node.getID_NPT());
								invBts.setObjectId(link.get(0));
								invBts.setName(link.get(1));
								invBts.setNetStatus(getDefaultManual(PointElementType.BTS));
								
								invBts.setMaxNbTrx(safeParseLong(link.get(6), 0L));
								invBts.setMaxNbCells(safeParseLong(link.get(7), 0L));
								invBts.setMaxNbTrx4eachCell(safeParseLong(link.get(8), 0L));
								invBts.setMaxNbAssignedPdchDownlink(safeParseLong(link.get(9), 0L));
								invBts.setMaxNbAssignedPdch4eachCellDownlink(safeParseLong(link.get(10), 0L));
								invBts.setMaxNbErlangs(safeParseFloat(link.get(11), 0.0f));
								invBts.setMaxNbErlangs4eachCell(safeParseFloat(link.get(12), 0.0f));
								invBts.setMaxGprsDLTrput(safeParseFloat(link.get(13), 0.0f));
								invBts.setMaxGprsDLTrput4eachCell(safeParseFloat(link.get(14), 0.0f));
								invBts.setMaxULThroughput(safeParseFloat(link.get(15), 0.0f));
								invBts.setMaxULThroughput4eachCell(safeParseFloat(link.get(16), 0.0f));
								invBts.setNbPcmChanPerTrx(Integer.parseInt(link.get(17))); 
								invBts.setNbPcmChan4Bts(Integer.parseInt(link.get(18)));
								invBts.setMaxNbOutgoingPorts(Long.parseLong(link.get(20)));
								invBts.setMaxNbAssignedPdchUplink(Integer.parseInt(link.get(21)));
								invBts.setMaxNbAssignedPdchPerCellUplink(Integer.parseInt(link.get(22)));
								
								Site site = siteService.findByObjectIdAndVersionId(link.get(2), versionId);
								if (site != null) invBts.setSiteId(site.getID_NPT());
							 
								BtsType type = btsTypeService.findByName(link.get(3));
								if (type != null) invBts.setTypeId(type.getId());
								 
								Operator operator = operatorService.findByName(link.get(4));
								if (operator != null) invBts.setOperator(operator);
								 
								Bsc bsc = bscService.findByNameAndVersionId(link.get(5), versionId);
								if (bsc != null) invBts.setParentNodeId(bsc.getID_NPT());
							 
								Bts btsUpdated = btsService.saveBts(invBts, versionId);
								
								modifiedNodes.add(node.getID_NPT());
								
								
								btsService.saveDimensioningBts(invBts, versionId);

								if (btsUpdated.getBsc()==null) {
									addError("ucmdb.exception.bts.bscparent.missing", Category.MISSING_PARENT_ELEMENT);
								}
								
							}
							catch(UcmdbException e)
							{
								addError("ucmdb.exception.bts.importerror", e.getCat(), e.getMessage());
							}
							catch(Exception e)
							{
								addError("ucmdb.exception.bts.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
							}
						}
						
					}
				}
				catch(Exception e)
				{
					addError("ucmdb.exception.bts.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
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
	
	protected static String verifyDimensionInput(Bts btsBean) {
		
		String errormessage = "";
		String VALIDATED = "validated";
		String validation = "";
		String error = "";		
		
		if(btsBean.getMaxNbAssignedPdchDownlink() != null && btsBean.getMaxNbAssignedPdchDownlink().toString().length() > 0)
		{
			validation = FieldValidator.checkIntegerValue(btsBean.getMaxNbAssignedPdchDownlink().toString());
			if(!VALIDATED.equals(validation))
			{
				error = UcmdbI18nManager.getTextParam("ucmdb.xception.BtsConfiguration.MaxnumAssignedPdch",btsBean.getName(),validation) + "\n";
				errormessage += error;
//				ErrorHandler.getInstance().addImportError(error, NeTypes.BTS, Category.WRONG_DIMENSION_VALUE);
				btsBean.setMaxNbAssignedPdchDownlink(null);
			}
		}
		if(btsBean.getMaxNbAssignedPdch4eachCellDownlink() != null && btsBean.getMaxNbAssignedPdch4eachCellDownlink().toString().length() > 0)
		{
			validation = FieldValidator.checkIntegerValue(btsBean.getMaxNbAssignedPdch4eachCellDownlink().toString());
			if(!VALIDATED.equals(validation))
			{
				error = UcmdbI18nManager.getTextParam("ucmdb.exception.BtsConfiguration.MaxnumPdch4eachcellMax",btsBean.getName(),validation) + "\n";
				errormessage += error;
//				ErrorHandler.getInstance().addImportError(error, NeTypes.BTS, Category.WRONG_DIMENSION_VALUE);
				btsBean.setMaxNbAssignedPdch4eachCellDownlink(null);
			}
		}
		if(btsBean.getMaxNbcells() != null && btsBean.getMaxNbcells().toString().length() > 0)
		{
			validation = FieldValidator.checkIntegerValue(btsBean.getMaxNbcells().toString());
			if(!VALIDATED.equals(validation))
			{
				error = UcmdbI18nManager.getTextParam("ucmdb.exception.BtsConfiguration.MaxnumCells",btsBean.getName(),validation) + "\n";
				errormessage += error;
//				ErrorHandler.getInstance().addImportError(error, NeTypes.BTS, Category.WRONG_DIMENSION_VALUE);
				btsBean.setMaxNbcells(null);
			}
		}
		if(btsBean.getMaxNbTrx() != null && btsBean.getMaxNbTrx().toString().length() > 0)
		{
			validation = FieldValidator.checkIntegerValue(btsBean.getMaxNbTrx().toString());
			if(!VALIDATED.equals(validation))
			{
				error = UcmdbI18nManager.getTextParam("ucmdb.exception.BtsConfiguration.MaxnumTRXs",btsBean.getName(),validation) + "\n";
				errormessage += error;
//				ErrorHandler.getInstance().addImportError(error, NeTypes.BTS, Category.WRONG_DIMENSION_VALUE);
				btsBean.setMaxNbTrx(null);
			}
		}
		if(btsBean.getMaxNbTrx4eachCell() != null && btsBean.getMaxNbTrx4eachCell().toString().length() > 0)
		{
			validation = FieldValidator.checkIntegerValue(btsBean.getMaxNbTrx4eachCell().toString());
			if(!VALIDATED.equals(validation))
			{
				error = UcmdbI18nManager.getTextParam("ucmdb.exception.BtsConfiguration.MaxnumTRX4eachcell",btsBean.getName(),validation) + "\n";
				errormessage += error;
//				ErrorHandler.getInstance().addImportError(error, NeTypes.BTS, Category.WRONG_DIMENSION_VALUE);
				btsBean.setMaxNbTrx4eachCell(null);
			}
		}
		if(btsBean.getMaxNbOutgoingPorts() != null && btsBean.getMaxNbOutgoingPorts().toString().length() > 0)
		{
			validation = FieldValidator.checkIntegerValue(btsBean.getMaxNbOutgoingPorts().toString());
			if(!VALIDATED.equals(validation))
			{
				error = UcmdbI18nManager.getTextParam("ucmdb.exception.BtsConfiguration.MaxnumOutgoingPorts",btsBean.getName(),validation) + "\n";
				errormessage += error;
//				ErrorHandler.getInstance().addImportError(error, NeTypes.BTS, Category.WRONG_DIMENSION_VALUE);
				btsBean.setMaxNbOutgoingPorts(null);
			}
		}
		if(btsBean.getNbPcmChan4Bts() != null && btsBean.getNbPcmChan4Bts().toString().length() > 0)
		{
			validation = FieldValidator.checkRealValue(btsBean.getNbPcmChan4Bts().toString());
			if(!VALIDATED.equals(validation))
			{
				error = UcmdbI18nManager.getTextParam("ucmdb.exception.BtsConfiguration.nbpcmchannels4bts",btsBean.getName(),validation) + "\n";
				errormessage += error;
//				ErrorHandler.getInstance().addImportError(error, NeTypes.BTS, Category.WRONG_DIMENSION_VALUE);
				btsBean.setNbPcmChan4Bts(null);
			}
		}
		if(btsBean.getNbPcmChanPerTrx() != null && btsBean.getNbPcmChanPerTrx().toString().length() > 0)
		{
			validation = FieldValidator.checkRealValue(btsBean.getNbPcmChanPerTrx().toString());
			if(!VALIDATED.equals(validation))
			{
				error = UcmdbI18nManager.getTextParam("ucmdb.exception.BtsConfiguration.nbpcmchannels4trx",btsBean.getName(),validation) + "\n";
				errormessage += error;
//				ErrorHandler.getInstance().addImportError(error, NeTypes.BTS, Category.WRONG_DIMENSION_VALUE);
				btsBean.setNbPcmChanPerTrx(null);
			}
		}
		if(btsBean.getMaxGprsDLTrput() != null && btsBean.getMaxGprsDLTrput().toString().length() > 0)
		{
			validation = FieldValidator.checkRealValue(btsBean.getMaxGprsDLTrput().toString());
			if(!VALIDATED.equals(validation))
			{
				error = UcmdbI18nManager.getTextParam("ucmdb.exception.BtsConfiguration.MaxGprsDl",btsBean.getName(),validation) + "\n";
				errormessage += error;
//				ErrorHandler.getInstance().addImportError(error, NeTypes.BTS, Category.WRONG_DIMENSION_VALUE);
				btsBean.setMaxGprsDLTrput(null);
			}
		}
		if(btsBean.getMaxGprsDLTrput4eachCell() != null && btsBean.getMaxGprsDLTrput4eachCell().toString().length() > 0)
		{
			validation = FieldValidator.checkRealValue(btsBean.getMaxGprsDLTrput4eachCell().toString());
			if(!VALIDATED.equals(validation))
			{
				error = UcmdbI18nManager.getTextParam("ucmdb.exception.BtsConfiguration.MaxGprsDl4EachCell",btsBean.getName(),validation) + "\n";
				errormessage += error;
//				ErrorHandler.getInstance().addImportError(error, NeTypes.BTS, Category.WRONG_DIMENSION_VALUE);
				btsBean.setMaxGprsDLTrput4eachCell(null);
			}
		}
		if(btsBean.getMaxULThroughput() != null && btsBean.getMaxULThroughput().toString().length() > 0)
		{
			validation = FieldValidator.checkRealValue(btsBean.getMaxULThroughput().toString());
			if(!VALIDATED.equals(validation))
			{
				error = UcmdbI18nManager.getTextParam("ucmdb.exception.BtsConfiguration.maxULThroughput",btsBean.getName(),validation) + "\n";
				errormessage += error;
//				ErrorHandler.getInstance().addImportError(error, NeTypes.BTS, Category.WRONG_DIMENSION_VALUE);
				btsBean.setMaxULThroughput(null);
			}
		}
		if(btsBean.getMaxULThroughput4eachCell() != null && btsBean.getMaxULThroughput4eachCell().toString().length() > 0)
		{
			validation = FieldValidator.checkRealValue(btsBean.getMaxULThroughput4eachCell().toString());
			if(!VALIDATED.equals(validation))
			{
				error = UcmdbI18nManager.getTextParam("ucmdb.exception.BtsConfiguration.maxULThroughput4eachcell",btsBean.getName(),validation) + "\n";
				errormessage += error;
//				ErrorHandler.getInstance().addImportError(error, NeTypes.BTS, Category.WRONG_DIMENSION_VALUE);
				btsBean.setMaxULThroughput4eachCell(null);
			}
		}
		if(btsBean.getMaxNbErlangsinDownlink() != null && btsBean.getMaxNbErlangsinDownlink().toString().length() > 0)
		{
			validation = FieldValidator.checkRealValue(btsBean.getMaxNbErlangsinDownlink().toString());
			if(!VALIDATED.equals(validation))
			{
				error = UcmdbI18nManager.getTextParam("ucmdb.exception.BtsConfiguration.MaxnumErlangs",btsBean.getName(),validation) + "\n";
				errormessage += error;
//				ErrorHandler.getInstance().addImportError(error, NeTypes.BTS, Category.WRONG_DIMENSION_VALUE);
				btsBean.setMaxNbErlangsinDownlink(null);
			}
		}
		if(btsBean.getMaxNbErlangsinDownlink4eachCell() != null && btsBean.getMaxNbErlangsinDownlink4eachCell().toString().length() > 0)
		{
			validation = FieldValidator.checkRealValue(btsBean.getMaxNbErlangsinDownlink4eachCell().toString());
			if(!VALIDATED.equals(validation))
			{
				error = UcmdbI18nManager.getTextParam("ucmdb.exception.BtsConfiguration.MaxnumErlangs4eachcell",btsBean.getName(),validation) + "\n";
				errormessage += error;
//				ErrorHandler.getInstance().addImportError(error, NeTypes.BTS, Category.WRONG_DIMENSION_VALUE);
				btsBean.setMaxNbErlangsinDownlink4eachCell(null);
			}
		}
		
		if(btsBean.getMaxNbAssignedPdchPerCellUplink() != null && btsBean.getMaxNbAssignedPdchPerCellUplink().toString().length() > 0)
		{
			validation = FieldValidator.checkIntegerValue(btsBean.getMaxNbAssignedPdchPerCellUplink().toString());
			if(!VALIDATED.equals(validation))
			{
				error = UcmdbI18nManager.getTextParam("ucmdb.exception.BtsConfiguration.MaxassignedPDCHforCellUplink",btsBean.getName(),validation) + "\n";
				errormessage += error;
//				ErrorHandler.getInstance().addImportError(error, NeTypes.BTS, Category.WRONG_DIMENSION_VALUE);
				btsBean.setMaxNbAssignedPdchPerCellUplink(null);
			}
		}
		
		if(btsBean.getMaxNbAssignedPdchUplink() != null && btsBean.getMaxNbAssignedPdchUplink().toString().length() > 0)
		{
			validation = FieldValidator.checkIntegerValue(btsBean.getMaxNbAssignedPdchUplink().toString());
			if(!VALIDATED.equals(validation))
			{
				error = UcmdbI18nManager.getTextParam("ucmdb.exception.BtsConfiguration.MaxassignedPDCHUplink",btsBean.getName(),validation) + "\n";
				errormessage += error;
//				ErrorHandler.getInstance().addImportError(error, NeTypes.BTS, Category.WRONG_DIMENSION_VALUE);
				btsBean.setMaxNbAssignedPdchUplink(null);
			}
		}
				
		return errormessage;
	}

	
	public void testBts(String id, String name, Site site, String versionId) throws UcmdbException {
		
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.bts.missing.data", name);
		boolean added = true;
		if(name == null || name.trim().isEmpty() || id == null || id.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		if(btsService.countAnyMatching(QBts.bts.versionId.eq(versionId).and(QBts.bts.name.eq(name).or(QBts.bts.objectId.eq(id)))) > 0)
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.bts.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}
		if(site == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage("", name, NeTypes.BTS);
			cat = Category.MISSING_SITE;
			added = false;
		}
		else if(siteService.findByIdAndVersionId(site.getID_NPT(), versionId) == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage(site.getObjectId(), name, NeTypes.BTS);
			cat = Category.MISSING_SITE;
			added = false;
		}
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.bts.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(id != null && id.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.bts.id.less.characters");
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
	
	 private Long safeParseLong(String value, Long defaultValue) {
	        try {
	            return (value == null || value.trim().isEmpty()) ? defaultValue : Long.parseLong(value.trim());
	        } catch (NumberFormatException e) {
	            return defaultValue;
	        }
	    }
	 
	 private Float safeParseFloat(String value, Float defaultValue) {
	        try {
	            return (value == null || value.trim().isEmpty()) ? defaultValue : Float.parseFloat(value.trim());
	        } catch (NumberFormatException e) {
	            return defaultValue;
	        }
	    }

}
