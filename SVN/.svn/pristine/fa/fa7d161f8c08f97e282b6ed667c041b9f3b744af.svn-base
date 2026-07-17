package com.nettom.ace.ucmdb.ui.form.routing;

import com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.RoutingProtocolType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvValidRoutingTable;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.UcmdbInvNodeInterface;
import com.nettom.ace.ucmdb.domain.service.view.InvValidRoutingTableService;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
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
import com.vaadin.flow.data.provider.Query;

public class InvValidRoutingTableEditForm extends CommonEditForm<InvValidRoutingTable>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 5952284597759551709L;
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
	
	HorizontalLayout layoutTitle;
	private ComboBox<RoutingProtocolType> routingProtocolComboBox;
	private ComboBox<DataStatus> statusComboBox;
	private ComboBox<UcmdbInvNodeInterface> localInterfaceComboBox;
	private IpAddressField destIpField,maskIpField,nxtHopIpField;
	private TextField ageField,descriptionField;
	private NumberField metricField, adminCostField;
	
	
	public InvValidRoutingTableEditForm(InvValidRoutingTableService invValidRoutingTableService,InvNode invNode) {
		super();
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
		routingProtocolComboBox.setItems(RoutingProtocolType.values());
		destIpField = new IpAddressField(DEST_IP);
		destIpField.setShowPrefix(false);
		//destIpField.setWidth("1%");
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
		
		
		
		
		binder.forField(routingProtocolComboBox).bind(InvValidRoutingTable::getRoutingProtocolType,InvValidRoutingTable::setRoutingProtocolType);
		routingProtocolComboBox.setItemLabelGenerator(new ItemLabelGenerator<RoutingProtocolType>() {
			/**
			 * 
			 */
			private static final long serialVersionUID = 1139437971068008334L;

			@Override
			public String apply(RoutingProtocolType item) {
				if (item != null && item.name()!=null)
					return item.name();

				return "";
			}
		});
		
		binder.forField(destIpField).bind(InvValidRoutingTable::getDestIp,InvValidRoutingTable::setDestIp);
		binder.forField(maskIpField).bind(InvValidRoutingTable::getDestMask,InvValidRoutingTable::setDestMask);
		binder.forField(nxtHopIpField).bind(InvValidRoutingTable::getNextHopIp,InvValidRoutingTable::setNextHopIp);
		
		binder.forField(adminCostField).bind(InvValidRoutingTable::getAdminCost,InvValidRoutingTable::setAdminCost);
		binder.forField(metricField).bind(InvValidRoutingTable::getMetric,InvValidRoutingTable::setMetric);
		
		binder.forField(statusComboBox).bind(InvValidRoutingTable::getStatus,(InvValidRoutingTable invValidRoutingTable, DataStatus value) -> {
			if(value != null && !"None".equals(value.toString().trim())) 
				invValidRoutingTable.setStatus(value); 
			else  
				invValidRoutingTable.setStatus(null);
		});
		
		statusComboBox.setItemLabelGenerator(new ItemLabelGenerator<DataStatus>() {
		
			/**
			 * 
			 */
			private static final long serialVersionUID = 7234650677678224094L;

			@Override
			public String apply(DataStatus item) {
				if (item != null && item.name()!=null)
					return item.name();

				return "";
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
		
		UcmdbInvNodeInterface firstInterface = localInterfaceNames.fetch(new Query<>())
			    .findFirst() 
			    .orElse(null); 

		if (firstInterface != null) {
		    localInterfaceComboBox.setValue(firstInterface);
		}
			
		binder.forField(ageField).bind(InvValidRoutingTable::getAge,InvValidRoutingTable::setAge);
		binder.forField(descriptionField).bind(InvValidRoutingTable::getDescription,InvValidRoutingTable::setDescription);
		binder.forField(localInterfaceComboBox).bind(InvValidRoutingTable::getNodeInterface,InvValidRoutingTable::setNodeInterface);
		
		add(routingProtocolComboBox,destIpField,maskIpField,nxtHopIpField,adminCostField,metricField,statusComboBox,localInterfaceComboBox,
				ageField,descriptionField);

	}
	
	public InvValidRoutingTable getItem(InvValidRoutingTable item) {
		if (item != null)
			item.setVersionId(UcmdbConstantUtils.getSelectedVersionId());
		return item;
	}


}
