package com.nettom.ace.ucmdb.ui.views.container.xdslsplitter;

import java.util.Collections;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.history.HistoryContainer;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.vaadin.flow.router.Route;

@Route(value = "xdsl-splitter/asset-history", layout = XDSLSplitterDetailsView.class)
public class XDSLSplitterAssetHistoryContainer extends HistoryContainer {

    private static final long serialVersionUID = 1L;

    @Override
    protected List<String> getElemenType() {
        return Collections.singletonList(PossibleNodeType.XDSL_SPLITTER.name());
    }



    protected boolean canActivate() {
        return SecurityUtils.isAccessGranted(UcmdbActionConst.XDSL_SPLITTER_ASSET_HISTORY);
    }
}

