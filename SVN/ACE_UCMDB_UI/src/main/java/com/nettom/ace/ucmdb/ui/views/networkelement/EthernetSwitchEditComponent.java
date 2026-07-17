package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.EthernetSwitchType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvEthernetSwitch;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.provider.DataProvider;

public class EthernetSwitchEditComponent extends NetworkElementEditComponent<InvEthernetSwitch, EthernetSwitchType> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 848045622058803317L;

	public EthernetSwitchEditComponent(String elementId, GisContext mapBuilder,
			Map<String, List<String>> queryParameters) {
		super(UcmdbServices.getInstance().getInvEthernetSwitchService(), elementId, PossibleNodeType.EthernetSwitch,
				mapBuilder, InvEthernetSwitch.class, queryParameters);

	}

	@Override
	protected DataProvider<EthernetSwitchType, String> getNodeTypes() {

		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchEthernetSwitchTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getEthernetSwitchService().saveEthernetSwitch(editedElement, getSelectedVersionId(),
				false);
		this.forcePageLeaving = true;
//			UcmdbUIUtils.navigate("inv/ethernet-switch-page/" + this.editedElement.getObjectId() + "/general");
		UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_ETHERNET_SWITCH_PAGE);
	}

	@Override
	protected PointElementType getPointElementType() {

		return PointElementType.EthernetSwitch;
	}

	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getEthernetSwitchLayerService().getLayerId();
	}

}
