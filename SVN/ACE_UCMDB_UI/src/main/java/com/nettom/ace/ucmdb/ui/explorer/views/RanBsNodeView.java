package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRanBsNode;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvRanBsNode;
import com.nettom.ace.ucmdb.domain.service.view.InvRanBsNodeService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.RanBsCsvImportContainer;
import com.nettom.ace.ucmdb.ui.csvimport.containers.Role2GCsvImportContainer;
import com.nettom.ace.ucmdb.ui.csvimport.containers.Role3GCsvImportContainer;
import com.nettom.ace.ucmdb.ui.csvimport.containers.Role4GCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.NetworkElementEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.UcmdbViewLayout;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.RANBS_PAGE, layout = UcmdbViewLayout.class)
public class RanBsNodeView extends NetworkElementEntityCrudView<InvRanBsNode, String> {

	private static final long serialVersionUID = 7116142027618068688L;

	public static final String NEW_RANBS = getTranslation("ucmdb.view.ran.bs.add-buttom");

	private InvRanBsNodeService ranBsNodeService;

	public RanBsNodeView(InvRanBsNodeService service) {
		super(QInvRanBsNode.invRanBsNode, service, PossibleNodeType.RanBs,UcmdbServices.getInstance().getRanBsLayerService());
		this.ranBsNodeService = service;

		StringPath versionId = QInvRanBsNode.invRanBsNode.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_RAN_BS);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_RANBS);
		newBtn.setId(NEW_RANBS);

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_RAN_BS))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_RANBS_GENERAL, param);
		});

		addImportCsvButton();
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/ranbs_page/" + element.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_RANBS);
		}, (element) -> {
			deleteInvRanBsNode(element);
		}, true);

		super.setupGrid();

		addLocaleDateColumn(InvRanBsNode::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvRanBsNode.invRanBsNode.insertdate);
		addLocaleDateColumn(InvRanBsNode::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvRanBsNode.invRanBsNode.changedate);
		addLocaleDateColumn(InvRanBsNode::getProvisionedDate, "provisionedDate", UcmdbConstant.PROVISIONED_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvRanBsNode.invRanBsNode.provisionedDate);
	}

	private void deleteInvRanBsNode(InvRanBsNode invRanBsNode) {
		try {
			this.ranBsNodeService.delete(invRanBsNode);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.showErrorNotification("Error", e);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.RAN_BS_SHOW_REPORT);
	}
	
	private Component addImportCsvButton() {
	    ComboBox<String> comboBox = new ComboBox<>();
	    comboBox.setItems("Import", "Import RAN-BS","2G Role", "3G Role", "4G Role");
	    comboBox.setValue("Import");
	    comboBox.setWidth("150px");
	    
	    comboBox.addValueChangeListener(event -> {
	        String selectedValue = event.getValue();
	        if (selectedValue != null) {
	            if ("Import RAN-BS".equals(selectedValue)) {
	                UcmdbUIUtils.navigate(RanBsCsvImportContainer.class);
	            } else if ("2G Role".equals(selectedValue)) {
	                UcmdbUIUtils.navigate(Role2GCsvImportContainer.class);
	            } else if ("3G Role".equals(selectedValue)) {
	            	 UcmdbUIUtils.navigate(Role3GCsvImportContainer.class);
	            } else if ("4G Role".equals(selectedValue)) {
	            	UcmdbUIUtils.navigate(Role4GCsvImportContainer.class);
	            }
	        }
	    });
	    
	    addToolbarComponent(comboBox);
	    return comboBox;
	}

}
