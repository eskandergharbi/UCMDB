package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvXDSLBox;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvXDSLBox;
import com.nettom.ace.ucmdb.domain.service.view.InvXDSLBoxService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.XdslBoxCsvImportContainer;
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

public class XDSLBoxView extends NetworkElementEntityCrudView<InvXDSLBox, String> {

	private static final long serialVersionUID = -7808753615328171012L;

	private static final String NEW_XDSL_BOX = getTranslation("ucmdb.view.xdsl.box.add-buttom");

	public XDSLBoxView(InvXDSLBoxService service) {
		super(QInvXDSLBox.invXDSLBox, service, PossibleNodeType.XDSL_BOX,UcmdbServices.getInstance().getXdslBoxLayerService());

		StringPath versionId = QInvXDSLBox.invXDSLBox.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);
		exportItem(UcmdbActionConst.EXPORT_XDSL_BOX);
	}

	
	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_XDSL_BOX);
		newBtn.setId("ADD_NODE");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_XDSL_BOX))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_XDSL_BOX_PAGE_GENERAL, param);
		});
		
		addImportCsvButton(XdslBoxCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/xdsl-box-page/" + element.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_XDSL_BOX_PAGE);
		}, (element) -> deleteXdslBox(element), true);

		super.setupGrid();
	}

	private void deleteXdslBox(InvXDSLBox node) {
		try {
			UcmdbServices.getInstance().getXdslBoxService().deleteXdslBox((InvXDSLBox) node);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.XDSL_BOX_SHOW_REPORT);
	}
}
