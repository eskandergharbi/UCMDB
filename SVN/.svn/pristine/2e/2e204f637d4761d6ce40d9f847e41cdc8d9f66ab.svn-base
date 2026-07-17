package com.nettom.ace.ucmdb.ui.explorer.views;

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
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LambdaView extends GenericEntityCrudView<InvLambdaRoute, String> {

	private static final long serialVersionUID = 1119083588272844244L;

	private static final String NEW_LAMBDA = getTranslation("ucmdb.view.lambda.add-buttom");

	public LambdaView(InvLambdaRouteService invLambdaService) {
		super(QInvLambdaRoute.invLambdaRoute, invLambdaService);

		StringPath versionId = QInvLambdaRoute.invLambdaRoute.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_LAMBDA);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_LAMBDA);
		newBtn.setId("ADD_NODE");
		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap<>();
			parameters.put(AppConst.CREATE, Collections.singletonList("true"));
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
					parameters.put(AppConst.ELEMENT_ID, Collections.singletonList(UcmdbUIUtils.urlEncode(element.getId(), AppConst.ELEMENT_ID)));
					QueryParameters param = new QueryParameters(parameters);
					UcmdbUIUtils.navigate(AppRouteConstant.INV_LAMBDA_DETAILS, param);
				},
				entity
			);
			
		    showButton.getStyle().set("margin-right", "0.2rem");

			actions.add(showButton);

			Button editButton = GridUtils.createEditButton(
				(element) -> UcmdbUIUtils.navigateToEditForm(element.getId(), AppRouteConstant.INV_LAMBDA),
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

	private void delete(InvLambdaRoute node) {
		try {
			UcmdbServices.getInstance().getLambdaRouteService().deleteLambdaRoute(node.getId(), getSelectedVersionId(), false);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.LAMBDA_SHOW_REPORT);
	}
}
