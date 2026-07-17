package com.nettom.ace.ucmdb.ui.views.networkelement.lambda;

import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaRouteHop;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class LambdaRouteDiagramComponent extends Div {

    private static final long serialVersionUID = 1L;

    private static final String GAP_SPACING = "5px";
    private static final String NODE_SITE_SEPARATOR = " - ";
    private static final String INTERFACE_KEY_DELIMITER = "/";

    private static final int STANDARD_CABINET = 1;
    private static final int STANDARD_SHELF = 1;
    private static final int NO_INDEX_ON_SLOT = 0;

    private static final int INTERFACE_KEY_CABINET_INDEX = 0;
    private static final int INTERFACE_KEY_SHELF_INDEX = 1;
    private static final int INTERFACE_KEY_SLOT_INDEX = 2;
    private static final int INTERFACE_KEY_BOARD_INDEX = 3;

    private static final int FULL_INTERFACE_KEY_LENGTH = 4;
    private static final int TRIPLE_PART_KEY_LENGTH = 3;
    private static final int DOUBLE_PART_KEY_LENGTH = 2;
    private static final int SINGLE_PART_KEY_LENGTH = 1;

    private final List<InvLambdaRouteHop> routeHops;

    public LambdaRouteDiagramComponent(List<InvLambdaRouteHop> routeHops) {
        this.routeHops = routeHops;
        initializeLayout();
        buildDiagram();
    }

    private void initializeLayout() {
        setWidthFull();
        getStyle()
            .set("overflow-x", "auto")
            .set("overflow-y", "hidden")
            .set("padding", "1rem")
            .set("display", "flex")
            .set("align-items", "center")
            .set("box-sizing", "border-box");
    }

    private void buildDiagram() {
        if (routeHops == null || routeHops.isEmpty()) {
            add(createEmptyStateLabel());
            return;
        }

        Map<String, List<InvLambdaRouteHop>> hopsByNode = groupHopsByNodeId(routeHops);
        HorizontalLayout routeVisualizationPanel = createRouteVisualizationPanel();

        RowPanels rowPanels = createRowPanels();
        VerticalLayout nodePanel = createNodePanelContainer();
        nodePanel.add(rowPanels.row1, rowPanels.row2);

        InvLambdaRouteHop lastProcessedHop = null;

        for (String nodeId : hopsByNode.keySet()) {
            List<InvLambdaRouteHop> hopsInNode = hopsByNode.get(nodeId);

            for (InvLambdaRouteHop hop : hopsInNode) {
                lastProcessedHop = hop;

                addBoardIfPresent(rowPanels.row1, hop.getBoard1(), hop.getStartLineInterface());
                addInterfaceIfPresent(rowPanels.row1, hop.getNodeInterface1());

                if (isInternalHop(hop)) {
                    rowPanels.row1.add(createArrowIcon());
                } else {
                    addSiteNameIfPresent(rowPanels.row2, hop.getNode1(), hop.getStartSiteName());
                    finalizeNodePanel(nodePanel, rowPanels, routeVisualizationPanel);
                    routeVisualizationPanel.add(createArrowIcon());

                    rowPanels = createRowPanels();
                    nodePanel = createNodePanelContainer();
                    nodePanel.add(rowPanels.row1, rowPanels.row2);
                }

                addInterfaceIfPresent(rowPanels.row1, hop.getNodeInterface2());
            }
        }

        if (lastProcessedHop != null) {
            addBoardIfPresent(rowPanels.row1, lastProcessedHop.getBoard2(), lastProcessedHop.getEndLineInterface());
            addSiteNameIfPresent(rowPanels.row2, lastProcessedHop.getNode2(), lastProcessedHop.getEndSiteName());
            finalizeNodePanel(nodePanel, rowPanels, routeVisualizationPanel);
        }

        add(routeVisualizationPanel);
    }

    private Span createEmptyStateLabel() {
        Span noHopsLabel = new Span(getTranslation("lambda.route.no.hops"));
        noHopsLabel.getStyle()
            .set("color", "var(--lumo-secondary-text-color)")
            .set("font-style", "italic")
            .set("text-align", "center")
            .set("padding", "2rem");
        return noHopsLabel;
    }

    private HorizontalLayout createRouteVisualizationPanel() {
        HorizontalLayout panel = new HorizontalLayout();
        panel.setSpacing(false);
        panel.setDefaultVerticalComponentAlignment(FlexComponent.Alignment.CENTER);
        panel.getStyle()
            .set("padding", "10px")
            .set("gap", "0px");
        return panel;
    }

    private RowPanels createRowPanels() {
        HorizontalLayout row1 = new HorizontalLayout();
        HorizontalLayout row2 = new HorizontalLayout();

        row1.setSpacing(false);
        row1.getStyle().set("gap", GAP_SPACING);

        row2.setSpacing(false);
        row2.setWidthFull();
        row2.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        row2.getStyle().set("gap", GAP_SPACING);

        return new RowPanels(row1, row2);
    }

    private VerticalLayout createNodePanelContainer() {
        VerticalLayout panel = new VerticalLayout();
        panel.setPadding(true);
        panel.setSpacing(false);
        panel.getStyle()
            .set("border", "2px outset var(--lumo-contrast-20pct)")
            .set("border-radius", "3px")
            .set("background-color", "white")
            .set("padding", "8px");
        return panel;
    }

    private boolean isInternalHop(InvLambdaRouteHop hop) {
        return hop.getNode1() != null && hop.getNode1().equals(hop.getNode2());
    }

    private void addBoardIfPresent(HorizontalLayout panel, String boardType, String lineInterface) {
        String boardCaption = formatBoardCaption(boardType, lineInterface);
        if (boardCaption != null) {
            panel.add(createBoardLabel(boardCaption));
        }
    }

    private String formatBoardCaption(String boardType, String lineInterface) {
        if (boardType == null) {
            return null;
        }

        if (isNullOrEmpty(lineInterface)) {
            return boardType;
        }

        String[] parts = lineInterface.split(INTERFACE_KEY_DELIMITER);

        if (parts.length >= FULL_INTERFACE_KEY_LENGTH) {
            return formatFullBoardLocation(boardType, parts);
        } else if (parts.length == TRIPLE_PART_KEY_LENGTH) {
            return formatWithParts(boardType, parts[0], parts[1], parts[2]);
        } else if (parts.length == DOUBLE_PART_KEY_LENGTH) {
            return formatWithParts(boardType, parts[0], parts[1]);
        } else if (parts.length == SINGLE_PART_KEY_LENGTH) {
            return formatWithParts(boardType, parts[0]);
        }

        return boardType + " " + lineInterface;
    }

    private String formatFullBoardLocation(String boardType, String[] parts) {
        int cabinet = parseIntSafe(parts[INTERFACE_KEY_CABINET_INDEX]);
        int shelf = parseIntSafe(parts[INTERFACE_KEY_SHELF_INDEX]);
        int slot = parseIntSafe(parts[INTERFACE_KEY_SLOT_INDEX]);
        int indexOnSlot = parseIntSafe(parts[INTERFACE_KEY_BOARD_INDEX]);

        if (isNonStandardLocation(shelf, cabinet)) {
            return formatComplexLocation(boardType, cabinet, shelf, slot, indexOnSlot);
        } else {
            return formatStandardLocation(boardType, slot, indexOnSlot);
        }
    }

    private boolean isNonStandardLocation(int shelf, int cabinet) {
        return shelf != STANDARD_SHELF || cabinet != STANDARD_CABINET;
    }

    private String formatComplexLocation(String boardType, int cabinet, int shelf, int slot, int indexOnSlot) {
        return boardType + " " + cabinet + INTERFACE_KEY_DELIMITER + shelf +
               INTERFACE_KEY_DELIMITER + slot + INTERFACE_KEY_DELIMITER + indexOnSlot;
    }

    private String formatStandardLocation(String boardType, int slot, int indexOnSlot) {
        if (indexOnSlot == NO_INDEX_ON_SLOT) {
            return boardType + " " + slot;
        } else {
            return boardType + " " + slot + INTERFACE_KEY_DELIMITER + indexOnSlot;
        }
    }

    private String formatWithParts(String boardType, String... parts) {
        return boardType + " " + String.join(INTERFACE_KEY_DELIMITER, parts);
    }

    private boolean isNullOrEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    private int parseIntSafe(String value) {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private void addInterfaceIfPresent(HorizontalLayout panel, String interfaceName) {
        if (interfaceName != null) {
            panel.add(createInterfaceLabel(interfaceName));
        }
    }

    private void addSiteNameIfPresent(HorizontalLayout panel, String nodeName, String siteName) {
        String node = nodeName != null ? nodeName : "";
        String site = siteName != null ? siteName : "";
        if (!node.isEmpty() || !site.isEmpty()) {
            panel.add(createSiteNameLabel(node, site));
        }
    }

    private void finalizeNodePanel(VerticalLayout nodePanel, RowPanels rowPanels,
                                    HorizontalLayout routeVisualizationPanel) {
        nodePanel.add(rowPanels.row1, rowPanels.row2);
        routeVisualizationPanel.add(nodePanel);
    }

    private Map<String, List<InvLambdaRouteHop>> groupHopsByNodeId(List<InvLambdaRouteHop> hops) {
        Map<String, List<InvLambdaRouteHop>> hopsByNode = new LinkedHashMap<>();

        if (hops == null || hops.isEmpty()) {
            return hopsByNode;
        }

        for (InvLambdaRouteHop hop : hops) {
            String nodeId = hop.getNode1();
            if (nodeId != null) {
                hopsByNode.computeIfAbsent(nodeId, k -> new ArrayList<>()).add(hop);
            }
        }

        return hopsByNode;
    }

    private Span createBoardLabel(String boardName) {
        Span label = new Span("  " + boardName + "  ");
        label.getStyle()
            .set("background-color", "white")
            .set("border", "1px solid var(--lumo-contrast-90pct)")
            .set("padding", "6px 10px")
            .set("text-align", "center")
            .set("display", "inline-block")
            .set("white-space", "nowrap");
        return label;
    }

    private Span createInterfaceLabel(String interfaceName) {
        Span label = new Span("  " + interfaceName + "  ");
        label.getStyle()
            .set("border", "1px solid rgb(95, 158, 160)")
            .set("background-color", "white")
            .set("padding", "8px 10px")
            .set("text-align", "center")
            .set("display", "inline-block")
            .set("white-space", "nowrap")
            .set("line-height", "1.5");
        return label;
    }

    private Span createArrowIcon() {
        Span arrow = new Span("→");
        arrow.getStyle()
            .set("font-size", "20px")
            .set("padding", "0 8px")
            .set("color", "var(--lumo-contrast-70pct)")
            .set("display", "inline-block")
            .set("text-align", "center");
        return arrow;
    }

    private Span createSiteNameLabel(String nodeName, String siteName) {
        String labelText = formatNodeSiteLabel(nodeName, siteName);

        Span label = new Span(labelText);
        label.getStyle()
            .set("font-size", "var(--lumo-font-size-s)")
            .set("color", "var(--lumo-contrast-90pct)")
            .set("padding", "4px 0")
            .set("display", "inline-block")
            .set("text-align", "center");
        return label;
    }

    private String formatNodeSiteLabel(String nodeName, String siteName) {
        boolean hasNode = !nodeName.isEmpty();
        boolean hasSite = !siteName.isEmpty();

        if (hasNode && hasSite) {
            return nodeName + NODE_SITE_SEPARATOR + siteName;
        } else if (hasNode) {
            return nodeName;
        } else if (hasSite) {
            return siteName;
        }
        return "";
    }

    private String getTranslation(String key) {
        return UcmdbI18NProvider.getInstance().getTranslation("ucmdb.view." + key, UI.getCurrent().getLocale());
    }

    private static class RowPanels {
        final HorizontalLayout row1;
        final HorizontalLayout row2;

        RowPanels(HorizontalLayout row1, HorizontalLayout row2) {
            this.row1 = row1;
            this.row2 = row2;
        }
    }
}

