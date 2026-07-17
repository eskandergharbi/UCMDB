package com.nettom.ace.ucmdb.ui.form.routing;

import com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.RoutingProtocolType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvVpn;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvVrfRoutingTable;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.UcmdbInvNodeInterface;
import com.nettom.ace.ucmdb.domain.service.view.InvVrfRoutingTableService;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.ui.form.IpAddressField;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.provider.DataProvider;

public class InvVrfRoutingTableEditForm extends CommonEditForm<InvVrfRoutingTable>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 423780487158289470L;
	
	private static final String ROUTING_PROTOCOL_TYPE = getTranslation("ucmdb.view.router.edit.valid-routing-table.routing-protocol-type");
	private static final String DEST_IP = getTranslation("ucmdb.view.router.edit.valid-routing-table.dest-ip");
	private static final String MASK = getTranslation("ucmdb.view.router.edit.routing-protocol.mask");
	private static final String NEXT_HOP_IP = getTranslation("ucmdb.view.router.edit.valid-routing-table.next-op-ip");
	private static final String ADMIN_COST = getTranslation("ucmdb.view.router.edit.valid-routing-table.admin-cost");
	private static final String METRIC = getTranslation("ucmdb.view.router.edit.valid-routing-table.metric");
	private static final String STATUS = getTranslation("ucmdb.view.status");
	private static final String LOCAL_INTERFACE = getTranslation("ucmdb.view.router.edit.valid-routing-table.local-interface");
	private static final String AGE = getTranslation("ucmdb.view.router.edit.valid-routing-table.age");
	private static final String DESCRIPTION = getTranslation("ucmdb.view.edit.ipv4.description");
	private static final String VRF = getTranslation("ucmdb.view.router.edit.vrf-routing-table.routing-protocol-type");
	
	HorizontalLayout layoutTitle;
	private ComboBox<RoutingProtocolType> routingProtocolComboBox;
	private ComboBox<InvVpn> vrfComboBox;
	private ComboBox<DataStatus> statusComboBox;
	private ComboBox<UcmdbInvNodeInterface> localInterfaceComboBox;
	private IpAddressField destIpField,maskIpField,nxtHopIpField;
	private TextField ageField,descriptionField;
	private NumberField metricField, adminCostField;
	
	
	
	public InvVrfRoutingTableEditForm(InvVrfRoutingTableService invVrfRoutingTableService,InvNode invNode) {
		// TODO Auto-generated constructor stub 
		
		
		layoutTitle = new HorizontalLayout();
		layoutTitle.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		layoutTitle.setSpacing(true);
		layoutTitle.setPadding(true);
		layoutTitle.setWidthFull();
		
		
		VerticalLayout globalLayout = new VerticalLayout();
		globalLayout.setSpacing(false);
		globalLayout.setPadding(false);
		globalLayout.setWidthFull();
		Hr hr = new Hr();
		hr.getStyle().set("border", "1px solid #ccc");
		hr.getStyle().set("width", "100%");
		globalLayout.add(hr);
		
		add(layoutTitle);
		add(globalLayout, 3);
		
		
		routingProtocolComboBox = new ComboBox<>(ROUTING_PROTOCOL_TYPE);
		routingProtocolComboBox.setWidthFull();
		routingProtocolComboBox.setItems(RoutingProtocolType.values());
		routingProtocolComboBox.setValue(RoutingProtocolType.CANDIDATEDEFAULT);
	
		
		vrfComboBox = new ComboBox<>(VRF);
		destIpField = new IpAddressField(DEST_IP);
		destIpField.setShowPrefix(false);
		maskIpField = new IpAddressField(MASK);
		maskIpField.setShowPrefix(false);
		nxtHopIpField = new IpAddressField(NEXT_HOP_IP);
		nxtHopIpField.setShowPrefix(false);
		statusComboBox = new ComboBox<DataStatus>(STATUS);
		statusComboBox.setItems(DataStatus.PLANNED, DataStatus.VALID);
		statusComboBox.setValue(DataStatus.PLANNED);
		localInterfaceComboBox = new ComboBox<UcmdbInvNodeInterface>(LOCAL_INTERFACE);
		ageField = new TextField(AGE);
		descriptionField = new TextField(DESCRIPTION);
		metricField = new NumberField(METRIC);
		metricField.setMin(0);
		adminCostField = new NumberField(ADMIN_COST);
		adminCostField.setMin(0);
		
		
		DataProvider<InvVpn, String> vrfNames = UcmdbServices.getInstance().getUcmdbDataProvider().fetchVpns(getSelectedVersionId());
		vrfComboBox.setDataProvider(vrfNames);

		
		vrfComboBox.setItemLabelGenerator(new ItemLabelGenerator<InvVpn>() {
			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvVpn item) {
				return item != null && item.getName() != null ? item.getName() : "";
			}
		});
	
		DataProvider<UcmdbInvNodeInterface, String> localInterfaceNames = UcmdbServices.getInstance().getUcmdbDataProvider().fetchNodesInterfaces(getSelectedVersionId(),invNode.getId());
		localInterfaceComboBox.setDataProvider(localInterfaceNames);
		localInterfaceComboBox.setItemLabelGenerator(new ItemLabelGenerator<UcmdbInvNodeInterface>() {
			
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(UcmdbInvNodeInterface item) {
				return item != null && item.getNodeName() != null ? item.getNodeName() : "";
			}
		});
		
	
		
		binder.forField(routingProtocolComboBox).bind(InvVrfRoutingTable::getRoutingProtocolType,InvVrfRoutingTable::setRoutingProtocolType);
		binder.forField(destIpField).bind(InvVrfRoutingTable::getDestIp,InvVrfRoutingTable::setDestIp);
		binder.forField(maskIpField).bind(InvVrfRoutingTable::getDestMask,InvVrfRoutingTable::setDestMask);
		binder.forField(nxtHopIpField).bind(InvVrfRoutingTable::getNextHopIp,InvVrfRoutingTable::setNextHopIp);
		binder.forField(adminCostField).bind(InvVrfRoutingTable::getAdminCost,InvVrfRoutingTable::setAdminCost);
		binder.forField(metricField).bind(InvVrfRoutingTable::getMetric,InvVrfRoutingTable::setMetric);
		binder.forField(statusComboBox).bind(InvVrfRoutingTable::getStatus,InvVrfRoutingTable::setStatus);
		binder.forField(ageField).bind(InvVrfRoutingTable::getAge,InvVrfRoutingTable::setAge);
		binder.forField(descriptionField).bind(InvVrfRoutingTable::getDescription,InvVrfRoutingTable::setDescription);
		binder.forField(vrfComboBox).bind(InvVrfRoutingTable::getInvVpn,InvVrfRoutingTable::setInvVpn);
		binder.forField(localInterfaceComboBox).bind(InvVrfRoutingTable::getNodeInterface,InvVrfRoutingTable::setNodeInterface);
		
		
		add(vrfComboBox,routingProtocolComboBox,destIpField,maskIpField,nxtHopIpField,adminCostField,metricField,statusComboBox,
				localInterfaceComboBox,ageField,descriptionField);
	}

}
