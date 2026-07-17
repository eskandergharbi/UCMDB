package com.nettom.ace.ucmdb.ui.views;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.model.network.logical.PointCode;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.vaadin.flow.component.UI;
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
import com.vaadin.flow.data.provider.ListDataProvider;
import com.vaadin.flow.data.provider.Query;

public class InvRanInterfacePointCodeComponent extends VerticalLayout {

	private static final long serialVersionUID = 1L;
	private GridPro<PointCode> grid;
	private Binder<PointCode> binder;
	private List<PointCode> items = new ArrayList<>();
	private static final String DELETE =  getTranslation("ucmdb.delete");
	private static final String DEFAULT_ACTION_KEY = "DEFAULT_ACTION_KEY";
	private Button deleteButton = new Button() ;
	private Button newButton;
	public InvRanInterfacePointCodeComponent(String header, String title,List<PointCode> items) {
		super();
		this.setWidthFull();
		this.items=items;
		grid = new GridPro<>(PointCode.class);

		// Apply fixed height to make it scrollable after 3 rows
		grid.setHeight("200px"); // Adjust this value based on row height
		grid.getElement().getStyle().set("overflow", "auto"); // Enable scrolling
		newButton = new Button("", VaadinIcon.PLUS.create(), item -> {
			createRow();
		});
		binder = new Binder<>(PointCode.class);
		grid.setDataProvider(new ListDataProvider<>(items));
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


		Column<PointCode> pointCodeColumn = grid.addEditColumn(PointCode::getDecValue)
				.text((item, newValue) -> {
					item.setDecValue(Integer.parseInt(newValue));
					binder.writeBeanIfValid(item); // Ensure binder validates changes
					grid.getDataProvider().refreshItem(item);
				}).setHeader("DEC");


		HeaderRow headerRow = grid.prependHeaderRow();
		headerRow.getCell(pointCodeColumn).setComponent(new H4(title));

		grid.addColumn(pointCode -> pointCode.getDecValue() != null
				? Integer.toHexString(pointCode.getDecValue()).toUpperCase()
						: "").setHeader("HEX");



		add(grid);
	}

	private void createRow() {
		items.add(new PointCode());
		grid.setDataProvider(new ListDataProvider<>(items));
	}

	public List<PointCode> getItems() {
		return items;
	}

	public void setItems(List<PointCode> items) {
		this.items = items;
		grid.setDataProvider(new ListDataProvider<>(items));;
	}

	private void delete(PointCode pointCode) {
		items.remove(pointCode);
		grid.getDataProvider().refreshAll();
	}
	public void isGridEnabled(boolean enabled) {
		newButton.setEnabled(enabled);
		deleteButton.setEnabled(enabled);
	}
	public List<PointCode> getGridItems() {
		return grid.getDataProvider()
				.fetch(new Query<>()).filter(pointCode -> pointCode.getDecValue()!=null)
				.collect(Collectors.toList());
	}
	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}


}
