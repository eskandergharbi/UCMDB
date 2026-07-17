package com.nettom.ace.ucmdb.ui.views.networkelement;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.HssType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvHss;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.router.QueryParameters;

public class HssEditComponent extends NetworkElementEditComponent<InvHss, HssType>{

	/**
	 * 
	 */
	private static final long serialVersionUID = -7650874757724365206L;

	public HssEditComponent(String elementId, GisContext mapBuilder, QueryParameters queryParameters) {
		super(UcmdbServices.getInstance().getInvHssService(), elementId, PossibleNodeType.HSS, mapBuilder,InvHss.class, queryParameters.getParameters());
	}
 
	@Override
	protected DataProvider<HssType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchHssTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getHssService().saveHss((InvHss)this.getInvNode(),getSelectedVersionId(),false);
		if(!isEditView) {
			this.forcePageLeaving=true ;
//			UcmdbUIUtils.navigate("inv/hss-page/" + this.editedElement.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_HSS_PAGE);
		}
		
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.HSS;
	}

	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getHssLayerService().getLayerId();
	}
}

