package com.nettom.ace.ucmdb.ui.utils;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.mpls.route.map.IfMatchRouteMapCommand;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.IfMatchRouteMapCommand.IfMatchCommand;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.grid.HeaderRow;
import com.vaadin.flow.component.grid.Grid.Column;
import com.vaadin.flow.component.gridpro.GridPro;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.data.binder.Binder;

public class IfMatchCommandGrid extends VerticalLayout {

	private static final long serialVersionUID = 1L;
	private GridPro<IfMatchRouteMapCommand> grid;
	private Binder<IfMatchRouteMapCommand> binder;
	private List<IfMatchRouteMapCommand> items = new ArrayList<>();

	private static final String EDIT = "Edit";
	private static final String DELETE = "Delete";
	protected static final String DEFAULT_ACTION_KEY = "DEFAULT_ACTION_KEY";

	Button deleteButton;
	Button newButton;

	public IfMatchCommandGrid(String header, String title) {
		super();
		this.setWidthFull();

		grid = new GridPro<>(IfMatchRouteMapCommand.class);
		grid.setHeightByRows(true);
		newButton = new Button("", VaadinIcon.PLUS.create(), item -> {
			createRow();
		});

		newButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		binder = new Binder<>(IfMatchRouteMapCommand.class);
		items = new ArrayList<>();
		IfMatchRouteMapCommand instance = new IfMatchRouteMapCommand();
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

		Column<IfMatchRouteMapCommand> commandColumn = grid.addEditColumn(IfMatchRouteMapCommand::getIfMatchCommand)
				.text((item, newValue) -> {
					item.setIfMatchCommand(IfMatchCommand.valueFromString(newValue));
					binder.writeBeanIfValid(item); // Ensure binder validates changes
					grid.getDataProvider().refreshItem(item);
				}).setHeader("Command");

		HeaderRow headerRow = grid.prependHeaderRow();
		headerRow.getCell(commandColumn).setComponent(new H4(title));

		Column<IfMatchRouteMapCommand> parameterColumn = grid.addEditColumn(IfMatchRouteMapCommand::getParameter1)
				.text((item, newValue) -> {
					item.setParameter1(newValue);
					binder.writeBeanIfValid(item); // Ensure binder validates changes
					grid.getDataProvider().refreshItem(item);
				}).setHeader("Parameter1");

		HeaderRow headerRowP1 = grid.prependHeaderRow();
		headerRowP1.getCell(parameterColumn).setComponent(new H4(title));

		Column<IfMatchRouteMapCommand> parameterColumn_ = grid.addEditColumn(IfMatchRouteMapCommand::getParameter2)
				.text((item, newValue) -> {
					item.setParameter2(newValue);
					binder.writeBeanIfValid(item); // Ensure binder validates changes
					grid.getDataProvider().refreshItem(item);
				}).setHeader("Parameter2");

		HeaderRow headerRowP2 = grid.prependHeaderRow();
		headerRowP2.getCell(parameterColumn_).setComponent(new H4(title));

		Column<IfMatchRouteMapCommand> descriptionColumn = grid.addEditColumn(IfMatchRouteMapCommand::getDescription)
				.text((item, newValue) -> {
					item.setDescription(newValue);
					binder.writeBeanIfValid(item); // Ensure binder validates changes
					grid.getDataProvider().refreshItem(item);
				}).setHeader("Description");

		HeaderRow headerRowdesc = grid.prependHeaderRow();
		headerRowdesc.getCell(descriptionColumn).setComponent(new H4(title));
		add(grid);
	}

	private void createRow() {
		items.add(new IfMatchRouteMapCommand());
		grid.getDataProvider().refreshAll();
	}

	public List<IfMatchRouteMapCommand> getItems() {
		return items;
	}

	public void setItems(List<IfMatchRouteMapCommand> items) {
		this.items = items;
		grid.setItems(items);
	}

	private void delete(IfMatchRouteMapCommand pointCode) {
		items.remove(pointCode);
		grid.getDataProvider().refreshAll();
	}

	public void isGridEnabled(boolean enabled) {
		newButton.setEnabled(enabled);
		deleteButton.setEnabled(enabled);
	}
}