package com.nettom.ace.ucmdb.ui.form;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.catalog.InvServiceBandwidth;
import com.nettom.ace.ucmdb.domain.model.catalog.preferences.BandwitdthTechnology;
import com.nettom.ace.ucmdb.domain.model.network.mpls.SpeedUnit;
import com.nettom.ace.ucmdb.domain.service.catalog.InvServiceBandwidthService;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

public class InvServiceBandwidthEditForm extends CommonEditForm<InvServiceBandwidth> {

	private static final String BW_NAME = getTranslation("ucmdb.view.edit.invserviceaccount.bwname");
	private static final String TECHNO = getTranslation("ucmdb.view.edit.invserviceaccount.techno");
	private static final String UNIT = getTranslation("ucmdb.view.edit.invserviceaccount.unit");
	private static final String CAPACITY = getTranslation("ucmdb.view.edit.invserviceaccount.capacityunit");
	private static final String DESCRIPTION = getTranslation("ucmdb.view.edit.invserviceaccount.description");
	private static final String NEGATIVE_ERROR = getTranslation("ucmdb.view.edit.invserviceaccount.negative");
	private static final String ALREADY_EXIST = getTranslation("ucmdb.view.edit.invserviceaccount.exist");

	
	private TextField bwNameField;
	private TextField idFeild;
	private ComboBox<BandwitdthTechnology> technoField;
	private ComboBox<SpeedUnit> unitField;
	private NumberField capacityField;
	private TextArea description;
	
	public InvServiceBandwidthEditForm (InvServiceBandwidthService service) {
		super();

		idFeild= new TextField();
		bwNameField = new TextField(BW_NAME);
		technoField = new ComboBox<BandwitdthTechnology>(TECHNO);
		unitField = new ComboBox<SpeedUnit>(UNIT);
		capacityField = new NumberField(CAPACITY);
		description = new TextArea(DESCRIPTION);
		
		add(bwNameField,technoField,unitField,capacityField);
		add(description,2);
		
		binder.forField(idFeild).bind(InvServiceBandwidth::getId,InvServiceBandwidth::setId);
		
		binder.forField(bwNameField).asRequired().withValidator(name -> {
            return !service.existsByBwNameAndNotId(name,  idFeild.getValue());
        }, ALREADY_EXIST).bind(InvServiceBandwidth::getBwName, InvServiceBandwidth::setBwName);



		technoField.setItems(BandwitdthTechnology.values());
		binder.forField(technoField).asRequired().bind(InvServiceBandwidth::getTechno,InvServiceBandwidth::setTechno);
		technoField.addValueChangeListener(event -> onSelectedTechnoChanged());
		binder.forField(unitField).asRequired().bind(InvServiceBandwidth::getUnit,InvServiceBandwidth::setUnit);
		
		capacityField.setMin(0);
		capacityField.setStep(1);

		binder.forField(capacityField)
		.asRequired()
	    .withValidator(value -> value >= 0, NEGATIVE_ERROR)
	    .bind(InvServiceBandwidth::getCapacity, InvServiceBandwidth::setCapacity);


		binder.forField(description).bind(InvServiceBandwidth::getDescription, InvServiceBandwidth::setDescription);
	}
	
	private void onSelectedTechnoChanged() {
	    if (technoField.getValue() != null) {
	        unitField.clear();
	        List<SpeedUnit> speedUnits = SpeedUnit.getSpeedUnitsByTechnology(technoField.getValue());
	        unitField.setItems(speedUnits);
	        if (!speedUnits.isEmpty()) {
	            unitField.setValue(speedUnits.get(0));
	        }
	    }
	}

	
	public Binder<InvServiceBandwidth> getBinder() {
		return binder;
	}

	public void setBinder(Binder<InvServiceBandwidth> binder) {
		this.binder = binder;
	}

}
