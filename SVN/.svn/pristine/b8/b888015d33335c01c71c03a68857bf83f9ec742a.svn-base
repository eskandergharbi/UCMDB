package com.nettom.ace.ucmdb.ui.views.networkelement.lambda;

import java.util.List;

import com.nettom.ace.ucmdb.domain.dto.LightInterfaceDTO;
import com.nettom.ace.ucmdb.domain.dto.LightWdmDTO;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class RoutePathComponent extends VerticalLayout {

    private static final long serialVersionUID = 1L;
    private static final String COLOR_PRIMARY = "#1976d2";
    private static final String COLOR_SUCCESS = "#4caf50";
    private static final String COLOR_WARNING = "#ff9800";

    private LightWdmDTO startNode;
    private LightInterfaceDTO startInterface;

    public RoutePathComponent() {
        setSpacing(false);
        setPadding(false);
        setMargin(false);
        setWidthFull();
        showEmptyState();
    }

    public void setStartPoint(LightWdmDTO node, LightInterfaceDTO iface) {
        this.startNode = node;
        this.startInterface = iface;
    }

    public void refresh(List<RouteStep> steps) {
        removeAll();

        if (startNode == null || startInterface == null) {
            showEmptyState();
            return;
        }

        Div container = new Div();
        container.getStyle()
            .set("background", "#fafafa")
            .set("border", "1px solid #e0e0e0")
            .set("border-radius", "6px")
            .set("padding", "12px")
            .set("margin-top", "8px");

        container.add(createHeader(steps.size()));
        container.add(createRouteFlow(steps));

        if (!steps.isEmpty()) {
            container.add(createSummary(steps));
        }

        add(container);
    }

    private void showEmptyState() {
        removeAll();
        
        Div container = new Div();
        container.getStyle()
            .set("background", "#fafafa")
            .set("border", "1px dashed #ccc")
            .set("border-radius", "6px")
            .set("padding", "16px")
            .set("text-align", "center")
            .set("margin-top", "8px");

        Div text = new Div();
        text.setText("Select both start and end interfaces to begin building the route");
        text.getStyle()
            .set("color", "#666")
            .set("font-size", "0.9em");

        container.add(text);
        add(container);
    }

    private Div createHeader(int stepCount) {
        Div header = new Div();
        header.getStyle()
            .set("display", "flex")
            .set("align-items", "center")
            .set("gap", "8px")
            .set("margin-bottom", "10px")
            .set("padding-bottom", "8px")
            .set("border-bottom", "1px solid #eee");

        Icon icon = new Icon(VaadinIcon.CONNECT);
        icon.setSize("16px");
        icon.setColor(COLOR_PRIMARY);

        Span title = new Span("Route Path");
        title.getStyle()
            .set("font-weight", "600")
            .set("font-size", "0.9em")
            .set("color", "#333");

        Span badge = new Span(String.valueOf(stepCount + 1) + " points");
        badge.getStyle()
            .set("background", COLOR_PRIMARY)
            .set("color", "white")
            .set("padding", "2px 8px")
            .set("border-radius", "10px")
            .set("font-size", "0.7em")
            .set("font-weight", "500");

        header.add(icon, title, badge);
        return header;
    }

    private Div createRouteFlow(List<RouteStep> steps) {
        Div flow = new Div();
        flow.getStyle()
            .set("display", "flex")
            .set("flex-wrap", "wrap")
            .set("align-items", "center")
            .set("gap", "4px")
            .set("padding", "8px")
            .set("background", "white")
            .set("border-radius", "4px")
            .set("border", "1px solid #eee");

        flow.add(createNodeChip(startNode.getName(), startInterface.getInterfaceName(), true, false));

        for (RouteStep step : steps) {
            flow.add(createArrowConnector(step.isCrossNodeStep()));
            flow.add(createNodeChip(
                step.getToNode().getName(), 
                step.getToInterface().getInterfaceName(), 
                false, 
                step.isCrossNodeStep()
            ));
        }

        return flow;
    }

    private Div createNodeChip(String nodeName, String interfaceName, boolean isStart, boolean isCrossNode) {
        Div chip = new Div();
        
        String bgColor = isStart ? "#e3f2fd" : (isCrossNode ? "#fff3e0" : "#e8f5e9");
        String borderColor = isStart ? COLOR_PRIMARY : (isCrossNode ? COLOR_WARNING : COLOR_SUCCESS);
        
        chip.getStyle()
            .set("display", "inline-flex")
            .set("align-items", "center")
            .set("gap", "4px")
            .set("padding", "4px 8px")
            .set("background", bgColor)
            .set("border", "1px solid " + borderColor)
            .set("border-radius", "4px")
            .set("font-size", "0.8em")
            .set("white-space", "nowrap");

        if (isStart) {
            Span startLabel = new Span("▶");
            startLabel.getStyle()
                .set("color", COLOR_PRIMARY)
                .set("font-size", "0.7em");
            chip.add(startLabel);
        }

        Span nodeSpan = new Span(nodeName);
        nodeSpan.getStyle()
            .set("font-weight", "600")
            .set("color", "#333");
        chip.add(nodeSpan);

        Span separator = new Span(":");
        separator.getStyle().set("color", "#999");
        chip.add(separator);

        Span ifaceSpan = new Span(interfaceName);
        ifaceSpan.getStyle()
            .set("color", "#555")
            .set("font-family", "monospace")
            .set("font-size", "0.9em");
        chip.add(ifaceSpan);

        return chip;
    }

    private Span createArrowConnector(boolean isCrossNode) {
        Span arrow = new Span(isCrossNode ? "⇄" : "→");
        arrow.getStyle()
            .set("color", isCrossNode ? COLOR_WARNING : COLOR_SUCCESS)
            .set("font-size", "1.1em")
            .set("font-weight", "bold")
            .set("padding", "0 2px");
        return arrow;
    }

    private Div createSummary(List<RouteStep> steps) {
        long crossNode = steps.stream().filter(RouteStep::isCrossNodeStep).count();
        long sameNode = steps.size() - crossNode;

        Div summary = new Div();
        summary.getStyle()
            .set("display", "flex")
            .set("flex-wrap", "wrap")
            .set("gap", "12px")
            .set("margin-top", "10px")
            .set("padding", "6px 10px")
            .set("background", "#f5f5f5")
            .set("border-radius", "4px")
            .set("font-size", "0.75em");

        summary.add(createStatItem("Hops", steps.size(), "#666"));
        if (crossNode > 0) {
            summary.add(createStatItem("Cross-node", (int) crossNode, COLOR_WARNING));
        }
        if (sameNode > 0) {
            summary.add(createStatItem("Same-node", (int) sameNode, COLOR_SUCCESS));
        }

        return summary;
    }

    private Span createStatItem(String label, int value, String color) {
        Span item = new Span();
        item.getStyle().set("display", "inline-flex").set("gap", "4px");
        
        Span valueSpan = new Span(String.valueOf(value));
        valueSpan.getStyle()
            .set("font-weight", "bold")
            .set("color", color);

        Span labelSpan = new Span(label);
        labelSpan.getStyle().set("color", "#666");

        item.add(valueSpan, labelSpan);
        return item;
    }
}
