package com.nettom.ace.ucmdb.domain.service.network.mpls;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.Vrf;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.QVpnRouterInstance;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.VpnRouterInstance;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Router;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.view.network.qos.cir.InvQosCir;
import com.nettom.ace.ucmdb.domain.model.view.network.vpn.command.InvVpnCommand;
import com.nettom.ace.ucmdb.domain.repository.network.mpls.VpnRouterInstanceRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class VpnRouterInstanceService
		extends UcmdbGenericEntityService<VpnRouterInstance, String, VpnRouterInstanceRepository> {

	public List<VpnRouterInstance> findByVpnIdAndVersionId(String vpnId, String versionId) {
		return getRepository().findByVpnIdAndVersionId(vpnId, versionId);
//		return getRepository().findByVpnId(vpnId);
	}

	public void updateVpnRouterInstances(Map<Router, VpnRouterInstance> oldVpnRouters,
			Map<Router, VpnRouterInstance> newVpnRouters, String vpnId, String versionId) throws UcmdbException {

		for (Entry<Router, VpnRouterInstance> e : oldVpnRouters.entrySet()) {
			if (!newVpnRouters.keySet().contains(e.getKey()))
				UcmdbServiceProvider.getInstance().getVpnRouterInstanceService().delete(e.getValue());
			else
				updateVpnRouterInstanceAttributes(e.getKey(), e.getValue(), newVpnRouters.get(e.getKey()), vpnId,
						versionId);
		}

		for (Entry<Router, VpnRouterInstance> e : newVpnRouters.entrySet())
			if (!oldVpnRouters.keySet().contains(e.getKey()))
				updateVpnRouterInstanceAttributes(e.getKey(), new VpnRouterInstance(getIdStatic()), e.getValue(), vpnId,
						versionId);

	}

	private void updateVpnRouterInstanceAttributes(Router routerBean, VpnRouterInstance serverInstance,
			VpnRouterInstance updatedInstance, String vpnId, String versionId) throws UcmdbException {

		serverInstance.setVersionId(versionId);
		serverInstance.setVpnId(vpnId);
		serverInstance.setRouterId(routerBean.getId());
		serverInstance.setVpnmode(updatedInstance.getVpnmode());
		serverInstance.setVpncos(updatedInstance.getVpncos());
		serverInstance.setVpncolor(updatedInstance.getVpncolor());
		serverInstance.setVpndomain(updatedInstance.getVpndomain());
		serverInstance.setPeerIpaddress(updatedInstance.getPeerIpaddress());
		serverInstance.setCeId(updatedInstance.getCeId());
		serverInstance.setMultiHomingPreference(updatedInstance.getMultiHomingPreference());
		serverInstance.setApplyLabel(updatedInstance.getApplyLabel());
		serverInstance.setRd(updatedInstance.getRd());
		serverInstance.setRtExport(updatedInstance.getRtExport());
		serverInstance.setRtImport(updatedInstance.getRtImport());
		serverInstance.setDumpsScript(updatedInstance.getDumpsScript());

//		Set<InvVpnCommand> vpnCommands = UcmdbServiceProvider.getInstance().getInvVpnCommandService()
//				.findAnyMatching(QInvVpnCommand.invVpnCommand.parentVpnId.eq(serverInstance.getId())
//						.and(QInvVpnCommand.invVpnCommand.versionId.eq(serverInstance.getVersionId())))
//				.stream().collect(Collectors.toSet());

		Set<InvVpnCommand> vpnCommands = updatedInstance.getVpnCommands();
		if (vpnCommands != null && !vpnCommands.isEmpty()) {
			for (InvVpnCommand vpnCommand : vpnCommands) {
				if (vpnCommand.getId() == null)
					vpnCommand.setId(getIdStatic());

				vpnCommand.setVersionId(versionId);
				vpnCommand.setParentRouterVpnId(updatedInstance.getId());
			}
		}
//		Set<InvQosCir> qosCirs = UcmdbServiceProvider.getInstance().getInvQosCirService()
//				.findAnyMatching(QInvQosCir.invQosCir.parentVpnId.eq(serverInstance.getId())
//						.and(QInvQosCir.invQosCir.versionId.eq(serverInstance.getVersionId())))
//				.stream().collect(Collectors.toSet());

		Set<InvQosCir> qosCirs = updatedInstance.getQosProfiles();

		if (qosCirs != null && !qosCirs.isEmpty()) {
			for (InvQosCir qosCir : qosCirs) {
				if (qosCir.getId() == null)
					qosCir.setId(getIdStatic());
				qosCir.setRouterVpnInstanceID(updatedInstance.getId());
			}
		}

//		serverInstance.setVpnCommands(vpnCommands); // save
//		serverInstance.setQosProfiles(qosCirs); // save

		serverInstance.setVpnCommands(vpnCommands);
		serverInstance.setQosProfiles(qosCirs);
		serverInstance.setCommandLine(updatedInstance.getCommandLine());

		if (vpnCommands != null && !vpnCommands.isEmpty())
			vpnCommands.forEach(action -> UcmdbServiceProvider.getInstance().getInvVpnCommandService().save(action));
		if (qosCirs != null && !qosCirs.isEmpty())
			qosCirs.forEach(action -> UcmdbServiceProvider.getInstance().getInvQosCirService().save(action));
		serverInstance.setCommandLine(updatedInstance.getCommandLine());

		UcmdbServiceProvider.getInstance().getVpnRouterInstanceService().save(serverInstance);
	}

	public void validateVpnRouterInstances(Vpn currentVpn, Map<Router, VpnRouterInstance> oldVpnRouters,
			Map<Router, VpnRouterInstance> newVpnRouters, String versionId) throws UcmdbException {

		for (Router oldRouter : oldVpnRouters.keySet())
			if (!newVpnRouters.keySet().contains(oldRouter))
				checkUsedVrf(currentVpn.getName(), oldRouter.getId(), versionId);
	}

	public void checkUsedVrf(String vrfName, String routerId, String versionId) throws UcmdbException {
		Router routerBean = versionService.getRouter(versionId, routerId);
		if (routerBean != null) {
			for (NodeInterfaceBean interfaceBean : UcmdbServiceProvider.getInstance().getNodeInterfaceService()
					.getNodeInterfacesList(routerBean)) {
				Collection<Vrf> vrfs = UcmdbServiceProvider.getInstance().getVrfService()
						.findByVersionIdAndNepInterfaceId(versionId, interfaceBean.getId());
				if (vrfs != null)
					for (Vrf vrf : vrfs)
						if (vrf.getVpn().equalsIgnoreCase(vrfName)) {
							UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam(
									"ucmdb.exception.router.couldNotBe.removed.vrf.isUsed", routerBean.getName(),
									vrfName, interfaceBean.toString()));
							e.setCat(Category.VRF_IS_USED);
							e.setNepType(NeTypes.VPN);
							throw e;
						}

				for (SubInterface subInterface : versionService.findSubInterface(interfaceBean.getNodeInterface())) {
					Collection<Vrf> vrfs1 = UcmdbServiceProvider.getInstance().getVrfService()
							.findByVersionIdAndNepInterfaceId(versionId, subInterface.getId());
					if (vrfs1 != null)
						for (Vrf vrf : vrfs1)
							if (vrf.getVpn().equalsIgnoreCase(vrfName)) {
								UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam(
										"ucmdb.exception.router.couldNotBe.removed.vrf.isUsed", routerBean.getName(),
										vrfName, subInterface.toString()));
								e.setCat(Category.VRF_IS_USED);
								e.setNepType(NeTypes.VPN);
								throw e;
							}
				}
			}
			for (LogicalInterface logicalInterface : UcmdbServiceProvider.getInstance().getLogicalInterfaceService()
					.findByNodeIdAndVersionId(routerId, versionId)) {
				Collection<Vrf> vrfs = UcmdbServiceProvider.getInstance().getVrfService()
						.findByVersionIdAndNepInterfaceId(versionId, logicalInterface.getId());
				if (vrfs != null) {
					for (Vrf vrf : vrfs) {
						if (vrf.getVpn().equalsIgnoreCase(vrfName)) {
							UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam(
									"ucmdb.exception.router.couldNotBe.removed.vrf.isUsed", routerBean.getName(),
									vrfName, logicalInterface.toString()));
							e.setCat(Category.VRF_IS_USED);
							e.setNepType(NeTypes.VPN);
							throw e;
						}
					}
				}
			}
		}
	}
	
	public Collection<VpnRouterInstance> getByVersionIdAndRouterId(String versionId, String routerId){
		return findAnyMatching(QVpnRouterInstance.vpnRouterInstance.versionId.eq(versionId)
				.and(QVpnRouterInstance.vpnRouterInstance.routerId.eq(routerId)));
	} 
}
