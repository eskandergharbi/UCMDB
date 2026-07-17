package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.OpticalSplitterType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOpticalSplitter;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.provider.DataProvider;

public class OpticalSplitterEditComponent extends NetworkElementEditComponent<InvOpticalSplitter, OpticalSplitterType> {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5862382205928525188L;

	public OpticalSplitterEditComponent(String elementId, GisContext mapBuilder,
			Map<String, List<String>> queryParameters) {
		super(UcmdbServices.getInstance().getInvOpticalSplitterService(), elementId, PossibleNodeType.Optical_Splitter,
				mapBuilder, InvOpticalSplitter.class, queryParameters);
	}

	protected DataProvider<? extends InvNode, String> getParentNodes() {
		return null;
	}

	@Override
	protected DataProvider<OpticalSplitterType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchOpticalSplitterTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {

		UcmdbServices.getInstance().getOpticalSplitterService()
				.saveOpticalSplitter((InvOpticalSplitter) this.getInvNode(), getSelectedVersionId());
		if (!isEditView) {
			this.forcePageLeaving = true;
//			UcmdbUIUtils.navigate("inv/optical-splitter-page/" + this.editedElement.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(),
					AppRouteConstant.INV_OPTICAL_SPLITTER_PAGE);
		}

	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.Optical_Splitter;
	}

	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getOpticalSplitterLayerService().getLayerId();
	}

}
