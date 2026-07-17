package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.OspfType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPData;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.Ospf;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.QOspf;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.AbstractInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfEntries;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.utils.ipmpls.IPSubnetUtils;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.repository.version.OspfRepository;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class OspfService extends UcmdbGenericEntityService<Ospf, String, OspfRepository> {

	@Autowired
	private OspfEntriesService ospfEntriesService;
	@Autowired
	private IPDataService ipDataService;

	public Ospf findByNepInterfaceId(String nodeId, String versionId) {
		return findAnyMatching(QOspf.ospf.versionId.eq(versionId).and(QOspf.ospf.nepInterfaceId.eq(nodeId))).stream()
				.findAny().orElse(null);
	}

	public void deleteOspf(String nodeId, String nepInterfaceId, String versionId, PossibleNodeType nodeType)
			throws UcmdbException {
		Category cat = null;
		String errorMessage = "";
		if (nodeId == null || nodeId.isEmpty()) {
			errorMessage = UcmdbI18nManager.getText("exception.nodeId.notNull");
			cat = Category.MUST_BE_NOT_NULL;
		} else {
			InvNode telecomNode = versionService.getTelecomNode(nodeId, nodeType, versionId);
			if (telecomNode == null) {
				errorMessage += "\n" + UcmdbI18nManager.getText("exception.node.notFound");
				cat = Category.MISSING_NODE;
			}
		}
		if (nepInterfaceId == null || nepInterfaceId.isEmpty()) {
			errorMessage += "\n" + UcmdbI18nManager.getText("exception.ipInterfaceProtocol.nepInterfaceId.notNull");
			cat = Category.MUST_BE_NOT_NULL;
		}
		if (!errorMessage.isEmpty()) {
			UcmdbException e = new UcmdbException(errorMessage);
			// e.setCat(cat);
			throw e;
		}

		Ospf ospf = loadById(nodeId);

		if (ospf == null)
			return;

		// remove associated record in OspfRoutingProtocol for the node id
		List<OspfRoutingProtocol> ospfRoutingProtocolList = (List<OspfRoutingProtocol>) versionService
				.getOspfRoutingByNodeId(versionId, nodeId);
		List<OspfEntries> ospfEntries = ospfEntriesService.findByOspfInterfaceId(nodeId);

		if (ospfRoutingProtocolList != null && ospfRoutingProtocolList.size() > 0) {
			for (OspfRoutingProtocol existingOspfRP : ospfRoutingProtocolList) {
				Set<OspfEntries> newEntries = null;
				if (existingOspfRP != null) {
					newEntries = new HashSet<OspfEntries>(ospfEntries);
					boolean isExist = false;
					for (OspfEntries entry : ospfEntries) {
						if (entry.getOspfInterfaceId() != null && entry.getOspfInterfaceId().equals(ospf.getId())) {
							newEntries.remove(entry);
							isExist = true;
							break;
						}
					}

				}
			}
		}

		delete(ospf);
	}

	public Ospf saveOspf(String nodeId, String ipDataId, Ospf clientOspf, String versionId) throws UcmdbException {
		Category cat = null;
		String errorMessage = "";
		String nepInterfaceId = clientOspf.getNepInterfaceId();
		String parentInterfaceId = clientOspf.getParentInterfaceId();
		Long vlanId = clientOspf.getVlanId();
		OspfType ospfType = clientOspf.getOspfType();
		try {
			versionService.validateIpInterfaceProtocol(nepInterfaceId, parentInterfaceId, vlanId, null, false, null,
					versionId);
		} catch (UcmdbException e) {
			errorMessage = e.getMessage();
		}

		if (nodeId == null || nodeId.isEmpty()) {
			errorMessage += "\n" + UcmdbI18nManager.getText("exception.nodeId.notNull");
			cat = Category.MUST_BE_NOT_NULL;
		} else {
			TelecomNodeBean<?> node = versionService.getTelecomNode(versionId, nodeId);
			if (node == null)
				errorMessage += "\n" + UcmdbI18nManager.getText("exception.node.notFound");
			cat = Category.MISSING_NODE;
		}

		IPData ip = null;
		if (ipDataId == null || ipDataId.isEmpty()) {
			// errorMessage += "\n" +
			// I18nManager.getText("exception.ipInterfaceProtocol.ipDataId.notNull");
			// cat = Category.MUST_BE_NOT_NULL;
		} else {
			ip = versionService.getIpData(versionId, ipDataId);
			if (ip == null) {
				UcmdbException e = new UcmdbException(
						errorMessage + UcmdbI18nManager.getText("exception.ipData.notFound"));
				e.setCat(Category.MISSING_IP_INTERCONNEC);
				throw e;
			} else if (ip.getIpStatus().equals(IPStatus.Free)
					|| (ip.getNodeId() != null && nepInterfaceId != null && !ip.getNodeId().equals(nepInterfaceId))) {
				UcmdbException e = new UcmdbException(errorMessage + UcmdbI18nManager
						.getTextParam("exception.saveOspf.ipDataNotFound.forTheInterface", ip.getIpAddress()));
				e.setCat(Category.MISSING_IP_INTERCONNEC);
				throw e;
			}
		}

		if (!errorMessage.isEmpty()) {
			UcmdbException e = new UcmdbException(errorMessage);
			e.setCat(cat);
			throw e;
		}

		// update/create ospf
		Ospf ospf = versionService.getOspfByNepInterfaceId(versionId, nepInterfaceId);

		if (ospf == null)
			ospf = new Ospf(getIdStatic());

		ospf.setNepInterfaceId(nepInterfaceId);
		ospf.setParentInterfaceId(parentInterfaceId);
		ospf.setVersionId(versionId);
		ospf.setOspfType(ospfType);
		ospf.setOspfCost(clientOspf.getOspfCost());
		ospf.setOspfIdpSync(clientOspf.getOspfIdpSync());
		ospf.setOspfKeychainName(clientOspf.getOspfKeychainName());
		ospf.setOspfkeyId(clientOspf.getOspfkeyId());
		ospf.setOspfMode(clientOspf.getOspfMode());
		ospf.setOspfTextType(clientOspf.getOspfTextType());
		ospf.setOspfTimerLdpSync(clientOspf.getOspfTimerLdpSync());
		ospf.setOspfTimerHello(clientOspf.getOspfTimerHello());
		ospf.setOspfTimerDead(clientOspf.getOspfTimerDead());

		if (ip != null)
			saveOspfRoutingEntryByOspf(ospf, ip.getIpAddress(), ip.getMask(), nodeId, versionId);

//		VersionUpdateManager.getInstance().addOspf(versionId, ospf);
//		getAddPersister().addIpInterfaceProtocol(ospf);

		save(ospf);

		return ospf;
	}

	public SubInterface getSubInterfaceByIdAndInterfaceId(String versionId, String parentInterfaceId,
			String subInterfaceId) throws UcmdbException {
		if (parentInterfaceId == null || parentInterfaceId.isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getText("exception.nodeId.notNull"));

		if (subInterfaceId == null || subInterfaceId.isEmpty())
			throw new UcmdbException(
					UcmdbI18nManager.getText("exception.ipInterfaceProtocol.parentInterfaceId.notNull"));

		NodeInterfaceBean nodeInterface = versionService.getNodeInterfaceBean(versionId, parentInterfaceId);
		AbstractInterface abstractInterface = null;

		if (nodeInterface == null) {
			abstractInterface = UcmdbServiceProvider.getInstance().getLogicalInterfaceService()
					.findByIdAndVersionId(parentInterfaceId, versionId);
			if (abstractInterface == null)
				throw new UcmdbException(UcmdbI18nManager.getText("exception.interface.notFound"));
		} else
			abstractInterface = nodeInterface.getNodeInterface();

		for (SubInterface subI : abstractInterface.getSubInterfaces())
			if (subI.getId() != null && subI.getId().equals(subInterfaceId))
				return subI;

		throw new UcmdbException(UcmdbI18nManager.getText("exception.subInterface.notFound"));
	}

	private void saveOspfRoutingEntryByOspf(Ospf ospf, String ipAddress, String subnetMask, String nodeId,
			String versionId) {
		// create ospEntries
		Collection<OspfRoutingProtocol> ospfRoutingProtocolList = versionService.getOspfRoutingByNodeId(versionId,
				nodeId);

		OspfRoutingProtocol existingOspfRP = null;

		if (ospfRoutingProtocolList == null || ospfRoutingProtocolList.size() == 0)
			ospfRoutingProtocolList = new ArrayList<OspfRoutingProtocol>();
		else
			existingOspfRP = (OspfRoutingProtocol) ((ospfRoutingProtocolList.toArray())[0]);

		OspfRoutingProtocol OspfRP = null;
		if (existingOspfRP == null) {
			OspfRP = new OspfRoutingProtocol(getIdStatic());// create routing protocols
			TelecomNodeBean<?> node = versionService.getTelecomNode(versionId, nodeId);
			OspfRP.setNodeType(node.getNeType());
			OspfRP.setNodeId(nodeId);
			OspfRP.setProcessId(10);
			OspfRP.setAsbr(false);
			OspfRP.setVersionId(versionId);
		} else
			OspfRP = existingOspfRP;

		OspfEntries relatedOspfEntry = null;

		if (OspfRP.getOspfEntries() == null || OspfRP.getOspfEntries().isEmpty())
			OspfRP.setOspfEntries(new HashSet<OspfEntries>());
		else {
			for (OspfEntries entry : OspfRP.getOspfEntries())
				if (entry.getOspfInterfaceId() != null && entry.getOspfInterfaceId().equals(ospf.getId())) {
					relatedOspfEntry = entry;
					break;
				}
		}

		if (relatedOspfEntry == null) {
			relatedOspfEntry = new OspfEntries(getIdStatic());
			relatedOspfEntry.setOspfInterfaceId(ospf.getId());
		}

		String networkIp = "";

		if (subnetMask.trim().equals("255.255.255.255"))
			networkIp = ipAddress;
		else {
			IPSubnetUtils interface1IpUtils = new IPSubnetUtils(ipAddress, subnetMask);
			networkIp = interface1IpUtils.getInfo().getNetworkAddress();
		}

		relatedOspfEntry.setNetworkIp(networkIp);
		relatedOspfEntry.setGenericMask(subnetMask);
		relatedOspfEntry.setArea("0");
		relatedOspfEntry.setVersionId(versionId);

		// save ospf routing protocol and entries
//		OspfRP.getEntries().add(relatedOspfEntry);
//		getAddPersister().addOspfRoutingProtocol(OspfRP);
//		getVersionRegistry().getOspfRoutingProtocolRepository().load(versionId, OspfRP);
		ospfEntriesService.save(relatedOspfEntry);
		UcmdbServiceProvider.getInstance().getOspfRoutingProtocolService().save(OspfRP);
	}
}
