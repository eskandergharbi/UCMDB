package com.nettom.ace.ucmdb.ui.form;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import com.mobinets.nep.client.app.HasLogger;
import com.nettom.ace.ucmdb.domain.exception.ValidationException;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.AbstractInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.VirtualInterface;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvIPDataV6;
import com.nettom.ace.ucmdb.domain.service.LogicalInterfaceService;
import com.nettom.ace.ucmdb.domain.service.NodeInterfaceService;
import com.nettom.ace.ucmdb.domain.service.VirtualInterfaceService;
import com.nettom.ace.ucmdb.domain.service.view.InvIPDataV6Service;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.ui.common.IPv6AddressField;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.data.provider.ListDataProvider;

public class IpDataV6IpSettingsEditForm extends CommonEditForm<InvIPDataV6> implements HasLogger {

	private static final long serialVersionUID = 5668558040343265903L;

	public static final String LABEL_INTERFACE = getTranslation("ucmdb.view.ipdata.label.interface");
	public static final String LABEL_IP = getTranslation("ucmdb.view.ipdata.label.ip");
	public static final String LABEL_GATEWAY = getTranslation("ucmdb.view.ipdatav6.label.gateway");
	public static final String LABEL_LINKLOCAL = getTranslation("ucmdb.view.ipdatav6.label.linklocal");

	public static final String VALID_INTERFACE_REQUIRED = getTranslation(
			"ucmdb.view.ipdata.validation.interface.required");
	public static final String VALID_IP_REQUIRED = getTranslation("ucmdb.view.ipdata.validation.ip.required");

	private ComboBox<AbstractInterface> interfacesCBox;
	private IPv6AddressField ipField;
	private IPv6AddressField gatewayField;
	private IPv6AddressField linkLocalField;

	private final String nodeId;
	private final LogicalInterfaceService logicalInterfaceService;
	private final NodeInterfaceService nodeInterfaceService;
	private final InvIPDataV6Service invIPDataV6Service;
	private VirtualInterfaceService virtualInterfaceService;
	private AbstractInterface oldInterface = null;

	public IpDataV6IpSettingsEditForm(String nodeId) {
		this.nodeId = nodeId;

		this.logicalInterfaceService = UcmdbServiceProvider.getInstance().getLogicalInterfaceService();
		this.nodeInterfaceService = UcmdbServiceProvider.getInstance().getNodeInterfaceService();
		this.virtualInterfaceService = UcmdbServiceProvider.getInstance().getVirtualInterfaceService();
		this.invIPDataV6Service = UcmdbServiceProvider.getInstance().getInvIPDataV6Service();

		interfacesCBox = new ComboBox<>(LABEL_INTERFACE);
		fillInterfacesCBox();
		interfacesCBox.setItemLabelGenerator(item -> item != null ? item.getInterfaceName() : "");

		ipField = new IPv6AddressField(LABEL_IP);
		ipField.setShowPrefix(true);

		gatewayField = new IPv6AddressField(LABEL_GATEWAY);
		gatewayField.setShowPrefix(false);

		linkLocalField = new IPv6AddressField(LABEL_LINKLOCAL);
		// link-local should not have prefix
		linkLocalField.setShowPrefix(false);

		add(interfacesCBox, ipField, gatewayField, linkLocalField);
	}

	private void fillInterfacesCBox() {
		try {
			List<AbstractInterface> allInterfaces = new ArrayList<>();
			Collection<NodeInterface> nodeInterfaces = nodeInterfaceService.findByTelecomNodeIdAndVersionId(nodeId,
					getSelectedVersionId());
			if (nodeInterfaces != null)
				allInterfaces.addAll(nodeInterfaces);

			Collection<LogicalInterface> logicalInterfaces = logicalInterfaceService.findByNodeIdAndVersionId(nodeId,
					getSelectedVersionId());
			if (logicalInterfaces != null)
				allInterfaces.addAll(logicalInterfaces);

			Collection<VirtualInterface> virtualInterfaces = virtualInterfaceService.findByNodeIdAndVersionId(nodeId,
					getSelectedVersionId());
			if (virtualInterfaces != null)
				allInterfaces.addAll(virtualInterfaces);

			interfacesCBox.setItems(allInterfaces);
		} catch (Exception e) {
			getLogger().warn("Error fetching interfaces", e);
		}
	}

	public void setFields(InvIPDataV6 ipDataV6) {
		ipField.clear();
		gatewayField.clear();
		linkLocalField.clear();

		if (ipDataV6.getIpAddress() != null)
			ipField.setValue(ipDataV6.getIpAddress());
		if (ipDataV6.getGateway() != null)
			gatewayField.setValue(ipDataV6.getGateway());

		setInterfaceByNameAndId(ipDataV6.getNodeId(), ipDataV6.getInterfaceName());
	}

	private void setInterfaceByNameAndId(String nodeId, String interfaceName) {
		if (nodeId == null || interfaceName == null)
			return;
		
		if(oldInterface != null) {
			// same interface
			if(nodeId.equals(oldInterface.getId()) && interfaceName.equals(oldInterface.getInterfaceName()))
				interfacesCBox.setValue(oldInterface);
		}
		oldInterface = null;
		@SuppressWarnings("unchecked")
		ListDataProvider<AbstractInterface> provider = (ListDataProvider<AbstractInterface>) interfacesCBox
				.getDataProvider();
		AbstractInterface matchedInterface = provider.getItems().stream()
				.filter(i -> i.getId().equals(nodeId) && i.getInterfaceName().equals(interfaceName)).findFirst()
				.orElse(null);

		if (matchedInterface != null) {
			oldInterface = matchedInterface;
			interfacesCBox.setValue(matchedInterface);
		}	
	}

	public void save(InvIPDataV6 invIPDataV6) {
		try {
			AbstractInterface selectedInterface = interfacesCBox.getValue();
			if (selectedInterface == null)
				throw new ValidationException(VALID_INTERFACE_REQUIRED);

			String ipAddress = ipField.getValue();
			String gateway = gatewayField.getValue();
			String linkLocal = linkLocalField.getValue();

			if (ipAddress == null || ipAddress.isEmpty())
				throw new ValidationException(VALID_IP_REQUIRED);

			Integer prefix = null;
			if (ipAddress.contains("/")) {
				prefix = Integer.parseInt(ipAddress.split("/")[1]);
			}

			if (gateway != null && gateway.isEmpty())
				gateway = null;
			if (linkLocal != null && linkLocal.isEmpty())
				linkLocal = null;

			if ((gatewayField.isInvalid() && gateway != null)
					|| (linkLocalField.isInvalid() && linkLocal != null))
				throw new ValidationException("Invalid Entry");

			InvIPDataV6 existing = null;
			InvIPDataV6 linkLocalAddress = null;
			if (selectedInterface.getIpDataV6() != null) {
				existing = invIPDataV6Service.loadById(selectedInterface.getIpDataV6());
			}

			if (selectedInterface.getLinkLocalAddress() != null) {
				linkLocalAddress = invIPDataV6Service.loadById(selectedInterface.getLinkLocalAddress());
			}

			if (existing != null) {
				existing.setIpAddress(ipAddress);
				existing.setPrefix(prefix);
				existing.setGateway(gateway);
				invIPDataV6 = existing;
			} else {
				invIPDataV6.setIpAddress(ipAddress);
				invIPDataV6.setGateway(gateway);
				invIPDataV6.setPrefix(prefix);
				invIPDataV6.setNodeId(selectedInterface.getId());
				invIPDataV6.setInterfaceName(selectedInterface.getInterfaceName());
				invIPDataV6.setVersionId(getSelectedVersionId());
			}

			if (linkLocalAddress == null && linkLocal != null) {
				linkLocalAddress = new InvIPDataV6();
				linkLocalAddress.setIpAddress(linkLocal);
				linkLocalAddress.setPrefix(10);
				linkLocalAddress.setNodeId(selectedInterface.getId());
				linkLocalAddress.setInterfaceName(selectedInterface.getInterfaceName());
				linkLocalAddress.setVersionId(getSelectedVersionId());
			}
			invIPDataV6Service.saveIpsForInterface(invIPDataV6, linkLocalAddress, selectedInterface, oldInterface);
			NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully", 3000);
		} catch (Exception e) {
			String msg = (e.getMessage() != null) ? e.getMessage() : "";
			getLogger().warn(msg, e);
			NotificationManager.autoCloseableErrorNotification(msg, 3000);

			if (e instanceof ValidationException)
				throw new ValidationException(e);
		}
	}
}
