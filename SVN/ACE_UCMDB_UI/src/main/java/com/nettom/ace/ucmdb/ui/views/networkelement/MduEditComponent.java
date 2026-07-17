package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.MduType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMdu;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.provider.DataProvider;

public class MduEditComponent extends NetworkElementEditComponent<InvMdu, MduType> {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3686412253928099746L;

	public MduEditComponent(String elementId, GisContext mapBuilder, Map<String, List<String>> queryParameters) {
		super(UcmdbServices.getInstance().getInvMduService(), elementId, PossibleNodeType.MDU, mapBuilder,
				InvMdu.class, queryParameters);

	}

	@Override
	protected DataProvider<MduType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchMduTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getMduService().saveMdu((InvMdu) this.getInvNode(), false, getSelectedVersionId());
		if (!isEditView) {
			this.forcePageLeaving = true;
//			UcmdbUIUtils.navigate("inv/mdu-page/" + this.editedElement.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_MDU_PAGE);
		}
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.MDU;
	}

	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getMduLayerService().getLayerId();
	}
}
