package com.nettom.ace.ucmdb.ui.utils;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfEntries;
import com.nettom.ace.ucmdb.ui.form.IpAddressField;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.Grid.Column;
import com.vaadin.flow.component.grid.HeaderRow;
import com.vaadin.flow.component.gridpro.GridPro;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.data.binder.Binder;

public class OspfEntriesGrid extends VerticalLayout {

	private static final long serialVersionUID = 1L;

	private GridPro<OspfEntries> grid;
	private List<OspfEntries> items = new ArrayList<>();
	private Binder<OspfEntries> binder;
	private static final String DELETE = "Delete";
	private Button newButton;

	public OspfEntriesGrid(String header, String title) {
		super();
		this.setWidthFull();

		grid = new GridPro<>(OspfEntries.class);
		grid.setHeightByRows(true);
		grid.setItems(items);
		grid.removeAllColumns();

		newButton = new Button("", VaadinIcon.PLUS.create(), event -> createRow());
		newButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		grid.addComponentColumn(this::createDeleteButton).setWidth("50px").setFlexGrow(0).setHeader(newButton);
		Column<OspfEntries> networkIpColumn = grid.addComponentColumn(this::createNetworkIpField)
				.setHeader("Network IP").setWidth("30%");
		grid.addComponentColumn(this::createSubnetMaskField).setHeader("Subnet Mask").setWidth("30%");
		
		grid.addEditColumn(OspfEntries::getArea).text((item, newValue) -> {
				item.setArea(newValue);
				binder.writeBeanIfValid(item); // Ensure binder validates changes
				grid.getDataProvider().refreshItem(item);
		}).setHeader("Area");
		
		grid.addEditColumn(OspfEntries::getDescription).text((item, newValue) -> {
				item.setDescription(newValue);
				binder.writeBeanIfValid(item); // Ensure binder validates changes
				grid.getDataProvider().refreshItem(item);
		}).setHeader("Description");
		
		binder = new Binder<>(OspfEntries.class);
		grid.getEditor().setBinder(binder);
		grid.getEditor().setBuffered(true);

		HeaderRow headerRow = grid.prependHeaderRow();
		headerRow.getCell(networkIpColumn).setComponent(new H4(title));

		add(grid);

		grid.getDataProvider().refreshAll();
	}

	private Component createNetworkIpField(OspfEntries ospfEntries) {
		IpAddressField ipAddressField = new IpAddressField();
		ipAddressField.setShowPrefix(false);
		ipAddressField.setWidthFull();
		ipAddressField.setValue(ospfEntries.getNetworkIp());

		ipAddressField.addValueChangeListener(event -> {
			String newValue = event.getValue();
			if (newValue != null && !newValue.trim().isEmpty()) {
				ospfEntries.setNetworkIp(newValue.trim());
			} else {
				ospfEntries.setNetworkIp("");
			}
		});

		return ipAddressField;
	}

	private Component createSubnetMaskField(OspfEntries ospfEntries) {
		IpAddressField ipAddressField = new IpAddressField();
		ipAddressField.setShowPrefix(false);
		ipAddressField.setWidthFull();
		ipAddressField.setValue(ospfEntries.getNetworkIp());

		ipAddressField.addValueChangeListener(event -> {
			String newValue = event.getValue();
			if (newValue != null && !newValue.trim().isEmpty()) {
				ospfEntries.setNetworkIp(newValue.trim());
			} else {
				ospfEntries.setNetworkIp("");
			}
		});

		return ipAddressField;
	}
	
	private Button createDeleteButton(OspfEntries item) {
		Icon deleteIcon = VaadinIcon.TRASH.create();
		Button deleteButton = new Button(deleteIcon, click -> delete(item));
		deleteButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE, ButtonVariant.LUMO_ERROR);
		deleteButton.getElement().setAttribute("title", DELETE);
		return deleteButton;
	}

	private void delete(OspfEntries item) {
		items.remove(item);
		grid.getDataProvider().refreshAll();
	}

	private void createRow() {
		OspfEntries newRow = new OspfEntries();
		createNetworkIpField(newRow);
		createSubnetMaskField(newRow);
		items.add(newRow);
		grid.getDataProvider().refreshAll();
	}

	public Grid<OspfEntries> getGrid() {
		return grid;
	}

	public void setGrid(GridPro<OspfEntries> grid) {
		this.grid = grid;
	}

	public List<OspfEntries> getItems() {
		return items;
	}

	public void setItems(List<OspfEntries> items) {
		this.items = items;
		grid.setItems(items);
	}
}