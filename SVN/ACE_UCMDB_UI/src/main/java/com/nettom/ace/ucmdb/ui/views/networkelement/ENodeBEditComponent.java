package com.nettom.ace.ucmdb.ui.views.networkelement;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.ENodeBType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvENodeB;
import com.nettom.ace.ucmdb.ui.form.dimensioning.FourGDimensioningForm;
import com.nettom.ace.ucmdb.ui.form.networking.FourGNetworkingForm;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.router.QueryParameters;

public class ENodeBEditComponent extends NetworkElementEditComponent<InvENodeB,ENodeBType> {

	private static final long serialVersionUID = 1L;
 

 	public ENodeBEditComponent(String elementId,GisContext mapBuilder, QueryParameters queryParameters) {
		  super(UcmdbServices.getInstance().getInvENodeBService(),elementId,PossibleNodeType.eNodeB,mapBuilder,InvENodeB.class, queryParameters.getParameters());
 	}

	@Override
	protected void saveAction() throws UcmdbException {
	       
		UcmdbServices.getInstance().getENodeBService().saveENodeB(this.getInvNode(),getSelectedVersionId(),false);
		 
			this.forcePageLeaving=true ;
//			UcmdbUIUtils.navigate("inv/enodeb/" + this.editedElement.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_ENODEB);
	}

	@Override
	protected DataProvider<ENodeBType, String> getNodeTypes() {
 	 return UcmdbServices.getInstance().getUcmdbDataProvider().fetchENodeBTypes();
	}
	
	 
	protected DataProvider<? extends InvNode, String> getParentNodes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchRnc(getSelectedVersionId());
	}
	 
	@Override
	protected PointElementType getPointElementType() {
 		return PointElementType.eNodeB;
	}
	
	//@Override
	protected Component buildDimensioningTabContent() {
		VerticalLayout dimensioningLayout=new VerticalLayout();
		FourGDimensioningForm dimensioningForm=new FourGDimensioningForm(editedElement.getObjectId(),PossibleNodeType.eNodeB);
		dimensioningLayout.add(dimensioningForm.getLayout());
 		return dimensioningLayout;
	}
	//@Override
	protected Component buildNetowrkingTabContent() {
		FourGNetworkingForm networkingLayout=new FourGNetworkingForm(editedElement.getObjectId(),PossibleNodeType.eNodeB);
		return networkingLayout.getLayout();
	}
	
	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().geteNodeBLayerService().getLayerId();
	}
}
