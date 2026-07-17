package com.nettom.ace.ucmdb.portconfiguration.ui;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;

public class ManageCabinetComponents {

	
	private Button forAddCabinetIcon;
	private Button forDeleteCabinetIcon;
	private Icon addCabinetIcon;
	private Icon deleteCabinetIcon;
	
	public ManageCabinetComponents() {
		addCabinetIcon = new Icon(VaadinIcon.PLUS);
		deleteCabinetIcon = new Icon(VaadinIcon.MINUS);
		forAddCabinetIcon = new Button(addCabinetIcon);
		forDeleteCabinetIcon = new Button(deleteCabinetIcon);
		addCabinetIcon.setId("physical-configuration-add-cabinet-icon");
		deleteCabinetIcon.setId("physical-configuration-delete-cabinet-icon");
	}

	
	public Icon getAddCabinetIcon() {
		return addCabinetIcon;
	}

	public void setAddCabinetIcon(Icon addCabinetIcon) {
		this.addCabinetIcon = addCabinetIcon;
	}

	public Icon getDeleteCabinetIcon() {
		return deleteCabinetIcon;
	}

	public void setDeleteCabinetIcon(Icon deleteCabinetIcon) {
		this.deleteCabinetIcon = deleteCabinetIcon;
	}

	public Button getForAddCabinetIcon() {
		return forAddCabinetIcon;
	}

	public void setForAddCabinetIcon(Button forAddCabinetIcon) {
		this.forAddCabinetIcon = forAddCabinetIcon;
	}

	public Button getForDeleteCabinetIcon() {
		return forDeleteCabinetIcon;
	}

	public void setForDeleteCabinetIcon(Button forDeleteCabinetIcon) {
		this.forDeleteCabinetIcon = forDeleteCabinetIcon;
	}
}
