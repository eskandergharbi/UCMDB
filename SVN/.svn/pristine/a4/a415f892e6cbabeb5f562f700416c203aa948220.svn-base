package com.nettom.ace.ucmdb.ui.views.networkelement;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.IpclkType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIpclk;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.router.QueryParameters;

public class IpclkEditComponent extends NetworkElementEditComponent<InvIpclk, IpclkType>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 2140273934483594032L;

	public IpclkEditComponent(String elementId, GisContext mapBuilder, QueryParameters queryParameters) {
		super(UcmdbServices.getInstance().getInvIpclkService(), elementId, PossibleNodeType.IPCLK, mapBuilder,InvIpclk.class, queryParameters.getParameters());
	}
 	@Override
	protected DataProvider<IpclkType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchIpclkTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getIpclkService().saveIpclk(editedElement, getSelectedVersionId(), false);
		if (!isEditView) {
			this.forcePageLeaving = true;
//			UcmdbUIUtils.navigate("inv/ip-clocks/" + this.editedElement.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_IP_CLOCKS);
		}		
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.IPCLK;
	}
	
	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getIpclkLayerService().getLayerId();
	}
}
