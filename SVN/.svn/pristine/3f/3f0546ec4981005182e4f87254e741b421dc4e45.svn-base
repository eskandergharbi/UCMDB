package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCapacityPlanningInfo;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvCapacityPlanningInfo;
import com.nettom.ace.ucmdb.domain.service.view.InvCapacityPlanningInfoService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.csvimport.containers.CapacityPlanningInfoCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.CAPACITY_PLANNING_INFO, layout = InventoryLayout.class)
public class CapacityPlanningInfoView extends GenericEntityCrudView<InvCapacityPlanningInfo, String> {

	private static final long serialVersionUID = 3803163746634670146L;
	
	private static final String NEW_CAPACITY_PLANNING_INFO = getTranslation("ucmdb.view.new.capacity.planning.info");
//	private static final String EDIT_CAPACITY_PLANNING_INFO = getTranslation("ucmdb.view.edit.capacity.planning.info");

	public CapacityPlanningInfoView(InvCapacityPlanningInfoService service) {
		super(QInvCapacityPlanningInfo.invCapacityPlanningInfo, service);

		StringPath versionId = QInvCapacityPlanningInfo.invCapacityPlanningInfo.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_CAPACITY_PLANNING_INFO);
	}
	
	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_CAPACITY_PLANNING_INFO);
		newBtn.setId("ADD_NODE");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_CAPACITY_PLANNING_INFO))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap<String, List<String>>();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_CPACITY_PLANINNG_INFO_CONTAINER_GENERAL, param);
		});
		addToolbarComponent(newBtn);
		addImportCsvButton(CapacityPlanningInfoCsvImportContainer.class);
		//addToolbarButton(newBtn);
		
		super.addButtons();
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CAPACITY_PLANNING_INFO_SHOW_REPORT);
	}
}
