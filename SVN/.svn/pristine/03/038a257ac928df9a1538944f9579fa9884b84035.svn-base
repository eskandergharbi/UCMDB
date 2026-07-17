package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.XDSLSplitterType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvXDSLSplitter;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.provider.DataProvider;

public class XDSLSplitterEditComponent extends NetworkElementEditComponent<InvXDSLSplitter, XDSLSplitterType> {

	/**
	 * 
	 */
	private static final long serialVersionUID = -8761040321538207814L;

	public XDSLSplitterEditComponent(String elementId, GisContext mapBuilder, Map<String, List<String>> queryParameters) {
		super(UcmdbServices.getInstance().getInvXdslSplitterService(), elementId, PossibleNodeType.XDSL_SPLITTER,
				mapBuilder, InvXDSLSplitter.class, queryParameters);

	}

	@Override
	protected DataProvider<XDSLSplitterType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchXDSLSplitterTypeTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {

		UcmdbServices.getInstance().getXdslSplitterService().saveXDSLSplitter((InvXDSLSplitter) this.getInvNode(),
				getSelectedVersionId(), false);

		if (!isEditView) {
			this.forcePageLeaving = true;
//			UcmdbUIUtils.navigate("inv/xdsl-splitter-page/" + this.editedElement.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_XDSL_SPLITTER_PAGE);
		}

	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.XDSL_SPLITTER;
	}

	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getXdslSplitterLayerService().getLayerId();
	}
}
