package com.nettom.ace.ucmdb.ui.views.container.lambda;

import java.util.Collections;
import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaRoute;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.lambda.LambdaRouteEditComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.LAMBDA_GENERAL, layout = LambdaRouteDetailsView.class)
public class LambdaRouteEditContainer extends ContentContainer<InvLambdaRoute> {

	private static final long serialVersionUID = 1L;
	private static final String PARAM_NODE_NAME = "nodeName";

	protected GisContext gmapBuilder;

	public LambdaRouteEditContainer(GisContext builder) {
		this.gmapBuilder = builder;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		
		String wdmObjectId = extractWdmObjectId();
		
		if (wdmObjectId != null && !wdmObjectId.isEmpty()) {
			setContent(new LambdaRouteEditComponent(elementObjectId, gmapBuilder, wdmObjectId));
		} else {
			setContent(new LambdaRouteEditComponent(elementObjectId, gmapBuilder));
		}
	}

	private String extractWdmObjectId() {
		if (queryParameters == null) {
			return null;
		}
		
		Optional<String> nodeNameOpt = queryParameters
			.getOrDefault(PARAM_NODE_NAME, Collections.emptyList())
			.stream()
			.findFirst();
		
		return nodeNameOpt.map(UcmdbUIUtils::urlDecode).orElse(null);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_LAMBDA);
	}
}