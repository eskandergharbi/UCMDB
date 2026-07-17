package com.nettom.ace.ucmdb.domain.service.common;

import java.util.UUID;

import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceStatus;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.service.NodeInterfaceService;
import com.nettom.ace.ucmdb.domain.service.NodeInterfaceStatusService;
import com.nettom.ace.ucmdb.domain.service.view.InvNetworkElementService;

//@SuppressWarnings("rawtypes")
public class InterfaceConfigurationServerCsvHandler extends ServerCsvHandler {

	private NodeInterfaceService nodeInterfaceService;
	private NodeInterfaceStatusService nodeInterfaceStatusService;
	private InvNetworkElementService invNetworkElementService;

	public InterfaceConfigurationServerCsvHandler(Attribute[] attributes, String versionId,
			InvNetworkElementService invNetworkElementService, NodeInterfaceService nodeInterfaceService,
			NodeInterfaceStatusService nodeInterfaceStatusService) {
		super(attributes, versionId);

		this.invNetworkElementService = invNetworkElementService;
		this.nodeInterfaceService = nodeInterfaceService;
		this.nodeInterfaceStatusService = nodeInterfaceStatusService;
	}

	@Override
	public void startDocument() {
		super.startDocument();
//		initCache();
	}

//	private void initCache() {
//		
//		////////////////////////////
//		routerCache = new NetworkElementCache<Router>(o -> o.getName(), o -> o.getObjectId());
//		routerCache.init(NepRegistry.getVersion().getRouterRepository().findAll(versionId));
//		
//		mduCache = new NetworkElementCache<MDU>(o -> o.getName(), o -> o.getObjectId());
//		mduCache.init(NepRegistry.getVersion().getMduRepository().findAll(versionId));
//		
//		mtanCache = new NetworkElementCache<MultiTechnologyAccess>(o -> o.getName(), o -> o.getObjectId());
//		mtanCache.init(NepRegistry.getVersion().getMultiTechnologyAccessRepository().findAll(versionId));
//		
//		osCache = new NetworkElementCache<OpticalSplitter>(o -> o.getName(), o -> o.getObjectId());
//		osCache.init(versionService.getOpticalSplitters(versionId));
//		
//		ontCache = new NetworkElementCache<ONT>(o -> o.getName(), o -> o.getObjectId());
//		ontCache.init(versionService.getONTs(versionId));
//		
//		////////////////////////////
//	}

	@Override
	public void line(String[] _cols, int _lineNumber) {
		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			// NE Type
			String neType = valueTab[0];
			// NE Name
			String neName = valueTab[1];
			// Interface key
			String interface1Key = valueTab[2];
			// status
			String status = valueTab[3];

			if (neType == null || neType.isEmpty()) {
				addError("ucmdb.error.missing.ne.type", Category.MISSING_MANDATAROY_ATTRIBUTES, _lineNumber);
				return;
			}

			if (neName == null || neName.isEmpty()) {
				addError("ucmdb.error.missing.ne.name", Category.MISSING_MANDATAROY_ATTRIBUTES, _lineNumber);
				return;
			}

			if (interface1Key == null || interface1Key.isEmpty()) {
				addError("ucmdb.error.missing.interface.key", Category.MISSING_MANDATAROY_ATTRIBUTES, _lineNumber,
						neType, neName);
				return;
			}

			if (status == null || status.isEmpty()) {
				addError("ucmdb.error.missing.interface.status", Category.MISSING_MANDATAROY_ATTRIBUTES, _lineNumber,
						neType, neName, interface1Key);
				return;
			}

			PossibleNodeType nodeType;
			try {
				nodeType = PossibleNodeType.valueOfType(neType);
			} catch (Exception e) {
				addError("ucmdb.error.unknown.ne.type", Category.INVALID_FORMAT, _lineNumber, neType, neName,
						interface1Key);
				return;
			}

			InvNetworkElement ne = invNetworkElementService.findFirstByNameOrObjectId(versionId, neName);
//			versionService.findByObjectIdAndNodeTypeAndVersionId(neName, nodeType, versionId);

			if (ne == null) {
				addError("ucmdb.error.ne.not.found", Category.MISSING_OBJECT, _lineNumber, neType, neName,
						interface1Key);
				return;
			}

			NodeInterfaceBean port1 = nodeInterfaceService.getNodeInterfaceByKey(ne, interface1Key);

			if (port1 == null) {
				addError("ucmdb.error.interface.not.found", Category.MISSING_OBJECT, _lineNumber, neType, neName,
						interface1Key);
				return;
			}

			NodeInterfaceStatus interfaceStatus = nodeInterfaceStatusService.findNodeInterfaceStatusByName(status);

			if (interfaceStatus == null) {
				addError("ucmdb.error.interface.status.not.found", Category.MISSING_OBJECT, _lineNumber, neType, neName,
						interface1Key, status);
				return;
			}

			StringBuffer portConfig = new StringBuffer();
			portConfig.append("[Interface Config: ");
			portConfig.append("NE Type: ").append(neType);
			portConfig.append(" NE: ").append(neName);
			portConfig.append(" Port: ").append(interface1Key);
			portConfig.append(" Status: ").append(status).append("]");
			try {
//				connectionService.persistPort(port1.getKey(), ne, versionId);
//				port1 = NepServices.getPhyInfoService().getNodeInterfaceByKey(ne, port1.getKey());
				port1.setNodeInterfaceStatus(interfaceStatus.getId());
				port1.getNodeInterface().setVersionId(versionId);

				NodeInterface nodeInterface = nodeInterfaceService
						.findByTelecomNodeIdAndVersionIdAndInterfaceName(ne.getId(), versionId, interface1Key);
				if (nodeInterface == null || nodeInterface.getId() == null)
					port1.getNodeInterface().setId(UUID.randomUUID().toString().replaceAll("-", ""));
				else
					port1.getNodeInterface().setId(nodeInterface.getId());

				port1.getNodeInterface().setNodeId(ne.getId());
//				port1.getNodeInterface().setInterfaceType(ne.getNodeType());
				nodeInterfaceService.save(port1.getNodeInterface());
			} catch (Exception e) {
				getLogger().error(e.toString());
				addError(portConfig.toString() + e.getMessage(), Category.UNKNOWN_CATEGORY, _lineNumber);
			}
		}
	}

//	Map<String, NetworkElementCache<NodeInterfaceBean>> ospPortCache = new HashMap<>();
//
//	private NodeInterfaceBean findPort(InvNode ne, String portKey) {
//
//		try {
////			NetworkElementCache<NodeInterfaceBean> cache = ospPortCache.get(ne.getID_NPT());
//
//			if (cache == null) {
//				cache = new NetworkElementCache<>(NodeInterfaceBean::getName, NodeInterfaceBean::getKey);
//				cache.init(getPhyInfoService().getAllInterfaces(ne).stream().collect(Collectors.toList()));
//
//				ospPortCache.put(ne.getID_NPT(), cache);
//			}
//
//			if (cache != null)
//				return cache.findByNameOrObjectId(portKey);
//		} catch (Exception e) {
//			log.error(e, e);
//		}
//
//		return null;
//	}
//
//	private TelecomNodeBean findNe(PossibleNodeType neType, String elementId) {
//
//		if (neType != null) {
//			switch (neType) {
//			case Router:
//				return routerCache.findByNameOrObjectId(elementId);
//			case MultiTechnologyAccess:
//				return mtanCache.findByNameOrObjectId(elementId);
//			case MDU:
//				return mduCache.findByNameOrObjectId(elementId);
//			case Optical_Splitter:
//				return osCache.findByNameOrObjectId(elementId);
//			case ONT:
//				return ontCache.findByNameOrObjectId(elementId);
//
//			default:
//				return versionService.getTelecomNodeByObjectId(versionId, elementId, neType.name());
//			}
//		}
//
//		return null;
//	}

	@Override
	public void endDocument() {
		super.endDocument();

		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}
}