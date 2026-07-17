package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.XdslBoxType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvXDSLBox;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.provider.DataProvider;

public class XdslBoxEditComponent extends NetworkElementEditComponent<InvXDSLBox, XdslBoxType> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2674636894280635014L;

	public XdslBoxEditComponent(String elementId, GisContext mapBuilder, Map<String, List<String>> queryParameters) {
		super(UcmdbServices.getInstance().getInvXDSLBoxService(), elementId, PossibleNodeType.XDSL_BOX,
				mapBuilder, InvXDSLBox.class, queryParameters);

	}

	@Override
	protected DataProvider<XdslBoxType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchXdslBoxTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getXdslBoxService().saveXdslBox(editedElement, getSelectedVersionId(), false);
		if (!isEditView) {
			this.forcePageLeaving = true;
//			UcmdbUIUtils.navigate("inv/xdsl-box-page/" + this.editedElement.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_XDSL_BOX_PAGE);
		}
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.XDSL_BOX;
	}

	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getXdslBoxLayerService().getLayerId();
	}
}
