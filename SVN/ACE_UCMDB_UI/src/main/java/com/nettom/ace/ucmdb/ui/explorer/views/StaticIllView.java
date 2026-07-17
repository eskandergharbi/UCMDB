package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.view.network.InvIll;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvIll;
import com.nettom.ace.ucmdb.domain.service.view.InvIllService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.form.InvIllEditForm;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.crud.Crud.EditMode;
import com.vaadin.flow.component.crud.CrudI18n;
import com.vaadin.flow.component.icon.IronIcon;

public class StaticIllView extends GenericEntityCrudView<InvIll, String> {

	private static final long serialVersionUID = -6160550644608540440L;

	public StaticIllView(InvIllService service) {
		super(QInvIll.invIll, service);

		CrudI18n crudI18n = CrudI18n.createDefault();
		crudI18n.setEditItem("Edit ILL");
		crudI18n.setEditLabel("ILL");
		crudI18n.getConfirm().getCancel().setContent(String.format(DISCARD_MESSAGE, "this data"));
		setI18n(crudI18n);
//        addCrudEditColumn();

		getGrid().addComponentColumn(item -> {
			Button editButton = new Button(new IronIcon("vaadin", "edit"), e -> {
				edit(item, EditMode.EXISTING_ITEM);
			});

			editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_LARGE);
			editButton.getElement().setAttribute("title", UcmdbConstant.EDIT_SITE);

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_ILL_ON_IP_ADDRESS_MANAGEMENT))
				editButton.setEnabled(false);
			else
				editButton.setEnabled(true);
			return editButton;
		});

		Button newB = new Button("Add ILL");
		setupNewButtonListener(newB);
		newB.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_ILL_ON_IP_ADDRESS_MANAGEMENT))
			addNewItemButton(newB).setEnabled(false);
		else
			addNewItemButton(newB);

		setEditor(createipdataeditor(service));
		exportItem(UcmdbActionConst.EXPORT_ILL_ON_IP_ADDRESS_MANAGEMENT);
	}

	public static BinderCrudEditor<InvIll> createipdataeditor(InvIllService service) {
		InvIllEditForm invIllEditForm = new InvIllEditForm(service);
		return new BinderCrudEditor<InvIll>(invIllEditForm.getBinder(), invIllEditForm);
	}

	@Override
	protected void setupGrid() {
		super.setupGrid();
		addLocaleDateColumn(InvIll::getDateOfService, "dateOfService", "Date of Service",
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvIll.invIll.dateOfService);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ILL_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT);
	}
}