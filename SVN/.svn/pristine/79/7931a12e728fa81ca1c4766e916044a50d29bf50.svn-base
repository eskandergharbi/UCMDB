package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaRouteHop;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.GenericTreeGridView;
import com.nettom.ace.ucmdb.ui.explorer.dataprovider.LambdaRouteHopDataProvider;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.vaadin.flow.data.provider.hierarchy.AbstractBackEndHierarchicalDataProvider;

public class LambdaRouteHopView extends
		GenericTreeGridView<InvLambdaRouteHop, Void, AbstractBackEndHierarchicalDataProvider<InvLambdaRouteHop, Void>> {

	LambdaRouteHopDataProvider dataProvider = new LambdaRouteHopDataProvider();

	public LambdaRouteHopView(String objectId, LambdaRouteHopDataProvider dataProvider) {
		super(dataProvider);
		// TODO Auto-generated constructor stub
	}

	private static final long serialVersionUID = -49609815668011490L;

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.LAMBDA_ROUTE_SHOW_REPORT);
	}

}
