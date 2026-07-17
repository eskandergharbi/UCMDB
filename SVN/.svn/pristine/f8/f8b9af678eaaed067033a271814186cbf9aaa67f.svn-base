package com.nettom.ace.ucmdb.ui.views.networkelement;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.MfsType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMfs;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.router.QueryParameters;

public class MfsEditComponent extends NetworkElementEditComponent<InvMfs,  MfsType>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1240631385794896081L;

	public MfsEditComponent(String elementId, GisContext mapBuilder, QueryParameters queryParameters) {
		super(UcmdbServices.getInstance().getInvMfsService(), elementId, PossibleNodeType.MFS, mapBuilder,InvMfs.class, queryParameters.getParameters());
	}

 
	@Override
	protected DataProvider<MfsType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchMfsTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getMfsService().saveMfs(editedElement, getSelectedVersionId(), false);
		if (!isEditView) {
			this.forcePageLeaving = true;
//			UcmdbUIUtils.navigate("inv/mfs-page/" + this.editedElement.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_MFS_PAGE);
		}
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.MFS;
	}
	
	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getMfsLayerService().getLayerId();
	}

}
