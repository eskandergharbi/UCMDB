package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.AdmType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAdm;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.provider.DataProvider;

public class AdmEditComponent extends NetworkElementEditComponent<InvAdm, AdmType> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	public AdmEditComponent(String elementId, GisContext mapBuilder, Map<String, List<String>> queryParameters) {
		super(UcmdbServices.getInstance().getInvAdmService(), elementId, PossibleNodeType.ADM, mapBuilder,
				InvAdm.class, queryParameters);
	}

	@Override
	protected DataProvider<AdmType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchAdmTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getAdmService().saveAdm(editedElement, getSelectedVersionId(), false);

		this.forcePageLeaving = true;
		UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_ADM);

	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.ADM;
	}

	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getAdmLayerService().getLayerId();
	}

}
