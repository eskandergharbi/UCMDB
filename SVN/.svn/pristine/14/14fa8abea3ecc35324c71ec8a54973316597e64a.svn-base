package com.nettom.ace.ucmdb.ui.views.networkelement;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.MmeType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMme;
import com.nettom.ace.ucmdb.ui.form.networking.MmeNetworkingForm;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.router.QueryParameters;

public class MmeEditComponent extends NetworkElementEditComponent<InvMme, MmeType>{


	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public MmeEditComponent(String elementId, GisContext mapBuilder, QueryParameters queryParameters) {
		super(UcmdbServices.getInstance().getInvMmeService(), elementId, PossibleNodeType.MME, mapBuilder,InvMme.class, queryParameters.getParameters());
	}
 
	@Override
	protected DataProvider<MmeType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchMmeTypes();
	}
	
	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getMmeService().saveMme((InvMme)this.getInvNode(),getSelectedVersionId(),false);
		if(!isEditView) {
			this.forcePageLeaving=true ;
//			UcmdbUIUtils.navigate("inv/mme/" + this.editedElement.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_MME);
		}
	}
 
	
	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.MME;
	}
	
	//@Override
	protected Component buildNetowrkingTabContent() {
		VerticalLayout netowrkingLayout=new VerticalLayout();
		MmeNetworkingForm networkingForm=new MmeNetworkingForm(editedElement.getObjectId(),PossibleNodeType.MME);
		netowrkingLayout.add(networkingForm.getLayout());
 		return netowrkingLayout;
	}
	
	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getMmeLayerService().getLayerId();
	}

}
