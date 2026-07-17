package com.nettom.ace.ucmdb.ui.views.networkelement.lambda;

import static com.nettom.ace.ucmdb.ui.UcmdbConstantUtils.getSelectedVersionId;

import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaPossibility.LambdaDirection;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaRoute;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaRouteHop;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class LambdaRouteDetailsComponent extends VerticalLayout {

    private static final long serialVersionUID = 1L;

    private final Div contentArea = new Div();
    private InvLambdaRoute lambdaRoute;
    private Map<LambdaDirection, List<InvLambdaRouteHop>> hopsByDirection;

    public LambdaRouteDetailsComponent(String elementId) {
        loadLambdaRoute(elementId);
        loadRouteHops(elementId);
        buildDisplay();
    }

    private void loadLambdaRoute(String elementId) {
        lambdaRoute = UcmdbServices.getInstance()
            .getInvLambdaRouteService()
            .findByIdAndVersionId(elementId, getSelectedVersionId());

    }

    private void loadRouteHops(String elementId) {
        hopsByDirection = UcmdbServices.getInstance()
            .getInvLambdaRouteHopService()
            .findAllByVersionIdAndRouteId(getSelectedVersionId(), elementId);
    }

    private void buildDisplay() {
        setPadding(false);
        setSpacing(false);
        setWidthFull();
        setHeightFull();
        getStyle()
            .set("background-color", "var(--lumo-base-color)")
            .set("overflow-x", "hidden");

        LambdaRouteMainInfoComponent mainInfoPanel = new LambdaRouteMainInfoComponent(lambdaRoute);
        mainInfoPanel.setWidthFull();
        add(mainInfoPanel);

        Tabs routeTabs = new Tabs();
        routeTabs.setWidthFull();
        routeTabs.getStyle()
            .set("background-color", "var(--lumo-contrast-5pct)")
            .set("padding", "0 1rem")
            .set("flex-shrink", "0");

        contentArea.setWidthFull();
        contentArea.getStyle()
            .set("padding", "0")
            .set("overflow-x", "hidden")
            .set("background-color", "var(--lumo-base-color)")
            .set("flex-grow", "1")
            .set("min-height", "0");

        Tab mainTab = createTab(getTranslation("lambda.route.main"), LambdaDirection.Main);
        Tab reverseTab = createTab(getTranslation("lambda.route.reverse"), LambdaDirection.Reverse);
        Tab spareMainTab = createTab(getTranslation("lambda.route.spare.main"), LambdaDirection.Main_Spare);
        Tab spareReverseTab = createTab(getTranslation("lambda.route.spare.reverse"), LambdaDirection.Reverse_Spare);

        routeTabs.add(mainTab, reverseTab, spareMainTab, spareReverseTab);

        routeTabs.addSelectedChangeListener(event ->
            updateContent(event.getSelectedTab())
        );

        add(routeTabs, contentArea);
        setFlexGrow(0, mainInfoPanel);
        setFlexGrow(0, routeTabs);
        setFlexGrow(1, contentArea);
        updateContent(mainTab);
    }

    private Tab createTab(String label, LambdaDirection direction) {
        int hopCount = getHopCount(direction);
        String tabLabel = hopCount > 0 ? label + " (" + hopCount + ")" : label;

        Tab tab = new Tab(tabLabel);
        tab.getElement().setAttribute("data-direction", direction.name());
        tab.setEnabled(hopCount > 0);

        return tab;
    }

    private int getHopCount(LambdaDirection direction) {
        return hopsByDirection != null && hopsByDirection.containsKey(direction)
            ? hopsByDirection.get(direction).size()
            : 0;
    }

    private void updateContent(Tab selectedTab) {
        contentArea.removeAll();

        LambdaDirection direction = resolveDirection(selectedTab);

        List<InvLambdaRouteHop> routeHops =
            hopsByDirection != null
                ? hopsByDirection.getOrDefault(direction, new ArrayList<>())
                : new ArrayList<>();

        LambdaRouteHopsDetailsComponent hopsPanel =
            new LambdaRouteHopsDetailsComponent(routeHops);

        contentArea.add(hopsPanel);
    }

    private LambdaDirection resolveDirection(Tab tab) {
        String directionAttr = tab.getElement().getAttribute("data-direction");
        if (directionAttr == null) {
            return null;
        }

        try {
            return LambdaDirection.valueOf(directionAttr);
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    private String getTranslation(String key) {
        return UcmdbI18NProvider.getInstance().getTranslation("ucmdb.view." + key, UI.getCurrent().getLocale());
    }
}
