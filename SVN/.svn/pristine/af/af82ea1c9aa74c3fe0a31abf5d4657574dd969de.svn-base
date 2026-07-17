package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceType;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.QServiceTypeConfiguration;
import com.nettom.ace.ucmdb.domain.model.view.serviceaccount.InvServiceTypeConfiguration;
import com.nettom.ace.ucmdb.domain.model.view.serviceaccount.QInvServiceTypeConfiguration;
import com.nettom.ace.ucmdb.domain.service.view.InvServiceTypeConfigurationService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.form.InvServiceTypeConfigurationEditForm;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.staticelement.ServiceCatalogPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.DialogUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.crud.Crud;
import com.vaadin.flow.component.crud.Crud.EditMode;
import com.vaadin.flow.component.crud.CrudI18n;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.SERVICE_TYPE_CONFIGURATION, layout = ServiceCatalogPage.class)
public class ServiceTypeConfigurationView extends GenericEntityCrudView<InvServiceTypeConfiguration, String> {

	private static final long serialVersionUID = 1L;

	private static final String DELETE_SUCCESS = getTranslation("ucmdb.ucmdb.deleting.compeleted.successfully");
	private static final String EDIT_ITEM = getTranslation("ucmdb.view.router.edit.vrf-routing-table.edit-vrf");
	private static final String SERVICE_TYPE = getTranslation("ucmdb.view.service.type");

	private Consumer<InvServiceTypeConfiguration> afterDeletionAction = null;

	public ServiceTypeConfigurationView() {
		super(QInvServiceTypeConfiguration.invServiceTypeConfiguration,
				UcmdbServiceProvider.getInstance().getInvServiceTypeConfigurationService(), SERVICE_TYPE);

		dataProvider.refreshAll();

		getGrid().addComponentColumn(item ->{
			Button editButton = new Button(new IronIcon("vaadin", "edit"), e ->{
				edit(item, EditMode.EXISTING_ITEM);
			});
			
			editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_LARGE);
			editButton.getElement().setAttribute("title", UcmdbConstant.EDIT_SITE);
			
			if(!SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_SERVICE_TYPE))
				editButton.setEnabled(false);
	        else
	        	editButton.setEnabled(true);
			return editButton;
		});
		
//		addNewItemButton();
//		addCrudEditColumn();
		addItem(UcmdbActionConst.CREATE_SERVICE_TYPE);
		exportItem(UcmdbActionConst.EXPORT_SERVICE_TYPE);
		setEditor(createInvServiceTypeConfigurationEditor(
				UcmdbServiceProvider.getInstance().getInvServiceTypeConfigurationService()));
	}

	public BinderCrudEditor<InvServiceTypeConfiguration> createInvServiceTypeConfigurationEditor(
			InvServiceTypeConfigurationService service) {

		InvServiceTypeConfigurationEditForm invServiceTypeConfigurationEditForm = new InvServiceTypeConfigurationEditForm(
				service);

		BinderCrudEditor<InvServiceTypeConfiguration> bce = new BinderCrudEditor<InvServiceTypeConfiguration>(
				invServiceTypeConfigurationEditForm.getBinder(), invServiceTypeConfigurationEditForm) {
			private static final long serialVersionUID = 1L;

			@Override
			public void setItem(InvServiceTypeConfiguration item, boolean validate) {
				CrudI18n i18n = CrudI18n.createDefault();

				i18n.setEditItem("");
				i18n.setNewItem("");
				getCrud().setI18n(i18n);

				Set<String> setConfiguration = new HashSet<>();

				if (item != null && item.getSlaConfigurationCategries() != null) {
					setConfiguration = Arrays.stream(item.getSlaConfigurationCategries().split(","))
							.filter(s -> !s.isEmpty()).collect(Collectors.toSet());

					item.setSlaCategories(setConfiguration);
				}

				Set<ServiceType> serviceTypes = new HashSet<>();
				
				if (item != null && item.getClassOfService() != null) {
					serviceTypes = Arrays.stream(item.getClassOfService().split(","))
							.filter(s -> !s.isEmpty()).map(ServiceType::valueOf).collect(Collectors.toSet());

					item.setServiceTypes(serviceTypes);
				}
				
				invServiceTypeConfigurationEditForm.setItem(item);
				super.setItem(item, validate);
			};

			@Override
			public InvServiceTypeConfiguration getItem() {
				InvServiceTypeConfiguration additionalInformation = super.getItem();
				return invServiceTypeConfigurationEditForm.getItem(additionalInformation, null);
			}

		};
		return bce;
	}

	public void addEditColumn(Consumer<InvServiceTypeConfiguration> editAction) {
		this.getGrid().addComponentColumn(element -> {
			HorizontalLayout actions = new HorizontalLayout();

			IronIcon eyeIcon = new IronIcon("vaadin", "edit");
			Button editButton = new Button(eyeIcon);
			editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_LARGE);
			editButton.getElement().setAttribute("title", UcmdbConstant.EDIT_SITE);
			editButton.addClickListener(e -> {
				editAction.accept(element);
			});

			actions.add(editButton);
			return actions;
		}).setKey(UcmdbConstant.DEFAULT_ACTION_KEY).setHeader("");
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

			IronIcon eyeIcon = new IronIcon("vaadin", "edit");
			Button editButton = new Button(eyeIcon);
			editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_LARGE);
			editButton.getElement().setAttribute("title", EDIT_ITEM);

			deleteButton.addClickListener(event -> {
				Dialog confirmDialog = DialogUtils.createConfirmDialog(DELETE_ITEM, DELETE_CONFIRM_MESSAGE,
						(e) -> deleteInvAdditionalInformation(element));
				confirmDialog.open();
			});

			editButton.addClickListener(e -> edit(element, Crud.EditMode.EXISTING_ITEM));

			actionLayout.add(editButton, deleteButton);
			return editButton;
		});
	}

	private void deleteInvAdditionalInformation(InvServiceTypeConfiguration invServiceTypeConfiguration) {
		try {
//			UcmdbServices.getInstance().getInvServiceTypeConfigurationService().delete(invServiceTypeConfiguration);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);

			if (afterDeletionAction != null)
				afterDeletionAction.accept(invServiceTypeConfiguration);

			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.showErrorNotification("Error", e);
		}
	}

	@Override
	protected void setupGrid() {
		super.setupGrid();
		addLocaleDateColumn(InvServiceTypeConfiguration::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(),
				QServiceTypeConfiguration.serviceTypeConfiguration.insertdate);
		addLocaleDateColumn(InvServiceTypeConfiguration::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(),
				QServiceTypeConfiguration.serviceTypeConfiguration.changedate);
	}
}
