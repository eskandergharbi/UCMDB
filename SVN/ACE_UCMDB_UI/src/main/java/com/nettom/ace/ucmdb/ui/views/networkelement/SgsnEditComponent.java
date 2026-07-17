package com.nettom.ace.ucmdb.ui.views.networkelement;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.SgsnType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgsn;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.router.QueryParameters;

public class SgsnEditComponent extends NetworkElementEditComponent<InvSgsn, SgsnType>{


	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	public SgsnEditComponent(String elementObjectId, GisContext mapBuilder, QueryParameters queryParameters) {
		super(UcmdbServices.getInstance().getInvSgsnService(), elementObjectId, PossibleNodeType.SGSN, mapBuilder,InvSgsn.class, queryParameters.getParameters());

	}

	@Override
	protected DataProvider<SgsnType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchSgsnTypes();
	}
	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.SGSN;
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getSgsnService().saveSgsn(this.getInvNode(),getSelectedVersionId());
		if(!isEditView) {
			this.forcePageLeaving=true ;
//			UcmdbUIUtils.navigate("inv/sgsn/" + this.editedElement.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_SGSN);
		}

	}
	
	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getSgsnLayerService().getLayerId();
	}
}
