package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.List;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfPort;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class CopperDistributionFrameMatrixView extends VerticalLayout {

    public CopperDistributionFrameMatrixView(String nodeObjectId) {
        setSizeFull();
        setPadding(true);
        setSpacing(false);
        
        Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
        String vId = (selectedVersion != null) ? selectedVersion.getIdVersion() : null;

        // 1. Récupération dynamique des colonnes
        int maxCols = UcmdbServices.getInstance().getUcmdbDataProvider().getMaxMdfColumns(nodeObjectId, vId);

        // 2. Initialisation de la Grid (Lazy Loading)
        Grid<Integer> grid = new Grid<>(Integer.class, false);
        grid.setHeightFull();
        grid.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchMdfMatrixDataProvider(vId, nodeObjectId));

        // Colonne Row Index
        grid.addColumn(i -> "Row " + i).setHeader("Row").setFrozen(true).setWidth("80px").setFlexGrow(0);

        // 3. Boucle sur les colonnes
        for (int c = 1; c <= maxCols; c++) {
            final int colIdx = c;
            grid.addComponentColumn((Integer rowIndex) -> {
                // Récupère TOUS les ports de la ligne actuelle (Batching)
                List<MdfPort> rowPorts = UcmdbServices.getInstance()
                        .getUcmdbDataProvider()
                        .getMdfPortsByRow(nodeObjectId, vId, rowIndex);

                // Filtrage en mémoire pour cette cellule précise
                Component cell = rowPorts.stream()
                        .filter(p -> p.getColumnIndex() == colIdx)
                        .findFirst()
                        .map(this::createPortComponent)
                        .orElse(new Div()); 
                
                return cell;
            }).setHeader(String.valueOf(c)).setTextAlign(ColumnTextAlign.CENTER).setAutoWidth(true);
        }
        add(grid);
    }

    private Component createPortComponent(MdfPort port) {
        Div slot = new Div();
        slot.addClassName("odf-port-slot"); // On réutilise la même classe CSS que l'ODF

        Div circles = new Div();
        circles.addClassName("circles-container");

        Span back = new Span("B");
        back.addClassNames("port-circle", "circle-back");
        if (port.getBackEndPortName() != null && !port.getBackEndPortName().isEmpty()) {
            back.addClassName("connected-back");
        }

        Span front = new Span("F");
        front.addClassNames("port-circle", "circle-front");
        if (port.getFrontEndPortName() != null && !port.getFrontEndPortName().isEmpty()) {
            front.addClassName("connected-front");
        }

        circles.add(back, front);
        
        Span label = new Span(port.getKey());
        label.addClassName("port-label");

        slot.add(circles, label);
        return slot;
    }
}