package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFOCable;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvFOCable;
import com.nettom.ace.ucmdb.domain.service.view.InvFOCableService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.FOCableCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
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

public class FOCableView extends GenericEntityCrudView<InvFOCable, String> {

	private static final long serialVersionUID = 6767468655230639309L;

	private static final String NEW_FO_CABLE = getTranslation("ucmdb.view.fo-cable.add-buttom");

	public FOCableView(InvFOCableService service) {
		super(QInvFOCable.invFOCable, service, PossibleNodeType.FoCable,UcmdbServices.getInstance().getFoCableLayerService());

		StringPath versionId = QInvFOCable.invFOCable.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);
		exportItem(UcmdbActionConst.EXPORT_FO_CABLE);	
	}



	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/fo-cable/" + element.getName() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getName(), AppRouteConstant.INV_FO_CABLE);
		}, (element) -> {
			delete(element);
		});
		super.setupGrid();
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_FO_CABLE);
		newBtn.setId("ADD_NODE");
		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_FO_CABLE_GENERAL, param);
		});
		
		addImportCsvButton(FOCableCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	private void delete(InvFOCable invFOCable) {
		try {
			UcmdbServices.getInstance().getFoCableService().deleteFoCable(invFOCable.getId(), false);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			getLogger().error("Error while deleting InvFOCable", e);
			NotificationManager.autoCloseableErrorNotification("Error", 3000, e);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.FO_CABLE_SHOW_REPORT);
	}
}
