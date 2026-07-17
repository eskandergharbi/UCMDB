package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationItem;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationEnums.Protocol;
import com.nettom.ace.ucmdb.domain.model.view.network.qos.InvCiscoClassMap;
import com.nettom.ace.ucmdb.domain.model.view.network.qos.QInvCiscoClassMap;
import com.nettom.ace.ucmdb.domain.service.CommandInstanceService;
import com.nettom.ace.ucmdb.domain.service.QosConfigurationItemService;
import com.nettom.ace.ucmdb.domain.service.view.InvCiscoClassMapService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.form.GenericQosCommandInstanceForm;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.DialogUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Predicate;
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
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.CISCO_CLASS_MAP, layout = InventoryLayout.class)
public class CiscoClassMapView extends GenericEntityCrudView<InvCiscoClassMap, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = -4222590093762602877L;
	private static final String ADD_NEW_ITEM = getTranslation("ucmdb.view.router.edit.qos.os.configuration.add");
	private static final String EDIT_TITLE = getTranslation("ucmdb.view.router.edit.qos.os.configuration.edit");
	private static final String NEW_TITLE = getTranslation("ucmdb.view.router.edit.qos.os.configuration.add.title");
	private static final String DELETE_TITLE = getTranslation("ucmdb.view.router.edit.qos.os.configuration.delete");
	private static final String CONFIGURATION = getTranslation("ucmdb.view.router.edit.qos.os.configuration");

	private QosConfigurationItemService qosConfigurationItemService;
	private CommandInstanceService cmdInstanceService;
	private GenericQosCommandInstanceForm<InvCiscoClassMap> editForm;
	private Button newBtn;
	private String nodeId;

	public CiscoClassMapView(InvCiscoClassMapService invCiscoClassMapService) {
		super(QInvCiscoClassMap.invCiscoClassMap, invCiscoClassMapService);
	}

	public CiscoClassMapView(InvCiscoClassMapService invCiscoClassMapService,String nodeId) {
		super(QInvCiscoClassMap.invCiscoClassMap, invCiscoClassMapService);
		this.nodeId = nodeId;
		qosConfigurationItemService = UcmdbServiceProvider.getInstance().getQosConfigurationItemService();
		StringPath versionId = QInvCiscoClassMap.invCiscoClassMap.versionId;
		Version selectedVersion=(Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p=filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		BooleanExpression filter=QInvCiscoClassMap.invCiscoClassMap.nodeId.eq(nodeId).and(p);
		setFilter(filter);
		CrudI18n crudI18n = CrudI18n.createDefault();
		crudI18n.setEditItem(EDIT_TITLE);
		crudI18n.setDeleteItem(DELETE_TITLE);
		crudI18n.setNewItem(NEW_TITLE);
		crudI18n.getConfirm().getCancel().setContent(String.format(DISCARD_MESSAGE, CONFIGURATION));
		setI18n(crudI18n);
		addCrudEditColumn();
		setEditor(createInvCsicoClassMapCrudEditor());
		exportItem(UcmdbActionConst.EXPORT_CISCO_CLASS_MAP);
	}

	private BinderCrudEditor<InvCiscoClassMap> createInvCsicoClassMapCrudEditor() {
		editForm = new GenericQosCommandInstanceForm<InvCiscoClassMap>(nodeId, Protocol.classMap);
		BinderCrudEditor<InvCiscoClassMap> invHuaweiBehaviorBCE = new BinderCrudEditor<InvCiscoClassMap>(
				editForm.getBinder(), editForm) {

			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
			public void setItem(InvCiscoClassMap item, boolean validate) {
				super.setItem(item, validate);
				editForm.assignCmdInstance(item);
			}
		};

		return invHuaweiBehaviorBCE;
	}

	@Override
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

			IronIcon icon = new IronIcon("vaadin", "edit");
			Button editButton = new Button(icon);
			editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_LARGE);
			editButton.getElement().setAttribute("title", EDIT_TITLE);

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_CISCO_CLASS_MAP))
				editButton.setEnabled(false);
			else
				editButton.setEnabled(true);

			deleteButton.addClickListener(event -> {
				Dialog confirmDialog = DialogUtils.createConfirmDialog(DELETE_ITEM, DELETE_CONFIRM_MESSAGE,
						(e) -> deleteCiscoClassMap(element));
				confirmDialog.open();
			});

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.DELETE_CISCO_CLASS_MAP))
				deleteButton.setEnabled(false);
			else
				deleteButton.setEnabled(true);

			editButton.addClickListener(e -> edit(element, Crud.EditMode.EXISTING_ITEM));

			actionLayout.add(editButton, deleteButton);
			return actionLayout;
		});
	}

	@Override
	protected void addButtons() {
		newBtn = addNewItemButton();
		newBtn.setText(ADD_NEW_ITEM);
		newBtn.setId("new_qos_item_class_map_config");
		newBtn.removeThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_PRIMARY);

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_CISCO_CLASS_MAP))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupCrudSaveListener() {
		getCrud().addSaveListener(event -> {
			editForm.save();
			getDataProvider().refreshAll();
		});
	}

	@Override
	protected void setupCrudDeleteListener() {
		getCrud().addDeleteListener(event -> deleteCiscoClassMap(event.getItem()));
	}

	private void deleteCiscoClassMap(InvCiscoClassMap item) {
		try {
			QosConfigurationItem qosItem = qosConfigurationItemService.loadById(item.getId());
			qosConfigurationItemService.deleteQosConfigurationItem(item.getId());
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			editForm.updateQosItemsCBox(false, qosItem);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			// log the error and display error notification
			getLogger().error("Error while deleting Cisco Class Map: ", e);
			NotificationManager.autoCloseableErrorNotification("Error:" + e.getMessage(), 3000, e);
		}
	}

	// TODO
	private void deleteCommandInstance(InvCiscoClassMap item) {
		try {
			// I think the view needs to have the command instance id at least before that
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			// log the error and display error notification
			getLogger().error("Error while deleting Cisco Class Map: ", e);
			NotificationManager.autoCloseableErrorNotification("Error:" + e.getMessage(), 3000, e);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ROUTER_CISCO_CLASS_MAP);
	}
}
