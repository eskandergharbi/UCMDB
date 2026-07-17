package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Collections;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.history.HistoryContainer;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.vaadin.flow.router.Route;


@Route(value = AppRouteConstant.CONFIGURED_RING_HISTORY,layout = InventoryLayout.class)
public class ConfiguredRingHistoryView extends HistoryContainer{
	/**
	 * 
	 */
	private static final long serialVersionUID = -6449212277324837733L;
	

	@Override
	protected List<String> getElemenType() {
	    return Collections.singletonList(PossibleNodeType.CONFIGURED_RING.name());
	}
	@Override
	protected Boolean isGlobalReport() {
		return true;
	}

	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CONFIGURED_RING_SHOW_HISTORY);
	}

}
