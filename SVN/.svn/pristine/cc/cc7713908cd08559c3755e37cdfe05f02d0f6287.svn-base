package com.nettom.ace.ucmdb.ui.explorer.views;

import java.time.LocalDateTime;

import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.view.network.InvQinQP2PIllVlan;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvQinQP2PIllVlan;
import com.nettom.ace.ucmdb.domain.service.view.InvQinQP2PIllVlanService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.form.InvQinQP2PIllVlanEditForm;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.crud.Crud.EditMode;
import com.vaadin.flow.component.crud.CrudI18n;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.component.icon.VaadinIcon;

public class InvQinQP2PIllVlanView extends GenericEntityCrudView<InvQinQP2PIllVlan, String> {
	private static final long serialVersionUID = 3093128773781249166L;

	private static final String EDIT_TITLE = getTranslation("ucmdb.view.edit.invQinQP2PIllVlan.edit");
	private static final String NEW_TITLE = getTranslation("ucmdb.view.edit.invQinQP2PIllVlan.new");

	private String customerVlanStatusPattern = "customerVLAN";

	public InvQinQP2PIllVlanView(InvQinQP2PIllVlanService service) {
		super(QInvQinQP2PIllVlan.invQinQP2PIllVlan, service);
		CrudI18n crudI18n = CrudI18n.createDefault();
		crudI18n.setEditItem(EDIT_TITLE);
		crudI18n.setNewItem(NEW_TITLE);
		crudI18n.setDeleteItem("");
		crudI18n.getConfirm().getCancel().setContent(String.format(DISCARD_MESSAGE, "QinQ P2P/ILL VLAN"));
		setI18n(crudI18n);
//		addCrudEditColumn();

		getGrid().addComponentColumn(item -> {
			Button editButton = new Button(new IronIcon("vaadin", "edit"), e -> {
				edit(item, EditMode.EXISTING_ITEM);
			});

			editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_LARGE);
			editButton.getElement().setAttribute("title", UcmdbConstant.EDIT_SITE);

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_QINQ_P2P_OUTER_VLAN))
				editButton.setEnabled(false);
			else
				editButton.setEnabled(true);
			return editButton;
		});

		Button newB = new Button("Add New QinQ P2P/Ill Vlan");
		setupNewButtonListener(newB);
		newB.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
//		addNewItemButton(newB);
		setEditor(createipdataeditor(service));
		addActivationToggleColumn(service);

		addItem(UcmdbActionConst.CREATE_QINQ_P2P_OUTER_VLAN);
		exportItem(UcmdbActionConst.EXPORT_QINQ_P2P_OUTER_VLAN);
	}

	public BinderCrudEditor<InvQinQP2PIllVlan> createipdataeditor(InvQinQP2PIllVlanService service) {
		InvQinQP2PIllVlanEditForm QinQP2PIllVlanform = new InvQinQP2PIllVlanEditForm(service,
				customerVlanStatusPattern);
		return new BinderCrudEditor<InvQinQP2PIllVlan>(QinQP2PIllVlanform.getBinder(), QinQP2PIllVlanform) {
			private static final long serialVersionUID = 1L;

			@Override
			public InvQinQP2PIllVlan getItem() {
				return super.getItem();
			}

			@Override
			public void setItem(InvQinQP2PIllVlan item) {
				QinQP2PIllVlanform.resetField();
				QinQP2PIllVlanform.getVlanStatus().setEnabled(true);
				if (item.getId() == null) {
					QinQP2PIllVlanform.getVlanStatus().setEnabled(false);
					item.setActivationStatus(ActivationStatus.ACTIVE);
					item.setVlanCreatedDate(LocalDateTime.now());
				}
				super.setItem(item);
			}
		};
	}

	private void addActivationToggleColumn(InvQinQP2PIllVlanService service) {
		getGrid().addComponentColumn(item -> {
			Button toggleStatusButton = new Button();
			toggleStatusButton.setIcon(item.getActivationStatus() == ActivationStatus.ACTIVE ? VaadinIcon.CLOSE.create()
					: VaadinIcon.CHECK.create());

			toggleStatusButton.removeThemeVariants(ButtonVariant.LUMO_ERROR, ButtonVariant.LUMO_SUCCESS);

			if (item.getActivationStatus() == ActivationStatus.ACTIVE) {
				toggleStatusButton.addThemeVariants(ButtonVariant.LUMO_ERROR);
			} else {
				toggleStatusButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS);
			}
			toggleStatusButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE, ButtonVariant.LUMO_LARGE);

			toggleStatusButton.addClickListener(event -> {
				toggleActivationStatus(item, service);
			});

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.ACTIVE_DEACTIVE_QINQ_P2P_OUTER_VLAN))
				toggleStatusButton.setEnabled(false);
			else
				toggleStatusButton.setEnabled(true);

			return toggleStatusButton;
		}).setHeader("");
	}

	private void toggleActivationStatus(InvQinQP2PIllVlan item, InvQinQP2PIllVlanService service) {
		item.setActivationStatus(item.getActivationStatus() == ActivationStatus.ACTIVE ? ActivationStatus.INACTIVE
				: ActivationStatus.ACTIVE);
		service.save(item);
		getGrid().getDataProvider().refreshItem(item);
	}

	@Override
	protected void onSaveSuccess(InvQinQP2PIllVlan entity) {
		NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully", 3000);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.QINQ_P2P_OUTER_VLAN_SHOW_REPORT);
	}
}
