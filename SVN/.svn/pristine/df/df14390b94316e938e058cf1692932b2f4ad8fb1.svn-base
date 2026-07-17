package com.nettom.ace.ucmdb.ui.form.networkserviceprovisioning;

import java.time.LocalDateTime;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.networkservice.enums.NetworkServiceTechnology;
import com.nettom.ace.ucmdb.domain.model.view.networkservice.InvNetworkServiceProvisionning;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.FieldFactory;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

public class NetworkServiceProvisioningEditComponent
		extends AbstractAceElementEditComponent<InvNetworkServiceProvisionning> {

	private static final long serialVersionUID = -6744905851926195022L;

	private static final String TECHNOLOGY = getTranslation("ucmdb.view.network.service.provisioning.technology");
	private static final String REQUEST_DETAILS = getTranslation("ucmdb.view.network.service.request-details");
	private static final String CONNECTION_DETAILS = getTranslation("ucmdb.view.network.service.connection-details");
	private static final String A_END = getTranslation("ucmdb.view.network.service.a-end");
	private static final String Z_END = getTranslation("ucmdb.view.network.service.z-end");
	private static final String SERVICE_DETAILS = getTranslation("ucmdb.view.network.service.service-details");

	private H4 requestDetails;
	private H4 serviceDetails;
	private ComboBox<NetworkServiceTechnology> networkServiceTechnology;
	private TextField idTextFiled;

	private RequestDetailsSection requestDetailsSection;

	private AEndConnectionSection aEndConnectionSection;
	private ZEndConnectionSection zEndConnectionSection;

	private ServiceDetailsSection serviceDetailsSection;

	private NetworkServiceTechnology serviceTechnology;

	public NetworkServiceProvisioningEditComponent(Long workOrderNumber, NetworkServiceTechnology technology) {
		super(UcmdbServiceProvider.getInstance().getInvNetworkServiceProvisionningService(),
				technology + "_" + workOrderNumber);
		this.serviceTechnology = technology;
	}

	private void handleTechnologySelection(NetworkServiceTechnology tech) {
		NetworkServiceTechnology selectedTech = (tech != null) ? tech : serviceTechnology;
		if (selectedTech == null) {
			System.err.println("Error: No valid technology found.");
			return;
		}

		elementPropertiesformLayout.removeAll();

		requestDetailsSection.getTechnology().setValue(selectedTech.toString());
		networkServiceTechnology.setVisible(false);

		buildRequestDetailsForm(selectedTech);
		buildConnectionDetailsSection(selectedTech);
		buildServiceDetailsForm(selectedTech);

		requestDetailsSection.applyTechnologyConfiguration(selectedTech);
	}

	private void buildConnectionDetailsSection(NetworkServiceTechnology technologyValue) {
		elementPropertiesformLayout.add(new H4(CONNECTION_DETAILS));

		aEndConnectionSection = new AEndConnectionSection(technologyValue, getSelectedVersionId(), editedElement,
				invElementBinder);
		elementPropertiesformLayout.add(aEndConnectionSection.build(A_END));

		zEndConnectionSection = new ZEndConnectionSection(technologyValue, getSelectedVersionId(), editedElement,
				invElementBinder);
		elementPropertiesformLayout.add(zEndConnectionSection.build(Z_END));
	}

	private Component buildServiceDetailsForm(NetworkServiceTechnology technologyValue) {
		if (technologyValue == null) {
			technologyValue = serviceTechnology;
		}
		serviceDetails = new H4(SERVICE_DETAILS);
		serviceDetails.getStyle().set("margin", "0");
		serviceDetails.getStyle().set("margin-bottom", "0");
		elementPropertiesformLayout.add(serviceDetails);

		Component accordion = serviceDetailsSection.buildLayout(technologyValue);
		elementPropertiesformLayout.add(accordion);

		return accordion;
	}

	private Component buildRequestDetailsForm(NetworkServiceTechnology technologyValue) {
		technologyValue = serviceTechnology;
		requestDetails = new H4(REQUEST_DETAILS);
		requestDetails.getStyle().set("margin", "0");
		requestDetails.getStyle().set("margin-bottom", "0");
		elementPropertiesformLayout.add(requestDetails);

		Component accordion = requestDetailsSection.buildLayout();
		elementPropertiesformLayout.add(accordion);

		return accordion;
	}

	private void setupNetworkServiceTechnologyCombo() {
		networkServiceTechnology.addValueChangeListener(event -> {
			if (event.getValue() != null) {
				handleTechnologySelection(event.getValue());
			} else {
				handleTechnologySelection(serviceTechnology);
			}
		});

		getBinder().forField(networkServiceTechnology).bind(InvNetworkServiceProvisionning::getTechnology,
				InvNetworkServiceProvisionning::setTechnology);
	}

	public ComboBox<NetworkServiceTechnology> getNetworkServiceTechnology() {
		return networkServiceTechnology;
	}

	public String getSelectedVersionId() {
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		return selectedVersion.getIdVersion();
	}

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	@Override
	protected Component getElementPropertiesLayout() {
		super.getElementPropertiesLayout();
		elementPropertiesformLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 1, LabelsPosition.TOP));

		networkServiceTechnology = FieldFactory.createComboBox(TECHNOLOGY);
		networkServiceTechnology.setItems(NetworkServiceTechnology.values());

		elementPropertiesformLayout.add(networkServiceTechnology);
		requestDetailsSection = new RequestDetailsSection(invElementBinder);
		idTextFiled = new TextField("id");
		idTextFiled.setVisible(false);

		getBinder().forField(idTextFiled).bind(serviceProvisionning -> {
			if (serviceProvisionning.getId() != null) {
				editedElement.getId();
			} else {
				requestDetailsSection.getRequestDate().setValue(LocalDateTime.now());
			}
			return serviceProvisionning.getId();
		}, (serviceProvisionning, value) -> {
			if (!"".equals(value.trim())) {
				serviceProvisionning.setId(value.trim());
			}
		});

		aEndConnectionSection = new AEndConnectionSection(serviceTechnology, getSelectedVersionId(), editedElement,
				invElementBinder);

		zEndConnectionSection = new ZEndConnectionSection(serviceTechnology, getSelectedVersionId(), editedElement,
				invElementBinder);

		serviceDetailsSection = new ServiceDetailsSection(invElementBinder, getSelectedVersionId(),
				idTextFiled != null ? idTextFiled.getValue() : null);

		setupNetworkServiceTechnologyCombo();
		return elementDetailsLayout;
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.NETWORK_SERVICE_PROVISIONING;
	}

	@Override
	protected void saveAction() throws UcmdbException, UcmdbWarning {
		if (invElementBinder.isValid()) {
			invElementBinder.writeBeanIfValid(editedElement);
			UcmdbServices.getInstance().getInvNetworkServiceProvisionningService()
					.saveInvNetworkServiceProvisionning(editedElement, getSelectedVersionId());
		}
	}

	@Override
	public boolean includeMap() {
		return false;
	}

	@Override
	protected InvNetworkServiceProvisionning loadElement(String elementObjectId) {
		String[] parts = elementObjectId.split("_");
		if (parts[0].equalsIgnoreCase("null") || parts[0].trim().isEmpty()) {
			getLogger().error(
					"Element object ID is null or empty. Creating a new InvNetworkServiceProvisionning instance.");
			return createNewProvisioningInstance();
		}

		if (parts.length < 2 || parts[1] == null || parts[1].equalsIgnoreCase("null")) {
			getLogger().error("Invalid element object ID format: " + elementObjectId
					+ ". Expected format: 'Technology_WorkOrderNumber'. Creating a new instance.");
		}

		Long woNum = null;
		try {
			woNum = Long.parseLong(parts[1]);
		} catch (NumberFormatException e) {
			getLogger().error("Failed to parse work order number from element object ID: " + elementObjectId
					+ ". Expected a numeric value. Creating a new instance.", e);
		}

		NetworkServiceTechnology technology = null;
		try {
			technology = NetworkServiceTechnology.valueOfString(parts[0]);
		} catch (IllegalArgumentException e) {
			getLogger().error("Failed to parse technology from element object ID: " + elementObjectId
					+ ". Invalid technology value. Creating a new instance.", e);
		}

		try {
			this.editedElement = UcmdbServiceProvider.getInstance().getInvNetworkServiceProvisionningService()
					.findByWorkOrderNbAndTechnology(woNum, technology);
			if (this.editedElement == null) {
				getLogger().warn("No element found for work order number: " + woNum + " and technology: " + technology
						+ ". Creating a new instance.");
			}
		} catch (Exception e) {
			getLogger().error(
					"Error loading element for work order number: " + woNum + " and technology: " + technology, e);
		}
		invElementBinder = new Binder<>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	private InvNetworkServiceProvisionning createNewProvisioningInstance() {
		this.editedElement = new InvNetworkServiceProvisionning();
		invElementBinder = new Binder<>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	public TextField getRefNo() {
		return requestDetailsSection.getRefNo();
	}

	@Override
	public Binder<InvNetworkServiceProvisionning> getBinder() {
		return invElementBinder;
	}
}