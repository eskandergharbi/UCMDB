package com.nettom.ace.ucmdb.ui.views.container.fiberdistributionframe;

import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.FiberDistributionFrameMatrixView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.FIBER_DISTRIBUTION_MATRIX_CONNECTION_CONFIGURE_ODF, layout = FiberDistributionFrameDetailsView.class)
public class InvFiberDistributionFrameMatrixConnectionContainer extends ContentContainer<Odf> {

    private static final long serialVersionUID = 1L;

    @Override
    public void beforeEnter(BeforeEnterEvent event) {
        super.beforeEnter(event);
        this.removeAll();
        
        // On s'assure que le container n'impose pas un centrage
        this.setHeightFull();
        
        // elementObjectId contient l'ID (ex: "azea")
        FiberDistributionFrameMatrixView matrixView = new FiberDistributionFrameMatrixView(elementObjectId);
        add(matrixView);
    }

    @Override
    protected boolean canActivate() {
        return SecurityUtils.isAccessGranted(UcmdbActionConst.FIBER_DISTRIBUTION_FRAME_ELEMENT);
    }
}