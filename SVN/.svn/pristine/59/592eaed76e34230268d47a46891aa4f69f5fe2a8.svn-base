package com.nettom.ace.ucmdb.ui.views.networkelement;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.NodeBType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.router.QueryParameters;

public class NodeBEditComponent extends NetworkElementEditComponent<InvNodeB, NodeBType> {

	private static final long serialVersionUID = 1L;

	public NodeBEditComponent(String elementId, GisContext mapBuilder, QueryParameters queryParameters) {
		super(UcmdbServices.getInstance().getInvNodeBService(), elementId, PossibleNodeType.NodeB, mapBuilder,
				InvNodeB.class, queryParameters.getParameters());
	}

	@Override
	protected void saveAction() throws UcmdbException {

		UcmdbServices.getInstance().getNodeBService().saveNodeB(this.getInvNode(), getSelectedVersionId(), false);
		this.forcePageLeaving = true;
//		UcmdbUIUtils.navigate("inv/nodeb/" + this.editedElement.getObjectId() + "/general");
		UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_NODEB);

	}

	@Override
	protected DataProvider<NodeBType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchNodeBTypes();
	}

	protected DataProvider<? extends InvNode, String> getParentNodes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchRnc(getSelectedVersionId());
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.NodeB;
	}
	
	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getNodeBLayerService().getLayerId();
	}
}
