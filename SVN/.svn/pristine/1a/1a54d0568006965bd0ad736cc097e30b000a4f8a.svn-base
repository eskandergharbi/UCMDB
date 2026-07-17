package com.nettom.ace.ucmdb.ui.views.container.nodeb;

import java.util.Collections;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.history.HistoryContainer;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.vaadin.flow.router.Route;

@Route(value = "nodeb/asset-history", layout = NodeBDetailsView.class)
public class NodebAssetHistoryContainer extends HistoryContainer {

    private static final long serialVersionUID = 1L;

    @Override
    protected List<String> getElemenType() {
        return Collections.singletonList(PossibleNodeType.NodeB.name());
    }



    protected boolean canActivate() {
        return SecurityUtils.isAccessGranted(UcmdbActionConst.NODEB_ASSET_HISTORY);
    }
}

