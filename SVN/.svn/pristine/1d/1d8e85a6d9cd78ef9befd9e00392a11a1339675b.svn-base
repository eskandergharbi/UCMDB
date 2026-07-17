package com.nettom.ace.ucmdb.ui.views.networkelement.lambda;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaService;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaRoute;
import com.nettom.ace.ucmdb.domain.model.view.network.InvWdm;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.ValidationResult;
import com.vaadin.flow.data.provider.Query;

public class AddServiceFromLambdaComponent extends AbstractAceElementEditComponent<LambdaService> {

	private static final long serialVersionUID = 1L;
	private static final ThreadLocal<String> NODE_NAME_HOLDER = new ThreadLocal<>();

	private String nodeName;
	private RouteChainResult currentChainResult;
	private List<InvWdm> chainNodes = new ArrayList<>();
	private int currentStep = ServiceStepIndicator.STEP_ROUTES;

	private VerticalLayout step1Layout;
	private VerticalLayout step2Layout;
	private ServiceStepIndicator stepIndicator;
	private RouteChainSelectionSection routeChainSection;
	private Button nextStepButton;

	private TextField serviceNameField;
	private ServiceEndpointSection startEndpoint;
	private ServiceEndpointSection endEndpoint;
	private ComboBox<LambdaService> droppedServiceCombo;



	public AddServiceFromLambdaComponent(String nodeName, String versionId, String serviceId) {
		super(getServiceWithNodeName(nodeName), serviceId, PossibleNodeType.WDM);
	}

	private static com.nettom.ace.ucmdb.domain.service.dwdm.lambda.LambdaServiceService getServiceWithNodeName(
			String nodeName) {
		NODE_NAME_HOLDER.set(nodeName);
		return UcmdbServices.getInstance().getLambdaServiceService();
	}

	@Override
	protected LambdaService loadElement(String elementObjectId) {
		nodeName = NODE_NAME_HOLDER.get();
		NODE_NAME_HOLDER.remove();

		if (elementObjectId != null) {
			editedElement = UcmdbServices.getInstance()
					.getLambdaServiceService()
					.loadById(elementObjectId);
		}

		if (editedElement == null) {
			editedElement = new LambdaService();
			editedElement.setId(UUID.randomUUID().toString());
			editedElement.setVersionId(getSelectedVersionId());
		}

		invElementBinder = new Binder<>(LambdaService.class);
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	@Override
	protected Component getElementPropertiesLayout() {
		super.getElementPropertiesLayout();

		VerticalLayout mainLayout = new VerticalLayout();
		mainLayout.setSizeFull();
		mainLayout.setPadding(true);
		mainLayout.setSpacing(true);
		mainLayout.addClassName("add-service-lambda-component");

		mainLayout.add(createHeader());
		mainLayout.add(createStepIndicator());
		mainLayout.add(createStep1Layout());
		mainLayout.add(createStep2Layout());

		step2Layout.setVisible(false);

		if (isEdit()) {
			populateFormWithExistingData();
		}

		elementDetailsLayout.add(mainLayout);
		return elementDetailsLayout;
	}

	private H3 createHeader() {
		String titleKey = isEdit()
				? "ucmdb.view.edit.lambda.service"
				: "ucmdb.view.add.service.from.existing.lambda";
		H3 header = new H3(getTranslation(titleKey));
		header.getStyle().set("margin-bottom", "0");
		return header;
	}

	private ServiceStepIndicator createStepIndicator() {
		stepIndicator = new ServiceStepIndicator();
		return stepIndicator;
	}

	private VerticalLayout createStep1Layout() {
		step1Layout = new VerticalLayout();
		step1Layout.setPadding(false);
		step1Layout.setSpacing(true);
		step1Layout.setWidthFull();

		routeChainSection = new RouteChainSelectionSection(getSelectedVersionId(), nodeName);
		routeChainSection.setOnChainComplete(this::onChainComplete);

		nextStepButton = new Button(getTranslation("ucmdb.view.next.step"), VaadinIcon.ARROW_RIGHT.create());
		nextStepButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		nextStepButton.setEnabled(false);
		nextStepButton.setIconAfterText(true);
		nextStepButton.addClickListener(e -> navigateToStep2());

		HorizontalLayout buttonLayout = new HorizontalLayout(nextStepButton);
		buttonLayout.setWidthFull();
		buttonLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.END);

		step1Layout.add(routeChainSection, buttonLayout);
		return step1Layout;
	}

	private VerticalLayout createStep2Layout() {
		step2Layout = new VerticalLayout();
		step2Layout.setPadding(false);
		step2Layout.setSpacing(true);
		step2Layout.setWidthFull();

		step2Layout.add(createServiceDetailsForm());
		step2Layout.add(createStep2Buttons());

		return step2Layout;
	}

	private VerticalLayout createServiceDetailsForm() {
		VerticalLayout form = new VerticalLayout();
		form.setPadding(false);
		form.setSpacing(true);

		serviceNameField = new TextField(getTranslation("ucmdb.view.service.name"));
		serviceNameField.setWidthFull();
		serviceNameField.setPlaceholder(getTranslation("ucmdb.view.service.name.placeholder"));

		invElementBinder.forField(serviceNameField)
				.asRequired(getTranslation("ucmdb.view.service.name.required"))
				.withValidator((value, context) -> {
					if (value == null || value.trim().isEmpty()) {
						return ValidationResult.error(getTranslation("ucmdb.view.service.name.required"));
					}
					return ValidationResult.ok();
				})
				.bind(LambdaService::getName, LambdaService::setName);

		Div serviceNameWrapper = new Div(serviceNameField);
		serviceNameWrapper.setWidthFull();
		serviceNameWrapper.getStyle().set("max-width", "400px");

		startEndpoint = new ServiceEndpointSection(
				getSelectedVersionId(),
				getTranslation("ucmdb.view.start.endpoint"),
				VaadinIcon.SIGN_IN,
				true);
		startEndpoint.bindToForm(invElementBinder);

		endEndpoint = new ServiceEndpointSection(
				getSelectedVersionId(),
				getTranslation("ucmdb.view.end.endpoint"),
				VaadinIcon.SIGN_OUT,
				false);
		endEndpoint.bindToForm(invElementBinder);

		droppedServiceCombo = new ComboBox<>(getTranslation("ucmdb.view.dropped.service"));
		droppedServiceCombo.setWidthFull();
		droppedServiceCombo.setItemLabelGenerator(LambdaService::getName);
		droppedServiceCombo.setClearButtonVisible(true);
		droppedServiceCombo.setPlaceholder(getTranslation("ucmdb.view.dropped.service.placeholder"));

		invElementBinder.forField(droppedServiceCombo)
				.bind(
						service -> findDroppedService(service.getDroppedService()),
						(service, dropped) -> service.setDroppedService(dropped != null ? dropped.getId() : null));

		Div droppedWrapper = new Div(droppedServiceCombo);
		droppedWrapper.setWidthFull();
		droppedWrapper.getStyle().set("max-width", "400px");
		droppedWrapper.getStyle().set("margin-top", "var(--lumo-space-m)");

		form.add(serviceNameWrapper, startEndpoint, endEndpoint, droppedWrapper);
		return form;
	}

	private LambdaService findDroppedService(String droppedId) {
		if (droppedId == null) {
			return null;
		}
		return droppedServiceCombo.getDataProvider()
				.fetch(new Query<>())
				.filter(s -> s.getId().equals(droppedId))
				.findFirst()
				.orElse(null);
	}

	private HorizontalLayout createStep2Buttons() {
		Button previousButton = new Button(getTranslation("ucmdb.view.previous.step"), VaadinIcon.ARROW_LEFT.create());
		previousButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
		previousButton.addClickListener(e -> navigateToStep1());

		Button clearButton = new Button(getTranslation("ucmdb.view.clear"), VaadinIcon.ERASER.create());
		clearButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
		clearButton.addClickListener(e -> clearStep2Form());

		HorizontalLayout leftButtons = new HorizontalLayout(previousButton);
		HorizontalLayout rightButtons = new HorizontalLayout(clearButton);
		rightButtons.setSpacing(true);

		HorizontalLayout buttonLayout = new HorizontalLayout(leftButtons, rightButtons);
		buttonLayout.setWidthFull();
		buttonLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.BETWEEN);
		buttonLayout.getStyle().set("margin-top", "var(--lumo-space-l)");

		return buttonLayout;
	}

	private void onChainComplete(RouteChainResult result) {
		currentChainResult = result;
		nextStepButton.setEnabled(result != null && !result.isEmpty());
	}

	private void navigateToStep2() {
		if (currentChainResult == null || currentChainResult.isEmpty()) {
			NotificationManager.showWarningNotification(
					getTranslation("ucmdb.view.validation.error"),
					getTranslation("ucmdb.view.route.chain.required"));
			return;
		}

		currentStep = ServiceStepIndicator.STEP_DETAILS;
		step1Layout.setVisible(false);
		step2Layout.setVisible(true);
		stepIndicator.setCurrentStep(ServiceStepIndicator.STEP_DETAILS);
		updateSaveButtonVisibility();

		loadChainNodesAndPopulateForm();
	}

	private void navigateToStep1() {
		currentStep = ServiceStepIndicator.STEP_ROUTES;
		step1Layout.setVisible(true);
		step2Layout.setVisible(false);
		stepIndicator.setCurrentStep(ServiceStepIndicator.STEP_ROUTES);
		updateSaveButtonVisibility();
	}

	private void updateSaveButtonVisibility() {
		if (saveButton != null) {
			saveButton.setVisible(currentStep == ServiceStepIndicator.STEP_DETAILS);
		}
	}

	private void loadChainNodesAndPopulateForm() {
		chainNodes = loadNodesFromRouteChain(currentChainResult.getRoutes());

		startEndpoint.setAvailableNodes(chainNodes);
		endEndpoint.setAvailableNodes(chainNodes);

		preselectChainEndpoints();
		loadDroppedServices();
	}

	private List<InvWdm> loadNodesFromRouteChain(List<InvLambdaRoute> routes) {
		return routes.stream()
				.flatMap(route -> UcmdbServices.getInstance()
						.getInvWdmService()
						.findByLambdaRouteAndVersionId(route.getId(), getSelectedVersionId())
						.stream())
				.distinct()
				.collect(Collectors.toList());
	}

	private void preselectChainEndpoints() {
		findNodeByName(currentChainResult.getStartNodeName())
				.ifPresent(startEndpoint::selectNode);

		findNodeByName(currentChainResult.getEndNodeName())
				.ifPresent(endEndpoint::selectNode);
	}

	private Optional<InvWdm> findNodeByName(String name) {
		return chainNodes.stream()
				.filter(n -> n.getName().equals(name))
				.findFirst();
	}

	private Optional<InvWdm> findNodeById(String id) {
		return chainNodes.stream()
				.filter(n -> n.getId().equals(id))
				.findFirst();
	}

	private void loadDroppedServices() {
		List<LambdaService> services = UcmdbServices.getInstance()
				.getLambdaServiceService()
				.findByVersionId(getSelectedVersionId());

		if (isEdit() && editedElement != null) {
			services = services.stream()
					.filter(s -> !s.getId().equals(editedElement.getId()))
					.collect(Collectors.toList());
		}

		droppedServiceCombo.setItems(services);
	}

	private void clearStep2Form() {
		serviceNameField.clear();
		startEndpoint.clearSelection();
		endEndpoint.clearSelection();
		droppedServiceCombo.clear();
		preselectChainEndpoints();
	}

	private void populateFormWithExistingData() {
		if (editedElement == null) {
			return;
		}

		String lambdaRouteIds = editedElement.getLambdaRouteIds();
		if (lambdaRouteIds == null || lambdaRouteIds.isEmpty()) {
			return;
		}

		routeChainSection.setRoutesFromIds(lambdaRouteIds);
		currentChainResult = routeChainSection.getChainResult();
		nextStepButton.setEnabled(true);

		navigateToStep2();

		invElementBinder.readBean(editedElement);
		populateEndpointsFromExisting();
	}

	private void populateEndpointsFromExisting() {
		findNodeById(editedElement.getStartNodeId())
				.ifPresent(node -> {
					startEndpoint.selectNode(node);
					startEndpoint.populateFromService(editedElement);
				});

		findNodeById(editedElement.getEndNodeId())
				.ifPresent(node -> {
					endEndpoint.selectNode(node);
					endEndpoint.populateFromService(editedElement);
				});
	}

	@Override
	protected void saveAction() throws UcmdbException {
		if (currentChainResult == null || currentChainResult.isEmpty()) {
			throw new UcmdbException(getTranslation("ucmdb.view.route.chain.required"));
		}

		if (!invElementBinder.validate().isOk()) {
			return;
		}

		invElementBinder.writeBeanIfValid(editedElement);

		InvWdm startNode = startEndpoint.getSelectedNode();
		InvWdm endNode = endEndpoint.getSelectedNode();

		if (startNode == null || endNode == null) {
			throw new UcmdbException(getTranslation("ucmdb.view.endpoints.required"));
		}

		List<String> lambdaRouteIds = currentChainResult.getRoutes().stream()
				.map(InvLambdaRoute::getId)
				.collect(Collectors.toList());

		String startClientInterface = getInterfaceKey(startEndpoint.getClientInterface());
		String startLineInterface = getInterfaceKey(startEndpoint.getLineInterface());
		String endClientInterface = getInterfaceKey(endEndpoint.getClientInterface());
		String endLineInterface = getInterfaceKey(endEndpoint.getLineInterface());

		LambdaService droppedService = droppedServiceCombo.getValue();
		String droppedServiceId = droppedService != null ? droppedService.getId() : null;

		editedElement = UcmdbServices.getInstance().getLambdaServiceService().saveServiceFromExistingLambda(
				isEdit() ? editedElement.getId() : null,
				serviceNameField.getValue(),
				lambdaRouteIds,
				startNode.getId(),
				endNode.getId(),
				startClientInterface,
				startLineInterface,
				endClientInterface,
				endLineInterface,
				droppedServiceId,
				getSelectedVersionId());

		String messageKey = isEdit()
				? "ucmdb.view.service.updated.successfully"
				: "ucmdb.view.service.created.successfully";
		NotificationManager.showInformationNotification(getTranslation(messageKey));

		if (!isEdit()) {
			clearAllForm();
		}
	}

	private String getInterfaceKey(com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface iface) {
		return iface != null ? iface.getKey() : null;
	}

	private void clearAllForm() {
		routeChainSection.clear();
		currentChainResult = null;
		nextStepButton.setEnabled(false);
		clearStep2Form();
		navigateToStep1();

		editedElement = new LambdaService();
		editedElement.setId(UUID.randomUUID().toString());
		editedElement.setVersionId(getSelectedVersionId());
		invElementBinder.setBean(editedElement);
	}

	@Override
	protected PointElementType getPointElementType() {
		return null;
	}

	@Override
	public boolean includeMap() {
		return false;
	}

	@Override
	public boolean includeSave() {
		return true;
	}

	@Override
	protected void onAttach(com.vaadin.flow.component.AttachEvent attachEvent) {
		super.onAttach(attachEvent);
		updateSaveButtonVisibility();
	}
}
