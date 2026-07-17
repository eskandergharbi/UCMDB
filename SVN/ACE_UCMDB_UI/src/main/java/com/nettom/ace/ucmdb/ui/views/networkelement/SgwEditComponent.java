package com.nettom.ace.ucmdb.ui.views.networkelement;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.SgwType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgw;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.router.QueryParameters;

public class SgwEditComponent extends NetworkElementEditComponent<InvSgw,  SgwType>{

	/*
	 * 
	 */
	private static final long serialVersionUID = -2804400087527717983L;
	

	public SgwEditComponent(String elementId, GisContext mapBuilder, QueryParameters queryParameters) {
		super(UcmdbServices.getInstance().getInvSgwService(), elementId, PossibleNodeType.SGW, mapBuilder,InvSgw.class, queryParameters.getParameters());
	}

 
	@Override
	protected DataProvider<SgwType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchSgwTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getsGWService().saveSgw((InvSgw)this.getInvNode(),getSelectedVersionId(),false);
		if(!isEditView) {
			this.forcePageLeaving=true ;
//			UcmdbUIUtils.navigate("inv/sgw/" + this.editedElement.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_SGW);
		}
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.SGW;
	}
	
	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getSgwLayerService().getLayerId();
	}
	
}
