package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Pageable;

import com.mobinets.nep.vaadin.custom.ui.provider.FilterableQuerydslSelectDataProvider;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.QNepStatusAttribute;
import com.nettom.ace.ucmdb.domain.model.QNetStatus;
import com.nettom.ace.ucmdb.domain.model.QStatusAttributeSubNetStatusRelation;
import com.nettom.ace.ucmdb.domain.model.QSubNetStatus;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.dto.NepStatusAttributeSubNetDto;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.service.NepStatusAttributeService;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.utils.DialogUtils;
import com.nettom.ace.ucmdb.ui.utils.GridUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.Tuple;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class NepStatusAttributeDetailsView extends GenericView<NepStatusAttributeSubNetDto> {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5071025716071507829L;
	// ui elements
	private CommonEditForm<NepStatusAttributeSubNetDto> formLayout;
	private Dialog formDialog;
	private Checkbox hasDateCheckBox;
	private Checkbox defaultAutoImporterCheckBox;
	private Checkbox defaultManualCheckBox;
	private Checkbox isActiveCheckBox;
	private Checkbox isMandatoryCheckBox;
	private Checkbox isFinalCheckBox;

	private Button createButton;
	private Button saveButton;
	private Button cancelButton;
	private Button deleteButton;

	private ComboBox<NetStatus> netStatusNamesComboBox;
	private Grid<SubNetStatus> subNetStatusCheckGrid;

	private PointElementType nepStatusAttributeElementType;
	private NepStatusAttributeService nepStatusAttributeService;

	private static final String NO_ELEMENT = "No Element Type Was Selected";
	public NepStatusAttributeDetailsView(PointElementType nepStatusAttributeElementType) {
		super();
		this.nepStatusAttributeElementType = nepStatusAttributeElementType;
		this.nepStatusAttributeService = UcmdbServiceProvider.getInstance().getNepStatusAttributeService();
		setPadding(false);
		
		// the create button
		createButton = new Button("New");
		createButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		createButton.addClickListener(event -> openFormDialog(null));
		super.addToolbarButton(createButton);
		addFullScreenBtn();

		netStatusNamesComboBox = new ComboBox<NetStatus>("NEP Status");
		List<NetStatus> netStatuses = UcmdbServices.getInstance().getNetStatusService().findAnyMatching();
		netStatusNamesComboBox.setItems(netStatuses);
		netStatusNamesComboBox.setItemLabelGenerator(NetStatus::getName);
		netStatusNamesComboBox.getStyle().set("padding", "0");

		subNetStatusCheckGrid = new Grid<SubNetStatus>();
		subNetStatusCheckGrid.setAllRowsVisible(false);

		subNetStatusCheckGrid.setSelectionMode(Grid.SelectionMode.MULTI);
		subNetStatusCheckGrid.addColumn(SubNetStatus::getName).setHeader("Sub Net Name").setSortable(true)
				.setAutoWidth(true);
		List<SubNetStatus> subNetStatuses = UcmdbServices.getInstance().getSubNetStatusService().findAnyMatching();
		subNetStatusCheckGrid.setItems(subNetStatuses);
		subNetStatusCheckGrid.setHeight("250px");
		subNetStatusCheckGrid.setWidthFull();
		
		getGrid().getColumns().stream().skip(1).forEach(col -> col.setFlexGrow(1));
	}

	public void setElementType(PointElementType nepStatusAttributeElementType) {
		this.nepStatusAttributeElementType = nepStatusAttributeElementType;
		// pass the new data provider to the grid
		getGrid().setDataProvider(super.getDataProvider());
	}

	public FilterableQuerydslSelectDataProvider<NepStatusAttributeSubNetDto> getDataProvider() {
		return super.getDataProvider();
	}

	public PointElementType getElementType() {
		return nepStatusAttributeElementType;
	}

	@Override
	protected List<Expression<?>> getExpression() {
		QNetStatus netStatus = QNetStatus.netStatus;
		QNepStatusAttribute nepStatusAttribute = QNepStatusAttribute.nepStatusAttribute;
		return Arrays.asList(netStatus.name, nepStatusAttribute.hasDate, nepStatusAttribute.defaultAutoImporter,
				nepStatusAttribute.defaultManual, nepStatusAttribute.isActive, nepStatusAttribute.isMandatory);
	}

	@Override
	public long count(Predicate... filters) {
		if (nepStatusAttributeElementType == null) {
	        return 0L;
	    }
		
		QNetStatus netStatus = QNetStatus.netStatus;
		QNepStatusAttribute nepStatusAttribute = QNepStatusAttribute.nepStatusAttribute;
		QStatusAttributeSubNetStatusRelation statusAttributeSubNetStatusRelation = QStatusAttributeSubNetStatusRelation.statusAttributeSubNetStatusRelation;
		QSubNetStatus subNetStatus = QSubNetStatus.subNetStatus;

		BooleanExpression predicate = null;
		predicate = nepStatusAttribute.elementType.eq(nepStatusAttributeElementType);

		for (Predicate filter : filters) {
			predicate = predicate == null ? (BooleanExpression) filter : predicate.and(filter);
		}

		long count = UcmdbServiceProvider.getInstance().getNepStatusAttributeService().getJPAQueryFactory()
				.select(nepStatusAttribute.id.countDistinct()).from(nepStatusAttribute)
				.leftJoin(statusAttributeSubNetStatusRelation)
				.on(nepStatusAttribute.id.eq(statusAttributeSubNetStatusRelation.nepStatusAttributeId))
				.leftJoin(subNetStatus).on(statusAttributeSubNetStatusRelation.subNetStatusId.eq(subNetStatus.id))
				.leftJoin(netStatus).on(nepStatusAttribute.nepStatus.eq(netStatus.id)).where(predicate).fetchOne();

		return count;
	}

	@Override
	public List<NepStatusAttributeSubNetDto> fetch(List<Expression<?>> projection, Pageable pageable,
			Predicate... filters) {
		if (nepStatusAttributeElementType == null) {
	        return Collections.emptyList();
	    }
		QNetStatus netStatus = QNetStatus.netStatus;
		QNepStatusAttribute nepStatusAttribute = QNepStatusAttribute.nepStatusAttribute;
		QStatusAttributeSubNetStatusRelation StatusAttributeSubNetStatusRelation = QStatusAttributeSubNetStatusRelation.statusAttributeSubNetStatusRelation;
		QSubNetStatus subNetStatus = QSubNetStatus.subNetStatus;

		BooleanExpression predicate = null;
		if (nepStatusAttributeElementType != null) {
			predicate = nepStatusAttribute.elementType.eq(nepStatusAttributeElementType);
		}

		for (Predicate filter : filters) {
			predicate = predicate == null ? (BooleanExpression) filter : predicate.and(filter);
		}

		List<Tuple> tuples = UcmdbServiceProvider.getInstance().getNepStatusAttributeService().getJPAQueryFactory()
				.select(netStatus, nepStatusAttribute.hasDate, nepStatusAttribute.defaultAutoImporter,
						nepStatusAttribute.defaultManual, nepStatusAttribute.isActive, nepStatusAttribute.isMandatory,
						subNetStatus, nepStatusAttribute.id, nepStatusAttribute.elementType, nepStatusAttribute.isFinal)
				.from(nepStatusAttribute).leftJoin(StatusAttributeSubNetStatusRelation)
				.on(nepStatusAttribute.id.eq(StatusAttributeSubNetStatusRelation.nepStatusAttributeId))
				.leftJoin(subNetStatus).on(StatusAttributeSubNetStatusRelation.subNetStatusId.eq(subNetStatus.id))
				.leftJoin(netStatus).on(nepStatusAttribute.nepStatus.eq(netStatus.id)).where(predicate).fetch();

		Map<String, NepStatusAttributeSubNetDto> dtoMap = new LinkedHashMap<>();

		for (Tuple tuple : tuples) {
			NetStatus netStatusObj = tuple.get(netStatus);
			SubNetStatus subNetStatusObj = tuple.get(subNetStatus);
			Boolean hasDate = tuple.get(nepStatusAttribute.hasDate);
			Boolean defaultAutoImporter = tuple.get(nepStatusAttribute.defaultAutoImporter);
			Boolean defaultManual = tuple.get(nepStatusAttribute.defaultManual);
			Boolean isActive = tuple.get(nepStatusAttribute.isActive);
			Boolean isMandatory = tuple.get(nepStatusAttribute.isMandatory);
			String attrId = tuple.get(nepStatusAttribute.id);
			Boolean isFinal = tuple.get(nepStatusAttribute.isFinal);
			NepStatusAttributeSubNetDto dto = dtoMap.computeIfAbsent(attrId, id -> {
				return new NepStatusAttributeSubNetDto(id, netStatusObj, hasDate, defaultAutoImporter, defaultManual,
						isActive, isMandatory, isFinal, new HashSet<>(), nepStatusAttributeElementType);
			});

			dto.getSubNetStatuses().add(subNetStatusObj);
		}

		List<NepStatusAttributeSubNetDto> grouped = new ArrayList<>(dtoMap.values());
		int fromIndex = (int) pageable.getOffset();
		int toIndex = Math.min(fromIndex + pageable.getPageSize(), grouped.size());

		if (fromIndex >= grouped.size())
			return Collections.emptyList();

		return grouped.subList(fromIndex, toIndex);
	}

	@Override
	protected void setupGrid() {
		QNetStatus netStatus = QNetStatus.netStatus;
		QNepStatusAttribute nepStatusAttribute = QNepStatusAttribute.nepStatusAttribute;

		addActionsColumn(this::openFormDialog, this::delete);

		addColumn(NepStatusAttributeSubNetDto::getNepStatus, "name", "NEP Status", netStatus.name);
		addColumn(NepStatusAttributeSubNetDto::getHasDate, "hasDate", "Has Date", nepStatusAttribute.hasDate);
		addColumn(NepStatusAttributeSubNetDto::getDefaultAutoImporter, "defaultAutoImporter", "Default Auto Importer",
				nepStatusAttribute.defaultAutoImporter);
		addColumn(NepStatusAttributeSubNetDto::getDefaultManual, "defaultManual", "Default Manual",
				nepStatusAttribute.defaultManual);
		addColumn(NepStatusAttributeSubNetDto::getIsActive, "isActive", "Is Active", nepStatusAttribute.isActive);
		addColumn(NepStatusAttributeSubNetDto::getIsMandatory, "IsMandatory", "Is Mandatory",
				nepStatusAttribute.isMandatory);
		addColumn(NepStatusAttributeSubNetDto::getIsFinal, "IsFinal", "Is Final", null);

		super.setupGrid();
	}

	// handling editing/creating
	private void openFormDialog(NepStatusAttributeSubNetDto item) {
		if(nepStatusAttributeElementType == null) {
			getLogger().warn(NO_ELEMENT);
			NotificationManager.autoCloseableErrorNotification("Error: " + NO_ELEMENT, 3000);
			return;
		}
		formDialog = new Dialog();
		formDialog.setCloseOnEsc(true);
		formDialog.setCloseOnOutsideClick(false);

		// Initialize checkboxes with captions
		hasDateCheckBox = new Checkbox("Has Date");
		defaultAutoImporterCheckBox = new Checkbox("Default Auto Importer");
		defaultManualCheckBox = new Checkbox("Default Manual");
		isActiveCheckBox = new Checkbox("Is Active");
		isMandatoryCheckBox = new Checkbox("Is Mandatory");
		isFinalCheckBox = new Checkbox("Is Final");

		netStatusNamesComboBox.setValue(null);
		subNetStatusCheckGrid.deselectAll();

		// title
		String dialogTitle = item == null ? "Create Nep Status Attribute for: " + nepStatusAttributeElementType
				: "Edit Nep Status Attribute of: " + nepStatusAttributeElementType;
		H3 title = new H3(dialogTitle);
		title.getStyle().set("margin-top", "0.5em");

		// form and binders
		formLayout = new CommonEditForm<NepStatusAttributeSubNetDto>();

		formLayout.getBinder().forField(netStatusNamesComboBox).asRequired("Net Status Required")
				.bind(NepStatusAttributeSubNetDto::getNepStatus, NepStatusAttributeSubNetDto::setNepStatus);
		formLayout.getBinder().forField(hasDateCheckBox).bind(NepStatusAttributeSubNetDto::getHasDate,
				NepStatusAttributeSubNetDto::setHasDate);
		formLayout.getBinder().forField(defaultAutoImporterCheckBox).bind(
				NepStatusAttributeSubNetDto::getDefaultAutoImporter,
				NepStatusAttributeSubNetDto::setDefaultAutoImporter);
		formLayout.getBinder().forField(defaultManualCheckBox).bind(NepStatusAttributeSubNetDto::getDefaultManual,
				NepStatusAttributeSubNetDto::setDefaultManual);
		formLayout.getBinder().forField(isActiveCheckBox).bind(NepStatusAttributeSubNetDto::getIsActive,
				NepStatusAttributeSubNetDto::setIsActive);
		formLayout.getBinder().forField(isMandatoryCheckBox).bind(NepStatusAttributeSubNetDto::getIsMandatory,
				NepStatusAttributeSubNetDto::setIsMandatory);
		formLayout.getBinder().forField(isFinalCheckBox).bind(NepStatusAttributeSubNetDto::getIsFinal,
				NepStatusAttributeSubNetDto::setIsFinal);
		formLayout.getBinder().forField(subNetStatusCheckGrid.asMultiSelect())
				.bind(NepStatusAttributeSubNetDto::getSubNetStatuses, NepStatusAttributeSubNetDto::setSubNetStatuses);

		// fill fields if we are editing
		if (item != null) {
			netStatusNamesComboBox.setValue(item.getNepStatus());
			hasDateCheckBox.setValue(item.getHasDate());
			defaultAutoImporterCheckBox.setValue(item.getDefaultAutoImporter());
			defaultManualCheckBox.setValue(item.getDefaultManual());
			isActiveCheckBox.setValue(item.getIsActive());
			isMandatoryCheckBox.setValue(item.getIsMandatory());
			isFinalCheckBox.setValue(item.getIsFinal());
			if (!item.getSubNetStatuses().contains(null))
				subNetStatusCheckGrid.asMultiSelect().select(item.getSubNetStatuses());
		}

		// layout for the buttons
		HorizontalLayout buttonLayout = new HorizontalLayout();
		buttonLayout.setWidthFull();
		// Creating buttons
		saveButton = new Button((item != null) ? "Save" : "Create");
		cancelButton = new Button("Cancel");
		// handle cancel and save
		cancelButton.addClickListener(e -> {
			formLayout.getBinder().readBean(null);
			subNetStatusCheckGrid.deselectAll();
			netStatusNamesComboBox.setValue(null);
			formDialog.close();
		});
		saveButton.addClickListener(e -> saveNepStatusAttribute(item));
		// creating delete button and handling delete if we are editing
		if (item != null) {
			deleteButton = new Button("Delete");
			deleteButton.addThemeVariants(ButtonVariant.LUMO_ERROR);
			deleteButton.addClickListener(e -> {
				openDeleteConfirmDialog(item);
			});
			buttonLayout.add(deleteButton);
		}

		// expanding spacer (pushes cancel/save to the right)
		Div spacer = new Div();
		buttonLayout.add(spacer);
		buttonLayout.setFlexGrow(1, spacer);

		// Add cancel and save to the right
		buttonLayout.add(cancelButton, saveButton);

		// Layout arrangement
		FormLayout fieldsLayout = new FormLayout();
		fieldsLayout.setResponsiveSteps(new FormLayout.ResponsiveStep("0", 1),
				new FormLayout.ResponsiveStep("600px", 2));

		fieldsLayout.add(netStatusNamesComboBox, hasDateCheckBox, defaultAutoImporterCheckBox, defaultManualCheckBox,
				isActiveCheckBox, isMandatoryCheckBox, isFinalCheckBox);

		// Side-by-side layout
		HorizontalLayout sideBySideLayout = new HorizontalLayout(fieldsLayout, subNetStatusCheckGrid);
		sideBySideLayout.setWidthFull();
		sideBySideLayout.setSpacing(true);
		sideBySideLayout.setFlexGrow(2, fieldsLayout); // Give more space to form
		sideBySideLayout.setFlexGrow(1, subNetStatusCheckGrid); // Less space to grid

		VerticalLayout dialogContent = new VerticalLayout(title, sideBySideLayout, buttonLayout);
		dialogContent.getStyle().set("padding", "0");
		dialogContent.setSpacing(true);
		dialogContent.setWidth("600px");

		formDialog.add(dialogContent);
		formDialog.open();
	}

	// handling save
	private void saveNepStatusAttribute(NepStatusAttributeSubNetDto item) {
		try {
			if (item != null) {
				NepStatusAttributeSubNetDto copyItem = item.copy();
				formLayout.getBinder().writeBean(copyItem);
				nepStatusAttributeService.saveNepStatusAttributeByDTO(copyItem);
			} else {
				NepStatusAttributeSubNetDto newItem = new NepStatusAttributeSubNetDto();
				newItem.setSelectedType(nepStatusAttributeElementType);
				formLayout.getBinder().writeBean(newItem);
				nepStatusAttributeService.saveNepStatusAttributeByDTO(newItem);
			}
			NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully", 3000);
			formDialog.close();
			// pass the new data provider to the grid
			getGrid().setDataProvider(super.getDataProvider());
			formLayout.getBinder().readBean(null);
		} catch (Exception e) {
			// log the error and display error notification
			getLogger().error("Error while deleting net status: ", e);
			NotificationManager.autoCloseableErrorNotification("Error:" + e.getMessage(), 3000, e);
		}
	}

	// handle delete one item
	private void delete(NepStatusAttributeSubNetDto item) {
		try {
			// wrapping the nepStatusAttribute in a list to be sent
			List<String> nepStatusAttribute = new ArrayList<String>();
			nepStatusAttribute.add(item.getNepStatusAttributeId());
			List<String> result = nepStatusAttributeService.deleteNepStatusAttributes(nepStatusAttribute,
					getSelectedVersionId());
			
			// if we have a result (warning), it means the deletion was not successful
			if (result != null && !result.isEmpty()) {
				String stringResult = result.get(0);
				NotificationManager.autoClosebleWarningNotification("Following NEP Status cannot be deleted because it is assigned to some objects: " + stringResult, 3000);
			} else {
				NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			}
			getGrid().setDataProvider(super.getDataProvider());
		} catch (Exception e) {
			// log the error and display error notification
			getLogger().error("Error while deleting net status: ", e);
			NotificationManager.autoCloseableErrorNotification("Error:" + e.getMessage(), 3000, e);
		}
	}

	// dialog to confirm delete
	public void openDeleteConfirmDialog(NepStatusAttributeSubNetDto item) {
		Dialog confirmDialog = DialogUtils.createConfirmDialog(GridUtils.DELETE_BTN, GridUtils.DELETE_CONFIRM_MESSAGE,
				(e) -> delete(item));
		confirmDialog.open();
	}

	@Override
	protected Button addToolbarButton(Button button) {
		return super.addToolbarButton(button);
	}
}
