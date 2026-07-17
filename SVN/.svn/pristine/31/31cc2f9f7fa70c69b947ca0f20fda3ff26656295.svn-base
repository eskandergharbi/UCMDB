package com.nettom.ace.ucmdb.ui.views.container.gnodeb;

import java.util.Collections;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.history.HistoryContainer;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.vaadin.flow.router.Route;

@Route(value = "gnodeb/asset-history", layout = GNodeBDetailsView.class)
public class GnodebAssetHistoryContainer extends HistoryContainer {

    private static final long serialVersionUID = 1L;

    @Override
    protected List<String> getElemenType() {
        return Collections.singletonList(PossibleNodeType.gNodeB.name());
    }

    protected boolean canActivate() {
        return SecurityUtils.isAccessGranted(UcmdbActionConst.GNODEB_ASSET_HISTORY);
    }
}

