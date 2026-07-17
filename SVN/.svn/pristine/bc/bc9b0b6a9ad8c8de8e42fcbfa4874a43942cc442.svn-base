package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.OntType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOnt;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.provider.DataProvider;

public class OntEditComponent extends NetworkElementEditComponent<InvOnt, OntType> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3172911031981221924L;

	public OntEditComponent(String elementId, GisContext mapBuilder, Map<String, List<String>> queryParameters) {
		super(UcmdbServices.getInstance().getInvOntService(), elementId, PossibleNodeType.ONT, mapBuilder,
				InvOnt.class, queryParameters);
	}

	@Override
	protected DataProvider<OntType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchOntTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getOntService().saveOnt(editedElement, getSelectedVersionId(), false);
		if (!isEditView) {
			this.forcePageLeaving = true;
//			UcmdbUIUtils.navigate("inv/ont-page/" + this.editedElement.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_ONT_PAGE);
		}
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.ONT;
	}

	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getOntLayerService().getLayerId();
	}

}
