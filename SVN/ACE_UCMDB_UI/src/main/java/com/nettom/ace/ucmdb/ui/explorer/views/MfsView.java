package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMfs;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvMfs;
import com.nettom.ace.ucmdb.domain.service.view.InvMfsService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.MfsCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.NetworkElementEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.QueryParameters;

public class MfsView extends NetworkElementEntityCrudView<InvMfs, String> {

	private static final long serialVersionUID = 3473904138357048006L;

	private static final String NEW_MFS = getTranslation("ucmdb.view.mfs.add-buttom");

	public MfsView(InvMfsService service) {
		super(QInvMfs.invMfs, service, PossibleNodeType.MFS,UcmdbServices.getInstance().getMfsLayerService());

		StringPath versionId = QInvMfs.invMfs.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_MFS);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_MFS);
		newBtn.setId("ADD_NODE");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_MFS))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_MFS_PAGE_GENERAL, param);
		});
		addImportCsvButton(MfsCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/mfs-page/" + element.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_MFS_PAGE);
		}, (element) -> {
			delete(element);
		}, true);

		super.setupGrid();

		addLocaleDateColumn(InvMfs::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvMfs.invMfs.insertdate);
		addLocaleDateColumn(InvMfs::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvMfs.invMfs.changedate);
	}

	private void delete(InvMfs node) {
		try {
			UcmdbServices.getInstance().getMfsService().deleteMfs((InvMfs) node);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.MFS_SHOW_REPORT);
	}
}
