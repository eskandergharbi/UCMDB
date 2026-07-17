package com.nettom.ace.ucmdb.domain.service.common;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.support.FactoryBeanRegistrySupport;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.CoreelementType;
import com.nettom.ace.ucmdb.domain.model.catalog.FunctionalRole;
import com.nettom.ace.ucmdb.domain.model.network.CoreElement;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCoreElement;
import com.nettom.ace.ucmdb.domain.service.CoreElementService;
import com.nettom.ace.ucmdb.domain.service.FunctionalRoleService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.CoreelementTypeService;

public class CoreElementServerCsvHandler extends ServerCsvHandler {
private static final Log log = LogFactory.getLog(CoreElementServerCsvHandler.class);
	
	private Map<String, InvCoreElement> lines = null;
	
	private SiteService siteService;
	private CoreElementService coreElementService;
	private CoreelementTypeService coreelementTypeService;
	private FunctionalRoleService functionalRoleService;
	
	public CoreElementServerCsvHandler(Attribute[] attribute, String versionId, SiteService siteService, CoreElementService coreElementService,
			CoreelementTypeService coreelementTypeService, FunctionalRoleService functionalRoleService) {
		super(attribute, versionId);
		this.siteService = siteService;
		this.coreElementService = coreElementService;
		this.coreelementTypeService = coreelementTypeService;
		this.functionalRoleService = functionalRoleService;
	}
	
	@Override
	public void startDocument() {
		super.startDocument();
		lines = new HashMap<String, InvCoreElement>();
	}
	
	@Override
	public void line(String[] _cols, int _lineNumber) {
		
		super.line(_cols, _lineNumber);
		
		if(valueTab != null)
		{
			try
			{
				String id = Optional.ofNullable(valueTab[0]).orElse("").trim();
				String name = Optional.ofNullable(valueTab[1]).orElse("").trim();
				String siteid = Optional.ofNullable(valueTab[2]).orElse("").trim();
				String type = Optional.ofNullable(valueTab[3]).orElse("").trim();
				String role = Optional.ofNullable(valueTab[4]).orElse("").trim();
				String preCfg = Optional.ofNullable(valueTab[5]).orElse("").trim();
				String externalCode = valueTab.length > 6 ? Optional.ofNullable(valueTab[6]).orElse("").trim() : "";
				
				StringBuffer message = new StringBuffer();
				
				Site site = siteService.findByObjectIdAndVersionId(siteid, versionId);
				
				if(site == null)
				{
					message.append(String.format("[Line: %d][Core Elemet: %s] - Site not found: %s\n", _lineNumber, id, siteid));
					addError("ucmdb.exception.coreelement.site.notfound", Category.MISSING_SITE, _lineNumber, id, siteid);
					return;
				}
				
				CoreelementType coreElementType = coreelementTypeService.findByName(type);
				if(coreElementType == null)
				{
					message.append(String.format("[Line: %d][Core Elemet: %s] - type not found: %s\n", _lineNumber, id, type));
					addError("ucmdb.exception.coreelement.type.notfound", Category.MISSING_TYPE, _lineNumber, id, type);
					return;
				}
				/*
				try
				{
					validationService.testCoreElement(id, name, site, versionId);
				}
				catch(NptException e)
				{
					message.append(String.format("[Line: %d][Core Elemet: %s] - %s\n", _lineNumber, id, e.getMessage()));
					ErrorHandler.getInstance().addImportError(String.format("[Core Elemet: %s] - %s", id, e.getMessage()), NeTypes.COREELEMENT, e.getCat());
					return;
				}
				*/
				Set<FunctionalRole> coreElementRoles = new HashSet<>();
				if (!role.isEmpty())
				for (String r : role.split(","))
				{
					FunctionalRole fr = functionalRoleService.findByName(r.trim().toLowerCase());
					if(fr != null)
						coreElementRoles.add(fr);
					else
					{
						message.append(String.format("[Line: %d][Core Elemet: %s] - Role not found: \n", _lineNumber, id, r));
						addError("ucmdb.exception.coreelement.role.notfound", Category.UNDEFINED_TYPE, _lineNumber, id, r);
					}
				}
				
				if(coreElementRoles.isEmpty()) {
					List<FunctionalRole> fns = functionalRoleService.findByCoreElementType(coreElementType.getId());
					if (fns != null) coreElementRoles.addAll(fns);
				}
					
				InvCoreElement ce = new InvCoreElement();
				ce.setNetStatus(getDefaultManual(PointElementType.COREELEMENT));
				ce.setName(name);
				ce.setObjectId(id);
				ce.setExternalCode(externalCode);
				ce.setPreCfg(preCfg);
				
				ce.setFunctionalRoles(coreElementRoles);
				
				ce.setType(coreElementType);
				ce.setSiteId(site.getID_NPT());
				lines.put(ce.getObjectId().toLowerCase(), ce);
			}
			catch(Exception e)
			{
				log.error(e.getMessage(), e);
			}
		}
		
	}
	
	@Override
	public void endDocument() {
		
		if(lines.size() > 0)
		{
			for (InvCoreElement ce : lines.values())
			{
		
				try
				{
					CoreElement existingCoreElement = coreElementService.findByObjectIdAndVersionId(ce.getObjectId(), versionId);
					
					if (existingCoreElement != null) ce.setId(existingCoreElement.getID_NPT());
					coreElementService.saveCoreElement(ce, versionId, true);
				}
				catch(UcmdbException e)
				{
					addError("ucmdb.exception.coreelement.importerror", e.getCat(),	e.getMessage());
				}
				catch(Exception e)
				{
					addError("ucmdb.exception.coreelement.importerror", Category.UNKNOWN_CATEGORY,	e.getMessage());
				}
			}
			
			try
			{
//				trafficManager.processAfterDimension(result, versionId);
				//TODO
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
}