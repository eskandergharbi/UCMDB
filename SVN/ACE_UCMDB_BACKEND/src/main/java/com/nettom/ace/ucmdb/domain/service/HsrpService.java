package com.nettom.ace.ucmdb.domain.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPData;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPRange;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.Hsrp;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.QHsrp;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.AbstractInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.service.model.IpDataReport;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.repository.version.HsrpRepository;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class HsrpService extends UcmdbGenericEntityService<Hsrp, String, HsrpRepository> {

	@Autowired
	private IPDataService ipDataService;

	public Hsrp findByVersionIdAndHsrpId(String versionId, String hsrpId) {
		return getRepository().findByVersionIdAndHsrpIp(versionId, hsrpId);
	}

	public Hsrp getHsrpByVersionIdAndIp(String versionId, String hsrpIp) {
		if (hsrpIp == null)
			return null;
		return getJPAQueryFactory().select(QHsrp.hsrp).from(QHsrp.hsrp)
				.where(QHsrp.hsrp.versionId.eq(versionId).and(QHsrp.hsrp.hsrpIp.eq(hsrpIp))).fetchOne();
	}

	public Hsrp saveHsrp(InvNode ne, IPData ip, String versionId, boolean isAutoImporter) throws UcmdbException {
		if (ip == null || ip.getIpAddress() == null || ip.getIpAddress().isEmpty() || ip.getMask() == null
				|| ip.getMask().isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getText("exception.hsrp.hsrpIp.missingData"));

		Hsrp hsrp = null;
		String ipNodeId = null;

		if (ip.getId() != null)
			hsrp = findByVersionIdAndHsrpId(versionId, ip.getId());

		if (hsrp != null)
			ipNodeId = hsrp.getId();

		ipDataService.checkUsedIpByNodeId("HSRP", ne, ip, ipNodeId, versionId, null);

		if (hsrp == null)
			hsrp = new Hsrp(getIdStatic());

		String ipId =ipDataService.saveIPAddressing(ne, hsrp.getId(), null, null, ip, versionId, isAutoImporter, null);
		IPData hsrpIp = versionService.getIpData(versionId, ipId);

		hsrp.setHsrpIp(hsrpIp.getId());
		hsrp.setVersionId(versionId);

//		VersionUpdateManager.getInstance().addHsrp(versionId, hsrp);
//		getAddPersister().addHsrp(hsrp);

		save(hsrp);

		return hsrp;
	}

	
	public boolean IsDownInterface(Object ipNodeOwner, String versionId) throws UcmdbException {
		if (ipNodeOwner == null)
			return true;

		// Case 1: IP directly on the node interface
		if (ipNodeOwner instanceof AbstractInterface) {
			AbstractInterface nodeInterface = (AbstractInterface) ipNodeOwner;
			if (InterfaceState.DOWN.equals(nodeInterface.getNodeState()))
				return true;
		} else if (ipNodeOwner instanceof NodeInterfaceBean) {
			NodeInterfaceBean nodeInterface = (NodeInterfaceBean) ipNodeOwner;
			if (InterfaceState.DOWN.equals(nodeInterface.getNodeState()))
				return true;
		} else if (ipNodeOwner instanceof SubInterface) {
			SubInterface subInterface = (SubInterface) ipNodeOwner;
			if (InterfaceState.DOWN.equals(subInterface.getNodeState()))
				return true;
		}

		return false;
	}

	public Hsrp getHsrpByIp(String versionId, String hsrpIp) {
		if (hsrpIp == null)
			return null;

		for (Hsrp hsrp : findAnyMatching(QHsrp.hsrp.versionId.eq(versionId))) {
			IPData ipData = ipDataService.loadById(hsrp.getHsrpIp());

			if (ipData != null && ipData.getId() != null)
				if (hsrp.getHsrpIp() != null && ipData.getIpAddress() != null && ipData.getIpAddress().equals(hsrpIp))
					return hsrp;
		}
		return null;
	}

	public UcmdbException ipAlreadyUsedException(InvNode ne, String selectedInterfaceName, IPData newIpData,
			IPData usedIp, String versionId, String nodeId) {
		IPData ipForChecking = new IPData();
		ipForChecking.setIpAddress(newIpData.getIpAddress());
		ipForChecking.setNodeId(nodeId);
		ipForChecking.setRouteDomain(newIpData.getRouteDomain());

		List<IpDataReport> reports = ipDataService.getIpDataReport(Arrays.asList(usedIp, ipForChecking), versionId);
		IpDataReport usedReport = reports.isEmpty() ? null : reports.get(0);

		String errorMessage = ImporterErrorTemplate.getIpAlreadyUsedeMessage(ne.getNodeType().toString(), ne.getName(),
				selectedInterfaceName, newIpData.getIpAddress(),
				usedReport != null ? usedReport.getNodeType() : "UNKNOWN",
				usedReport != null ? usedReport.getNodeName() : "UNKNOWN",
				usedReport != null ? usedReport.getInterfaceName() : "UNKNOWN");

		UcmdbException e = new UcmdbException(errorMessage, NeTypes.IPDATA, Category.IP_ALREADY_USED);
//	    e.setErrorType(ErrorAlarm.NETWORK_WARN);
		return e;
	}
}
