package com.nettom.ace.ucmdb.ui.utils;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.view.network.vpn.command.InvVpnCommand;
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

public class VpnCommandGrid extends VerticalLayout {

	private static final long serialVersionUID = 1L;
	private GridPro<InvVpnCommand> grid;
	private Binder<InvVpnCommand> binder;
	private List<InvVpnCommand> items = new ArrayList<>();
	
	private static final String EDIT = "Edit";
	private static final String DELETE = "Delete";
	protected static final String DEFAULT_ACTION_KEY = "DEFAULT_ACTION_KEY";
	
	Button deleteButton;
	Button newButton;

	public VpnCommandGrid(String header, String title) {
		super();
		this.setWidthFull();

		grid = new GridPro<>(InvVpnCommand.class);
		grid.setHeightByRows(true);
		newButton = new Button("", VaadinIcon.PLUS.create(), item -> {
			createRow();
		});
		
		newButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		
		binder = new Binder<>(InvVpnCommand.class);
		items = new ArrayList<>();
		InvVpnCommand instance = new InvVpnCommand();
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

		Column<InvVpnCommand> commandColumn = grid.addEditColumn(InvVpnCommand::getCommand).text((item, newValue) -> {
				item.setCommand(newValue);
				binder.writeBeanIfValid(item); // Ensure binder validates changes
				grid.getDataProvider().refreshItem(item);
		}).setHeader("Command");

		HeaderRow headerRow = grid.prependHeaderRow();
		headerRow.getCell(commandColumn).setComponent(new H4(title));

		Column<InvVpnCommand> attributeColumn = grid.addEditColumn(InvVpnCommand::getAttribute).text((item, newValue) -> {
			item.setAttribute(newValue);
			binder.writeBeanIfValid(item); // Ensure binder validates changes
			grid.getDataProvider().refreshItem(item);
		}).setHeader("Attribute");

		add(grid);
	}

	private void createRow() {
		items.add(new InvVpnCommand());
		grid.getDataProvider().refreshAll();
	}

	public List<InvVpnCommand> getItems() {
		return items;
	}

	public void setItems(List<InvVpnCommand> items) {
		this.items = items;
		grid.setItems(items);
	}

	private void delete(InvVpnCommand pointCode) {
		items.remove(pointCode);
		grid.getDataProvider().refreshAll();
	}

	public void isGridEnabled(boolean enabled) {
		newButton.setEnabled(enabled);
		deleteButton.setEnabled(enabled);
	}
}
