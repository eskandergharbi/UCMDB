package com.nettom.ace.ucmdb.domain.service.common;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.mobinets.nep.client.app.HasLogger;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.dto.TrafficManagerDto;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.NepStatusAttribute;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.ucmdberrorimport.UcmdbErrorImport;
import com.nettom.ace.ucmdb.domain.model.ucmdberrorimport.UcmdbErrorImportLine;
import com.nettom.ace.ucmdb.domain.model.ucmdberrorimport.enums.Process;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.service.NepStatusAttributeService;
import com.nettom.ace.ucmdb.domain.service.TrafficManager;
import com.nettom.ace.ucmdb.domain.service.VersionService;
import com.nettom.ace.ucmdb.domain.service.ucmdberrorimport.UcmdbErrorImportLineService;
import com.nettom.ace.ucmdb.domain.service.ucmdberrorimport.UcmdbErrorImportService;
import com.nettom.ace.ucmdb.domain.service.view.NetworkService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class ServerCsvHandler extends DefaultCsvHandler implements HasLogger {

	protected List<List<String>> lineList = new ArrayList<List<String>>();
	protected String[] valueTab = null;
	protected String versionId;
	protected NetworkService networkService;
	protected VersionService versionService;
	protected UcmdbErrorImportService ucmdbErrorImportService;
	protected UcmdbErrorImportLineService ucmdbErrorImportLineService;
	protected NepStatusAttributeService nepStatusAttributeService;
//	protected NptValidationService validationService;
//	protected NptAddService addService;
//	protected EditNetworkManager editNetworkManager;
//	protected NptEditNetworkService editNetworkService;
	protected TrafficManager trafficManager;
	protected Attribute[] attribute;
	public Boolean ignoreHeader = false;
	protected boolean falseColumnAffectation = false;
	protected Set<String> modifiedNodes = new HashSet<String>();
//	protected TrafficDimensionResult result = new TrafficDimensionResult();
	protected TrafficManagerDto result = new TrafficManagerDto();
	
	protected boolean autoImporter;
	protected UcmdbErrorImport ucmdbErrorImport;
	private List<UcmdbErrorImportLine> ucmdbErrorImportLines = new ArrayList<>();
	public static SimpleDateFormat DEFAULT_DATE_FORMAT = new SimpleDateFormat("dd-MM-yyyy");
	public static SimpleDateFormat DEFAULT_DATETIME_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm:ssZ");

	public ServerCsvHandler(Attribute[] attributes, String versionId) {
		lineList = new ArrayList<List<String>>();
		falseColumnAffectation = false;
		this.versionId = versionId;
//		this.validationService = validationService;
//		this.addService = addService;
//		this.editNetworkService = editNetworkService;
//		if(versionId != null)
//			versionService = NepServices.getVersionService();
		this.attribute = attributes;
//		this.editNetworkManager=editNetworkManager;		
		falseColumnAffectation = false;
		versionService = UcmdbServiceProvider.getInstance().getVersionService();
		ucmdbErrorImportService = UcmdbServiceProvider.getInstance().getUcmdbErrorImportService();
		ucmdbErrorImportLineService = UcmdbServiceProvider.getInstance().getUcmdbErrorImportLineService();
		nepStatusAttributeService = UcmdbServiceProvider.getInstance().getNepStatusAttributeService();
		trafficManager = UcmdbServiceProvider.getInstance().getTrafficManager();
	}

	@Override
	public void startDocument() {
		// TODO Auto-generated method stub
		super.startDocument();
		ucmdbErrorImport = new UcmdbErrorImport();
		ucmdbErrorImport.setId(UcmdbErrorImportService.getIdStatic());
		ucmdbErrorImport.setStartDate(LocalDateTime.now());
		ucmdbErrorImport.setProcess(Process.csv);
		ucmdbErrorImport.setUser(AuthenticationUtils.getUserName());
		ucmdbErrorImport.setFileName("");

		ucmdbErrorImportService.save(ucmdbErrorImport);
	}

	public void line(String[] _cols, int _lineNumber) {

		if (_lineNumber == 1)
			checkColumnForAttribute(_cols);

		if (falseColumnAffectation)
			return;

		if (_lineNumber == 1 && ignoreHeader)
			return;

		valueTab = new String[attribute.length];
		for (int i = 0; i < attribute.length; i++) {
			Attribute attrib = attribute[i];
			try {
				valueTab[i] = attrib.getCol() < 0 ? "" : _cols[attrib.getCol()];
			} catch (Exception e) {
				ucmdbErrorImportLines.add(fillErrorMessageLine(UcmdbI18nManager.getTextParam(
						"ucmdb.exception.missingdata.line.noColumn.affected", _lineNumber, attrib.getName()), 0));
//				valueTab = null;
				valueTab[i] = "";
			}

		}
	}
	protected boolean test(String id, String name, StringBuffer message) {

		for (int i = 0; i < lineList.size(); i++) {
			List<String> list = lineList.get(i);
			if (list != null)
				if (list.get(0) != null && list.get(1) != null)
					if (list.get(0).trim().compareTo(id) == 0 || list.get(1).trim().compareTo(name) == 0) {
						message.append(UcmdbI18nManager.getTextParam("exception.object.exist", id + ", " + name));
						return false;
					}
		}
		return true;
	}

	protected boolean testIdOnly(String id, StringBuffer message) {

		for (int i = 0; i < lineList.size(); i++) {
			List<String> list = lineList.get(i);
			if (list != null)
				if (list.get(0) != null)
					if (list.get(0).trim().compareTo(id) == 0) {
						message.append(UcmdbI18nManager.getTextParam("exception.object.exist", id));
						return false;
					}
		}
		return true;
	}

	public void setIgnoreHeader(Boolean ignoreHeader) {
		this.ignoreHeader = ignoreHeader;
	}

	public void checkColumnForAttribute() {

		falseColumnAffectation = false;
		if (attribute == null) // attribute might come null from authoimport
			return;
		for (Attribute attrib : attribute) {
			boolean ok = true;
			try {
				int value = attrib.getCol();
				if (value == -1 && attrib.isMandatory())
					ok = false;
			} catch (Exception e) {
				ok = false;
				getLogger().error("Error While checking column for attribute", e);
			}
			if (!ok) {
				falseColumnAffectation = true;
				ucmdbErrorImportLines.add(fillErrorMessageLine(UcmdbI18nManager
						.getTextParam("exception.missingdata.noColumn.affected.parameter", attrib.getName()),0));
			}

		}
	}
	
	public void checkColumnForAttribute(String[] headerColumns) {
	    falseColumnAffectation = false;

	    if (attribute == null || headerColumns == null) {
	        getLogger().error("Cannot check columns — attributes or header are null.");
	        falseColumnAffectation = true;
	        return;
	    }

	    for (int i = 0; i < headerColumns.length; i++) {
	        headerColumns[i] = headerColumns[i].trim();
	    }

	    for (Attribute attrib : attribute) {
	        boolean found = false;

	        for (int i = 0; i < headerColumns.length; i++) {
	       
	            if (headerColumns[i].equalsIgnoreCase(attrib.getName().trim())) {
	                attrib.setCol(i);
	                found = true;
	                break;
	            }
	        }

	        if (!found) {
	            getLogger().warn("Column not found for attribute: " + attrib.getName());
	            if (attrib.isMandatory()) {
	                falseColumnAffectation = true;
	                ucmdbErrorImportLines.add(fillErrorMessageLine(
	                        UcmdbI18nManager.getTextParam(
	                                "exception.missingdata.noColumn.affected.parameter",
	                                attrib.getName()), 0));
	            }
	        }
	    }

	    getLogger().info("=== Final Attribute Column Mapping ===");
	    for (Attribute attrib : attribute) {
	    	getLogger().info(attrib.getName() + " → column index " + attrib.getCol());
	    }
	}

	/**
	 * This function for autoImport only, and it is implementation in
	 * ServerCsvProHandler, and not for ServerCsvHandler
	 * 
	 * @param mapObj
	 * @param lineNumber
	 */
	public void line(Map<String, Object> mapObj, int lineNumber) {
	}

	public void setAttributes(Attribute[] attribute) {
		this.attribute = attribute;
	}

	public boolean isAutoImporter() {
		return autoImporter;
	}

	public void setAutoImporter(boolean autoImporter) {
		this.autoImporter = autoImporter;
	}

	/**
	 * Default Manual is as Planned
	 * 
	 * @return
	 */
	protected String getDefaultManual(PointElementType elementType) {
		return findDefaultManual(getNepStatusAttributesByElementType(elementType));
	}

	public String findDefaultManual(Collection<NepStatusAttribute> nepStatusAttributes) {
		if (nepStatusAttributes != null)
			for (NepStatusAttribute attribute : nepStatusAttributes)
				if (attribute.getDefaultManual())
					return attribute.getNepStatus();

		return null;
	}

	public Collection<NepStatusAttribute> getNepStatusAttributesByElementType(PointElementType elementType) {
		List<NepStatusAttribute> nepStatusAttributes = new ArrayList<NepStatusAttribute>();

		if (elementType == null)
			return nepStatusAttributes;

		for (NepStatusAttribute attribute : nepStatusAttributeService.findAll()) {
			PointElementType attElementType = attribute.getElementType();
			if (attElementType == elementType)
				nepStatusAttributes.add(attribute);
		}

		return nepStatusAttributes;
	}

	public void line(Object object, int lineNumber) {

	}

	protected String strValue(Object o) {
		return o != null ? String.valueOf(o) : "";
	}

	protected boolean isEmpty(Object o) {
		return strValue(o).trim().isEmpty();
	}

	public UcmdbErrorImport getUcmdbErrorImport() {
		return ucmdbErrorImport;
	}

	public UcmdbErrorImportLine fillErrorMessageLine(String message, Integer rownumber, String... varaibles) {
		UcmdbErrorImportLine ucmdbErrorImportLine = null;
		if (varaibles.length > 0)
			ucmdbErrorImportLine = new UcmdbErrorImportLine(UcmdbErrorImportService.getIdStatic(),
					ucmdbErrorImport.getId(), rownumber, UcmdbI18nManager.getTextParam(message, varaibles),
					"error");
		else
			ucmdbErrorImportLine = new UcmdbErrorImportLine(UcmdbErrorImportService.getIdStatic(),
					ucmdbErrorImport.getId(), rownumber, UcmdbI18nManager.getTextParam(message), "error");
		return ucmdbErrorImportLine;
	}
	
	public UcmdbErrorImportLine fillErrorMessageLine(String errorMessage, NeTypes passiveNode, Category category) {
		UcmdbErrorImportLine ucmdbErrorImportLine = null;
		
			ucmdbErrorImportLine = new UcmdbErrorImportLine(UcmdbErrorImportService.getIdStatic(),
					ucmdbErrorImport.getId(), UcmdbI18nManager.getTextParam(errorMessage),
					"error");
		return ucmdbErrorImportLine;
	}
	 

	public UcmdbErrorImportLine fillErrorMessageLine(String message, Category category, String... varaibles) {
		UcmdbErrorImportLine ucmdbErrorImportLine = null;
		if (varaibles.length > 0)
			ucmdbErrorImportLine = new UcmdbErrorImportLine(UcmdbErrorImportService.getIdStatic(),
					ucmdbErrorImport.getId(), UcmdbI18nManager.getTextParam(message, varaibles),
					"error");
		else
			ucmdbErrorImportLine = new UcmdbErrorImportLine(UcmdbErrorImportService.getIdStatic(),
					ucmdbErrorImport.getId(), UcmdbI18nManager.getTextParam(message), "error");
		return ucmdbErrorImportLine;
	}
	
	public UcmdbErrorImportLine fillErrorMessageLine(String message, Category category, Integer rownumber, String... varaibles) {
		UcmdbErrorImportLine ucmdbErrorImportLine = null;
		if (varaibles.length > 0)
			ucmdbErrorImportLine = new UcmdbErrorImportLine(UcmdbErrorImportService.getIdStatic(),
					ucmdbErrorImport.getId(), rownumber, UcmdbI18nManager.getTextParam(message, varaibles),
					"error");
		else
			ucmdbErrorImportLine = new UcmdbErrorImportLine(UcmdbErrorImportService.getIdStatic(),
					ucmdbErrorImport.getId(), rownumber, UcmdbI18nManager.getTextParam(message), "error");
		return ucmdbErrorImportLine;
	}
	
	
    protected void addError(String message, Category category, String... varaibles) {
    	ucmdbErrorImportLines.add(fillErrorMessageLine(message, category, varaibles));
    }
    
    protected  void addError(String errroMessage, NeTypes passivenode, Category category) {
    	ucmdbErrorImportLines.add(fillErrorMessageLine(errroMessage,passivenode,category));	
	}
    
   
	protected void addError(String message, NeTypes neTypes, Integer rownumber,String... varaibles) {
    	ucmdbErrorImportLines.add(fillErrorMessageLine(message, rownumber, varaibles));
    }
    
    protected void addError(String message, Category category, Integer rownumber, String... varaibles) {
    	ucmdbErrorImportLines.add(fillErrorMessageLine(message, category,rownumber, varaibles));
    }
    protected void addError(String message, Integer rownumber, String... varaibles) {
    	ucmdbErrorImportLines.add(fillErrorMessageLine(message,rownumber, varaibles));
    }
    
    protected List<UcmdbErrorImportLine> getErrorList() {
        return new ArrayList<>(ucmdbErrorImportLines); // Return a copy to protect the data
    }


	
	public enum ReportType {
		 
		Error,
	    InformationAdded,
	    InformationMismatched,
	    undefined;
		
	}

	
	
    @ToBeImplemented
    protected void redimension() throws UcmdbException {
    }
    
    //TODO
//    public void addNewCatalogNeError(String neId,String neName,PossibleNodeType neType,String siteName,String catalogType,String typeCategory) {
//		try{
//			Map<Category,List<NeErrorData>> importerErrorDataMap = new HashMap<>();
//			
//			log.debug("addNewCatalogNeError("+neId+","+neName+","+siteName+","+catalogType+","+typeCategory+")");
//
//			if(neId==null || catalogType==null)
//				return;
//			
//			NeErrorData neErrorData = new NeErrorData(Category.NEW_CATALOG_NE, neId, neName, neType, catalogType, siteName,typeCategory);
//						
//			if(!importerErrorDataMap.containsKey(Category.NEW_CATALOG_NE))
//				importerErrorDataMap.put(Category.NEW_CATALOG_NE, new ArrayList<>());
//			importerErrorDataMap.get(Category.NEW_CATALOG_NE).add(neErrorData);
//		}
//		catch(Exception e){
//			log.error("Error while generating New Catalog Ne Error Data"+ e.getMessage());
//		}
//	}
    
    public Site findSiteByObjectId(String objectId, String versionId) {
    	return UcmdbServiceProvider.getInstance().getSiteService().findSiteByObjectId(objectId,  versionId);
    }
    
    public InvSite findInvSiteByObjectId(String objectId, String versionId) {
    	return UcmdbServiceProvider.getInstance().getInvSiteService().findByObjectIdAndVersionId(objectId,  versionId);
    }
   
}
