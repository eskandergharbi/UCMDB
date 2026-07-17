package com.nettom.ace.ucmdb.ui.explorer;

import java.util.List;
import java.util.Optional;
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
import com.mobinets.nep.vaadin.custom.ui.export.CSVFileBuilder;
import com.mobinets.nep.vaadin.custom.ui.export.ExportUtils;
import com.mobinets.nep.vaadin.custom.ui.filters.input.ClearFiltersButton;
import com.mobinets.nep.vaadin.custom.ui.filters.input.FilterInput;
import com.mobinets.nep.vaadin.custom.ui.filters.operation.querydsl.QuerydslFilters;
import com.mobinets.nep.vaadin.custom.ui.provider.FilterableQuerydslSelectDataProvider;
import com.querydsl.core.types.EntityPath;
import com.querydsl.core.types.Expression;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Key;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.Grid.Column;
import com.vaadin.flow.component.grid.HeaderRow;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.server.StreamResource;

public abstract class UcmdbCrudProjectionQuerydslView<E extends PersistentEntity<ID>, ID> 
					extends CrudView<E, ID> 
					implements HasCrud<E>, HasEntityInfo<E, ID>, HasNotifications, HasLogger {

	/** generated serialVersionUID */
	private static final long serialVersionUID = -8430794868225185991L;



	protected final QuerydslFilters filters;
	protected FilterableQuerydslSelectDataProvider<E> dataProvider;	


	private Component exportCsvAnchor;
	private Component exportAllCsvAnchor;
	private ComboBox<String> separatorcombo;
	private Span footer;
	private Span glueSpan;
	
	private final EntityPath<E> entityPath;
	private final ClearFiltersButton clearFiltersButton;
	private final Button searchButton;
	private final EntityService<E, ID> service;
	
	
	@SuppressWarnings("unchecked")
	public UcmdbCrudProjectionQuerydslView(EntityPath<E> entityPath, EntityService<E, ID> service, 
			Supplier<BinderCrudEditor<E>> editor, String key, String displayName , 
			Consumer<String> actionEventConsumer) {

		super((Class<E>)entityPath.getType(), service, editor, key, displayName, actionEventConsumer);
		

		
		this.entityPath = entityPath;
		this.filters = new QuerydslFilters();
		clearFiltersButton = new ClearFiltersButton();
		this.service = service;
		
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
		
		
		
		exportCsvAnchor = ExportUtils.buildExportToCsv("Export",
				new StreamResource(entityName+".csv", new UcmdbCSVFileBuilder<E>(getGrid(), () -> separatorcombo.getValue())::build));
		
		exportAllCsvAnchor = ExportUtils.buildExportToCsv("Export All",
				new StreamResource(entityName+".csv", new CSVFileBuilder<>(buildFullGrid(getEntityType(), service), () -> separatorcombo.getValue())::build));
		
		
		this.footer = new Span();
		this.footer.setClassName("total-span");
		

		glueSpan = new Span();
		glueSpan.getStyle().set("flex", "1");
		

		this.separatorcombo = new ComboBox<>();
		this.separatorcombo.setWidth("50px");
		this.separatorcombo.setItems(",", "|", ";");
		this.separatorcombo.setValue(",");
	
		List<Expression<?>> bindings = CrudUtils.getProjectionPaths(entityPath);
		dataProvider = new FilterableQuerydslSelectDataProvider<>(bindings, service);
		dataProvider.setSizeChangeListener(count -> footer.setText("Total: " + count));
		getGrid().setDataProvider(dataProvider);
		
		setToolbar(footer, 
				clearFiltersButton, 
				searchButton,
				glueSpan, 
				separatorcombo, 
				exportCsvAnchor, 
				exportAllCsvAnchor);
		
		setSizeFull();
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
	
	protected ComboBox<String> getSeparatorcombo() {
		return separatorcombo;
	}
	
	protected Component getExportCsvAnchor() {
		return exportCsvAnchor;
	}
	
	private Grid<E> buildFullGrid(Class<E> beanType, FiltrableEntityService<E> service) {
		List<CrudColumn> columns = CrudUtils.detectAllColumns(beanType).stream().filter(c -> !c.idColumn)
				.collect(Collectors.toList());

		Grid<E> fullGrid = new Grid<>(beanType);

		fullGrid.setColumns(
				columns.stream().map(c -> c.propertyName).collect(Collectors.toList()).toArray(new String[0]));

		for (CrudColumn c : columns) {
			fullGrid.getColumnByKey(c.propertyName).setHeader(c.displayName).setAutoWidth(true);
		}
		List<Expression<?>> bindings = CrudUtils.getProjectionPaths(this.entityPath);
		fullGrid.setDataProvider(new FilterableQuerydslSelectDataProvider<>(bindings, service));
		return fullGrid;
	}
	
	protected void setupGrid() {
		List<CrudColumn> columns = CrudUtils.detectAllColumns(getBeanType());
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
						dataProvider.setFilter(filter);
						getGrid().deselectAll();//fire selection value changedto refresh panel
					}, Optional.of(Key.ENTER));
					
			
			filterInput.addValueChangeListener(e -> {
				try
				{
					if(filterInput.isEmpty()) {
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
	
	protected void preApplyFilter() {
		// TODO Auto-generated method stub
	}

	


}

