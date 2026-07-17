package com.nettom.ace.ucmdb.ui.views.container.coaxcable;

import java.util.Collections;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.history.HistoryContainer;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.vaadin.flow.router.Route;

@Route(value = "coax-cable/asset-history", layout = CoaxCableDetailsView.class)
public class CoaxCableAssetHistoryContainer extends HistoryContainer {

	private static final long serialVersionUID = 1L;

	@Override
	protected List<String> getElemenType() {
	    return Collections.singletonList(PossibleNodeType.COAX_CABLE.name());
	}

	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.COAX_CABLE_ASSET_HISTORY);
	}
}