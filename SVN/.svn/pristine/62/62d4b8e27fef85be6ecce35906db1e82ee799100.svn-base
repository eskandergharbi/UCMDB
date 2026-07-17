package com.nettom.ace.ucmdb.ui.views.networkelement;



import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.BtsType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBts;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.router.QueryParameters;

public class BtsEditComponent extends NetworkElementEditComponent<InvBts,BtsType> {

	private static final long serialVersionUID = 1L;

	public BtsEditComponent(String elementId,GisContext mapBuilder, QueryParameters queryParameters) {
		super(UcmdbServices.getInstance().getInvBtsService(),elementId,PossibleNodeType.BTS,mapBuilder,InvBts.class, queryParameters.getParameters());

	}

	@Override
	protected void saveAction() throws UcmdbException {

		UcmdbServices.getInstance().getBtsService().saveBts(this.getInvNode(), getSelectedVersionId());
		this.forcePageLeaving = true;
		UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_BTS_PAGE);
	}

	@Override
	protected DataProvider<BtsType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchBtsTypes();
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.BTS;
	}
	
	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getBtsLayerService().getLayerId();
	}

}
