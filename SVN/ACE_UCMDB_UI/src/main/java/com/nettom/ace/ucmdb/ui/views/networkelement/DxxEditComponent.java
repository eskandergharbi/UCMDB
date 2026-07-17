package com.nettom.ace.ucmdb.ui.views.networkelement;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.DxxType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvDxx;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.router.QueryParameters;

public class DxxEditComponent extends NetworkElementEditComponent<InvDxx,DxxType>{

	/**
	 *
	 */
	private static final long serialVersionUID = -5509709744472345568L;

	public DxxEditComponent(String elementId, GisContext mapBuilder, QueryParameters queryParameters) {
		super(UcmdbServices.getInstance().getInvDxxService(), elementId, PossibleNodeType.DXX, mapBuilder,InvDxx.class, queryParameters.getParameters());
	}

	@Override
	protected DataProvider<DxxType,String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchDxxTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getDxxService().saveDxx(editedElement,getSelectedVersionId(),false);
		 
			this.forcePageLeaving=true ;
//			UcmdbUIUtils.navigate("inv/dxx-page/" + this.editedElement.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_DXX_PAGE);
	 

	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.DXX;
	}
	
	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getDxxLayerService().getLayerId();
	}

}
