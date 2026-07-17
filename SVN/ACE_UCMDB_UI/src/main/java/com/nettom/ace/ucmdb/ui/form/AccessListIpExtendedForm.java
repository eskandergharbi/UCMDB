package com.nettom.ace.ucmdb.ui.form;

import com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.ComparisonTool;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.IpAction;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvAccessListRecord;
import com.nettom.ace.ucmdb.domain.service.view.InvAccessListRecordService;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;

public class AccessListIpExtendedForm extends CommonEditForm<InvAccessListRecord> {

	private static final long serialVersionUID = 1L;

	private static final String ACCESS_LIST = getTranslation("ucmdb.view.router.access.list");
	private static final String STANDARD = getTranslation("ucmdb.page.tab.access.list.standard");
	private static final String IDENTIFIER = getTranslation("ucmdb.page.tab.access.list.identifier");
	private static final String SEQUENCE = getTranslation("ucmdb.page.tab.access.list.sequence");
	private static final String DESCRIPTION = getTranslation("ucmdb.page.tab.access.list.description");
	private static final String SOURCE = getTranslation("ucmdb.page.tab.access.list.source");
	private static final String IS_ANY = getTranslation("ucmdb.page.tab.access.list.is.any");
	private static final String SOURCE_IP = getTranslation("ucmdb.page.tab.access.list.source.ip");
	private static final String SOURCE_MASK = getTranslation("ucmdb.page.tab.access.list.source.mask");
	private static final String ACTIONS = getTranslation("ucmdb.page.tab.access.list.actions");
	private static final String ACTION = getTranslation("ucmdb.page.tab.access.list.action");
	private static final String STATUS = getTranslation("ucmdb.page.tab.access.list.status");
	private static final String IP_EXTENDED_DATA = getTranslation("ucmdb.page.tab.access.list.ip.extended.data");
	private static final String PROTOCOL = getTranslation("ucmdb.page.tab.access.list.protocol");
	private static final String SOURCE_COMPARE_TOOL = getTranslation("ucmdb.page.tab.access.list.source.compare.tool");
	private static final String DESTINATION = getTranslation("ucmdb.page.tab.access.list.destination");
	private static final String IS_DESTINATION_ANY = getTranslation("ucmdb.page.tab.access.list.is.destination.any");
	private static final String DESTINATION_IP = getTranslation("ucmdb.page.tab.access.list.destination.ip");
	private static final String DESTINATION_MASK = getTranslation("ucmdb.page.tab.access.list.destination.mask");
	private static final String MORE = getTranslation("ucmdb.page.tab.access.list.more");
	private static final String DESTINATION_COMPARE_TOOL = getTranslation(
			"ucmdb.page.tab.access.list.destination.compare.tool");
	private static final String SOURCE_PORT = getTranslation("ucmdb.page.tab.access.list.source.port");
	private static final String DESTINATION_PORT = getTranslation("ucmdb.page.tab.access.list.destination.port");
	private static final String OPTIONS = getTranslation("ucmdb.page.tab.access.list.options");
	private static final String LOG = getTranslation("ucmdb.page.tab.access.list.log");
	private static final String NEW = getTranslation("ucmdb.views.new");
	private static final String EDIT = getTranslation("ucmdb.view.editCase");

	HorizontalLayout layoutTitle = new HorizontalLayout();
	private IntegerField sequenceField;
	private TextField identifierField, descriptionField, protocolField, sourcePortField, destinationPortField,
			optionsField, logField;
	private Checkbox isAnyCheckBox, isDestinationAnyCheckBox;
	private HorizontalLayout standardLayout, sourceLayout, actionsLayout, ipExtendedDataLayout, destinationLayout,
			moreLayout;
	private ComboBox<IpAction> actionComboBox;
	private ComboBox<DataStatus> statusComboBox;
	private ComboBox<ComparisonTool> sourceCompareToolComboBox, destinationCompareToolComboBox;
	private IpAddressField sourceIpField, sourceMaskField, destinationIpField, destinationMaskField;
	H3 title = new H3();

	public AccessListIpExtendedForm(InvAccessListRecordService service) {
		super();

		TextField id = new TextField("id");
		id.setVisible(false);

		TextField elementId = new TextField("Element Id");
		elementId.setVisible(false);

		layoutTitle.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		layoutTitle.add(title);

		standardLayout = new HorizontalLayout();
		H4 standardTitle = new H4(STANDARD);
		Hr standardHr = new Hr();
		standardHr.setWidth("90%");

		standardLayout.add(standardTitle, standardHr);
		standardLayout.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		standardLayout.setWidthFull();

		identifierField = new TextField(IDENTIFIER);
		identifierField.setWidthFull();

		sequenceField = new IntegerField(SEQUENCE);
		sequenceField.setWidthFull();

		descriptionField = new TextField(DESCRIPTION);
		descriptionField.setWidthFull();

		sourceLayout = new HorizontalLayout();
		H4 sourceTitle = new H4(SOURCE);
		Hr sourceHr = new Hr();
		sourceHr.setWidth("90%");

		sourceLayout.add(sourceTitle, sourceHr);
		sourceLayout.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		sourceLayout.setWidthFull();

		isAnyCheckBox = new Checkbox(IS_ANY);
		isAnyCheckBox.setWidthFull();

		sourceIpField = new IpAddressField(SOURCE_IP);
		sourceIpField.setShowPrefix(false);

		sourceMaskField = new IpAddressField(SOURCE_MASK);
		sourceMaskField.setShowPrefix(false);

		actionsLayout = new HorizontalLayout();
		H4 actionsTitle = new H4(ACTIONS);
		Hr actionsHr = new Hr();
		actionsHr.setWidth("90%");

		actionsLayout.add(actionsTitle, actionsHr);
		actionsLayout.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		actionsLayout.setWidthFull();

		actionComboBox = new ComboBox<IpAction>(ACTION);
		actionComboBox.setItems(IpAction.DENY, IpAction.PERMIT);
		actionComboBox.setWidthFull();

		statusComboBox = new ComboBox<DataStatus>(STATUS);
		statusComboBox.setItems(DataStatus.PLANNED, DataStatus.VALID);
		statusComboBox.setWidthFull();

		ipExtendedDataLayout = new HorizontalLayout();
		H4 ipExtendedDataTitle = new H4(IP_EXTENDED_DATA);
		Hr ipExtendedDataHr = new Hr();
		ipExtendedDataHr.setWidth("80%");

		ipExtendedDataLayout.add(ipExtendedDataTitle, ipExtendedDataHr);
		ipExtendedDataLayout.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		ipExtendedDataLayout.setWidthFull();

		protocolField = new TextField(PROTOCOL);
		protocolField.setWidthFull();

		ComparisonTool[] comparisonTool = new ComparisonTool[] { ComparisonTool.NOTEQUAL, ComparisonTool.BETWEEN,
				ComparisonTool.EQUAL, ComparisonTool.GREATER, ComparisonTool.LESS };

		sourceCompareToolComboBox = new ComboBox<ComparisonTool>(SOURCE_COMPARE_TOOL);
		sourceCompareToolComboBox.setItems(comparisonTool);
		sourceCompareToolComboBox.setWidthFull();

		destinationLayout = new HorizontalLayout();
		H4 destinationTitle = new H4(DESTINATION);
		Hr destinationHr = new Hr();
		destinationHr.setWidth("90%");

		destinationLayout.add(destinationTitle, destinationHr);
		destinationLayout.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		destinationLayout.setWidthFull();

		isDestinationAnyCheckBox = new Checkbox(IS_DESTINATION_ANY);
		isDestinationAnyCheckBox.setWidthFull();

		destinationIpField = new IpAddressField(DESTINATION_IP);
		destinationIpField.setShowPrefix(false);

		destinationMaskField = new IpAddressField(DESTINATION_MASK);
		destinationMaskField.setShowPrefix(false);

		moreLayout = new HorizontalLayout();
		H4 moreTitle = new H4(MORE);
		Hr moreHr = new Hr();
		moreHr.setWidth("90%");

		moreLayout.add(moreTitle, moreHr);
		moreLayout.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		moreLayout.setWidthFull();

		destinationCompareToolComboBox = new ComboBox<ComparisonTool>(DESTINATION_COMPARE_TOOL);
		destinationCompareToolComboBox.setItems(comparisonTool);
		destinationCompareToolComboBox.setWidthFull();

		sourcePortField = new TextField(SOURCE_PORT);
		sourcePortField.setWidthFull();

		destinationPortField = new TextField(DESTINATION_PORT);
		destinationPortField.setWidthFull();

		optionsField = new TextField(OPTIONS);
		optionsField.setWidthFull();

		logField = new TextField(LOG);
		logField.setWidthFull();

		isAnyCheckBox.addValueChangeListener(listener -> {
			if (listener.getValue() != null) {
				if (listener.getValue().equals(true)) {
					sourceIpField.setEnabled(false);
					sourceMaskField.setEnabled(false);
				} else {
					sourceIpField.setEnabled(true);
					sourceMaskField.setEnabled(true);
				}
			}
		});

		isDestinationAnyCheckBox.addValueChangeListener(listener -> {
			if (listener.getValue() != null) {
				if (listener.getValue().equals(true)) {
					destinationIpField.setEnabled(false);
					destinationMaskField.setEnabled(false);
				} else {
					destinationIpField.setEnabled(true);
					destinationMaskField.setEnabled(true);
				}
			}
		});

		binder.forField(identifierField).asRequired().bind(InvAccessListRecord::getIdentifier,
				InvAccessListRecord::setIdentifier);
		binder.forField(sequenceField).asRequired().bind(InvAccessListRecord::getSequence,
				InvAccessListRecord::setSequence);
		binder.forField(descriptionField).bind(InvAccessListRecord::getDescription,
				InvAccessListRecord::setDescription);
		binder.forField(isAnyCheckBox).bind(InvAccessListRecord::getIsAny, InvAccessListRecord::setIsAny);
		binder.forField(sourceIpField).bind(invAccessListRecord -> {
			if (invAccessListRecord.getSrcIp() != null)
				return invAccessListRecord.getSrcIp();
			return "0.0.0.0";
		}, InvAccessListRecord::setSrcIp);

		binder.forField(sourceMaskField).bind(invAccessListRecord -> {
			if (invAccessListRecord.getSrcMask() != null)
				return invAccessListRecord.getSrcMask();
			return "0.0.0.0";
		}, InvAccessListRecord::setSrcMask);

		binder.forField(actionComboBox).bind(invAccessListRecord -> {
			if (invAccessListRecord.getAction() != null)
				return invAccessListRecord.getAction();
			return IpAction.DENY;
		}, InvAccessListRecord::setAction);

		binder.forField(statusComboBox).bind(invAccessListRecord -> {
			if (invAccessListRecord.getStatus() != null)
				return invAccessListRecord.getStatus();
			return DataStatus.PLANNED;
		}, InvAccessListRecord::setStatus);

		binder.forField(protocolField).bind(InvAccessListRecord::getProtocol, InvAccessListRecord::setProtocol);


		binder.forField(isDestinationAnyCheckBox).bind(InvAccessListRecord::getIsDestAny,
				InvAccessListRecord::setIsDestAny);

		binder.forField(destinationIpField).bind(invAccessListRecord -> {
			if (invAccessListRecord.getDestIp() != null)
				return invAccessListRecord.getDestIp();
			return "0.0.0.0";
		}, InvAccessListRecord::setDestIp);

		binder.forField(destinationMaskField).bind(invAccessListRecord -> {
			if (invAccessListRecord.getDestMask() != null)
				return invAccessListRecord.getDestMask();
			return "0.0.0.0";
		}, InvAccessListRecord::setDestMask);

		binder.forField(sourceCompareToolComboBox).bind(invAccessListRecord -> {
			if (invAccessListRecord.getSrcCompareTool() != null)
				return ComparisonTool.valueOf(invAccessListRecord.getSrcCompareTool());
			return null;
		}, (invAccessListRecord, value) -> {
			invAccessListRecord.setSrcCompareTool(value != null ? value.toString() : null);
		});

		binder.forField(destinationCompareToolComboBox).bind(invAccessListRecord -> {
			if (invAccessListRecord.getDestCompareTool() != null)
				return ComparisonTool.valueOf(invAccessListRecord.getDestCompareTool());
			return null;
		}, (invAccessListRecord, value) -> {
			invAccessListRecord.setDestCompareTool(value != null ? value.toString() : null);
		});


		binder.forField(sourcePortField).bind(InvAccessListRecord::getSrcPort, InvAccessListRecord::setSrcPort);
		binder.forField(destinationPortField).bind(InvAccessListRecord::getDestPort, InvAccessListRecord::setDestPort);
		binder.forField(optionsField).bind(InvAccessListRecord::getOptions, InvAccessListRecord::setOptions);
		binder.forField(logField).bind(InvAccessListRecord::getLog, InvAccessListRecord::setLog);
	}

	public HorizontalLayout getLayoutTitle() {
		return layoutTitle;
	}

	public void setLayoutTitle(HorizontalLayout layoutTitle) {
		this.layoutTitle = layoutTitle;
	}

	public void setItem(InvAccessListRecord item, String id) {
		this.removeAll();

		if (item.getId() == null)
			title.setText(NEW + " " + ACCESS_LIST);
		else
			title.setText(EDIT + " " + ACCESS_LIST);

		this.add(layoutTitle, 2);
		this.add(standardLayout, 2);
		this.add(identifierField, sequenceField, descriptionField);
		this.add(sourceLayout, 2);
		this.add(isAnyCheckBox, 2);
		this.add(sourceIpField, sourceMaskField);
		this.add(actionsLayout, 2);
		this.add(actionComboBox, statusComboBox);
		this.add(ipExtendedDataLayout, 2);
		this.add(protocolField, sourceCompareToolComboBox);
		this.add(destinationLayout, 2);
		this.add(isDestinationAnyCheckBox, 2);
		this.add(destinationIpField, destinationMaskField);
		this.add(moreLayout, 2);
		this.add(destinationCompareToolComboBox, sourcePortField, destinationPortField, optionsField, logField);

		item.setVersionId(UcmdbConstantUtils.getSelectedVersionId());
		item.setdType("IpExtendedAccessList");
		item.setNodeId(id);
		descriptionField.setValue(id);
	}

	public InvAccessListRecord getItem(InvAccessListRecord item, String elementId) {
		if (item != null)
			item.setVersionId(UcmdbConstantUtils.getSelectedVersionId());
		return item;
	}
}