package com.nettom.ace.ucmdb.ui.views.networkelement;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.BscType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBsc;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.router.QueryParameters;

public class BscEditComponent extends NetworkElementEditComponent<InvBsc, BscType> {

	private static final long serialVersionUID = 1L;

	public BscEditComponent(String elementId, GisContext mapBuilder, QueryParameters queryParameters) {
		super(UcmdbServices.getInstance().getInvBscService(), elementId, PossibleNodeType.BSC, mapBuilder,
				InvBsc.class, queryParameters.getParameters());

	}

	@Override
	protected DataProvider<BscType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchBscTypes();
	}

	protected DataProvider<InvBsc, String> getParentNodes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvBsc(getSelectedVersionId(),null);
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.BSC;
	}

	@Override
	protected void saveAction() throws UcmdbException {

		UcmdbServices.getInstance().getBscService().saveBsc(this.getInvNode(), getSelectedVersionId());
	 
			this.forcePageLeaving = true;
//			UcmdbUIUtils.navigate("inv/bsc_page/" + this.editedElement.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_BSC_PAGE);
	}
	
	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getBscLayerService().getLayerId();
	}
}
