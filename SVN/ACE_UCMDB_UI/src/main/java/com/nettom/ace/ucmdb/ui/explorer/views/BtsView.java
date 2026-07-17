package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.transaction.UnexpectedRollbackException;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBts;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvBts;
import com.nettom.ace.ucmdb.domain.service.view.InvBtsService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NavigationParam;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.BtsCsvImportContainer;
import com.nettom.ace.ucmdb.ui.csvimport.containers.InterfaceConfigurationCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.NetworkElementEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.crud.Crud.SaveEvent;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.shared.Registration;

public class BtsView extends NetworkElementEntityCrudView<InvBts, String> {

	private static final long serialVersionUID = 1L;

	private static final String NEW_BTS = getTranslation("ucmdb.view.bts.add-buttom");
	public static final String INTERFACE_CONFIGURATION = getTranslation("ucmdb.view.interface.configuration");

	public BtsView(InvBtsService service) {
		super(QInvBts.invBts, service, PossibleNodeType.BTS, UcmdbServices.getInstance().getBtsLayerService());
		StringPath versionId = QInvBts.invBts.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		Predicate addRealBtsFilter = filters.addFilter(QInvBts.invBts.dType, QInvBts.invBts.dType.eq("Bts"));
		dataProvider.setFilter(addRealBtsFilter);
 		exportItem(UcmdbActionConst.EXPORT_BTS);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_BTS);
		newBtn.setId("ADD_NODE");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_BTS))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap<String, List<String>>();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			
			NavigationParam navigationParam = new NavigationParam();
			navigationParam.setActionId(UcmdbActionConst.CREATE_BTS);
			navigationParam.setLocation(AppRouteConstant.INV_BTS_GENERAL);
			navigationParam.setQueryParameters(param);
			
			UcmdbUIUtils.navigateParam(navigationParam);
		});
		addToolbarComponent(newBtn);
		addImportCsvComponent_(BtsCsvImportContainer.class, InterfaceConfigurationCsvImportContainer.class,
				INTERFACE_CONFIGURATION);
//		addImportCsvButton(BtsCsvImportContainer.class);
		// addToolbarButton(newBtn);

		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_BTS_PAGE);
		}, (element) -> {
			delete(element);
		}, true);
		super.setupGrid();

		addLocaleDateColumn(InvBts::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvBts.invBts.insertdate);
		addLocaleDateColumn(InvBts::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvBts.invBts.changedate);
		addLocaleDateColumn(InvBts::getProvisionedDate, "provisionedDate", UcmdbConstant.PROVISIONED_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvBts.invBts.provisionedDate);
	}

	private void delete(InvNode bts) {
		try {
			UcmdbServices.getInstance().getBtsService().deleteBts((InvBts) bts);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		
		} catch (Exception e) {
			getLogger().error("Error while deleting bts", e);
			NotificationManager.autoCloseableErrorNotification("Error", 3000, e);
		}
	}

	@Override
	public Registration addSaveListener(ComponentEventListener<SaveEvent<InvBts>> listener) {
		return super.addSaveListener(listener);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.BTS_SHOW_REPORT);
	}

	@Override
	protected void onAttach(AttachEvent attachEvent) {
		super.onAttach(attachEvent);
	}
}