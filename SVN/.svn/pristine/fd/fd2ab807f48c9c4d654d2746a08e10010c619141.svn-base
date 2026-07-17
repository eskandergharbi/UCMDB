package com.nettom.ace.ucmdb.domain.service.vlan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.threeg.NodeB;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QLogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.vlan.QReservedVlan;
import com.nettom.ace.ucmdb.domain.model.vlan.ReservedVlan;
import com.nettom.ace.ucmdb.domain.model.vlan.Vlan;
import com.nettom.ace.ucmdb.domain.repository.vlan.ReservedVlanRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.domain.service.VersionService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class ReservedVlanService extends UcmdbGenericEntityService<ReservedVlan, String, ReservedVlanRepository> {

	public ReservedVlan findByVersionIdAndId(String versionId, String id) {
		return getRepository().findByVersionIdAndId(versionId, id).orElse(null);
	}

	public void saveReservedVlan(List<ReservedVlan> reservedVlans, List<Integer> vlanTagsSet, String versionId)
			throws UcmdbException {
		VersionService versionService = UcmdbServiceProvider.getInstance().getVersionService();

		deleteReservedVlans(vlanTagsSet, versionId);

		// used for performance to avoid search same nodeId more than once
		Map<String/* node Id */, Map<Integer/* Vlan Tag */, List<NepObject>>> cacheMap = new HashMap<String, Map<Integer, List<NepObject>>>();

		StringBuffer buffer = new StringBuffer();

		for (ReservedVlan nodeReservedTo : reservedVlans) {
			boolean isOld = true;
			ReservedVlan newNodeResrvedTo = nodeReservedTo.getId() == null ? null
					: findByVersionIdAndId(versionId, nodeReservedTo.getId());
			if (newNodeResrvedTo == null) {
				isOld = false;
				newNodeResrvedTo = nodeReservedTo;
				newNodeResrvedTo.setId(getIdStatic());
			}

			try {

				String nodeId = nodeReservedTo.getNodeId();

				Integer vlanTag = 0;

				Vlan vlan_ = UcmdbServiceProvider.getInstance().getVlanService().loadById(nodeReservedTo.getVlan());

				if (vlan_ != null && vlan_.getId() != null)
					vlanTag = vlan_.getVlanTag();

				// check if node is already exists
				TelecomNodeBean<?> telecomNodeBean = getTelecomNodeBeanServerInstance(nodeId, versionId,
						versionService);

				checkVlanValidity(versionId, nodeId, vlanTag, cacheMap);

				// Check if VLAN is already exists
				Vlan vlan = getVlanServerInstance(vlanTag, versionId);

				checkReservedVlanValidity(nodeReservedTo, newNodeResrvedTo, telecomNodeBean, versionId, versionService);

				newNodeResrvedTo.setVlan(vlan.getId());

				newNodeResrvedTo.setDescription(vlan.getDescription());

				if (isOld)
					newNodeResrvedTo.copy(nodeReservedTo);

				newNodeResrvedTo.setVersionId(versionId);
				save(newNodeResrvedTo);

			} catch (UcmdbException e) {
				buffer.append(e.getMessage() + "\n");
			}
		}

//		if (!getErrorList().isEmpty() && getErrorList().size() > 0)
//			ucmdbErrorImportLineService.saveAll(getErrorList());
//		if (buffer.length() > 0)
//			throw new NptWarning(
//					"Some Vlans  cannot assigned because is already connect to interface : \n" + buffer.toString(),
//					"Warning");
	}

	private void deleteReservedVlans(List<Integer> vlanTagsSet, String versionId) {

		if (vlanTagsSet == null)
			return;

		Iterator<ReservedVlan> iter = findAnyMatching(QReservedVlan.reservedVlan.versionId.eq(versionId)).iterator();

		while (iter.hasNext()) {

			ReservedVlan reservedToDelete = iter.next();

			Vlan vlan = UcmdbServiceProvider.getInstance().getVlanService().loadById(reservedToDelete.getVlan());

			if (vlanTagsSet.contains(vlan.getVlanTag())) {
				iter.remove();
				deleteById(reservedToDelete.getId());
			}
		}
	}

	private void checkVlanValidity(String versionId, String nodeId, Integer vlanTag,
			Map<String, Map<Integer, List<NepObject>>> cacheMap) throws UcmdbException {
		Map<Integer/* Vlan Tag */, List<NepObject>> interfacesMap = cacheMap.get(nodeId);
		if (interfacesMap == null) {
			interfacesMap = findUsedVlanAtNode(versionId, nodeId);
			cacheMap.put(nodeId, interfacesMap);
		}

		List<NepObject> interfaces = interfacesMap.get(vlanTag);
		if (interfaces != null && !interfaces.isEmpty())
			throw new UcmdbException("\" " + vlanTag + "\" is already connected \n");
	}

	public Map<Integer/* Vlan Tag */, List<NepObject>/* list contains nodeinterface and subinetrface */> findUsedVlanAtNode(
			String versionId, String nodeId) {

		TelecomNodeBean<?> telecomNodeBean = versionService.getTelecomNode(versionId, nodeId, false);

		Map<Integer/* Vlan Tag */, List<NepObject>/* list contains nodeinterface and subinetrface */> usedVlanMap = new HashMap<Integer, List<NepObject>>();

		if (telecomNodeBean == null)
			return usedVlanMap;

		for (NodeInterfaceBean nodeInterfaceBean : UcmdbServiceProvider.getInstance().getNodeInterfaceService()
				.getNodeInterfacesList(telecomNodeBean)) {
			fillData(versionId, nodeInterfaceBean.getVlanId(), usedVlanMap, nodeInterfaceBean.getNodeInterface());

			for (SubInterface subInterface : nodeInterfaceBean.getSubInterfaces())
				fillData(versionId, subInterface.getVlanId(), usedVlanMap, subInterface);
		}

		for (LogicalInterface logicalInterface : UcmdbServiceProvider.getInstance().getLogicalInterfaceService()
				.findAnyMatching(QLogicalInterface.logicalInterface.versionId.eq(versionId)
						.and(QLogicalInterface.logicalInterface.nodeId.eq(telecomNodeBean.getID_NPT()))))
			fillData(versionId, logicalInterface.getVlanId(), usedVlanMap, logicalInterface);

		if (telecomNodeBean instanceof NodeB) {
			if (((NodeB) telecomNodeBean).getNodeBVLANId() != null)
				fillData(versionId, ((NodeB) telecomNodeBean).getNodeBVLANId().toString(), usedVlanMap,
						telecomNodeBean.getNptView());
		}
		return usedVlanMap;
	}

	public static Vlan getVlanServerInstance(Integer vlanTag, String versionId) throws UcmdbException {
		Vlan vlan = UcmdbServiceProvider.getInstance().getVlanService().findByVersionIdAndVlanTag(versionId, vlanTag);
		if (vlan == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.noLongerExist", "Vlan"));
		return vlan;
	}

	private void checkReservedVlanValidity(ReservedVlan nodeReservedTo, ReservedVlan newNodeResrvedTo,
			TelecomNodeBean<?> telecomNodeBean, String versionId, VersionService versionService) throws UcmdbException {
		// Check if site is already exists
		Site site = getSiteServerInstance(telecomNodeBean.getSite(), versionId, versionService);

		NpsZone zone = null;
		// Check if zone is already exists
		if (nodeReservedTo.getZone() != null) {
			NpsZone zoneBean = getZoneServerInstance(nodeReservedTo.getZone(), versionId, versionService);
			if (zoneBean != null)
				zone = zoneBean;
		}

		newNodeResrvedTo.setSite(site.getNptView().getId());
		if (zone != null && zone.getId() != null)
			newNodeResrvedTo.setZone(zone.getId());
	}

	public static Site getSiteServerInstance(String siteId, String versionId, VersionService versionService)
			throws UcmdbException {
		Site siteBean = versionService.getSite(versionId, siteId);
		if (siteBean == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.noLongerExist", "Site"));
		return siteBean;
	}

	public static NpsZone getZoneServerInstance(String zoneId, String versionId, VersionService versionService)
			throws UcmdbException {
		NpsZone zone = versionService.getNpsZone(versionId, zoneId);
		if (zone == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.noLongerExist", "Zone"));
		return zone;
	}

	public static TelecomNodeBean<?> getTelecomNodeBeanServerInstance(String nodeId, String versionId,
			VersionService versionService) throws UcmdbException {
		TelecomNodeBean<?> telecomNodeBean = versionService.getTelecomNode(versionId, nodeId, false);
		if (telecomNodeBean == null)
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.noLongerExist", "telecom Node Bean"));
		return telecomNodeBean;
	}

	private void fillData(String versionId, String subVlanId, Map<Integer, List<NepObject>> map, NepObject nepObject) {
		if (subVlanId != null) {
			try {
				Integer vlanTag = Integer.parseInt(subVlanId);

				List<NepObject> list = map.get(vlanTag);

				if (list == null) {
					list = new ArrayList<NepObject>();
					map.put(vlanTag, list);
				}

				list.add(nepObject);
			} catch (Exception e) {
				System.out.println(e.getMessage());
			}
		}
	}

	
	
	public List<ReservedVlan> findByNodeIdAndVersionId(String nodeId, String versionId) {
		return getRepository().findByNodeIdAndVersionId(nodeId, versionId);
	}

	public boolean isVlanTagEqual(Vlan vlan, Integer vlanTag) {
		return vlan.getVlanTag().intValue() == vlanTag.intValue();
	}

	public void overRideReservedVlans(Integer vlanTag, String nodeId, String versionId) {
		if (nodeId == null || vlanTag == null)
			return;

		// use iterator to delete data from map directly
		Iterator<ReservedVlan> iter = findAnyMatching(QReservedVlan.reservedVlan.versionId.eq(versionId)).iterator();

		while (iter.hasNext()) {
			ReservedVlan reservedToDelete = iter.next();

			Vlan vlan = null;
			if (reservedToDelete.getVlan() != null)
				vlan = UcmdbServiceProvider.getInstance().getVlanService().loadById(reservedToDelete.getVlan());

			if (vlan != null)
				if (isVlanTagEqual(vlan, vlanTag) && reservedToDelete.getNodeId().equals(nodeId)) {
					iter.remove();

//					getAddPersister().removeReservedVlan(reservedToDelete.getId());
//					getDeletePersister().addReservedVlan(reservedToDelete);

					delete(reservedToDelete);
				}
		}
	}

}
