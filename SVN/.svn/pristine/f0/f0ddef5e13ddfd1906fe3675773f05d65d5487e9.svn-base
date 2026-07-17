/**
 *
 */
package com.nettom.ace.ucmdb.ui.explorer;

import java.beans.BeanInfo;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.lang.reflect.Method;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Id;

import com.mobinets.nep.client.backend.service.EntityService;
import com.mobinets.nep.client.model.common.PersistentEntity;
import com.mobinets.nep.vaadin.custom.ui.crud.CrudUtils.CrudColumn;
import com.mobinets.nep.vaadin.custom.ui.filters.input.date.DateFilterInput;
import com.mobinets.nep.vaadin.custom.ui.filters.input.text.NumberFilterInput;
import com.mobinets.nep.vaadin.custom.ui.filters.input.text.StringFilterInput;
import com.mobinets.nep.vaadin.custom.ui.filters.operation.querydsl.QuerydslFilters;
import com.nettom.ace.gis.spi.service.AbstractEntityFeatureService;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.CategoryType;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.Command;
import com.nettom.ace.ucmdb.ui.ImageConstant;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.csvimport.containers.ImportCsvContainer;
import com.nettom.ace.ucmdb.ui.errors.PermissionDeniedView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.DialogUtils;
import com.nettom.ace.ucmdb.ui.utils.GridUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.EntityPath;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Key;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.contextmenu.MenuItem;
import com.vaadin.flow.component.contextmenu.SubMenu;
import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.crud.Crud;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.HeaderRow;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.component.menubar.MenuBar;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.renderer.LocalDateTimeRenderer;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.function.ValueProvider;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.Route;


/**
 * @author majouz
 *
 */
public class GenericEntityCrudView<E extends PersistentEntity<ID>, ID> extends UcmdbAbstractCrudQuerydslView<E, ID>
		implements BeforeEnterObserver {

	/**
	 *
	 */
	private static final long serialVersionUID = -7839023313810711076L;
	protected static final String DEFAULT_ACTION_KEY = "DEFAULT_ACTION_KEY";
	public static final String DISCARD_MESSAGE = "There are unsaved modifications to the %s. Discard changes?";
	public static final String DELETE_MESSAGE = getTranslation("ucmdb.view.delete-item");
	public static final String SAVED_ERROR = getTranslation("ucmdb.view.save.error.message");
	public static final String DELETE_ITEM = getTranslation("ucmdb.view.delete.item");
	public static final String DESACTIVE_ITEM = getTranslation("ucmdb.view.desactive.item");
	public static final String DESACTIVE_CONFIRM_MESSAGE = getTranslation("ucmdb.view.desactive.confirm.message");
	public static final String DELETE_CONFIRM_MESSAGE = getTranslation("ucmdb.view.delete.confirm.message");
	public static final String DELETE_BTN = getTranslation("ucmdb.view.btn.delete");
	public static final String CANCEL_BTN = getTranslation("ucmdb.ui.page.button.cancel");
	public static final String SAVE_BTN = getTranslation("ucmdb.view.form.save");
	public static final String DEFAULT_DELETE_KEY = "DEFAULT_DELETE_KEY";
	public static final String DELETE_SUCCESS = getTranslation("ucmdb.ucmdb.deleting.compeleted.successfully");
	public static final String DELETE_CONFIRM = getTranslation("ucmdb.view.delete-item-confirm");
	public static final String DELETE_CANCEL = getTranslation("ucmdb.view.delete-item-cancel");
	public static final String EDIT_ELEMENT = getTranslation("ucmdb.view.edit-item");
	private static final String IMPORT_MENU = "Import";
	public static final String LOGICAL_CONFIGURATION_IMPORT = "Logical Configuration";
	private static final String COMMAND_SELECTED = "Please select a command";
	private static final String PREFIX = "inv/";
	public static final Float TO_DISTRIBUTE_COLUMN = (float) 1.75;
	
	public Button newbutton;
	protected Button fullscreenButton;
	private HorizontalLayout actions;

	protected String editPermission;
	protected String deletePermission;
	protected String physicalConfigurationPermission;
	protected String importPermission;
	public Component newComponent;
	private MenuBar importMenu=new MenuBar();
	protected Boolean isReadOnly=false;
	

	public GenericEntityCrudView(EntityPath<E> entityPath, EntityService<E, ID> service) {
		this(entityPath, service, false);
		setId("generic-entity-crud-view");
	}
	public GenericEntityCrudView(EntityPath<E> entityPath, EntityService<E, ID> service,Boolean isReadOnly) {
		super(entityPath, service, () -> new BinderCrudEditor<>(new Binder<>((Class<E>) entityPath.getType())),
				entityPath.getType().getSimpleName(), entityPath.getType().getSimpleName(), (action) -> {
				});
		this.isReadOnly=isReadOnly ;
		addButtons();
	}
	public GenericEntityCrudView(EntityPath<E> entityPath, EntityService<E, ID> service, String displayName) {
		super(entityPath, service, () -> new BinderCrudEditor<>(new Binder<>((Class<E>) entityPath.getType())),
				entityPath.getType().getSimpleName(), displayName, (action) -> {
				});
		addButtons();
	}
	
	public GenericEntityCrudView(EntityPath<E> entityPath, EntityService<E, ID> service, Supplier<BinderCrudEditor<E>> editor) {
		super(entityPath, service, editor,
				entityPath.getType().getSimpleName(), entityPath.getType().getSimpleName(), (action) -> {
				});
		addButtons();
 
	}

	public GenericEntityCrudView(EntityPath<E> entityPath, EntityService<E, ID> service, PossibleNodeType nodeType) {
		this(entityPath, service, nodeType,false);
		
	}
	public GenericEntityCrudView(EntityPath<E> entityPath, EntityService<E, ID> service, PossibleNodeType nodeType,Boolean isReadOnly) {
		super(entityPath, service, () -> new BinderCrudEditor<>(new Binder<>((Class<E>) entityPath.getType())),
				entityPath.getType().getSimpleName(), entityPath.getType().getSimpleName(), (action) -> {
				});
		this.isReadOnly=true ;
		setNodeType(nodeType);
		addButtons();
		editPermission = UcmdbActionConst.getItemPermission(nodeType).get("update");
		deletePermission = UcmdbActionConst.getItemPermission(nodeType).get("delete");
		physicalConfigurationPermission = UcmdbActionConst.getItemPermission(nodeType).get("physical_configuration");
		importPermission = UcmdbActionConst.getItemPermission(nodeType).get("import");	
	}
 
	
	public GenericEntityCrudView(EntityPath<E> entityPath, EntityService<E, ID> service, PossibleNodeType nodeType, AbstractEntityFeatureService<?> abstractEntityFeatureService) {
		super(entityPath, service, () -> new BinderCrudEditor<>(new Binder<>((Class<E>) entityPath.getType())),
				entityPath.getType().getSimpleName(), entityPath.getType().getSimpleName(), (action) -> {
				});
		setAbstractEntityFeatureService(abstractEntityFeatureService);
		setNodeType(nodeType);
		addButtons();
		editPermission = UcmdbActionConst.getItemPermission(nodeType).get("update");
		deletePermission = UcmdbActionConst.getItemPermission(nodeType).get("delete");
		physicalConfigurationPermission = UcmdbActionConst.getItemPermission(nodeType).get("physical_configuration");
		importPermission = UcmdbActionConst.getItemPermission(nodeType).get("import");
	}

	protected Button addNewItemButton(Button button) {
		button=super.addNewItemButton(button);
		addToolbarButton(button);
		return button;
	}

	protected void setNodeType(PossibleNodeType nodeType) {

	}

	protected void setCategoryType(CategoryType categoryType) {

	}

	private void addFullScreenBtn() {
		fullscreenButton = GridUtils.createFullScreenButton("Full_Screen", this);
		addToolbarButton(fullscreenButton);
	}

	@Override
	protected String getBasePage() {
		return this.getClass().getAnnotation(Route.class).value();
	}

	@Override
	protected boolean isAccessGranted(String key) {
		if (!SecurityUtils.isAccessGranted(key))
			return false;

		return true;
	}

	protected void deleteNotification() {
		showInfoNotification(DELETE_MESSAGE);
	}

	@Override
	protected boolean isAccessGranted(Component component) {
		return true;
	}

	protected <T, V> void addColumn(ValueProvider<E, V> valueProvider, String columnKey, String columnHeader,
			Path<?> filterPath) {
		getCrud().getGrid().addColumn(valueProvider).setKey(columnKey).setHeader(columnHeader).setAutoWidth(true)
				.setFlexGrow(0).setSortable(true);
		
		Map<String, CrudColumn> columnsMap = new HashMap<>();
		
		try {
			BeanInfo beanInfo = Introspector.getBeanInfo(exportMenu.getBeanType());
			int order= 0;
			for (PropertyDescriptor propertyDesc : beanInfo.getPropertyDescriptors()) {
				String propertyName = propertyDesc.getName();
				Method readMethod = propertyDesc.getReadMethod();
				Method writeMethod = propertyDesc.getWriteMethod();
				
				if(readMethod != null && !propertyName.equals("class")) {
					Column colAnnotation = readMethod.getAnnotation(Column.class);
					if(colAnnotation != null && propertyName.equals(columnKey)) {
						CrudColumn column = new CrudColumn();
						column.propertyName = propertyName;
						column.searchPath =  filterPath.toString();
						column.displayName = propertyName;
						column.propertyOrder = order;
						column.readMethod = readMethod;
						column.writeMethod = writeMethod;
						column.editable = writeMethod != null;
						column.propertyType = readMethod.getReturnType();
						column.visible = true;
						column.idColumn = readMethod.getAnnotation(Id.class) != null || readMethod.getAnnotation(EmbeddedId.class) != null;
//						columnsMap.put(propertyName, column);
						order++;
						columnsMap.put(propertyName, column);
					}
				}
				
			}
		}
		catch(IntrospectionException e) {
			e.printStackTrace();
		}
        
		columns.addAll(columnsMap.values());
		
		if (filterPath != null) {
			StringFilterInput fieldFilter = (StringFilterInput) filters.newFilter(filterPath, (filter) -> {
				preApplyFilter();
				dataProvider.setFilter(filter);
				getGrid().deselectAll();
			}, Optional.of(Key.ENTER));

			fieldFilter.addValueChangeListener(e -> {
				try {
					if (e.getHasValue().isEmpty()) {
						dataProvider.refreshAll();
						getGrid().deselectAll();
					}

				} catch (Exception e1) {
					getLogger().error("Error while setting filter value.");
				}
			});

			getGrid().setColumnReorderingAllowed(true);
			HeaderRow filterRow = getGrid().getHeaderRows().get(1);
			filterRow.getCell(getGrid().getColumnByKey(columnKey)).setComponent(fieldFilter);
			getClearFiltersButton().setFilterInputs(filters.getFilterInputs());
		}
	}

	protected void addLocaleDateColumn(ValueProvider<E, LocalDateTime> valueProvider, String columnKey,
			String columnHeader, String dateFormat, Path<?> filterPath) {
		if (dateFormat == null)
			dateFormat = UcmdbConstant.REPORTS_DATE_FORMAT;
		getCrud().getGrid()
				.addColumn(new LocalDateTimeRenderer<E>(valueProvider, DateTimeFormatter.ofPattern(dateFormat)))
				.setKey(columnKey).setHeader(columnHeader).setAutoWidth(true).setFlexGrow(0).setSortable(true);
		
		Map<String, CrudColumn> columnsMap = new HashMap<>();
		
		try {
			BeanInfo beanInfo = Introspector.getBeanInfo(exportMenu.getBeanType());
			int order= 0;
			for (PropertyDescriptor propertyDesc : beanInfo.getPropertyDescriptors()) {
				String propertyName = propertyDesc.getName();
				Method readMethod = propertyDesc.getReadMethod();
				Method writeMethod = propertyDesc.getWriteMethod();

				if(readMethod != null && !propertyName.equals("class")) {
					Column colAnnotation = readMethod.getAnnotation(Column.class);
					if(colAnnotation != null && propertyName.equals(columnKey)) {
						CrudColumn column = new CrudColumn();
						column.propertyName = propertyName;
						column.searchPath = filterPath.toString();
						column.displayName = propertyName;
						column.propertyOrder = order;
						column.readMethod = readMethod;
						column.writeMethod = writeMethod;
						column.editable = writeMethod != null;
						column.propertyType = readMethod.getReturnType();
						column.visible = true;
						column.idColumn = readMethod.getAnnotation(Id.class) != null || readMethod.getAnnotation(EmbeddedId.class) != null;
//						columnsMap.put(propertyName, column);
						order++;
						columnsMap.put(propertyName, column);
					}
				}
				
			}
		}
		catch(IntrospectionException e) {
			e.printStackTrace();
		}
		
		columns.addAll(columnsMap.values());
		
		DateFilterInput fieldFilter = (DateFilterInput) filters.newFilter(filterPath, (filter) -> {
			preApplyFilter();
			dataProvider.setFilter(filter);
			getGrid().deselectAll();
		}, Optional.of(Key.SELECT));

		fieldFilter.addValueChangeListener(e -> {
			try {
				if (e.getHasValue().isEmpty()) {
					dataProvider.refreshAll();
					getGrid().deselectAll();
				}

			} catch (Exception e1) {
				getLogger().error("Error while setting filter value.");
			}
		});

		getGrid().setColumnReorderingAllowed(true);
		HeaderRow filterRow = getGrid().getHeaderRows().get(1);
		filterRow.getCell(getGrid().getColumnByKey(columnKey)).setComponent(fieldFilter);
		getClearFiltersButton().setFilterInputs(filters.getFilterInputs());

	}

	protected <T, V> void addNumberColumn(ValueProvider<E, V> valueProvider, String columnKey, String columnHeader,
			Path<?> filterPath) {
		getCrud().getGrid().addColumn(valueProvider).setKey(columnKey).setHeader(columnHeader).setAutoWidth(true)
				.setFlexGrow(0).setSortable(true);
		
		Map<String, CrudColumn> columnsMap = new HashMap<>();
		
		try {
			BeanInfo beanInfo = Introspector.getBeanInfo(exportMenu.getBeanType());
			int order= 0;
			for (PropertyDescriptor propertyDesc : beanInfo.getPropertyDescriptors()) {
				String propertyName = propertyDesc.getName();
				Method readMethod = propertyDesc.getReadMethod();
				Method writeMethod = propertyDesc.getWriteMethod();

				if(readMethod != null && !propertyName.equals("class")) {
					Column colAnnotation = readMethod.getAnnotation(Column.class);
					if(colAnnotation != null && propertyName.equals(columnKey)) {
						CrudColumn column = new CrudColumn();
						column.propertyName = propertyName;
						column.searchPath =  filterPath.toString();
						column.displayName = propertyName;
						column.propertyOrder = order;
						column.readMethod = readMethod;
						column.writeMethod = writeMethod;
						column.editable = writeMethod != null;
						column.propertyType = readMethod.getReturnType();
						column.visible = true;
						column.idColumn = readMethod.getAnnotation(Id.class) != null || readMethod.getAnnotation(EmbeddedId.class) != null;
//						columnsMap.put(propertyName, column);
						order++;
						columnsMap.put(propertyName, column);
					}
				}
				
			}
		}
		catch(IntrospectionException e) {
			e.printStackTrace();
		}
		
		columns.addAll(columnsMap.values());
        
		if (filterPath != null) {
			NumberFilterInput fieldFilter = (NumberFilterInput) filters.newFilter(filterPath, (filter) -> {
				preApplyFilter();
				dataProvider.setFilter(filter);
				getGrid().deselectAll();
			}, Optional.of(Key.ENTER));

			fieldFilter.addValueChangeListener(e -> {
				try {
					if (e.getHasValue().isEmpty()) {
						dataProvider.refreshAll();
						getGrid().deselectAll();
					}

				} catch (Exception e1) {
					getLogger().error("Error while setting filter value.");
				}
			});

			getGrid().setColumnReorderingAllowed(true);
			HeaderRow filterRow = getGrid().getHeaderRows().get(1);
			filterRow.getCell(getGrid().getColumnByKey(columnKey)).setComponent(fieldFilter);
			getClearFiltersButton().setFilterInputs(filters.getFilterInputs());
		}
	}

	public void addEditColumn(Consumer<E> editAction) {
		this.getGrid().addComponentColumn(invSite -> {
			HorizontalLayout actions = new HorizontalLayout();
			Button editButton = GridUtils.createEditButton(editAction, invSite);
			actions.add(editButton);
			return actions;
		}).setKey(UcmdbConstant.DEFAULT_ACTION_KEY).setHeader("");
	}

	public void addActionsColumn(Consumer<E> editAction, Consumer<E> deleteAction) {
		this.getGrid().addComponentColumn(entity -> {
			HorizontalLayout actions = new HorizontalLayout();

			Button editButton = GridUtils.createEditButton(editAction, entity);
			actions.add(editButton);

			if (!SecurityUtils.isAccessGranted(editPermission))
				editButton.setEnabled(false);
			else
				editButton.setEnabled(true);

			Button deleteButton = GridUtils.createDeleteButton(deleteAction, entity);
			actions.add(deleteButton);

			if (!SecurityUtils.isAccessGranted(deletePermission))
				deleteButton.setEnabled(false);
			else
				deleteButton.setEnabled(true);

			List<Button> additionalActions = getAdditionalActions(entity);
			for (Button button : additionalActions) {
				actions.add(button);
			}
			return actions;
		}).setKey(UcmdbConstant.DEFAULT_ACTION_KEY).setHeader("");
	}

	protected List<Button> getAdditionalActions(E entity) {
		return Arrays.asList();
	}

	protected void showIconAction(E entity) {

	}

	@Override
	protected void addCrudEditColumn() {
		getGrid().addComponentColumn(item -> {
			HorizontalLayout actionLayout = new HorizontalLayout();
			actionLayout.setPadding(false);
			actionLayout.setMargin(false);
			actionLayout.getStyle().set("gap", "0px");

			Button editButton = GridUtils.createEditButton(item, Crud.EditMode.EXISTING_ITEM,
					i -> edit(i, Crud.EditMode.EXISTING_ITEM));
			actionLayout.add(editButton);
			return actionLayout;
		});
	}

	public void editAndDeactiveActionsColumn(Consumer<E> editAction, Consumer<E> deactivateAction) {
		this.getGrid().addComponentColumn(entity -> {
			HorizontalLayout actions = new HorizontalLayout();

			Button editButton = GridUtils.createEditButton(editAction, entity);
			actions.add(editButton);

			Button deactivateButton = GridUtils.createDeactivateButton(deactivateAction, entity);
			actions.add(deactivateButton);

			return actions;
		}).setKey(UcmdbConstant.DEFAULT_ACTION_KEY).setHeader("");
	}

	public QuerydslFilters getFilters() {
		return filters;
	}

	public void setFilter(Predicate p) {
		dataProvider.setFilter(p);
		dataProvider.refreshAll();
	}

	
	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	protected void addVersionFilter(StringPath versionId) {
		String selectedVersion = UcmdbConstantUtils.getSelectedVersionId();
		if (selectedVersion != null) {
			Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion));
			setFilter(p);
			dataProvider.refreshAll();
		}

	}

	public String getSelectedVersionId() {
		return UcmdbConstantUtils.getSelectedVersionId();
	}

	@Override
	protected void onSaveFail(E entity, String message) {
		showErrorNotification(SAVED_ERROR + " " + message);
	}

	@Override
	protected Button addToolbarButton(Button button) {
		newbutton = button;
		if (!isAccessGranted(newbutton))
			newbutton.setEnabled(false);

		return super.addToolbarButton(newbutton);
	}
	
	protected void addToolBarComponent(Component component) {
		newComponent = component;
		if(!isAccessGranted(component))
			newComponent.setVisible(false);
		super.addToolbarComponent(newComponent);
	}
	
	public void addDeleteColumn(BiConsumer<E, ID> deleteAction) {
		this.getGrid().addComponentColumn(entity -> {
			Button deleteButton = new Button(new IronIcon("vaadin", "trash"));
			deleteButton.addThemeVariants(ButtonVariant.LUMO_ERROR, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_LARGE);
			deleteButton.getElement().setAttribute("title", "Edit Element");
			deleteButton.addClickListener(e -> {
				deleteAction.accept(entity, entity.getId());
			});

			return deleteButton;
		}).setKey(DEFAULT_DELETE_KEY).setHeader("");

	}

	protected void deleteItem(E entity, EntityService<E, ID> service) {
		Dialog deleteDialog = new Dialog();
		deleteDialog.setDraggable(true);
		deleteDialog.setCloseOnEsc(true);
		deleteDialog.setResizable(true);

		H4 title = new H4(DELETE_ITEM);

		Span confirmMessage = new Span(DELETE_CONFIRM_MESSAGE);

		Button cancel = new Button(CANCEL_BTN, event -> {
			deleteDialog.close();
		});

		Button confirm = new Button(DELETE_BTN, event -> {
			service.delete(entity);
			getGrid().getDataProvider().refreshAll();
			deleteDialog.close();
			// deleteNotification();
		});

		confirm.addThemeVariants(ButtonVariant.LUMO_ERROR);

		HorizontalLayout layout = new HorizontalLayout(cancel, confirm);
		layout.setJustifyContentMode(JustifyContentMode.END);

		deleteDialog.add(title, new Paragraph(), confirmMessage, new Paragraph(), layout);
		deleteDialog.open();
	}

	public void addDeleteColumn(Consumer<E> deleteAction) {
		this.getGrid().addComponentColumn(element -> {
			HorizontalLayout actions = new HorizontalLayout();
			actions.setPadding(false);
			actions.setMargin(false);
			actions.getStyle().set("gap", "0px");
			IronIcon trashIcon = new IronIcon(ImageConstant.VAADIN, ImageConstant.TRASH_ICON);
			Button deleteButton = new Button(trashIcon);
			deleteButton.addThemeVariants(ButtonVariant.LUMO_ERROR, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_SMALL);
			deleteButton.getElement().setAttribute("title", getTranslation("ucmdb.view.delete.element"));

			if (!SecurityUtils.isAccessGranted(deletePermission))
				deleteButton.setEnabled(false);
			else
				deleteButton.setEnabled(true);

			deleteButton.addClickListener(event -> {
				Dialog confirmDialog = DialogUtils.createConfirmDialog(DELETE_ITEM, DELETE_CONFIRM_MESSAGE,
						(e) -> deleteAction.accept(element));
				confirmDialog.open();

			});

			actions.add(deleteButton);
			return actions;
		}).setKey(UcmdbConstant.DEFAULT_ACTION_KEY).setHeader("");

	}

	public void exportItem(String actionEnum) {
		if (!SecurityUtils.isAccessGranted(actionEnum)) {
			HorizontalLayout h_ = new HorizontalLayout(
					getExportCsvAnchor(),getExportAllCsvAnchor(),
					getExportGeojsonAnchor(),getOpenPropertiesBtn(),
					getExportShapeAnchor());
			h_.setEnabled(false);
		}
	}
	
	protected void addCrudEditColumn(Consumer<E> editAction, Consumer<E> deactivateAction, Consumer<E> deleteAction,
			boolean showActivateButton) {
		getGrid().addComponentColumn(item -> {
			HorizontalLayout actionLayout = new HorizontalLayout();
			actionLayout.setPadding(false);
			actionLayout.setMargin(false);
			actionLayout.getStyle().set("gap", "0px");

			Button deleteButton = GridUtils.createDeleteButton(deleteAction, item);
			Button editButton = GridUtils.createEditButton(editAction, item);

			actionLayout.add(editButton, deleteButton);

			if (showActivateButton) {
				Button activateButton = GridUtils.createDeactivateButton(deactivateAction, item);
				actionLayout.add(activateButton);
			}
			return actionLayout;
		});
	}

	public void addItem(String actionEnum) {
		if (!SecurityUtils.isAccessGranted(actionEnum))
			addNewItemButton().setEnabled(false);
		else
			addNewItemButton();
	}

	protected boolean canActivate() {
		return true;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		if (!canActivate())
			event.rerouteTo(PermissionDeniedView.class);
	}

	@Override
	protected void setupGrid() {
		super.setupGrid();
		addButtons();
		this.exportMenu.setExportedColumns(columns);
	}

	protected Button addImportCsvButton(Class<? extends ImportCsvContainer<E>> csvContainer) {
		Button importCsv = new Button("Import");
		importCsv.addClickListener(event -> UcmdbUIUtils.navigate(csvContainer));
		addToolbarButton(importCsv);

		if (importPermission != null) {
			if (!SecurityUtils.isAccessGranted(importPermission))
				importCsv.setEnabled(false);
			else
				importCsv.setEnabled(true);
		}

		return importCsv;
	}

	protected Component addImportCsvComponent(Class<? extends ImportCsvContainer<?>> csvContainer,
			Class<? extends ImportCsvContainer<?>> logicalCsvContainer) {
		TextField filterText = new TextField();
		Grid<Command> grid = new Grid<>(Command.class, false);

		MenuBar importMenu = new MenuBar();
		importMenu.addClassName("importLogicalConfigurationCsv");

		MenuItem importMenuItem = importMenu.addItem(IMPORT_MENU);
		SubMenu subMenu = importMenuItem.getSubMenu();

		String className = this.getClass()
				.getSimpleName()
				.replace("View", "")
				.replaceAll("([A-Z])", " $1").trim();

		MenuItem importCsvItem = subMenu.addItem(className, e -> {
			UcmdbUIUtils.navigate(PREFIX + csvContainer.getAnnotation(Route.class).value());
		});

		MenuItem importLogicalConfigItem = subMenu.addItem(LOGICAL_CONFIGURATION_IMPORT, click -> {

			grid.addClassName("command-grid");
			grid.addColumn(Command::getDisplayName).setHeader("Command Name").setAutoWidth(true).setSortable(true);
			grid.setSizeFull();

			Dialog dialog = new Dialog();
			dialog.setWidth("600px");
			dialog.setHeight("500px");

			filterText.setPlaceholder("Filter by name...");
			filterText.setClearButtonVisible(true);
			filterText.setValueChangeMode(ValueChangeMode.LAZY);
			filterText.addValueChangeListener(ev -> {
				grid.setItems(UcmdbServiceProvider.getInstance().getCommandService().findAll(filterText.getValue()));
			});

			Button selectBtn = new Button("Select", ev -> {
				Command selected = grid.asSingleSelect().getValue();
				if (selected != null) {
					String route = PREFIX + logicalCsvContainer.getAnnotation(Route.class).value();
					QueryParameters params = new QueryParameters(
							Collections.singletonMap("commandId", Collections.singletonList(selected.getId())));
					UcmdbUIUtils.navigate(route, params);
					dialog.close();
				} else {
					Notification.show(COMMAND_SELECTED, 3000, Notification.Position.MIDDLE);
				}
			});

			dialog.add(new HorizontalLayout(filterText, selectBtn));
			dialog.add(grid);

			grid.setItems(UcmdbServiceProvider.getInstance().getCommandService().findAll());

			dialog.open();
		});

		if (importPermission != null && !SecurityUtils.isAccessGranted(importPermission)) {
			importMenuItem.setEnabled(false);
		}

		addToolbarComponent(importMenu);
		return importMenu;
	}


	public void addActionsPreferencesColumn(Consumer<E> editAction, Consumer<E> deleteAction,
			PossibleNodeType nodeType) {
		this.getGrid().addComponentColumn(entity -> {
			HorizontalLayout actions = new HorizontalLayout();

			Button editButton = GridUtils.createEditButton(editAction, entity);
			actions.add(editButton);

			if (nodeType != null) {
				if (!SecurityUtils.isAccessGranted(UcmdbActionConst.getPreferencesPermission(nodeType).get("update")))
					editButton.setEnabled(false);
				else
					editButton.setEnabled(true);
			}

			Button deleteButton = GridUtils.createDeleteButton(deleteAction, entity);
			actions.add(deleteButton);

			if (nodeType != null) {
				if (!SecurityUtils.isAccessGranted(UcmdbActionConst.getPreferencesPermission(nodeType).get("delete")))
					deleteButton.setEnabled(false);
				else
					deleteButton.setEnabled(true);
			}

			List<Button> additionalActions = getAdditionalActions(entity);
			for (Button button : additionalActions) {
				actions.add(button);
			}
			return actions;
		}).setKey(UcmdbConstant.DEFAULT_ACTION_KEY).setHeader("");
	}
	protected void addButtons() {
		addFullScreenBtn();

	}
	
	protected Component addImportCsvComponent(Class<? extends ImportCsvContainer<?>> csvContainer,
			Class<? extends ImportCsvContainer<?>> logicalCsvContainer,
			Class<? extends ImportCsvContainer<?>> probeCsvContainer, String ... names) {
		TextField filterText = new TextField();
		Grid<Command> grid = new Grid<>(Command.class, false);

		MenuBar importMenu = new MenuBar();
		importMenu.addClassName("importLogicalConfigurationCsv");

		MenuItem importMenuItem = importMenu.addItem(IMPORT_MENU);
		SubMenu subMenu = importMenuItem.getSubMenu();

		String className = this.getClass().getSimpleName().replace("View", "").replaceAll("([A-Z])", " $1").trim();

		MenuItem importCsvItem = subMenu.addItem(className, e -> {
			UcmdbUIUtils.navigate(PREFIX + csvContainer.getAnnotation(Route.class).value());
		});

		MenuItem importLogicalConfigItem = subMenu.addItem(names[0], click -> {

			grid.addClassName("command-grid");
			grid.addColumn(Command::getDisplayName).setHeader("Command Name").setAutoWidth(true).setSortable(true);
			grid.setSizeFull();

			Dialog dialog = new Dialog();
			dialog.setWidth("600px");
			dialog.setHeight("500px");

			filterText.setPlaceholder("Filter by name...");
			filterText.setClearButtonVisible(true);
			filterText.setValueChangeMode(ValueChangeMode.LAZY);
			filterText.addValueChangeListener(ev -> {
				grid.setItems(UcmdbServiceProvider.getInstance().getCommandService().findAll(filterText.getValue()));
			});

			Button selectBtn = new Button("Select", ev -> {
				Command selected = grid.asSingleSelect().getValue();
				if (selected != null) {
					String route = PREFIX + logicalCsvContainer.getAnnotation(Route.class).value();
					QueryParameters params = new QueryParameters(
							Collections.singletonMap("commandId", Collections.singletonList(selected.getId())));
					UcmdbUIUtils.navigate(route, params);
					dialog.close();
				} else {
					Notification.show(COMMAND_SELECTED, 3000, Notification.Position.MIDDLE);
				}
			});

			dialog.add(new HorizontalLayout(filterText, selectBtn));
			dialog.add(grid);

			grid.setItems(UcmdbServiceProvider.getInstance().getCommandService().findAll());

			dialog.open();
		});

		MenuItem importCsvProbe = subMenu.addItem(names[1], e -> {
			UcmdbUIUtils.navigate(PREFIX + probeCsvContainer.getAnnotation(Route.class).value());
		});

		if (importPermission != null && !SecurityUtils.isAccessGranted(importPermission))
			importMenuItem.setEnabled(false);

		addToolbarComponent(importMenu);
		return importMenu;
	}
	
	protected Component addImportCsvComponent_(Class<? extends ImportCsvContainer<?>> csvContainer,
			Class<? extends ImportCsvContainer<?>> csvContainer_, String secondVariable) {
		TextField filterText = new TextField();

		importMenu = new MenuBar();
		importMenu.addClassName("importLogicalConfigurationCsv");

		MenuItem importMenuItem = importMenu.addItem(IMPORT_MENU);
		SubMenu subMenu = importMenuItem.getSubMenu();

		String className = this.getClass().getSimpleName().replace("View", "").replace("Inv", "").replaceAll("([A-Z])", " $1").trim();

		MenuItem importCsvItem = subMenu.addItem(className, e -> {
			UcmdbUIUtils.navigate(PREFIX + csvContainer.getAnnotation(Route.class).value());
		});
		
		MenuItem importCsvEricsson = subMenu.addItem(secondVariable, e -> {
			UcmdbUIUtils.navigate(PREFIX + csvContainer_.getAnnotation(Route.class).value());
		});

		if (importPermission != null && !SecurityUtils.isAccessGranted(importPermission))
			importMenuItem.setEnabled(false);

		addToolbarComponent(importMenu);
		return importMenu;
	}
	
	protected Component addImportCsvComponent_(Component component,
			Class<? extends ImportCsvContainer<?>> csvContainer_, String secondVariable) {
		TextField filterText = new TextField();

		MenuBar importMenu = new MenuBar();
		importMenu.addClassName("importLogicalConfigurationCsv");

		MenuItem importMenuItem = importMenu.addItem(IMPORT_MENU);
		SubMenu subMenu = importMenuItem.getSubMenu();

		String className = this.getClass().getSimpleName().replace("View", "").replaceAll("([A-Z])", " $1").trim();

		MenuItem importCsvItem = subMenu.addItem(component);
		
		MenuItem importCsvEricsson = subMenu.addItem(secondVariable, e -> {
			UcmdbUIUtils.navigate(PREFIX + csvContainer_.getAnnotation(Route.class).value());
		});

		if (importPermission != null && !SecurityUtils.isAccessGranted(importPermission))
			importMenuItem.setEnabled(false);

		addToolbarComponent(importMenu);
		return importMenu;
	}
	
	protected Component addImportCsvButtons(Class<? extends ImportCsvContainer<E>> csvContainer,String csvContainerName,Class<? extends ImportCsvContainer<E>> csvContainer1,String csvContainerName1) {
		MenuBar importMenu = new MenuBar();
		importMenu.addClassName("importVlanInterfaceCsv");

		MenuItem importMenuItem = importMenu.addItem(IMPORT_MENU);
		SubMenu subMenu = importMenuItem.getSubMenu();
		
		MenuItem importCsvItem = subMenu.addItem(csvContainerName, e -> {
			UcmdbUIUtils.navigate(PREFIX + csvContainer.getAnnotation(Route.class).value());
		});
		
		MenuItem importCsvItem1 = subMenu.addItem(csvContainerName1, e -> {
			UcmdbUIUtils.navigate(PREFIX +csvContainer1.getAnnotation(Route.class).value());
		});
		
	/*	Button importCsv = new Button("Import");
		importCsv.addClickListener(event -> UcmdbUIUtils.navigate(csvContainer));
		addToolbarButton(importCsv);
*/
		if (importPermission != null && !SecurityUtils.isAccessGranted(importPermission))
			importMenuItem.setEnabled(false);

		addToolbarComponent(importMenu);

		return importMenu;
	}
	/*@Override
	protected void onAttach(AttachEvent attachEvent) {
		super.onAttach(attachEvent);
	}*/
	/*@Override
	protected void onAttach(AttachEvent attachEvent) {
		super.onAttach(attachEvent);
	}*/
	public Boolean isReadOnly() {
		return isReadOnly ;
	}
	public MenuBar getImportMenu() {
		return importMenu;
	}

}
