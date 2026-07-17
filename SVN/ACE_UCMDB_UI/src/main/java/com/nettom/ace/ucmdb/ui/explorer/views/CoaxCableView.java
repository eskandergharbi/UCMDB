package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCoaxCable;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvCoaxCable;
import com.nettom.ace.ucmdb.domain.service.view.InvCoaxCableService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NavigationParam;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.CoaxCableCsvImportContainer;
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

public class CoaxCableView extends GenericEntityCrudView<InvCoaxCable, String> {

	private static final long serialVersionUID = 8160036139078942235L;

	protected static final String INSTALL_DATE = getTranslation("ucmdb.view.nodeb.install.date.report");
	protected static final String PROVISIONED_DATE = getTranslation("ucmdb.view.nodeb.provisioned.date.report");
	private static final String NEW_COAX_CABLE = getTranslation("ucmdb.view.coax-cable.add-buttom");

	public CoaxCableView(InvCoaxCableService service) {
		super(QInvCoaxCable.invCoaxCable, service, PossibleNodeType.COAX_CABLE,UcmdbServices.getInstance().getCoaxCableLayerService());

		StringPath versionId = QInvCoaxCable.invCoaxCable.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);
	}
	
	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_COAX_CABLE);
		newBtn.setId("ADD_NODE");
		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			
			NavigationParam navigationParam = new NavigationParam();
			navigationParam.setActionId(UcmdbActionConst.CREATE_COAX_CABLE);
			navigationParam.setLocation(AppRouteConstant.INV_COAX_CABLE_GENERAL);
			navigationParam.setQueryParameters(param);
				
			UcmdbUIUtils.navigateParam(navigationParam);
		});
		
		addImportCsvButton(CoaxCableCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/coax-cable/" + element.getName() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getName(), AppRouteConstant.INV_COAX_CABLE);
		}, (element) -> {
			delete(element);
		});

		super.setupGrid();
		addLocaleDateColumn(InvCoaxCable::getInstallDate, "insertdate", INSTALL_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvCoaxCable.invCoaxCable.installDate);
	}

	private void delete(InvCoaxCable invCoaxCable) {
		try {
			UcmdbServices.getInstance().getCoaxCableService().deleteCoaxCable(invCoaxCable.getId(), false,
					getSelectedVersionId());
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			getLogger().error("Error while deleting InvCoaxCable", e);
			NotificationManager.autoCloseableErrorNotification("Error", 3000, e);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.COAX_CABLE_SHOW_REPORT);
	}
}
