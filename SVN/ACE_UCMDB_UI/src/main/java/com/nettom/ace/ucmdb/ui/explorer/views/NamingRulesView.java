package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import com.mobinets.nep.vaadin.custom.ui.export.CSVFileBuilder;
import com.mobinets.nep.vaadin.custom.ui.export.ExportUtils;
import com.mobinets.nep.vaadin.custom.ui.filters.input.FilterInput;
import com.mobinets.nep.vaadin.custom.ui.filters.operation.predicate.BooleanFilters;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.NamingRuleCounterSize;
import com.nettom.ace.ucmdb.domain.model.NamingRules;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.NodeType;
import com.nettom.ace.ucmdb.domain.model.dto.NamingRulesDto;
import com.nettom.ace.ucmdb.domain.model.network.enums.NamingRuleCounterOrder;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveCatalog;
import com.nettom.ace.ucmdb.domain.model.preferences.NepGeneralPreferences;
import com.nettom.ace.ucmdb.domain.model.preferences.NepGeneralPreferences.PreferencesType;
import com.nettom.ace.ucmdb.domain.service.NamingRulesService;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.csvimport.containers.ImportCsvContainer;
import com.nettom.ace.ucmdb.ui.csvimport.containers.NamingRulesCsvImportContainer;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.accordion.Accordion;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.grid.HeaderRow;
import com.vaadin.flow.component.gridpro.GridPro;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.radiobutton.RadioButtonGroup;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
import com.vaadin.flow.data.provider.ListDataProvider;
import com.vaadin.flow.data.provider.Query;
import com.vaadin.flow.function.SerializablePredicate;
import com.vaadin.flow.function.ValueProvider;
import com.vaadin.flow.server.StreamResource;

public class NamingRulesView extends VerticalLayout {

	private static final long serialVersionUID = 5700018888822827841L;

	private static final String NAMING_RULES = getTranslation("ucmdb.page.naming.rules");
	private static final String GENERATION_RULES = getTranslation("ucmdb.page.generation.rules");
	private static final String NAMING_RULES_DEFINITION = getTranslation("ucmdb.page.define.naming.rules");
	private static final String COUNTER_SIZE = getTranslation("ucmdb.page.counter.size");
//	private static final String NEW_TITLE = getTranslation("ucmdb.view.edit.passive-category.new");

	GridPro<NamingRulesDto> namingRuleGrid = new GridPro<>();
	GridPro<NamingRuleCounterSize> counterGrid = new GridPro<>();
	Component exportCsvAnchor;
	NamingRulesService service;
	
	List<NamingRulesDto> updatedRuleList = new ArrayList<>();
	List<NamingRuleCounterSize> updatedCounterList = new ArrayList<>();

	private NepGeneralPreferences nepGeneralPreferences;

	Map<String, NamingRules> mappingNamingRules = new HashMap<String, NamingRules>();
	List<NamingRulesDto> namingRules = new ArrayList<NamingRulesDto>();
	BooleanFilters<NamingRulesDto> gridRuleFilters = new BooleanFilters<NamingRulesDto>();
	ListDataProvider<NamingRulesDto> dataProviderRule;
	ConfigurableFilterDataProvider<NamingRulesDto, Void, SerializablePredicate<NamingRulesDto>> dataProviderRuleFilter;

	List<NamingRuleCounterSize> counters = new ArrayList<NamingRuleCounterSize>();
	BooleanFilters<NamingRuleCounterSize> gridCountFilters = new BooleanFilters<NamingRuleCounterSize>();
	ListDataProvider<NamingRuleCounterSize> dataProviderCounter;
	ConfigurableFilterDataProvider<NamingRuleCounterSize, Void, SerializablePredicate<NamingRuleCounterSize>> dataProviderCounterFilter;

	Binder<NamingRulesDto> binder;

	RadioButtonGroup<NamingRuleCounterOrder> group;

	public NamingRulesView(NamingRulesService service) {
		super();
		this.service = service;

		binder = new Binder<>();

		group = new RadioButtonGroup<NamingRuleCounterOrder>();

		this.getStyle().set("flex-wrap", "wrap");
		this.setJustifyContentMode(JustifyContentMode.END);

//		super(QNamingRules.namingRules, service);
//		dataProvider.setFilter(QNepGeneralPreferences.nepGeneralPreferences.preferencesType.eq(PreferencesType.NAMING_RULE_COUNTER_ORDER));

		nepGeneralPreferences = UcmdbServiceProvider.getInstance().getNepGeneralPreferencesService()
				.findByPreferencesType(PreferencesType.NAMING_RULE_COUNTER_ORDER);
		namingRuleGrid.setWidthFull();
		namingRuleGrid.addThemeVariants(GridVariant.LUMO_ROW_STRIPES);

		setGridItems(service);

		// Export is not working
//		Button export = new Button("Export to CSV", e -> exportGridData(namingRuleGrid, "grid_export.csv"));

		Button save = new Button("Save");
		save.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		save.addClickListener(listener -> {
			if (nepGeneralPreferences != null && group.getDataProvider().fetch(new Query<>()).findFirst() != null
					&& group.getDataProvider().fetch(new Query<>()).skip(1).findFirst() != null) {
				
				NamingRuleCounterOrder namingRuleCounterOrder = group.getValue();
				
				if (namingRuleCounterOrder != null) {
					nepGeneralPreferences.setPreferencesValue(namingRuleCounterOrder.name());
					List<NepGeneralPreferences> nepGeneralPreferencess = new ArrayList<NepGeneralPreferences>();
					nepGeneralPreferencess.add(nepGeneralPreferences);
					try {
						UcmdbServiceProvider.getInstance().getNepGeneralPreferencesService()
								.saveNepGeneralPreferences(nepGeneralPreferencess);
					} catch (UcmdbException e1) {
						e1.printStackTrace();
					}
				}
			}
		});

		exportCsvAnchor = ExportUtils.buildExportToCsv("Export to CSV",
				new StreamResource(NAMING_RULES+".csv", new CSVFileBuilder<NamingRulesDto>(() -> namingRuleGrid)::build));
		
		HorizontalLayout layout = new HorizontalLayout(exportCsvAnchor, addImportCsvButton(NamingRulesCsvImportContainer.class),
				save);
		layout.getStyle().set("margin-inline-start", "auto");
		layout.getStyle().set("margin-top", "0px");
		layout.getStyle().set("padding-top", "0px");
		layout.getStyle().set("border-top", "0px");

		Div namingRulesDiv = new Div();
		namingRulesDiv.getElement().setProperty("innerHTML", NAMING_RULES_DEFINITION);

		Accordion namingRulesAccordion = new Accordion();
		namingRulesAccordion.getStyle().set("margin-top", "0px");
		namingRulesAccordion.add(NAMING_RULES, namingRulesDiv);
		namingRulesAccordion.close();

		if (nepGeneralPreferences != null)
			group.setItems(NamingRuleCounterOrder.GENERATE_FROM_FIRST, NamingRuleCounterOrder.GENERATE_FROM_LAST);

		NamingRuleCounterOrder namingRuleCounterOrder = getNamingRuleFromPref();

		if (namingRuleCounterOrder != null) {
			if (NamingRuleCounterOrder.GENERATE_FROM_FIRST.equals(namingRuleCounterOrder))
				group.setValue(NamingRuleCounterOrder.GENERATE_FROM_FIRST);
			if (NamingRuleCounterOrder.GENERATE_FROM_LAST.equals(namingRuleCounterOrder))
				group.setValue(NamingRuleCounterOrder.GENERATE_FROM_LAST);
		}

		Accordion generationRuleAccordion = new Accordion();
		generationRuleAccordion.getStyle().set("margin-top", "0px");
		generationRuleAccordion.add(GENERATION_RULES, group);
		generationRuleAccordion.close();

		Button manageCounterButton = new Button("Manage counter size", e -> {
			counterGrid.removeAllColumns();
//			counterGrid.setHeightByRows(true);
			counterGrid.addThemeVariants(GridVariant.LUMO_ROW_STRIPES);
			setGridCountersItem();
			fillManageDialog();
		});

		this.add(layout);
		this.add(namingRulesAccordion);
		this.add(namingRuleGrid);
		this.add(generationRuleAccordion);
		this.add(manageCounterButton);

		fillGrid();
	}

	public void fillManageDialog() {
		Dialog dialog = new Dialog();

		closeDialog(dialog);

		dialog.setWidth("40%");
		dialog.setHeight("75%");
		dialog.setResizable(true);
		dialog.setDraggable(true);
//		dialog.setCloseOnOutsideClick(false);
//		dialog.setCloseOnEsc(false);

		Button apply = new Button("Save", e -> {
			for (NamingRuleCounterSize nrcs : updatedCounterList)
				UcmdbServiceProvider.getInstance().getNamingRuleCounterSizeService().save(nrcs);
			dialog.close();
		});
		apply.addThemeVariants(ButtonVariant.LUMO_SUCCESS);

		Button cancel = new Button("Cancel", e -> dialog.close());

		HorizontalLayout buttonLayout = new HorizontalLayout(cancel, apply);
		buttonLayout.getStyle().set("flex-wrap", "wrap");
		buttonLayout.setJustifyContentMode(JustifyContentMode.END);

		counterGrid.setHeight("80%");

		dialog.add(new H2(COUNTER_SIZE), counterGrid, buttonLayout);

		fillCounterGrid();

		dialog.open();
	}

	private void setGridItems(NamingRulesService service) {
		for (NamingRules namingRule : service.findAnyMatching())
			mappingNamingRules.put(namingRule.getKey(), namingRule);

		List<PassiveCatalog> passiveCatalogs = new ArrayList<>();
		passiveCatalogs.addAll(UcmdbServiceProvider.getInstance().getPassiveCatalogService().findAnyMatching());

		Map<PossibleNodeType, Collection<NodeType>> equipementModels = UcmdbServiceProvider.getInstance()
				.getVersionService().getAllNodeTypes();

		namingRules.addAll(
				createTableRow(mappingNamingRules, PossibleNodeType.Site.toString(), null, PossibleNodeType.Site));

		for (PossibleNodeType nodeType : equipementModels.keySet())
			for (NodeType iNodeType : equipementModels.get(nodeType)) {
				namingRules.addAll(createTableRow(mappingNamingRules, iNodeType.getName(),
						iNodeType.getManufacturerName(), nodeType));

				if (PossibleNodeType.BTS.equals(nodeType)) {
					namingRules.addAll(createTableRow(mappingNamingRules, iNodeType.getName(),
							iNodeType.getManufacturerName(), PossibleNodeType.GSM_CELL));
					namingRules.addAll(createTableRow(mappingNamingRules, iNodeType.getName(),
							iNodeType.getManufacturerName(), PossibleNodeType.TRX));
				}

				if (PossibleNodeType.NodeB.equals(nodeType)) {
					namingRules.addAll(createTableRow(mappingNamingRules, iNodeType.getName(),
							iNodeType.getManufacturerName(), PossibleNodeType.ThreeGCell));
					namingRules.addAll(createTableRow(mappingNamingRules, iNodeType.getName(),
							iNodeType.getManufacturerName(), PossibleNodeType.ThreeGCarrier));
				}

				if (PossibleNodeType.eNodeB.equals(nodeType))
					namingRules.addAll(createTableRow(mappingNamingRules, iNodeType.getName(),
							iNodeType.getManufacturerName(), PossibleNodeType.LTE_CELL));
			}

		if (passiveCatalogs != null)
			for (PassiveCatalog nodeType : passiveCatalogs)
				namingRules.addAll(createTableRow(mappingNamingRules, nodeType.getName(),
						nodeType.getManufacturer() != null ? nodeType.getManufacturer() : "",
						PossibleNodeType.PASSIVENODE));

		dataProviderRule = new ListDataProvider<NamingRulesDto>(namingRules);
		dataProviderRuleFilter = dataProviderRule.withConfigurableFilter();
		namingRuleGrid.setDataProvider(dataProviderRule);
		dataProviderRule.refreshAll();
	}

	private void fillGrid() {
		namingRuleGrid.addComponentColumn(e -> {
			Button edit = new Button(VaadinIcon.EDIT.create(), event -> createEditForm(e));
			edit.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
			return edit;
		}).setAutoWidth(true);
		addColumn(namingRuleGrid, NamingRulesDto::getNodeType, "Node Type", "node_Type_key", Enum.class);
		addColumn(namingRuleGrid, NamingRulesDto::getManufacturerName, "Manufacturer", "manufacturer_key",
				String.class);
		addColumn(namingRuleGrid, NamingRulesDto::getName, "Type", "type_key", String.class);
		addColumn(namingRuleGrid, NamingRulesDto::getNameRule, "Naming Rule", "naming_rule_key", String.class);

		HeaderRow filterRow = namingRuleGrid.getHeaderRows().size() > 1 ? namingRuleGrid.getHeaderRows().get(1) : null;

		if (filterRow == null)
			filterRow = namingRuleGrid.appendHeaderRow();

		FilterInput<?> filterInput = gridRuleFilters.newPropFilter(String.class, e -> e.getNodeType(),
				filter -> dataProviderRule.setFilter(filter));

		filterRow.getCell(namingRuleGrid.getColumnByKey("node_Type_key")).setComponent((Component) filterInput);

		filterInput = gridRuleFilters.newPropFilter(String.class, e -> e.getManufacturerName(),
				filter -> dataProviderRule.setFilter(filter));

		filterRow.getCell(namingRuleGrid.getColumnByKey("manufacturer_key")).setComponent((Component) filterInput);

		filterInput = gridRuleFilters.newPropFilter(String.class, e -> e.getName(),
				filter -> dataProviderRule.setFilter(filter));

		filterRow.getCell(namingRuleGrid.getColumnByKey("type_key")).setComponent((Component) filterInput);

		filterInput = gridRuleFilters.newPropFilter(String.class, e -> e.getNameRule(),
				filter -> dataProviderRule.setFilter(filter));

		filterRow.getCell(namingRuleGrid.getColumnByKey("naming_rule_key")).setComponent((Component) filterInput);
	}

	private Component createEditForm(NamingRulesDto dto) {
		FormLayout formLayout = new FormLayout();
		formLayout.setResponsiveSteps(new ResponsiveStep("0", 1, LabelsPosition.ASIDE),
				new ResponsiveStep("400px", 2, LabelsPosition.ASIDE));

		Dialog dialog = new Dialog();

		closeDialog(dialog);

		dialog.setWidth("60%");
		dialog.setHeight("35%");
		dialog.setResizable(true);
		dialog.setDraggable(true);
//		dialog.setCloseOnOutsideClick(false);
//		dialog.setCloseOnEsc(false);

		TextField nodeTypeField = new TextField();
		nodeTypeField.setLabel("Node Type");
		nodeTypeField.setReadOnly(true);
		nodeTypeField.setValue(dto.getNodeType().toString());

		TextField manufacturerField = new TextField();
		manufacturerField.setLabel("Manufacturer");
		manufacturerField.setReadOnly(true);
		manufacturerField.setValue(dto.getManufacturerName() != null ? dto.getManufacturerName() : "");

		TextField typeField = new TextField();
		typeField.setLabel("Type");
		typeField.setReadOnly(true);
		typeField.setValue(dto.getName());

		TextField namingRuleField = new TextField();
		namingRuleField.setLabel("Naming Rule");

		Button apply = new Button("Save", e -> {
			dto.setNameRule(namingRuleField.getValue());

			NamingRules namingRule = new NamingRules();
			namingRule.setNodeType(dto.getNodeType());
			namingRule.setNameRule(dto.getNameRule());

			if (dto.getId() == null)
				namingRule.setId(UUID.randomUUID().toString().replaceAll("-", ""));

			service.save(namingRule);

			dataProviderRule.refreshAll();
			dialog.close();
		});
		apply.addThemeVariants(ButtonVariant.LUMO_SUCCESS);

		Button cancel = new Button("Cancel", e -> dialog.close());

		HorizontalLayout buttonLayout = new HorizontalLayout(cancel, apply);
		buttonLayout.getStyle().set("flex-wrap", "wrap");
		buttonLayout.setJustifyContentMode(JustifyContentMode.END);

		formLayout.add(nodeTypeField, manufacturerField, typeField, namingRuleField);

		dialog.add(formLayout);
		dialog.add(buttonLayout);

		binder.forField(namingRuleField).bind(NamingRulesDto::getNameRule, NamingRulesDto::setNameRule);
		binder.removeBean();

		dialog.open();

		return dialog;
	}

	private void fillCounterGrid() {
		addColumn(counterGrid, NamingRuleCounterSize::getNodeType, "Node Type", "node_type_key1", Enum.class);

		counterGrid.addEditColumn(NamingRuleCounterSize::getCounterSize).text((item, newValue) -> {
			try {
				item.setCounterSize(Integer.parseInt(newValue));
				updatedCounterList.add(item);
			} catch (NumberFormatException ex) {

			}
		}).setHeader("Counter Size").setKey("counter_size_key").setAutoWidth(true);

		HeaderRow filterRow = counterGrid.getHeaderRows().size() > 1 ? counterGrid.getHeaderRows().get(1) : null;

		if (filterRow == null)
			filterRow = counterGrid.appendHeaderRow();

		FilterInput<?> filterInput = gridCountFilters.newPropFilter(String.class, e -> e.getNodeType(),
				filter -> dataProviderCounter.setFilter(filter));

		filterRow.getCell(counterGrid.getColumnByKey("node_type_key1")).setComponent((Component) filterInput);

		filterInput = gridCountFilters.newPropFilter(Integer.class, e -> e.getCounterSize(),
				filter -> dataProviderCounter.setFilter(filter));

		filterRow.getCell(counterGrid.getColumnByKey("counter_size_key")).setComponent((Component) filterInput);
	}

	private void setGridCountersItem() {
		counters = UcmdbServiceProvider.getInstance().getNamingRuleCounterSizeService().findAnyMatching();

		dataProviderCounter = new ListDataProvider<NamingRuleCounterSize>(counters);
		dataProviderCounterFilter = dataProviderCounter.withConfigurableFilter();
		counterGrid.setDataProvider(dataProviderCounter);
		dataProviderCounter.refreshAll();
	}

	private List<NamingRulesDto> createTableRow(Map<String, NamingRules> mappingNamingRules, String model,
			String manufacturer, PossibleNodeType nodeType) {
		List<NamingRulesDto> lsDto = new ArrayList<>();
		List<NamingRules> ls = new ArrayList<>();
		String key = NamingRules.getKey(nodeType, model);
		if (mappingNamingRules.containsKey(key)) {
			ls.add(mappingNamingRules.get(key));
			String namingRule = mappingNamingRules.get(key).getNameRule();

			if (namingRule == null)
				namingRule = "";

			lsDto.add(
					new NamingRulesDto(mappingNamingRules.get(key).getId(), nodeType, namingRule, manufacturer, model));
		} else
			lsDto.add(new NamingRulesDto(nodeType, "", manufacturer, model));
		return lsDto;
	}

	protected Button addImportCsvButton(Class<? extends ImportCsvContainer<NamingRules>> csvContainer) {
		Button importCsv = new Button("Import");
		importCsv.addClickListener(event -> UcmdbUIUtils.navigate(csvContainer));
		this.add(importCsv);

		return importCsv;
	}

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	private <T, V> void addColumn(GridPro<T> grid, ValueProvider<T, V> valueProvider, String columnName, String key,
			Class<V> filterClass) {

		grid.addColumn(valueProvider).setHeader(columnName).setKey(key).setAutoWidth(true).setSortable(true);
	}

	private NamingRuleCounterOrder getNamingRuleFromPref() {
		try {
			if (nepGeneralPreferences != null && nepGeneralPreferences.getPreferencesValue() != null)
				return NamingRuleCounterOrder.valueOf(nepGeneralPreferences.getPreferencesValue());
		} catch (Exception e) {
			System.out.println("Error while getNamingRuleFromPref" + e.getMessage());
		}
		return null;
	}

	private void closeDialog(Dialog dialog) {
		Div titleBar = new Div();
		titleBar.getStyle().set("margin-left", "-24px");
		titleBar.getStyle().set("margin-bottom", "18px");
		titleBar.getStyle().set("margin-top", "-24px");
		titleBar.getStyle().set("color", "#007dc3");
		Icon icon = new Icon(VaadinIcon.CLOSE_SMALL);
		icon.getElement().getStyle().set("float", "right");
		icon.getElement().getStyle().set("width", "15px");
		icon.getElement().getStyle().set("margin-right", "-10px");
		icon.getElement().getStyle().set("margin-top", "7px");
		icon.getElement().getStyle().set("cursor", "pointer");

		titleBar.add(icon);
		icon.addClickListener(e -> {
			dialog.close();
		});
		dialog.add(titleBar);
	}
}