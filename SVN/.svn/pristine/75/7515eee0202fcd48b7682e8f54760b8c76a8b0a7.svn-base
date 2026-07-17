package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.PortConnection;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.QPortConnection;
import com.nettom.ace.ucmdb.domain.service.physicalconfiguration.PortConnectionService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.csvimport.containers.PortConnectionCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.NetworkElementEntityCrudView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;

public class PortConnectionView extends NetworkElementEntityCrudView<PortConnection,String> {

	private static final long serialVersionUID = 1L;

//	private static final String NEW_PORT_CONNECTION = getTranslation("ucmdb.view.port.connection.add-buttom");

	public PortConnectionView(PortConnectionService service) {
		super(QPortConnection.portConnection, service, PossibleNodeType.NECONNECTION);

		exportItem(UcmdbActionConst.EXPORT_BTS);
	}

	@Override
	protected void addButtons() {
//		Button newBtn = new Button(NEW_PORT_CONNECTION);
//		newBtn.setId("ADD_NODE");
//
//		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_BTS))
//			newBtn.setEnabled(false);
//		else
//			newBtn.setEnabled(true);
//
//		newBtn.addClickListener(element -> {
//
//			Map<String, List<String>> parameters = new HashMap();
//			parameters.put(AppConst.CREATE, Arrays.asList("true"));
//			QueryParameters param = new QueryParameters(parameters);
//			UcmdbUIUtils.navigate("inv/bts_page/general", param);
//		});
		
		addImportCsvButton(PortConnectionCsvImportContainer.class);
//		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
//		addActionsColumn((element) -> {
////			UcmdbUIUtils.navigate("inv/port_connection/" + element.getPortConnectionKey()+ "/general");
//		}, (element) -> {
////			delete(element);
//		}, true);
		super.setupGrid();

//		addLocaleDateColumn(InvBts::getInsertdate, "INSERT_DATE_KEY", UcmdbConstant.INSERT_DATE,
//				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvBts.invBts.insertdate);
//		addLocaleDateColumn(InvBts::getChangedate, "CHANGE_DATE_KEY", UcmdbConstant.UPDATE_DATE,
//				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvBts.invBts.changedate);
//		addLocaleDateColumn(InvBts::getProvisionedDate, "PROVISIONED_DATE_KEY", UcmdbConstant.PROVISIONED_DATE,
//				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvBts.invBts.provisionedDate);
	}

//	private void delete(InvNode bts) {
//		try {
//			UcmdbServices.getInstance().getBtsService().deleteBts((InvBts) bts);
//			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
//			getDataProvider().refreshAll();
//		} catch (UnexpectedRollbackException ure) {
//			getLogger().error("Transaction failed (rollback-only)", ure);
//			NotificationManager.autoCloseableErrorNotification("Rollback error", 3000, ure);
//		} catch (Exception e) {
//			getLogger().error("Error while deleting bts", e);
//			NotificationManager.autoCloseableErrorNotification("Error", 3000, e);
//		}
//	}
//
//	@Override
//	public Registration addSaveListener(ComponentEventListener<SaveEvent<InvBts>> listener) {
//		return super.addSaveListener(listener);
//	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.PORT_CONNECTION_SHOW_REPORT);
	}
}