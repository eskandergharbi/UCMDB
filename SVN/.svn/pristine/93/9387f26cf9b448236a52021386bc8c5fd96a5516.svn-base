package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import com.nettom.ace.ucmdb.domain.model.catalog.InvServiceBandwidth;
import com.nettom.ace.ucmdb.domain.model.catalog.QInvServiceBandwidth;
import com.nettom.ace.ucmdb.domain.service.catalog.InvServiceBandwidthService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.form.InvServiceBandwidthEditForm;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.staticelement.ServiceCatalogPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.crud.CrudI18n;
import com.vaadin.flow.component.crud.Crud.EditMode;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.SERVICE_BANDWIDTH, layout = ServiceCatalogPage.class)
public class ServiceBandwidthView extends GenericEntityCrudView<InvServiceBandwidth, String> {

	private static final long serialVersionUID = 1L;

	private static final String EDIT_SB = getTranslation("ucmdb.view.edit.invserviceaccount.edit");
	private static final String ADD_SB = getTranslation("ucmdb.view.edit.invserviceaccount.add");

	private Consumer<InvServiceBandwidth> afterDeletionAction = null;

	public ServiceBandwidthView(InvServiceBandwidthService service) {
		super(QInvServiceBandwidth.invServiceBandwidth, service);

		CrudI18n crudI18n = CrudI18n.createDefault();
		crudI18n.setEditLabel(EDIT_SB);
		crudI18n.getConfirm().getCancel().setContent(String.format(DISCARD_MESSAGE, "Service Bandwidth"));
		setI18n(crudI18n);

		getGrid().addComponentColumn(item -> {
			Button editButton = new Button(new IronIcon("vaadin", "edit"), e -> {
				edit(item, EditMode.EXISTING_ITEM);
			});

			editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_LARGE);
			editButton.getElement().setAttribute("title", UcmdbConstant.EDIT_SITE);

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_SERVICE_BANDWIDTH))
				editButton.setEnabled(false);
			else
				editButton.setEnabled(true);
			return editButton;
		});

		Button newB = new Button(ADD_SB);
		setupNewButtonListener(newB);
		newB.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_SERVICE_BANDWIDTH))
			addNewItemButton(newB).setEnabled(false);
		else
			addNewItemButton(newB);

		addDeleteColumn(item -> deleteInvAdditionalInformation(item));
		setEditor(createEditor(service));
		exportItem(UcmdbActionConst.EXPORT_SERVICE_BANDWIDTH);
	}

	public static BinderCrudEditor<InvServiceBandwidth> createEditor(InvServiceBandwidthService service) {
		InvServiceBandwidthEditForm editForm = new InvServiceBandwidthEditForm(service);
		return new BinderCrudEditor<InvServiceBandwidth>(editForm.getBinder(), editForm);
	}

	private void deleteInvAdditionalInformation(InvServiceBandwidth element) {
		try {
			List<InvServiceBandwidth> serviceBandwidthList = new ArrayList<>();
			serviceBandwidthList.add(element);
			UcmdbServices.getInstance().getServiceBandwidthService().deleteServiceBandwidth(serviceBandwidthList);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);

			if (afterDeletionAction != null)
				afterDeletionAction.accept(element);

			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.showErrorNotification("Error", e);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SERVICE_BANDWIDTH_SHOW_REPORT);
	}
}
