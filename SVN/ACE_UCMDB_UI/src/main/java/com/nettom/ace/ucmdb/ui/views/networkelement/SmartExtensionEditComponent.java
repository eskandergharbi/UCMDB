package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.SmartExtensionType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSmartExtension;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.provider.DataProvider;

public class SmartExtensionEditComponent extends NetworkElementEditComponent<InvSmartExtension, SmartExtensionType> {

	/**
	 * 
	 */
	private static final long serialVersionUID = -7598806708444043557L;

	public SmartExtensionEditComponent(String elementId, GisContext mapBuilder,
			Map<String, List<String>> queryParameters) {
		super(UcmdbServices.getInstance().getInvSmartExtensionService(), elementId, PossibleNodeType.SmartExtension,
				mapBuilder, InvSmartExtension.class, queryParameters);
	}

	@Override
	protected DataProvider<SmartExtensionType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchSmartExtensionTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getSmartExtensionService().saveSmartExtension(editedElement, getSelectedVersionId(),
				false);
		if (!isEditView) {
			this.forcePageLeaving = true;
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(),
					AppRouteConstant.INV_SMART_EXTENSION_PAGE);
		}
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.SmartExtension;
	}

	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getSmartExtensionLayerService().getLayerId();
	}

}
