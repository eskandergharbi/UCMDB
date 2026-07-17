package com.nettom.ace.ucmdb.ui.views.networkelement;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.GgsnType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvGgsn;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.router.QueryParameters;

public class GgsnEditComponent extends NetworkElementEditComponent<InvGgsn, GgsnType>{

	/**
	 *
	 */
	private static final long serialVersionUID = 7342534061961833783L;

	public GgsnEditComponent(String elementId, GisContext mapBuilder, QueryParameters queryParameters) {
		super(UcmdbServices.getInstance().getInvGgsnService(), elementId, PossibleNodeType.GGSN, mapBuilder,InvGgsn.class, queryParameters.getParameters());
	}


	@Override
	protected DataProvider<GgsnType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchGgsnTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getGgsnService().saveGgsn(this.getInvNode(),getSelectedVersionId(),false);

		this.forcePageLeaving=true ;
//		UcmdbUIUtils.navigate("inv/ggsn/" + this.editedElement.getObjectId() + "/general");
		UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_GGSN);

	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.GGSN;
	}
	
	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getGgsnLayerService().getLayerId();
	}
}
