package com.nettom.ace.ucmdb.domain.service.common;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.bilgi.geokit.kernel.coordsys.GKCoordSysWarehouse;
import com.bilgi.geokit.kernel.coordsys.model.GKICoordinateSystem;
import com.bilgi.geokit.kernel.feature.geom.GKPoint;
import com.bilgi.geokit.kernel.transform.GKCoordinateTransformFactory;
import com.bilgi.geokit.kernel.transform.GKICoordinateTransform;
import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.DemarcationTypeView;
import com.nettom.ace.ucmdb.domain.model.catalog.SiteCategory;
import com.nettom.ace.ucmdb.domain.model.catalog.SiteManager;
import com.nettom.ace.ucmdb.domain.model.catalog.SitePriority;
import com.nettom.ace.ucmdb.domain.model.network.CreateSiteParameters;
import com.nettom.ace.ucmdb.domain.model.network.Layer;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.preferences.NepGeneralPreferences;
import com.nettom.ace.ucmdb.domain.model.preferences.NepGeneralPreferences.PreferencesType;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.service.view.InvSiteService;
import com.nettom.ace.ucmdb.domain.validation.BeanValidation;
import com.nettom.ace.ucmdb.utils.Degrees;
import com.nettom.ace.ucmdb.utils.MathematicalUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;


public class SiteServerCsvHandler extends ServerCsvHandler{
	private static final Log log = LogFactory.getLog(SiteServerCsvHandler.class);

	private String coordSysName = "geo_wgs84";
	private boolean locationFormatDMS = false;
	private Map<String, NpsZone> zonesMap = new HashMap<String, NpsZone>();
	private Map<String, CreateSiteParameters> map = new HashMap<String, CreateSiteParameters>();
	private List<InvSite>valideLine=new ArrayList<InvSite>();
	private boolean mandatoryZone = false;
	private NpsZone defaultZone;
	private InvSiteService invSiteService;
	
	public SiteServerCsvHandler(Attribute[] attributes, String versionId, InvSiteService invSiteService) {
		super(attributes, versionId);
		this.invSiteService=invSiteService;
	}
	
	public SiteServerCsvHandler(Attribute[] attributes, String versionId, boolean locationFormatDMS, String coordSysName) {
		super(attributes, versionId);
		this.coordSysName=coordSysName;
		this.locationFormatDMS=locationFormatDMS;
		initZones();
		setMandatoryZone();
	}
	
	private void initZones()
	{
		Collection<NpsZone> zoneBeans = UcmdbServiceProvider.getInstance().getNpsZoneService().findAll();
		for (NpsZone zone : zoneBeans)
		{
			zonesMap.put(zone.getName(), zone);
		}
	}
	
	private void setMandatoryZone(){
		NepGeneralPreferences pref = UcmdbServiceProvider.getInstance().getNepGeneralPreferencesService().findByPreferencesType(PreferencesType.setZoneMandatoryToSite);
		if(pref != null)
		{
			mandatoryZone = BeanValidation.toBoolean(pref.getPreferencesValue());
		}
		defaultZone = UcmdbServiceProvider.getInstance().getNpsZoneService().getDefaultZone();
	}
	
	
	@Override
	public void line(String[] _cols, int _lineNumber) {
		super.line(_cols, _lineNumber);
		if (valueTab != null) {
			try {
				String siteId = NptUtils.trimAll(valueTab[0]);
				String siteName = NptUtils.trimAll(valueTab[1]);
				String longitude = NptUtils.trimAll(valueTab[2]) != null ? NptUtils.trimAll(valueTab[2]) + "" : "";
				String latitude = NptUtils.trimAll(valueTab[3]) != null ? NptUtils.trimAll(valueTab[3]) + "" : "";
				String address = NptUtils.trimAll(valueTab[4]);
				String zonename = "";
				if (NptUtils.trimAll(valueTab[5]) != null)
					zonename = NptUtils.trimAll(valueTab[5]);
				NpsZone zone = new NpsZone();
				zone.setId(zonename);
				zone.setName(zonename);
				String trimmed = NptUtils.trimAll(valueTab[6]);
				Boolean isHubSite = (trimmed == null || trimmed.isEmpty()) ? null : Boolean.parseBoolean(trimmed);
				String parenthubsiteId = NptUtils.trimAll(valueTab[7]);
				if (parenthubsiteId == null)
					parenthubsiteId = "";

				String managedBy = (valueTab.length > 8) ? NptUtils.trimAll(valueTab[8]) : null;
				String sitePriority = (valueTab.length > 9) ? NptUtils.trimAll(valueTab[9]) : null;
				String onAirStr = (valueTab.length > 10) ? NptUtils.trimAll(valueTab[10]) : null;
				String siteCategory = (valueTab.length > 11) ? NptUtils.trimAll(valueTab[11]) : null;
				String status = (valueTab.length > 12) ? NptUtils.trimAll(valueTab[12]) : null;
				String provisionedStr = (valueTab.length > 13) ? NptUtils.trimAll(valueTab[13]) : null;
				String exchangeCode = (valueTab.length > 14) ? NptUtils.trimAll(valueTab[14]) : null;

				StringBuffer message = new StringBuffer();
				boolean result = true;
				boolean isOk = true;
				if (findSiteByObjectId(versionId, siteId) == null) {
					try {
						if (siteId == null)
							siteId = "";
						if (siteName == null)
							siteName = "";
						testSite(siteId.trim(), siteName.trim(), versionId);
					} catch (UcmdbException e) {
						isOk = false;
						addError(e.getMessage().toString(), e.getCat());
					}
					result = isOk && test(siteId.trim(), siteName.trim(), message);
					if (!result && isOk)
						addError("ucmdb.error.handler.site.alreadyExist", Category.SITE_ALREADY_EXIST, _lineNumber, siteId,
								siteName);

					if (result)
						if ((longitude.length() == 0) || (latitude.length() == 0)) {
							result = false;
							message.append(I18nManager.getText("ucmdb.exception.site.mustHave.location"));
							addError("ucmdb.error.handler.site.msutHave.coordinates", Category.MISSING_LONGI_LATI, siteName);
						}
				}
				if (result == false) {
					addError("ucmdb.exception.missingdata.line.for.site", _lineNumber, message.toString(), siteName);
				}

				List<String> location = new ArrayList<String>();

				if ((longitude.length() == 0) || (latitude.length() == 0)) {
					location.add(0, "");
					location.add(1, "");
					addError("ucmdb.error.handler.site.msutHave.coordinates", Category.MISSING_LONGI_LATI, siteName);
				} else {

					result = testSiteLocation(siteName, siteId, longitude, latitude, location, message);
					if (result == false) {
						addError("ucmdb.exception.missingdata.line.for.site", _lineNumber, message.toString(), siteName);
					}
				}

				NpsZone zoneBean = null;
				if (zonename != null && zonename.trim().length() > 0)
					zoneBean = zonesMap.get(zonename);
				if (zoneBean == null && mandatoryZone) {
					if (zonename.trim().length() > 0) {
						addError("ucmdb.exception.wrong.zone", _lineNumber, siteName, zonename);
					} else {
						addError("ucmdb.exception.unspecified.zone", Category.UNSPECIFIED_ZONE, siteName);
					}
				}

				if (isOk) {
					double longVal = Double.parseDouble(longitude);
					double latVal = Double.parseDouble(latitude);

					InvSite site = new InvSite(longVal, latVal);
					site.setObjectId(siteId);
					site.setName(siteName);
					site.setAddress(address);
					site.setNpsZoneName(zonename);
					if (isHubSite != null) {
						site.setHubSite(isHubSite);
					}
					if (parenthubsiteId != null) {
						site.setParentHubSiteID(parenthubsiteId);
					}

					try {
						if (managedBy != null && !managedBy.isEmpty()) {
							SiteManager siteManagerEntity = UcmdbServiceProvider.getInstance().getSiteManagerService().findByName(managedBy);
							if (siteManagerEntity != null) {
								site.setInvSiteManager(siteManagerEntity);
							} else {
								site.setInvSiteManager(null);
								site.setManagedByName(null);
							}
						}

						if (sitePriority != null && !sitePriority.isEmpty()) {
							SitePriority priorityEntity = UcmdbServiceProvider.getInstance().getSitePriorityService().findByName(sitePriority);
							if (priorityEntity != null) {
								site.setInvSitePriority(priorityEntity);
							} else {
								site.setInvSitePriority(null);
								site.setSitePriorityName(null);
							}
						}

						if (siteCategory != null && !siteCategory.isEmpty()) {
							SiteCategory categoryEntity = UcmdbServiceProvider.getInstance().getSiteCategoryService().findByName(siteCategory);
							if (categoryEntity != null) {
								site.setInvSiteCategory(categoryEntity);
							} else {
								site.setSiteCategoryName(siteCategory);
								addError("ucmdb.error.handler.site.categoryNotFound", Category.UNKNOWN_CATEGORY, siteCategory, siteName);
							}
						}

						if (status != null && !status.isEmpty()) {
							com.nettom.ace.ucmdb.domain.model.NetStatus dataNetStatus = UcmdbServiceProvider.getInstance().getNetStatusService().findNetStatusByName(status);
							if (dataNetStatus != null) {
								site.setInvNetStatus(dataNetStatus);
							} else {
								site.setNetStatus(status);
								addError("ucmdb.error.handler.site.statusNotFound", Category.UNKNOWN_CATEGORY, status, siteName);
							}
						} else {
						}

						if (exchangeCode != null && !exchangeCode.isEmpty())
							site.setExchangeCode(exchangeCode);

						SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yy", Locale.ENGLISH);
						if (onAirStr != null && !onAirStr.isEmpty()) {
							try {
								Date onAir = sdf.parse(onAirStr);
								site.setOnAirDate(onAir);
							} catch (Exception e) {
								addError("ucmdb.error.handler.site.invalidDate.onAir", Category.UNKNOWN_CATEGORY, onAirStr, siteName);
							}
						}
						if (provisionedStr != null && !provisionedStr.isEmpty()) {
							try {
								Date prov = sdf.parse(provisionedStr);
								LocalDateTime provLdt = LocalDateTime.ofInstant(prov.toInstant(), ZoneId.systemDefault());
								site.setProvisionedDate(provLdt);
							} catch (Exception e) {
								addError("ucmdb.error.handler.site.invalidDate.provisioned", Category.UNKNOWN_CATEGORY, provisionedStr, siteName);
							}
						}
					} catch (Exception e) {
						addError(e.getMessage(), Category.UNKNOWN_CATEGORY);
					}

					valideLine.add(site);
				}
			} catch (Exception e) {
				System.out.print(e.getMessage());
			}
		}
	}
	
	
	@Override
	public void endDocument() {
	    List<InvSite> onlyHubSites = new ArrayList<InvSite>();
	    List<InvSite> hubSitesHavingParentHubSites = new ArrayList<InvSite>();
	    List<InvSite> sites = new ArrayList<InvSite>();
	    for (InvSite site : valideLine) {
	        try {
	            if (site.isHubSite() && (site.getParentHubSiteID() == null || site.getParentHubSiteID().isEmpty())) {
	                onlyHubSites.add(site);
	            } else if (site.isHubSite() && site.getParentHubSiteID() != null && !site.getParentHubSiteID().isEmpty()) {
	                hubSitesHavingParentHubSites.add(site);
	            }
	            
	            Double lat = site.getLatitude();
	            Double lng = site.getLongitude();
	            
//	          GKPoint point = transformToWGS84CoordSys(new GKPoint(lng,lat));
//	          site.setLongitude(point.getX());
//	          site.setLatitude(point.getY());
//	            
	            Object o = site.getDemarcationType();
	            CreateSiteParameters createSiteParameters = new CreateSiteParameters("", null);
	            if(o != null && o instanceof DemarcationTypeView)
	            {
	                DemarcationTypeView dt = (DemarcationTypeView) o;
	                createSiteParameters.setDemarcationType(dt.getClass().getSimpleName());
	                site.setDemarcationType(dt);
	            }
	            
	            map.put(site.getId(), createSiteParameters);
	            sites.add(site);
	            
	        } catch (Exception e) {
	            e.printStackTrace();
	            addError(e.getMessage(), Category.UNKNOWN_CATEGORY);
	        }
	    }
	    
	    hubSitesHavingParentHubSites = sortSiteByHubSite(hubSitesHavingParentHubSites);
	    if(valideLine.size() != 0)
	    {
	        importSites(onlyHubSites);
	        importSites(hubSitesHavingParentHubSites);
	        importSites(sites);
	    }
	    if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}
	
	
	
	
	private void importSites(List<InvSite> lineList) {
		// For Altitude Calculation
		List<Double[]> listCoords = new ArrayList<Double[]>();
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd.MM.yy", Locale.ENGLISH);
		for (int i = 0; i < lineList.size(); i++)
		{
			InvSite site = lineList.get(i);
			Double[] coords = new Double[] { site.getLongitude(), site.getLatitude() };
			listCoords.add(coords);
		}
		List<Layer> layers = null;
		try
		{
			layers = invSiteService.getLayerToCalculateAltitude(listCoords);
		}
		catch(Exception e1)
		{
			log.error(e1);
		}
		List<Short> altitudes = null;
		try
		{
//			performance issue: calculating altitudes is querying blobs from database and it is taking too long
//			altitudes = getAltitudesForCoords(listCoords, layers);
		}
		catch(Exception e1)
		{
			log.error(e1);
		}
		
		for (int i = 0; i < lineList.size(); i++)
		{
			InvSite site = lineList.get(i);
			if(site != null)
			{
				try
				{
					NpsZone zoneBean = null;	
					if(site.getZone() != null)
						zoneBean = zonesMap.get(site.getZone().getName());
					if(zoneBean == null && mandatoryZone)
						zoneBean = defaultZone;
					
					String zoneName = null;
					if(zoneBean != null)
						zoneName = zoneBean.getName();
					InvSite siteBean = UcmdbServiceProvider.getInstance().getInvSiteService().findByObjectIdAndVersionId(site.getObjectId(), versionId);
					if(siteBean == null)
					{
							short altitude = 0;
							String exchangeCode = site.getExchangeCode();
							if(altitudes != null && altitudes.size() > 0)
								altitude = altitudes.get(i);
							Object[] mwData = new Object[1];
							mwData[0] = altitude;
							CreateSiteParameters createSiteParameters = map.get(site.getId());
							InvSite addedObject = null;
							
							try {
								if(exchangeCode != null)
								{
									if(createSiteParameters == null)
										createSiteParameters = new CreateSiteParameters("", "");
									createSiteParameters.setExchangeCode(exchangeCode);
								}
								
								 invSiteService.saveSite(site, versionId);

							} 
							catch(UcmdbException e)
							{
								addError(e.getMessage(), e.getCat());
							}
							
						catch(NumberFormatException e)
						{
							addError(e.getMessage(),  Category.UNKNOWN_CATEGORY);
						}
						catch(Exception e)
						{
							addError(site.getObjectId() + ": " + e.getMessage(),  Category.UNKNOWN_CATEGORY);
						}
					}
					else
					{
						short altitude = 0;
						if(altitudes != null && altitudes.size() > 0)
							altitude = altitudes.get(i);
						Object[] mwData = new Object[1];
						mwData[0] = altitude;
						try
						{
							InvSite editedSite = UcmdbServiceProvider.getInstance().getInvSiteService().findByObjectIdAndVersionId(site.getObjectId(), versionId);
							SiteManager siteManager = null;
							if(site.getInvSiteManager() != null) {
								siteManager = UcmdbServiceProvider.getInstance().getSiteManagerService().findByName(site.getInvSiteManager().toString());
							}
							editedSite.setInvSiteManager(siteManager);
							
							SitePriority sitePriority = null;
							if(site.getInvSitePriority() != null) {
								sitePriority = UcmdbServiceProvider.getInstance().getSitePriorityService().findByName(site.getInvSitePriority().toString());
							}
							editedSite.setInvSitePriority(sitePriority);
							SiteCategory elementCategoryBean = null;
							
							if(site.getSiteCategory() != null)
							{    	String name = site.getSiteCategoryName();
									elementCategoryBean = UcmdbServiceProvider.getInstance().getSiteCategoryService().findByName(name);
							}
							editedSite.setInvSiteCategory(elementCategoryBean);
							
							if(site.getInvNetStatus() != null) {
								editedSite.setInvNetStatus(site.getInvNetStatus());
							} else {
								String netStatus = null;
								if(site.getNetStatus() != null ){
									netStatus = UcmdbServiceProvider.getInstance().getNetStatusService().findNetStatusNameById(site.getNetStatus());
								}
								else
									netStatus = getDefaultManual(PointElementType.Site);
								editedSite.setNetStatus(netStatus);
							}
							
							editedSite.setName(site.getName());
							editedSite.setAddress(site.getAddress());
							editedSite.setNpsZoneName(site.getNpsZoneName());
							editedSite.setOnAirDate(site.getOnAirDate());
							editedSite.setProvisionedDate(site.getProvisionedDate());
							editedSite.setElementNodeId(site.getElementNodeId());
							
							editedSite.setLongitude(site.getLongitude());
							editedSite.setLatitude(site.getLatitude());
							
							editedSite.setHubSite(site.isHubSite());
							editedSite.setParentHubSiteID(site.getParentHubSiteID());
							
							editedSite.setExchangeCode(site.getExchangeCode());
							editedSite.setDemarcationType(site.getDemarcationType());
							
							invSiteService.saveSite(editedSite, versionId);
						}
						catch(Exception e)
						{
							addError(site.getObjectId() + ": " + e.getMessage(),  Category.UNKNOWN_CATEGORY);
						}
					}
				}
				catch(Exception e)
				{
					e.printStackTrace();
					log.error(e);
				}
			}
		}
	}
	
	
		
private List<InvSite> sortSiteByHubSite(List<InvSite> sites) {
		
		Collections.sort(sites, new Comparator<Object>() {
			public int compare(Object o1, Object o2) {
				Site s1 = (Site) o1;
				Site s2 = (Site) o2;
				// String[] data1 = getHubSiteData((List<String>) o1);
				Boolean isHubsite1 = s1.isHubSite();
				String parentHubSiteid1 = s1.getParentHubSiteID();
				String siteId1 = s1.getObjectId();
				// String[] data2 = getHubSiteData((List<String>) o2);
				Boolean isHubsite2 = s2.isHubSite();
				String parentHubSiteid2 = s2.getParentHubSiteID();
				String siteId2 = s2.getObjectId();
				
				// If both sites are not hub sites, the order doesn't matter
				if(!isHubsite1 && !isHubsite2)
				{
					return 0;
				}
				// If site1 is hub site and site2 is not, add the hubsite site1 first
				else if(isHubsite1 && !isHubsite2)
				{
					return -1;
				}
				// If site1 is hub site and site2 is not, add the hubsite site2 first
				else if(!isHubsite1 && isHubsite2)
				{
					return +1;
				}
				// If both sites are hubsites we have to check if one site is hub of the other.
				else if(isHubsite1 && isHubsite2 && (siteId1.equalsIgnoreCase(parentHubSiteid2)))
				{
					return -1;
				}
				else if(isHubsite1 && isHubsite2 && (siteId2.equalsIgnoreCase(parentHubSiteid1)))
				{
					return +1;
				}
				else
				{
					return 0;
				}
			}
			
			private String[] getHubSiteData(List<String> o1) {
				String[] results = new String[3];
				results[0] = o1.get(7) == null ? "" : o1.get(7);
				results[1] = o1.get(9);
				results[2] = o1.get(0);
				return results;
			}
			
		});
		return sites;
	}

public void testSite(String id, String name, String versionId) throws UcmdbException {
		
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.site.missing.data", name);
		boolean added = true;
		
		if(name == null || name.trim().isEmpty() || id == null || id.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		
		if(UcmdbServiceProvider.getInstance().getSiteService().siteExist(versionId, name, id))
		{
			message += UcmdbI18nManager.getTextParam("ucmdb.error.handler.site.alreadyExist", id, name);
			cat = Category.SITE_ALREADY_EXIST;
			added = false;
		}
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.site.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(id != null && id.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.site.id.less.characters");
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


private boolean testSiteLocation(String siteName, String siteId, String longitude, String latitude, List<String> location, StringBuffer message) {
	
	boolean falseData = false;
	double longitudeValue = 0;
	double latitudeValue = 0;
	
	boolean isSameError = false;
	if(locationFormatDMS)
	{
		// NE SW stuff
		if(longitude.contains("N") || longitude.contains("S") || longitude.contains("E") || longitude.contains("W"))
		{
			try
			{
				Degrees.parse(longitude);
			}
			catch(Exception e)
			{
				message.append(I18nManager.getText("ucmdb.exception.site.notFound"));
				addError("ucmdb.error.handler.site.not.exist",
				        Category.UNFORMATTED_LONGI_LATI, siteId);
				falseData = true;
			}
		}
		else if(!longitude.contains("ï¿½ ") || !longitude.contains("'") || !longitude.contains("''"))
		{
			message.append(I18nManager.getText("ucmdb.exception.site.notFound"));
			addError("ucmdb.error.handler.site.not.exist", Category.UNFORMATTED_LONGI_LATI, siteId);
			falseData = true;
		}
		if(latitude.contains("N") || latitude.contains("S") || latitude.contains("E") || latitude.contains("W"))
		{
			try
			{
				Degrees.parse(latitude);
			}
			catch(Exception e)
			{
				if(!falseData)
					message.append(I18nManager.getText("ucmdb.exception.site.notFound"));
				addError("ucmdb.error.handler.site.not.exist",  
				        Category.UNFORMATTED_LONGI_LATI, siteId);
				falseData = true;
			}
		}
		else if(!latitude.contains("ï¿½ ") || !latitude.contains("'") || !latitude.contains("''"))
		{
			if(!falseData)
				message.append(I18nManager.getText("ucmdb.exception.site.notFound"));
			addError("ucmdb.error.handler.site.not.exist" , Category.UNFORMATTED_LONGI_LATI, siteId);
			falseData = true;
		}
		if(!falseData)
		{
			
			if(longitude.contains("N") || longitude.contains("S") || longitude.contains("E") || longitude.contains("W"))
			{
				try
				{
					longitudeValue = Degrees.parse(longitude);
				}
				catch(Exception e)
				{
					message.append(I18nManager.getText("ucmdb.exception.site.notFound"));
					addError("ucmdb.error.handler.site.not.exist",
					        Category.UNFORMATTED_LONGI_LATI,siteId);
					falseData = true;
				}
			}
			else
			{
				try
				{
					String[] firstPart = longitude.split("ï¿½");
					String degree = firstPart[0].trim();
					String[] secondPart = firstPart[1].split("'");
					String minute = secondPart[0].trim();
					String second = secondPart[1].trim();
					longitudeValue = MathematicalUtils.convertToDd(Integer.valueOf(degree), Integer.valueOf(minute), Double.valueOf(second));
					
				}
				catch(Exception e)
				{
					message.append(I18nManager.getText("ucmdb.exception.site.notFound"));
					addError("ucmdb.error.handler.site.not.exist",
					        Category.UNFORMATTED_LONGI_LATI,siteId);
					falseData = true;
				}
			}
			if(latitude.contains("N") || latitude.contains("S") || latitude.contains("E") || latitude.contains("W"))
			{
				try
				{
					latitudeValue = Degrees.parse(latitude);
				}
				catch(Exception e)
				{
					if(!falseData)
						message.append(I18nManager.getText("ucmdb.exception.site.notFound"));
					addError("ucmdb.error.handler.site.not.exist",
					        Category.UNFORMATTED_LONGI_LATI,siteId);
					falseData = true;
				}
			}
			else
			{
				try
				{
					String[] firstPart = latitude.split("ï¿½");
					String degree = firstPart[0].trim();
					String[] secondPart = firstPart[1].split("'");
					String minute = secondPart[0].trim();
					String second = secondPart[1];
					latitudeValue = MathematicalUtils.convertToDd(Integer.valueOf(degree), Integer.valueOf(minute), Double.valueOf(second));
					
				}
				catch(Exception e)
				{
					if(!falseData)
						message.append(I18nManager.getText("ucmdb.exception.site.notFound"));
					addError("ucmdb.error.handler.site.not.exist",Category.UNFORMATTED_LONGI_LATI,siteId);
					falseData = true;
				}
			}
		}
	}
	else
	{
		
		try
		{
			longitudeValue = Double.valueOf(longitude);
		}
		catch(Exception e)
		{
			message.append(I18nManager.getText("ucmdb.exception.site.notFound"));
			addError("ucmdb.error.handler.site.not.exist", Category.UNFORMATTED_LONGI_LATI,siteId);
			falseData = true;
		}
		try
		{
			latitudeValue = Double.valueOf(latitude);
		}
		catch(Exception e)
		{
			if(!falseData)
				message.append(I18nManager.getText("ucmdb.exception.site.notFound"));
			addError("ucmdb.error.handler.site.not.exist", Category.UNFORMATTED_LONGI_LATI,siteId);
			falseData = true;
		}
		
	}
	GKPoint point = new GKPoint(longitudeValue, latitudeValue);
	point = transformToWGS84CoordSys(point);
	location.add(point.getX() + "");
	location.add(point.getY() + "");
	if(falseData)
		return false;
	
	return true;
}

private GKPoint transformToWGS84CoordSys(GKPoint lonLatCoordinate) {
	GKICoordinateSystem coorSysDest = GKCoordSysWarehouse.getGeographicCoordinateSystem("geo_wgs84");
	GKICoordinateSystem coorSysSrc = null;
	coorSysSrc = GKCoordSysWarehouse.getGeographicCoordinateSystem(coordSysName);
	if(coorSysSrc == null)
		coorSysSrc = GKCoordSysWarehouse.getProjectedCoordinateSystem(coordSysName);
	GKICoordinateTransform coorTr = GKCoordinateTransformFactory.defaultFactory.createFromCoordinateSystems(coorSysSrc, coorSysDest);
	coorTr.getMathTransform().transform(lonLatCoordinate);
	return lonLatCoordinate;
}
}