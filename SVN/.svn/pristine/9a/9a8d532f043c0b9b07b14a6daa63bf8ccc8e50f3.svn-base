package com.nettom.ace.ucmdb.ui.form.routing;

import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvStaticRoutingProtocol;
import com.nettom.ace.ucmdb.domain.service.view.InvStaticRoutingProtocolService;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.ui.form.IpAddressField;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;

public class InvStaticRoutingProtocolTableEditForm extends CommonEditForm<InvStaticRoutingProtocol> {

	private static final long serialVersionUID = -8849995820155512183L;

	private static final String ORDER = getTranslation("ucmdb.view.mta.edit.static-routing-table.order");
	private static final String PREFERENCE = getTranslation("ucmdb.view.mta.edit.static-routing-table.preference");
	private static final String TAG = getTranslation("ucmdb.view.mta.edit.static-routing-table.tag");
	private static final String DEST_IP_ADDRESS = getTranslation(
			"ucmdb.view.mta.edit.static-routing-table.dest-ip-address");
	private static final String DEST_SUBNET_MASK = getTranslation(
			"ucmdb.view.mta.edit.static-routing-table.dest-subnet-mask");
	private static final String NEXT_HOP_IP_ADDRESS = getTranslation(
			"ucmdb.view.mta.edit.static-routing-table.next-hop-ip-address");
	private static final String INTERFACE_NAME = getTranslation(
			"ucmdb.view.mta.edit.static-routing-table.interface-name");
	private static final String DEST_NAME = getTranslation("ucmdb.view.mta.edit.static-routing-table.dest-name");
	private static final String NEXT_HOP_NAME = getTranslation(
			"ucmdb.view.mta.edit.static-routing-table.next-hop-name");
	private static final String DESCRIPTION = getTranslation("ucmdb.view.mta.edit.static-routing-table.description");
	private static final String NEW_ROUTING_STATIC_TABLE = getTranslation(
			"ucmdb.view.routing.route.protocol.new.routing.static.table");
	private static final String EDIT_ROUTING_STATIC_TABLE = getTranslation(
			"ucmdb.view.routing.route.protocol.edit.routing.static.table");

	private IntegerField orderField, preferenceField;
	private NumberField tagField;
	private TextField interfaceNameField, destNameField, nextHopNameField, descriptionField;
	private IpAddressField destIpAddressField, destSubnetMaskField, nextHopIpAddressField;

	private H3 title = new H3();
	private VerticalLayout globalLayout;

	public InvStaticRoutingProtocolTableEditForm(InvStaticRoutingProtocolService invStaticRoutingProtocolService,
			InvNode invNode) {
		super();

		layoutTitle = new HorizontalLayout();
		layoutTitle.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		layoutTitle.add(title);

//		globalLayout = new VerticalLayout();
//		globalLayout.setSpacing(false);
//		globalLayout.setPadding(false);
//		globalLayout.setWidthFull();
//
//		Hr hr = new Hr();
//		hr.getStyle().set("border", "1px solid #ccc");
//		hr.getStyle().set("width", "100%");
//		globalLayout.add(hr);

		orderField = new IntegerField(ORDER);
		preferenceField = new IntegerField(PREFERENCE);
		tagField = new NumberField(TAG);

		destIpAddressField = new IpAddressField(DEST_IP_ADDRESS);
		destSubnetMaskField = new IpAddressField(DEST_SUBNET_MASK);
		nextHopIpAddressField = new IpAddressField(NEXT_HOP_IP_ADDRESS);

		destIpAddressField.setShowPrefix(false);
		destSubnetMaskField.setShowPrefix(false);
		nextHopIpAddressField.setShowPrefix(false);

		interfaceNameField = new TextField(INTERFACE_NAME);
		destNameField = new TextField(DEST_NAME);
		nextHopNameField = new TextField(NEXT_HOP_NAME);
		descriptionField = new TextField(DESCRIPTION);

		binder.forField(orderField).bind(InvStaticRoutingProtocol::getOrder, InvStaticRoutingProtocol::setOrder);
		binder.forField(preferenceField).bind(InvStaticRoutingProtocol::getPreference,
				InvStaticRoutingProtocol::setPreference);
		binder.forField(tagField).bind(InvStaticRoutingProtocol::getTagD, InvStaticRoutingProtocol::setTagD);
		binder.forField(destIpAddressField).bind(InvStaticRoutingProtocol::getDestIpAddress,
				InvStaticRoutingProtocol::setDestIpAddress);
		binder.forField(destSubnetMaskField).bind(InvStaticRoutingProtocol::getDestSubnetMask,
				InvStaticRoutingProtocol::setDestSubnetMask);
		binder.forField(nextHopIpAddressField).bind(InvStaticRoutingProtocol::getNextHopIpAddress,
				InvStaticRoutingProtocol::setNextHopIpAddress);
		binder.forField(interfaceNameField).bind(InvStaticRoutingProtocol::getInterfaceName,
				InvStaticRoutingProtocol::setInterfaceName);
		binder.forField(destNameField).bind(InvStaticRoutingProtocol::getDestName,
				InvStaticRoutingProtocol::setDestName);
		binder.forField(nextHopNameField).bind(InvStaticRoutingProtocol::getNextHopName,
				InvStaticRoutingProtocol::setNextHopName);
		binder.forField(descriptionField).bind(InvStaticRoutingProtocol::getDescription,
				InvStaticRoutingProtocol::setDescription);
	}

	public void setItem(InvStaticRoutingProtocol item) {
		this.removeAll();

		if (item.getId() == null)
			title.setText(NEW_ROUTING_STATIC_TABLE);
		else
			title.setText(EDIT_ROUTING_STATIC_TABLE);

		this.add(layoutTitle, 2);
//		this.add(globalLayout, 2);
		this.add(orderField, preferenceField, tagField, destIpAddressField, destSubnetMaskField, nextHopIpAddressField,
				interfaceNameField, destNameField, nextHopNameField, descriptionField);
	}

	public InvStaticRoutingProtocol getItem(InvStaticRoutingProtocol item) {
		if (item != null)
			item.setVersionId(UcmdbConstantUtils.getSelectedVersionId());
		return item;
	}
}
