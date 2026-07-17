package com.nettom.ace.ucmdb.ui.views.container.copperdistributionframe;

import java.util.Collections;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.history.HistoryContainer;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.vaadin.flow.router.Route;

@Route(value = "cdf/asset-history", layout = CopperDistributionFrameDetailsView.class)
public class CopperDistributionFrameAssetHistoryContainer extends HistoryContainer {

	private static final long serialVersionUID = 1L;

	@Override
	protected List<String> getElemenType() {
	    return Collections.singletonList(PossibleNodeType.COPPER_DISTRIBUTION_FRAME.name());
	}


	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.COPPER_DISTRIBUTION_FRAME_ASSET_HISTORY);
	}

}