package com.nettom.ace.ucmdb.ui.explorer.views;

import java.time.LocalDateTime;

import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.view.network.InvQinQMplsVlan;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvQinQMplsVlan;
import com.nettom.ace.ucmdb.domain.service.view.InvQinQMplsVlanService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.form.InvQinQMplsVlanEditFrom;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.crud.CrudI18n;
import com.vaadin.flow.component.crud.Crud.EditMode;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.component.icon.VaadinIcon;

public class InvQinQMplsVlanView extends GenericEntityCrudView<InvQinQMplsVlan, String> {

	private static final long serialVersionUID = 3093128773781249166L;

	private static final String EDIT_TITLE = getTranslation("ucmdb.view.edit.invQinQP2PIllVlan.edit");
	private static final String NEW_TITLE = getTranslation("ucmdb.view.edit.invQinQP2PIllVlan.new");

	private String customerVlanStatusPattern = "customerVLAN";

	public InvQinQMplsVlanView(InvQinQMplsVlanService service) {
		super(QInvQinQMplsVlan.invQinQMplsVlan, service);
		CrudI18n crudI18n = CrudI18n.createDefault();
		crudI18n.setEditItem(EDIT_TITLE);
		crudI18n.setNewItem(NEW_TITLE);
		crudI18n.setDeleteItem("");
		crudI18n.getConfirm().getCancel().setContent(String.format(DISCARD_MESSAGE, "QinQ Mpls VLAN"));
		setI18n(crudI18n);
//		addCrudEditColumn();

		getGrid().addComponentColumn(item -> {
			Button editButton = new Button(new IronIcon("vaadin", "edit"), e -> {
				edit(item, EditMode.EXISTING_ITEM);
			});

			editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_LARGE);
			editButton.getElement().setAttribute("title", UcmdbConstant.EDIT_SITE);

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_QINQ_MPLS_VLAN))
				editButton.setEnabled(false);
			else
				editButton.setEnabled(true);
			return editButton;
		});

		Button newB = new Button("Add New QinQ Mpls Vlan");
		setupNewButtonListener(newB);
		newB.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		addNewItemButton(newB);
		setEditor(createipdataeditor(service));
		addActivationToggleColumn(service);

		addItem(UcmdbActionConst.CREATE_QINQ_MPLS_VLAN);
		exportItem(UcmdbActionConst.EXPORT_QINQ_MPLS_VLAN);
	}

	public BinderCrudEditor<InvQinQMplsVlan> createipdataeditor(InvQinQMplsVlanService service) {
		InvQinQMplsVlanEditFrom QinQMplsVlanform = new InvQinQMplsVlanEditFrom(service, customerVlanStatusPattern);
		return new BinderCrudEditor<InvQinQMplsVlan>(QinQMplsVlanform.getBinder(), QinQMplsVlanform) {
			private static final long serialVersionUID = 1L;

			@Override
			public InvQinQMplsVlan getItem() {
				return super.getItem();
			}

			@Override
			public void setItem(InvQinQMplsVlan item) {
//				QinQMplsVlanform.resetField();
				QinQMplsVlanform.getVlanStatus().setEnabled(true);
				if (item.getId() == null) {
					QinQMplsVlanform.getVlanStatus().setEnabled(false);
					item.setActivationStatus(ActivationStatus.ACTIVE);
					item.setVlanCreatedDate(LocalDateTime.now());
				}
				super.setItem(item);
			}
		};
	}

	private void addActivationToggleColumn(InvQinQMplsVlanService service) {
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

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.ACTIVE_DEACTIVE_QINQ_MPLS_VLAN))
				toggleStatusButton.setEnabled(false);
			else
				toggleStatusButton.setEnabled(true);

			return toggleStatusButton;
		}).setHeader("");
	}

	private void toggleActivationStatus(InvQinQMplsVlan item, InvQinQMplsVlanService service) {
		item.setActivationStatus(item.getActivationStatus() == ActivationStatus.ACTIVE ? ActivationStatus.INACTIVE
				: ActivationStatus.ACTIVE);
		service.save(item);
		getGrid().getDataProvider().refreshItem(item);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.QINQ_MPLS_VLAN_SHOW_REPORT);
	}
}
