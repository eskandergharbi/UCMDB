package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.cr.view.InvCrLog;
import com.nettom.ace.ucmdb.domain.model.cr.view.QInvCrLog;
import com.nettom.ace.ucmdb.domain.service.cr.InvCrLogService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.staticelement.CrLogsAndTicketManagementPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.CR_LOGS_, layout = CrLogsAndTicketManagementPage.class)
public class CrLogView extends GenericEntityCrudView<InvCrLog, String> {

	private static final long serialVersionUID = 1L;

	public CrLogView(InvCrLogService service) {
		super(QInvCrLog.invCrLog, service);
	}

	@Override
	protected void setupGrid() {
		addColumn(InvCrLog::getCrId, "CR_ID_KEY", "Cr Id", QInvCrLog.invCrLog.crId);
		addColumn(InvCrLog::getTaskId, "TASK_ID_KEY", "Task Id", QInvCrLog.invCrLog.taskId);
		addColumn(InvCrLog::getInsertBy, "INSERTED_BY", "Inserted By", QInvCrLog.invCrLog.insertBy);
		addColumn(InvCrLog::getChangedby, "CHNAGED_BY", "Changed By", QInvCrLog.invCrLog.changedby);
		addLocaleDateColumn(InvCrLog::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvCrLog.invCrLog.insertdate);
		addLocaleDateColumn(InvCrLog::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvCrLog.invCrLog.changedate);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CR_LOG_SHOW_REPORT);
	}
}
