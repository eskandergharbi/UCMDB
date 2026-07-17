package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.InvServiceAccount;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.QInvServiceAccount;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.QInvIPData;
import com.nettom.ace.ucmdb.domain.service.view.InvServiceAccountService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.OntCsvImportContainer;
import com.nettom.ace.ucmdb.ui.csvimport.containers.OntLogicalConfigCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.staticelement.StaticElementLayout;
import com.nettom.ace.ucmdb.ui.form.InvServiceAccountEditForm;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.crud.CrudI18n;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.SERVICE_ACCOUNT, layout = StaticElementLayout.class)
public class InvServiceAccountView extends GenericEntityCrudView<InvServiceAccount, String> {

	private static final long serialVersionUID = -3295813650049786027L;

	private static final String EDIT_SERVICE_ACCOUNT = getTranslation("ucmdb.view.edit.invserviceaccount.edit");
	private static final String ADD_SERVICE_ACCOUNT = getTranslation("ucmdb.view.edit.serviceaccount.add");
	private static final String ALREADY_DEACTIVATED = getTranslation(
			"ucmdb.view.edit.invserviceaccount.alreadydeactivated");
	private static final String DEACTIVATED_SUCCESS = getTranslation("ucmdb.view.edit.invserviceaccount.deactivated");

	public InvServiceAccountView(InvServiceAccountService service) {
	    super(QInvServiceAccount.invServiceAccount, service);

	    setEditor(createEditor(service));

	    CrudI18n crudI18n = CrudI18n.createDefault();
	    crudI18n.setEditLabel(EDIT_SERVICE_ACCOUNT);
	    crudI18n.getConfirm().getCancel().setContent(String.format(DISCARD_MESSAGE, "Service Account"));
	    setI18n(crudI18n);

	    addCrudEditColumn();

        addActivationToggleColumn(service);
	}

	@Override
	protected void addButtons() {
	    Button newBtn = new Button(ADD_SERVICE_ACCOUNT);
	    newBtn.setId("ADD_NODE");

	    newBtn.addClickListener(e -> getCrud().edit(new InvServiceAccount(), com.vaadin.flow.component.crud.Crud.EditMode.NEW_ITEM));

	    addToolbarButton(newBtn);
	    setEditor(createEditor(UcmdbServices.getInstance().getInvServiceAccountService()));
	    super.addButtons();
	}

	public static BinderCrudEditor<InvServiceAccount> createEditor(InvServiceAccountService service) {
		InvServiceAccountEditForm editForm = new InvServiceAccountEditForm(service);
		return new BinderCrudEditor<InvServiceAccount>(editForm.getBinder(), editForm);
	}

	@Override
	protected void setupGrid() {
		super.setupGrid();
		addColumn(InvServiceAccount::getInsertBy, "insertBy", "Insert By", QInvIPData.invIPData.mask);
		addLocaleDateColumn(InvServiceAccount::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvServiceAccount.invServiceAccount.insertdate);
		addColumn(InvServiceAccount::getChangedby, "changedby", "Last Changed By", QInvIPData.invIPData.mask);
		addLocaleDateColumn(InvServiceAccount::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvServiceAccount.invServiceAccount.changedate);
	}

	private void addActivationToggleColumn(InvServiceAccountService service) {
		getGrid().addComponentColumn(item -> {
			Button toggleStatusButton = new Button();

			toggleStatusButton.setIcon(VaadinIcon.CLOSE.create());

			toggleStatusButton.removeThemeVariants(ButtonVariant.LUMO_ERROR, ButtonVariant.LUMO_SUCCESS);
			toggleStatusButton.addThemeVariants(ButtonVariant.LUMO_ERROR);

			toggleStatusButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE, ButtonVariant.LUMO_LARGE);

			toggleStatusButton.addClickListener(event -> {
				if (item.getActivationStatus() == ActivationStatus.ACTIVE) {
					deactivateStatus(item, service);
				} else {
					NotificationManager.autoCloseablePrimaryNotification(ALREADY_DEACTIVATED, 3000);
				}
			});

			return toggleStatusButton;
		}).setHeader("");
	}

	private void deactivateStatus(InvServiceAccount item, InvServiceAccountService service) {
		if (item.getActivationStatus() == ActivationStatus.ACTIVE) {
			item.setActivationStatus(ActivationStatus.INACTIVE);
			service.save(item);
			getGrid().getDataProvider().refreshItem(item);

			NotificationManager.autoCloseableSuccessNotification(DEACTIVATED_SUCCESS, 3000);
		}
	}

	@Override
	protected void onDeleteSuccess(InvServiceAccount entity) {
		super.onDeleteSuccess(entity);
		NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SERVICE_ACCOUNT_NO_SHOW_REPORT);
	}
}
