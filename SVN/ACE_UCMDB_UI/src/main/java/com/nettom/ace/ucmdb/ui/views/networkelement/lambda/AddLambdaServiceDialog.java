package com.nettom.ace.ucmdb.ui.views.networkelement.lambda;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaService;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaRoute;
import com.nettom.ace.ucmdb.domain.model.view.network.InvWdm;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;

public class AddLambdaServiceDialog extends Dialog {

	private static final long serialVersionUID = 1L;

	private final InvLambdaRoute lambdaRoute;
	private final String versionId;
	private final Runnable onSaveCallback;

	private TextField serviceNameField;
	private ComboBox<InvWdm> startNodeCombo;
	private ComboBox<InvNodeInterface> startInterfaceCombo;
	private ComboBox<InvWdm> endNodeCombo;
	private ComboBox<InvNodeInterface> endInterfaceCombo;

	public AddLambdaServiceDialog(InvLambdaRoute lambdaRoute, String versionId, Runnable onSaveCallback) {
		this.lambdaRoute = lambdaRoute;
		this.versionId = versionId;
		this.onSaveCallback = onSaveCallback;

		setWidth("600px");
		setCloseOnOutsideClick(false);
		setCloseOnEsc(true);

		buildLayout();
		loadInitialData();
	}

	private void buildLayout() {
		VerticalLayout content = new VerticalLayout();
		content.setPadding(false);
		content.setSpacing(true);

		H3 title = new H3(getTranslation("ucmdb.view.add.service.to.lambda"));
		content.add(title);

		FormLayout form = buildForm();
		content.add(form);

		HorizontalLayout buttons = buildButtons();
		content.add(buttons);

		add(content);
	}

	private FormLayout buildForm() {
		FormLayout form = new FormLayout();
		form.setResponsiveSteps(new FormLayout.ResponsiveStep("0", 2));

		serviceNameField = new TextField(getTranslation("ucmdb.view.service.name"));
		serviceNameField.setWidthFull();
		serviceNameField.setRequired(true);

		startNodeCombo = new ComboBox<>(getTranslation("ucmdb.view.start.node"));
		startNodeCombo.setWidthFull();
		startNodeCombo.setItemLabelGenerator(wdm -> wdm.getObjectId() != null ? wdm.getObjectId() : wdm.getName());
		startNodeCombo.addValueChangeListener(e -> onStartNodeChanged(e.getValue()));

		startInterfaceCombo = new ComboBox<>(getTranslation("ucmdb.view.start.interface"));
		startInterfaceCombo.setWidthFull();
		startInterfaceCombo.setItemLabelGenerator(iface -> iface.getKey() != null ? iface.getKey() : iface.getId());

		endNodeCombo = new ComboBox<>(getTranslation("ucmdb.view.end.node"));
		endNodeCombo.setWidthFull();
		endNodeCombo.setItemLabelGenerator(wdm -> wdm.getObjectId() != null ? wdm.getObjectId() : wdm.getName());
		endNodeCombo.addValueChangeListener(e -> onEndNodeChanged(e.getValue()));

		endInterfaceCombo = new ComboBox<>(getTranslation("ucmdb.view.end.interface"));
		endInterfaceCombo.setWidthFull();
		endInterfaceCombo.setItemLabelGenerator(iface -> iface.getKey() != null ? iface.getKey() : iface.getId());

		form.add(serviceNameField, 2);
		form.add(startNodeCombo, startInterfaceCombo);
		form.add(endNodeCombo, endInterfaceCombo);

		return form;
	}

	private HorizontalLayout buildButtons() {
		HorizontalLayout buttons = new HorizontalLayout();
		buttons.setWidthFull();
		buttons.setJustifyContentMode(FlexComponent.JustifyContentMode.END);

		Button cancelButton = new Button(getTranslation("ucmdb.view.cancel"), e -> close());
		cancelButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY);

		Button saveButton = new Button(getTranslation("ucmdb.view.save"), e -> saveService());
		saveButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

		buttons.add(cancelButton, saveButton);
		return buttons;
	}

	private void loadInitialData() {
		if (lambdaRoute == null) {
			return;
		}

		List<InvWdm> routeNodes = getRouteNodes();

		startNodeCombo.setItems(routeNodes);
		endNodeCombo.setItems(routeNodes);

		if (lambdaRoute.getStartNodeName() != null) {
			routeNodes.stream()
					.filter(n -> n.getName().equals(lambdaRoute.getStartNodeName()))
					.findFirst()
					.ifPresent(startNodeCombo::setValue);
		}

		if (lambdaRoute.getEndNodeName() != null) {
			routeNodes.stream()
					.filter(n -> n.getName().equals(lambdaRoute.getEndNodeName()))
					.findFirst()
					.ifPresent(endNodeCombo::setValue);
		}
	}

	private List<InvWdm> getRouteNodes() {
		List<InvWdm> nodes = new ArrayList<>();

		if (lambdaRoute.getStartNodeName() != null) {
			InvWdm startWdm = UcmdbServices.getInstance()
					.getInvWdmService()
					.findByNameAndVersionId(lambdaRoute.getStartNodeName(), versionId);
			if (startWdm != null) {
				nodes.add(startWdm);
			}
		}

		if (lambdaRoute.getEndNodeName() != null &&
				!lambdaRoute.getEndNodeName().equals(lambdaRoute.getStartNodeName())) {
			InvWdm endWdm = UcmdbServices.getInstance()
					.getInvWdmService()
					.findByNameAndVersionId(lambdaRoute.getEndNodeName(), versionId);
			if (endWdm != null) {
				nodes.add(endWdm);
			}
		}

		return nodes;
	}

	private void onStartNodeChanged(InvWdm node) {
		startInterfaceCombo.clear();
		if (node == null) {
			startInterfaceCombo.setItems();
			return;
		}

		List<InvNodeInterface> interfaces = UcmdbServices.getInstance()
				.getInvNodeInterfaceService()
				.findClientInterfacesByNodeIdAndVersionId(node.getId(), versionId);

		startInterfaceCombo.setItems(interfaces);
	}

	private void onEndNodeChanged(InvWdm node) {
		endInterfaceCombo.clear();
		if (node == null) {
			endInterfaceCombo.setItems();
			return;
		}

		List<InvNodeInterface> interfaces = UcmdbServices.getInstance()
				.getInvNodeInterfaceService()
				.findClientInterfacesByNodeIdAndVersionId(node.getId(), versionId);

		endInterfaceCombo.setItems(interfaces);
	}

	private void saveService() {
		if (!validateForm()) {
			return;
		}

		try {
			LambdaService service = new LambdaService();
			service.setId(UUID.randomUUID().toString());
			service.setName(serviceNameField.getValue().trim());
			service.setVersionId(versionId);
			service.setLambda(lambdaRoute.getName());
			service.setLambdaRouteIds(lambdaRoute.getId());

			InvWdm startNode = startNodeCombo.getValue();
			InvWdm endNode = endNodeCombo.getValue();
			InvNodeInterface startInterface = startInterfaceCombo.getValue();
			InvNodeInterface endInterface = endInterfaceCombo.getValue();

			service.setStartNodeId(startNode.getId());
			service.setEndNodeId(endNode.getId());
			service.setStartInterface(startInterface != null ? startInterface.getKey() : null);
			service.setEndInterface(endInterface != null ? endInterface.getKey() : null);

			UcmdbServices.getInstance().getLambdaServiceService().save(service);

			NotificationManager.showInformationNotification(
					getTranslation("ucmdb.view.service.created.successfully"));

			if (onSaveCallback != null) {
				onSaveCallback.run();
			}

			close();
		} catch (Exception e) {
			NotificationManager.showErrorNotification(
					getTranslation("ucmdb.view.error"),
					e.getMessage());
		}
	}

	private boolean validateForm() {
		if (serviceNameField.getValue() == null || serviceNameField.getValue().trim().isEmpty()) {
			NotificationManager.showWarningNotification(
					getTranslation("ucmdb.view.validation.error"),
					getTranslation("ucmdb.view.service.name.required"));
			return false;
		}

		if (startNodeCombo.getValue() == null) {
			NotificationManager.showWarningNotification(
					getTranslation("ucmdb.view.validation.error"),
					getTranslation("ucmdb.view.start.node.required"));
			return false;
		}

		if (endNodeCombo.getValue() == null) {
			NotificationManager.showWarningNotification(
					getTranslation("ucmdb.view.validation.error"),
					getTranslation("ucmdb.view.end.node.required"));
			return false;
		}

		return true;
	}

	private static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}
}
