package com.nettom.ace.ucmdb.ui.common;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Stream;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import com.mobinets.nep.client.app.HasLogger;
import com.mobinets.nep.vaadin.custom.ui.common.views.HasNotifications;
import com.mobinets.nep.vaadin.custom.ui.export.CSVFileBuilder;
import com.mobinets.nep.vaadin.custom.ui.export.ExportUtils;
import com.mobinets.nep.vaadin.custom.ui.filters.input.ClearFiltersButton;
import com.mobinets.nep.vaadin.custom.ui.filters.input.FilterInputFactory;
import com.mobinets.nep.vaadin.custom.ui.filters.input.OperatorsFilterInput;
import com.mobinets.nep.vaadin.custom.ui.filters.input.date.DateFilterInput;
import com.mobinets.nep.vaadin.custom.ui.provider.FilterableQuerydslSelectDataProvider;
import com.mobinets.nep.vaadin.custom.ui.provider.QuerydslSelectDataProvider.CountSelectCallback;
import com.mobinets.nep.vaadin.custom.ui.provider.QuerydslSelectDataProvider.FetchSelectCallback;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.csvimport.containers.ImportCsvContainer;
import com.nettom.ace.ucmdb.ui.errors.PermissionDeniedView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.GridUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.BooleanPath;
import com.querydsl.core.types.dsl.DatePath;
import com.querydsl.core.types.dsl.DateTimePath;
import com.querydsl.core.types.dsl.NumberPath;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Key;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.grid.HeaderRow;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.renderer.LocalDateTimeRenderer;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.function.ValueProvider;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.server.StreamResource;

public abstract class GenericView<E> extends VerticalLayout
		implements HasNotifications, HasLogger, BeforeEnterObserver {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public static final String DELETE_BTN = getTranslation("ucmdb.view.btn.delete");
	public static final String CANCEL_BTN = getTranslation("ucmdb.ui.page.button.cancel");
	public static final String SAVE_BTN = getTranslation("ucmdb.view.form.save");
	public static final String DEFAULT_DELETE_KEY = "DEFAULT_DELETE_KEY";
	public static final String DELETE_SUCCESS = getTranslation("ucmdb.ucmdb.deleting.compeleted.successfully");
	public static final String DELETE_CONFIRM = getTranslation("ucmdb.view.delete-item-confirm");
	public static final String DELETE_CANCEL = getTranslation("ucmdb.view.delete-item-cancel");
	public static final String EDIT_ELEMENT = getTranslation("ucmdb.view.edit-item");

	private Grid<E> grid;
	private HorizontalLayout toolBar = new HorizontalLayout();
	private final List<Component> componentTools = new LinkedList<>();
	private Map<String, UcmdbViewFilterInput> filterInputs = new HashMap<String, UcmdbViewFilterInput>();
	private final Map<String, Object> filters = new HashMap<>();

	private Component exportCsvAnchor;
	private Component exportAllCsvAnchor;
	private ComboBox<String> separatorcombo;
	private Span footer;
	private Span glueSpan;
	private final ClearFiltersButton clearFiltersButton;
	private final Button searchButton;
	private Predicate predicate;
	private FilterableQuerydslSelectDataProvider<E> dataProvider;
	protected String importPermission;
	private Button fullscreenButton;
	
	protected final DateTimeFormatter DEFAULT_DATE_TIME_FORMATTER =
		    DateTimeFormatter.ofPattern(UcmdbConstant.MM_DD_YYYY_HH_MM_SS);


	public GenericView() {
//		toolBar.setAlignItems(Alignment.END);
//		toolBar.setJustifyContentMode(JustifyContentMode.BETWEEN);
//		toolBar.getStyle().set("background-color", "#F3F5F7");
//		toolBar.setWidthFull();
//		toolBar.setPadding(false);
//		toolBar.setMargin(false);
		toolBar.setWidthFull();
		toolBar.getStyle().set("background-color", "var(--lumo-contrast-5pct)")
				.set("border-bottom", "1px solid var(--lumo-contrast-20pct)");

		toolBar.setAlignItems(Alignment.CENTER);
		toolBar.setSpacing(true);
		setClassName("border-resize");
		add(toolBar);
		preBuild();
		grid = new Grid<E>();
		grid.setSizeFull();
		grid.setColumnReorderingAllowed(true);
		getGrid().setSelectionMode(Grid.SelectionMode.NONE);
		getGrid().setPageSize(100);
		getGrid().setClassName("my-grid");
		getGrid().addThemeVariants(GridVariant.LUMO_WRAP_CELL_CONTENT, GridVariant.MATERIAL_COLUMN_DIVIDERS,
				GridVariant.LUMO_ROW_STRIPES);
		getGrid().getColumns().forEach(getGrid()::removeColumn);
		this.dataProvider = getDataProvider();
		grid.setDataProvider(this.dataProvider);
		add(grid);
		exportCsvAnchor = ExportUtils.buildExportToCsv("Export", new StreamResource("file.csv",
				new CSVFileBuilder<E>(getGrid(), () -> separatorcombo.getValue())::build));

		exportAllCsvAnchor = ExportUtils.buildExportToCsv("Export All", new StreamResource("file.csv",
				new CSVFileBuilder<E>(buildFullGrid(), () -> separatorcombo.getValue())::build));

		searchButton = new Button("Search", e -> {

		});
		clearFiltersButton = new ClearFiltersButton();
		searchButton.setIcon(new Icon(VaadinIcon.SEARCH));
		searchButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY);

		this.footer = new Span();
//		this.footer.setClassName("total-span");
		footer.setClassName("total-span");
		footer.getStyle().set("font-weight", "500").set("margin-left", "1rem");
		footer.setText("Total: 0");
		getDataProvider().setSizeChangeListener(count -> {
			footer.setText("Total: " + count);
		});
		glueSpan = new Span();
		glueSpan.getStyle().set("flex", "1");

		this.separatorcombo = new ComboBox<>();
		this.separatorcombo.setWidth("50px");
		this.separatorcombo.setItems(",", "|", ";");
		this.separatorcombo.setValue(",");

		setToolbar(footer, clearFiltersButton, searchButton, glueSpan, separatorcombo, exportCsvAnchor,
				exportAllCsvAnchor);
		setSizeFull();
		grid.getStyle().set("margin-top", "0");
		grid.setSizeFull();

		grid.getStyle().set("margin-top", "0");
		toolBar.getStyle().set("padding", "3.5px");
//		importPermission = UcmdbActionConst.getItemPermission().get("import");
	}

	private Grid<E> buildFullGrid() {
		return null;
	}

	protected FilterableQuerydslSelectDataProvider<E> getDataProvider() {
		return new FilterableQuerydslSelectDataProvider<E>(getExpression(), new FetchSelectCallback<E>() {

			@Override
			public Page<E> apply(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
				return getPage(projection, pageable, filters);
			}

		}, new CountSelectCallback() {

			@Override
			public long apply(Predicate... filters) {
				long total = count(filters);
				footer.setText("Total: " + total);
				return total;
			}
		});
	}

	protected abstract List<Expression<?>> getExpression();

	public Grid<E> getGrid() {
		return grid;
	}

	protected void setupGrid() {
//		getGrid().getColumns().forEach(c -> c.setFrozen(true).setWidth("4em").setFlexGrow(0));
		getGrid().getColumns().forEach(c -> c.setAutoWidth(true).setResizable(true));
		setupColumns();
		setupFilters();
	}

	@Override
	protected void onAttach(AttachEvent attachEvent) {
		super.onAttach(attachEvent);
		setupGrid();
		if (!componentTools.isEmpty())
			setToolbar(componentTools.toArray(new Component[0]));
	}

	protected <T, V> void addColumn(ValueProvider<E, V> valueProvider, String columnKey, String columnHeader,
			Path columnPath) {

		getGrid().addColumn(valueProvider).setKey(columnKey).setHeader(columnHeader).setAutoWidth(true).setFlexGrow(1)
				.setSortable(true);
		UcmdbViewFilterInput filterInput = new UcmdbViewFilterInput(columnKey, columnHeader, columnPath);

		this.filterInputs.put(columnKey, filterInput);

	}
	
	protected void addLocaleDateColumn(ValueProvider<E, LocalDateTime> valueProvider, String columnKey,
			String columnHeader, DateTimePath<?> filterPath, String dateFormat) {
		if (dateFormat == null)
			dateFormat = UcmdbConstant.REPORTS_DATE_FORMAT;
		getGrid()
				.addColumn(new LocalDateTimeRenderer<E>(valueProvider, DateTimeFormatter.ofPattern(dateFormat)))
				.setKey(columnKey).setHeader(columnHeader).setAutoWidth(true).setFlexGrow(0).setSortable(true);
 		UcmdbViewFilterInput filterInput = new UcmdbViewFilterInput(columnKey, columnHeader, filterPath);

		this.filterInputs.put(columnKey, filterInput);

	}

	private void preApplyFilter() {
		// TODO Auto-generated method stub

	}

	private void setFilter(Predicate filter) {
		preApplyFilter();
		this.dataProvider.setFilter(filter);
		this.dataProvider.refreshAll();
	}

	private void setupFilters() {
		HeaderRow filterRow = grid.appendHeaderRow();
		grid.getColumns().forEach(column -> {
			String columnKey = column.getKey();
			if (columnKey != null && !columnKey.equals(UcmdbConstant.DEFAULT_ACTION_KEY)) {
				TextField filterField = new TextField();
				filterField.setPlaceholder("Filter...");
				filterField.setValueChangeMode(ValueChangeMode.EAGER);
				filterField.setWidthFull();
				filterField.setClearButtonVisible(true);
				filterField.addClassName("pointer");
				filterField.getStyle().set("margin", "auto");

				filterField.addValueChangeListener(event -> {

					getLogger().info(" filter for : " + columnKey + " :: " + event.getValue());
					filters.put(columnKey, event.getValue());
					this.predicate = createPredicateFromFilters();
					getGrid().getDataProvider().refreshAll();

				});
				filterField.addKeyUpListener(Key.ENTER, event -> {

					this.predicate = createPredicateFromFilters();
					getGrid().getDataProvider().refreshAll();
				});
				filterRow.getCell(column).setComponent(filterField);
			}
			filters.put(columnKey, null);
		});
	}

	public String getSelectedVersionId() {
		return UcmdbConstantUtils.getSelectedVersionId();
	}

	protected void addToolbarComponent(Component... components) {
		addToolbarComponent(Stream.of(components));
		refreshToolbar();
	}

	protected void setToolbar(Component... components) {
		componentTools.clear();
		setToolbar(Stream.of(components));
		refreshToolbar();
	}

	protected void addToolbarComponent(Stream<Component> components) {
		components.forEach(componentTools::add);
	}

	protected void setToolbar(Stream<Component> components) {
		componentTools.clear();
		components.forEach(componentTools::add);
		toolBar.add(componentTools.toArray(new Component[0]));
	}

	protected Button addToolbarButton(Button button) {
		addToolbarComponent(button);
		return button;
	}

	private Predicate createPredicateFromFilters() {
		BooleanExpression predicate = null;

		for (Map.Entry<String, Object> entry : filters.entrySet()) {
			String column = entry.getKey();
			Object value = entry.getValue();

			if (value != null) {
				UcmdbViewFilterInput filterInput = this.filterInputs.get(column);
				BooleanExpression columnPredicate = createColumnPredicate(column, value, filterInput.getColumnPath());
				predicate = (predicate == null) ? columnPredicate : predicate.and(columnPredicate);
			}
		}
		this.dataProvider.setFilter(predicate);
		return predicate;
	}

	private BooleanExpression createColumnPredicate(String column, Object value, Path<?> path) {
		try {
			if (path instanceof StringPath) {
				String stringValue = (String) value;
				if (stringValue != null && !stringValue.trim().isEmpty())
					return ((StringPath) path).containsIgnoreCase((String) value);
				else {
					return null;
				}
			} else if (path instanceof NumberPath) {
				return ((NumberPath) path).eq(Integer.parseInt((String) value));
			} else if (path instanceof DatePath) {
				LocalDate dateValue = LocalDate.parse((String) value);
				return ((DatePath<LocalDate>) path).eq(dateValue);
			} else if (path instanceof BooleanPath) {
				Boolean booleanValue = Boolean.parseBoolean((String) value);
				return ((BooleanPath) path).eq(booleanValue);
			} else {
				return null;
			}
		} catch (Exception e) {
			throw new RuntimeException("Error creating filter predicate for column: " + column, e);
		}
	}

	private void setupToolbar() {
		toolBar.add(glueSpan, separatorcombo, exportCsvAnchor, exportAllCsvAnchor);
	}

	public abstract long count(Predicate... filters);

	public Page<E> getPage(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		return new PageImpl<E>(fetch(projection, pageable, filters), pageable, count(filters));
	}

	public abstract List<E> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters);

	public void preBuild() {

	}

	public void setupColumns() {

	}

	protected boolean canActivate() {
		return true;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		if (!canActivate())
			event.rerouteTo(PermissionDeniedView.class);
	}

//	protected Button addImportCsvButton(Class<? extends ImportCsvContainer<E>> csvContainer) {
//		Button importCsv = new Button("Import");
//		importCsv.addClickListener(event -> UcmdbUIUtils.navigate(csvContainer));
//		addToolbarButton(importCsv);
//
//		if (importPermission != null) {
//			if (!SecurityUtils.isAccessGranted(importPermission))
//				importCsv.setEnabled(false);
//			else
//				importCsv.setEnabled(true);
//		}
//		
//		return importCsv;
//	}
	
	

	protected void addActionsColumn(Consumer<E> editAction, Consumer<E> deleteAction) {
		this.getGrid().addComponentColumn(entity -> {
			HorizontalLayout actions = new HorizontalLayout();

			Button editButton = GridUtils.createEditButton(editAction, entity);
			actions.add(editButton);
			editButton.setEnabled(true);

			Button deleteButton = GridUtils.createDeleteButton(deleteAction, entity);
			actions.add(deleteButton);

			deleteButton.setEnabled(true);
			return actions;
		}).setKey(UcmdbConstant.DEFAULT_ACTION_KEY).setHeader("");
	}

	// added function to get the toolbar
	protected HorizontalLayout getToolBar() {
		return toolBar;
	}

	protected void addFullScreenBtn() {
//		Image fullscreenIcon = new Image("images/fullscreen.png", "Full Screen");
//		fullscreenIcon.addClassName("style-full-screen");
//
//		fullscreenButton = new Button(fullscreenIcon, event -> toggleFullScreen(this));
//		fullscreenButton.addClassName("icon-button-1");
//		fullscreenButton.getElement().setProperty("title", "Toggle fullscreen");
//
//		fullscreenButton.getElement().executeJs(
//		    "var buttonElement = this;" +
//		    "var imageElement = buttonElement.querySelector('img');" +
//		    "document.addEventListener('fullscreenchange', function() {" +
//		    "   if (document.fullscreenElement) {" +
//		    "       buttonElement.setAttribute('title', 'Back to normal screen');" +
//		    "       imageElement.setAttribute('src', 'images/notfullscreen.png');" +
//		    "   } else {" +
//		    "       buttonElement.setAttribute('title', 'Toggle fullscreen');" +
//		    "       imageElement.setAttribute('src', 'images/fullscreen.png');" +
//		    "   }" +
//		    "});"
//		);
		fullscreenButton = GridUtils.createFullScreenButton("Full_Screen", this);
		refreshToolbar();

	}

	private void refreshToolbar() {
		toolBar.removeAll();

		// Re-add all existing components
		componentTools.forEach(toolBar::add);

		// Always add fullscreen button last
		if (fullscreenButton != null) {
			toolBar.add(fullscreenButton);
		}
	}

	public void exportItem(String actionEnum) {
		if (!SecurityUtils.isAccessGranted(actionEnum)) {
			HorizontalLayout h_ = new HorizontalLayout(exportCsvAnchor);
			h_.setEnabled(false);
		}
	}
	
	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}
	
	protected String formatDateTime(LocalDateTime dt) {
	    if (dt == null) return "";
	    return dt.format(DEFAULT_DATE_TIME_FORMATTER);
	}
	
}