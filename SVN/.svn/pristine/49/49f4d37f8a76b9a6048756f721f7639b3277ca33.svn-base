package com.nettom.ace.ucmdb.portconfiguration.ui;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.catalog.EquipmentModelCabinetType;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

@CssImport("./styles/style.css")
public class PhysicalConfigurationToolBar extends HorizontalLayout {

	private static final long serialVersionUID = 1L;

	private Div manageCabinets;
	private Span cabinetCounter;
	private Icon nextCabinet;
	private Icon previousCabinet;
	private Button forNextCabinetIcon;
	private Button forPreviousCabinetIcon;

	private Icon addCabinetIcon;
	private Icon removeCabinetIcon;
	private Button addCabinetButton;
	private Button removeCabinetButton;
	private List<EquipmentModelCabinetType> equipmentModel;

	private String cabinetTypeCode;
	private Integer index;
	private Integer numberOfCabinets;
	private HorizontalLayout centerLayout;

	public PhysicalConfigurationToolBar(List<EquipmentModelCabinetType> equipmentModel) {
		super();

		this.equipmentModel = equipmentModel;

		setWidthFull();
		setAlignItems(Alignment.CENTER);
		setJustifyContentMode(JustifyContentMode.BETWEEN);

		manageCabinets = new Div();
		manageCabinets.setId("physical-configuration-manage-cabinets");

		// Cabinet icons and counter setup
		nextCabinet = new Icon(VaadinIcon.ANGLE_RIGHT);
		nextCabinet.getElement().setAttribute("Title", "Next Cabinet");
		previousCabinet = new Icon(VaadinIcon.ANGLE_LEFT);
		previousCabinet.getElement().setAttribute("Title", "Previous Cabinet");
		cabinetCounter = new Span();
		forNextCabinetIcon = new Button(nextCabinet);
		forPreviousCabinetIcon = new Button(previousCabinet);

		// Add and remove cabinet icons
		addCabinetIcon = new Icon(VaadinIcon.PLUS_CIRCLE);
		addCabinetIcon.getElement().setAttribute("Title", "Add Cabinet");
		removeCabinetIcon = new Icon(VaadinIcon.MINUS_CIRCLE);
		removeCabinetIcon.getElement().setAttribute("Title", "Remove Cabinet");
		addCabinetButton = new Button(addCabinetIcon);
		removeCabinetButton = new Button(removeCabinetIcon);

		// Style the toolbar items
		nextCabinet.setId("physical-configuration-next-cabinet");
		previousCabinet.setId("physical-configuration-previous-cabinet");
		cabinetCounter.setId("physical-configuration-cabinet-counter");

		// Add buttons to the manageCabinets div
		manageCabinets.add(addCabinetButton, removeCabinetButton);

		// Add components to the toolbar
		this.add(manageCabinets);
		centerLayout = new HorizontalLayout(forPreviousCabinetIcon, cabinetCounter, forNextCabinetIcon);
		centerLayout.setClassName("center-toolbar-section");
		centerLayout.setSpacing(true);
		centerLayout.setAlignItems(Alignment.CENTER);

		if (equipmentModel != null && equipmentModel.size() == 1) {
			forNextCabinetIcon.setEnabled(false);
			forPreviousCabinetIcon.setEnabled(false);
			addCabinetButton.setEnabled(false);
		}

		this.add(centerLayout);
	}

	public Div getToolBarContainer() {
		return manageCabinets;
	}

	public void setToolBarContainer(Div toolBarContainer) {
		this.manageCabinets = toolBarContainer;
	}

	public Span getCabinetCounter() {
		return cabinetCounter;
	}

	public void setCabinetCounter(Span cabinetCounter) {
		this.cabinetCounter = cabinetCounter;
	}

	public Icon getNextCabinet() {
		return nextCabinet;
	}

	public void setNextCabinet(Icon nextCabinet) {
		this.nextCabinet = nextCabinet;
	}

	public Icon getPreviousCabinet() {
		return previousCabinet;
	}

	public void setPreviousCabinet(Icon previousCabinet) {
		this.previousCabinet = previousCabinet;
	}

	public Button getForNextCabinetIcon() {
		return forNextCabinetIcon;
	}

	public void setForNextCabinetIcon(Button forNextCabinetIcon) {
		this.forNextCabinetIcon = forNextCabinetIcon;
	}

	public Button getForPreviousCabinetIcon() {
		return forPreviousCabinetIcon;
	}

	public void setForPreviousCabinetIcon(Button forPreviousCabinetIcon) {
		this.forPreviousCabinetIcon = forPreviousCabinetIcon;
	}

	public Div getManageCabinets() {
		return manageCabinets;
	}

	public void setManageCabinets(Div manageCabinets) {
		this.manageCabinets = manageCabinets;
	}

	public Icon getAddCabinetIcon() {
		return addCabinetIcon;
	}

	public void setAddCabinetIcon(Icon addCabinetIcon) {
		this.addCabinetIcon = addCabinetIcon;
	}

	public Icon getRemoveCabinet() {
		return removeCabinetIcon;
	}

	public void setRemoveCabinet(Icon removeCabinet) {
		this.removeCabinetIcon = removeCabinet;
	}

	public Button getAddCabinetButton() {
		return addCabinetButton;
	}

	public void setAddCabinetButton(Button addCabinetButton) {
		this.addCabinetButton = addCabinetButton;
	}

	public Button getRemoveCabinetButton() {
		return removeCabinetButton;
	}

	public void setRemoveCabinetButton(Button removeCabinetButton) {
		this.removeCabinetButton = removeCabinetButton;
	}

	public Icon getRemoveCabinetIcon() {
		return removeCabinetIcon;
	}

	public void setRemoveCabinetIcon(Icon removeCabinetIcon) {
		this.removeCabinetIcon = removeCabinetIcon;
	}

	public List<EquipmentModelCabinetType> getEquipmentModel() {
		return equipmentModel;
	}

	public void setEquipmentModel(List<EquipmentModelCabinetType> equipmentModel) {
		this.equipmentModel = equipmentModel;
	}

	public String getCabinetTypeCode() {
		return cabinetTypeCode;
	}

	public void setCabinetTypeCode(String cabinetTypeCode) {
		this.cabinetTypeCode = cabinetTypeCode;
	}

	public Integer getIndex() {
		return index;
	}

	public void setIndex(Integer index) {
		this.index = index;
	}

	public Integer getNumberOfCabinets() {
		return numberOfCabinets;
	}

	public void setNumberOfCabinets(Integer numberOfCabinets) {
		this.numberOfCabinets = numberOfCabinets;
	}

	public HorizontalLayout getCenterLayout() {
		return centerLayout;
	}

	public void setCenterLayout(HorizontalLayout centerLayout) {
		this.centerLayout = centerLayout;
	}

	

}
