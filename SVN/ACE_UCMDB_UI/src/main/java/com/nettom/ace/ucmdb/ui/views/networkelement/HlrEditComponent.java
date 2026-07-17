package com.nettom.ace.ucmdb.ui.views.networkelement;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.HlrType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvHlr;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.router.QueryParameters;

public class HlrEditComponent extends NetworkElementEditComponent<InvHlr, HlrType>{

	/**
	 *
	 */
	private static final long serialVersionUID = -3532359220014177383L;

	public HlrEditComponent(String elementId, GisContext mapBuilder, QueryParameters queryParameters) {
		super(UcmdbServices.getInstance().getInvHlrService(), elementId, PossibleNodeType.HLR, mapBuilder,InvHlr.class, queryParameters.getParameters());
	}

	@Override
	protected DataProvider<HlrType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchHlrTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getHlrService().saveHlr(this.getInvNode(),getSelectedVersionId(),false);
		this.forcePageLeaving=true ;
//		UcmdbUIUtils.navigate("inv/hlr/" + this.editedElement.getObjectId() + "/general");
		UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_HLR);

	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.HLR;
	}
	
	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getHlrLayerService().getLayerId();
	}

}
