package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrame;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.checkbox.CheckboxGroup;
import com.vaadin.flow.component.checkbox.CheckboxGroupVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent.JustifyContentMode;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import java.util.*;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;

/**
 * Dialog réutilisable pour copier la configuration physique d'un élément vers plusieurs cibles.
 * Inspiré de l'ancien MdfConfigurationCopyPanel (Swing).
 */
public class CopyConfigurationDialog extends Dialog {

    private final InvFiberDistributionFrame source;
    private final List<InvFiberDistributionFrame> allTargets;
    private final BiConsumer<InvFiberDistributionFrame, Set<InvFiberDistributionFrame>> onSaveCallback;

    private CheckboxGroup<InvFiberDistributionFrame> targetsGroup;
    private Checkbox selectAll;

    public CopyConfigurationDialog(
            InvFiberDistributionFrame source,
            List<InvFiberDistributionFrame> targets,
            BiConsumer<InvFiberDistributionFrame, Set<InvFiberDistributionFrame>> onSave) {
        this.source = source;
        this.allTargets = new ArrayList<>(targets);
        this.onSaveCallback = onSave;

        initUI();
    }

    private void initUI() {
    	H3 dialogTitle = new H3("Copy Configuration From: " + source.getName());
        dialogTitle.getStyle()
            .set("margin", "0")
            .set("padding", "var(--lumo-space-m)")
            .set("background", "var(--lumo-contrast-5pct)")
            .set("border-bottom", "1px solid var(--lumo-contrast-10pct)");

        // Ajoute le titre comme premier enfant (ou utilise un layout header)
        VerticalLayout header = new VerticalLayout(dialogTitle);
        header.setPadding(false);
        header.setSpacing(false);
        header.getStyle().set("border-bottom", "1px solid var(--lumo-contrast-10pct)");        setWidth("650px");
        setHeight("720px");
        setResizable(true);
        setCloseOnEsc(true);
        setCloseOnOutsideClick(false);

        VerticalLayout content = new VerticalLayout();
        content.setPadding(true);
        content.setSpacing(true);

        // Titre stylé
        H3 title = new H3("Copy physical configuration from: " + source.getName());
        content.add(title);

        // Select All
        selectAll = new Checkbox("Select All");
        selectAll.addValueChangeListener(e -> {
            if (e.getValue()) {
                targetsGroup.setValue(new HashSet<>(allTargets));
            } else {
                targetsGroup.deselectAll();
            }
        });

        // Filtre rapide (comme QuickListFilterField)
        TextField filter = new TextField();
        filter.setPlaceholder("Type here to filter MDFs / ODFs...");
        filter.setWidthFull();
        filter.setClearButtonVisible(true);
        filter.setValueChangeMode(ValueChangeMode.EAGER);
        filter.addValueChangeListener(e -> applyFilter(e.getValue()));

        HorizontalLayout filterRow = new HorizontalLayout(selectAll, filter);
        filterRow.setWidthFull();
        filterRow.setAlignItems(Alignment.BASELINE);
        content.add(filterRow);

        // Liste des cibles avec checkboxes
        targetsGroup = new CheckboxGroup<>();
        targetsGroup.getElement().getStyle()
        .set("--vaadin-checkbox-label-left", "0")
        .set("padding-left", "0")
        .set("margin-left", "0");
     //   targetsGroup.addThemeVariants(CheckboxGroupVariant.LUMO_VERTICAL);
        targetsGroup.setItems(allTargets);
        targetsGroup.setItemLabelGenerator(t -> t.getName() + " (" + t.getObjectId() + ")");
        targetsGroup.setWidthFull();
        content.add(targetsGroup);
        content.setWidthFull();
        add(content);

        // Footer
        Button saveBtn = new Button("Save Changes", VaadinIcon.CHECK.create());
        saveBtn.addThemeVariants(ButtonVariant.LUMO_PRIMARY, ButtonVariant.LUMO_SUCCESS);
        saveBtn.addClickListener(e -> handleSave());

        Button cancelBtn = new Button("Cancel", VaadinIcon.CLOSE.create());
        cancelBtn.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
        cancelBtn.addClickListener(e -> close());

        HorizontalLayout footer = new HorizontalLayout(cancelBtn, saveBtn);
        footer.setJustifyContentMode(JustifyContentMode.END);
        footer.setWidthFull();
    }

    private void applyFilter(String filterText) {
        String filter = (filterText == null ? "" : filterText.trim().toLowerCase());
        if (filter.isEmpty()) {
            targetsGroup.setItems(allTargets);
        } else {
            List<InvFiberDistributionFrame> filtered = allTargets.stream()
                .filter(t -> t.getName().toLowerCase().contains(filter) ||
                             t.getObjectId().toLowerCase().contains(filter))
                .collect(Collectors.toList());
            targetsGroup.setItems(filtered);

            // Garder la sélection si possible
            Set<InvFiberDistributionFrame> current = new HashSet<>(targetsGroup.getValue());
            current.retainAll(filtered);
            targetsGroup.setValue(current);
        }
    }

    private void handleSave() {
        Set<InvFiberDistributionFrame> selected = targetsGroup.getValue();
        if (selected.isEmpty()) {
            Notification.show("Please select at least one target", 3000, Notification.Position.MIDDLE);
            return;
        }

        // Appeler le callback (qui fera l'appel backend)
        onSaveCallback.accept(source, selected);
        close();
    }
}