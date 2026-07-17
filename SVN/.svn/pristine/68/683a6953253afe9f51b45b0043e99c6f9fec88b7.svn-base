package com.nettom.ace.ucmdb.ui.utils;

import com.nettom.ace.ucmdb.domain.dto.LightBoardDTO;
import com.nettom.ace.ucmdb.domain.dto.LightCustomer;
import com.nettom.ace.ucmdb.domain.dto.LightInterfaceDTO;
import com.nettom.ace.ucmdb.domain.dto.LightNetworkServiceInfo;
import com.nettom.ace.ucmdb.domain.dto.LightNetworkServiceTrafficPlan;
import com.nettom.ace.ucmdb.domain.dto.LightNode;
import com.nettom.ace.ucmdb.domain.dto.LightNodeInterface;
import com.nettom.ace.ucmdb.domain.dto.LightNodeSiteDto;
import com.nettom.ace.ucmdb.domain.dto.LightServiceAccount;
import com.nettom.ace.ucmdb.domain.dto.LightShelf;
import com.nettom.ace.ucmdb.domain.dto.LightSlot;
import com.nettom.ace.ucmdb.domain.dto.LightWdmDTO;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.catalog.CircuitType;
import com.nettom.ace.ucmdb.domain.model.catalog.preferences.ServiceBandwidth;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datetimepicker.DateTimePicker;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;

public final class FieldFactory {

	private FieldFactory() {
	}

	public static TextField createReadOnlyTextField(String label) {
		TextField textField = new TextField(label);
		textField.setWidthFull();
		textField.setEnabled(false);
		return textField;
	}

	public static TextField createTextField(String label) {
		TextField textField = new TextField(label);
		textField.setWidthFull();
		return textField;
	}

	public static TextArea createTextArea(String label, int maxLength) {
		TextArea textArea = new TextArea(label);
		textArea.setWidthFull();
		textArea.setMaxLength(maxLength);
		return textArea;
	}

	public static ComboBox<LightCustomer> createCustomerComboBox(String label) {
		ComboBox<LightCustomer> comboBox = new ComboBox<>(label);
		comboBox.setWidthFull();
		comboBox.setItemLabelGenerator(LabelGenerators.customerLabelGenerator());
		comboBox.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchLightCustomer());
		return comboBox;
	}

	public static ComboBox<InvRouter> createRouterComboBox(String label) {
		ComboBox<InvRouter> comboBox = new ComboBox<>(label);
		comboBox.setWidthFull();
		comboBox.setItemLabelGenerator(LabelGenerators.routerLabelGenerator());
		return comboBox;
	}

	public static <T> ComboBox<T> createComboBox(String label) {
		ComboBox<T> comboBox = new ComboBox<>(label);
		comboBox.setWidthFull();
		return comboBox;
	}

	public static NumberField createReadOnlyNumberField(String label) {
		NumberField numberField=new NumberField(label);
		numberField.setWidthFull();
		numberField.setEnabled(false);
		return numberField;
	}
	public static ComboBox<NetStatus> createNetStatusComboBox(String label) {
	    ComboBox<NetStatus> comboBox = new ComboBox<>(label);
	    comboBox.setWidthFull();
	    comboBox.setItemLabelGenerator(LabelGenerators.netStatusLabelGenerator());
	    return comboBox;
	}



	public static ComboBox<LightNodeInterface> createNodeInterfacePortComboBox(String label) {
	    ComboBox<LightNodeInterface> comboBox = new ComboBox<>(label);
	    comboBox.setWidthFull();
	    comboBox.setItemLabelGenerator(LabelGenerators.nodeInterfacePortCaptionLabelGenerator());
	    return comboBox;
	}

	public static ComboBox<LightNode> createNodeComboBox(String label) {
	    ComboBox<LightNode> comboBox = new ComboBox<>(label);
	    comboBox.setWidthFull();
	    comboBox.setItemLabelGenerator(LabelGenerators.nodeLabelGenerator());
	    return comboBox;
	}

	public static ComboBox<LightShelf> createShelfComboBox(String label) {
	    ComboBox<LightShelf> comboBox = new ComboBox<>(label);
	    comboBox.setWidthFull();
	    comboBox.setItemLabelGenerator(LabelGenerators.shelfLabelGenerator());
	    return comboBox;
	}

	public static ComboBox<LightSlot> createSlotComboBox(String label) {
	    ComboBox<LightSlot> comboBox = new ComboBox<>(label);
	    comboBox.setWidthFull();
	    comboBox.setItemLabelGenerator(LabelGenerators.slotLabelGenerator());
	    return comboBox;
	}

	public static ComboBox<Site> createSiteComboBox(String label) {
	    ComboBox<Site> comboBox = new ComboBox<>(label);
	    comboBox.setWidthFull();
	    comboBox.setItemLabelGenerator(LabelGenerators.siteLabelGenerator());
	    return comboBox;
	}


	public static ComboBox<LightServiceAccount> createServiceAccountComboBox(String label) {
	    ComboBox<LightServiceAccount> comboBox = new ComboBox<>(label);
	    comboBox.setWidthFull();
	    comboBox.setItemLabelGenerator(LabelGenerators.serviceAccountLabelGenerator());
	    return comboBox;
	}

	public static ComboBox<LightNetworkServiceInfo> createNetworkServiceInfoComboBox(String label) {
	    ComboBox<LightNetworkServiceInfo> comboBox = new ComboBox<>(label);
	    comboBox.setWidthFull();
	    comboBox.setItemLabelGenerator(LabelGenerators.networkServiceInfoLabelGenerator());
	    return comboBox;
	}

	public static ComboBox<ServiceBandwidth> createServiceBandwidthComboBox(String label) {
	    ComboBox<ServiceBandwidth> comboBox = new ComboBox<>(label);
	    comboBox.setWidthFull();
	    comboBox.setItemLabelGenerator(LabelGenerators.serviceBandwidthLabelGenerator());
	    return comboBox;
	}

	public static ComboBox<CircuitType> createCircuitTypeComboBox(String label) {
	    ComboBox<CircuitType> comboBox = new ComboBox<>(label);
	    comboBox.setWidthFull();
	    comboBox.setItemLabelGenerator(LabelGenerators.circuitTypeLabelGenerator());
	    return comboBox;
	}

	public static ComboBox<LightNetworkServiceTrafficPlan> createTrafficPlanAEndComboBox(String label) {
	    ComboBox<LightNetworkServiceTrafficPlan> comboBox = new ComboBox<>(label);
	    comboBox.setWidthFull();
	    comboBox.setItemLabelGenerator(LabelGenerators.trafficPlanAEndMdfPortLabelGenerator());
	    return comboBox;
	}


	public static DateTimePicker createDateTimePicker(String label) {
		DateTimePicker dateTimePicker = new DateTimePicker(label);
	    dateTimePicker.setWidthFull();
	    return dateTimePicker;
	}

	public static ComboBox<LightNodeSiteDto> createLightNodeSiteDtoComboBox(String label) {
		ComboBox<LightNodeSiteDto> comboBox = new ComboBox<>(label);
		comboBox.setWidthFull();
		comboBox.setItemLabelGenerator(LabelGenerators.lightNodeSiteDtoLabelGenerator());
		comboBox.setClearButtonVisible(true);
		return comboBox;
	}

	public static ComboBox<LightWdmDTO> createLightWdmDtoComboBox(String label) {
		ComboBox<LightWdmDTO> comboBox = new ComboBox<>(label);
		comboBox.setWidthFull();
		comboBox.setItemLabelGenerator(LabelGenerators.lightWdmDtoLabelGenerator());
		comboBox.setClearButtonVisible(true);
		return comboBox;
	}

	public static ComboBox<LightBoardDTO> createLightBoardDtoComboBox(String label) {
		ComboBox<LightBoardDTO> comboBox = new ComboBox<>(label);
		comboBox.setWidthFull();
		comboBox.setItemLabelGenerator(LabelGenerators.lightBoardDtoLabelGenerator());
		comboBox.setClearButtonVisible(true);
		return comboBox;
	}

	public static ComboBox<LightInterfaceDTO> createLightInterfaceDtoComboBox(String label) {
		ComboBox<LightInterfaceDTO> comboBox = new ComboBox<>(label);
		comboBox.setWidthFull();
		comboBox.setItemLabelGenerator(LabelGenerators.lightInterfaceDtoLabelGenerator());
		comboBox.setClearButtonVisible(true);
		return comboBox;
	}


	public static <T> void clearAndDisableCombo(ComboBox<T> combo) {
		if (combo == null) {
			return;
		}
		combo.clear();
		combo.setEnabled(false);
	}
}
