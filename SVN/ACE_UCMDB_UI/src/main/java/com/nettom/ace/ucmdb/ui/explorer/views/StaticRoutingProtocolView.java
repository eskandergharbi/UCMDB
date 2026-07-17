package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.GlobalStaticRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.StaticRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvStaticRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvStaticRoutingProtocol;
import com.nettom.ace.ucmdb.domain.service.view.InvStaticRoutingProtocolService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.form.routing.InvStaticRoutingProtocolTableEditForm;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.DialogUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.utils.ManufacturerNamingUtils;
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

public class StaticRoutingProtocolView extends GenericEntityCrudView<InvStaticRoutingProtocol, String> {

	private static final long serialVersionUID = -1569004243073180219L;

	private static final String DELETE_ELEMENT = getTranslation("ucmdb.ucmdb.delete-static-routing-table");
	private static final String EDIT_ITEM = getTranslation("ucmdb.view.mta.edit.static-routing-table.edit-routing");
	private static final String EDIT_ROUTING_STATIC_TABLE = getTranslation(
			"ucmdb.view.routing.route.protocol.edit.routing.static.table");
	private static final String NEW_ROUTING_STATIC_TABLE = getTranslation(
			"ucmdb.view.routing.route.protocol.new.routing.static.table");

	private InvNode invNode;
	private InvStaticRoutingProtocolService invStaticRoutingProtocolService;

	public StaticRoutingProtocolView(InvStaticRoutingProtocolService invStaticRoutingProtocolService, InvNode node) {
		super(QInvStaticRoutingProtocol.invStaticRoutingProtocol, invStaticRoutingProtocolService);
		this.invNode = node;
		this.invStaticRoutingProtocolService = invStaticRoutingProtocolService;

		StringPath versionId = QInvStaticRoutingProtocol.invStaticRoutingProtocol.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		BooleanExpression filter = QInvStaticRoutingProtocol.invStaticRoutingProtocol.nodeId.eq(node.getId()).and(p);
		setFilter(filter);

		CrudI18n crudI18n = CrudI18n.createDefault();
		crudI18n.setDeleteItem(DELETE_ELEMENT);
		crudI18n.getConfirm().getCancel().setContent(String.format(DISCARD_MESSAGE, "router data"));

		setI18n(crudI18n);
		setEditor(createStaticRoutingTableEditor(invStaticRoutingProtocolService));
		addCrudEditColumn();
	}

	@Override
	protected void addButtons() {
		Button newBtn = addNewItemButton();
		newBtn.setText(NEW_ROUTING_STATIC_TABLE);
		newBtn.setId("new_static_routing_protocol");
		//newBtn.removeThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_PRIMARY);

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_MTA_ROUTING_VALID_ROUTING_TABLE))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		super.setupGrid();

		addNumberColumn(InvStaticRoutingProtocol::getOrder, "ORDER", "Order",
				QInvStaticRoutingProtocol.invStaticRoutingProtocol.order);

		String preference = ManufacturerNamingUtils.getPreferenceTag(invNode.getManufacturerName());
		if (preference.equalsIgnoreCase("Preference")) {
			addNumberColumn(InvStaticRoutingProtocol::getPreference, "PREF_DIST", "Preference",
					QInvStaticRoutingProtocol.invStaticRoutingProtocol.preference);
		} else if (preference.equalsIgnoreCase("Distance")) {
			addNumberColumn(InvStaticRoutingProtocol::getPreference, "PREF_DIST", "Distance",
					QInvStaticRoutingProtocol.invStaticRoutingProtocol.preference);
		} else {
			addNumberColumn(InvStaticRoutingProtocol::getPreference, "PREF_DIST", "Pref/Dist",
					QInvStaticRoutingProtocol.invStaticRoutingProtocol.preference);
		}

		addNumberColumn(InvStaticRoutingProtocol::getTag, "TAG", "Tag",
				QInvStaticRoutingProtocol.invStaticRoutingProtocol.tag);

		String vrf = ManufacturerNamingUtils.getVrfLabel(invNode.getManufacturerName());
		if (vrf.equalsIgnoreCase("VPN-Instance")) {
			addColumn(InvStaticRoutingProtocol::getVrfName, "VRF_NAME", "VPN-Instance",
					QInvStaticRoutingProtocol.invStaticRoutingProtocol.vrfName);
		} else if (vrf.equalsIgnoreCase("VRF")) {
			addColumn(InvStaticRoutingProtocol::getVrfName, "VRF_NAME", "VRF",
					QInvStaticRoutingProtocol.invStaticRoutingProtocol.vrfName);
		} else {
			addColumn(InvStaticRoutingProtocol::getVrfName, "VRF_NAME", "VPN",
					QInvStaticRoutingProtocol.invStaticRoutingProtocol.vrfName);
		}

		addColumn(InvStaticRoutingProtocol::getDestIpAddress, "DESTINATION_IP", "Destination IP",
				QInvStaticRoutingProtocol.invStaticRoutingProtocol.destIpAddress);

		addColumn(InvStaticRoutingProtocol::getDestSubnetMask, "DEST_SUB_NET_MASK", "Subnet Mask/Prefix",
				QInvStaticRoutingProtocol.invStaticRoutingProtocol.destSubnetMask);

		addColumn(InvStaticRoutingProtocol::getNextHopIpAddress, "NEXT_HOP_IP_ADDRESS", "Next Hop IP",
				QInvStaticRoutingProtocol.invStaticRoutingProtocol.nextHopIpAddress);

		addColumn(InvStaticRoutingProtocol::getInterfaceName, "INTERFACE_NAME", "Interface Name",
				QInvStaticRoutingProtocol.invStaticRoutingProtocol.interfaceName);

		addColumn(InvStaticRoutingProtocol::getDestName, "DEST_NAME", "Destination Name",
				QInvStaticRoutingProtocol.invStaticRoutingProtocol.destName);

		addColumn(InvStaticRoutingProtocol::getNextHopName, "NEXT_HOP_NAME", "Next Hop Name",
				QInvStaticRoutingProtocol.invStaticRoutingProtocol.nextHopName);

		addColumn(InvStaticRoutingProtocol::getDescription, "DESCRIPTION", "Description",
				QInvStaticRoutingProtocol.invStaticRoutingProtocol.description);
	}

	@Override
	protected void addCrudEditColumn() {
		getGrid().addComponentColumn(item -> {
			HorizontalLayout actionLayout = new HorizontalLayout();
			// actionLayout.setSpacing(false);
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

			deleteButton.addClickListener(event -> {
				Dialog confirmDialog = DialogUtils.createConfirmDialog(DELETE_ITEM, DELETE_CONFIRM_MESSAGE,
						(e) -> deleteInvStaticRoutingProtocol(item));
				confirmDialog.open();
			});

			editButton.addClickListener(e -> {

				edit(item, Crud.EditMode.EXISTING_ITEM);
			});

			actionLayout.add(editButton, deleteButton);
			return actionLayout;
		});
	}

	private void deleteInvStaticRoutingProtocol(InvStaticRoutingProtocol invStaticRoutingProtocol) {
		try {
			StaticRoutingProtocol staticRoutingProtocol = null;
			if(invStaticRoutingProtocol != null) {
				staticRoutingProtocol = UcmdbServiceProvider.getInstance().getStaticRoutingProtocolService()
						.loadById(invStaticRoutingProtocol.getId());
			}
			if(staticRoutingProtocol != null) {
				UcmdbServiceProvider.getInstance().getStaticRoutingProtocolService()
				.deleteStaticRoutingProtocol(staticRoutingProtocol);
			}
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.showErrorNotification("Error", e);
		}
	}

	private BinderCrudEditor<InvStaticRoutingProtocol> createStaticRoutingTableEditor(
			InvStaticRoutingProtocolService invStaticRoutingProtocolService) {
		InvStaticRoutingProtocolTableEditForm staticRoutingProtocolTableEditForm = new InvStaticRoutingProtocolTableEditForm(
				invStaticRoutingProtocolService, invNode);
		return new BinderCrudEditor<InvStaticRoutingProtocol>(staticRoutingProtocolTableEditForm.getBinder(),
				staticRoutingProtocolTableEditForm) {

			private static final long serialVersionUID = -417734703436166396L;

			public void setItem(InvStaticRoutingProtocol item, boolean validate) {
				CrudI18n i18n = CrudI18n.createDefault();

				i18n.setEditItem("");
				i18n.setNewItem("");
				getCrud().setI18n(i18n);

				item.setNodeId(invNode.getId());
				item.setNodeType(invNode.getNodeType());
				item.setVersionId(UcmdbConstantUtils.getSelectedVersionId());

				GlobalStaticRoutingProtocol globalStaticRoutingProtocol = UcmdbServiceProvider.getInstance()
						.getGlobalStaticRoutingProtocolService()
						.findByNodeIdAndVersionId(invNode.getId(), invNode.getVersionId());

				if (globalStaticRoutingProtocol != null && globalStaticRoutingProtocol.getId() != null)
					item.setGlobalStaticRoutingProtocolId(globalStaticRoutingProtocol.getId());

				staticRoutingProtocolTableEditForm.setItem(item);
				super.setItem(item, validate);
			}

			@Override
			public InvStaticRoutingProtocol getItem() {
				InvStaticRoutingProtocol item = super.getItem();
				staticRoutingProtocolTableEditForm.getItem(item);

				return item;
			}
		};
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.MTA_ROUTING_STATIC_ROUTING_TABLE_REPORT);
	}
}
