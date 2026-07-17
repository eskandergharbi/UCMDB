package com.nettom.ace.ucmdb.ui.views.container.transmissionlink;

import java.util.Collections;
import java.util.List;

import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.history.HistoryContainer;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.vaadin.flow.router.Route;

@Route(value = "transmission-link/asset-history", layout = TransmissionLinkDetailsView.class)
public class TransmissionLinkAssetHistoryContainer extends HistoryContainer {

	private static final long serialVersionUID = 1L;

	@Override
	protected List<String> getElemenType() {
	    return Collections.singletonList("TrLink");
	}



	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.TR_LINK_ASSET_HISTORY);
	}

}