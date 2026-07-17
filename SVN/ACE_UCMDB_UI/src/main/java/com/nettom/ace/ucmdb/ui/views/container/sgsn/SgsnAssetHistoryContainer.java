package com.nettom.ace.ucmdb.ui.views.container.sgsn;

import java.util.Collections;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.history.HistoryContainer;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.vaadin.flow.router.Route;

@Route(value = "sgsn/asset-history", layout = InvSgsnDetailsView.class)
public class SgsnAssetHistoryContainer extends HistoryContainer {

    private static final long serialVersionUID = 1L;

    @Override
    protected List<String> getElemenType() {
        return Collections.singletonList(PossibleNodeType.SGSN.name());
    }



    protected boolean canActivate() {
        return SecurityUtils.isAccessGranted(UcmdbActionConst.SGSN_ASSET_HISTORY);
    }
}

