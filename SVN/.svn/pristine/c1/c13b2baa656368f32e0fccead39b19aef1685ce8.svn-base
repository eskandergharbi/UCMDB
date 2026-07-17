package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

import com.nettom.ace.ucmdb.domain.model.view.networkservice.InvNetworkServiceProvisionning;
import com.nettom.ace.ucmdb.domain.model.view.networkservice.QInvNetworkServiceProvisionning;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.GenerateFileUtils;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.component.orderedlayout.FlexLayout;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.router.QueryParameters;

public class NetworkServiceProvisioningView extends GenericEntityCrudView<InvNetworkServiceProvisionning, String> {

	private static final long serialVersionUID = 1L;

	private static final String NEW_NETWORK_SERVICE_PROVISIONING = getTranslation(
			"ucmdb.view.new.network.service.provisioning");
	private static final String GENERATE_WO = getTranslation("ucmdb.view.new.network.service.provisioning.generate-wo");
	private static final String GENERATE_WO_SUCCESS = getTranslation(
			"ucmdb.view.service.provisioning.generate-wo-success");

	public NetworkServiceProvisioningView() {
		super(QInvNetworkServiceProvisionning.invNetworkServiceProvisionning,
				UcmdbServiceProvider.getInstance().getInvNetworkServiceProvisionningService());

		setFilter(QInvNetworkServiceProvisionning.invNetworkServiceProvisionning.isDeleted.eq(false).and(
				QInvNetworkServiceProvisionning.invNetworkServiceProvisionning.versionId.eq(getSelectedVersionId())));
		exportItem(UcmdbActionConst.EXPORT_NETWORK_SERIVCE_PROVISIONNING);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_NETWORK_SERVICE_PROVISIONING);
		newBtn.setId("ADD_NODE");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_NETWORK_SERIVCE_PROVISIONNING))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);
		;

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.STATIC_ELEMENT_NETWORK_SERVICE_PROVISIONING_GENERAL, param);
		});
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {

//			UcmdbUIUtils.navigate("static_element/networkserviceprovisioning/" + element.getWorkOrderNb() + "_"
//					+ element.getTechnology() + "/general");
			String element_id = element.getWorkOrderNb() + "_"	+ element.getTechnology();
			UcmdbUIUtils.navigateToEditForm(element_id, AppRouteConstant.STATIC_ELEMENT_NETWORK_SERVICE_PROVISIONING);
		}, this::deleteNetworkServiceProvisionning, this::generateWo);
	
		super.setupGrid();
		addLocaleDateColumn(InvNetworkServiceProvisionning::getRequestDate, "requestDate", "Request Date",
				UcmdbConstantUtils.getChoiceOfDateFormat(),
				QInvNetworkServiceProvisionning.invNetworkServiceProvisionning.requestDate);
		addLocaleDateColumn(InvNetworkServiceProvisionning::getWoCreationDate, "woCreationDate", "Wo Creation Date",
				UcmdbConstantUtils.getChoiceOfDateFormat(),
				QInvNetworkServiceProvisionning.invNetworkServiceProvisionning.woCreationDate);
		
		addColumn(InvNetworkServiceProvisionning::getChangedby, "CHANGED_BY_KEY", "Last Changed By",
				QInvNetworkServiceProvisionning.invNetworkServiceProvisionning.changedby);
		addColumn(InvNetworkServiceProvisionning::getInsertBy, "INSERT_BY_KEY", "Insert By",
				QInvNetworkServiceProvisionning.invNetworkServiceProvisionning.insertBy);
		addLocaleDateColumn(InvNetworkServiceProvisionning::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(),
				QInvNetworkServiceProvisionning.invNetworkServiceProvisionning.insertdate);
		addLocaleDateColumn(InvNetworkServiceProvisionning::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(),
				QInvNetworkServiceProvisionning.invNetworkServiceProvisionning.changedate);
	}

	protected void addActionsColumn(Consumer<InvNetworkServiceProvisionning> editAction,
			Consumer<InvNetworkServiceProvisionning> deleteAction,
			Consumer<InvNetworkServiceProvisionning> generateWoAction) {
		getGrid().addComponentColumn(item -> {
			HorizontalLayout actionLayout = new HorizontalLayout();
			actionLayout.setPadding(false);
			actionLayout.setMargin(false);
			actionLayout.getStyle().set("gap", "0px");

			IronIcon editIcon = new IronIcon("vaadin", "edit");
			Button editButton = new Button(editIcon);
			editButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE, ButtonVariant.LUMO_LARGE);
			editButton.getElement().setAttribute("title", EDIT_ELEMENT);
			editButton.addClickListener(e -> editAction.accept(item));

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_NETWORK_SERIVCE_PROVISIONNING))
				editButton.setEnabled(false);
			else
				editButton.setEnabled(true);

			IronIcon trashIcon = new IronIcon("vaadin", "trash");
			Button deleteButton = new Button(trashIcon);
			deleteButton.addThemeVariants(ButtonVariant.LUMO_ERROR, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_SMALL);
			deleteButton.getElement().setAttribute("title", DELETE_ITEM);
			deleteButton.addClickListener(event -> {
				Dialog confirmDialog = createConfirmDialog(item, (e, id) -> deleteAction.accept(e));
				confirmDialog.open();
			});

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.DELETE_NETWORK_SERIVCE_PROVISIONNING))
				deleteButton.setEnabled(false);
			else
				deleteButton.setEnabled(true);

			IronIcon generateWoIcon = new IronIcon("vaadin", "file-add");
			Button generateWoButton = new Button(generateWoIcon);
			generateWoButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE, ButtonVariant.LUMO_LARGE);
			generateWoButton.getElement().setAttribute("title", GENERATE_WO);
			generateWoButton.addClickListener(event -> generateWoAction.accept(item));

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.GENERATE_WO_NETWORK_SERIVCE_PROVISIONNING))
				generateWoButton.setEnabled(false);
			else
				generateWoButton.setEnabled(true);

			actionLayout.add(editButton, deleteButton, generateWoButton);

			return actionLayout;
		}).setKey(UcmdbConstant.DEFAULT_ACTION_KEY).setHeader("");
	}

	private Dialog createConfirmDialog(InvNetworkServiceProvisionning networkServiceProvisionning,
			BiConsumer<InvNetworkServiceProvisionning, String> action) {

		Dialog confirmDialog = new Dialog();

		Text headline = new Text(DELETE_MESSAGE);

		Button confirmButton = new Button(DELETE_CONFIRM);
		confirmButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY, ButtonVariant.LUMO_ERROR);

		confirmDialog.add(headline);

		confirmButton.addClickListener(event -> {
			action.accept(networkServiceProvisionning, networkServiceProvisionning.getId());
			confirmDialog.close();
		});

		Button cancelButton = new Button(DELETE_CANCEL, event -> confirmDialog.close());
		cancelButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

		HorizontalLayout buttonsLayout = new HorizontalLayout();
		buttonsLayout.setWidthFull();

		FlexLayout horizontalLayout = new FlexLayout();
		horizontalLayout.setWidthFull();
		horizontalLayout.setJustifyContentMode(JustifyContentMode.BETWEEN);

		horizontalLayout.add(cancelButton, confirmButton);

		confirmDialog.add(buttonsLayout, horizontalLayout);

		return confirmDialog;
	}

	@Override
	protected void onSaveSuccess(InvNetworkServiceProvisionning entity) {
		NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully", 3000);
	}

	@Override
	protected void onSaveFail(InvNetworkServiceProvisionning entity, String message) {
		try {
			NotificationManager.autoCloseableErrorNotification(message, 5000);
		} catch (Exception e) {
			getLogger().error("error", e);
		}
	}

	private void deleteNetworkServiceProvisionning(InvNetworkServiceProvisionning provisionning) {
		try {
			UcmdbServices.getInstance().getInvNetworkServiceProvisionningService()
					.deleteNetworkServiceProvisionning(provisionning);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			getLogger().error("Error while deleting newtork service provisionning:", e);
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 5000);
		}
	}

	private void generateWo(InvNetworkServiceProvisionning provisionning) {
		try {
			byte[] fileBytes = UcmdbServices.getInstance().getInvNetworkServiceProvisionningService()
					.generateWo(provisionning);
			if (fileBytes == null) {
				NotificationManager.autoCloseableErrorNotification("Failed to generate WO file: No content available.",
						3000);
				return;
			}

			GenerateFileUtils.generateAndOpenTempFile(fileBytes,
					provisionning.getTechnology() + "-" + provisionning.getWorkOrderNb(), ".pdf", GENERATE_WO_SUCCESS,
					"Error generating WO: ");
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification("Error generating WO: " + e.getMessage(), 3000);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.NETWORK_SERIVCE_PROVISIONNING_SHOW_REPORT);
	}
}