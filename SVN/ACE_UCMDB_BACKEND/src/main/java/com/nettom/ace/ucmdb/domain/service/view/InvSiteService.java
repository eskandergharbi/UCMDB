package com.nettom.ace.ucmdb.domain.service.view;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.catalog.DemarcationTypeView;
import com.nettom.ace.ucmdb.domain.model.network.Layer;
import com.nettom.ace.ucmdb.domain.model.network.QBattery;
import com.nettom.ace.ucmdb.domain.model.network.QGenerator;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.SpliceModule;
import com.nettom.ace.ucmdb.domain.model.network.zone.AreaLevel;
import com.nettom.ace.ucmdb.domain.model.preferences.NepGeneralPreferences;
import com.nettom.ace.ucmdb.domain.model.preferences.NepGeneralPreferences.PreferencesType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLink;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvTransmissionLink;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.model.view.site.QInvSite;
import com.nettom.ace.ucmdb.domain.repository.view.InvSiteRepository;
import com.nettom.ace.ucmdb.domain.service.BatteryService;
import com.nettom.ace.ucmdb.domain.service.GeneratorService;
import com.nettom.ace.ucmdb.domain.service.NepGeneralPreferencesService;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;
import com.nettom.ace.ucmdb.domain.service.NpsZoneService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.DemarcationTypeViewService;
import com.nettom.ace.ucmdb.domain.service.network.SpliceModuleService;
import com.nettom.ace.ucmdb.domain.validation.BeanValidation;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;

@Service
public class InvSiteService extends NetworkElementService<InvSite, String, InvSiteRepository> {

	@Autowired
	private SiteService siteService;
	@Autowired
	private SpliceModuleService spliceModuleService;
	@Autowired
	private NepGeneralPreferencesService nepGeneralPreferencesService;
	@Autowired
	private NpsZoneService npsZoneService;
	@Autowired
	private DemarcationTypeViewService demarcationTypeViewService;
	@Autowired
	private InvTransmissionLinkService invtransmissionLinkService;
	@Autowired
	private InvNetworkElementService invNetworkElementService;
	@Autowired
	private BatteryService batteryService;
	@Autowired
	private GeneratorService generatorService;

	public List<InvSite> getHubSiteChildrens(String hubSiteId, String versionId) {

		InvSite hubSite = loadById(hubSiteId);
		if (hubSite == null)
			return new ArrayList<>();

		return getRepository().findByParentHubSiteIDAndVersionId(hubSiteId, versionId);

	}

	@Transactional
	public void saveSite(InvSite invSite, String versionId) throws UcmdbException {
		if (invSite == null)
			throw new RuntimeException(UcmdbI18nManager.getTextParam("exception.mandatory.field.is.missing", "Site"));

		Site site = null;
		if (invSite.getId() != null) {
			site = siteService.loadById(invSite.getId());
			if (site == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Site"));
			}
		} else {
			site = new Site(getIdStatic());
		}
		siteService.validateObjectId(invSite.getId(), invSite.getObjectId(), versionId);
		siteService.validateName(invSite.getId(), invSite.getName(), versionId);
		List<SpliceModule> spliceModules = spliceModuleService.getSpliceModulesOnSite(versionId, invSite.getId());
		for (SpliceModule spliceModule : spliceModules)
		{
			spliceModule.setName(spliceModule.getName().replace(site.getName(), invSite.getName()));
			spliceModuleService.save(spliceModule);
		}
		site.setName(invSite.getName().trim().replaceAll(" ", "").toUpperCase());
		site.setObjectId(invSite.getObjectId());
		if(invSite.getInvNetStatus()!=null)
			netStatusService.setStatus(site, invSite.getInvNetStatus(), invSite.getProvisionedDate());

		site.setLatitude(invSite.getLatitude());
		site.setLongitude(invSite.getLongitude());
		if (invSite.getAddress().length() > 255) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.node.address.less.characters", "Site"));
		}
		site.setAddress(invSite.getAddress());
		if (invSite.getInvSubNetStatus() != null)
			site.setSubNetStatus(invSite.getInvSubNetStatus().getId());
		site.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		site.setElementNodeId(invSite.getElementNodeId());
		site.setZone(invSite.getZoneId());
		site.setA1(invSite.getA1());
		site.setDemarcationType(invSite.getDemarcationTypeId());
		site.setVersionId(versionId);
		if(invSite.getId()!=null) {
			// site can be changed to hole or pole if it does not contain Nodes
			// or Trlinks coming
			String oldDemarcationPointType = site.getDemarcationType();

			DemarcationTypeView newDemarcationPointType = null;

			try
			{
				if(invSite.getDemarcationTypeId()==null)
					newDemarcationPointType = null;
				else
					newDemarcationPointType = demarcationTypeViewService.loadById(invSite.getDemarcationTypeId());
			}
			catch(IllegalArgumentException e)
			{
				newDemarcationPointType = null;
			}
			if(oldDemarcationPointType == null)
			{
				if(newDemarcationPointType != null)
				{
					// not allowed if it has trlinks or nodes
					long nodesCountOnSite = getNodesCountOnSite(versionId, invSite.getId());
					if(nodesCountOnSite > 0)
					{
						throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.site.cannot.converted.holds.nodes", newDemarcationPointType.toString(), nodesCountOnSite));
					}
					else
					{
						InvTransmissionLink atrlink = invtransmissionLinkService
								.findAnyMatching(
										QInvTransmissionLink.invTransmissionLink.versionId
										.eq(versionId).and(
												QInvTransmissionLink.invTransmissionLink.fromSiteId.eq(site.getID_NPT())
												.or(QInvTransmissionLink.invTransmissionLink.toSiteId.eq(site.getID_NPT()))))
								.stream()
								.findFirst().orElse(null);
						if(atrlink!=null)

							throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.site.cannot.converted.holds.nodes", newDemarcationPointType.toString(), atrlink.getName()));



					}
				}
			}
		}

		/*if(invSite.isMw()) {
			if(invSite.getD1()!=null)
				site.setD1(invSite.getD1());
			if(invSite.getD2()!=null)
				site.setD2(invSite.getD2());
			if(invSite.getS2()!=null)
				site.setS2(invSite.getS2());
			if(invSite.getS4()!=null)
				site.setS4(invSite.getS4());
			if(invSite.getType() != null)
				site.setType(invSite.getType() );
			if(invSite.getElementtype() != null)
				site.setElementtype(invSite.getElementtype());
			if(invSite.getRegionType() != null)
				site.setRegionType(invSite.getRegionType());
			if(invSite.getLocowner() != null)
				site.setLocowner(invSite.getLocowner());
			if(invSite.getTowerHeight() != null)
				site.setTowerHeight(invSite.getTowerHeight());
			if(invSite.getBuildingHeight() != null)
				site.setBuildingHeight(invSite.getBuildingHeight());
			if(invSite.getAntheight() != null)
				site.setAntheight(invSite.getAntheight());


		}else {
			// For Altitude Calculation
			List<Double[]> coords = new ArrayList<Double[]>();
			coords.add(new Double[] { Double.valueOf(site.getLongitude()), Double.valueOf(site.getLatitude()) });
			List<Layer> layers = getLayerToCalculateAltitude(coords);

			List<Short> altitudes = null;
			try
			{
				List<Double[]> listCoords = new ArrayList<Double[]>();
				listCoords.add(new Double[] { Double.valueOf(site.getLongitude()), Double.valueOf(site.getLatitude()) });
				altitudes = getAltitudesForCoords(listCoords, layers);
			}
			catch(Exception e)
			{
				throw new UcmdbException(e.getMessage());
			}
			short altitude = 0;
			if(altitudes != null && altitudes.size() > 0)
				site.setA1(String.valueOf(altitude));
		}*/
		if(site.getZone() == null)
			setMandatoryZone(site);
		if(invSite.getElementState()!=null)
			site.setElementState(invSite.getElementState());
		siteService.save(site);

	}
	private long getNodesCountOnSite(String versionId, String id) {
		// TODO Auto-generated method stub
		long res = invNetworkElementService.countAnyMatching(QInvNetworkElement.invNetworkElement.siteId.eq(id)
				.and(QInvNetworkElement.invNetworkElement.versionId.eq(versionId)));
		res += batteryService.countAnyMatching(QBattery.battery.site.eq(id)
				.and(QBattery.battery.versionId.eq(versionId)));
		res += generatorService.countAnyMatching(QGenerator.generator.site.eq(id)
				.and(QGenerator.generator.versionId.eq(versionId)));
		return res;
	}

	private void setMandatoryZone(Site site) throws UcmdbException {
		boolean mandatory = false;
		NepGeneralPreferences pref = nepGeneralPreferencesService.findByPreferencesType(PreferencesType.setZoneMandatoryToSite);
		if(pref != null)
			mandatory = BeanValidation.toBoolean(pref.getPreferencesValue());
		if(mandatory)
			site.setZone(npsZoneService.getDefaultZone().getId());
		else
			site.setZone(null);
	}
	private List<Short> getAltitudesForCoords(List<Double[]> listCoords, List<Layer> layers) {
		// TODO Auto-generated method stub
		return null;
	}

	public List<Layer> getLayerToCalculateAltitude(List<Double[]> coords) {
		// TODO Auto-generated method stub
		return null;
	}

	public List<InvSite> findAllByVersionId(String versionId) {
		return getRepository().findAllByVersionId(versionId);
	}
	public void testSite(String objectId, String name, String zone,String level1, String level2,List<AreaLevel> areaLevels, String versionId) throws UcmdbException {
		StringBuffer message = new StringBuffer();
		try
		{
			testSite(objectId, name, versionId);
		}
		catch(UcmdbException e)
		{
			message.append(e.getMessage());
		}

		npsZoneService.testSiteRegions(zone, level1, level2, areaLevels);

		if(message.length() > 0)
		{
			UcmdbException e = new UcmdbException(message.toString());
			throw e;
		}
	}
	public void testSite(String objectId, String name, String versionId) throws UcmdbException {

		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("exception.site.missing.data", name);
		boolean added = true;

		if(name == null || name.trim().isEmpty() || objectId == null || objectId.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("exception.node.fillNameAndId");
			added = false;
		}

		if(siteExist(versionId, name, objectId))
		{
			message += UcmdbI18nManager.getTextParam("error.handler.site.alreadyExist", objectId, name);
			added = false;
		}
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("exception.site.name.less.characters");
			added = false;
		}
		if(objectId != null && objectId.length() > 100)
		{
			message = UcmdbI18nManager.getText("exception.site.id.less.characters");
			added = false;
		}
		if(!added)
		{
			UcmdbException e = new UcmdbException(message);
			throw e;
		}

	}

	private boolean siteExist(String versionId, String name, String objectId) {
		return !findAnyMatching(QInvSite.invSite.versionId.eq(versionId).and(QInvSite.invSite.name.eq(name))
				.and(QInvSite.invSite.objectId.eq(objectId))).isEmpty();
	}
	
	public InvSite findByIdAndVersionId(String id, String versionId) {
		return getRepository().findByIdAndVersionId(id, versionId).orElse(null);
	}
	
	public InvSite findSiteByName(String name, String versionId) {
		return getRepository().findByNameAndVersionId(name, versionId);
	}
	
	public InvSite findByObjectIdAndVersionId(String ObjectId, String versionId) {
		return getRepository().findByObjectIdAndVersionId(ObjectId, versionId);
	}
	
	public List<InvSite> findByIdsAndVersiondId(Collection<String> ids, String versionId){
		return findAnyMatching(QInvSite.invSite.versionId.eq(versionId).and(QInvSite.invSite.id.in(ids)));
	}
}
