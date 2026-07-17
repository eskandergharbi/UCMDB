package com.nettom.ace.ucmdb.ui.views.networkelement.lambda;

import static java.util.stream.Collectors.toMap;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import com.nettom.ace.ucmdb.domain.dto.LightInterfaceDTO;
import com.nettom.ace.ucmdb.domain.dto.LightWdmDTO;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaRoute;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaRouteHop;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.data.binder.Binder;

public class LambdaRouteEditComponent extends AbstractAceElementEditComponent<LambdaRoute> {

    private static final long serialVersionUID = 1240631385794896081L;
    private static final ThreadLocal<String> WDM_HOLDER = new ThreadLocal<>();

    private LambdaRouteConnectionSection connectionSection;
    private LambdaPropertiesSection propertiesSection;
    private RouteBuilderComponent routeBuilder;

    public LambdaRouteEditComponent(String elementId, GisContext gmapBuilder) {
        super(UcmdbServices.getInstance().getLambdaRouteService(), elementId, PossibleNodeType.WDM, gmapBuilder,
            LambdaRoute.class);
    }

    public LambdaRouteEditComponent(String elementId, GisContext gmapBuilder, String wdmObjectId) {
        super(getLambdaService(wdmObjectId), elementId, PossibleNodeType.WDM, gmapBuilder,
            LambdaRoute.class);
    }

    private static com.nettom.ace.ucmdb.domain.service.LambdaRouteService getLambdaService(String wdmObjectId) {
        WDM_HOLDER.set(wdmObjectId);
        return UcmdbServices.getInstance().getLambdaRouteService();
    }

    @Override
    protected void saveAction() throws UcmdbException {
        if (!invElementBinder.validate().isOk()) {
            return;
        }

        try {
            invElementBinder.writeBeanIfValid(editedElement);

            buildAndSetRouteHops();

            LambdaRoute savedRoute = UcmdbServices.getInstance().getLambdaRouteService()
                .saveLambdaRoute(editedElement, getSelectedVersionId());

            forcePageLeaving = true;
            UcmdbUIUtils.navigateToEditForm(savedRoute.getName(), AppRouteConstant.INV_LAMBDA_ROUTE);
        } catch (Exception e) {
            getLogger().error("Error saving Lambda Route", e);
            throw new UcmdbException("Failed to save Lambda Route: " + e.getMessage(), e);
        }
    }

    private void buildAndSetRouteHops() {
        List<LambdaRouteHop> hops = routeBuilder.buildMainRouteHops();
        Map<Integer, LambdaRouteHop> hopMap = hops.stream()
            .collect(toMap(
                LambdaRouteHop::getIndexOnRoute,
                hop -> hop,
                (existing, replacement) -> replacement,
                TreeMap::new
            ));
        editedElement.setMainRouteHops(hopMap);
    }

    @Override
    protected PointElementType getPointElementType() {
        return null;
    }

    @Override
    protected Component getElementPropertiesLayout() {
        super.getElementPropertiesLayout();
        elementPropertiesformLayout.setResponsiveSteps(
            new ResponsiveStep(ScreenSize.XS.size() + "px", 2, LabelsPosition.TOP));

        initSections();
        assembleLayout();
        setupListeners();

        elementDetailsLayout.add(new VerticalLayout(elementPropertiesformLayout));
        elementDetailsLayout.addClassName("verticalLayout-resize");
        storeOriginalValues(elementPropertiesformLayout.getChildren());
        return elementDetailsLayout;
    }

    private void initSections() {
        String preselectedWdmObjectId = WDM_HOLDER.get();
        WDM_HOLDER.remove();
        
        connectionSection = new LambdaRouteConnectionSection(
            getSelectedVersionId(), editedElement, invElementBinder, preselectedWdmObjectId);
        propertiesSection = new LambdaPropertiesSection(invElementBinder);
        routeBuilder = new RouteBuilderComponent(getSelectedVersionId());
    }

    private void assembleLayout() {
        elementPropertiesformLayout.add(propertiesSection.getNameField(), 2);
        elementPropertiesformLayout.add(connectionSection.build(), 2);
        elementPropertiesformLayout.add(propertiesSection.build(), 2);
        elementPropertiesformLayout.add(routeBuilder, 2);
    }

    private void setupListeners() {
        connectionSection.setOnLineInterface1ChangeCallback(this::onLineInterface1Changed);
        connectionSection.getLineInterface1Combo().addValueChangeListener(e -> syncRouteBuilder());
        connectionSection.getLineInterface2Combo().addValueChangeListener(e -> syncRouteBuilder());
    }

    private void syncRouteBuilder() {
        LightWdmDTO startNode = connectionSection.getNodes1Combo().getValue();
        LightInterfaceDTO startInterface = connectionSection.getLineInterface1Combo().getValue();
        LightWdmDTO endNode = connectionSection.getNodes2Combo().getValue();
        LightInterfaceDTO endInterface = connectionSection.getLineInterface2Combo().getValue();
        if (startNode != null && startInterface != null && endNode != null && endInterface != null) {
            routeBuilder.initialize(startNode, startInterface, endNode, endInterface);
        }
    }

    private void onLineInterface1Changed() {
        if (connectionSection.getLineInterface1Combo().getValue() != null) {
            propertiesSection.setFrequency(connectionSection.getFrequency());
            propertiesSection.setLambdaName(connectionSection.getLambdaName());
            connectionSection.refreshBoard2Interfaces();
        } else {
            propertiesSection.resetLambdaName();
            propertiesSection.resetFrequency();
        }
    }

    @Override
    public boolean includeMap() {
        return false;
    }

    @Override
    protected LambdaRoute loadElement(String elementObjectId) {
        if (elementObjectId != null) {
            editedElement = UcmdbServices.getInstance().getLambdaRouteService()
                .loadByIdAndVersionId(elementObjectId, getSelectedVersionId());
        } else {
            editedElement = new LambdaRoute();
            editedElement.setVersionId(getSelectedVersionId());
        }

        invElementBinder = new Binder<>(LambdaRoute.class);
        invElementBinder.setBean(editedElement);
        return editedElement;
    }

    @Override
    public Binder<LambdaRoute> getBinder() {
        return invElementBinder;
    }
}