package com.nettom.ace.ucmdb.ui.explorer;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Collections;
import java.util.Optional;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.slf4j.LoggerFactory;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.data.binder.BeanPropertySet;
import com.vaadin.flow.data.binder.PropertyDefinition;
import com.vaadin.flow.data.binder.PropertySet;
import com.vaadin.flow.data.provider.DataCommunicator;
import com.vaadin.flow.data.provider.Query;

public abstract class UcmdbFileBuilder<T> {

    private static final String TMP_FILE_NAME = "tmp";

    protected File file;
    private Supplier<Grid<T>> gridSupplier;
    private Collection<Grid.Column> columns = Collections.emptyList();
    private PropertySet<T> propertySet;
    private boolean headerRowBuilt = false;

    private Class<?> beanClass; 

    UcmdbFileBuilder(Grid<T> grid) {
        this(() -> grid);
    }

    UcmdbFileBuilder(Supplier<Grid<T>> grid) {
        this.gridSupplier = grid;
    }

    /**
     * Detects exportable columns:
     * - Has a key
     * - The getter exists
     * - The getter has @PropertyUI(visible = true)
     */
    protected void detectColumns() {

        Grid<T> grid = gridSupplier.get();

        // Determine the bean class from a real item in the grid
        this.beanClass = grid.getDataProvider()
                .fetch(new Query<>())
                .findFirst()
                .map(Object::getClass)
                .orElseThrow(() -> new UcmdbExporterException("Unable to determine bean class"));

        //  Retrieve PropertySet via reflection
        try {
            Field field = Grid.class.getDeclaredField("propertySet");
            field.setAccessible(true);
            this.propertySet = (PropertySet<T>) field.get(grid);
        } catch (Exception e) {
            throw new UcmdbExporterException("Unable to access grid.propertySet", e);
        }

        // Keep ALL columns that have a key (even manual columns)
        this.columns = grid.getColumns().stream()
                .filter(c -> c.getKey() != null && !c.getKey().isEmpty())
                .filter(c -> !UcmdbConstant.DEFAULT_ACTION_KEY.equals(c.getKey()))
                .collect(Collectors.toList());


        if (columns.isEmpty()) {
            throw new UcmdbExporterException("Grid has no exportable columns (missing keys)");
        }

        columns.forEach(column -> {
            try {
                Method getter = getGetter(beanClass, column.getKey());
                PropertyUI annotation = getter.getAnnotation(PropertyUI.class);
                String name = (annotation != null && !annotation.displayName().isEmpty())
                        ? annotation.displayName()
                        : column.getKey();
                //System.out.println(" => " + name + " (" + column.getKey() + ")");
            } catch (Exception e) {
                //System.out.println(" => " + column.getKey());
            }
        });
        
        
    }


    //Checks if the column corresponds to a getter annotated @PropertyUI(visible=true)
    private boolean isExportable(Grid.Column column) {
        try {
            Method getter = getGetter(beanClass, column.getKey());
            PropertyUI annotation = getter.getAnnotation(PropertyUI.class);
            return annotation != null && annotation.visible();
        } catch (Exception e) {
            return false;
        }
    }

    private Method getGetter(Class<?> clazz, String key) throws NoSuchMethodException {
        String getterName = "get" + key.substring(0, 1).toUpperCase() + key.substring(1);
        return clazz.getMethod(getterName);
    }


    // -------------------------------------------------------------------------
    // BUILD PROCESS
    // -------------------------------------------------------------------------

    public InputStream build() {
        try {
            initTempFile();
            resetContent();
            buildFileContent();
            writeToFile();
            return new FileInputStream(file);
        } catch (Exception e) {
            throw new UcmdbExporterException("An error happened during exporting your Grid", e);
        }
    }

    private void initTempFile() throws IOException {
        if (file == null || file.delete()) {
            file = createTempFile();
        }
    }

    private void buildFileContent() {
        buildRows();
        buildFooter();
    }

    protected void resetContent() {
        detectColumns();
        headerRowBuilt = false;
    }

    // -------------------------------------------------------------------------
    // HEADER
    // -------------------------------------------------------------------------

    private void buildHeaderRow() {

        columns.forEach(column -> {

            String key = column.getKey();
            String header = key;

            // Try Vaadin header
            try {
                Method getHeaderText = column.getClass().getMethod("getHeaderText");
                Object value = getHeaderText.invoke(column);
                if (value instanceof String && !((String) value).isEmpty()) {
                    header = (String) value;
                }
            } catch (Exception ignore) {}

            // Try PropertySet caption
            Optional<PropertyDefinition<T, ?>> def =
                    (propertySet != null ? propertySet.getProperty(key) : Optional.empty());
            if (def.isPresent()) {
                header = def.get().getCaption();
            }

            // Try annotation @PropertyUI
            try {
                Method getter = getGetter(beanClass, key);
                PropertyUI ui = getter.getAnnotation(PropertyUI.class);
                if (ui != null && !ui.displayName().isEmpty()) {
                    header = ui.displayName();
                }
            } catch (Exception ignore) {}

            //check known constants
            switch (key) {
                case "INSERT_DATE_KEY":
                    header = UcmdbConstant.INSERT_DATE;
                    break;
                case "UPDATE_BY_KEY":
                    header = UcmdbConstant.UPDATED_BY;
                    break;
                case "INSERT_BY_KEY":
                    header = UcmdbConstant.INSERTED_BY;
                    break;
                case "CHANGE_DATE_KEY":
                    header = UcmdbConstant.UPDATE_DATE;
                    break;
                case "PROVISIONED_DATE_KEY":
                    header = UcmdbConstant.PROVISIONED_DATE;
                    break;
            }

            onNewCell();
            buildColumnHeaderCell(header);
        });

        headerRowBuilt = true;
    }


    void buildColumnHeaderCell(String header) {
    }


    // -------------------------------------------------------------------------
    // ROWS
    // -------------------------------------------------------------------------

    private void buildRows() {
        Grid<T> grid = gridSupplier.get();

        Object filter = null;
        try {
            Method method = DataCommunicator.class.getDeclaredMethod("getFilter");
            method.setAccessible(true);
            filter = method.invoke(grid.getDataCommunicator());
        } catch (Exception e) {
            LoggerFactory.getLogger(this.getClass()).error("Unable to get filter from DataCommunicator");
        }

        Query query = new Query(
                0,
                grid.getDataProvider().size(new Query(filter)),
                grid.getDataCommunicator().getBackEndSorting(),
                grid.getDataCommunicator().getInMemorySorting(),
                null
        );

        Stream<T> stream = getDataStream(query);

        stream.forEach(item -> {
            onNewRow();
            buildRow(item);
        });
    }


    private void buildRow(T item) {

        if (propertySet == null) {
            propertySet = (PropertySet<T>) BeanPropertySet.get(item.getClass());
        }

        if (!headerRowBuilt) {
            buildHeaderRow();
            onNewRow();
        }

        for (Grid.Column<T> column : columns) {
            Object value = "";

            // Try PropertySet (bean property)
            Optional<PropertyDefinition<T, ?>> def = propertySet.getProperty(column.getKey());
            if (def.isPresent()) {
                value = def.get().getGetter().apply(item);
            }

            // empty string
            onNewCell();
            buildCell(value);
        }
    }




    void onNewRow() {}
    void onNewCell() {}

    abstract void buildCell(Object value);

    void buildFooter() {}

    abstract String getFileExtension();
    abstract void writeToFile();


    private File createTempFile() throws IOException {
        return File.createTempFile(TMP_FILE_NAME, getFileExtension());
    }

    int getNumberOfColumns() {
        return columns.size();
    }

    private Stream<T> getDataStream(Query query) {
        Grid<T> grid = gridSupplier.get();
        Stream<T> stream = grid.getDataProvider().fetch(query);

        if (stream.isParallel()) {
            stream = stream.collect(Collectors.toList()).stream();
        }
        return stream;
    }
}
