package com.nettom.ace.ucmdb.ui.utils;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfNextHop;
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

public class OspfNextHopeGrid extends VerticalLayout {

	private static final long serialVersionUID = 1L;

	private GridPro<OspfNextHop> grid;
	private List<OspfNextHop> items = new ArrayList<>();
	private Binder<OspfNextHop> binder;
	private static final String DELETE = "Delete";
	private Button newButton;

	public OspfNextHopeGrid(String header, String title) {
		super();
		this.setWidthFull();

		grid = new GridPro<>(OspfNextHop.class);
		grid.setHeightByRows(true);
		grid.setItems(items);
		grid.removeAllColumns();

		newButton = new Button("", VaadinIcon.PLUS.create(), event -> createRow());
		newButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		grid.addComponentColumn(this::createDeleteButton).setWidth("50px").setFlexGrow(0).setHeader(newButton);

		Column<OspfNextHop> ipAddressColumn = grid.addComponentColumn(this::createIpAddressField)
				.setHeader("IP Address").setFlexGrow(1);
//		grid.addColumn(OspfNextHop::getWeight).setAutoWidth(true).setHeader("");

		grid.addEditColumn(OspfNextHop::getWeight).text((item, newValue) -> {
			try {
				item.setWeight(Integer.parseInt(newValue));
				binder.writeBeanIfValid(item); // Ensure binder validates changes
				grid.getDataProvider().refreshItem(item);
			} catch (NumberFormatException ex) {
				item.setWeight(0);
			}
		}).setHeader("Weight");

		binder = new Binder<>(OspfNextHop.class);
		grid.getEditor().setBinder(binder);
		grid.getEditor().setBuffered(true);

		HeaderRow headerRow = grid.prependHeaderRow();
		headerRow.getCell(ipAddressColumn).setComponent(new H4(title));

		add(grid);

		grid.getDataProvider().refreshAll();
	}

	private Component createIpAddressField(OspfNextHop ospfNextHop) {
		IpAddressField ipAddressField = new IpAddressField();
		ipAddressField.setShowPrefix(false);
		ipAddressField.setWidthFull();
		ipAddressField.setValue(ospfNextHop.getNetworkIp());

		ipAddressField.addValueChangeListener(event -> {
			String newValue = event.getValue();
			if (newValue != null && !newValue.trim().isEmpty()) {
				ospfNextHop.setNetworkIp(newValue.trim());
			} else {
				ospfNextHop.setNetworkIp("");
			}
		});

		return ipAddressField;
	}

	private Button createDeleteButton(OspfNextHop item) {
		Icon deleteIcon = VaadinIcon.TRASH.create();
		Button deleteButton = new Button(deleteIcon, click -> delete(item));
		deleteButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE, ButtonVariant.LUMO_ERROR);
		deleteButton.getElement().setAttribute("title", DELETE);
		return deleteButton;
	}

	private void delete(OspfNextHop item) {
		items.remove(item);
		grid.getDataProvider().refreshAll();
	}

	private void createRow() {
		OspfNextHop newRow = new OspfNextHop();
		createIpAddressField(newRow);
		items.add(newRow);
		grid.getDataProvider().refreshAll();
	}

	public Grid<OspfNextHop> getGrid() {
		return grid;
	}

	public void setGrid(GridPro<OspfNextHop> grid) {
		this.grid = grid;
	}

	public List<OspfNextHop> getItems() {
		return items;
	}

	public void setItems(List<OspfNextHop> items) {
		this.items = items;
		grid.setItems(items);
	}
}