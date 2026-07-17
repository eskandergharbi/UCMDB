package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOspPathway;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvOspPathway;
import com.nettom.ace.ucmdb.domain.service.view.InvOspPathwayService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.OspPathwayCsvImportContainer;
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

public class OspPathwayView extends GenericEntityCrudView<InvOspPathway, String> {

	private static final long serialVersionUID = 6173491687252479580L;

	protected static final String INSTALL_DATE = getTranslation("ucmdb.view.nodeb.install.date.report");
	protected static final String PROVISIONED_DATE = getTranslation("ucmdb.view.nodeb.provisioned.date.report");
	private static final String NEW_OSP = getTranslation("ucmdb.view.osp.add-buttom");

	public OspPathwayView(InvOspPathwayService service) {
		super(QInvOspPathway.invOspPathway, service, PossibleNodeType.OspPathway,UcmdbServices.getInstance().getOspPathwayLayerService());

		StringPath versionId = QInvOspPathway.invOspPathway.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);
	}
	
	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/osp-pathway/" + element.getName() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getName(), AppRouteConstant.INV_OSP_PATHWAY);
		}, (element) -> {
			delete(element);
		});
		super.setupGrid();

		addLocaleDateColumn(InvOspPathway::getInstallDate, "installDate", INSTALL_DATE,
				UcmdbConstant.MM_DD_YYYY_HH_MM_SS, QInvOspPathway.invOspPathway.installDate);
		addLocaleDateColumn(InvOspPathway::getProvisionedDate, "provisionedDate", PROVISIONED_DATE,
				UcmdbConstant.MM_DD_YYYY_HH_MM_SS, QInvOspPathway.invOspPathway.provisionedDate);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_OSP);
		newBtn.setId("ADD_NODE");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_OSP_PATHWAY))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_OSP_PATHWAY_GENERAL, param);
		});
		addImportCsvButton(OspPathwayCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	private void delete(InvOspPathway invOspPathway) {
		try {
			UcmdbServices.getInstance().getOspPathwayService().deleteOspPathway((InvOspPathway) invOspPathway, false);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			getLogger().error("Error while deleting OspPathway", e);
			NotificationManager.autoCloseableErrorNotification("Error", 3000, e);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.OSP_PATHWAY_SHOW_REPORT);
	}
}
