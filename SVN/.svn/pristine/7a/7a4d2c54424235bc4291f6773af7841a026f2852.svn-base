package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.RouteMatcher.Route;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficNode;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.Vrf;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.CloudTechnology;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.UserDemandsTrafficTypes;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.QVpn;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.QVpnRange;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.QVpnRouterInstance;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VpnColor;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VpnCos;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VpnMode;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VrfStatus;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.VpnRange;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.VpnRouterInstance;
import com.nettom.ace.ucmdb.domain.model.network.LightVPNRouterInstance;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Router;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.rsvp.Rsvp;
import com.nettom.ace.ucmdb.domain.model.rsvp.RsvpDestination;
import com.nettom.ace.ucmdb.domain.model.service.model.PBLinkResultObject;
import com.nettom.ace.ucmdb.domain.model.view.network.InvVpn;
import com.nettom.ace.ucmdb.domain.model.view.network.qos.cir.InvQosCir;
import com.nettom.ace.ucmdb.domain.model.view.network.qos.cir.QInvQosCir;
import com.nettom.ace.ucmdb.domain.model.view.network.vpn.command.InvVpnCommand;
import com.nettom.ace.ucmdb.domain.model.view.network.vpn.command.QInvVpnCommand;
import com.nettom.ace.ucmdb.domain.repository.version.VpnRepository;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoService;
import com.nettom.ace.ucmdb.domain.service.network.mpls.VpnRouterInstanceService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class VpnService extends UcmdbGenericEntityService<Vpn, String, VpnRepository> {

	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;
	@Autowired
	private VpnRouterInstanceService vpnRouterInstanceService;

	public Vpn findByVersionIdAndVpnId(String versionId, String id) {
		return getRepository().findByVersionIdAndId(versionId, id);
	}

	public Vpn findByVersionIdAndName(String versionId, String id) {
		return getRepository().findByVersionIdAndName(versionId, id);
	}

	@Transactional
	public void saveVpn(InvVpn entity, String versionId) throws UcmdbException {
		Vpn vpnToSave = new Vpn();
		vpnToSave.setId(entity.getId());
		vpnToSave.setVersionId(versionId);
		vpnToSave.setName(entity.getName());
		vpnToSave.setTechnology(entity.getTechnology());
		vpnToSave.setRtImport(entity.getRtImport());
		vpnToSave.setRtExport(entity.getRtExport());
		vpnToSave.setRd(entity.getRd());
		vpnToSave.setDescription(entity.getDescription());
		vpnToSave.setType("type3");
		vpnToSave.setOwner(entity.getOwner());
		vpnToSave.setAssignedBy(entity.getAssignedBy());
		vpnToSave.setInsertdate(entity.getInsertdate());
		vpnToSave.setVpnmode((VpnMode) entity.getVpnmode());
		vpnToSave.setVpncolor((VpnColor) entity.getVpncolor());
		vpnToSave.setVpncos((VpnCos) entity.getVpncos());
		vpnToSave.setVpndomain(entity.getVpndomain());
		vpnToSave.setApplyLabel(entity.getApplyLabel());
		vpnToSave.setTechnology(entity.getTechnology());
//		vpnToSave.setVpnCommands(entity.getVpnc);

		if (entity.getPeerIpAddress() != null && !entity.getPeerIpAddress().isEmpty())
			vpnToSave.setPeerIpAddress(entity.getPeerIpAddress());
		if (entity.getVrfStatus() != null)
			vpnToSave.setVrfStatus((VrfStatus) entity.getVrfStatus());

		if (entity.getZone() != null)
			vpnToSave.setZone(entity.getZone());
		vpnToSave.setSignalingProtocol(entity.getSignalingProtocol());
		vpnToSave.setCeId(entity.getCeId());
		vpnToSave.setRange(entity.getRange());
		vpnToSave.setDefaultOffset(entity.getDefaultOffset());
		vpnToSave.setMultiHomingPreference(entity.getMultiHomingPreference());
		vpnToSave.setVsiId(entity.getVsiId());
		vpnToSave.setPeerIpAddress(entity.getPeerIpAddress());
		vpnToSave.setL2VpnType(entity.getL2VpnType());
//		vpnToSave.setObjectId(entity.getObjectId());

//		vpnToSave.setQosProfiles(entity.getQosProfiles());
		vpnToSave.setCommandLine(entity.getCommandLine());
		vpnToSave.setFreeCommand(entity.getFreeCommand());
		vpnToSave.setQosCir(entity.getQosCir());
		vpnToSave.setAssignedBy(entity.getAssignedBy());

		Vpn vpn = validateAndUpdateVpnAttribute(vpnToSave, versionId);
		save(vpn);

		Vpn vpnBean = versionService.getVpn(versionId, vpn.getId());

		Set<InvVpnCommand> VpnCommandsToDelete = UcmdbServiceProvider.getInstance().getInvVpnCommandService()
				.findAnyMatching(QInvVpnCommand.invVpnCommand.parentVpnId.eq(vpnBean.getId())
						.and(QInvVpnCommand.invVpnCommand.versionId.eq(vpnBean.getVersionId())))
				.stream().collect(Collectors.toSet());

		if (!VpnCommandsToDelete.isEmpty())
			for (InvVpnCommand invC : VpnCommandsToDelete)
				UcmdbServiceProvider.getInstance().getInvVpnCommandService().deleteById(invC.getId());

		List<InvVpnCommand> updatedVpnCommands = vpnToSave.getFreeCommand();

		if (updatedVpnCommands != null && !updatedVpnCommands.isEmpty()) {
			for (InvVpnCommand vpnCommand : updatedVpnCommands) {
				if (vpnCommand.getId() == null)
					vpnCommand.setId(getIdStatic());
				if (vpnCommand.getVersionId() == null)
					vpnCommand.setVersionId(vpnToSave.getVersionId());
				if (vpn.getId() != null)
					vpnCommand.setParentVpnId(vpn.getId());
			}
		}

		updatedVpnCommands.forEach(action -> UcmdbServiceProvider.getInstance().getInvVpnCommandService().save(action));

		Set<InvQosCir> qosCirsToDelete = UcmdbServiceProvider.getInstance().getInvQosCirService()
				.findAnyMatching(QInvQosCir.invQosCir.parentVpnId.eq(vpnBean.getId())
						.and(QInvQosCir.invQosCir.versionId.eq(vpnBean.getVersionId())))
				.stream().collect(Collectors.toSet());

		if (!qosCirsToDelete.isEmpty())
			for (InvQosCir invC : qosCirsToDelete)
				UcmdbServiceProvider.getInstance().getInvQosCirService().deleteById(invC.getId());

		List<InvQosCir> updatedQosCirs = vpnToSave.getQosCir();

		if (updatedQosCirs != null && !updatedQosCirs.isEmpty()) {
			for (InvQosCir qosCir : updatedQosCirs) {
				if (qosCir.getId() == null)
					qosCir.setId(getIdStatic());
				if (qosCir.getVersionId() == null)
					qosCir.setVersionId(vpnToSave.getVersionId());
				if (vpn.getId() != null)
					qosCir.setParentVpnId(vpn.getId());
			}
		}
		updatedQosCirs.forEach(action -> UcmdbServiceProvider.getInstance().getInvQosCirService().save(action));
	}

	public void deleteVpn(InvVpn entity) throws UcmdbException {
		Vpn vpn = null;
		if (entity != null)
			vpn = loadById(entity.getId());
		if (vpn != null) {
			elementAdditionalInfoService.deleteElementAdditionalInfo(vpn, vpn.getVersionId());
			try {
				deleteIpInterfaceProtocolByVpn(entity.getId(), entity.getVersionId());
			} catch (UcmdbException e) {
				throw new UcmdbException(e);
			}
			delete(vpn);
		}
	}

	public void deleteIpInterfaceProtocolByVpn(String vpnId, String versionId) throws UcmdbException {
		if (vpnId == null || vpnId.isEmpty())
			throw new UcmdbException(
					UcmdbI18nManager.getText("ucmdb.exception.deleteIpInterfaceProtocolByVpn.vpnId.notNull"));

		/*
		 * if(getVersionRegistry().getVrfRepository() == null) return;
		 */

		List<Vrf> vrfList = new ArrayList<Vrf>();
		List<Vrf> vrfToRemove = new ArrayList<Vrf>();
		List<Vrf> vrfListBean = UcmdbServiceProvider.getInstance().getVrfService().findByVersionIdAndVrfId(versionId,
				vpnId);
		if (vrfListBean != null && !vrfListBean.isEmpty()) {
			/*
			 * for (List<Vrf> vrfs : vrfListBean) { vrfList.addAll(vrfs); }
			 */

			vrfList.addAll(vrfListBean);

			for (Vrf vrf : vrfList) {
				if (vrf.getVpn() != null && vrf.getVpn().equals(vpnId)) {
					vrfToRemove.add(vrf);
				}
			}

			for (Vrf vrf : vrfToRemove) {
				try {
					deleteVrf(vrf.getNepInterfaceId(), vrf.getId(), versionId);
				} catch (Exception e) {
					// log.error(e.getMessage());
				}
			}
		}
	}

	public void deleteVrf(String nepInterfaceId, String vrfId, String versionId) throws UcmdbException {

		Vrf vrf = UcmdbServiceProvider.getInstance().getVrfService()
				.findByNepInterfaceIdAndVersionIdAndVrfId(nepInterfaceId, versionId, vrfId);

		String vpnId = vrf.getVpn();
		UcmdbServiceProvider.getInstance().getVrfService().delete(vrf);
		setVrfStatus(vpnId, false, versionId);
	}

	public void setVrfStatus(String vpnId, boolean isUsed, String versionId) {
		if (vpnId == null)
			return;

		if (!isUsed) {
			boolean vpnIsUsed = false;
			List<Vrf> vrfsBean = UcmdbServiceProvider.getInstance().getVrfService().findByVersionIdAndVrfId(versionId,
					vpnId);
			for (Vrf vrf1 : vrfsBean)
				if (vpnId.equals(vrf1.getVpn()))
					vpnIsUsed = true;
			List<LogicalInterface> logicalInterfacesBean = UcmdbServiceProvider.getInstance()
					.getLogicalInterfaceService().findByNodeIdAndVersionId(vpnId, versionId);
			for (LogicalInterface logicalInterface : logicalInterfacesBean)
				if (logicalInterface.getVrf() != null && logicalInterface.getVrf().equals(vpnId))
					vpnIsUsed = true;

			if (!vpnIsUsed) {
				Vpn vpnBean = findByVersionIdAndVpnId(versionId, vpnId);
				if (vpnBean != null) {
					vpnBean.setVrfStatus(VrfStatus.Free);
				}
			}
		} else {
			Vpn vpn = findByVersionIdAndVpnId(versionId, vpnId);
			vpn.setVrfStatus(VrfStatus.UsedByNetwork);
		}
	}

	private List<VpnRouterInstance> getVpnRouterInstances(String vpnId, List<String> vpnRouters, String versionId) {

		List<VpnRouterInstance> results = new ArrayList<VpnRouterInstance>();

		Map<String, VpnRouterInstance> vpnRoutersIntanceMapByRouter = new HashMap<String, VpnRouterInstance>();

		List<VpnRouterInstance> listVPnRouters = UcmdbServiceProvider.getInstance().getVpnRouterInstanceService()
				.findByVpnIdAndVersionId(vpnId, versionId);

		if (vpnId != null)
			for (VpnRouterInstance vpnRouterInstance : listVPnRouters)
				vpnRoutersIntanceMapByRouter.put(vpnRouterInstance.getRouterId(), vpnRouterInstance);

		for (String routerId : vpnRouters) {
			if (!vpnRoutersIntanceMapByRouter.containsKey(routerId)) {
				Router router = UcmdbServiceProvider.getInstance().getRouterService().findByNameAndVersionId(routerId,
						versionId);
				VpnRouterInstance vpnRouterInstance = new VpnRouterInstance();
				vpnRouterInstance.setRouterId(router.getId());
				vpnRouterInstance.setVersionId(versionId);
				vpnRouterInstance.setVpnId(vpnId);

				results.add(vpnRouterInstance);
			} else
				results.add(vpnRoutersIntanceMapByRouter.get(routerId));
		}

		return results;
	}

	public void saveVpnSite(Vpn vpn, List<String> vpnRouters/* , List<RSVPInformation> rsvpsData */, String versionId)
			throws UcmdbException {

		List<VpnRouterInstance> vpnRouterInstances = getVpnRouterInstances(vpn.getId(), vpnRouters, versionId);
		Vpn savedVpn = saveVpnonSite(vpn, vpnRouterInstances, versionId);
		// TODO: validate the call of editVpnDataMatrix
		editVpnDataMatrix(savedVpn.getId(), versionId/* , rsvpsData */, new HashMap<String, Route>(),
				/* new TrafficDimensionResult(), */new HashSet<String>(), false);
		super.save(savedVpn);
	}

	public Vpn saveVpnonSite(Vpn vpn, List<VpnRouterInstance> vpnRouterInstances, String versionId)
			throws UcmdbException {

		Vpn vpnBean = null;

		Map<Router, VpnRouterInstance> oldVpnRouters = new HashMap<Router, VpnRouterInstance>();
		if (vpn.getId() != null && !vpn.getId().isEmpty()) {
			vpnBean = versionService.getVpn(versionId, vpn.getId());

			if (vpnBean == null) {
				UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.vpn.notFound"));
				e.setCat(Category.MISSING_NETWORK_ELEMENT);
				e.setNepType(NeTypes.VPN);
				throw e;
			}

			for (VpnRouterInstance vpnRouterInstance : UcmdbServiceProvider.getInstance().getVpnRouterInstanceService()
					.findByVpnIdAndVersionId(vpn.getId(), versionId)) {
				Router router = versionService.getRouter(vpn.getVersionId(), vpnRouterInstance.getRouterId());
				if (router != null)
					oldVpnRouters.put(router, vpnRouterInstance);
			}
		}

		Map<Router, VpnRouterInstance> newVpnRouters = new HashMap<Router, VpnRouterInstance>();
		for (VpnRouterInstance vpnRouterInstance : vpnRouterInstances) {
			Router router = versionService.getRouter(vpn.getVersionId(), vpnRouterInstance.getRouterId());
			if (router != null)
				newVpnRouters.put(router, vpnRouterInstance);
		}

		if (vpnBean != null)
			UcmdbServiceProvider.getInstance().getVpnRouterInstanceService().validateVpnRouterInstances(vpnBean,
					oldVpnRouters, newVpnRouters, versionId);

		UcmdbServiceProvider.getInstance().getVpnRouterInstanceService().updateVpnRouterInstances(oldVpnRouters,
				newVpnRouters, vpnBean.getId(), versionId);

		return vpnBean;
	}

	public Vpn validateAndUpdateVpnAttribute(Vpn vpn/* , List<VpnRouterInstance> vpnRouterInstances */,
			String versionId) throws UcmdbException {
		Vpn vpnBean = versionService.getVpn(versionId, vpn.getId());

		validateVpnAttributes(vpnBean, vpn/* , newVpnRouters */, versionId, true);

		if (vpn.getId() == null || vpn.getId().isEmpty()) {
			vpnBean = new Vpn(getIdStatic());
			vpnBean.setVersionId(versionId);
		}

		udapteVpnAttributes(vpnBean, vpn, versionId, versionService);

		return vpnBean;
	}

	private void validateVpnAttributes(Vpn vpnBean, Vpn vpn, /* Map<Router, VpnRouterInstance> newVpnRouters, */
			String versionId, boolean checkStatus) throws UcmdbException {

		if (vpn.getName() == null || vpn.getName().isEmpty()) {
			UcmdbException e = new UcmdbException("Missing VPN name: NE(s) " /* + newVpnRouters.keySet().toString() */);
			e.setCat(Category.MISSING_NAME);
			e.setNepType(NeTypes.VPN);
			throw e;
		}

		if (vpn.getTechnology() == null) {
			UcmdbException e = new UcmdbException("Missing technology for VPN " + vpn.getName()
					+ ", NE(s) " /* + newVpnRouters.keySet().toString() */);
			e.setCat(Category.MISSING_TECHNOLOGY);
			e.setNepType(NeTypes.VPN);
			throw e;
		}

		if (vpn.isL3Vpn() || vpn.isKompella()) {
			validateRdFormat(vpn.getRd());
			validateRtImportFormat(vpn.getRtImport());
			validateRtExportFormat(vpn.getRtExport());
		}

		checkVpn(vpn.getId(), vpn.getName(), versionId);

		if (checkStatus && vpn.getVrfStatus() != null) {
			if (!vpn.getVrfStatus().equals(VrfStatus.UsedByNetwork) && vpnBean != null
					&& VrfStatus.UsedByNetwork.equals(vpnBean.getVrfStatus())) {
				UcmdbException e = new UcmdbException(UcmdbI18nManager
						.getTextParam("exception.vrf.usedByNetwork.cannot.change.status", vpn.getName()));
				e.setCat(Category.MISSING_FIELDS);
				e.setNepType(NeTypes.VPN);
				throw e;
			}
		}
	}

	private void validateRdFormat(String rd) throws UcmdbException {

		if (rd != null && !rd.trim().isEmpty()) {
			if (rd.length() > 50)
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.vpn.rdfield.less.characters"),
						NeTypes.VPN, Category.LESS_CHARACTTERS);

			try {
				validationVpnFields(rd);
			} catch (Exception e1) {
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.vpn.rdfield.wrongFormat"),
						NeTypes.VPN, Category.WRONG_FORMAT);
			}
		}
	}

	private void validationVpnFields(String vpnField) throws UcmdbException {

		if (!vpnField.contains(":"))
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.vpn.rdfield.wrongFormat"), NeTypes.VPN,
					Category.WRONG_FORMAT);
		else {
			String[] rds = vpnField.split(":");

			try {
				if (rds.length != 2)
					throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.vpn.rdfield.wrongFormat"),
							NeTypes.VPN, Category.WRONG_FORMAT);

//			try {
//				Long.parseLong(rds[0]);
//			}catch(Exception ex) {
//				IPAddressValidation.validateAddressFormat(rds[0]);
//			}

				Long.parseLong(rds[1].trim());

			} catch (Exception e) {
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.vpn.rdfield.wrongFormat"),
						NeTypes.VPN, Category.WRONG_FORMAT);
			}
		}
	}

	private void validateRtImportFormat(String rtImport) throws UcmdbException {

		if (rtImport != null && !rtImport.trim().isEmpty()) {
			if (rtImport.length() > 4000)
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.vpn.rtImportfield.less.characters"),
						NeTypes.VPN, Category.LESS_CHARACTTERS);
			else {
				try {
					for (String oneRt : rtImport.split("\\|"))
						validationVpnFields(oneRt);
				} catch (Exception e1) {
					throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.vpn.rtImportfield.wrongFormat"),
							NeTypes.VPN, Category.WRONG_FORMAT);
				}
			}
		}
	}

	private void validateRtExportFormat(String rtExport) throws UcmdbException {

		if (rtExport != null && !rtExport.trim().isEmpty()) {
			if (rtExport.length() > 4000)
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.vpn.rtExportfield.less.characters"),
						NeTypes.VPN, Category.LESS_CHARACTTERS);
			else {
				try {
					for (String oneRt : rtExport.split("\\|"))
						validationVpnFields(oneRt);
				} catch (Exception e1) {
					throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.vpn.rtExportfield.wrongFormat"),
							NeTypes.VPN, Category.WRONG_FORMAT);
				}
			}
		}
	}

	private void checkVpn(String vpnId, String vpnName, String versionId) throws UcmdbException {

		String errorMessage = "";

		Vpn vpn = findByVersionIdAndName(versionId, vpnName);

		if (vpn != null && (vpnId == null || !vpn.getId().equals(vpnId)))
			errorMessage = "Same Name already used by another VPN: " + vpnName;

		if (!"".equals(errorMessage)) {
			UcmdbException e = new UcmdbException(errorMessage);
			e.setNepType(NeTypes.VPN);
			e.setCat(Category.DUPLICATED);
			throw e;
		}
	}

	private void udapteVpnAttributes(Vpn vpnBean, Vpn updatedVpn, String versionId, VersionService versionService)
			throws UcmdbException {

		vpnBean.setName(updatedVpn.getName());
		vpnBean.setTechnology(updatedVpn.getTechnology());
		vpnBean.setDescription(updatedVpn.getDescription());
		vpnBean.setVersionId(updatedVpn.getVersionId());
		vpnBean.setRtImport(updatedVpn.getRtImport());
		vpnBean.setRtExport(updatedVpn.getRtExport());
		vpnBean.setSignalingProtocol(updatedVpn.getSignalingProtocol());
		vpnBean.setCeId(updatedVpn.getCeId());
		vpnBean.setRange(updatedVpn.getRange());
		vpnBean.setDefaultOffset(updatedVpn.getDefaultOffset());
		vpnBean.setMultiHomingPreference(updatedVpn.getMultiHomingPreference());
		vpnBean.setVsiId(updatedVpn.getVsiId());
		vpnBean.setPeerIpAddress(updatedVpn.getPeerIpAddress());
		vpnBean.setL2VpnType(updatedVpn.getL2VpnType());
		vpnBean.setL2VpnType(updatedVpn.getL2VpnType());
		vpnBean.setVpncolor(updatedVpn.getVpncolor());
		vpnBean.setVpncos(updatedVpn.getVpncos());
		vpnBean.setVpnmode(updatedVpn.getVpnmode());
		vpnBean.setVpndomain(updatedVpn.getVpndomain());
		vpnBean.setCommandLine(updatedVpn.getCommandLine());
		vpnBean.setObjectId(updatedVpn.getObjectId());
		vpnBean.setRd(updatedVpn.getRd());
		vpnBean.setFreeCommand(updatedVpn.getFreeCommand());
		vpnBean.setQosCir(updatedVpn.getQosCir());

		String identifier = updatedVpn.getTechnology() + "_" + updatedVpn.getName();
		vpnBean.setIdentifier(identifier);

		vpnBean.setApplyLabel(updatedVpn.getApplyLabel() == null ? false : updatedVpn.getApplyLabel());

		if (updatedVpn.getRd() != null && !updatedVpn.getRd().trim().isEmpty()) {
			String[] array = updatedVpn.getRd().split(":");
			Long rdRange = 0l;

			if (array.length > 1)
				if (updatedVpn.getRd().split(":")[1].equals(null))
					rdRange = Long.parseLong(array[1]);

//			versionService.getVpnRanges(versionId
			for (VpnRange vpnRange : UcmdbServiceProvider.getInstance().getVpnRangeService()
					.findAnyMatching(QVpnRange.vpnRange.versionId.eq(versionId))) {
//				if (rdRange >= vpnRange.getFromRd() && rdRange <= vpnRange.getToRd()) {
//					vpnBean.setVpnRange(vpnRange);
//					break;
//				}
			}
		}

		vpnBean.setRd(updatedVpn.getRd());
		vpnBean.setType(updatedVpn.getType());
		if (updatedVpn.getOwner() != null)
			vpnBean.setOwner(updatedVpn.getOwner());
		if (updatedVpn.getAssignedBy() != null)
			vpnBean.setAssignedBy(updatedVpn.getAssignedBy());
		if (updatedVpn.getZone() != null) {
			NpsZone zoneBean = UcmdbServiceProvider.getInstance().getNpsZoneService()
					.loadById(updatedVpn.getZone());
			if (zoneBean != null)
				vpnBean.setZone(zoneBean.getId());
			else
				vpnBean.setZone(null);
		} else
			vpnBean.setZone(null);

		if (updatedVpn.getInsertBy() != null)
			vpnBean.setInsertdate(updatedVpn.getInsertdate());

		if (updatedVpn.getVrfStatus() != null)
			vpnBean.setVrfStatus(updatedVpn.getVrfStatus());
	}

	private void editVpnDataMatrix(String vpnId, String versionId/* , List<RSVPInformation> rsvpsData, */
			, Map<String, Route> rsvpRoutes, /* TrafficDimensionResult tdm, */Set<String> modifiedRsvp,
			boolean needRouting) throws UcmdbException {
		String methodName = "editVpnDataMatrix";
		long begTime = System.currentTimeMillis();
//		throw new UcmdbException("Start calling " + methodName);

		Vpn vpnBean = null;

		if (vpnId == null || vpnId.isEmpty()) {
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.vpn.idInput.empty"));
			e.setCat(Category.MISSING_DATA);
			throw e;
		}

		else {
			vpnBean = versionService.getVpn(versionId, vpnId);
			if (vpnBean == null) {
//				log.debug("Object not found");
				UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.object.notFound"));
				e.setCat(Category.MISSING_OBJECT);
				throw e;

			}
		}
		Map<String, Rsvp> oldRsvps = new HashMap<String, Rsvp>();
		for (Rsvp rsvp : getRsvpByVpn(versionId, vpnId)) {
			oldRsvps.put(rsvp.getID_NPT(), rsvp);
		}

		Map<String, Rsvp> savedRsvps = new HashMap<String, Rsvp>();
		Map<String, Rsvp> rsvpsToRemove = new HashMap<String, Rsvp>();

//		RoutingGraph routingGraph = possibleRouteService.buildRouterRoutingGraph("", versionId);
//		RoutingDataManager routingDataManager = new RoutingDataManager(routingGraph, PossibleNodeType.Router,
//				TrafficUtils.tsTrafficForE1);
//		for (NodeInterfaceBean nodeInterface : versionService.getNodeInterfaces(versionId)) {
//			routingDataManager.getRoutingGraph().getNodeInterfacesMap().put(nodeInterface.getId(),
//					nodeInterface.getNodeInterface());
//			routingDataManager.getRoutingGraph().getSubinterfacesInterfaceIdMap().put(nodeInterface.getId(),
//					new ArrayList<SubInterface>(nodeInterface.getSubInterfaces()));
//		}
//		StaticRouteProtocol staticRouteProtocol = new StaticRouteProtocol(routingDataManager, true);

//		Map<String, Rsvp> rsvpBeanMapByKey = new HashMap<String, Rsvp>();

//		for (Rsvp rsvp : UcmdbServiceProvider.getInstance().getRsvpService().findAnyMatching(QRsvp.rsvp.versionId.eq(versionId)))
//			rsvpBeanMapByKey.put(rsvp.getKey(), rsvp);

//			for (RSVPInformation rsvpInfo : rsvpsData) {
//				Rsvp rsvpBean = null;
//				String rsvpId = null;
//				try {
//					String sourceId = rsvpInfo.getSourceId();// router source id
//					String identifier = rsvpInfo.getObjectId();// source.objectId
//					String destinationId = rsvpInfo.getDestinationId();// destination id
//
//					float flowLoad = 0;
//					try {
//						flowLoad = Float.parseFloat(rsvpInfo.getTrafficLoad());// traffic load
//					} catch (NumberFormatException e) {
//					}
//
//					UserDemandsTrafficTypes flowType = rsvpInfo.getFlowType();
//
//					Router router = versionService.getRouter(versionId, sourceId);
//
//					if (router == null) {
//						UcmdbException e = new UcmdbException(
//								UcmdbI18nManager.getText("ucmdb.exception.object.notFound"));
//						e.setCat(Category.MISSING_OBJECT);
//						throw e;
//					}
//
////					rsvpBean = rsvpBeanMapByKey.get(Rsvp.getRsvpKey(vpnId, sourceId, destinationId, flowType));
//					rsvpId = null;
//					if (rsvpBean == null) {
//						rsvpId = createRsvp(vpnBean.getId(), flowType, flowLoad, identifier, sourceId, destinationId,
//								versionId);
//						Rsvp newCreatedRsvp = versionService.getRsvp(versionId, rsvpId);
////						rsvpBeanMapByKey.put(newCreatedRsvp.getKey(), newCreatedRsvp);
//					} else {
//						rsvpId = rsvpBean.getID_NPT();
//						if (!router.getObjectId().equals(rsvpBean.getObjectId()) || flowLoad != rsvpBean.getFlowLoad()
//								|| flowType.toInt() != rsvpBean.getFlowType().toInt()
//								|| !vpnBean.getId().equals(rsvpBean.getVpnId())) {
//							String[] data = new String[7];
//							data[0] = router.getObjectId();
//							data[1] = router.getObjectId();
//							data[2] = destinationId;
//							data[3] = String.valueOf(flowLoad);
//							data[4] = String.valueOf(flowType.toInt());
//							data[5] = vpnBean.getId();
//							editRsvp(rsvpBean.getID_NPT(), data, versionId);
//							Rsvp editedRsvp = versionService.getRsvp(versionId, rsvpId);
////							rsvpBeanMapByKey.put(editedRsvp.getKey(), editedRsvp);
//						}
//					}
//					// create/update route for rsvp
//					// if the source is the automImporter then don't update the RSVP route
//					if (needRouting)
//						updateRsvpRoute(rsvpId, sourceId, destinationId, rsvpRoutes, /*tdm,*/ modifiedRsvp, null, null,
//								versionId, versionService, null, /*routingDataManager, staticRouteProtocol,*/
//								rsvpBean.getVpnId());
//
//					if (rsvpId != null && !rsvpId.isEmpty() && rsvpBean != null) {
//						savedRsvps.put(rsvpId, rsvpBean);
//					}
//				} catch (UcmdbException e) {
////					log.debug(e.getMessage());
//					throw new UcmdbException(e.getMessage());
//				}
//
//			}

		// remove old rsvps
		if (oldRsvps != null && !oldRsvps.isEmpty() && oldRsvps.size() > 0) {
			for (String rsvpId : oldRsvps.keySet()) {
				if (!savedRsvps.containsKey(rsvpId)) {
					rsvpsToRemove.put(rsvpId, oldRsvps.get(rsvpId));
				}
			}

			if (!rsvpsToRemove.isEmpty()) {
				List<String> rsvpsId = new ArrayList<String>(rsvpsToRemove.keySet());
				rsvpsId.forEach(action -> UcmdbServiceProvider.getInstance().getRsvpService().deleteById(action));
			}
		}
//		throw new UcmdbException("End of calling " + methodName + " executionTime=\""
//				+ (System.currentTimeMillis() - begTime) + "\" milliseconds ");
	}

	public Collection<Rsvp> getRsvpByVpn(String versionId, String vpnId) {
		ArrayList<Rsvp> rsvps = new ArrayList<Rsvp>();
		Vpn vpn = versionService.getVpn(versionId, vpnId);
//		if (vpn != null && vpn.getRsvpMap() != null && vpn.getRsvpMap().size() > 0)
//			rsvps = new ArrayList<Rsvp>(vpn.getRsvpMap().values());
		return rsvps;
	}

	public String createRsvp(String vpnId, UserDemandsTrafficTypes flowType, Float flowLoad, String identifier,
			String sourceId, String destinationId, String regionId) throws UcmdbException {
		Router router = versionService.getRouter(regionId, sourceId);

		if (router == null) {
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.object.notFound"));
			e.setCat(Category.MISSING_OBJECT);
			throw e;
		}

		Vpn vpnBean = null;
		if (vpnId != null) {
			vpnBean = versionService.getVpn(regionId, vpnId);
			identifier = router.getObjectId();
			if (vpnBean == null) {
				UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.object.notFound"));
				e.setCat(Category.MISSING_OBJECT);
				throw e;
			}

		}
		Rsvp rsvp = new Rsvp(getIdStatic());
		Rsvp rsvpBean = null;
//		if ((vpnId == null || vpnId.isEmpty()) && router != null) {
//			for (Router r : getVersionRegistry().getRouterRepository().findAll(region.getID_NPT())) {
////				for (Rsvp rs : r.getRsvpsMap().values()) {
////					if (rs.getName() != null)
		List<Rsvp> rsvps_ = UcmdbServiceProvider.getInstance().getRsvpService().findByVersionIdAndName(regionId,
				identifier);
		if (rsvps_.size() > 0) {
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("npt.conf.rsvp.identifier")
					+ (rsvps_.get(0).getID_NPT().equals(sourceId) ? UcmdbI18nManager.getText("npt.conf.same.router")
							: UcmdbI18nManager.getText("npt.conf.router") + rsvps_.get(0).getName()));
			e.setCat(Category.SAME_DATA);
			throw e;
		}
//				}
//			}
//		}
		RsvpDestination rsvpDestination = UcmdbServiceProvider.getInstance().getRsvpDestinationService()
				.findByRouterAndVersionId(destinationId, regionId).iterator().next();
		if (rsvpDestination == null) {
			rsvpDestination = createRsvpDestination(destinationId, regionId);
		}
		rsvp.setObjectId(identifier);
		rsvp.setFlowType(flowType);
		rsvp.setFlowLoad(flowLoad);
		rsvp.setName(identifier);
		rsvp.setDestination(rsvpDestination.getId());
		rsvp.setRouter(router.getId());
		rsvp.setVersionId(regionId);

		rsvpBean = rsvp;// new Rsvp(region.getIdVersion(), rsvp.getId());
		rsvpBean.setVersionId(regionId);
		rsvpBean.setSite(router.getSite());
		rsvpBean.setDestination(rsvpDestination.getId());
		if (vpnBean != null)
			rsvp.setVpnId(vpnId);

		return rsvp.getId();
	}

	public RsvpDestination createRsvpDestination(String destinationId, String regionId) throws UcmdbException {
		Router rForSite = versionService.getRouter(regionId, destinationId);
		if (rForSite == null) {
			UcmdbException e = new UcmdbException(
					UcmdbI18nManager.getText("ucmdb.exception.destination.node.notFound"));
			e.setCat(Category.MISSING_NODE);
			throw e;
		}

		RsvpDestination rsvpDest = new RsvpDestination(getIdStatic());
		rsvpDest.setName(rForSite.getName() + "Rsvp");
		rsvpDest.setObjectId(rForSite.getName() + "Rsvp");
		rsvpDest.setParentNode(TrafficNode.ROUTER);
		rsvpDest.setRouter(rForSite.getId());
		rsvpDest.setVersionId(regionId);
		RsvpDestination rsvpDestination = rsvpDest;
		rsvpDestination.setVersionId(regionId);
		rsvpDestination.setSite(rForSite.getSite());

		return rsvpDestination;
	}

	public boolean editRsvp(String id, String[] data/* , TrafficDimensionResult result */, String regionId)
			throws UcmdbException {
		float capacity = 0;
		Rsvp aRsvpBean = versionService.getRsvp(regionId, id);
		if (aRsvpBean != null) {
			boolean shouldRedimension = false;
			String name = aRsvpBean.getName();

			List<Rsvp> rsvps = UcmdbServiceProvider.getInstance().getRsvpService().findByVersionIdAndName(regionId,
					name);
			if (rsvps.size() > 1) {
				UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("npt.conf.rsvp.identifier")
						+ (rsvps.get(0).getId().equals(aRsvpBean.getRouter())
								? UcmdbI18nManager.getText("npt.conf.same.router")
								: UcmdbI18nManager.getText("npt.conf.router") + rsvps.get(0).getName()));
				e.setCat(Category.SAME_DATA);
				throw e;
			}
			float alloce1s = 0;
			try {
				alloce1s = Float.parseFloat(String.valueOf(data[3]));
			} catch (NumberFormatException e) {
				throw new UcmdbException(e);
			}
			capacity = aRsvpBean.getFlowLoad();
			UserDemandsTrafficTypes trafficType = aRsvpBean.getFlowType();

			aRsvpBean.setName(data[1]);
			aRsvpBean.setFlowLoad(alloce1s);
			aRsvpBean.setFlowType(UserDemandsTrafficTypes.fromInt(Integer.parseInt(data[4])));
			Router routerBean = versionService.getRouter(regionId, aRsvpBean.getRouter());
			if (routerBean != null)
				aRsvpBean.setRouter(routerBean.getId());
			else {
				UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("exception.parent.router.notFound"));
				e.setCat(Category.MISSING_NETWORK_ELEMENT);
				throw e;
			}

			RsvpDestination dest = UcmdbServiceProvider.getInstance().getRsvpDestinationService()
					.findByRouterAndVersionId(data[2], regionId).iterator().next();
			if (dest == null)
				dest = createRsvpDestination(data[2], regionId);

			if (dest != null && aRsvpBean.getParentTelecomComponent() != null) {
				if (!dest.getID_NPT().equals(aRsvpBean.getParentTelecomComponent())) {
					shouldRedimension = true;
//					result.addTraffic(routingManager.deleteRoute(aRsvpBean, aRsvpBean.getID_NPT(), regionId));
				}
			} else {
				shouldRedimension = true;
//				result.addTraffic(routingManager.deleteRoute(aRsvpBean, aRsvpBean.getID_NPT(), regionId));
			}
			aRsvpBean.setDestination(dest.getId());
			aRsvpBean.setObjectId(data[0]);

			if (data.length > 5) {
				String vpnId = data[5];
				Vpn vpn = loadById(vpnId);
				if (vpn == null) {
					UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("exception.object.notFound"));
					e.setCat(Category.MISSING_OBJECT);
					throw e;
				}

				aRsvpBean.setVpnId(vpn.getId());
			}

			if ((capacity != alloce1s && pieceHasRoute(aRsvpBean)) || (!trafficType.equals(aRsvpBean.getFlowType()))) {
//				result.addTraffic(trafficManager.resizeNodeRouting(aRsvpBean, regionId));
				shouldRedimension = true;
			}
//			if (!data[1].equals(name) && !shouldRedimension) {
//				result.addTraffic(
//						trafficManager.renameTrafficUnitForNode(aRsvpBean.getID_NPT(), name, data[1], regionId, false));
//				trafficManager.processAfterDimension(result, regionId);
//			}
			if (shouldRedimension) {
				Set<String> nodesModified = new HashSet<String>();
				nodesModified.add(aRsvpBean.getID_NPT());
//				result.addTraffic(trafficManager.redimensionNodes(nodesModified, regionId, result.getTrafficRows(),
//						result.getTrafficRowsToDelete()));
//				result.addTraffic(trafficManager.deleteTrafficRow(result.getTrafficRowsToDelete(), regionId));
//				trafficManager.processAfterDimension(result, regionId);
				return true;
			}
		} else {
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
			e.setCat(Category.MISSING_OBJECT);
			throw e;
		}

		return false;
	}

	public boolean pieceHasRoute(TelecomNodeBean nodeBean) {
		if (nodeBean == null)
			return false;
		if (nodeBean.getRouteL1LinkIDsSeparatedwithColon() == null)
			return false;
		if (nodeBean.getRouteL1LinkIDsSeparatedwithColon().length() == 0)
			return false;
		return true;
	}

	private void updateRsvpRoute(String rsvpId, String sourceId, String destinationId, Map<String, Route> rsvpRoutes,
			/* TrafficDimensionResult trafficDimensionResult, */Set<String> modifiedRsvp,
			Map<String, PBLinkResultObject> pbResultMap, Map<String, TransmissionLink> affetedLinksMap,
			String versionId, VersionService versionService,
			StringBuffer errorBuffer/*
									 * , RoutingDataManager routingGraph, StaticRouteProtocol staticRouteProtocol
									 */, String vpnId) {
//		try {
//
//			String routeKey = sourceId + "-" + destinationId;
//
//			// String routeKey = sourceId + "-" + destinationId;//TODO inverse route key
//
//			Route route = rsvpRoutes.get(routeKey);
//
//			if (route == null && !rsvpRoutes.containsKey(routeKey)) {
//				route = findRouteUsingProtocols(sourceId, destinationId, errorBuffer/*, routingGraph,
//						staticRouteProtocol*/, vpnId, versionId);
//				// route = possibleRouteService.findRouteUsingProtocols(sourceId, destinationId,
//				// errorBuffer, routingGraph, vpnId, versionId);
//				if (route != null) {
//					LinkedList<RouteHop> hops = new LinkedList<RouteHop>();
//					for (RouteHop hop : route.getHops()) {
//						if (hop.getFromNode() instanceof Rsvp)
//							hop.setFromNode(((Rsvp) hop.getFromNode()).getRouter());
//						if (hop.getToNode() instanceof RsvpDestination)
//							hop.setToNode(((RsvpDestination) hop.getToNode()).getRouter());
//						hops.add(hop.copy());
//					}
//					route.setHops(hops);
//				}
//				rsvpRoutes.put(routeKey, route);
//			}
//
//			if (route != null && route.getHops() != null && route.getHops().size() > 0) {
//				if (affetedLinksMap != null && pbResultMap != null) {
//					for (TransmissionLink tr : route.getRouteTrLinks()) {
//						if (tr != null) {
//							TransmissionLink trLink = versionService.getTrLink(versionId, tr.getId());
//							if (!pbResultMap.keySet().contains(trLink.getID_NPT())) {
//								PBLinkResultObject resultObject = new PBLinkResultObject(trLink.getID_NPT(),
//										trLink.getObjectId(), trLink.getType().getMediumType().toString(),
//										trLink.getFromSite().getName(), trLink.getToSite().getName(),
//										trLink.getNode1().getNptName(), trLink.getNode2().getNptName(),
//										getPhyInfoService().getPortCaption(trLink.getNodeInterface1().getNode(),
//												trLink.getNodeInterface1()),
//										getPhyInfoService().getPortCaption(trLink.getNodeInterface2().getNode(),
//												trLink.getNodeInterface2()),
//										round(getTrLinkFreeCapacity(trLink), 2), 0, trLink.getTotalMbpsCapacity());
//								pbResultMap.put(trLink.getID_NPT(), resultObject);
//								affetedLinksMap.put(trLink.getID_NPT(), trLink);
//							}
//						}
//					}
//				}
//				routeTrafficAffectationService.affectRouteToRsvp(route, rsvpId, versionId, /*trafficDimensionResult,*/
//						false/*, routingGraph.getRoutingGraph()*/);
//				modifiedRsvp.add(rsvpId);
//			}
//		} catch (Exception e) {
//			log.debug(e.getMessage());
//		}
	}
//	
//	public Route findRouteUsingProtocols(String sourceId, String destinationId, StringBuffer errorBuffer/*, RoutingDataManager routingDataManager, StaticRouteProtocol staticRouteProtocol*/, String vpnId, String versionId) {
//		if(errorBuffer == null)
//			errorBuffer = new StringBuffer();
//		TelecomNodeBean<?> source = versionService.getTelecomNode(versionId,sourceId);
//		TelecomNodeBean<?> destination = versionService.getTelecomNode(versionId,destinationId);
//		if(source instanceof Router && destination instanceof Router)
//		{
//			Router sourceNode = ((Router) source);
//			Router destNode = ((Router) destination);
//			Route route = new Route();
//			
//			routingDataManager.setWithBackUpRoute(false);
//			
//			route.setSource(sourceNode);
//			route.setDestination(destNode);
//			IpRoutingSessionParameters ipRoutingSessionParameters = new IpRoutingSessionParameters();
//			ipRoutingSessionParameters.setUseShortestPath(false);
//			ipRoutingSessionParameters.setTraceRoute(false);
//			ipRoutingSessionParameters.setErrorBuffer(errorBuffer);
//			return getRouteUsingRoutingTable(route/*, routingDataManager, staticRouteProtocol*/, sourceNode, destNode, ipRoutingSessionParameters, vpnId, versionId);
//		}
//		return null;
//	}
//	
//	public TelecomNodeBean<?> affectRouteToRsvp(Route route, String rsvpId, String versionId, TrafficDimensionResult tdm, boolean processDimensionResult, RoutingGraph routingGraph) throws NptException, NptWarning {
//		
//		// String methodName = "affectRouteToRsvp";
//		// long begTime = System.currentTimeMillis();
//		// log.info("Start calling " + methodName + ". route: '" +
//		// route.toString() + "',  rsvpId: '" + rsvpId + "', regionId: '" +
//		// regionId + "' ");
//		TelecomNodeBean<?> telId = null;
//		Rsvp rsvpBean = NepServices.getVersionService().getRsvpById(versionId,rsvpId);
//		if(rsvpBean.getParentTelecomComponent() != null)
//		{
//			
//			route.getHops().getFirst().setFromNode(rsvpBean);
//			route.getHops().getLast().setToNode(rsvpBean.getDestination());
//			List<RouteBean> routes = possibleRouteService.constructRouteModel("", null, route, routingGraph, versionId);
//			for(RouteBean routeBean : routes)
//			{
//				routeBean.setFirstNode(rsvpBean);
//				routeBean.setLastNode(rsvpBean.getParentTelecomComponent());
//			}
//			
//			Set<String> logicalLinks = dwdmManager.addLogicalSdhRoute(routes.get(0), rsvpBean.getVersionId());
//			
//			if(routes.size() > 1)
//			{
//				StringBuffer messagePt = new StringBuffer();
//				
//				NodeRouteProtection nodeProtection = new NodeRouteProtection(rsvpBean, routes.get(0), routes.get(1), messagePt, false, false, getAddPersister(), getDeletePersister(), trafficManager);
//				nodeProtection.setNetworkService(networkService);
//				nodeProtection.setRoutingManager(routingManager);
//				nodeProtection.setAddService(nptAddService);
//				
//				try
//				{
//					nodeProtection.protectNodeRoute();
//					tdm.addTraffic(nodeProtection.getRoutingResult());
//				}
//				catch(NptException e)
//				{
//					dwdmManager.deleteLogicalLinks(logicalLinks, versionId);
//					log.error(e.getMessage(), e);
//					throw e;
//				}
//				
//				if(!nodeProtection.isMainRouteAdded())
//				{
//					RouteManager routeManager = new RouteManager(rsvpBean, (Node) rsvpBean.getParentTelecomComponent().getNptView(), false, networkService, trafficManager, nptAddService,
//					        routingManager, getAddPersister());
//					
//					try
//					{
//						routeManager.addRoute(routes.get(0), null, null);
//						tdm.addTraffic(routeManager.getResult());
//					}
//					catch(NptException e)
//					{
//						dwdmManager.deleteLogicalLinks(logicalLinks, versionId);
//						log.error(e.getMessage(), e);
//						throw e;
//					}
//				}
//			}else
//			{
//				RouteBean rt = routes.get(0);
//				if(processDimensionResult)
//					routingManager.deleteRouteWithDimension(rsvpBean, rsvpBean.getID_NPT(), versionId);
//				else
//					tdm.addTraffic(routingManager.deleteRoute(rsvpBean, rsvpBean.getID_NPT(), versionId));
//				
//				RouteManager routeManager = new RouteManager(rsvpBean, rsvpBean, processDimensionResult, networkService, trafficManager, nptAddService, routingManager, getAddPersister());
//				try
//				{
//					routeManager.addRoute(rt, null, null);
//					if(!processDimensionResult)
//						tdm.addTraffic(routeManager.getResult());
//				}
//				catch(NptException e)
//				{
//					dwdmManager.deleteLogicalLinks(logicalLinks, rsvpBean.getVersionId());
//					throw e;
//				}
//			}
//			
//			telId = rsvpBean;
//		}
//		return telId;
//		// log.info("End of calling " + methodName + " executionTime=\"" +
//		// (System.currentTimeMillis() - begTime) + "\" milliseconds ");
//	}
	
	public Collection<Vpn> getByVersionIdAndRouterId(String versionId, String routerId){
		  Set<String> vpnIds = vpnRouterInstanceService
		            .getByVersionIdAndRouterId(versionId, routerId)
		            .stream()
		            .map(VpnRouterInstance::getVpnId)
		            .collect(Collectors.toSet());
		  
		return findAnyMatching(QVpn.vpn.versionId.eq(versionId)
				.and(QVpn.vpn.id.in(vpnIds)));
	}
	
	public Collection<Vpn> getVpnByRouterId(String versionId, String routerId) throws UcmdbException {

		Map<String, Vpn> map = new HashMap<String, Vpn>();

		if (routerId != null && !routerId.isEmpty()) {
			Router router = UcmdbServiceProvider.getInstance().getRouterService().findByVersionIdAndElementId(versionId,
					routerId);

			if (router == null)
				throw new UcmdbException(UcmdbI18nManager.getText("exception.router.notFound"));

			for (LightVPNRouterInstance vpnRouterInstance : getVpnRouterInstancesByNodeId(versionId, routerId)) {
				Vpn vpn = getVpnBeanById(versionId, vpnRouterInstance.getView().getVpnId());

				if (vpn != null)
					map.put(vpn.getId(), vpn);
			}
		}

		return new ArrayList<Vpn>(map.values());
	}

	public List<LightVPNRouterInstance> getVpnRouterInstancesByNodeId(String versionId, String nodeId) {
		List<LightVPNRouterInstance> filteredList = new ArrayList<LightVPNRouterInstance>();
		List<VpnRouterInstance> vpnRouterInstanceList = UcmdbServiceProvider.getInstance().getVpnRouterInstanceService()
				.findAnyMatching(QVpnRouterInstance.vpnRouterInstance.versionId.eq(versionId));

		if (vpnRouterInstanceList != null && !vpnRouterInstanceList.isEmpty()) {
			for (VpnRouterInstance vpnRouterInstance : vpnRouterInstanceList) {
				if (vpnRouterInstance.getRouterId().equals(nodeId)) {
					Vpn vpn = getVpnBeanById(versionId, vpnRouterInstance.getVpnId());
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

	public Vpn getVpnBeanById(String versionId, String vpnId) {
		if (vpnId == null)
			return null;

		Vpn vpn = findByVersionIdAndVpnId(versionId, vpnId);
		return vpn;
	}

	public List<String> getVpnNames(String versionId, String nodeId) throws UcmdbException {
		List<String> vpnNames = new ArrayList<String>();

		Router router = UcmdbServiceProvider.getInstance().getRouterService().findByVersionIdAndElementId(versionId,
				nodeId);

		if (router != null && router.getId() != null) {
			for (Vpn vpn : getVpnByRouterId(versionId, router.getId()))
				if (vpn.isL3Vpn())
					vpnNames.add(vpn.getName());
		}

		return vpnNames;
	}
	
	public Collection<Vpn> getByVersionIdAndRouterIdAndTechnology(String versionId, String routerId, CloudTechnology technology){
		Set<String> vpnIds = vpnRouterInstanceService
		            .getByVersionIdAndRouterId(versionId, routerId)
		            .stream()
		            .map(VpnRouterInstance::getVpnId)
		            .collect(Collectors.toSet());
		  
		return findAnyMatching(QVpn.vpn.versionId.eq(versionId)
				.and(QVpn.vpn.technology.eq(technology))
				.and(QVpn.vpn.id.in(vpnIds)));
	}
	
	public List<String> getVpnNamesByVersionIdAndRouterIdAndTechnology(String versionId, String routerId, CloudTechnology technology){
		QVpn vpn = QVpn.vpn;
	    QVpnRouterInstance vpnRouterInstance = QVpnRouterInstance.vpnRouterInstance;

	    return getJPAQueryFactory()
	            .select(vpn.name)
	            .from(vpn)
	            .where(
	                vpn.versionId.eq(versionId)
	                    .and(vpn.technology.eq(technology))
	                    .and(
	                        vpn.id.in(
	                        	getJPAQueryFactory()
	                                .select(vpnRouterInstance.vpnId)
	                                .from(vpnRouterInstance)
	                                .where(
	                                    vpnRouterInstance.versionId.eq(versionId)
	                                        .and(vpnRouterInstance.routerId.eq(routerId))
	                                )
	                        )
	                    )
	            )
	            .fetch();
	}

	public List<String> getVpnNames(String versionId) {
		return findAnyMatching(QVpn.vpn.versionId.eq(versionId))
				.stream().map(Vpn::getName).collect(Collectors.toList());
	}
}
