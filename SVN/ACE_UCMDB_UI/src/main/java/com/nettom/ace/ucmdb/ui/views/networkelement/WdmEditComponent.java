package com.nettom.ace.ucmdb.ui.views.networkelement;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.WdmType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvWdm;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.provider.DataProvider;

public class WdmEditComponent extends NetworkElementEditComponent<InvWdm, WdmType>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 9126788846611614458L;

	public WdmEditComponent(String elementId, GisContext gmapBuilder) {
		super(UcmdbServices.getInstance().getInvWdmService(), elementId, PossibleNodeType.WDM, gmapBuilder,InvWdm.class);
		
	}
 @Override
	protected DataProvider<WdmType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchWdmTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getWdmService().saveWdm(this.editedElement,getSelectedVersionId());
		if(!isEditView) {
			this.forcePageLeaving=true ;
//			UcmdbUIUtils.navigate("inv/wdm-page/" + this.editedElement.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_WDM_PAGE);
		}
		
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.WDM;
	}
	
	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getWdmLayerService().getLayerId();
	}
}
