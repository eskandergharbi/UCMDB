package com.nettom.ace.ucmdb.ui.utils;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.rt.RtExport;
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

public class RtExportGrid extends VerticalLayout {

	private static final long serialVersionUID = 1L;
	private GridPro<RtExport> grid;
	private Binder<RtExport> binder;
	private List<RtExport> items = new ArrayList<>();

	private static final String EDIT = "Edit";
	private static final String DELETE = "Delete";
	protected static final String DEFAULT_ACTION_KEY = "DEFAULT_ACTION_KEY";

	Button deleteButton;
	Button newButton;

	public RtExportGrid(String header, String title, String rtString) {
		super();
		this.setWidthFull();

		grid = new GridPro<>(RtExport.class);
		grid.setHeightByRows(true);

		newButton = new Button("", VaadinIcon.PLUS.create(), item -> {
			createRow();
		});

		newButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		
		binder = new Binder<>(RtExport.class);
		items = new ArrayList<>();

		RtExport instance = new RtExport();

		if (rtString == null)
			items.add(instance);
		
		if (rtString != null && !"".equals(rtString)) {
			String[] parts = rtString.split("\\|");

			// Print the parts to see the results
			for (String part : parts) {
				
				RtExport rtEntity = new RtExport();
				
			    String miniParts[] = part.split(":");
			    rtEntity.setFirstRt(Integer.parseInt(miniParts[0].trim()));
			    rtEntity.setSecondRt(Integer.parseInt(miniParts[1].trim()));
			    
			    items.add(rtEntity);
			}
		}

		grid.setItems(items);
		grid.removeAllColumns();
		grid.addComponentColumn(item -> {
			HorizontalLayout actionLayout = new HorizontalLayout();
			Icon deleteIcon = VaadinIcon.TRASH.create();
			deleteButton = new Button(deleteIcon);
			deleteButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE, ButtonVariant.LUMO_ERROR);
			deleteButton.getElement().setAttribute("title", DELETE);
			deleteButton.addClickListener(e -> {
				delete(item);
			});
			actionLayout.add(deleteButton);
			return actionLayout;
		}).setKey(DEFAULT_ACTION_KEY).setWidth("50px").setHeader(newButton).setFlexGrow(0);

		Column<RtExport> rtExportColumn = grid.addEditColumn(RtExport::getFirstRt).text((item, newValue) -> {
			try {
				item.setFirstRt(Integer.parseInt(newValue));
				binder.writeBeanIfValid(item); // Ensure binder validates changes
				grid.getDataProvider().refreshItem(item);
			} catch (NumberFormatException e) {
				item.setFirstRt(0);
				NotificationManager.autoCloseableErrorNotification("Invalid input: Please enter a valid number", 3000);
			}
		}).setHeader("RT Export");

		HeaderRow headerRow = grid.prependHeaderRow();
		headerRow.getCell(rtExportColumn).setComponent(new H4(title));

		Column<RtExport> rtToExportColumn = grid.addEditColumn(RtExport::getSecondRt).text((item, newValue) -> {
			try {
				item.setSecondRt(Integer.parseInt(newValue));
				binder.writeBeanIfValid(item); // Ensure binder validates changes
				grid.getDataProvider().refreshItem(item);
			} catch (NumberFormatException e) {
				item.setFirstRt(0);
				NotificationManager.autoCloseableErrorNotification("Invalid input: Please enter a valid number", 3000);
			}
		}).setHeader("RT To Export");

//		grid.addColumn(pointCode -> pointCode.getDecValue() != null
//				? Integer.toHexString(pointCode.getDecValue()).toUpperCase()
//						: "").setHeader("HEX");

		add(grid);
	}

	private void createRow() {
		items.add(new RtExport());
		grid.getDataProvider().refreshAll();
	}

	public List<RtExport> getItems() {
		return items;
	}

	public void setItems(List<RtExport> items) {
		this.items = items;
		grid.setItems(items);
	}

	private void delete(RtExport pointCode) {
		items.remove(pointCode);
		grid.getDataProvider().refreshAll();
	}

	public void isGridEnabled(boolean enabled) {
		newButton.setEnabled(enabled);
		deleteButton.setEnabled(enabled);
	}
}

