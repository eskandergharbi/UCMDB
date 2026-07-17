package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.IduTypeCategory;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIdu;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvIdu;
import com.nettom.ace.ucmdb.domain.service.view.InvIduService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.EricssonIduTerminalAndFarEndIdCsvImportContainer;
import com.nettom.ace.ucmdb.ui.csvimport.containers.IduCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.NetworkElementEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.contextmenu.MenuItem;
import com.vaadin.flow.component.menubar.MenuBar;
import com.vaadin.flow.router.QueryParameters;

public class IduView extends NetworkElementEntityCrudView<InvIdu, String> {

	private static final long serialVersionUID = -2911526359075369189L;

	public static final String NEW_IDU = getTranslation("ucmdb.view.idu.add-buttom");
	public static final String ERICSSON_TERMINAL_FAR_END_ID = getTranslation("ucmdb.view.ericsson.terminal.far.end.id");

	private InvIduService invIduService;
	private IduTypeCategory iduTypeCategory;

	
	public IduView(InvIduService service, IduTypeCategory iduTypeCategory) {
		super(QInvIdu.invIdu, service, PossibleNodeType.IDU, UcmdbServices.getInstance().getIduLayerService());
		this.invIduService = service;
		this.iduTypeCategory = iduTypeCategory;

		StringPath versionId = QInvIdu.invIdu.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		if (iduTypeCategory != null) {
			StringPath typeCategoryPath = QInvIdu.invIdu.typeCategory;
			BooleanExpression categoryPredicate = typeCategoryPath.eq(iduTypeCategory.name());
			p = categoryPredicate.and(p);
		}

		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_IDU);
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
		 if (iduTypeCategory != null) {
			Map<String, List<String>> params = new HashMap<>();
			params.put(AppConst.TYPE_CATEGORY, Arrays.asList(UcmdbUIUtils.urlEncode(iduTypeCategory.toString(), AppConst.TYPE_CATEGORY)));
			QueryParameters queryParams = new QueryParameters(params);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_IDU_PAGE + "/" + element.getObjectId() + "/general", queryParams);
		} else {
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_IDU_PAGE);
		}
		}, (element) -> {
			delete(element);

		}, true);

		super.setupGrid();

		addLocaleDateColumn(InvIdu::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvIdu.invIdu.insertdate);
		addLocaleDateColumn(InvIdu::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvIdu.invIdu.changedate);
		addLocaleDateColumn(InvIdu::getProvisionedDate, "provisionedDate", UcmdbConstant.PROVISIONED_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvIdu.invIdu.provisionedDate);
	}

	@Override
	protected void addButtons() {
		String buttonLabel = getButtonLabel();
		Button newBtn = new Button(buttonLabel);
		newBtn.setId(NEW_IDU);

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_IDU))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put("create", Arrays.asList("true"));
			// Add iduTypeCategory to query parameters if present
			if (iduTypeCategory != null) {
				parameters.put(AppConst.TYPE_CATEGORY, Arrays.asList(UcmdbUIUtils.urlEncode(iduTypeCategory.toString(), AppConst.TYPE_CATEGORY)));
			}
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_IDU_PAGE_GENERAL, param);
		});

//		addImportCsvButton(IduCsvImportContainer.class);
		MenuBar menu = (MenuBar) addImportCsvComponent_(IduCsvImportContainer.class, EricssonIduTerminalAndFarEndIdCsvImportContainer.class,
				ERICSSON_TERMINAL_FAR_END_ID);
		
		// Override the menu item label for CSV import if category is present
		if (iduTypeCategory != null && menu != null && menu.getItems().size() > 0) {
			MenuItem importMenuItem = menu.getItems().get(0);
			if (importMenuItem.getSubMenu() != null && importMenuItem.getSubMenu().getItems().size() > 0) {
				MenuItem csvItem = importMenuItem.getSubMenu().getItems().get(0);
				if (csvItem != null) {
					csvItem.setText(getCsvImportLabel());
				}
			}
		}
		
		addToolbarButton(newBtn);
		super.addButtons();

	}
	private String getButtonLabel() {
		if (iduTypeCategory == null) {
			return NEW_IDU;
		}
		switch (iduTypeCategory) {
			case MW_IDU:
				return getTranslation("ucmdb.view.mw-idu.add-button");
			case VSAT_IDU:
				return getTranslation("ucmdb.view.vsat-idu.add-button");
			case REPEATER:
				return getTranslation("ucmdb.view.repeater.add-button");
			default:
				return NEW_IDU;
		}
	}
	
	private String getCsvImportLabel() {
		if (iduTypeCategory == null) {
			return "IDU";
		}
		switch (iduTypeCategory) {
			case MW_IDU:
				return "MW-IDU";
			case VSAT_IDU:
				return "VSAT-IDU";
			case REPEATER:
				return "REPEATER";
			default:
				return "IDU";
		}
	}

	private void delete(InvIdu node) {
		try {
			UcmdbServices.getInstance().getIduService().deleteIdu(node);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			getLogger().error("Error while deleting idu", e);
			NotificationManager.autoCloseableErrorNotification("Error", 3000, e);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.IDU_SHOW_REPORT);
	}
}
