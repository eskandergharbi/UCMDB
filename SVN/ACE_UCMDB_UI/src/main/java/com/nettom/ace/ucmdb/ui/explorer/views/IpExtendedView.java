package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvAccessListRecord;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvAccessListRecord;
import com.nettom.ace.ucmdb.domain.service.view.InvAccessListRecordService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.form.AccessListIpExtendedForm;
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

@Route(value = AppRouteConstant.ACCESS_LIST_IP_EXTENDED, layout = InventoryLayout.class)
public class IpExtendedView extends GenericEntityCrudView<InvAccessListRecord, String> {

	private static final long serialVersionUID = 6611066061407657560L;

	private static final String DELETE_SUCCESS = getTranslation("ucmdb.ucmdb.deleting.compeleted.successfully");
	private static final String EDIT_ITEM = getTranslation("ucmdb.view.router.edit.access.list");
	private static final String NEW_ITEM = getTranslation("ucmdb.view.router.new.access.list");

	private String elementId;
	private InvAccessListRecordService service;
//	private String id;

	public IpExtendedView(InvAccessListRecordService invAccessListRecordService) {
		super(QInvAccessListRecord.invAccessListRecord, invAccessListRecordService);
	}

	public IpExtendedView(InvAccessListRecordService service, String elementId) {
		super(QInvAccessListRecord.invAccessListRecord, service);

		this.service = service;
		this.elementId = elementId;

		StringPath versionId = QInvAccessListRecord.invAccessListRecord.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		BooleanExpression filter = QInvAccessListRecord.invAccessListRecord.nodeId.eq(elementId)
				.and(QInvAccessListRecord.invAccessListRecord.dType.eq("IpExtendedAccessList")).and(p);

		setFilter(filter);
		exportItem(UcmdbActionConst.EXPORT_ROUTER_ROUTING_ACCESS_LIST_IP_EXTENDED);
		addCrudEditColumn();
		setEditor(createInvAccessListRecordEditor(service));
	}

	@Override
	protected void addButtons() {
		Button newBtn = addNewItemButton();
		newBtn.setText(NEW_ITEM);
		newBtn.setId("new_access_list-ip-extended");
		newBtn.removeThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_PRIMARY);

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_ROUTER_ROUTING_ACCESS_LIST_IP_EXTENDED))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		addToolbarButton(newBtn);
		super.addButtons();
	}

	public BinderCrudEditor<InvAccessListRecord> createInvAccessListRecordEditor(InvAccessListRecordService service) {
		AccessListIpExtendedForm accessListForm = new AccessListIpExtendedForm(service);

		BinderCrudEditor<InvAccessListRecord> bce = new BinderCrudEditor<InvAccessListRecord>(
				accessListForm.getBinder(), accessListForm) {
			private static final long serialVersionUID = 1L;

			@Override
			public void setItem(InvAccessListRecord item, boolean validate) {
				CrudI18n i18n = CrudI18n.createDefault();

				i18n.setEditItem("");
				i18n.setNewItem("");
				getCrud().setI18n(i18n);
				item.setVersionId(getSelectedVersionId());
				item.setNodeId(elementId);
				accessListForm.setItem(item, elementId);
				super.setItem(item, validate);
			};

			@Override
			public InvAccessListRecord getItem() {
				InvAccessListRecord invAccessListRecord = super.getItem();
				return accessListForm.getItem(invAccessListRecord, elementId);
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

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_ROUTER_ROUTING_ACCESS_LIST_IP_EXTENDED))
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
						(e) -> deleteAccessList(element));
				confirmDialog.open();
			});

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.DELETE_ROUTER_ROUTING_ACCESS_LIST_IP_EXTENDED))
				deleteButton.setEnabled(false);
			else
				deleteButton.setEnabled(true);

			editButton.addClickListener(e -> edit(element, Crud.EditMode.EXISTING_ITEM));

			actionLayout.add(editButton, deleteButton);
			return actionLayout;
		});
	}

	private void deleteAccessList(InvAccessListRecord invAccessListRecord) {
		try {
			this.service.deleteAccessList(invAccessListRecord.getId(), false, invAccessListRecord.getVersionId());
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}

	@Override
	protected void setupGrid() {
		super.setupGrid();

		addColumn(InvAccessListRecord::getProtocol, "protocol-key", "Protocol",
				QInvAccessListRecord.invAccessListRecord.protocol);
		addColumn(InvAccessListRecord::getSrcCompareTool, "source-compare-tool-key", "Source Compare Tool",
				QInvAccessListRecord.invAccessListRecord.srcCompareTool);
		addColumn(InvAccessListRecord::getIsDestAny, "is-destination-any-key", "Is Destination Any",
				QInvAccessListRecord.invAccessListRecord.isDestAny);
		addColumn(InvAccessListRecord::getDestIp, "destination-ip-key", "Destination IP",
				QInvAccessListRecord.invAccessListRecord.destIp);
		addColumn(InvAccessListRecord::getDestMask, "destination-mask-key", "Destination Mask",
				QInvAccessListRecord.invAccessListRecord.destMask);
		addColumn(InvAccessListRecord::getDestCompareTool, "destination-compare-tool-key", "Destination Compare Tool",
				QInvAccessListRecord.invAccessListRecord.destCompareTool);
		addColumn(InvAccessListRecord::getDestPort, "destination-port-key", "Destination Port",
				QInvAccessListRecord.invAccessListRecord.destPort);
		addColumn(InvAccessListRecord::getOptions, "options-key", "Options",
				QInvAccessListRecord.invAccessListRecord.options);
		addColumn(InvAccessListRecord::getLog, "log-key", "Log", QInvAccessListRecord.invAccessListRecord.log);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ROUTER_ROUTING_ACCESS_LIST_IP_EXTENDED_REPORT);
	}
}