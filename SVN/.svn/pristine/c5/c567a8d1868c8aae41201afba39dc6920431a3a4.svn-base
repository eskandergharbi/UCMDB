package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.mobinets.nep.client.backend.service.EntityService;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBsc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvBsc;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NavigationParam;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.BscCsvImportContainer;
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

public class BscView extends NetworkElementEntityCrudView<InvBsc, String> {

	private static final long serialVersionUID = 2191678354113149014L;

	protected static final String INSERT_DATE = getTranslation("ucmdb.view.nodeb.insert.date.report");
	protected static final String CHANGE_DATE = getTranslation("ucmdb.view.nodeb.change.date.report");
	protected static final String PROVISIONED_DATE = getTranslation("ucmdb.view.nodeb.provisioned.date.report");

	private static final String NEW_BSC = getTranslation("ucmdb.view.bsc.add-buttom");;

	public BscView(EntityService<InvBsc, String> service) {
		super(QInvBsc.invBsc, service, PossibleNodeType.BSC,UcmdbServices.getInstance().getBscLayerService());

		StringPath versionId = QInvBsc.invBsc.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		Predicate addRealBscFilter = filters.addFilter(QInvBsc.invBsc.dType,QInvBsc.invBsc.dType.eq("Bsc"));
		dataProvider.setFilter(p);
		dataProvider.setFilter(addRealBscFilter);
		exportItem(UcmdbActionConst.EXPORT_BSC);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_BSC);
		newBtn.setId("ADD_BSC");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_BSC))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put("create", Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			
			NavigationParam navigationParam = new NavigationParam();
			navigationParam.setActionId(UcmdbActionConst.CREATE_BSC);
			navigationParam.setLocation(AppRouteConstant.INV_BSC_PAGE_GENERAL);
			navigationParam.setQueryParameters(param);
			
			UcmdbUIUtils.navigateParam(navigationParam);
			
			UcmdbUIUtils.navigate(AppRouteConstant.INV_BSC_PAGE_GENERAL, param);
		});
		
		addImportCsvButton(BscCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_BSC_PAGE);
		}, (element) -> {

			deleteBsc(element);

		},true);
		super.setupGrid();

		addLocaleDateColumn(InvBsc::getInsertdate, "insertdate", INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvBsc.invBsc.insertdate);
		addLocaleDateColumn(InvBsc::getChangedate, "changedate", CHANGE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvBsc.invBsc.changedate);
		addLocaleDateColumn(InvBsc::getProvisionedDate, "provisionedDate", PROVISIONED_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvBsc.invBsc.provisionedDate);
	}

	private void deleteBsc(InvNode bsc) {
		try {
			UcmdbServices.getInstance().getBscService().deleteBsc((InvBsc) bsc);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			getLogger().error("Error while dleleting bsc", e);
			NotificationManager.autoCloseableErrorNotification("Error", 3000, e);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.BSC_SHOW_REPORT);
	}
}
