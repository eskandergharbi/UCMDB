package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvIPPrefixRecord;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvIPPrefixRecord;
import com.nettom.ace.ucmdb.domain.service.view.InvIPPrefixRecordService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.form.IpPrefixForm;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.DialogUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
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

@Route(value = AppRouteConstant.IP_PREFIX, layout = InventoryLayout.class)
public class IPPrefixRecordView extends GenericEntityCrudView<InvIPPrefixRecord, String> {

	private static final long serialVersionUID = 8812160907529444945L;

	private static final String DELETE_SUCCESS = getTranslation("ucmdb.ucmdb.deleting.compeleted.successfully");
	private static final String EDIT_ITEM = getTranslation("ucmdb.view.router.edit.ip.prefix.list");
	private static final String NEW_ITEM = getTranslation("ucmdb.view.router.new.ip.prefix.list");

	private String elementId;
	private InvIPPrefixRecordService service;

	public IPPrefixRecordView(InvIPPrefixRecordService service) {
		super(QInvIPPrefixRecord.invIPPrefixRecord, service);
		this.service = service;
	}

	public IPPrefixRecordView(InvIPPrefixRecordService service, String nodeId) {
		super(QInvIPPrefixRecord.invIPPrefixRecord, service);
		this.service = service;
		this.elementId = nodeId;
		
		StringPath versionId = QInvIPPrefixRecord.invIPPrefixRecord.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		BooleanExpression filter = QInvIPPrefixRecord.invIPPrefixRecord.nodeId.eq(nodeId).and(p);

		setFilter(filter);
		addCrudEditColumn();
		setEditor(createInvIPPrefixRecordEditor(service));
	}

	@Override
	protected void addButtons() {
		Button newBtn = addNewItemButton();
		newBtn.setText(NEW_ITEM);
		newBtn.setId("new_ip_prefix_list");
		newBtn.removeThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_PRIMARY);

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_ROUTER_ROUTING_IP_PREFIX_LIST))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		addToolbarButton(newBtn);
		super.addButtons();
	}

	public BinderCrudEditor<InvIPPrefixRecord> createInvIPPrefixRecordEditor(InvIPPrefixRecordService service) {
		IpPrefixForm ipPrefixForm = new IpPrefixForm(service);

		BinderCrudEditor<InvIPPrefixRecord> bce = new BinderCrudEditor<InvIPPrefixRecord>(ipPrefixForm.getBinder(),
				ipPrefixForm) {
			private static final long serialVersionUID = 1L;

			@Override
			public void setItem(InvIPPrefixRecord item, boolean validate) {
				CrudI18n i18n = CrudI18n.createDefault();

				i18n.setEditItem("");
				i18n.setNewItem("");
				getCrud().setI18n(i18n);
				item.setVersionId(getSelectedVersionId());
				item.setNodeId(elementId);
				ipPrefixForm.setItem(item, elementId);
				super.setItem(item, validate);
			};

			@Override
			public InvIPPrefixRecord getItem() {
				InvIPPrefixRecord invIPPrefixRecord = super.getItem();
				return ipPrefixForm.getItem(invIPPrefixRecord, elementId);
			}
		};
		return bce;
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

			IronIcon eyeIcon = new IronIcon("vaadin", "edit");
			Button editButton = new Button(eyeIcon);
			editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_LARGE);
			editButton.getElement().setAttribute("title", EDIT_ITEM);
			
			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_ROUTER_ROUTING_IP_PREFIX_LIST))
				editButton.setEnabled(false);
			else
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
						(e) -> deleteIpPrefixList(element));
				confirmDialog.open();
			});
			
			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.DELETE_ROUTER_ROUTING_IP_PREFIX_LIST))
				deleteButton.setEnabled(false);
			else
				deleteButton.setEnabled(true);

			editButton.addClickListener(e -> edit(element, Crud.EditMode.EXISTING_ITEM));

			actionLayout.add(editButton, deleteButton);
			return actionLayout;
		});
	}

	private void deleteIpPrefixList(InvIPPrefixRecord invIPPrefixRecord) {
		try {
			this.service.deleteIpPrefixList(invIPPrefixRecord.getId(), false, invIPPrefixRecord.getVersionId());
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.PUBLIC_IP_PREFIX_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT);
	}
}
