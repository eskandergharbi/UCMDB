package com.nettom.ace.ucmdb.ui.page;

import com.nettom.ace.ucmdb.domain.model.cr.view.InvCrLog;
import com.nettom.ace.ucmdb.domain.service.cr.InvCrLogService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.staticelement.StaticElementLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.crlog.CrLogViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.crlog.InvCrLogEditContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(StaticElementLayout.class)
public class CrLogPage extends UcmdbAbstractPage<InvCrLog, String> {

	private static final long serialVersionUID = 5802786860434142854L;

	private static final String CR_LOG = getTranslation("ucmdb.view.crLog");
	private static final String EDIT_CR_LOG = getTranslation("ucmdb.view.crLog.edit-buttom");

	public CrLogPage(InvCrLogService crLogService) {
		super(crLogService);
		reportTab = openTab(getReportTabTitle(), CrLogViewContainer.class, false, null,
				UcmdbActionConst.CR_LOG_SHOW_REPORT);
	}

	@Override
	protected String getReportTabTitle() {
		return CR_LOG;
	}

	@Override
	protected InvCrLog loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvCrLogService().findByCrId(editedelementId);
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Cr Log", EDIT_CR_LOG, InvCrLogEditContainer.class, InvCrLogEditContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CR_LOG_SHOW_REPORT);
	}
}