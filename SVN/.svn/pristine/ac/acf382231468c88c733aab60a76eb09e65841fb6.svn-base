package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRepeater;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvRepeater;
import com.nettom.ace.ucmdb.domain.service.view.InvRepeaterService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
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

public class RepeaterView extends GenericEntityCrudView<InvRepeater, String> {

	private static final long serialVersionUID = 1969421037718868054L;

	public static final String NEW_REPEATER = getTranslation("ucmdb.view.new-repeater");

	public RepeaterView(InvRepeaterService service) {
		super(QInvRepeater.invRepeater, service, PossibleNodeType.Repeater);
		StringPath versionId = QInvRepeater.invRepeater.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
 		dataProvider.setFilter(p);
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_REPEATER);
		}, (element) -> {
			delete(element);
		});

		super.setupGrid();
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_REPEATER);
		newBtn.setId("ADD_REPEATER");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_REPEATER))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_REPEATER_GENERAL, param);
		});

		addToolbarButton(newBtn);
		super.addButtons();
	}

	private void delete(InvRepeater repeater) {
		try {
			UcmdbServices.getInstance().getRepeaterService().deleteRepeater((InvRepeater) repeater);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			getLogger().error("Error while deleting repeater", e);
			NotificationManager.autoCloseableErrorNotification("Error", 3000, e);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.REPEATER_SHOW_REPORT);
	}
}
