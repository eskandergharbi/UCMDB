package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.view.network.InvDhcpIp;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvDhcpIp;
import com.nettom.ace.ucmdb.domain.service.view.InvDhcpIpService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.form.InvDhcpEditForm;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.crud.Crud.EditMode;
import com.vaadin.flow.component.crud.CrudI18n;
import com.vaadin.flow.component.icon.IronIcon;

public class StaticDhcpIpView extends GenericEntityCrudView<InvDhcpIp, String> {

	private static final long serialVersionUID = -6160550644608540440L;

	public StaticDhcpIpView(InvDhcpIpService service) {
		super(QInvDhcpIp.invDhcpIp, service);

		CrudI18n crudI18n = CrudI18n.createDefault();
		crudI18n.setEditItem("Edit DHCP IP");
		crudI18n.setEditLabel("DHCP IP");
		crudI18n.getConfirm().getCancel().setContent(String.format(DISCARD_MESSAGE, "this DHCP IP data"));
		setI18n(crudI18n);
//        addCrudEditColumn();

		getGrid().addComponentColumn(item -> {
			Button editButton = new Button(new IronIcon("vaadin", "edit"), e -> {
				edit(item, EditMode.EXISTING_ITEM);
			});

			editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_LARGE);
			editButton.getElement().setAttribute("title", UcmdbConstant.EDIT_SITE);

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_DHCP_IP_ON_IP_ADDRESS_MANAGEMENT))
				editButton.setEnabled(false);
			else
				editButton.setEnabled(true);
			return editButton;
		});

		Button newB = new Button("Add DHCP IP");
		setupNewButtonListener(newB);
		newB.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_DHCP_IP_ON_IP_ADDRESS_MANAGEMENT))
			addNewItemButton(newB).setEnabled(false);
		else
			addNewItemButton(newB);

		setEditor(createipdataeditor(service));
		exportItem(UcmdbActionConst.EXPORT_DHCP_IP_ON_IP_ADDRESS_MANAGEMENT);
	}

	public static BinderCrudEditor<InvDhcpIp> createipdataeditor(InvDhcpIpService service) {
		InvDhcpEditForm invDhcpEditForm = new InvDhcpEditForm(service);
		return new BinderCrudEditor<InvDhcpIp>(invDhcpEditForm.getBinder(), invDhcpEditForm);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.DHCP_IP_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT);
	}
}
