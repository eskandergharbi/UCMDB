package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.MultiTechnologyAccessType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMultiTechnologyAccess;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.provider.DataProvider;

public class MultiTechnologyAccessEditComponent
		extends NetworkElementEditComponent<InvMultiTechnologyAccess, MultiTechnologyAccessType> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1408080823427348198L;

	public MultiTechnologyAccessEditComponent(String elementId, GisContext mapBuilder,
			Map<String, List<String>> queryParameters) {
		super(UcmdbServices.getInstance().getInvMultiTechnologyAccessService(), elementId,
				PossibleNodeType.MultiTechnologyAccess, mapBuilder, InvMultiTechnologyAccess.class,
				queryParameters);

	}

	@Override
	protected DataProvider<MultiTechnologyAccessType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchMultiTechnologyAccessTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getMultiTechnologyAccessService()
				.saveMta((InvMultiTechnologyAccess) this.getInvNode(), getSelectedVersionId(), false);
		this.forcePageLeaving = true;
//			UcmdbUIUtils.navigate("inv/multi-technology-access-page/" + this.editedElement.getObjectId() + "/general");
		UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_MTA);

	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.MultiTechnologyAccess;
	}

	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getMtaLayerService().getLayerId();
	}
}
