package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.QVrf;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.Vrf;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VrfStatus;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.VpnRouterInstance;
import com.nettom.ace.ucmdb.domain.model.network.LightVPNRouterInstance;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.repository.version.VrfRepository;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class VrfService extends FollowedEntityService<Vrf, String, VrfRepository> {

	@Autowired
	private VpnService vpnService;
	@Autowired
	private VlanService vlanService;

	public List<Vrf> findByVersionIdAndVrfId(String versionId, String vpnId) {
		return getRepository().findByVersionIdAndId(versionId, vpnId);
	}

	public Vrf findByNepInterfaceIdAndVersionIdAndVrfId(String nepInterfaceId, String versionId, String vrfId) {
		return getRepository().findByNepInterfaceIdAndVersionIdAndId(nepInterfaceId, versionId, vrfId);
	}

	public Vrf findByNepInterfaceIdAndVersionIdAndVpnId(String nepInterfaceId, String versionId, String vpnId) {
		return getRepository().findByNepInterfaceIdAndVersionIdAndVpn(nepInterfaceId, versionId, vpnId).orElse(null);
	}

	public void removeAllVrf(String nepInterfaceId, String versionId) throws UcmdbException {
		if (nepInterfaceId == null || nepInterfaceId.isEmpty()) {
			UcmdbException e = new UcmdbException("exception.ipInterfaceProtocol.nepInterfaceId.notNull");
			// e.setCat(Category.MUST_BE_NOT_NULL);
			throw e;
		}

		Collection<Vrf> vrfList = new ArrayList<Vrf>();
		Collection<Vrf> savedVrf = findByVersionIdAndVrfId(versionId, nepInterfaceId);

		if (savedVrf == null || savedVrf.size() == 0)
			return;

		for (Vrf vrf : savedVrf) {
			vrfList.add(vrf);
		}

		for (Vrf vrf : vrfList) {
			try {
				deleteVrf(nepInterfaceId, vrf.getId(), versionId);
			} catch (UcmdbException e) {
				// log.error(e.getMessage());
			}
		}
	}

	public void deleteVrf(String nepInterfaceId, String vrfId, String versionId) throws UcmdbException {

		Vrf vrf = findByNepInterfaceIdAndVersionIdAndVrfId(versionId, vrfId, nepInterfaceId);
		String vpnId = vrf.getVpn();
		delete(vrf);
		// VersionUpdateManager.getInstance().removeVrf(versionId, vrf);
		// getDeletePersister().addIpInterfaceProtocol(vrf);
		// getAddPersister().removeIpInterfaceProtocol(vrf.getId());
		setVrfStatus(vpnId, false, versionId);
	}

	public void setVrfStatus(String vpnId, boolean isUsed, String versionId) {
		if (vpnId == null)
			return;
		if (!isUsed) {
			boolean vpnIsUsed = false;
			Collection<Vrf> vrfsList = findByVersionIdAndVrfId(versionId, vpnId);
			for (Vrf vrf1 : vrfsList)
				if (vpnId.equals(vrf1.getVpn()))
					vpnIsUsed = true;

			List<LogicalInterface> logicalInterfaces = UcmdbServiceProvider.getInstance().getLogicalInterfaceService()
					.findByNodeIdAndVersionId(vpnId, versionId);
			for (LogicalInterface logicalInterface : logicalInterfaces) {
				if (logicalInterface.getVrf() != null && logicalInterface.getVrf().equals(vpnId))
					vpnIsUsed = true;
			}
			if (!vpnIsUsed) {

				Vpn vpnBean = vpnService.findByVersionIdAndVpnId(versionId, vpnId);
				if (vpnBean != null) {
					vpnBean.setVrfStatus(VrfStatus.Free);
					/*
					 * getAddPersister().addVpn(vpnBean);
					 * VersionUpdateManager.getInstance().addVpn(versionId, vpnBean);
					 */
				}
			}
		} else {
			Vpn vpn = vpnService.findByVersionIdAndVpnId(versionId, vpnId);
			vpn.setVrfStatus(VrfStatus.UsedByNetwork);
			/*
			 * getAddPersister().addVpn(vpn);
			 * VersionUpdateManager.getInstance().addVpn(versionId, vpn);
			 */
		}
	}

	public Collection<Vrf> findByVersionIdAndNepInterfaceId(String nepInterfaceId, String versionId) {
		return getRepository().findByVersionIdAndNepInterfaceId(nepInterfaceId, versionId);
	}

	public Vrf saveVrf(String nepInterfaceId, String parentInterfaceId, Long vlanId, String vpnId,
			boolean isAutoImporter, String versionId) throws UcmdbException {
		Category cat = null;
		String errorMessage = "";

		try {
			versionService.validateIpInterfaceProtocol(nepInterfaceId, parentInterfaceId, vlanId, null, false, null,
					versionId);
		} catch (UcmdbException e) {
//			log.error(e.getMessage());
			errorMessage = e.getMessage();
		}

		Object srcInterface = null;

		if (parentInterfaceId == null) {
			srcInterface = versionService.getNodeInterfaceBean(versionId, nepInterfaceId);
			if (srcInterface == null) {
				srcInterface = UcmdbServiceProvider.getInstance().getLogicalInterfaceService()
						.findByIdAndVersionId(nepInterfaceId, versionId);

				if (srcInterface == null)
					errorMessage += "\nVrf on logical interface should be saved with the interface itself ";
			}
		}

		Vpn vpn = null;

		if (vpnId == null) {
			errorMessage += UcmdbI18nManager.getText("exception.ipInterfaceProtocol.vpnId.notNull");
			cat = Category.MUST_BE_NOT_NULL;
		} else {
			vpn = vpnService.findByVersionIdAndVpnId(versionId, vpnId);
			if (vpn == null) {
				errorMessage += UcmdbI18nManager.getText("exception.vpn.notFound");
				cat = Category.MISSING_NETWORK_ELEMENT;
			}
		}

		if (VrfStatus.Reserved.equals(vpn.getVrfStatus()) && !isAutoImporter) {
			errorMessage += UcmdbI18nManager.getTextParam("exception.vpn.reserved", vpn.getName());
			cat = Category.Is_RESERVED;
		}

		if (!errorMessage.isEmpty()) {
			UcmdbException e = new UcmdbException(errorMessage);
			e.setCat(cat);
			throw e;
		}

		setVrfStatus(vpnId, true, versionId);

		Vrf vrf = findByNepInterfaceIdAndVersionIdAndVpnId(nepInterfaceId, versionId, vpnId);

		if (vrf == null) {
			vrf = new Vrf(getIdStatic());
			vrf.setNepInterfaceId(nepInterfaceId);
			vrf.setVpn(vpn.getId());
			vrf.setVersionId(versionId);
		}

		vlanService.saveVlanForNepObject(vrf.getVlanId() == null ? null : vrf.getVlanId().toString(),
				vlanId == null ? null : vlanId.toString(), vrf.getId(), versionId);
		vrf.setParentInterfaceId(parentInterfaceId);
		vrf.setVlanId(vlanId);

//		VersionUpdateManager.getInstance().addVrf(versionId, vrf);
//		getAddPersister().addIpInterfaceProtocol(vrf);

		save(vrf);

		return vrf;
	}

	public Collection<Vrf> getVrfsByNepInterfaceId(String versionId, String nepInterfaceId) {
		return findAnyMatching(QVrf.vrf.versionId.eq(versionId).and(QVrf.vrf.nepInterfaceId.eq(nepInterfaceId)));
	}

	public LightVPNRouterInstance getVpnRouterInstanceNodeIdAndVpnId(String versionId, String nodeId, String vpnId) {

		List<LightVPNRouterInstance> vpnRouterInstancesByNodeId = getVpnRouterInstancesByNodeId(versionId, nodeId);
		if (vpnRouterInstancesByNodeId != null && !vpnRouterInstancesByNodeId.isEmpty()) {
			for (LightVPNRouterInstance instance : vpnRouterInstancesByNodeId) {
				if (instance.getVpnId().equals(vpnId))
					return instance;
			}
		}
		return null;
	}

	public List<LightVPNRouterInstance> getVpnRouterInstancesByNodeId(String versionId, String nodeId) {
		List<LightVPNRouterInstance> filteredList = new ArrayList<LightVPNRouterInstance>();
		Collection<VpnRouterInstance> vpnRouterInstanceList = UcmdbServiceProvider.getInstance().getVpnRouterInstanceService()
				.getByVersionIdAndRouterId(versionId, nodeId);

		if (vpnRouterInstanceList != null && !vpnRouterInstanceList.isEmpty()) {
			for (VpnRouterInstance vpnRouterInstance : vpnRouterInstanceList) {
				if (vpnRouterInstance.getRouterId().equals(nodeId)) {
					Vpn vpn =UcmdbServiceProvider.getInstance().getVpnService().getVpnBeanById(versionId, vpnRouterInstance.getVpnId());
					if (vpn != null) {
						LightVPNRouterInstance instance = new LightVPNRouterInstance(vpnRouterInstance);
						instance.setRd(vpnRouterInstance.getRd());
						instance.setName(vpn.getName());
						instance.setSignaling(vpn.getSignalingProtocol());
						instance.setCloudTechnology(vpn.getTechnology());
						instance.setL2VpnType(vpn.getL2VpnType());
						if (vpnRouterInstance.getRtExport() != null && !vpnRouterInstance.getRtExport().isEmpty())
							instance.setRtExports(vpnRouterInstance.getRtExport());
						else
							instance.setRtExports(vpn.getRtExport());

						if (vpnRouterInstance.getRtImport() != null && !vpnRouterInstance.getRtImport().isEmpty())
							instance.setRtImports(vpnRouterInstance.getRtImport());
						else
							instance.setRtImports(vpn.getRtImport());

						filteredList.add(instance);
					}
				}
			}
		}
		return filteredList;
	}

}