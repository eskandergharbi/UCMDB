package com.nettom.ace.ucmdb.ui.views.networkelement;



import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.RncType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRnc;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.router.QueryParameters;

public class RncEditComponent extends NetworkElementEditComponent<InvRnc,RncType> {

	private static final long serialVersionUID = 1L;

	public RncEditComponent(String elementObjectId,GisContext mapBuilder, QueryParameters queryParameters) {
		super(UcmdbServices.getInstance().getInvRncService(),elementObjectId,PossibleNodeType.RNC,mapBuilder,InvRnc.class, queryParameters.getParameters());

	}

	@Override
	protected DataProvider<RncType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchRncTypes();
	}

	protected PointElementType getPointElementType() {
		return PointElementType.RNC;
	}

	@Override
	protected void saveAction() throws UcmdbException {

		UcmdbServices.getInstance().getRncService().saveRnc((InvRnc)this.getInvNode(),getSelectedVersionId(),false);
		this.forcePageLeaving = true;
//		UcmdbUIUtils.navigate("inv/rnc/" + this.editedElement.getObjectId() + "/general");
		UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_RNC);
	}
	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getRncLayerService().getLayerId();
	}
}
