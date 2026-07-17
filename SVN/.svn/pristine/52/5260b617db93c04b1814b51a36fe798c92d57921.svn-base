package com.nettom.ace.ucmdb.ui.views.container.bsc;

import java.util.Collections;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.history.HistoryContainer;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.vaadin.flow.router.Route;

@Route(value = "bsc/asset-history", layout = BscDetailsView.class)
public class BscAssetHistoryContainer extends HistoryContainer {

    private static final long serialVersionUID = 1L;

    @Override
    protected List<String> getElemenType() {
        return Collections.singletonList(PossibleNodeType.BSC.name());
    }


    protected boolean canActivate() {
        return SecurityUtils.isAccessGranted(UcmdbActionConst.BSC_ASSET_HISTORY);
    }
}
