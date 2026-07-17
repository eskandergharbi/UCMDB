package com.nettom.ace.ucmdb.ui.explorer.views;

import java.time.LocalDateTime;

import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.view.network.InvDot1QVlan;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvDot1QVlan;
import com.nettom.ace.ucmdb.domain.model.vlan.VlanServiceType;
import com.nettom.ace.ucmdb.domain.service.view.InvDot1QVlanService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.form.InvDot1QVlanEditForm;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.crud.CrudI18n;
import com.vaadin.flow.component.crud.Crud.EditMode;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.component.icon.VaadinIcon;

public class InvDot1QVlanView extends GenericEntityCrudView<InvDot1QVlan, String> {

	private static final long serialVersionUID = 3093128773781249166L;

	private static final String EDIT_TITLE = getTranslation("ucmdb.view.edit.invDot1QVlan.edit");
	private static final String NEW_TITLE = getTranslation("ucmdb.view.edit.invDot1QVlan.new");

	private String customerVlanStatusPattern = "customerVLAN";

	public InvDot1QVlanView(InvDot1QVlanService service) {
		super(QInvDot1QVlan.invDot1QVlan, service);
		CrudI18n crudI18n = CrudI18n.createDefault();
		crudI18n.setEditItem(EDIT_TITLE);
		crudI18n.setNewItem(NEW_TITLE);
		crudI18n.getConfirm().getCancel().setContent(String.format(DISCARD_MESSAGE, "Dot1Q VLAN"));
		setI18n(crudI18n);

		getGrid().addComponentColumn(item -> {
			Button editButton = new Button(new IronIcon("vaadin", "edit"), e -> {
				edit(item, EditMode.EXISTING_ITEM);
			});

			editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_LARGE);
			editButton.getElement().setAttribute("title", UcmdbConstant.EDIT_SITE);

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_DOT1Q_VLAN))
				editButton.setEnabled(false);
			else
				editButton.setEnabled(true);
			return editButton;
		});

		setEditor(createDot1QVlanEditor(service));
		addActivationToggleColumn(service);

		Button newB = new Button("Add New Dot1Q Vlan");
		setupNewButtonListener(newB);
		newB.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		addNewItemButton(newB);
		
		exportItem(UcmdbActionConst.EXPORT_DOT1Q_VLAN);
	}

	public BinderCrudEditor<InvDot1QVlan> createDot1QVlanEditor(InvDot1QVlanService service) {
		InvDot1QVlanEditForm dot1QVlanform = new InvDot1QVlanEditForm(service, customerVlanStatusPattern);
		return new BinderCrudEditor<InvDot1QVlan>(dot1QVlanform.getBinder(), dot1QVlanform) {
			private static final long serialVersionUID = 1L;

			@Override
			public InvDot1QVlan getItem() {
				return super.getItem();
			}

			@Override
			public void setItem(InvDot1QVlan item) {
				dot1QVlanform.resetField();
				dot1QVlanform.getVlanStatus().setEnabled(true);
				if (item.getId() == null) {
					item.setServiceType(VlanServiceType.MPLS);
					dot1QVlanform.getVlanStatus().setEnabled(false);
					item.setActivationStatus(ActivationStatus.ACTIVE);
					item.setVlanCreatedDate(LocalDateTime.now());
				}
				super.setItem(item);
			}

			@Override
			public boolean validate() {
				dot1QVlanform.validateServiceAccountUsage();
				return dot1QVlanform.validateCustomerVlan() && super.validate();
			}
		};
	}

	@Override
	protected void setupGrid() {
		super.setupGrid();

		addLocaleDateColumn(InvDot1QVlan::getVlanCreatedDate, "vlanCreatedDate", UcmdbConstant.VLAN_CREATED_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvDot1QVlan.invDot1QVlan.vlanCreatedDate);
		addLocaleDateColumn(InvDot1QVlan::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvDot1QVlan.invDot1QVlan.insertdate);
		addLocaleDateColumn(InvDot1QVlan::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvDot1QVlan.invDot1QVlan.changedate);
	}

	private void addActivationToggleColumn(InvDot1QVlanService service) {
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

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.ACTIVE_DEACTIVE_DOT1Q_VLAN))
				toggleStatusButton.setEnabled(false);
			else
				toggleStatusButton.setEnabled(true);

			return toggleStatusButton;
		}).setHeader("");
	}

	private void toggleActivationStatus(InvDot1QVlan item, InvDot1QVlanService service) {
		item.setActivationStatus(item.getActivationStatus() == ActivationStatus.ACTIVE ? ActivationStatus.INACTIVE
				: ActivationStatus.ACTIVE);
		service.save(item);
		getGrid().getDataProvider().refreshItem(item);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.DOT1Q_VLAN_SHOW_REPORT);
	}
}
