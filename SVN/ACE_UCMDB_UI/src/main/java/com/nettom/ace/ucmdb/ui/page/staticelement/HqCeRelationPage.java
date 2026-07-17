package com.nettom.ace.ucmdb.ui.page.staticelement;

import com.nettom.ace.ucmdb.domain.model.view.hq.ce.InvHqCeRelation;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.staticelement.StaticElementLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.hqce.HqCeEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.staticelement.HqCeRelationViewContainer;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;


@ParentLayout(StaticElementLayout.class)
public class HqCeRelationPage extends UcmdbAbstractPage<InvHqCeRelation, String> {

	private static final long serialVersionUID = 1L;

	public HqCeRelationPage() {
		super(UcmdbServiceProvider.getInstance().getInvHqCeRelationService());
		reportTab = openTab(getReportTabTitle(), HqCeRelationViewContainer.class, false, null,
				UcmdbActionConst.HQ_CE_RELATION_SHOW_REPORT);
	}

	@Override
	protected String getReportTabTitle() {
		return "HQ CE Relation";
	}
    
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New HQ CE Relation", "Edit HQ CE", HqCeEditContainer.class, HqCeEditContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.HQ_CE_RELATION_SHOW_REPORT);
	}
}
