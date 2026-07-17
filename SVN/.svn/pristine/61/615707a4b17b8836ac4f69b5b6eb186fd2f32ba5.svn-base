package com.nettom.ace.ucmdb.ui.views.container.site;

import java.util.Collections;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.history.HistoryContainer;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.vaadin.flow.router.Route;

@Route(value = "detailed-site/asset-history", layout = SiteDetailsView.class)
public class SiteAssetHistoryContainer extends HistoryContainer {

	private static final long serialVersionUID = 1L;

	@Override
	protected List<String> getElemenType() {
	    return Collections.singletonList(PossibleNodeType.FIBER_DISTRIBUTION_FRAME.name());
	}

	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SITE_ASSET_HISTORY);
	}

}