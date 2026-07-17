package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsArea;
import com.nettom.ace.ucmdb.domain.model.network.zone.QNpsArea;
import com.nettom.ace.ucmdb.domain.service.zone.NpsAreaService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.csvimport.containers.RegionCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.NetworkElementEntityCrudView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;

public class NpsAreaView extends NetworkElementEntityCrudView<NpsArea,String> {

	private static final long serialVersionUID = 1L;

//	private static final String NEW_BTS = getTranslation("ucmdb.view.bts.add-buttom");

	public NpsAreaView(NpsAreaService service) {
		super(QNpsArea.npsArea, service, PossibleNodeType.Region);

//		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
//		dataProvider.setFilter(selectedVersion);
		exportItem(UcmdbActionConst.EXPORT_REGION);
	}

	@Override
	protected void addButtons() {
//		Button newBtn = new Button(NEW_REGION);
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
		
		addImportCsvButton(RegionCsvImportContainer.class);
//		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
//		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/bts_page/" + element.getObjectId() + "/general");
//		}, (element) -> {
//			delete(element);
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

//	@Override
//	public Registration addSaveListener(ComponentEventListener<SaveEvent<InvBts>> listener) {
//		return super.addSaveListener(listener);
//	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.REGION_SHOW_REPORT);
	}
}