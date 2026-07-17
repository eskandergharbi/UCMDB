package com.nettom.ace.ucmdb.ui.history;

import java.util.Collections;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.site.SiteDetailsView;
import com.vaadin.flow.router.Route;

@Route(value = "site/asset-history", layout = SiteDetailsView.class)
public class SiteAssetHistoryContainer extends HistoryContainer {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	protected List<String> getElemenType() {
	    return Collections.singletonList(PossibleNodeType.Site.name());
	}
	@Override
	protected Boolean isGlobalReport() {
		return true;
	}

	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SITE_ASSET_HISTORY);
	}

}
