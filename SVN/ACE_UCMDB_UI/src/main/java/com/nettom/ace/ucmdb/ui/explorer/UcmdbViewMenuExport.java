package com.nettom.ace.ucmdb.ui.explorer;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Base64;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import org.springframework.data.domain.Sort;
import org.vaadin.gatanaso.MultiselectComboBox;

import com.mobinets.nep.client.backend.querydsl.QPathCollector;
import com.mobinets.nep.client.backend.service.FiltrableEntityService;
import com.mobinets.nep.client.model.common.PersistentEntity;
import com.mobinets.nep.vaadin.custom.ui.crud.CrudUtils;
import com.mobinets.nep.vaadin.custom.ui.crud.CrudUtils.CrudColumn;
import com.nettom.ace.gis.spi.service.AbstractEntityFeatureService;
import com.nettom.ace.gis.support.geojson.Feature;
import com.nettom.ace.gis.support.util.GeojsonFileUtils;
import com.nettom.ace.ucmdb.ui.core.UcmdbFilterableQuerydslDataProvider;
import com.querydsl.core.types.EntityPath;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Path;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.contextmenu.MenuItem;
import com.vaadin.flow.component.contextmenu.SubMenu;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.menubar.MenuBar;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.FlexComponent.JustifyContentMode;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.page.PendingJavaScriptResult;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;

/*
 * @author Tbah
 * 
 * */
public class UcmdbViewMenuExport<E extends PersistentEntity<ID>, ID> {

    private static final String NOTIFICATION = "Save file";
	private static final String EXPORT_TO = "Export To";
	private static final String SELECTED_PROPERTIES = "Selected properties";
	private static final String SHAPE = "shape";
	private static final String EXPORT_CSV = "Export CSV";
	private static final String EXPORT_GEOJSON = "Export GeoJSON";
	private static final String EXPORT_SHAPEFILE = "Export Shapefile";
	private static final String EXPORT = "Export";
	private static final String FILE_NAME = "File name";
	private static final String UNSUPPORTED_EXPORT_TYPE = "Unsupported export type";
	private static final String SEPARATOR = "Separator";
	private static final String PARTIAL_EXPORT = "Partial export";
	private static final String SELECT_PROPERTIES = "Select properties";
    
    private final Class<E> beanType;
    private final EntityPath<E> entityPath;
    private final FiltrableEntityService<E> service;
    private AbstractEntityFeatureService<?> abstractEntityFeatureService;
    private Supplier<Grid<E>> gridSupplier;
    private static final String BUTTON_HEIGHT = "25px";
    private static final String BUTTON_MIN_WIDTH = "110px";
    List<CrudColumn> columns;
    public UcmdbViewMenuExport(Class<E> beanType, EntityPath<E> entityPath, 
                              FiltrableEntityService<E> service) {
        this.beanType = beanType;
        this.entityPath = entityPath;
        this.service = service;
    }
    
    public void setAbstractEntityFeatureService(AbstractEntityFeatureService<?> abstractEntityFeatureService) {
        this.abstractEntityFeatureService = abstractEntityFeatureService;
    }

    public Component createExportMenu() {
        MenuBar menuBar = new MenuBar();
        MenuItem exportMenuItem = menuBar.addItem(EXPORT_TO);
        
        // Remove spacing on parent MenuItem
        exportMenuItem.getElement().getStyle().set("margin", "0");
        exportMenuItem.getElement().getStyle().set("padding", "0");

        SubMenu exportMenu = exportMenuItem.getSubMenu();

        // Create a VerticalLayout to contain all the components
        VerticalLayout menuLayout = new VerticalLayout();
        menuLayout.setSpacing(false);
        menuLayout.setPadding(false);
        menuLayout.getStyle().set("margin", "0");
        menuLayout.getStyle().set("padding", "0");
        
        // Add export buttons
        addMenuComponent(menuLayout, createExportButtonWithDialog(ExportType.CSV));
        addMenuComponent(menuLayout, createExportButtonWithDialog(ExportType.SHAPE));
        addMenuComponent(menuLayout, createExportButtonWithDialog(ExportType.GEOJSON));

        // Add the layout in the SubMenu
        exportMenu.add(menuLayout);
        
        return menuBar;
    }

    private void addMenuComponent(VerticalLayout layout, Component component) {
        if (component instanceof Button) {
            ((Button) component).getStyle()
                .set("background", "transparent")
                .set("box-shadow", "none")
                .set("border", "none")
                .set("color", "inherit")
                .set("cursor", "pointer")
                .set("padding", "0")
                .set("margin", "0")
                .set("width", "auto")
                .set("display", "inline-block");
        }
        layout.add(component);
    }

    // Export data generation methods
    public InputStream generateShapeData(AbstractEntityFeatureService<?> embededLatLngGeometryFeatureService, String baseName) {
        Expression<?>[] publishedEntityProperties = QPathCollector
            .detectPathList(embededLatLngGeometryFeatureService.getEntityViewPath())
            .toArray(new Expression<?>[0]);

        Collection<Feature> features = embededLatLngGeometryFeatureService
            .findFullFeatures(0, Integer.MAX_VALUE, Sort.unsorted(), null, publishedEntityProperties);

        return ShapeFileUtils.toInputStream(features, baseName);
    }
    
    public InputStream generateGeojsonData(AbstractEntityFeatureService<?> embededLatLngGeometryFeatureService) {
        Expression<?>[] publishedEntityProperties = QPathCollector.detectPathList(embededLatLngGeometryFeatureService.getEntityViewPath()).toArray(new Expression<?>[0]);
        List<Feature> features = embededLatLngGeometryFeatureService.findFullFeatures(0, Integer.MAX_VALUE, Sort.unsorted(), null, publishedEntityProperties);
        return GeojsonFileUtils.toInputStream(features);
    }
    
    public InputStream generatePartialGeojsonData(
            AbstractEntityFeatureService<?> embededLatLngGeometryFeatureService,
            Set<Expression<?>> selectedProperties) {

        Expression<?>[] propertiesToExport = selectedProperties.toArray(new Expression<?>[0]);

        List<Feature> features = embededLatLngGeometryFeatureService.findFullFeatures(
                0,
                Integer.MAX_VALUE,
                Sort.unsorted(),
                null,
                propertiesToExport
        );

        return GeojsonFileUtils.toInputStream(features);
    }

    private Component createExportButtonWithDialog(ExportType type) {
        String buttonLabel = type.name();
        Button exportBtn = new Button(buttonLabel);

        exportBtn.getStyle()
            .set("background", "transparent")
            .set("box-shadow", "none")
            .set("border", "none")
            .set("color", "inherit")
            .set("cursor", "pointer")
            .set("padding", "0");
        
        exportBtn.addClickListener(click -> {
            Dialog dialog = new Dialog();
            dialog.setWidth("500px");

            VerticalLayout mainLayout = new VerticalLayout();
            mainLayout.setPadding(false);
            mainLayout.setSpacing(false);
       

            // Title
            String titleText = getExportTitle(type);
            H3 title = new H3(titleText);
            title.getStyle()
                .set("margin", "0")
                .set("padding", "var(--lumo-space-m)")
                .set("padding-bottom", "var(--lumo-space-s)");
                
            VerticalLayout contentLayout = new VerticalLayout();
            contentLayout.setPadding(true);
            contentLayout.setSpacing(true);
            contentLayout.setWidthFull();
            
            Button exportButton = new Button("Export");
            exportButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
            
            Button cancelButton = new Button("Cancel", e -> dialog.close());
            cancelButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY, ButtonVariant.LUMO_ERROR);
            
            Component typeSpecificLayout = createTypeSpecificLayout(type, dialog, exportButton);
            
            contentLayout.add(title, typeSpecificLayout);
           
            HorizontalLayout buttonsLayout = createStyledButtonsLayout(exportButton, cancelButton);
            buttonsLayout.setWidthFull(); 
            buttonsLayout.setJustifyContentMode(JustifyContentMode.END);
            buttonsLayout.getStyle()
                .set("padding", "var(--lumo-space-m)")
                .set("padding-top", "var(--lumo-space-s)");
           
            mainLayout.add(contentLayout, buttonsLayout);
            dialog.add(mainLayout);
            dialog.open();
        });

        return exportBtn;
    }

    private HorizontalLayout createStyledButtonsLayout(Button primaryButton, Button secondaryButton) {
        HorizontalLayout buttonsLayout = new HorizontalLayout(secondaryButton, primaryButton);
        buttonsLayout.setSpacing(true); 
        buttonsLayout.setJustifyContentMode(JustifyContentMode.END); 
      
        
        primaryButton.getStyle()
            .set("height", BUTTON_HEIGHT)
            .set("min-width", BUTTON_MIN_WIDTH);
        
        secondaryButton.getStyle()
            .set("height", BUTTON_HEIGHT)
            .set("min-width", BUTTON_MIN_WIDTH);
        
        return buttonsLayout;
    }
    private String getExportTitle(ExportType type) {
        switch (type) {
            case CSV: return EXPORT_CSV;
            case GEOJSON: return EXPORT_GEOJSON;
            case SHAPE: return EXPORT_SHAPEFILE;
            default: return EXPORT;
        }
    }

    private Component createTypeSpecificLayout(ExportType type, Dialog dialog, Button exportButton) {
        TextField filenameField = new TextField(FILE_NAME);

        switch (type) {
            case CSV:
                return createCSVLayout(filenameField, dialog, exportButton);
            case GEOJSON:
                return createGeoJSONLayout(filenameField, dialog, exportButton);
            case SHAPE:
                return createShapeLayout(filenameField, dialog, exportButton);
            default:
                return new Span(UNSUPPORTED_EXPORT_TYPE);
        }
    }

    private Component createCSVLayout(TextField filenameField, Dialog dialog, Button exportButton) {
        filenameField.setValue("export.csv");
        ComboBox<String> separatorCombo = new ComboBox<>(SEPARATOR);
        separatorCombo.setItems(",", ";", "|");
        separatorCombo.setValue(",");
        Checkbox allCheckbox = new Checkbox("All CSV");

        HorizontalLayout csvTopLayout = new HorizontalLayout(filenameField, separatorCombo, allCheckbox);
        csvTopLayout.setAlignItems(com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment.CENTER);
        csvTopLayout.setSpacing(true);
        allCheckbox.getStyle().set("margin-top", "0px");

        exportButton.addClickListener(e -> {
            boolean exportAll = allCheckbox.getValue();
            String filename = validateFilename(filenameField.getValue(), ExportType.CSV);
            if (filename == null) return;

            if (exportAll) {
                exportAllCSV(filename, separatorCombo.getValue(), dialog);
            } else {
                exportSingleCSV(filename, separatorCombo.getValue(), dialog);
            }
        });

        return csvTopLayout;
    }

    private Component createGeoJSONLayout(TextField filenameField, Dialog dialog, Button exportButton) {
        filenameField.setValue("export.geojson");
        Checkbox partialCheckbox = new Checkbox(PARTIAL_EXPORT);

        MultiselectComboBox<Expression<?>> propertiesCombo = new MultiselectComboBox<>(SELECT_PROPERTIES);
        if (abstractEntityFeatureService != null && abstractEntityFeatureService.getEntityViewPath() != null) {
            List<Path<?>> paths = QPathCollector.detectPathList(abstractEntityFeatureService.getEntityViewPath());
            propertiesCombo.setItems(paths.stream().map(p -> (Expression<?>) p).collect(Collectors.toList()));
            propertiesCombo.setItemLabelGenerator(expr ->
                    expr instanceof Path ? ((Path<?>) expr).getMetadata().getName() : expr.toString()
            );
        }

        TextArea selectedPropsArea = new TextArea(SELECTED_PROPERTIES);
        selectedPropsArea.setWidthFull();
        selectedPropsArea.setHeight("200px");
        selectedPropsArea.setReadOnly(true);

        propertiesCombo.addValueChangeListener(event -> {
            String joinedNames = event.getValue().stream()
                    .filter(p -> p instanceof Path)
                    .map(p -> ((Path<?>) p).getMetadata().getName())
                    .collect(Collectors.joining(", "));
            selectedPropsArea.setValue(joinedNames);
        });

        VerticalLayout partialLayout = new VerticalLayout(propertiesCombo, selectedPropsArea);
        partialLayout.setVisible(false);
        partialCheckbox.addValueChangeListener(e -> partialLayout.setVisible(e.getValue()));
        
        HorizontalLayout horizontalLayout = new HorizontalLayout(filenameField, partialCheckbox);
        horizontalLayout.setAlignItems(com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment.CENTER);
        partialCheckbox.getStyle().set("margin-top", "0px");

        VerticalLayout geoLayout = new VerticalLayout(horizontalLayout, partialLayout);
        geoLayout.setSpacing(true);

        exportButton.addClickListener(e -> {
            String filename = validateFilename(filenameField.getValue(), ExportType.GEOJSON);
            if (filename == null) return;

            Supplier<InputStream> supplier;
            if (partialCheckbox.getValue()) {
                Set<Expression<?>> selectedProps = propertiesCombo.getValue();
                if (selectedProps.isEmpty()) return;
                supplier = () -> generatePartialGeojsonData(abstractEntityFeatureService, selectedProps);
            } else {
                supplier = () -> generateGeojsonData(abstractEntityFeatureService);
            }

            PendingJavaScriptResult result = saveFile(supplier, filename);
            if (result != null) {
                result.then(jsonResult -> {
                    dialog.close();
                    showNotification(NOTIFICATION + filename, "success");
                });
            }
        });

        return geoLayout;
    }

    private Component createShapeLayout(TextField filenameField, Dialog dialog, Button exportButton) {
        filenameField.setValue(SHAPE);

        exportButton.addClickListener(e -> {
            String filename = validateFilename(filenameField.getValue(), ExportType.SHAPE);
            if (filename == null) return;

            PendingJavaScriptResult result = saveFile(() -> generateShapeData(abstractEntityFeatureService, filenameField.getValue()), filename);
            if (result != null) {
                result.then(jsonResult -> {
                    dialog.close();
                    showNotification(NOTIFICATION + filename, "success");
                });
            }
        });

        return filenameField;
    }

    private void exportSingleCSV(String filename, String separator, Dialog dialog) {
        if (gridSupplier == null || gridSupplier.get() == null) {
            showNotification("Grid not available for CSV export", "error");
            return;
        }

        String validatedFilename = validateFilename(filename, ExportType.CSV);
        if (validatedFilename == null) return;

        try {
            Grid<E> grid = gridSupplier.get();
            Supplier<InputStream> supplier = () -> new UcmdbCSVFileBuilder<>(grid, () -> separator).build();
            PendingJavaScriptResult result = saveFile(supplier, validatedFilename);
            if (result != null) {
                result.then(jsonResult -> {
                    dialog.close();
                    showNotification(NOTIFICATION + validatedFilename, "success");
                });
            }
        } catch (Exception ex) {
            showNotification("Error during CSV export: " + ex.getMessage(), "error");
        }
    }

    private void exportAllCSV(String filename, String separator, Dialog dialog) {
        try {
            Grid<E> fullGrid = buildFullGrid();
            Supplier<InputStream> supplier = () -> new UcmdbCSVFileBuilder<>(fullGrid, () -> separator).build();
            PendingJavaScriptResult result = saveFile(supplier, filename);
            if (result != null) {
                result.then(jsonResult -> {
                    dialog.close();
                    showNotification("Export all completed : " + filename, "success");
                });
            }
        } catch (Exception ex) {
            showNotification("Error during CSV All export: " + ex.getMessage(), "error");
        }
    }

    private Grid<E> buildFullGrid() {
        List<CrudColumn> columns = CrudUtils.detectAllColumns(beanType).stream()
                .filter(c -> !c.idColumn)
                .filter(c -> c.visible)
                .collect(Collectors.toList());
		if (columns != null ) {
			columns.addAll(this.columns) ;
		}
        
		Grid<E> fullGrid = new Grid<>(beanType);

        fullGrid.setColumns(
                columns.stream().map(c -> c.propertyName).toArray(String[]::new)
        );

        for (CrudColumn c : columns) {
            fullGrid.getColumnByKey(c.propertyName)
                    .setHeader(c.displayName)
                    .setAutoWidth(true);
            
        }

        fullGrid.setDataProvider(new UcmdbFilterableQuerydslDataProvider<>(this.entityPath, service));
        return fullGrid;
    }


    public void setGridSupplier(Supplier<Grid<E>> gridSupplier) {
        this.gridSupplier = gridSupplier;
    }
    private String validateFilename(String filename, ExportType type) {
        if (filename == null || filename.trim().isEmpty()) {
            Notification.show("File name is required.", 3000, Notification.Position.MIDDLE);
            return null;
        }

        String extension;
        switch (type) {
            case CSV:
                extension = ".csv";
                break;
            case GEOJSON:
            case PARTIAL_GEOJSON:
                extension = ".geojson";
                break;
            case SHAPE:
                extension = ".zip";
                break;
            default:
                extension = "";
        }

        if (!filename.toLowerCase().endsWith(extension)) {
            filename = filename + extension;
        }

        return filename;
    }

    private PendingJavaScriptResult saveFile(Supplier<InputStream> supplier, String filename) {
        try (InputStream input = supplier.get()) {
            byte[] fileData = toByteArray(input);
            String base64 = Base64.getEncoder().encodeToString(fileData);

            String mimeType;
            if (filename.toLowerCase().endsWith(".csv")) mimeType = "text/csv";
            else if (filename.toLowerCase().endsWith(".geojson")) mimeType = "application/json";
            else if (filename.toLowerCase().endsWith(".zip")) mimeType = "application/zip";
            else mimeType = "application/octet-stream";

            return UI.getCurrent().getPage().executeJs(
                "const fileData = Uint8Array.from(atob($0), c => c.charCodeAt(0));" +
                "async function saveFile(fileData, filename, mimeType) {" +
                "  try {" +
                "    if (!('showSaveFilePicker' in window)) throw new Error('Unsupported API');" +
                "    const options = { suggestedName: filename, types: [{ description: 'Export file', accept: { '*/*': ['.' + filename.split('.').pop()] } }] };" +
                "    const handle = await window.showSaveFilePicker(options);" +
                "    const writable = await handle.createWritable();" +
                "    const blob = new Blob([fileData], { type: mimeType });" +
                "    await writable.write(blob);" +
                "    await writable.close();" +
                "    return {success: true, filename: handle.name};" +
                "  } catch(error) {" +
                "    try {" +
                "      const blob = new Blob([fileData], { type: mimeType });" +
                "      const url = URL.createObjectURL(blob);" +
                "      const a = document.createElement('a'); a.href = url; a.download = filename;" +
                "      document.body.appendChild(a); a.click(); document.body.removeChild(a);" +
                "      URL.revokeObjectURL(url);" +
                "      return {success: true, filename: filename, fallback: true};" +
                "    } catch(fallbackError) {" +
                "      return {success: false, error: fallbackError.message};" +
                "    }" +
                "  }" +
                "}" +
                "saveFile(fileData, $1, $2);",
                base64, filename, mimeType
            );

        } catch (Exception ex) {
            showNotification("Error while exporting: " + ex.getMessage(), "error");
            return null;
        }
    }

    private static byte[] toByteArray(InputStream input) throws IOException {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        int nRead;
        byte[] data = new byte[16384];
        while ((nRead = input.read(data, 0, data.length)) != -1) {
            buffer.write(data, 0, nRead);
        }
        buffer.flush();
        return buffer.toByteArray();
    }

    public void showNotification(String message, String type) {
        Notification notification = new Notification();
        notification.setDuration(3000);

        Span text = new Span(message);
        if ("success".equals(type)) {
            text.getStyle().set("color", "green");
        } else if ("error".equals(type)) {
            text.getStyle().set("color", "red");
        }

        notification.add(text);
        notification.setPosition("success".equals(type) ? Notification.Position.TOP_CENTER : Notification.Position.TOP_END);
        notification.open();
    }

    public enum ExportType {
        CSV,
        GEOJSON,
        PARTIAL_GEOJSON,
        SHAPE
    }
    
	public void setExportedColumns(List<CrudColumn> columns) {
        this.columns = columns;
    }
	
	public Class<E> getBeanType() {
		return beanType;
	}
}