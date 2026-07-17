package com.nettom.ace.ucmdb.ui.form;

import com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus;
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

public class AccessListStandardForm extends CommonEditForm<InvAccessListRecord> {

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
	private static final String NEW = getTranslation("ucmdb.views.new");
	private static final String EDIT = getTranslation("ucmdb.view.editCase");

	HorizontalLayout layoutTitle = new HorizontalLayout();
	private IntegerField sequenceField;
	private TextField identifierField, descriptionField;
	private Checkbox isAnyCheckBox;
	private HorizontalLayout standardLayout, sourceLayout, actionsLayout;
	private ComboBox<IpAction> actionComboBox;
	private ComboBox<DataStatus> statusComboBox;
	private IpAddressField sourceIpField, sourceMaskField;
	H3 title = new H3();

	public AccessListStandardForm(InvAccessListRecordService service) {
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

		item.setVersionId(UcmdbConstantUtils.getSelectedVersionId());
		item.setdType("IpStandardAccessList");
		item.setNodeId(id);
		descriptionField.setValue(id);
	}

	public InvAccessListRecord getItem(InvAccessListRecord item, String elementId) {
		if (item != null)
			item.setVersionId(UcmdbConstantUtils.getSelectedVersionId());
		return item;
	}
}