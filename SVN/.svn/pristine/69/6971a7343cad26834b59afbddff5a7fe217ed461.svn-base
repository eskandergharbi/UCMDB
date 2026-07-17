package com.nettom.ace.ucmdb.ui.views.container.coppercable;

import java.util.Collections;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.history.HistoryContainer;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.vaadin.flow.router.Route;

@Route(value = "copper-cable/asset-history", layout = CopperCableDetailsView.class)
public class CopperCableAssetHistoryContainer extends HistoryContainer {

	private static final long serialVersionUID = 1L;

	@Override
	protected List<String> getElemenType() {
	    return Collections.singletonList(PossibleNodeType.CopperCable.name());
	}


	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.COPPER_CABLE_ASSET_HISTORY);
	}

}
