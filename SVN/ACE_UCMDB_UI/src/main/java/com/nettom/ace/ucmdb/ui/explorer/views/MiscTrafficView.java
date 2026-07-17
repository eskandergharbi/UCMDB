package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMiscTraffic;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvMiscTraffic;
import com.nettom.ace.ucmdb.domain.service.view.InvMiscTrafficService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.MiscTrafficCsvImportContainer;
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

public class MiscTrafficView extends GenericEntityCrudView<InvMiscTraffic, String> {

	private static final long serialVersionUID = -2631621170007902165L;

	private InvMiscTrafficService invMiscTrafficService;

	public static final String NEW_MISC_TRAFFIC = getTranslation("ucmdb.view.misc-traffic.add-buttom");

	public MiscTrafficView(InvMiscTrafficService service) {
		super(QInvMiscTraffic.invMiscTraffic, service, PossibleNodeType.MiscTraffic,UcmdbServices.getInstance().getiT_MiscLayerService());
		this.invMiscTrafficService = service;

		StringPath versionId = QInvMiscTraffic.invMiscTraffic.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_IT_MISC_TRAFFIC);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_MISC_TRAFFIC);
		newBtn.setId("ADD_MISC_TRAFFIC");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_IT_MISC_TRAFFIC))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_MISC_TRAFFIC_GENERAL, param);
		});

		addImportCsvButton(MiscTrafficCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/misc-traffic/" + element.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_MISC_TRAFFIC);
		}, (element) -> {
			delete(element);
		});

		super.setupGrid();
	}

	private void delete(InvMiscTraffic invMiscTraffic) {
		try {
			this.invMiscTrafficService.delete((InvMiscTraffic) invMiscTraffic);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.showErrorNotification("Error", e);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.IT_MISC_TRAFFIC_SHOW_REPORT);
	}
}
