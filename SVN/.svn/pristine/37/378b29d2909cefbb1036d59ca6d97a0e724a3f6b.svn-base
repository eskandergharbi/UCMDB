package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaRoute;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvLambdaRoute;
import com.nettom.ace.ucmdb.domain.service.view.InvLambdaRouteService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.GridUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.router.QueryParameters;

public class LambdaRouteByNodeView extends GenericEntityCrudView<InvLambdaRoute, String> {

    private static final long serialVersionUID = 1L;

    private static final String NEW_LAMBDA = getTranslation("ucmdb.view.lambda.add-buttom");

    private final String wdmObjectId;

    public LambdaRouteByNodeView(InvLambdaRouteService invLambdaService, String nodeName, String wdmObjectId) {
        this(invLambdaService, nodeName, wdmObjectId, true);
    }

    public LambdaRouteByNodeView(InvLambdaRouteService invLambdaService, String nodeName, 
                                  String wdmObjectId, boolean filterByStartNodeOnly) {
        super(QInvLambdaRoute.invLambdaRoute, invLambdaService);

        this.wdmObjectId = wdmObjectId;

        StringPath versionId = QInvLambdaRoute.invLambdaRoute.versionId;
        Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
        Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
        dataProvider.setFilter(p);

        if (nodeName != null && !nodeName.isEmpty()) {
            StringPath startNode = QInvLambdaRoute.invLambdaRoute.startNodeName;
            Predicate nodeFilter;
            if (filterByStartNodeOnly) {
                nodeFilter = startNode.eq(nodeName);
            } else {
                StringPath endNode = QInvLambdaRoute.invLambdaRoute.endNodeName;
                nodeFilter = startNode.eq(nodeName).or(endNode.eq(nodeName));
            }
            dataProvider.setFilter(nodeFilter);
        }

        exportItem(UcmdbActionConst.EXPORT_LAMBDA_ROUTE);
    }

    @Override
    protected void addButtons() {
        Button newBtn = new Button(NEW_LAMBDA);
        newBtn.setId("ADD_LAMBDA_ROUTE");
        newBtn.addClickListener(element -> {
            Map<String, List<String>> parameters = new HashMap<>();
            parameters.put(AppConst.CREATE, Collections.singletonList("true"));
            if (wdmObjectId != null) {
                parameters.put("nodeName", Collections.singletonList(UcmdbUIUtils.urlEncode(wdmObjectId, "nodeName")));
            }
            QueryParameters param = new QueryParameters(parameters);
            UcmdbUIUtils.navigate(AppRouteConstant.INV_LAMBDA_GENERAL, param);
        });
        addToolbarButton(newBtn);
        super.addButtons();
    }

    @Override
    protected void setupGrid() {
        this.getGrid().addComponentColumn(entity -> {
            HorizontalLayout actions = new HorizontalLayout();

            Button showButton = GridUtils.createShowButton(
                UcmdbI18nManager.getText("common.show.details"),
                (element) -> {
                    Map<String, List<String>> parameters = new HashMap<>();
                    parameters.put(AppConst.ELEMENT_ID, Collections.singletonList(
                        UcmdbUIUtils.urlEncode(element.getName(), AppConst.ELEMENT_ID)));
                    QueryParameters param = new QueryParameters(parameters);
                    UcmdbUIUtils.navigate(AppRouteConstant.INV_LAMBDA_DETAILS, param);
                },
                entity
            );
            actions.add(showButton);

            Button editButton = GridUtils.createEditButton(
                (element) -> {
                    Map<String, List<String>> params = new HashMap<>();
                    params.put(AppConst.ELEMENT_ID, Collections.singletonList(
                        UcmdbUIUtils.urlEncode(element.getName(), AppConst.ELEMENT_ID)));
                    if (wdmObjectId != null) {
                        params.put("nodeName", Collections.singletonList(
                            UcmdbUIUtils.urlEncode(wdmObjectId, "nodeName")));
                    }
                    QueryParameters queryParams = new QueryParameters(params);
                    UcmdbUIUtils.navigate(AppRouteConstant.INV_LAMBDA_GENERAL, queryParams);
                },
                entity
            );
            actions.add(editButton);

            Button deleteButton = GridUtils.createDeleteButton(
                this::delete,
                entity
            );
            actions.add(deleteButton);

            return actions;
        }).setKey(UcmdbConstant.DEFAULT_ACTION_KEY).setHeader("");

        super.setupGrid();
    }

    private void delete(InvLambdaRoute route) {
        try {
            UcmdbServices.getInstance().getLambdaRouteService()
                .deleteLambdaRoute(route.getId(), getSelectedVersionId(), false);
            NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
            getDataProvider().refreshAll();
        } catch (Exception e) {
            NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
        }
    }

    @Override
    protected boolean canActivate() {
        return SecurityUtils.isAccessGranted(UcmdbActionConst.LAMBDA_ROUTE_SHOW_REPORT);
    }
}

