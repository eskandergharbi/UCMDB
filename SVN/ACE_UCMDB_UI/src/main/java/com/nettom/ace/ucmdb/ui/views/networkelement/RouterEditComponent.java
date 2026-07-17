package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.RouterType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.provider.DataProvider;

public class RouterEditComponent extends NetworkElementEditComponent<InvRouter, RouterType> {

	private static final long serialVersionUID = 581295364841788430L;

	public RouterEditComponent(String elementId, GisContext mapBuilder, Map<String, List<String>> queryParameters) {
		super(UcmdbServices.getInstance().getInvRouterService(), elementId, PossibleNodeType.Router, mapBuilder,
				InvRouter.class, queryParameters);
	}

	@Override
	protected DataProvider<RouterType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchRouterTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getRouterService().editRouter(this.getInvNode(), getSelectedVersionId(), false);

		if (!isEditView) {
			this.forcePageLeaving = true;
//			UcmdbUIUtils.navigate("inv/router/" + this.editedElement.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_ROUTER);
		}
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.Router;
	}

	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getRouterLayerService().getLayerId();
	}
}
