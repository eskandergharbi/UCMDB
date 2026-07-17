package com.nettom.ace.ucmdb.ui.views.networkelement;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.TrauType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrau;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.router.QueryParameters;

public class TrauEditComponent extends NetworkElementEditComponent<InvTrau, TrauType>{

	/**
	 *
	 */
	private static final long serialVersionUID = 2836084767492503160L;

	public TrauEditComponent(String elementId, GisContext mapBuilder, QueryParameters queryParameters) {
		super(UcmdbServices.getInstance().getInvTrauService(), elementId, PossibleNodeType.TRAU, mapBuilder,InvTrau.class, queryParameters.getParameters());
	}

	@Override
	protected DataProvider<TrauType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchTrauTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getTrauService().saveTrau(editedElement,getSelectedVersionId(),false);
		if(!isEditView) {
			this.forcePageLeaving=true ;
//			UcmdbUIUtils.navigate("inv/trau-page/" + this.editedElement.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_TRAU_PAGE);
		}

	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.TRAU;
	}
	
	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getTrauLayerService().getLayerId();
	}

}
