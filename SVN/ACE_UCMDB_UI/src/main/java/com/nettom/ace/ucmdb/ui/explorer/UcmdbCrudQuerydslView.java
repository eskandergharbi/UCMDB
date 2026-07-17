package com.nettom.ace.ucmdb.ui.explorer;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import com.mobinets.nep.client.app.HasLogger;
import com.mobinets.nep.client.backend.service.EntityService;
import com.mobinets.nep.client.backend.service.FiltrableEntityService;
import com.mobinets.nep.client.model.EntityUtil;
import com.mobinets.nep.client.model.common.PersistentEntity;
import com.mobinets.nep.vaadin.custom.ui.common.views.HasNotifications;
import com.mobinets.nep.vaadin.custom.ui.crud.CrudUtils;
import com.mobinets.nep.vaadin.custom.ui.crud.CrudUtils.CrudColumn;
import com.mobinets.nep.vaadin.custom.ui.crud.CrudView;
import com.mobinets.nep.vaadin.custom.ui.crud.HasCrud;
import com.mobinets.nep.vaadin.custom.ui.crud.HasEntityInfo;
import com.mobinets.nep.vaadin.custom.ui.filters.input.ClearFiltersButton;
import com.mobinets.nep.vaadin.custom.ui.filters.input.FilterInput;
import com.mobinets.nep.vaadin.custom.ui.filters.operation.querydsl.QuerydslFilters;
import com.mobinets.nep.vaadin.custom.ui.provider.FilterableQuerydslDataProvider;
import com.nettom.ace.gis.spi.service.AbstractEntityFeatureService;
import com.nettom.ace.ucmdb.ui.core.UcmdbFilterableQuerydslDataProvider;
import com.querydsl.core.types.EntityPath;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Key;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.Grid.Column;
import com.vaadin.flow.component.grid.HeaderRow;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.menubar.MenuBar;

public abstract class UcmdbCrudQuerydslView<E extends PersistentEntity<ID>, ID> 
					extends CrudView<E, ID> 
					implements HasCrud<E>, HasEntityInfo<E, ID>, HasNotifications, HasLogger {

	/** generated serialVersionUID */
	private static final long serialVersionUID = -8430794868225185991L;

	protected final QuerydslFilters filters;
	protected FilterableQuerydslDataProvider<E> dataProvider;

	protected Span footer;
	private Span glueSpan;
	
	private final EntityPath<E> entityPath;
	protected final ClearFiltersButton clearFiltersButton;
	private final Button searchButton;
	protected MenuBar menuBar;
	protected final FiltrableEntityService<E> service;
	protected Button openPropertiesBtn;
	
	
	protected UcmdbViewMenuExport<E, ID> exportMenu;
	protected AbstractEntityFeatureService<?> abstractEntityFeatureService;

	protected List<CrudColumn> columns = new ArrayList<CrudUtils.CrudColumn>();

	@SuppressWarnings("unchecked")
	public UcmdbCrudQuerydslView(EntityPath<E> entityPath, EntityService<E, ID> service, 
			Supplier<BinderCrudEditor<E>> editor, String key, String displayName , 
			Consumer<String> actionEventConsumer
			) {

		super((Class<E>)entityPath.getType(), service, editor, key, displayName, actionEventConsumer);
		this.service = (FiltrableEntityService<E>) service;
		
		this.entityPath = entityPath;
		this.filters = new QuerydslFilters();
		clearFiltersButton = new ClearFiltersButton();
		
		this.exportMenu = new UcmdbViewMenuExport<>((Class<E>)entityPath.getType(), entityPath, this.service);
		this.exportMenu.setGridSupplier(() -> getGrid());
		
		searchButton = new Button("Search", e -> {
			filters.getFilterInputs().forEach( filterInput -> filters.applyFilter((filter) -> {
				preApplyFilter();				
				dataProvider.setFilter(filter);
				getGrid().deselectAll();//fire selection value changedto refresh panel
			}));
		});
		searchButton.setIcon(new Icon(VaadinIcon.SEARCH));
		searchButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
		
		String entityName = EntityUtil.getName(getBeanType());
		dataProvider = new FilterableQuerydslDataProvider<>(service);
		getGrid().setDataProvider(dataProvider);

		this.footer = new Span();
		this.footer.setClassName("total-span");
		dataProvider.setSizeChangeListener(count -> footer.setText("Total: " + count));

		glueSpan = new Span();
		glueSpan.getStyle().set("flex", "1");
	
		this.menuBar = (MenuBar) exportMenu.createExportMenu();
		setSizeFull();
	}
	
	
	@Override
	protected void onAttach(AttachEvent attachEvent) {
		setToolbar(footer, clearFiltersButton, searchButton, glueSpan, menuBar);
		super.onAttach(attachEvent);
	}

	public void setClearFilterButtonEnabled(boolean enable) {
		clearFiltersButton.getElement().setProperty("disabled", !enable);
	}
	
	protected Span getTotalSpan() {
		return footer;
	}
	
	protected ClearFiltersButton getClearFiltersButton() {
		return clearFiltersButton;
	}
	
	protected Button getSearchButton() {
		return searchButton;
	}
	
	protected Span getGlueSpan() {
		return glueSpan;
	}
	
	protected List<CrudColumn> detectAllColumns(Class<E> beanType){
		return CrudUtils.detectAllColumns(beanType);
	}
	
	protected void setupGrid() {
		List<CrudColumn> columns = detectColumns();
		setupGridColumns(getGrid(), columns);
		setupGridFilters(getGrid(), columns);
	}
	
	private void setupGridColumns(Grid<E> grid, List<CrudColumn> columns) {
		//check if already there are existing columns then make them frozen prior to add the entity columns
		grid.getColumns().forEach(c -> c.setFrozen(true).setWidth("4em").setFlexGrow(0));
		
		for (CrudColumn c : columns)
		{
			Column<E> column = grid.addColumn(c.propertyName).setHeader(c.displayName).setAutoWidth(true);
			if(!c.visible)
				column.setVisible(false);
		}
	}
	
	private void setupGridFilters(Grid<E> grid, List<CrudColumn> columns) {
		
		HeaderRow filterRow = getGrid().getHeaderRows().get(1);

		for (CrudColumn c : columns)
		{	
			
			FilterInput<?> filterInput = filters.newFilter(CrudUtils.getPath(entityPath, c.getPathPropertyName()),
					(filter) -> {
						preApplyFilter();	
						Predicate adjusted =setUpInitialFilter(filter);
						dataProvider.setFilter(adjusted);
						getGrid().deselectAll();//fire selection value changedto refresh panel
					}, Optional.of(Key.ENTER));
			
			filterInput.addValueChangeListener(e -> {
				try
				{
					if(e.getHasValue().isEmpty()) {
						dataProvider.refreshAll();
						getGrid().deselectAll();//fire selection value changedto refresh panel
					}
					
				}
				catch(Exception e1)
				{
					getLogger().error("Error while setting filter value for property: " + c.propertyName, e1);
				}

			});
			filterRow.getCell(getGrid().getColumnByKey(c.propertyName)).setComponent(filterInput);
		}
		clearFiltersButton.setFilterInputs(filters.getFilterInputs());
	}
	
	protected Predicate setUpInitialFilter(Predicate filter) {
		return filter;
	}

	protected void preApplyFilter() {
	}

	private List<CrudColumn> detectColumns() {
		return detectAllColumns(getBeanType());
	}

	public void setAbstractEntityFeatureService(AbstractEntityFeatureService<?> abstractEntityFeatureService) {
		this.abstractEntityFeatureService = abstractEntityFeatureService;
		this.exportMenu.setAbstractEntityFeatureService(abstractEntityFeatureService);
	}

	protected InputStream generateShapeData(AbstractEntityFeatureService<?> embededLatLngGeometryFeatureService, String baseName) {
		return exportMenu.generateShapeData(embededLatLngGeometryFeatureService, baseName);
	}
	
	protected InputStream generateGeojsonData(AbstractEntityFeatureService<?> embededLatLngGeometryFeatureService) {
		return exportMenu.generateGeojsonData(embededLatLngGeometryFeatureService);
	}
	
	protected InputStream generatePartialGeojsonData(
	        AbstractEntityFeatureService<?> embededLatLngGeometryFeatureService,
	        Set<Expression<?>> selectedProperties) {
		return exportMenu.generatePartialGeojsonData(embededLatLngGeometryFeatureService, selectedProperties);
	}

	public void showNotification(String message, String type) {
		exportMenu.showNotification(message, type);
	}

	public Component getExportCsvAnchor() {
		return menuBar.getChildren()
				.findFirst()
				.map(Component::getChildren)
				.flatMap(children -> children.findFirst())
				.orElse(null);
	}
	
	public Component getExportAllCsvAnchor() {
		return getExportCsvAnchor();
	}
	
	public Component getExportGeojsonAnchor() {
		return menuBar.getChildren()
				.findFirst()
				.map(Component::getChildren)
				.flatMap(children -> children.skip(2).findFirst())
				.orElse(null);
	}
	
	public Component getExportShapeAnchor() {
		return menuBar.getChildren()
				.findFirst()
				.map(Component::getChildren)
				.flatMap(children -> children.skip(1).findFirst()) 
				.orElse(null);
	}


	protected Grid<E> buildFullGrid(Class<E> beanType, FiltrableEntityService<E> service) {
		List<CrudColumn> columns = detectColumns().stream().filter(c -> !c.idColumn)
				.collect(Collectors.toList());
		
		Grid<E> fullGrid = new Grid<>(beanType);

		fullGrid.setColumns(
				columns.stream().map(c -> c.propertyName).collect(Collectors.toList()).toArray(new String[0]));

		for (CrudColumn c : columns) {
			fullGrid.getColumnByKey(c.propertyName).setHeader(c.displayName).setAutoWidth(true);
		}

		fullGrid.setDataProvider(new UcmdbFilterableQuerydslDataProvider<>(this.entityPath, service));
		return fullGrid;
	}

	public UcmdbViewMenuExport<E, ID> getExportMenu() {
		return exportMenu;
	}

	public void setExportMenu(UcmdbViewMenuExport<E, ID> exportMenu) {
		this.exportMenu = exportMenu;
		if (this.menuBar != null) {
			this.menuBar.removeAll();
			Component newMenu = exportMenu.createExportMenu();
			if (newMenu instanceof MenuBar) {
				this.menuBar = (MenuBar) newMenu;
			} else {
				getElement().removeChild(menuBar.getElement());
				this.menuBar = null;
				// Add the new component to the toolbar
				
			}
		}
	}
	
	public Button getOpenPropertiesBtn() {
		return openPropertiesBtn;
	}
	public AbstractEntityFeatureService<?> getAbstractEntityFeatureService() {
		return abstractEntityFeatureService;
	}
}