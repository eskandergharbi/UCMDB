package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import com.mobinets.nep.client.app.HasLogger;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.service.NepStatusAttributeService;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.preferences.SettingsLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.DialogUtils;
import com.nettom.ace.ucmdb.ui.utils.GridUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Html;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.grid.HeaderRow;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.textfield.TextFieldVariant;
import com.vaadin.flow.data.provider.ListDataProvider;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.router.ParentLayout;
import com.vaadin.flow.router.RoutePrefix;

/**
 *
 * @author tarbass :)
 *
 */

@ParentLayout(SettingsLayout.class)
@RoutePrefix(value = AppRouteConstant.NEP_STATUS_ATTRIBUTE_CONFIG)
public class NepStatusAttributeConfigurationView extends VerticalLayout implements HasLogger {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4946974106942068867L;

	private Grid<PointElementType> elementTypeGrid;

	private Grid<PointElementType> unassignNepStatusGrid;
	private ListDataProvider<PointElementType> unassignNepStatusDataProvider;
	private Button unassignNepStatusButton;
	private Button unassignButton;
	private VerticalLayout unassignLayout;

	private NepStatusAttributeDetailsView nepStatusAttributeSubNetView;

	private boolean gridColumnsCreated = false;
	private NepStatusAttributeService service;

	public NepStatusAttributeConfigurationView(NepStatusAttributeService service) {
		super();
		this.service = service;
		// element type grid setup
		elementTypeGrid = new Grid<PointElementType>();
		// single row selection
		elementTypeGrid.setSelectionMode(Grid.SelectionMode.SINGLE);
		elementTypeGrid.addThemeVariants(GridVariant.LUMO_WRAP_CELL_CONTENT);
		elementTypeGrid.setMaxWidth("15vw");
		elementTypeGrid.addColumn(item -> item).setHeader("Status Elements").setSortable(true);
		elementTypeGrid.addItemClickListener((event) -> {
			setUpTheMainGrid(event.getItem());
		});

		unassignNepStatusButton = new Button("Unassign");
		unassignNepStatusButton.addClickListener(e -> openUnassignDialog());
		unassignNepStatusButton.addThemeVariants(ButtonVariant.LUMO_ERROR);

		// unassign section
		unassignNepStatusGrid = new Grid<PointElementType>();
		unassignNepStatusGrid.setAllRowsVisible(false);
		unassignNepStatusGrid.setSelectionMode(Grid.SelectionMode.MULTI);
		unassignNepStatusGrid.addThemeVariants(GridVariant.LUMO_WRAP_CELL_CONTENT);
		unassignNepStatusGrid.addColumn(item -> item).setHeader("Status Elements").setSortable(true);
		unassignNepStatusGrid.setSizeFull();
		// filtering
		HeaderRow headerRow = unassignNepStatusGrid.appendHeaderRow();
		headerRow.getCell(unassignNepStatusGrid.getColumns().get(0)).setComponent(createFilterHeader(filterText -> {
			String filter = filterText == null ? "" : filterText.trim().toLowerCase();
			unassignNepStatusDataProvider.setFilter(item -> {
				if (item == null) {
					return false;
				}
				return item.toString().toLowerCase().contains(filter);
			});
		}));

		unassignButton = new Button("Unassign");
		unassignButton.addThemeVariants(ButtonVariant.LUMO_ERROR);
		unassignButton.addClickListener(e -> openUnassignConfirmDialog());
		unassignButton.setMinHeight("10%");
		
		Div spacer = new Div();
		HorizontalLayout buttonLayout = new HorizontalLayout();
		buttonLayout.setWidthFull();
		buttonLayout.add(spacer, unassignButton);
		buttonLayout.setFlexGrow(1, spacer);
		buttonLayout.setFlexGrow(0, unassignButton);
		// layout to pass to dialog
		unassignLayout = new VerticalLayout();
		unassignLayout.add(unassignNepStatusGrid);
		unassignLayout.add(buttonLayout);
		unassignLayout.setSizeFull();
		unassignLayout.setPadding(false);
		unassignLayout.setSpacing(false);
		fillElementTypeGrid();
		setUpTheMainGrid(null);
	}

	public Component getElementTypeLayout() {
		VerticalLayout elementTypeLayout = new VerticalLayout();
		elementTypeLayout.setSizeFull();
		elementTypeLayout.getStyle().set("padding-top", "0.45em");
		elementTypeLayout.setMaxWidth("15vw");
		elementTypeLayout.setPadding(false);
		elementTypeLayout.add(elementTypeGrid);
		elementTypeLayout.setFlexGrow(1, elementTypeGrid);
		return elementTypeLayout;
	}

	private void fillElementTypeGrid() {
		List<PointElementType> pointElementTypelist = new ArrayList<PointElementType>();
		for (PointElementType elementType : PointElementType.getSortedElementType()) {
			if (!elementType.toString().endsWith("Type")) {
				pointElementTypelist.add(elementType);
			}
		}
		elementTypeGrid.setItems(pointElementTypelist);
		// setup listDataProvider for unassignNepStatusGrid because filtering
		unassignNepStatusDataProvider = new ListDataProvider<>(pointElementTypelist);
		unassignNepStatusGrid.setDataProvider(unassignNepStatusDataProvider);
	}

	private void setUpTheMainGrid(PointElementType type) {
		if (gridColumnsCreated)
			nepStatusAttributeSubNetView.setElementType(type);
		else {
			nepStatusAttributeSubNetView = new NepStatusAttributeDetailsView(type);
			nepStatusAttributeSubNetView.addToolbarButton(unassignNepStatusButton);
			removeAll();
			add(nepStatusAttributeSubNetView);
			gridColumnsCreated = true;
		}
	}

	// handle unassign nep status by a list of element types
	private void unassignNepStatus(List<PointElementType> elementTypes) {
		try {
			if (elementTypes == null || elementTypes.size() == 0)
				throw new UcmdbException("No selected items");

			Map<PointElementType, List<String>> result = service.unassignNepStatus(elementTypes,
					getSelectedVersionId());
			// if we have a result (warning), it means the deletion was not successful
			if (result != null && !result.isEmpty()) {
				StringBuilder message = new StringBuilder("");
				for (Map.Entry<PointElementType, List<String>> entry : result.entrySet()) {
					message.append(entry.getKey().name()).append(": ").append(entry.getValue()).append("<br>");
				}
				String fullMessage = "Nep Status elements have been unassigned successfully.<br>Due to being assigned to nodes, the following Nep Status Elements are forbidden to be deleted :<br>"
						+ message.toString();
				Html messageLabel = new Html("<div>" + fullMessage + "</div>");
				DialogUtils.showView(messageLabel, "Report");
			} else {
				NotificationManager.autoCloseableSuccessNotification(NepStatusAttributeDetailsView.DELETE_SUCCESS, 3000);
			}
			nepStatusAttributeSubNetView.getGrid().setDataProvider(nepStatusAttributeSubNetView.getDataProvider());
			unassignNepStatusGrid.asMultiSelect().clear();
		} catch (Exception e) {
			// log the error and display error notification
			getLogger().error("Error while deleting net status: ", e);
			NotificationManager.autoCloseableErrorNotification("Error:" + e.getMessage(), 3000, e);
		}
	}

	private Component createFilterHeader(Consumer<String> filterChangeConsumer) {
		TextField textField = new TextField();
		textField.setValueChangeMode(ValueChangeMode.EAGER);
		textField.setClearButtonVisible(true);
		textField.addThemeVariants(TextFieldVariant.LUMO_SMALL);
		textField.getStyle().set("max-width", "50%");
		textField.addValueChangeListener(e -> filterChangeConsumer.accept(e.getValue()));
		VerticalLayout layout = new VerticalLayout(textField);
		layout.getThemeList().clear();
		layout.getThemeList().add("spacing-xs");

		return layout;
	}

	public void openUnassignDialog() {
		DialogUtils.showView(unassignLayout, "Unassign Nep Status");
	}

	// dialog to confirm unassign/delete
	public void openUnassignConfirmDialog() {
		Dialog confirmDialog = DialogUtils.createConfirmDialog(GridUtils.DELETE_BTN, GridUtils.DELETE_CONFIRM_MESSAGE,
				(e) -> unassignNepStatus(new ArrayList<>(unassignNepStatusGrid.asMultiSelect().getSelectedItems())));
		confirmDialog.open();
	}

	public String getSelectedVersionId() {
		return UcmdbConstantUtils.getSelectedVersionId();
	}
}
