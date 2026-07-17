package com.nettom.ace.ucmdb.ui.views.networkelement;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.MssType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMss;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.router.QueryParameters;

public class MssEditComponent extends NetworkElementEditComponent<InvMss, MssType>{

	/**
	 *
	 */
	private static final long serialVersionUID = 2523879099595085241L;

	/**
	 *
	 */
	public MssEditComponent(String elementId, GisContext mapBuilder, QueryParameters queryParameters) {
		super(UcmdbServices.getInstance().getInvMssService(), elementId, PossibleNodeType.MSS, mapBuilder,InvMss.class, queryParameters.getParameters());

	}

	@Override
	protected DataProvider<MssType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchMssTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getMssService().saveMss(this.getInvNode(),getSelectedVersionId(),false);
		if(!isEditView) {
			this.forcePageLeaving=true ;
//			UcmdbUIUtils.navigate("inv/mss/" + this.editedElement.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_MSS);
		}

	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.MSS;
	}
	
	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getMssLayerService().getLayerId();
	}
}
