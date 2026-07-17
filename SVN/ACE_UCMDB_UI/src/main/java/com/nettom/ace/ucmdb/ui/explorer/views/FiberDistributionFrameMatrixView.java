package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.List;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.odf.OdfPort;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class FiberDistributionFrameMatrixView extends VerticalLayout {

    public FiberDistributionFrameMatrixView(String nodeObjectId) {
        setSizeFull();
        setPadding(false); // Padding réduit pour plus d'espace matrice
        
        Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
        String vId = (selectedVersion != null) ? selectedVersion.getIdVersion() : null;

        int maxCols = UcmdbServices.getInstance().getUcmdbDataProvider().getMaxColumns(nodeObjectId, vId);

        Grid<Integer> grid = new Grid<>(Integer.class, false);
        grid.setHeightFull();
        grid.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchOdfMatrixDataProvider(vId, nodeObjectId));

        // Colonne Index des lignes
        grid.addColumn(i -> i).setHeader("Row").setFrozen(true).setWidth("60px").setFlexGrow(0);

        // Génération des colonnes dynamiques
        for (int c = 1; c <= maxCols; c++) {
            final int colIdx = c;
            grid.addComponentColumn((Integer rowIndex) -> {
                // Chargement groupé par ligne pour la performance
                List<OdfPort> rowPorts = UcmdbServices.getInstance()
                        .getUcmdbDataProvider().getPortsByRow(nodeObjectId, vId, rowIndex);

                return rowPorts.stream()
                        .filter(p -> p.getColumnIndex() == colIdx)
                        .findFirst()
                        .map(this::createPortComponent)
                        .orElse(new Div()); 
            }).setHeader(String.valueOf(c)).setTextAlign(ColumnTextAlign.CENTER).setAutoWidth(true);
        }
        add(grid);
    }

    private Component createPortComponent(OdfPort port) {
        Div slot = new Div();
        slot.addClassName("odf-port-slot");

        // Conteneur pour les cercles B et F
        Div circlesContainer = new Div();
        circlesContainer.addClassName("circles-container");

        Span circleB = new Span("B");
        circleB.addClassNames("port-circle", "circle-back");
        
        Span circleF = new Span("F");
        circleF.addClassNames("port-circle", "circle-front");

        circlesContainer.add(circleB, circleF);

        // Label sous le port (ex: 1-1)
        Span label = new Span(port.getKey());
        label.addClassName("port-label");

        slot.add(circlesContainer, label);
        return slot;
    }
}