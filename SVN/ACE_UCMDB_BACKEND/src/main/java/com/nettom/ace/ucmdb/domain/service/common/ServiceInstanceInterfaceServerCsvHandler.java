package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.Encapsulation;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.ServiceInstanceType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.BDInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QServiceInstanceInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ServiceInstanceInterface;
import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.service.NodeInterfaceService;
import com.nettom.ace.ucmdb.domain.service.ServiceInstanceInterfaceService;
import com.nettom.ace.ucmdb.domain.utils.VIDValidation;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class ServiceInstanceInterfaceServerCsvHandler extends ServerCsvHandler {

	private static final Log log = LogFactory.getLog(ServiceInstanceInterfaceServerCsvHandler.class);

	private ServiceInstanceInterfaceService serviceInstanceInterfaceService;
	private NodeInterfaceService nodeInterfaceService;

	public ServiceInstanceInterfaceServerCsvHandler(Attribute[] attributes, String versionId,
			ServiceInstanceInterfaceService serviceInstanceInterfaceService,
			NodeInterfaceService nodeInterfaceService) {
		super(attributes, versionId);
		this.serviceInstanceInterfaceService = serviceInstanceInterfaceService;
		this.nodeInterfaceService = nodeInterfaceService;
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {

		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				boolean result = true;
				StringBuffer message = new StringBuffer();

				String objectId = valueTab[0];
				String objectType = valueTab[1];
				String interfaceName = valueTab[2];
				String serviceInstanceName = valueTab[3];
				String type = valueTab[4];
				String bridgeDomain = valueTab[5];
				String encapsulation = valueTab[6];
				String vid = valueTab[7];
				String state = valueTab[8];
				try {
					testServiceInstanceInterface(objectId, objectType, interfaceName, serviceInstanceName,
							encapsulation, vid, type, state);
				} catch (UcmdbException e) {
					result = false;
					message.append(e.getMessage());
				}

				InvNode node = versionService.findByObjectIdAndNodeTypeAndVersionId(objectId,
						PossibleNodeType.valueOfType(objectType), versionId);

				if (node == null) {
					result = false;
					message.append("Node not found : " + objectId + "\n");
				}

				if (result == false)
					addError("ucmdb.exception.service.instance.interface.importerror", _lineNumber, message.toString());
				else {
					List<String> row = new ArrayList<String>();
					row.add(0, objectId);
					row.add(1, objectType);
					row.add(2, interfaceName);
					row.add(3, serviceInstanceName);
					row.add(4, type);
					row.add(5, bridgeDomain);
					row.add(6, encapsulation);
					row.add(7, vid);
					row.add(8, state);
					lineList.add(row);
				}
			} catch (Exception e) {
				log.error(e);
			}
		}
	}

	@Override
	public void endDocument() {

		if (lineList.size() != 0) {
			try {
				for (int i = 0; i < lineList.size(); i++) {
					List<String> link = lineList.get(i);
					if (link != null) {
						String objectId = link.get(0).trim();
						String objectType = link.get(1).trim();
						String interfaceName = link.get(2).trim();
						String serviceInstanceName = link.get(3).trim();
						String type = link.get(4).trim();
						String bridgeDomain = link.get(5).trim().isEmpty() ? null : link.get(5).trim();
						String encapsulation = link.get(6).trim();
						String vid = link.get(7).trim();
						String state = link.get(8).trim();

						Integer serviceInstaIndex = Integer.parseInt(
								serviceInstanceName.trim().split(NptConstants.SERVICEINSTANCE_NAME_PREFIX)[1].trim());

//						TelecomNodeBean<?> node = versionService.getTelecomNodeByNodeTypeAndObjectId(objectType,
//								objectId, versionId);

						InvNode node = versionService.findByObjectIdAndNodeTypeAndVersionId(objectId,
								PossibleNodeType.valueOfType(objectType), versionId);

						try {
							NodeInterfaceBean nodeInterface = nodeInterfaceService.getNodeInterfaceByName(versionId,
									node, interfaceName);

							if (bridgeDomain != null && !bridgeDomain.isEmpty()
									&& !bridgeDomain.equals(NptConstants.SERVICEINSTANCE_BD_ENCAPSULATION)) {
								LogicalInterface l = versionService.getLogicalInterfaceByNodeAndName(versionId,
										node.getId(), bridgeDomain);
								if (l == null)
									throw new UcmdbException(UcmdbI18nManager.getTextParam(
											"ucmdb.exception.serviceInstance.bdi.notExist", bridgeDomain));

								if (!(l instanceof BDInterface))
									throw new UcmdbException(UcmdbI18nManager.getTextParam(
											"ucmdb.exception.serviceInstance.shouldAssign.to.bdi",
											serviceInstanceName));

								bridgeDomain = l.getId();
							}

							boolean isdot1q = encapsulation.equals(Encapsulation.dot1q.toString());
							boolean isValid = VIDValidation.validateVIDFormat(isdot1q, vid);

							if (!isValid)
								throw new UcmdbException(UcmdbI18nManager
										.getTextParam("ucmdb.exception.serviceInstance.vid.wrongFormat", vid));

							ServiceInstanceType serviceInsType = ServiceInstanceType.fromString(type);
							InterfaceState serviceInstState = InterfaceState.fromString(state);

							ServiceInstanceInterface serviceIns = null;
							try {
								serviceIns = getServiceInstanceByIndex(versionId, node, interfaceName,
										serviceInstaIndex);
							} catch (UcmdbException e) {
								log.error(e);
							}

							if (serviceIns == null) {
								serviceIns = new ServiceInstanceInterface();
								serviceIns.setId(UUID.randomUUID().toString().replaceAll("-", "").toUpperCase());

//								nodeInterface.getServiceInstances().add(serviceIns);
							}

							serviceIns.setServiceInstanceId(serviceInstaIndex);
							serviceIns.setServiceInstanceType(serviceInsType);
							serviceIns.setBridgeDomain(bridgeDomain);
							serviceIns.setEncapsulation(Encapsulation.fromString(encapsulation));
							serviceIns.setVid(vid);
							serviceIns.setState(serviceInstState);
							
							System.out.println(nodeInterface.getNodeId());

							nodeInterface.setId(UUID.randomUUID().toString().replaceAll("-", "").toUpperCase());
							nodeInterface.getNodeInterface().setNodeId(nodeInterface.getNode().getId());
							nodeInterface.getNodeInterface().setVersionId(versionId);

							UcmdbServiceProvider.getInstance().getNodeInterfaceService()
									.save(nodeInterface.getNodeInterface());

							serviceIns.setNodeInterfaceId(nodeInterface.getNodeInterface().getId());

							serviceInstanceInterfaceService.save(serviceIns);
//							addPersister.addServiceInstanceInterface(serviceIns);

							// TODO
//							addPersister.addNodeInterface(nodeInterface.getNodeInterface());
//							NepServices.getPhyInfoService().addInterface(node, nodeInterface);
//							VersionUpdateManager.getInstance().addNodeInterfaceBean(versionId, nodeInterface);
						} catch (UcmdbException e) {
							addError(e.getMessage(), e.getCat());
						}

					}
				}
			} catch (Exception e) {
				throw new RuntimeException(e);
			}
		}

		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

	public void testServiceInstanceInterface(String objectId, String objectType, String interfaceName,
			String serviceInstanceName, String encapsulation, String vid, String type, String state)
			throws UcmdbException {

		String message = UcmdbI18nManager.getTextParam("ucmdb.exception.serviceInstance.missing.data",
				serviceInstanceName);
		boolean added = true;

		if (objectId == null || objectId.isEmpty()) {
			message += "\n" + UcmdbI18nManager.getText("ucmdb.exception.objectId.notNull");
			added = false;
		} else if (objectId.length() > 100) {
			message = "\n" + UcmdbI18nManager.getText("ucmdb.exception.objectId.less.characters");
			added = false;
		}

		if (objectType == null || objectType.isEmpty()) {
			message += "\n" + UcmdbI18nManager.getText("ucmdb.exception.nodeType.notNull");
			added = false;
		} else if (objectType.length() > 100) {
			message = "\n" + UcmdbI18nManager.getText("ucmdb.exception.nodeType.less.characters");
			added = false;
		}

		if (interfaceName == null || interfaceName.isEmpty()) {
			message += "\n" + UcmdbI18nManager.getText("ucmdb.exception.serviceInstance.interface.notNull");
			added = false;
		} else if (interfaceName.length() > 100) {
			message = "\n" + UcmdbI18nManager.getText("ucmdb.exception.serviceInstance.interface.less.characters");
			added = false;
		}

		if (serviceInstanceName == null || serviceInstanceName.isEmpty()) {
			message += "\n" + UcmdbI18nManager.getText("ucmdb.exception.serviceInstance.name.notNull");
			added = false;
		} else {
			if (!serviceInstanceName.startsWith(NptConstants.SERVICEINSTANCE_NAME_PREFIX)) {
				message += "\n" + UcmdbI18nManager.getTextParam("ucmdb.exception.serviceInstance.name.wrongFormat",
						serviceInstanceName);
				added = false;
			} else {
				String[] n = serviceInstanceName.trim().split(NptConstants.SERVICEINSTANCE_NAME_PREFIX);
				String bdiId = "";
				if (n.length > 1)
					bdiId = n[1].trim();

				try {
					Integer.parseInt(bdiId);
				} catch (NumberFormatException e) {
					message += "\n" + UcmdbI18nManager.getTextParam("ucmdb.exception.bdInterface.name.wrongFormat",
							serviceInstanceName);
					added = false;
				}
			}
		}

		if (type == null || type.trim().isEmpty()) {
			message += "\n" + UcmdbI18nManager.getText("ucmdb.exception.serviceInstance.type.notNull");
			added = false;
		} else if (ServiceInstanceType.fromString(type.trim()) == null) {
			message += "\n" + UcmdbI18nManager.getTextParam("ucmdb.exception.serviceInstance.type.notvalid", type);
			added = false;
		}

		if (state == null || state.trim().isEmpty()) {
			message += UcmdbI18nManager.getTextParam("ucmdb.exception.physicalConfiguration.stateShouldBeFiled");
			added = false;
		} else if (!state.trim().equals(InterfaceState.UP.toString())
				&& !state.trim().equals(InterfaceState.DOWN.toString())) {
			message += UcmdbI18nManager.getTextParam("ucmdb.exception.serviceInstance.stateIncorrect", state);
			added = false;
		}

		if (encapsulation == null || encapsulation.trim().isEmpty()) {
			message += UcmdbI18nManager.getTextParam("ucmdb.exception.serviceInstance.encapsulation.notNull");
			added = false;
		} else if (Encapsulation.fromString(encapsulation.trim()) == null) {
			message += UcmdbI18nManager.getTextParam("ucmdb.exception.serviceInstance.encapsulation.incorrect",
					encapsulation);
			added = false;
		} else if (Encapsulation.fromString(encapsulation.trim()).equals(Encapsulation.dot1q)) {
			if (vid == null || vid.trim().isEmpty()) {
				message += UcmdbI18nManager.getTextParam("ucmdb.exception.serviceInstance.vid.shouldFilled");
				added = false;
			}
		}

		if (!added) {
			UcmdbException e = new UcmdbException(message);
			throw e;
		}
	}

	public ServiceInstanceInterface getServiceInstanceByIndex(String versionId, InvNode telecomNode,
			String interfaceName, Integer serviceInstanceIndex) throws UcmdbException {
		if (serviceInstanceIndex == null) {
			UcmdbException e = new UcmdbException(
					UcmdbI18nManager.getText("ucmdb.exception.serviceInstance.serviceInsId.notNull"));
			e.setCat(Category.MUST_BE_NOT_NULL);
			throw e;
		}
		UcmdbException nptException = null;
		try {
			NodeInterfaceBean nodeInterface = nodeInterfaceService.getNodeInterfaceByName(versionId, telecomNode,
					interfaceName);
			if (nodeInterface != null) {
				NodeInterface node = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
						.findByTelecomNodeIdAndVersionIdAndInterfaceName(telecomNode.getId(), versionId, interfaceName);

				if (node != null)
//				for (ServiceInstanceInterface s : nodeInterface.getServiceInstances())
					for (ServiceInstanceInterface s : serviceInstanceInterfaceService
							.findAnyMatching(QServiceInstanceInterface.serviceInstanceInterface.nodeInterfaceId
									.eq(node.getId())))
						if (s.getServiceInstanceId() != null && s.getServiceInstanceId().equals(serviceInstanceIndex))
							return s;
			}
		} catch (UcmdbException e) {
			nptException = e;
		}

		if (nptException != null)
			throw nptException;

		return null;
//		UcmdbException e = new UcmdbException(
//				UcmdbI18nManager.getTextParam("ucmdb.exception.serviceInstance.notFoundforNode", serviceInstanceIndex,
//						interfaceName, telecomNode.toString()));
//		e.setCat(Category.MISSING_INTERFACE);
//		throw e;
	}
}
