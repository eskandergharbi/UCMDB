package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRoutePolicy;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvRoutePolicy;
import com.nettom.ace.ucmdb.domain.service.view.InvRoutePolicyService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.form.RoutePolicyForm;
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

@Route(value = "route-policy", layout = InventoryLayout.class)
public class RoutePolicyView extends GenericEntityCrudView<InvRoutePolicy, String>{

	private static final long serialVersionUID = 2346439778231849969L;
	
	private static final String DELETE_SUCCESS = getTranslation("ucmdb.ucmdb.deleting.compeleted.successfully");
	private static final String EDIT_ITEM = getTranslation("ucmdb.view.router.edit.route.policy");
	private static final String NEW_ITEM = getTranslation("ucmdb.view.router.new.route.policy");
	
	private InvRoutePolicyService service;
	private String elementId;

	public RoutePolicyView(InvRoutePolicyService invRoutePolicyService) {
		super(QInvRoutePolicy.invRoutePolicy, invRoutePolicyService);
	}

	public RoutePolicyView(InvRoutePolicyService service, String nodeId) {
		super(QInvRoutePolicy.invRoutePolicy, service);
		
		this.elementId = nodeId;
		this.service = service;
		StringPath versionId = QInvRoutePolicy.invRoutePolicy.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		BooleanExpression filter = QInvRoutePolicy.invRoutePolicy.nodeId.eq(nodeId).and(p);
		
		setFilter(filter);
		exportItem(UcmdbActionConst.EXPORT_ROUTER_ROUTING_ROUTE_POLICY);
		addCrudEditColumn();
		setEditor(createInvRoutePolicyEditor(service));
	}

	@Override
	protected void addButtons() {
		Button newBtn = addNewItemButton();
		newBtn.setText(NEW_ITEM);
		newBtn.setId("new-Route-map-configuration");
		newBtn.removeThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_PRIMARY);

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_ROUTER_ROUTING_ROUTE_POLICY))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		addToolbarButton(newBtn);
		super.addButtons();
	}
	
	public BinderCrudEditor<InvRoutePolicy> createInvRoutePolicyEditor(InvRoutePolicyService service) {
		RoutePolicyForm routePolicyForm = new RoutePolicyForm(service, elementId);

		BinderCrudEditor<InvRoutePolicy> bce = new BinderCrudEditor<InvRoutePolicy>(
				routePolicyForm.getBinder(), routePolicyForm) {
			private static final long serialVersionUID = 1L;

			@Override
			public void setItem(InvRoutePolicy item, boolean validate) {
				CrudI18n i18n = CrudI18n.createDefault();

				i18n.setEditItem("");
				i18n.setNewItem("");
				getCrud().setI18n(i18n);
				item.setVersionId(getSelectedVersionId());
				item.setNodeId(elementId);
				routePolicyForm.setItem(item, elementId);
				super.setItem(item, validate);
			};

			@Override
			public InvRoutePolicy getItem() {
				InvRoutePolicy invRoutePolicy = super.getItem();
				return routePolicyForm.getItem(invRoutePolicy, elementId);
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

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_ROUTER_ROUTING_ROUTE_POLICY))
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

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.DELETE_ROUTER_ROUTING_ROUTE_POLICY))
				deleteButton.setEnabled(false);
			else
				deleteButton.setEnabled(true);

			editButton.addClickListener(e -> edit(element, Crud.EditMode.EXISTING_ITEM));

			actionLayout.add(editButton, deleteButton);
			return actionLayout;
		});
	}

	private void deleteAccessList(InvRoutePolicy invRoutePolicy) {
		try {
			this.service.deleteRouteMap(invRoutePolicy.getId(), invRoutePolicy.getVersionId());
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ROUTER_ROUTING_ROUTE_POLICY);
	}
}
