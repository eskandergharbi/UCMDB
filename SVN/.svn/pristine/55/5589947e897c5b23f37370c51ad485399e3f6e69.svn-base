package com.nettom.ace.ucmdb.ui.form;

import com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.ComparisonTool;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.IpAction;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvIPPrefixRecord;
import com.nettom.ace.ucmdb.domain.service.view.InvIPPrefixRecordService;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;

public class IpPrefixForm extends CommonEditForm<InvIPPrefixRecord> {

	private static final long serialVersionUID = 1L;

	private static final String IP_PREFIX_LIST = getTranslation("ucmdb.view.router.new.ip.prefix.list");
	private static final String STANDARD = getTranslation("ucmdb.page.tab.ip.prefix.list.standard");
	private static final String NAME = getTranslation("ucmdb.page.tab.ip.prefix.list.name");
	private static final String SEQUENCE = getTranslation("ucmdb.page.tab.ip.prefix.list.sequence");
	private static final String DESCRIPTION = getTranslation("ucmdb.page.tab.ip.prefix.list.description");
	private static final String SOURCE_IPS = getTranslation("ucmdb.page.tab.ip.prefix.list.source.ips");
	private static final String NETWORK_IP = getTranslation("ucmdb.page.tab.ip.prefix.list.network.ip");
	private static final String IP_MASK = getTranslation("ucmdb.page.tab.ip.prefix.list.ip.mask");
	private static final String ACTIONS = getTranslation("ucmdb.page.tab.ip.prefix.list.actions");
	private static final String ACTION = getTranslation("ucmdb.page.tab.ip.prefix.list.action");
	private static final String STATUS = getTranslation("ucmdb.page.tab.ip.prefix.list.status");
	private static final String COMPARE = getTranslation("ucmdb.page.tab.ip.prefix.list.compare");
	private static final String COMPARE_TOOL = getTranslation("ucmdb.page.tab.ip.prefix.list.compare.tool");
	private static final String CIDR_1 = getTranslation("ucmdb.page.tab.ip.prefix.list.cidr1");
	private static final String CIDR_2 = getTranslation("ucmdb.page.tab.ip.prefix.list.cidr2");
	private static final String NEW = getTranslation("ucmdb.views.new");
	private static final String EDIT = getTranslation("ucmdb.view.editCase");

	HorizontalLayout layoutTitle = new HorizontalLayout();
	private IntegerField sequenceField, cidr1Field, cidr2Field;
	private TextField nameField, descriptionField;
	private HorizontalLayout standardLayout, sourceLayout, actionsLayout, compareLayout;
	private ComboBox<IpAction> actionComboBox;
	private ComboBox<DataStatus> statusComboBox;
	private ComboBox<ComparisonTool> compareToolComboBox;
	private IpAddressField sourceIpField, sourceMaskField;
	H3 title = new H3();

	public IpPrefixForm(InvIPPrefixRecordService service) {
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

		nameField = new TextField(NAME);
		nameField.setWidthFull();

		sequenceField = new IntegerField(SEQUENCE);
		sequenceField.setWidthFull();

		descriptionField = new TextField(DESCRIPTION);
		descriptionField.setWidthFull();

		sourceLayout = new HorizontalLayout();
		H4 sourceTitle = new H4(SOURCE_IPS);
		Hr sourceHr = new Hr();
		sourceHr.setWidth("85%");

		sourceLayout.add(sourceTitle, sourceHr);
		sourceLayout.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		sourceLayout.setWidthFull();

		sourceIpField = new IpAddressField(NETWORK_IP);
		sourceIpField.setShowPrefix(false);

		sourceMaskField = new IpAddressField(IP_MASK);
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

		compareLayout = new HorizontalLayout();
		H4 compareTitle = new H4(COMPARE);
		Hr compareHr = new Hr();
		compareHr.setWidth("90%");

		compareLayout.add(compareTitle, compareHr);
		compareLayout.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		compareLayout.setWidthFull();

		compareToolComboBox = new ComboBox<ComparisonTool>(COMPARE_TOOL);
		compareToolComboBox.setItems(ComparisonTool.BETWEEN, ComparisonTool.EQUAL, ComparisonTool.GREATER,
				ComparisonTool.LESS);
		compareToolComboBox.setWidthFull();

		cidr1Field = new IntegerField(CIDR_1);
		cidr1Field.setWidthFull();

		cidr2Field = new IntegerField(CIDR_2);
		cidr2Field.setWidthFull();

		binder.forField(nameField).asRequired().bind(InvIPPrefixRecord::getName, InvIPPrefixRecord::setName);
		binder.forField(sequenceField).asRequired().bind(InvIPPrefixRecord::getSequence,
				InvIPPrefixRecord::setSequence);
		binder.forField(descriptionField).bind(InvIPPrefixRecord::getDescription, InvIPPrefixRecord::setDescription);
		binder.forField(sourceIpField).asRequired().bind(InvIPPrefixRecord::getNetworkIp,
				InvIPPrefixRecord::setNetworkIp);
		binder.forField(sourceMaskField).asRequired().bind(InvIPPrefixRecord::getMask, InvIPPrefixRecord::setMask);

		binder.forField(actionComboBox).bind(invIPPrefixRecord -> {
			if (invIPPrefixRecord.getAction() != null)
				return invIPPrefixRecord.getAction();
			return IpAction.DENY;
		}, InvIPPrefixRecord::setAction);

		binder.forField(statusComboBox).bind(invIPPrefixRecord -> {
			if (invIPPrefixRecord.getStatus() != null)
				return invIPPrefixRecord.getStatus();
			return DataStatus.PLANNED;
		}, InvIPPrefixRecord::setStatus);

		binder.forField(compareToolComboBox).bind(InvIPPrefixRecord::getComparisonTool,
				InvIPPrefixRecord::setComparisonTool);
		binder.forField(cidr1Field).bind(InvIPPrefixRecord::getCidr1, InvIPPrefixRecord::setCidr1);
		binder.forField(cidr2Field).bind(InvIPPrefixRecord::getCidr2, InvIPPrefixRecord::setCidr2);
	}

	public HorizontalLayout getLayoutTitle() {
		return layoutTitle;
	}

	public void setLayoutTitle(HorizontalLayout layoutTitle) {
		this.layoutTitle = layoutTitle;
	}

	public void setItem(InvIPPrefixRecord item, String id) {
		this.removeAll();

		if (item.getId() == null)
			title.setText(NEW + " " + IP_PREFIX_LIST);
		else
			title.setText(EDIT + " " + IP_PREFIX_LIST);

		this.add(layoutTitle, 2);
		this.add(standardLayout, 2);
		this.add(nameField, sequenceField, descriptionField);
		this.add(sourceLayout, 2);
		this.add(sourceIpField, sourceMaskField);
		this.add(actionsLayout, 2);
		this.add(actionComboBox, statusComboBox);
		this.add(compareLayout, 2);
		this.add(compareToolComboBox, cidr1Field, cidr2Field);

		item.setVersionId(UcmdbConstantUtils.getSelectedVersionId());
		item.setNodeId(id);
		descriptionField.setValue(id);
	}

	public InvIPPrefixRecord getItem(InvIPPrefixRecord item, String elementId) {
		if (item != null)
			item.setVersionId(UcmdbConstantUtils.getSelectedVersionId());
		return item;
	}
}