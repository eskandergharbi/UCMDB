package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.view.network.InvIpPrefix;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvIpPrefix;
import com.nettom.ace.ucmdb.domain.service.view.InvIpPrefixService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.form.InvIpPrefixEditForm;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.crud.Crud.EditMode;
import com.vaadin.flow.component.crud.CrudI18n;
import com.vaadin.flow.component.icon.IronIcon;

public class StaticIpPrefixView extends GenericEntityCrudView<InvIpPrefix, String> {

	private static final long serialVersionUID = -6160550644608540440L;

	public StaticIpPrefixView(InvIpPrefixService service) {
		super(QInvIpPrefix.invIpPrefix, service);
		
		CrudI18n crudI18n = CrudI18n.createDefault();
		crudI18n.setEditItem("Edit Public IP Prefix");
		crudI18n.setEditLabel("Public IP Prefix");
		crudI18n.getConfirm().getCancel().setContent(String.format(DISCARD_MESSAGE, "this Public IP Prefix data"));
		setI18n(crudI18n);
//		addCrudEditColumn();
		
		getGrid().addComponentColumn(item -> {
			Button editButton = new Button(new IronIcon("vaadin", "edit"), e -> {
				edit(item, EditMode.EXISTING_ITEM);
			});

			editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_LARGE);
			editButton.getElement().setAttribute("title", UcmdbConstant.EDIT_SITE);

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_PUBLIC_IP_PREFIX_ON_IP_ADDRESS_MANAGEMENT))
				editButton.setEnabled(false);
			else
				editButton.setEnabled(true);
			return editButton;
		});

		Button newB = new Button("Add Public IP Prefix");
		setupNewButtonListener(newB);
		newB.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		
		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_PUBLIC_IP_PREFIX_ON_IP_ADDRESS_MANAGEMENT))
			addNewItemButton(newB).setEnabled(false);
		else
			addNewItemButton(newB);
		
		setEditor(createipdataeditor(service));
		exportItem(UcmdbActionConst.EXPORT_PUBLIC_IP_PREFIX_ON_IP_ADDRESS_MANAGEMENT);
	}

	public static BinderCrudEditor<InvIpPrefix> createipdataeditor(InvIpPrefixService service) {
		InvIpPrefixEditForm invIpPrefixEditForm = new InvIpPrefixEditForm(service);
		return new BinderCrudEditor<InvIpPrefix>(invIpPrefixEditForm.getBinder(), invIpPrefixEditForm);
	}
	
    @Override
	protected void setupGrid() {
		super.setupGrid();
		addLocaleDateColumn(InvIpPrefix::getUpdate, "update", "Update", UcmdbConstantUtils.getChoiceOfDateFormat(),  QInvIpPrefix.invIpPrefix.update);
    }

    @Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ROUTER_ROUTING_IP_PREFIX_LIST_REPORT);
	}
}