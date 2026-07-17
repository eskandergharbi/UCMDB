package com.nettom.ace.ucmdb.ui.views.networkelement;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.GNodeBType;
import com.nettom.ace.ucmdb.domain.model.catalog.NodeType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvGNodeB;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.provider.DataProvider;

public class GNodeBEditComponent extends NetworkElementEditComponent<InvGNodeB,GNodeBType>{

	/**
	 *
	 */
	private static final long serialVersionUID = -1978824757085895387L;

	public GNodeBEditComponent(String elementId,GisContext gmapBuilder) {
		super(UcmdbServices.getInstance().getInvGNodeBService(),elementId,PossibleNodeType.gNodeB,gmapBuilder,InvGNodeB.class);
	}

	@Override
	protected DataProvider<? extends NodeType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchGNodeBTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getInvGNodeBService().save(this.getInvNode());
		this.forcePageLeaving=true ;
//		UcmdbUIUtils.navigate("inv/gnodeb/" + this.editedElement.getObjectId() + "/general");
		UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_GNODEB);


	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.gNodeB;
	}

	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getgNodeBLayerService().getLayerId();
	}
}
