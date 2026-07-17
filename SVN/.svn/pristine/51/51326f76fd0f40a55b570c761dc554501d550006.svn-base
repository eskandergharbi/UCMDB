package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSmartExtension;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvSmartExtension;
import com.nettom.ace.ucmdb.domain.service.view.InvSmartExtensionService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.SmartExtensionCsvImportContainer;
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

public class SmartExtensionView extends NetworkElementEntityCrudView<InvSmartExtension, String> {

	private static final long serialVersionUID = 5617819416603850934L;

	private static final String NEW_SMART_EXTENSION = getTranslation("ucmdb.view.smart.extension.add-buttom");

	public SmartExtensionView(InvSmartExtensionService service) {
		super(QInvSmartExtension.invSmartExtension, service, PossibleNodeType.SmartExtension,UcmdbServices.getInstance().getSmartExtensionLayerService());

		StringPath versionId = QInvSmartExtension.invSmartExtension.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_SMART_EXTENSION);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_SMART_EXTENSION);
		newBtn.setId("ADD_NODE");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_SMART_EXTENSION))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_SMART_EXTENSION_PAGE_GENERAL, param);
		});

		addImportCsvButton(SmartExtensionCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_SMART_EXTENSION_PAGE);
		}, (element) -> {
			deleteSmartExtension(element);
		}, true);

		super.setupGrid();
	}

	private void deleteSmartExtension(InvSmartExtension node) {
		try {
			UcmdbServices.getInstance().getSmartExtensionService().deleteSmartExtension((InvSmartExtension) node);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SMART_EXTENSION_SHOW_REPORT);
	}
}
