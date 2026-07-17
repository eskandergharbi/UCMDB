package com.nettom.ace.ucmdb.ui.views.container.wdm;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvWdm;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.LambdaRouteByNodeView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.WDM_PAGE_LAMBDA_ROUTES, layout = WdmDetailsView.class)
public class LambdaRouteWdmContainer extends ContentContainer<InvWdm> {

    private static final long serialVersionUID = 1L;

    @Override
    public void beforeEnter(BeforeEnterEvent event) {
        super.beforeEnter(event);
        
        String nodeName = null;
        if (elementObjectId != null) {
            Version selectedVersion = (Version) UI.getCurrent().getSession()
                .getAttribute(UcmdbConstant.NETWORK_VERSION);
            String versionId = selectedVersion != null ? selectedVersion.getIdVersion() : null;
            
            NepObject wdm = UcmdbServices.getInstance().getVersionService()
                .loadNepObject(PossibleNodeType.WDM, elementObjectId, versionId);
            if (wdm instanceof InvNode) {
                nodeName = ((InvNode) wdm).getName();
            }
        }
        
        setContent(new LambdaRouteByNodeView(
            UcmdbServices.getInstance().getInvLambdaRouteService(), 
            nodeName,
            elementObjectId
        ));
    }

    @Override
    protected boolean canActivate() {
        return SecurityUtils.isAccessGranted(UcmdbActionConst.LAMBDA_ROUTES_ON_WDM);
    }
}

