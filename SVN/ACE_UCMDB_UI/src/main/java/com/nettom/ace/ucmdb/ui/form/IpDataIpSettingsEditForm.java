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
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvIPData;
import com.nettom.ace.ucmdb.domain.service.LogicalInterfaceService;
import com.nettom.ace.ucmdb.domain.service.NodeInterfaceService;
import com.nettom.ace.ucmdb.domain.service.VirtualInterfaceService;
import com.nettom.ace.ucmdb.domain.service.view.InvIPDataService;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.data.provider.ListDataProvider;

public class IpDataIpSettingsEditForm extends CommonEditForm<InvIPData> implements HasLogger {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5668558040343265903L;
	public static final String LABEL_INTERFACE = getTranslation("ucmdb.view.ipdata.label.interface");
	public static final String LABEL_IP = getTranslation("ucmdb.view.ipdata.label.ip");
	public static final String LABEL_MASK = getTranslation("ucmdb.view.ipdata.label.mask");
	public static final String LABEL_GATEWAY = getTranslation("ucmdb.view.ipdata.label.gateway");

	public static final String ZERO_IP = "0.0.0.0";

	public static final String VALID_INTERFACE_REQUIRED = getTranslation(
			"ucmdb.view.ipdata.validation.interface.required");
	public static final String VALID_IP_REQUIRED = getTranslation("ucmdb.view.ipdata.validation.ip.required");
	public static final String VALID_MASK_REQUIRED = getTranslation("ucmdb.view.ipdata.validation.mask.required");

	private ComboBox<AbstractInterface> interfacesCBox;
	private IpAddressField ipField;
	private IpAddressField maskField;
	private IpAddressField gatewayField;

	private String nodeId;
	private LogicalInterfaceService logicalInterfaceService;
	private NodeInterfaceService nodeInterfaceService;
	private InvIPDataService invIPDataService;
	private VirtualInterfaceService virtualInterfaceService;
	private AbstractInterface oldInterface = null;

	public IpDataIpSettingsEditForm(String nodeId) {
		this.nodeId = nodeId;
		logicalInterfaceService = UcmdbServiceProvider.getInstance().getLogicalInterfaceService();
		nodeInterfaceService = UcmdbServiceProvider.getInstance().getNodeInterfaceService();
		virtualInterfaceService = UcmdbServiceProvider.getInstance().getVirtualInterfaceService();
		invIPDataService = UcmdbServiceProvider.getInstance().getInvIPDataService();
		interfacesCBox = new ComboBox<AbstractInterface>(LABEL_INTERFACE);
		fillInterfacesCBox();
		interfacesCBox.setItemLabelGenerator(item -> item != null ? item.getInterfaceName() : "");
		ipField = new IpAddressField(LABEL_IP);
		ipField.setShowPrefix(false);
		maskField = new IpAddressField(LABEL_MASK);
		maskField.setShowPrefix(false);
		gatewayField = new IpAddressField(LABEL_GATEWAY);
		gatewayField.setShowPrefix(false);
		add(interfacesCBox, ipField, maskField, gatewayField);
	}

	private void fillInterfacesCBox() {
		try {
			List<AbstractInterface> allInterfaces = new ArrayList<AbstractInterface>();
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

	public void setFields(InvIPData ipData) {
		ipField.clear();
		maskField.clear();
		gatewayField.clear();
		String address = ipData.getIpAddress();
		if (address != null)
			ipField.setPresentationValue(address);
		String mask = ipData.getMask();
		if (mask != null)
			maskField.setPresentationValue(mask);
		String gateway = ipData.getGateway();
		if (gateway != null)
			gatewayField.setPresentationValue(gateway);

		setInterfaceByNameAndId(ipData.getNodeId(), ipData.getInterfaceName());
	}

	private void setInterfaceByNameAndId(String nodeId, String interfaceName) {
		if (nodeId == null || interfaceName == null)
			return;

		if (oldInterface != null) {
			// same interface
			if (nodeId.equals(oldInterface.getId()) && interfaceName.equals(oldInterface.getInterfaceName()))
				interfacesCBox.setValue(oldInterface);
		}
		oldInterface = null;
		@SuppressWarnings("unchecked")
		ListDataProvider<AbstractInterface> provider = (ListDataProvider<AbstractInterface>) interfacesCBox
				.getDataProvider();
		AbstractInterface matchedInterface = provider.getItems().stream().filter(i -> {
			try {
				return i.getId().equals(nodeId) && i.getInterfaceName().equals(interfaceName);
			} catch (Exception e) {
				return false;
			}
		}).findFirst().orElse(null);

		if (matchedInterface != null) {
			oldInterface = matchedInterface;
			interfacesCBox.setValue(matchedInterface);
		}
	}

	public void save(InvIPData invIPData) {
		try {
			// get values from the fields
			AbstractInterface selectedInterface = interfacesCBox.getValue();
			if (selectedInterface == null)
				throw new ValidationException(VALID_INTERFACE_REQUIRED);
			String ipAddress = ipField.generateModelValue();
			String mask = maskField.generateModelValue();
			String gateway = gatewayField.generateModelValue();
			if (ipAddress == null || ipAddress.equals(ZERO_IP))
				throw new ValidationException(VALID_IP_REQUIRED);
			if (mask == null || mask.equals(ZERO_IP))
				throw new ValidationException(VALID_MASK_REQUIRED);
			if (gateway != null && gateway.equals(ZERO_IP))
				gateway = null;

			if (ipField.isInvalid() || maskField.isInvalid() || gatewayField.isInvalid())
				throw new ValidationException();

			InvIPData existing = null;
			if (selectedInterface.getIpData() != null)
				existing = invIPDataService.loadById(selectedInterface.getIpData());
			
			if (existing != null) {
				existing.setIpAddress(ipAddress);
				existing.setMask(mask);
				existing.setGateway(gateway);
				invIPData = existing;
			} else {
				invIPData.setIpAddress(ipAddress);
				invIPData.setMask(mask);
				invIPData.setGateway(gateway);
				invIPData.setNodeId(selectedInterface.getId());
				invIPData.setInterfaceName(selectedInterface.getInterfaceName());
				invIPData.setVersionId(getSelectedVersionId());
			}
			invIPDataService.saveIpsForInterface(invIPData, selectedInterface, oldInterface);
			NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully", 3000);
		} catch (Exception e) {
			String msg = "";
			if (e.getMessage() != null) {
				msg = e.getMessage();
			}
			getLogger().warn(msg, e);
			NotificationManager.autoCloseableErrorNotification(msg, 3000);
			if (e instanceof ValidationException)
				throw new ValidationException(e);
		}
	}
}
