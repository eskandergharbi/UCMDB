package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.AtmSwitchType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAtmSwitch;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.provider.DataProvider;

public class AtmSwitchEditComponent extends NetworkElementEditComponent<InvAtmSwitch, AtmSwitchType> {

	/**
	 * 
	 */
	private static final long serialVersionUID = -7301656383189233361L;

	public AtmSwitchEditComponent(String elementId, GisContext mapBuilder, Map<String, List<String>> queryParameters) {
		super(UcmdbServices.getInstance().getInvAtmSwitchService(), elementId, PossibleNodeType.ATMSwitch,
				mapBuilder, InvAtmSwitch.class, queryParameters);
	}

	@Override
	protected DataProvider<AtmSwitchType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchAtmSwitchTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getAtmSwitchServcie().saveAtmSwitch((InvAtmSwitch) this.getInvNode(),
				getSelectedVersionId(), false);
		this.forcePageLeaving = true;
//		UcmdbUIUtils.navigate("inv/atm-switch/" + this.editedElement.getObjectId() + "/general");
		UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_ATM_SWITCH);
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.ATMSwitch;
	}

	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getAtmSwitchLayerService().getLayerId();
	}

}
