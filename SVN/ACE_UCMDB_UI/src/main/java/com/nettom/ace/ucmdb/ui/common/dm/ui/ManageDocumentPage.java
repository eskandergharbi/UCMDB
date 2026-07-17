package com.nettom.ace.ucmdb.ui.common.dm.ui;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.dm.service.DocumentManagementRestApi;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils; 
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.QueryParameters; 

public class ManageDocumentPage extends VerticalLayout   {
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	private ManageDocumentComponent manageDocumentComponent;
	private DocumentGategoryGrid documentGategoryGrid;
	private Button createFolder;
	private Button addFile;
	private Button delete;
	private Button view;
	private Button download;
	private Button refresh;
	private String nodeName;
	
	private String createFolderPermission;
	private String addPermission;
	private String deletePermission;
	private String viewPermission;
	private String downloadPermission;
	 
	public ManageDocumentPage(String elementObjectId,PossibleNodeType nodeType,DocumentManagementRestApi documentManagementRestApi,int pageNum,int pageSize,String category) {
		this.nodeName= findNodeName(elementObjectId,nodeType);
		manageDocumentComponent = new ManageDocumentComponent(elementObjectId,nodeType.name(),nodeName,documentManagementRestApi,this,pageNum,pageSize,category);
		documentGategoryGrid = new DocumentGategoryGrid( documentManagementRestApi,elementObjectId,nodeType.name(),nodeName);
		documentGategoryGrid.select(category);
		documentGategoryGrid.setUpClickListener(el -> {
			Map<String, List<String>> parameters = new HashMap<>();
			parameters.put(AppConst.ELEMENT_ID, Arrays.asList(
			        UcmdbUIUtils.urlEncode(elementObjectId, AppConst.ELEMENT_ID)
			));

			parameters.put("page_num", Arrays.asList("0"));
			parameters.put("page_size", Arrays.asList("5"));
			parameters.put("category", Arrays.asList(el));

			QueryParameters params = new QueryParameters(parameters);

			String route = DmUtils.getUrlByPossibleNodeType(nodeType) + AppRouteConstant.DOCUMENTS;

			
			UcmdbUIUtils.navigate(route, params);



		});
		setSizeFull();
		setSpacing(false);
		setPadding(false);
		createFolder= new Button(DMConstants.CREATE_FOLDER, VaadinIcon.PLUS.create(), item -> {
			manageDocumentComponent.addNewFolder();

		});
		addFile= new Button(DMConstants.ADD, VaadinIcon.PLUS.create(), item -> {
			manageDocumentComponent.addNewDocument();

		});

		delete= new Button(DMConstants.DELETE, VaadinIcon.TRASH.create(), item -> {
			manageDocumentComponent.deleteSelectedDocument();
		});
		delete.addThemeVariants(ButtonVariant.LUMO_ERROR, ButtonVariant.LUMO_TERTIARY_INLINE,
				ButtonVariant.LUMO_LARGE);
		view= new Button(DMConstants.VIEW, VaadinIcon.EYE.create(), item -> {
			manageDocumentComponent.viewSelectedDocument();
		});
		view.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
				ButtonVariant.LUMO_LARGE);
		download= new Button(DMConstants.DOWNLOAD, VaadinIcon.DOWNLOAD.create(), item -> {
			manageDocumentComponent.downloadSelectedDocument();
		});
		download.addThemeVariants(ButtonVariant.LUMO_CONTRAST, ButtonVariant.LUMO_TERTIARY_INLINE,
				ButtonVariant.LUMO_LARGE);
		refresh= new Button(DMConstants.REFRESH, VaadinIcon.REFRESH.create(), item -> {
			try {
				manageDocumentComponent.updateTreeGrid(DMConstants.ALL, null);
				documentGategoryGrid.fillGridData();
			} catch (Exception e) {
				e.printStackTrace();
			}});

		refresh.addThemeVariants(ButtonVariant.LUMO_CONTRAST, ButtonVariant.LUMO_TERTIARY_INLINE,
				ButtonVariant.LUMO_LARGE);

		VerticalLayout mainLayout = new VerticalLayout();
		mainLayout.setSizeFull();
		mainLayout.setSpacing(false);
		mainLayout.setPadding(false);
		HorizontalLayout buttonLayout = new HorizontalLayout();
		buttonLayout.setSpacing(true);
		buttonLayout.setWidth("80%");
		buttonLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
		buttonLayout.add(createFolder, addFile, delete, view, download, refresh);
		VerticalLayout componentWithButtonsLayout = new VerticalLayout();
		componentWithButtonsLayout.setWidth("80%");
		componentWithButtonsLayout.setPadding(false);
		componentWithButtonsLayout.setSpacing(false);
		HorizontalLayout buttonSaveLayout = new HorizontalLayout();
		buttonSaveLayout.setWidthFull();
		buttonSaveLayout.setSpacing(true);
		buttonSaveLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
		componentWithButtonsLayout.add(buttonLayout, manageDocumentComponent,buttonSaveLayout);
		HorizontalLayout contentLayout = new HorizontalLayout();
		contentLayout.setWidthFull();
		contentLayout.setHeightFull();
		contentLayout.setSpacing(true);
		documentGategoryGrid.setWidth("20%");
		documentGategoryGrid.setHeightFull();
		componentWithButtonsLayout.setHeightFull();
		contentLayout.add(documentGategoryGrid, componentWithButtonsLayout);
		mainLayout.add(contentLayout);
		mainLayout.setFlexGrow(1, contentLayout);
		add(mainLayout);

		createFolderPermission = UcmdbActionConst.getManageDocumentPermission(nodeType).get("createFolder");
		addPermission = UcmdbActionConst.getManageDocumentPermission(nodeType).get("add");
		deletePermission = UcmdbActionConst.getManageDocumentPermission(nodeType).get("delete");
		viewPermission = UcmdbActionConst.getManageDocumentPermission(nodeType).get("view");
		downloadPermission = UcmdbActionConst.getManageDocumentPermission(nodeType).get("download");
		
		buttonStatePermission(createFolder, createFolderPermission);
		buttonStatePermission(addFile, addPermission);
		buttonStatePermission(delete, deletePermission);
		buttonStatePermission(view, viewPermission);
		buttonStatePermission(download, downloadPermission);
	}

	private String findNodeName(String elementObjectId, PossibleNodeType nodeType) {
		NepObject nepObject = UcmdbServices.getInstance().getVersionService().loadNepObject(nodeType, elementObjectId, UcmdbConstantUtils.getSelectedVersionId());
		if(nepObject instanceof InvSite) {
			InvSite site = (InvSite)nepObject;
			return site.getName();

		}
		if(nepObject instanceof InvNode) {
			InvNode node =(InvNode)nepObject;
			return node.getName();
		}
		return "";
	}
	 public void updateCategory() {
		documentGategoryGrid.fillGridData();
	} 

	public void buttonStatePermission(Button button, String permission_name) {
		if (!SecurityUtils.isAccessGranted(permission_name))
			button.setEnabled(false);
		else
			button.setEnabled(true);
	}
}
