package com.nettom.ace.ucmdb.ui.utils;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.view.network.InvVpn;
import com.nettom.ace.ucmdb.ui.form.IpAddressField;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.HeaderRow;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.data.binder.Binder;

public class PeersIpAddressGrid extends VerticalLayout {

    private static final long serialVersionUID = 1L;

    private Grid<InvVpn> grid;
    private List<InvVpn> items = new ArrayList<>();
    private Binder<InvVpn> binder;
    private static final String DELETE = "Delete";
    private Button newButton;

    public PeersIpAddressGrid(String header, String title, List<String> ipList) {
        super();
        this.setWidthFull();

        grid = new Grid<>(InvVpn.class, false);
        grid.setHeightByRows(true);
        grid.setItems(items);
        grid.removeAllColumns();

        newButton = new Button("", VaadinIcon.PLUS.create(), event -> createRow());
        newButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

        grid.addComponentColumn(this::createDeleteButton).setWidth("50px").setFlexGrow(0).setHeader(newButton);
        grid.addComponentColumn(this::createIpAddressField).setHeader("IP Address").setFlexGrow(1);

        binder = new Binder<>(InvVpn.class);
        grid.getEditor().setBinder(binder);
        grid.getEditor().setBuffered(true);

        HeaderRow headerRow = grid.prependHeaderRow();
        headerRow.getCell(grid.getColumns().get(0)).setComponent(new H4(title));

        add(grid);

        if (ipList != null && !ipList.isEmpty()) {
            for (String ip : ipList) {
                InvVpn invVpn = new InvVpn();
                invVpn.setPeerIpAddress(ip.trim());
                items.add(invVpn);
            }
        }

        grid.getDataProvider().refreshAll();
    }

    private Component createIpAddressField(InvVpn invVpn) {
        IpAddressField ipAddressField = new IpAddressField();
        ipAddressField.setShowPrefix(false);
        ipAddressField.setWidthFull();
        ipAddressField.setValue(invVpn.getPeerIpAddress());

        ipAddressField.addValueChangeListener(event -> {
            String newValue = event.getValue();
            if (newValue != null && !newValue.trim().isEmpty()) {
                invVpn.setPeerIpAddress(newValue.trim());
            } else {
                invVpn.setPeerIpAddress("");
            }
        });

        return ipAddressField;
    }



    private Button createDeleteButton(InvVpn item) {
        Icon deleteIcon = VaadinIcon.TRASH.create();
        Button deleteButton = new Button(deleteIcon, click -> delete(item));
        deleteButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE, ButtonVariant.LUMO_ERROR);
        deleteButton.getElement().setAttribute("title", DELETE);
        return deleteButton;
    }

    private void delete(InvVpn item) {
        items.remove(item);
        grid.getDataProvider().refreshAll();
    }
    
    private void createRow() {
        InvVpn newRow = new InvVpn();
        createIpAddressField(newRow);
        items.add(newRow);
        grid.getDataProvider().refreshAll();
    }


    public Grid<InvVpn> getGrid() {
        return grid;
    }

    public void setGrid(Grid<InvVpn> grid) {
        this.grid = grid;
    }
}


