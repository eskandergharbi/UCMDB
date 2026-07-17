package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.List;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode;
import com.nettom.ace.ucmdb.domain.model.catalog.CircuitType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvCircuitTraffic;
import com.nettom.ace.ucmdb.ui.LocalDateTimeToLocalDateConverter;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

public class CircuitTrafficEditComponent extends AbstractAceElementEditComponent<InvCircuitTraffic>{

	private TextField nameField;
	private TextField descriptionField;
	private TextField fromNodeField;
	private TextField toNodeField;
	private DatePicker dateField;
	private TextField requesterField;
	private ComboBox<TransmissionMode> transmissionModeComboBox;
	private ComboBox<CircuitType> typeOfCircuitComboBox;
	private TextField vlanField;
	private NumberField capacityField;
	private TextField additionalInfoField;
	
	private static final long serialVersionUID = -4510331914958259919L;
	private static final String NAME = getTranslation("ucmdb.form.bts.name");
	private static final String DESCRITPTION = getTranslation("ucmdb.form.circuit-traffic.description");
	private static final String DATE = getTranslation("ucmdb.form.circuit-traffic.insert-date");
	private static final String FROM_NODE = getTranslation("ucmdb.form.circuit-traffic.from-node");
	private static final String TO_NODE = getTranslation("ucmdb.form.circuit-traffic.to-node");
	private static final String REQUESTER = getTranslation("ucmdb.form.circuit-traffic.requester");
	private static final String TRANSMISSION_MODE = getTranslation("ucmdb.form.circuit-traffic.transmission-mode");
	private static final String TYPE_OF_CIRCUIT = getTranslation("ucmdb.form.circuit-traffic.type-of-circuit");
	private static final String VLAN = getTranslation("ucmdb.form.circuit-traffic.vlan");
	private static final String CAPACITY = getTranslation("ucmdb.form.circuit-traffic.capacity");
	private static final String ADDITIONAL_INFO = getTranslation("ucmdb.form.circuit-traffic.additional-info");
	
	
	 
	
	public CircuitTrafficEditComponent(String elementId,GisContext gmapBuilder) {
		super(UcmdbServices.getInstance().getInvCircuitTrafficService(),elementId,PossibleNodeType.CircuitTraffic,gmapBuilder);
	}

	

	@Override
	protected PointElementType getPointElementType() {
		return null;
	}

	@Override
	protected NetStatus getCurrentNetStatus() {
		return null;
	}

	@Override
	protected SubNetStatus getCurrentSubNetStatus() {
		return null;
	}
	
	@Override
	protected InvCircuitTraffic loadElementDataById(String elementId) {
		if (elementId != null)
			editedElement = this.entityService.loadById(elementId);
		invElementBinder = new Binder<InvCircuitTraffic>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}
	
	@Override
	protected Component getElementPropertiesLayout() {
		super.getElementPropertiesLayout();
		nameField = new TextField(NAME);
		nameField.setWidthFull();
		descriptionField = new TextField(DESCRITPTION);
		descriptionField.setWidthFull();
		fromNodeField = new TextField(FROM_NODE);
		fromNodeField.setWidthFull();
		toNodeField = new TextField(TO_NODE);
		toNodeField.setWidthFull();
		dateField = new DatePicker(DATE);
		dateField.setWidthFull();
		requesterField = new TextField(REQUESTER);
		requesterField.setWidthFull();
		transmissionModeComboBox = createTransmissionModeComboBox();
		typeOfCircuitComboBox = createTypeOfCircuitComboBox();
		
		capacityField = new NumberField(CAPACITY);
		capacityField.setWidthFull();
		vlanField = new TextField(VLAN);
		vlanField.setWidthFull();
		additionalInfoField = new TextField(ADDITIONAL_INFO);
		
		
		invElementBinder.forField(nameField).bind(InvCircuitTraffic::getName, InvCircuitTraffic::setName);
		invElementBinder.forField(descriptionField).bind(InvCircuitTraffic::getDescription, InvCircuitTraffic::setDescription);
		invElementBinder.forField(dateField).withConverter(new LocalDateTimeToLocalDateConverter()).bind(InvCircuitTraffic::getInsertdate, InvCircuitTraffic::setInsertdate);
		invElementBinder.forField(fromNodeField).bind(InvCircuitTraffic::getSourceNameName, InvCircuitTraffic::setSourceNameName);
		invElementBinder.forField(toNodeField).bind(InvCircuitTraffic::getDestinationNodeName, InvCircuitTraffic::setDestinationNodeName);
		invElementBinder.forField(requesterField).bind(InvCircuitTraffic::getRequester, InvCircuitTraffic::setRequester);
		invElementBinder.forField(transmissionModeComboBox).bind(InvCircuitTraffic::getTransmissionMode, InvCircuitTraffic::setTransmissionMode);
		invElementBinder.forField(capacityField).withConverter(Double::floatValue,Float::doubleValue).bind(InvCircuitTraffic::getCapacity, InvCircuitTraffic::setCapacity);
		invElementBinder.forField(vlanField).bind(InvCircuitTraffic::getVlan, InvCircuitTraffic::setVlan);
		invElementBinder.forField(additionalInfoField).bind(InvCircuitTraffic::getAdditionalInfo, InvCircuitTraffic::setAdditionalInfo);
		elementPropertiesformLayout.add(nameField,descriptionField,fromNodeField,toNodeField,dateField,requesterField,transmissionModeComboBox,
		typeOfCircuitComboBox,capacityField,vlanField,additionalInfoField);
		elementDetailsLayout.add( new VerticalLayout(elementPropertiesformLayout));
		elementDetailsLayout.addClassName("verticalLayout-resize");
		storeOriginalValues(elementPropertiesformLayout.getChildren());
		return elementDetailsLayout;
	}

	
	private ComboBox<CircuitType> createTypeOfCircuitComboBox() {
		ComboBox<CircuitType> typeOfCircuit = new ComboBox<CircuitType>(TYPE_OF_CIRCUIT);
		List<CircuitType> circuitTypes;
		typeOfCircuit.setWidthFull();
		circuitTypes = UcmdbServices.getInstance().getCircuitTypeServices().findAnyMatching();
		typeOfCircuit.setItems(circuitTypes); 
		typeOfCircuit.setValue(this.editedElement.getCircuitType());
		typeOfCircuit.setItemLabelGenerator(item -> item != null && item.getName() != null ? item.getName() : "");
        return typeOfCircuit;
	}
	
	private ComboBox<TransmissionMode> createTransmissionModeComboBox() {
        ComboBox<TransmissionMode> transmissionMode = new ComboBox<>(TRANSMISSION_MODE);
        transmissionMode.setWidthFull();
        transmissionMode.setItems(TransmissionMode.values()); 
        transmissionMode.setItemLabelGenerator(item -> item != null && item.name() != null ? item.name() : "");
        return transmissionMode;
	}
	 @Override
	protected void initMap() {
		 // flash circuit path
	}



	@Override
	protected void saveAction() throws UcmdbException {
	}



	@Override
	protected InvCircuitTraffic loadElement(String elementObjectId) {
		if (elementObjectId != null) {
			editedElement = UcmdbServices.getInstance().getInvCircuitTrafficService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
			this.isEditView=true;
		} else {
			this.isEditView=false;
			editedElement = new InvCircuitTraffic();
		}
		invElementBinder = new Binder<InvCircuitTraffic>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}
	
	@Override
	public boolean includeMap() {
		return false;
	}
}
