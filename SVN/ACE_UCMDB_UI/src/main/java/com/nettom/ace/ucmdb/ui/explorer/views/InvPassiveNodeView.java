package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveElement;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.QInvPassiveElement;
import com.nettom.ace.ucmdb.domain.service.view.InvPassiveElementService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.GroupCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.data.provider.Query;
import com.vaadin.flow.router.QueryParameters;

public class InvPassiveNodeView extends GenericEntityCrudView<InvPassiveElement, String> {

	private static final long serialVersionUID = 1L;

	private PossibleNodeType nodeType;

	private static final String NEW_PASSIVE_NODE = getTranslation("ucmdb.view.passive.node.add-buttom");
	private static final String NEW_PASSIVE_CATALOG = getTranslation("ucmdb.view.passive.catalog.add-buttom");
	private static final String GROUP = getTranslation("ucmdb.view.group");

	public InvPassiveNodeView(InvPassiveElementService service, PossibleNodeType nodeType) {
		super(QInvPassiveElement.invPassiveElement, service, nodeType);
		if (PossibleNodeType.PASSIVENODE.equals(nodeType)) {
			setFilter(QInvPassiveElement.invPassiveElement.dtype.eq("PassiveNode")
					.and(QInvPassiveElement.invPassiveElement.versionId.eq(getSelectedVersionId())));
			exportItem(UcmdbActionConst.EXPORT_PASSIVE_NODE);
		} else {
			setFilter(QInvPassiveElement.invPassiveElement.dtype.eq("PassiveCatalog"));
			exportItem(UcmdbActionConst.EXPORT_PASSIVE_CATALOG);
		}
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
			if (PossibleNodeType.PASSIVENODE.equals(nodeType)) {
//				UcmdbUIUtils.navigate("inv/passivenode/" + element.getName() + "/general");
				UcmdbUIUtils.navigateToEditForm(element.getName(), AppRouteConstant.INV_PASSIVE_NODE);
			} else {
//				UcmdbUIUtils.navigate("inv/passivecatalog/" + element.getName() + "/general");
				UcmdbUIUtils.navigateToEditForm(element.getName(), AppRouteConstant.INV_PASSIVE_CATALOG);
			}
		}, (element) -> {
			delete(element);
		});

		super.setupGrid();

		if (PossibleNodeType.PASSIVENODE.equals(nodeType)) {
			addColumn(InvPassiveElement::getSiteName, "SITE_NAME", "Site",
					QInvPassiveElement.invPassiveElement.siteName);
			addColumn(InvPassiveElement::getParentName, "CATALOG_NAME", "Catalog",
					QInvPassiveElement.invPassiveElement.parentName);
			addColumn(InvPassiveElement::getPassiveElementStatusName, "STATUS_NAME", "Status",
					QInvPassiveElement.invPassiveElement.passiveElementStatusName);
		}
	}

	@Override
	protected void addButtons() {
		Button newBtn;
		if (PossibleNodeType.PASSIVENODE.equals(nodeType))
			newBtn = new Button(NEW_PASSIVE_NODE);
		else
			newBtn = new Button(NEW_PASSIVE_CATALOG);

		newBtn.setId("ADD_NODE_ID_1");

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);

			if (PossibleNodeType.PASSIVENODE.equals(nodeType)) {
//				UcmdbUIUtils.navigate("inv/passivenode/general");
				UcmdbUIUtils.navigate(AppRouteConstant.INV_PASSIVE_NODE_GENERAL,param);
			} else
//				UcmdbUIUtils.navigate("inv/passivecatalog/general");
				UcmdbUIUtils.navigate(AppRouteConstant.INV_PASSIVE_CATALOG_GENERAL,param);
		});
		
		addImportCsvComponent_(addImportCsvButton(), GroupCsvImportContainer.class, GROUP);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setNodeType(PossibleNodeType nodeType) {
		super.setNodeType(nodeType);
		this.nodeType = nodeType;
	}

	private void delete(InvPassiveElement passiveElement) {
		try {
			if (PossibleNodeType.PASSIVENODE.equals(nodeType))
				UcmdbServices.getInstance().getPassiveElementService().deletePassiveElement(passiveElement);
			else if (PossibleNodeType.PassiveCatalog.equals(nodeType))
				UcmdbServices.getInstance().getPassiveCatalogService().deletePassiveCatalog(passiveElement);

			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			getLogger().error("Error while deleting bts", e);
			NotificationManager.autoCloseableErrorNotification("Error", 3000, e);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.PASSIVE_NODE_SHOW_REPORT);
	}
	
	private Component addImportCsvButton() {
        Button importButton = new Button("Import");
        importButton.addClickListener(e -> openImportComponent());
        addToolbarComponent(importButton);
        return importButton;
    }
    
	private void openImportComponent() {
	    ComboBox<InvPassiveElement> comboBox = new ComboBox<>("Select Category");
	    DataProvider<InvPassiveElement, String> dataProvider =
	        UcmdbServices.getInstance()
	            .getUcmdbDataProvider()
	            .fetchPassiveNodeByCategoryName(getSelectedVersionId());

	    comboBox.setDataProvider(dataProvider);
	    comboBox.setItemLabelGenerator(InvPassiveElement::getCategoryName);
	    comboBox.setWidth("100%");
	    
	    List<InvPassiveElement> items = dataProvider.fetch(new Query<>()).collect(Collectors.toList());
	    comboBox.setItems(items);
	    comboBox.setValue(items.get(0));
	    Dialog importDialog = new Dialog();
	  
	    Button confirmButton = new Button("Confirm", e -> {
	        if (comboBox.getValue() != null) {
	            String categoryName = comboBox.getValue().getCategoryName();

	            NotificationManager.autoCloseableSuccessNotification(
	                "Import started for category: " + categoryName, 3000);

	            Map<String, List<String>> params = new HashMap<>();
	            params.put("categoryName", Arrays.asList(categoryName));
	            QueryParameters queryParameters = new QueryParameters(params);
	            if (PossibleNodeType.PASSIVENODE.equals(nodeType)) {
//					UcmdbUIUtils.navigate("inv/passive-node/csvimport",queryParameters);
	            	UcmdbUIUtils.navigate(AppRouteConstant.INV_PASSIVE_NODE_CSV_IMPORT, queryParameters);
				} else
//					UcmdbUIUtils.navigate("inv/passive-catalog/csvimport",queryParameters);
					UcmdbUIUtils.navigate(AppRouteConstant.INV_PASSIVE_CATALOG_CSV_IMPORT, queryParameters);
	            importDialog.close();
	        } else {
	            NotificationManager.autoCloseableErrorNotification(
	                "Please select a category", 3000);
	        }
	    });

	    
	    Button cancelButton = new Button("Cancel", e -> importDialog.close());
	   
	    HorizontalLayout buttonsLayout = new HorizontalLayout(confirmButton, cancelButton);
	    buttonsLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
	    
	    VerticalLayout dialogLayout = new VerticalLayout(comboBox, buttonsLayout);
	    dialogLayout.setPadding(true);
	    dialogLayout.setSpacing(true);
	    
	    importDialog.add(dialogLayout);
	    importDialog.setWidth("400px");
	    importDialog.open();
	}
}
