package com.nettom.ace.ucmdb.ui.views.container.router;

import java.util.Collections;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.history.HistoryContainer;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.vaadin.flow.router.Route;

@Route(value = "router/asset-history", layout = RouterDetailView.class)
public class RouterAssetHistoryContainer extends HistoryContainer {

	private static final long serialVersionUID = 1L;

	@Override
	protected List<String> getElemenType() {
	    return Collections.singletonList(PossibleNodeType.Router.name());
	}



	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ROUTER_ASSET_HISTORY);
	}

}
