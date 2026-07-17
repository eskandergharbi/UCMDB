package com.nettom.ace.ucmdb.ui.form;

import com.nettom.ace.ucmdb.domain.dto.LightNode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.CircuitTransMode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.networkservice.InvNetworkServiceProvisionning;
import com.vaadin.flow.component.gridpro.GridPro;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

public class KlmTributarySelectionComponent extends VerticalLayout {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private Binder<InvNetworkServiceProvisionning> binder;
	private GridPro grid;
	private TextField transmissionModeField;

	private InvNode node;
	private CircuitTransMode transmissionMode;

	public KlmTributarySelectionComponent(CircuitTransMode transmissionMode, LightNode node,String tribNo) {
		this.transmissionMode=transmissionMode;
		transmissionModeField=new TextField("Transmission Mode");
		if(transmissionMode!=null)
		transmissionModeField.setValue(transmissionMode.toString());
		transmissionModeField.setEnabled(false);
		grid = new GridPro<>();
		grid.setHeight("200px"); // Adjust this value based on row height
		grid.getElement().getStyle().set("overflow", "auto"); // Enable scrolling
		// grid.addColumn()
		add(transmissionModeField,grid);
	}

}
