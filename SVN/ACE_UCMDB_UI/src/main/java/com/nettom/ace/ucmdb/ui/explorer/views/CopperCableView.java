package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperCable;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvCopperCable;
import com.nettom.ace.ucmdb.domain.service.view.InvCopperCableService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.CopperCableCsvImportContainer;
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

public class CopperCableView extends GenericEntityCrudView<InvCopperCable, String> {

	private static final long serialVersionUID = -6804229299918222922L;

	protected static final String INSTALL_DATE = getTranslation("ucmdb.view.nodeb.install.date.report");
	protected static final String PROVISIONED_DATE = getTranslation("ucmdb.view.nodeb.provisioned.date.report");
	private static final String NEW_COPPER_CABLE = getTranslation("ucmdb.view.copper-cable.add-buttom");

	public CopperCableView(InvCopperCableService service) {
		super(QInvCopperCable.invCopperCable, service, PossibleNodeType.CopperCable,UcmdbServices.getInstance().getCopperCableLayerService());

		StringPath versionId = QInvCopperCable.invCopperCable.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_COPPER_CABLE);
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/copper-cable/" + element.getName() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getName(), AppRouteConstant.INV_COPPER_CABLE);
		}, (element) -> {
			delete(element);
		});

		super.setupGrid();

		addLocaleDateColumn(InvCopperCable::getInstallDate, "insertdate", INSTALL_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvCopperCable.invCopperCable.installDate);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_COPPER_CABLE);
		newBtn.setId("ADD_NODE");
		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_COPPER_CABLE_GENERAL, param);
		});
		
		addImportCsvButton(CopperCableCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	private void delete(InvCopperCable invCopperCable) {
		try {
			UcmdbServices.getInstance().getCopperCableService().deleteCopperCable(invCopperCable.getId(), false);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			getLogger().error("Error while deleting InvCopperCable", e);
			NotificationManager.autoCloseableErrorNotification("Error", 3000, e);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.COPPER_CABLE_SHOW_REPORT);
	}
}
