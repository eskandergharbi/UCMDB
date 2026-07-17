package com.nettom.ace.ucmdb.ui.utils;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.view.network.qos.cir.InvQosCir;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.grid.Grid.Column;
import com.vaadin.flow.component.grid.HeaderRow;
import com.vaadin.flow.component.gridpro.GridPro;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.data.binder.Binder;

public class QoscirGrid extends VerticalLayout {

	private static final long serialVersionUID = 1L;
	private GridPro<InvQosCir> grid;
	private Binder<InvQosCir> binder;
	private List<InvQosCir> items = new ArrayList<>();
	private static final String EDIT = "Edit";
	private static final String DELETE = "Delete";
	protected static final String DEFAULT_ACTION_KEY = "DEFAULT_ACTION_KEY";
	Button deleteButton;
	Button newButton;

	public QoscirGrid(String header, String title) {
		super();
		this.setWidthFull();

		grid = new GridPro<>(InvQosCir.class);
		grid.setHeightByRows(true);
		newButton = new Button("", VaadinIcon.PLUS.create(), item -> {
			createRow();
		});
		
		newButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		
		binder = new Binder<>(InvQosCir.class);
		items = new ArrayList<>();
		InvQosCir instance = new InvQosCir();
//		instance.setDecValue(2000);
		items.add(instance);
		grid.setItems(items);
		grid.removeAllColumns();
		grid.addComponentColumn(pointCode -> {
			HorizontalLayout actionLayout = new HorizontalLayout();
			Icon deleteIcon = VaadinIcon.TRASH.create();
			deleteButton = new Button(deleteIcon);
			deleteButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE, ButtonVariant.LUMO_ERROR);
			deleteButton.getElement().setAttribute("title", DELETE);
			deleteButton.addClickListener(e -> {
				delete(pointCode);
			});
			actionLayout.add(deleteButton);
			return actionLayout;
		}).setKey(DEFAULT_ACTION_KEY).setWidth("50px").setHeader(newButton).setFlexGrow(0);

		Column<InvQosCir> cirColumn = grid.addEditColumn(InvQosCir::getCir).text((item, newValue) -> {
			try {
				item.setCir(Integer.parseInt(newValue));
				binder.writeBeanIfValid(item); // Ensure binder validates changes
				grid.getDataProvider().refreshItem(item);
			} catch (NumberFormatException e) {
				item.setCir(0);
				NotificationManager.autoCloseableErrorNotification("Invalid input: Please enter a valid number", 3000);
			}
		}).setHeader("Cir");

		HeaderRow headerRow = grid.prependHeaderRow();
		headerRow.getCell(cirColumn).setComponent(new H4(title));

//		grid.addColumn(pointCode -> pointCode.getCir() != null
//				? Integer.toHexString(pointCode.getCir()).toUpperCase()
//						: "").setHeader("HEX");

		Column<InvQosCir> pirColumn = grid.addEditColumn(InvQosCir::getPir).text((item, newValue) -> {
			try {
				item.setPir(Integer.parseInt(newValue));
				binder.writeBeanIfValid(item); // Ensure binder validates changes
				grid.getDataProvider().refreshItem(item);
			} catch (NumberFormatException e) {
				item.setCir(0);
				NotificationManager.autoCloseableErrorNotification("Invalid input: Please enter a valid number", 3000);
			}
		}).setHeader("Pir");

		Column<InvQosCir> qosProfileColumn = grid.addEditColumn(InvQosCir::getQosProfile).text((item, newValue) -> {
			item.setQosProfile(newValue);
			binder.writeBeanIfValid(item); // Ensure binder validates changes
			grid.getDataProvider().refreshItem(item);
		}).setHeader("Qos-profile");

		add(grid);
	}

	private void createRow() {
		items.add(new InvQosCir());
		grid.getDataProvider().refreshAll();
	}

	public List<InvQosCir> getItems() {
		return items;
	}

	public void setItems(List<InvQosCir> items) {
		this.items = items;
		grid.setItems(items);
	}

	private void delete(InvQosCir pointCode) {
		items.remove(pointCode);
		grid.getDataProvider().refreshAll();
	}

	public void isGridEnabled(boolean enabled) {
		newButton.setEnabled(enabled);
		deleteButton.setEnabled(enabled);
	}
}
