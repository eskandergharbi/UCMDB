package com.nettom.ace.ucmdb.ui.explorer.views;

import javax.transaction.Transactional;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.logical.InvLogicalInterface;
import com.nettom.ace.ucmdb.domain.model.view.logical.QInvLogicalInterface;
import com.nettom.ace.ucmdb.domain.service.view.InvLogicalInterfaceService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.form.DeviceManagementForm;
import com.nettom.ace.ucmdb.ui.utils.DialogUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.crud.Crud;
import com.vaadin.flow.component.crud.CrudI18n;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

public class DeviceManagementView extends GenericEntityCrudView<InvLogicalInterface, String> {

	private static final long serialVersionUID = 1L;

	private String exportPermission;
	public static final String NEW_TRLINK = getTranslation("ucmdb.view.trLink.new");
	public NepObject element;
	private String elementId;
	private PossibleNodeType nodeType;
	private String elementObjectId;

	private static final String NEW_DEVICE_IP_MANAGEMENT = getTranslation("ucmdb.device.ip.new.device.ip.mamagement");
	private static final String EDIT_DEVICE_IP_MANAGEMENT = getTranslation("ucmdb.device.ip.edit.device.ip.mamagement");	
	public DeviceManagementView(InvLogicalInterfaceService service, PossibleNodeType nodeType, String elementObjectId) {
		super(QInvLogicalInterface.invLogicalInterface, service, nodeType);

		this.nodeType = nodeType;
		this.elementObjectId = elementObjectId;

		StringPath versionId = QInvLogicalInterface.invLogicalInterface.versionId;

		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);

		BooleanExpression p = versionId.eq(selectedVersion.getIdVersion());

		NepObject element = UcmdbServices.getInstance().getVersionService().loadNepObject(nodeType, elementObjectId,
				getSelectedVersionId());

		String elementId = null;
		// safe predicate building in DeviceManagementView constructor

		// base predicate: always filter by version
		BooleanExpression base = versionId.eq(selectedVersion.getIdVersion());

		if (element != null && element.getId() != null && !element.getId().trim().isEmpty()) {
		    BooleanExpression predicate = QInvLogicalInterface.invLogicalInterface.nodeId.eq(element.getId())
		            .and(QInvLogicalInterface.invLogicalInterface.nodeType.eq(nodeType.name()));
		    setFilter(base.and(predicate));
		} else {
		    // element missing: do not call .eq(null) — just use base predicate
		    setFilter(base);
		}


		exportPermission = UcmdbActionConst.getConnectionsPermissions(nodeType).get("export");
		exportItem(exportPermission);

//		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()).and(
//				QInvLogicalInterface.invLogicalInterface.nodeType.eq(nodeType.name())));
//		dataProvider.setFilter(p);

//		exportPermission = UcmdbActionConst.getConnectionsPermissions(nodeType).get("export");
//		exportItem(exportPermission);
//		element = null;
//		if (elementObjectId != null) {
//			element = UcmdbServices.getInstance().getVersionService().loadNepObject(nodeType, elementObjectId,
//					getSelectedVersionId());
//
//			if (element != null)
//				elementId = element.getId();
//		}

		dataProvider.refreshAll();
//		setDataProvider(dataProvider);

		setEditor(createInvRoutePolicyEditor(service));
		addCrudEditColumn();

//		element = null;
//		
//		if (elementObjectId != null) {
//			element = UcmdbServices.getInstance().getVersionService().loadNepObject(nodeType, elementObjectId,
//					getSelectedVersionId());
//
//		}
//
//		dataProvider.refreshAll();
//		setDataProvider(dataProvider);
//
//		setEditor(createInvRoutePolicyEditor(service));
//		addCrudEditColumn();
	}

	protected void addCrudEditColumn() {
		getGrid().addComponentColumn(element -> {
			HorizontalLayout actionLayout = new HorizontalLayout();
			actionLayout.setPadding(false);
			actionLayout.setMargin(false);
			actionLayout.getStyle().set("gap", "0px");

			IronIcon trashIcon = new IronIcon("vaadin", "trash");
			Button deleteButton = new Button(trashIcon);
			deleteButton.addThemeVariants(ButtonVariant.LUMO_ERROR, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_SMALL);
			deleteButton.getElement().setAttribute("title", DELETE_ITEM);

//			if (!SecurityUtils.isAccessGranted(delete_permission))
//				deleteButton.setEnabled(false);
//			else
			deleteButton.setEnabled(true);

			IronIcon eyeIcon = new IronIcon("vaadin", "edit");
			Button editButton = new Button(eyeIcon);
			editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_LARGE);
			editButton.getElement().setAttribute("title", EDIT_DEVICE_IP_MANAGEMENT);

//			if (!SecurityUtils.isAccessGranted())
//				editButton.setEnabled(false);
//			else
			editButton.setEnabled(true);

//			editButton.addClickListener(listener -> {
//				try {
//					this.service.saveServiceArea(element, getSelectedVersionId());
//				} catch (UcmdbException e1) {
//					e1.printStackTrace();
//				}
//			});

			deleteButton.addClickListener(event -> {
				Dialog confirmDialog = DialogUtils.createConfirmDialog(DELETE_ITEM, DELETE_CONFIRM_MESSAGE,
						(e) -> deleteDeviceManagement(element));
				confirmDialog.open();
			});

			editButton.addClickListener(e -> edit(element, Crud.EditMode.EXISTING_ITEM));

			actionLayout.add(editButton, deleteButton);
			return actionLayout;
		});
	}

	@Transactional
	private void deleteDeviceManagement(InvLogicalInterface entity) {
		try {
			UcmdbServices.getInstance().getInvLogicalInterfaceService().deletelogicalInterface(entity);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			getLogger().error("Error while deleting Transmission Link", e);
			NotificationManager.autoCloseableErrorNotification("Error", 3000, e);
		}
	}

	@Override
	protected void addButtons() {
		Button newBtn = addNewItemButton();
		newBtn.setText(NEW_DEVICE_IP_MANAGEMENT);
		newBtn.setId("new_device_management");
		newBtn.removeThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_PRIMARY);

//		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.device))
//			newBtn.setEnabled(false);
//		else
		newBtn.setEnabled(true);

		addToolbarButton(newBtn);
		super.addButtons();
	}

	public BinderCrudEditor<InvLogicalInterface> createInvRoutePolicyEditor(InvLogicalInterfaceService service) {
		DeviceManagementForm deviceManagementForm = new DeviceManagementForm(service, elementId, nodeType);

		BinderCrudEditor<InvLogicalInterface> bce = new BinderCrudEditor<InvLogicalInterface>(
				deviceManagementForm.getBinder(), deviceManagementForm) {
			private static final long serialVersionUID = 1L;

			@Override
			public boolean validate() {
				return super.validate();
			}

			@Override
			public void setItem(InvLogicalInterface item, boolean validate) {
				CrudI18n i18n = CrudI18n.createDefault();
				
				NepObject element = UcmdbServices.getInstance().getVersionService().loadNepObject(nodeType, elementObjectId,
						getSelectedVersionId());
				
				i18n.setEditItem("");
				i18n.setNewItem("");
				getCrud().setI18n(i18n);
				item.setVersionId(getSelectedVersionId());
				item.setNodeId(element.getId());
				item.setNodeType(nodeType.toString());
				deviceManagementForm.setItem(item, elementId);
				super.setItem(item, validate);
			};

			@Override
			public InvLogicalInterface getItem() {
				InvLogicalInterface ospfRoutingProtocol = super.getItem();
				return deviceManagementForm.getItem(ospfRoutingProtocol, elementId);
			}
		};
		return bce;
	}

	@Override
	protected boolean canActivate() {
		return true;
	}
}