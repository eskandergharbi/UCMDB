package com.nettom.ace.ucmdb.ui.views.container.idu;

import java.util.Collections;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.history.HistoryContainer;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.vaadin.flow.router.Route;

@Route(value = "idu/asset-history", layout = IduDetailsView.class)
public class IduAssetHistoryContainer extends HistoryContainer {

    private static final long serialVersionUID = 1L;

    @Override
    protected List<String> getElemenType() {
        return Collections.singletonList(PossibleNodeType.IDU.name());
    }


    protected boolean canActivate() {
        return SecurityUtils.isAccessGranted(UcmdbActionConst.IDU_ASSET_HISTORY);
    }
}