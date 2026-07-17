package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.NepStatusAttribute;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.QNetStatus;
import com.nettom.ace.ucmdb.domain.model.network.EquipementColorPreferences;
import com.nettom.ace.ucmdb.domain.service.NetStatusService;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.preferences.SettingsLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.DialogUtils;
import com.nettom.ace.ucmdb.ui.utils.GridUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.ParentLayout;
import com.vaadin.flow.router.RoutePrefix;

/**
 *
 * @author tarbass :)
 *
 */

@ParentLayout(SettingsLayout.class)
@RoutePrefix(value = AppRouteConstant.STATUS_CONFIG)
public class NetStatusConfigurationView extends GenericEntityCrudView<NetStatus, String> {
	private static final long serialVersionUID = 5700018888822827840L;

	private static final String NET_STATUS_NAME = "Name";
	private static final String NET_STATUS_DESCRIPTION = "Description";
	private static final String CREATE_NET_STATUS = "New Net Status";
	private NetStatusService service;

	private CommonEditForm<NetStatus> formLayout;
	private Dialog formDialog;
	private TextField nameField;
	private TextField descriptionField;
	private Button createButton;
	private Button saveButton;
	private Button cancelButton;
	private Button deleteButton;

	Grid<String> elementTypeGrid;
	VerticalLayout listLayout;

	// map for caching the list of elements according to the netStatusId
	HashMap<String, List<String>> elementTypeMap;

	public NetStatusConfigurationView(NetStatusService service) {
		super(QNetStatus.netStatus, service);
		this.service = service;

		elementTypeMap = new HashMap<String, List<String>>();
		elementTypeGrid = new Grid<String>();
		elementTypeGrid.addColumn(item -> item).setSortable(true);
		setElementTypeGridHeader(null);
		// single row selection
		elementTypeGrid.setSelectionMode(Grid.SelectionMode.SINGLE);
		elementTypeGrid.addThemeVariants(GridVariant.LUMO_WRAP_CELL_CONTENT);
		elementTypeGrid.setSizeFull();

		listLayout = new VerticalLayout();
		listLayout.setSizeFull();
		listLayout.setPadding(false);
		listLayout.add(elementTypeGrid);
		listLayout.setFlexGrow(1, elementTypeGrid);
	}

	@Override
	protected void setupGrid() {
		// the create button
		createButton = new Button(CREATE_NET_STATUS);
		createButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		createButton.addClickListener(event -> openFormDialog(null));
		addToolbarButton(createButton);

		addActionsColumn(this::openFormDialog, this::delete);

		// setting up the grid
		super.setupGrid();
		// basically here we are adding a column to the grid
		// it takes a value provider (a function that return some kind of value)
		// the name of the property field of that entity (From class), the column name (in the grid)
		// and finally a path for the filtering thingie
		addColumn(NetStatus::getName, "name", "Name", QNetStatus.netStatus.name);
		addColumn(NetStatus::getDescription, "description", "Description", QNetStatus.netStatus.description);
		getGrid().addItemClickListener(event -> {
			updateElementTypeGrid(event.getItem());
		});

		getGrid().getColumns().stream().skip(1).forEach(col -> col.setFlexGrow(1));
	}

	// function to handle opening the form dialog
	private void openFormDialog(NetStatus item) {
		// creating the dialog
		formDialog = new Dialog();
		formDialog.setCloseOnEsc(true);
		formDialog.setCloseOnOutsideClick(false);
		formDialog.setHeight("80vh");
		// Create form title
		String dialogTitle = item == null ? "Create Net Status" : "Edit: " + item.getName();
		H3 title = new H3(dialogTitle);

		// Create form component
		formLayout = new CommonEditForm<NetStatus>();
		nameField = new TextField(NET_STATUS_NAME);
		nameField.setRequired(true);
		nameField.setRequiredIndicatorVisible(true);
		nameField.setClearButtonVisible(true);
		nameField.setMinLength(1);
		nameField.setMaxLength(100);

		descriptionField = new TextField(NET_STATUS_DESCRIPTION);

		// configure bindings
		formLayout.getBinder().forField(nameField).bind(NetStatus::getName, NetStatus::setName);
		formLayout.getBinder().forField(descriptionField).bind(NetStatus::getDescription, NetStatus::setDescription);

		formLayout.add(nameField, descriptionField);
		// filling fields if we are editing an item
		if (item != null) {
			if (item.getName() != null)
				nameField.setValue(item.getName());
			if (item.getDescription() != null)
				descriptionField.setValue(item.getDescription());
		}

		HorizontalLayout buttonLayout = new HorizontalLayout();
		buttonLayout.setWidthFull();
		// Create buttons
		saveButton = new Button((item != null) ? SAVE_BTN : CREATE_NET_STATUS);
		cancelButton = new Button(CANCEL_BTN);
		// creating delete button and handling delete
		if (item != null) {
			deleteButton = new Button(DELETE_BTN);
			deleteButton.addThemeVariants(ButtonVariant.LUMO_ERROR);
			deleteButton.addClickListener(e -> openDeleteConfirmDialog(item));
			buttonLayout.add(deleteButton);
		}

		// handle save
		saveButton.addClickListener(e -> saveNetStatus(item));
		// handle cancel
		cancelButton.addClickListener(e -> formDialog.close());

		// expanding spacer (pushes cancel/save to the right)
		Div spacer = new Div();
		buttonLayout.add(spacer);
		buttonLayout.setFlexGrow(1, spacer);

		// Add cancel and save to the right
		buttonLayout.add(cancelButton, saveButton);

		VerticalLayout dialogContent = new VerticalLayout(title, formLayout, listLayout, buttonLayout);
		dialogContent.setSizeFull();
		formDialog.add(dialogContent);
		formDialog.open();
		updateElementTypeGrid(item);
	}

	// dialog to confirm deletion
	public void openDeleteConfirmDialog(NetStatus item) {
		Dialog confirmDialog = DialogUtils.createConfirmDialog(GridUtils.DELETE_BTN, GridUtils.DELETE_CONFIRM_MESSAGE,
				(e) -> delete(item));
		confirmDialog.open();
	}

	// handling deleting the net status
	private void delete(NetStatus element) {
		try {
			updateElementTypeGrid(element);
			// deleting the net status and display a notification
			service.deleteNetStatus(element);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			// refresh the data displayed
			formDialog.close();
			getDataProvider().refreshAll();
			updateElementTypeGrid(null);
		} catch (Exception e) {
			// log the error and display error notification
			getLogger().error("Error while deleting net status: ", e);
			NotificationManager.autoCloseableErrorNotification("Error:" + e.getMessage(), 3000, e);
		}
	}

	// handling saving the Net Status
	private void saveNetStatus(NetStatus item) {
		try {
			if (item != null) {
				// check if we can write
				if (formLayout.getBinder().writeBeanIfValid(item)) {
					// saving an existing net status
					service.saveNetStatus(item);
				}
			} else {
				NetStatus newNetStatus = new NetStatus();
				newNetStatus.setName(nameField.getValue());
				newNetStatus.setDescription(descriptionField.getValue());
				// saving a new net status
				service.saveNetStatus(newNetStatus);
			}
			NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully", 3000);
			formDialog.close();
			// Refresh the grid
			getDataProvider().refreshAll();
			updateElementTypeGrid(item);
		} catch (Exception e) {
			// log the error and display error notification
			getLogger().error(e.toString());
			NotificationManager.autoCloseableErrorNotification("Error:" + e.getMessage(), 3000, e);
		}
	}

	// function to update the grid when selecting a net status row
	public void updateElementTypeGrid(NetStatus item) {
		if (item == null) {
			setElementTypeGridHeader(null);
			elementTypeGrid.setItems(new ArrayList<String>());
			return;
		}

		// check in the cashed one
		List<String> netStatusAttrList = elementTypeMap.get(item.getId());

		if (netStatusAttrList == null) {
			// we get the nepStatusAttributes of that net status
			netStatusAttrList = new ArrayList<String>();
			for (NepStatusAttribute attribute : UcmdbServiceProvider.getInstance().getNepStatusAttributeService()
					.findByNepStatus(item.getId())) {
				netStatusAttrList.add(attribute.getElementType().toString());
			}
			// we get the equipement color preferences of that net status
			for (EquipementColorPreferences equipementColorPref : UcmdbServiceProvider.getInstance()
					.getEquipementColorPreferencesService().findEquipementColorPreferencesByNepStatus(item)) {
				String label = equipementColorPref.getTemplateType().toString();
				if (equipementColorPref.getManufacturerName() != null)
					label += " / " + equipementColorPref.getManufacturerName();
				else if (equipementColorPref.getEquipmentModel() != null)
					label += " / " + equipementColorPref.getEquipmentModel().toString();
				else if (equipementColorPref.getNodeType() != null)
					label += " / " + equipementColorPref.getNodeType();
				netStatusAttrList.add(label);
			}
			// update the map
			elementTypeMap.put(item.getId(), netStatusAttrList);
		}
		setElementTypeGridHeader(item);
		elementTypeGrid.setItems(elementTypeMap.get(item.getId()));
	}

	// set element type grid header
	private void setElementTypeGridHeader(NetStatus item) {
		Span header = new Span();
		Text text1 = null;
		if (item != null) {
			text1 = new Text("Assigned Element Types (" + elementTypeMap.get(item.getId()).size() + ") for ");
			Span boldName = new Span(item.getName());
			boldName.getStyle().set("font-weight", "bold");
			header.add(text1, boldName);
		} else {
			text1 = new Text("Assigned Element Types");
			header.add(text1);
		}

		header.getStyle().set("white-space", "normal") // Allow wrapping
				.set("overflow", "visible").set("text-overflow", "clip"); // Prevent ellipsis
		elementTypeGrid.getColumns().get(0).setHeader(header);
	}
}
