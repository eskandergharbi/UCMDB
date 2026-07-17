package com.nettom.ace.ucmdb.ui.form.routing;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPPeer;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.QBGPPeer;
import com.nettom.ace.ucmdb.domain.service.BGPPeerService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.DialogUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.crud.Crud;
import com.vaadin.flow.component.crud.CrudEditor;
import com.vaadin.flow.component.crud.CrudI18n;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

public class BGPPeerView extends GenericEntityCrudView<BGPPeer, String> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7118113151812078059L;
	
	private static final String ADD_NEW_ITEM = getTranslation("ucmdb.view.router.edit.bgp.peer.add");
	private static final String EDIT_TITLE = getTranslation("ucmdb.view.router.edit.bgp.peer.edit.title");
	private static final String DELETE_TITLE = getTranslation("ucmdb.view.router.edit.bgp.peer.delete");
	private static final String NEW_TITLE = getTranslation("ucmdb.view.router.edit.bgp.peer.add.title");
	private static final String PEER = getTranslation("ucmdb.view.router.edit.routing-protocol.bgp.peers");
	private static final String IP_GROUP_NAME = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.ip-group-name");
	private static final String COMMAND = getTranslation("ucmdb.view.router.edit.routing-protocol.bgp.command");
	private static final String VALUE = getTranslation("ucmdb.view.router.edit.routing-protocol.bgp.value");
	private static final String IMPORT_EXPORT = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.import-export");
	
	private static final String BGP_NEEDED = getTranslation("ucmdb.view.router.edit.bgp.needed");
	
	private BGPPeerService bgpPeerService;
	private BGPPeerEditForm<BGPPeer> peerEditForm;
	public String bgpId;
	public String vpnV4FamilyId;
	private Button newBtn;

	public BGPPeerView(String bgpRoutingProtocolId, String vpnv4FamilyId) {
		super(QBGPPeer.bGPPeer, UcmdbServiceProvider.getInstance().getBGPPeerService());
		bgpPeerService = UcmdbServiceProvider.getInstance().getBGPPeerService();
		bgpId = bgpRoutingProtocolId;
		this.vpnV4FamilyId = vpnv4FamilyId;
		QBGPPeer qBgpPeer = QBGPPeer.bGPPeer;

		BooleanExpression filter = null;

		if (bgpId != null && !bgpId.isEmpty()) {
			BooleanExpression bgpFilter = qBgpPeer.bgpId.eq(bgpId);
			filter = (filter == null) ? bgpFilter : filter.and(bgpFilter);	
		}
		else {
			filter = Expressions.asBoolean(false).isTrue();
		}

		if (vpnv4FamilyId != null && !vpnv4FamilyId.isEmpty()) {
			BooleanExpression vpnFilter = qBgpPeer.vpnv4FamilyId.eq(vpnv4FamilyId);
			filter = (filter == null) ? vpnFilter : filter.and(vpnFilter);
		}
		setFilter(filter);

		CrudI18n crudI18n = CrudI18n.createDefault();
		crudI18n.setEditItem(EDIT_TITLE);
		crudI18n.setDeleteItem(DELETE_TITLE);
		crudI18n.setNewItem(NEW_TITLE);
		crudI18n.getConfirm().getCancel().setContent(String.format(DISCARD_MESSAGE, PEER));
		setI18n(crudI18n);
		addCrudEditColumn();
		setEditor(createBgpPeerEditor(bgpPeerService));
		exportItem(UcmdbActionConst.EXPORT_BGP_PEER);
	}

	private CrudEditor<BGPPeer> createBgpPeerEditor(BGPPeerService bgpPeerService) {
		peerEditForm = new BGPPeerEditForm<BGPPeer>();
		BinderCrudEditor<BGPPeer> peerBinderCrudEditor = new BinderCrudEditor<BGPPeer>(peerEditForm.getBinder(),
				peerEditForm) {

			/**
			*  
			*/
			private static final long serialVersionUID = 8235935181598423636L;

			@Override
			public void setItem(BGPPeer item, boolean validate) {
				peerEditForm.setBgpPeer(item, bgpId, vpnV4FamilyId);
				super.setItem(item, validate);
			}

			@Override
			public BGPPeer getItem() {
				BGPPeer peer = super.getItem();
				return peerEditForm.getBgpPeer(peer, bgpId, vpnV4FamilyId);
			}
		};
		return peerBinderCrudEditor;
	}

	@Override
	protected void setupGrid() {
		// setting up the grid
		super.setupGrid();

		addColumn(BGPPeer::getPeer, "peer", IP_GROUP_NAME, QBGPPeer.bGPPeer.peer);
		addColumn(BGPPeer::getPeerCommand, "peerCommand", COMMAND, QBGPPeer.bGPPeer.peerCommand);
		addColumn(BGPPeer::getValue, "value", VALUE, QBGPPeer.bGPPeer.value);
		addColumn(BGPPeer::getPeerImportExport, "peerImportExport", IMPORT_EXPORT, QBGPPeer.bGPPeer.peerCommand);
		getGrid().getColumns().stream().skip(1).forEach(col -> col.setFlexGrow(1));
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

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_BGP_PEER))
				editButton.setEnabled(false);
			else
				editButton.setEnabled(true);

			deleteButton.addClickListener(event -> {
				Dialog confirmDialog = DialogUtils.createConfirmDialog(DELETE_ITEM, DELETE_CONFIRM_MESSAGE,
						(e) -> deletePeer(element));
				confirmDialog.open();
			});

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.DELETE_BGP_PEER))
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
		newBtn.setId("new_bgp_peer");
		newBtn.removeThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_PRIMARY);

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_BGP_PEER))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(bgpId != null && !bgpId.isEmpty());

		addToolbarButton(newBtn);
		super.addButtons();
	}

	private void deletePeer(BGPPeer peer) {
		try {
			bgpPeerService.delete(peer);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			// log the error and display error notification
			getLogger().error("Error while deleting BGP Peer: ", e);
			NotificationManager.autoCloseableErrorNotification("Error:" + e.getMessage(), 3000, e);
		}
	}

	private void savePeer(BGPPeer peer) {
		try {
			if(bgpId == null || bgpId.isEmpty())
				throw new UcmdbException(BGP_NEEDED);
			if(!peerEditForm.getBinder().validate().isOk())
				return;
				
			if(!peerEditForm.validatePeerData(peer))
				return;
			bgpPeerService.saveBGPPeer(peer, getSelectedVersionId());
			NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully", 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			// log the error and display error notification
			getLogger().error("Error while Saving BGP Peer: ", e);
			NotificationManager.autoCloseableErrorNotification("Error:" + e.getMessage(), 3000, e);
		}

	}

	@Override
	protected void setupCrudSaveListener() {
		getCrud().addSaveListener(event -> savePeer(event.getItem()));
	}

	@Override
	protected void setupCrudDeleteListener() {
		getCrud().addDeleteListener(event -> deletePeer(event.getItem()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ROUTER_ROUTING_BGP_PEER);
	}

	public BGPPeerEditForm<BGPPeer> getEditForm() {
		return peerEditForm;
	}
}
