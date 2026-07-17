package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.ZoneType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsArea;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.network.zone.QZonePoint;
import com.nettom.ace.ucmdb.domain.model.network.zone.ZonePoint;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;
import com.nettom.ace.ucmdb.domain.service.NetStatusService;
import com.nettom.ace.ucmdb.domain.service.NpsZoneService;
import com.nettom.ace.ucmdb.domain.service.ZonePointService;
import com.nettom.ace.ucmdb.domain.service.catalog.ZoneTypeService;
import com.nettom.ace.ucmdb.domain.service.zone.NpsAreaService;


public class ZoneListServerCsvHandler extends ServerCsvHandler {
	private static final Log log = LogFactory.getLog(ZoneListServerCsvHandler.class);

	private ZoneTypeService zoneTypeService;
	private NetStatusService netStatusService;
	private NpsAreaService npsAreaService;
	private NpsZoneService npsZoneService;
	private ZonePointService zonePointService;
	
	private Set <String> upperNames=new HashSet<>();
	private List<ZoneListRow>valideLine=new ArrayList<ZoneListRow>();

	public ZoneListServerCsvHandler(Attribute[] attributes, String versionId, NpsZoneService npsZoneService, NpsAreaService npsAreaService, ZonePointService zonePointService, 
				ZoneTypeService zoneTypeService, NetStatusService netStatusService) {
		super(attributes, versionId);
		this.zoneTypeService = zoneTypeService;
		this.netStatusService = netStatusService;
		this.npsAreaService = npsAreaService;
		this.npsZoneService = npsZoneService;
		this.zonePointService = zonePointService;
	}
	
	@Override
	public void line(String[] _cols, int _lineNumber) {
		super.line(_cols, _lineNumber);
		if(valueTab != null)
		{	
			try
			{
				String name = NptUtils.trimAll(valueTab[0]);
				String status = NptUtils.trimAll(valueTab[1]);
				String type = NptUtils.trimAll(valueTab[2]);
				String category = NptUtils.trimAll(valueTab[3]);
				String parent = NptUtils.trimAll(valueTab[4]);
				
				boolean isOk = true;
				try
				{
					testZoneList(name, status, type, category, parent);
				}
				catch(UcmdbException e){
					isOk=false;
					addError("ucmdb.exception.zonelist.importerror", Category.INVALID_FORMAT, _lineNumber, e.getMessage());
				}
				if(upperNames.contains(name.toUpperCase())){
					isOk=false;
					addError("ucmb.general.exception.error.saving.exist", Category.INVALID_FORMAT, _lineNumber, UcmdbI18nManager.getText("npt.conf.zone.name"));
				
				}

				if(isOk)
				{	
					upperNames.add(name.toUpperCase());
					valideLine.add(new ZoneListRow(name, status, type, category, parent));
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
		if(valideLine.size() != 0){
			for (ZoneListRow zoneListRow : valideLine) {
				try{
					NpsArea npsArea = npsAreaService.findByLevelAndName(1, zoneListRow.getParent());
					if(npsArea == null && zoneListRow.getParent()!=null && !zoneListRow.getParent().isEmpty())
					{
						addError("ucmdb.general.exception.error.invalid", Category.INVALID_FORMAT, UcmdbI18nManager.getText("npt.conf.zone.parentName"));
					}
						
					NetStatus netStatus=null;
					Collection<NetStatus> nepStatus = netStatusService.findNepStatusByElementType(PointElementType.Zone);
					if(nepStatus!=null && !nepStatus.isEmpty() && zoneListRow.getNetStatus()!=null && !zoneListRow.getNetStatus().isEmpty() ){
						
					if(zoneListRow.getNetStatus()!=null && !zoneListRow.getNetStatus().isEmpty() ){
						netStatus = netStatusService.findByNepStatusAttributeElementTypeAndName(PointElementType.Zone, zoneListRow.getNetStatus());
						if(netStatus == null)
						{
							addError("ucmdb.general.exception.error.invalid", Category.INVALID_FORMAT, UcmdbI18nManager.getText("npt.conf.node.status"));
						}
					}
					}
					ZoneType zoneType = zoneTypeService.findByName(zoneListRow.getZoneType());
					if(zoneType == null && zoneListRow.getZoneType()!=null && !zoneListRow.getZoneType().isEmpty())
					{
						addError("ucmdb.general.exception.error.invalid", Category.INVALID_FORMAT, UcmdbI18nManager.getText("npt.conf.import.zoneList.zoneType"));
					}
					String name=null;
					if(npsArea!=null){
						name=npsArea.getName()+"_"+zoneListRow.getName(); 
					}else{
						name=zoneListRow.getName();
					}
					
					NpsZone zoneBean = npsZoneService.findByName(name);
					
					if(zoneBean == null)
					{	
						zoneBean = new NpsZone();
						zoneBean.setName(name);
						if(zoneType!=null)
						zoneBean.setZoneType(zoneType.getId());
						zoneBean.setCategory(zoneListRow.getCategory());
						if(netStatus!=null)
						zoneBean.setNetStatus(netStatus.getId());
						if(npsArea!=null)
						zoneBean.setArea(npsArea.getId());
						zoneBean.setDisplayName(zoneListRow.getName());
						
						npsZoneService.save(zoneBean, versionId);
						continue;
					}
					
					List<ZonePoint> points = zonePointService.findAnyMatching(QZonePoint.zonePoint.zone.eq(zoneBean.getId()));
					
					for (ZonePoint p: points) zonePointService.delete(p);
					
					zoneBean.setName(name);
					zoneBean.setZoneType(zoneType==null?null:zoneType.getId());
					zoneBean.setCategory(zoneListRow.getCategory());
					zoneBean.setNetStatus(netStatus==null?null:netStatus.getId());
					zoneBean.setArea(npsArea==null?null:npsArea.getId());
					npsZoneService.save(zoneBean, versionId);

				} catch (UcmdbException e) {
					log.error(e);				
				} catch (Exception e) {
					log.error(e);
					addError("ucmdb.exception.zonelist.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
				}
			}
			
			if (getErrorList().size() > 0)
				ucmdbErrorImportLineService.saveAll(getErrorList());
			
		}
	}

	private class ZoneListRow{
		private String name;
		private String netStatus;
		private String zoneType;
		private String category;
		private String parent;
		public ZoneListRow(String name, String netStatus, String zoneType, String category, String parent) {
			super();
			this.name = name;
			this.netStatus = netStatus;
			this.zoneType = zoneType;
			this.category = category;
			this.parent = parent;
		}
		public String getName() {
			return name;
		}

		public String getNetStatus() {
			return netStatus;
		}

		public String getZoneType() {
			return zoneType;
		}

		public String getCategory() {
			return category;
		}

		public String getParent() {
			return parent;
		}
	}
	
	public void testZoneList(String name, String nepStatus, String zoneType, String category, String parent) throws UcmdbException {
		String message = "";
		message += "\n";
		boolean added = true;
		Category categoryType= Category.MANDATORY_FIELD_MISSING;
		
		if(name == null || name.trim().isEmpty())
		{
			message += UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.mandatory", UcmdbI18nManager.getText("npt.conf.zone.name"))+" ";
			added = false;
		}

		if(!added)
		{
			UcmdbException e = new UcmdbException(message, NeTypes.ZONE_LIST, categoryType);
			throw e;
		}
	}

}
