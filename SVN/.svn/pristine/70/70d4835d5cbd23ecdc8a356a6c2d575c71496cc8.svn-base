package com.nettom.ace.ucmdb.portconfiguration.ui;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.catalog.EquipmentModelCabinetType;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.provider.ListDataProvider;

@CssImport("./styles/style.css")
public class TemplatePanel extends VerticalLayout {

	private static final long serialVersionUID = 1L;

	private Div container;
	private Span panelTitle = new Span("Select Cabinet");
	private String legendDescription = "Select Cabinet";
	private Span panelLegend = new Span();
	private Icon searchIcon;
	private TextField searchTextField;
	private HorizontalLayout searchLayout;
	private Grid<String> cabinetsGrid;
	private Button addCabinetButton;
	private Button cancelCabinetButton;
	private HorizontalLayout buttonsLayout;
	private Map<Integer, EquipmentModelCabinetType> options;
	private ListDataProvider<String> dataProvider;
	private String filterText = "";

	public TemplatePanel(Map<Integer, EquipmentModelCabinetType> options ) {
		this.options = options;
		// Main container styling
		container = new Div();
		container.setId("physical-configuration-add-from-cabinet-list");
		container.addClassName("template-panel-container");

		// Title with improved style
		panelLegend.addClassName("panel-legend");
		panelLegend.add(new Span(legendDescription), new Hr());

		// Search layout with enhanced appearance
		searchTextField = new TextField();
		searchTextField.setPlaceholder("Search cabinets...");
		searchTextField.addClassName("search-text-field");

		searchIcon = VaadinIcon.SEARCH.create();
		searchIcon.setSize("20px"); // Adjust icon size as needed

		searchLayout = new HorizontalLayout();
		searchLayout.addClassName("search-layout");
		searchLayout.setSpacing(true);
		searchLayout.setAlignItems(Alignment.CENTER);
		searchLayout.add(searchIcon, searchTextField);

		// Text area for cabinet selection
		cabinetsGrid = new Grid<>(String.class);
		// cabinetsGrid.setEnabled(false);
		cabinetsGrid.setWidthFull();
		cabinetsGrid.addClassName("cabinets-area");

		// Buttons with better styling and spacing
		addCabinetButton = new Button("Apply");
		addCabinetButton.addClassName("apply-button");

		cancelCabinetButton = new Button("Cancel");
		cancelCabinetButton.addClassName("cancel-button");

		buttonsLayout = new HorizontalLayout();
		buttonsLayout.addClassName("buttons-layout");
		buttonsLayout.add(addCabinetButton, cancelCabinetButton);

		// Add components to the container
		container.add(panelLegend, searchLayout, cabinetsGrid, buttonsLayout);

		fillList();
		this.add(container);
	}

	public void fillList() {

		Set<String> cabinetTypeCodes = new HashSet<>();

		// Collecting cabinet type codes
		for (Map.Entry<Integer, EquipmentModelCabinetType>   cabinettype : options.entrySet()) {
			String cabinetTypeCode = cabinettype.getValue().getCabinetTypeCode();
			cabinetTypeCodes.add(cabinetTypeCode); // Assuming getCode() retrieves the cabinet code
		}

		cabinetsGrid.removeAllColumns();
		cabinetsGrid.addColumn(cabinetType -> cabinetType).setHeader("Cabinet Type");

		dataProvider = new ListDataProvider<String>(cabinetTypeCodes);

		searchTextField.addValueChangeListener(e -> {
			filterText = e.getValue().trim();
			if (filterText == "" || filterText.isEmpty()) {
				dataProvider.clearFilters();
			} else {
				dataProvider.setFilter(cabinet -> cabinet.toLowerCase().contains(filterText.toLowerCase()));
			}
		});

		searchIcon.addClickListener(e -> {
			if (filterText == "" || filterText.isEmpty()) {
				dataProvider.clearFilters();
			} else {
				dataProvider.setFilter(cabinet -> cabinet.toLowerCase().contains(filterText.toLowerCase()));
			}

		});

		cabinetsGrid.setItems(cabinetTypeCodes);
	}

	public Div getContainer() {
		return container;
	}

	public void setContainer(Div container) {
		this.container = container;
	}

	public Span getPanelTitle() {
		return panelTitle;
	}

	public void setPanelTitle(Span panelTitle) {
		this.panelTitle = panelTitle;
	}

	public String getLegendDescription() {
		return legendDescription;
	}

	public void setLegendDescription(String legendDescription) {
		this.legendDescription = legendDescription;
	}

	public Span getPanelLegend() {
		return panelLegend;
	}

	public void setPanelLegend(Span panelLegend) {
		this.panelLegend = panelLegend;
	}

	public Icon getSearchIcon() {
		return searchIcon;
	}

	public void setSearchIcon(Icon searchIcon) {
		this.searchIcon = searchIcon;
	}

	public TextField getSearchTextField() {
		return searchTextField;
	}

	public void setSearchTextField(TextField searchTextField) {
		this.searchTextField = searchTextField;
	}

	public HorizontalLayout getSearchLayout() {
		return searchLayout;
	}

	public void setSearchLayout(HorizontalLayout searchLayout) {
		this.searchLayout = searchLayout;
	}

	public Grid<String> getCabinetsArea() {
		return cabinetsGrid;
	}

	public void setCabinetsArea(Grid<String> cabinetsArea) {
		this.cabinetsGrid = cabinetsArea;
	}

	public Button getAddCabinetButton() {
		return addCabinetButton;
	}

	public void setAddCabinetButton(Button addCabinetButton) {
		this.addCabinetButton = addCabinetButton;
	}

	public Button getCancelCabinetButton() {
		return cancelCabinetButton;
	}

	public void setCancelCabinetButton(Button cancelCabinetButton) {
		this.cancelCabinetButton = cancelCabinetButton;
	}

	public HorizontalLayout getButtonsLayout() {
		return buttonsLayout;
	}

	public void setButtonsLayout(HorizontalLayout buttonsLayout) {
		this.buttonsLayout = buttonsLayout;
	}

	public Map<Integer, EquipmentModelCabinetType>  getOptions() {
		return options;
	}

	public void setOptions(Map<Integer, EquipmentModelCabinetType> options) {
		this.options = options;
	}

	public Grid<String> getCabinetsGrid() {
		return cabinetsGrid;
	}

	public void setCabinetsGrid(Grid<String> cabinetsGrid) {
		this.cabinetsGrid = cabinetsGrid;
	}

	public ListDataProvider<String> getDataProvider() {
		return dataProvider;
	}

	public void setDataProvider(ListDataProvider<String> dataProvider) {
		this.dataProvider = dataProvider;
	}

	public String getFilterText() {
		return filterText;
	}

	public void setFilterText(String filterText) {
		this.filterText = filterText;
	}
	
	

}
