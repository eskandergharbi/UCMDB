package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.HsrpRecord;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.QHsrpRecord;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.service.HsrpRecordService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.HsrpCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.NetworkElementEntityCrudView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.DialogUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.router.QueryParameters;

public class HsrpView extends NetworkElementEntityCrudView<HsrpRecord, String> {

	private static final long serialVersionUID = -7063969820649335034L;

	private static final String NEW_HsrpRecord = getTranslation("ucmdb.view.new.hsrp.record");

	public HsrpView(HsrpRecordService HsrpRecordService) {
		super(QHsrpRecord.hsrpRecord, HsrpRecordService, PossibleNodeType.Hybrid_SGSN);

		StringPath versionId = QHsrpRecord.hsrpRecord.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);
		exportItem(UcmdbActionConst.EXPORT_HSRP);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_HsrpRecord);
		newBtn.setId("ADD_NODE");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_HSRP))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {
			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate("inv/HsrpRecord/general", param);
		});
		
		addImportCsvButton(HsrpCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/gnodeb/" + element.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getId(), "inv/HsrpRecord");
		}, (element) -> {
			Dialog confirmDialog = DialogUtils.createConfirmDialog(element, (node, id) -> {
			});
			confirmDialog.open();
		}, true);
		super.setupGrid();

	}

	private void delete(HsrpRecord element) {
		try {
//			UcmdbServices.getInstance().getHsrpRecordService().delete(element, getSelectedVersionId());
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			getLogger().error("Error while deleting HsrpRecord", e);
			NotificationManager.autoCloseableErrorNotification("Error", 3000, e);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.HSRP_SHOW_REPORT);
	}
}