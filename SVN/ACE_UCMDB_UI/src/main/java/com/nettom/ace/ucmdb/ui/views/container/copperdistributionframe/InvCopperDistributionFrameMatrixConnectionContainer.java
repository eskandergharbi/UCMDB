package com.nettom.ace.ucmdb.ui.views.container.copperdistributionframe;

import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.CopperDistributionFrameMatrixView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.COPPER_DISTRIBUTION_MATRIX_CONNECTION_CONFIGURE_MDF, layout = CopperDistributionFrameDetailsView.class)
public class InvCopperDistributionFrameMatrixConnectionContainer extends ContentContainer<Mdf> {

    private static final long serialVersionUID = 1L;

    @Override
    public void beforeEnter(BeforeEnterEvent event) {
        super.beforeEnter(event);
        this.removeAll();
        
        this.setHeightFull();
        
        CopperDistributionFrameMatrixView matrixView = new CopperDistributionFrameMatrixView(elementObjectId);
        add(matrixView);
    }

    @Override
    protected boolean canActivate() {
        return SecurityUtils.isAccessGranted(UcmdbActionConst.COPPER_DISTRIBUTION_FRAME_ELEMENT);
    }
}