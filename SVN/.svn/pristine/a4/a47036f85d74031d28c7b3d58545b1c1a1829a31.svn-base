package com.nettom.ace.ucmdb.ui.explorer.views;

import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.checkbox.CheckboxGroup;
import com.vaadin.flow.component.checkbox.CheckboxGroupVariant;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.Scroller;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.data.provider.Query;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;

import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class GenericCopyConfigDialog<T> extends Dialog {

    private static final long serialVersionUID = 1L;
    private static final String I18N_CONFIRM = "ucmdb.copy.dialog.confirm";
    private static final String I18N_CANCEL = "ucmdb.copy.dialog.cancel";

    private final CheckboxGroup<T> checkboxGroup;
    private final ConfigurableFilterDataProvider<T, Void, String> filterDataProvider;

    public GenericCopyConfigDialog(
            String title,
            DataProvider<T, String> dataProvider,
            ItemLabelGenerator<T> labelGenerator,
            Consumer<Set<T>> onSave) {

         setWidth("600px");
    	setDraggable(true);
        setResizable(true);

        /* ---------- Header ---------- */
        H3 headerTitle = new H3(title);
        headerTitle.addClassName("header-title");

        /* ---------- Data provider ---------- */
        this.filterDataProvider = dataProvider.withConfigurableFilter();

        /* ---------- Search field ---------- */
        TextField searchField = new TextField();
        searchField.setPlaceholder("Search by name...");
        searchField.setWidthFull();
        searchField.setClearButtonVisible(true);
        searchField.setPrefixComponent(VaadinIcon.SEARCH.create());
        searchField.setValueChangeMode(ValueChangeMode.LAZY);
        searchField.addValueChangeListener(e -> filterDataProvider.setFilter(e.getValue()));

        /* ---------- Checkbox group ---------- */
        checkboxGroup = new CheckboxGroup<>();
        checkboxGroup.setDataProvider(filterDataProvider);
        checkboxGroup.setItemLabelGenerator(labelGenerator);
        checkboxGroup.addThemeVariants(CheckboxGroupVariant.LUMO_VERTICAL);

        /* ---------- Select all ---------- */
        Checkbox selectAllCheckbox = new Checkbox("Select All");
        selectAllCheckbox.addValueChangeListener(event -> {
            if (event.getValue()) {
                Set<T> allItems = filterDataProvider
                        .fetch(new Query<>())
                        .collect(Collectors.toSet());
                checkboxGroup.setValue(allItems);
            } else {
                checkboxGroup.deselectAll();
            }
        });

        /* ---------- Checkbox container ---------- */
        VerticalLayout checkboxContainer = new VerticalLayout(checkboxGroup);
        checkboxContainer.setPadding(false);
        checkboxContainer.setSpacing(false);
        checkboxContainer.getStyle().set("min-height", "200px");

        /* ---------- Scroller ---------- */
        Scroller scroller = new Scroller(checkboxContainer);
        scroller.addClassName("checkbox-scroller");
        scroller.setHeight("300px"); // Taille fixe pour forcer le scroll
        scroller.setWidthFull();

        /* ---------- Body ---------- */
        VerticalLayout body = new VerticalLayout(searchField, selectAllCheckbox, scroller);
        body.addClassName("dialog-body");
        body.setPadding(false);
        body.setFlexGrow(1, scroller);

        /* ---------- Footer ---------- */
        Button saveBtn = new Button(UcmdbI18nManager.getText(I18N_CONFIRM), VaadinIcon.COPY.create(), e -> {
            onSave.accept(checkboxGroup.getValue());
            close();
        });
        saveBtn.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

        Button cancelBtn = new Button(UcmdbI18nManager.getText(I18N_CANCEL), e -> close());
        cancelBtn.addThemeVariants(ButtonVariant.LUMO_TERTIARY);

        HorizontalLayout footerLayout = new HorizontalLayout(cancelBtn, saveBtn);
        footerLayout.addClassName("dialog-footer");
        footerLayout.setWidthFull();
        footerLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.END);

        /* ---------- Main layout ---------- */
        VerticalLayout mainLayout = new VerticalLayout(headerTitle, body, footerLayout);
        mainLayout.setSizeFull();
        mainLayout.setPadding(true);
        mainLayout.setSpacing(true);
        mainLayout.setFlexGrow(1, body);

        add(mainLayout);
    }
}