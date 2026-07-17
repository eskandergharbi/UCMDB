package com.nettom.ace.ucmdb.ui.form;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.customer.InvCustomer;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.InvServiceAccount;
import com.nettom.ace.ucmdb.domain.model.slaconfiguration.InvSlaConfiguration;
import com.nettom.ace.ucmdb.domain.model.view.network.InvConfiguredRing;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.data.provider.ListDataProvider;
import com.vaadin.flow.data.provider.Query;
public class NeAssociationForm extends AbstractAceElementEditComponent<InvNode>{

	private final Binder<NeAssociationDto> binder = new Binder<>(NeAssociationDto.class);
	protected static final String BANDWIDTH = getTranslation("ucmdb.form.ne-association.bandwidth");
	protected static final String CUSTOMER = getTranslation("ucmdb.form.ne-association.customer");
	protected static final String RING_NAME = getTranslation("ucmdb.form.ne-association.ring-name");
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	protected static final String SERVICE_ACCOUNT = getTranslation("ucmdb.form.ne-association.service-account");
	protected static final String SLA_CONFIGURATION = getTranslation("ucmdb.form.ne-association.sla-configuration");
	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}
	private TextField bandwidthField;
	private ComboBox<InvConfiguredRing> configuredRingField;
	private ComboBox<InvCustomer> customerField;
	private ComboBox<InvServiceAccount> serviceAccountField;
	private ComboBox<InvSlaConfiguration> slaConfigurationField;

	public NeAssociationForm(String elementObjectId,PossibleNodeType possibleNodeType) {
		super(null, elementObjectId, possibleNodeType);
		bandwidthField = new TextField(BANDWIDTH);
		bandwidthField.setReadOnly(true);
		customerField = new ComboBox<>(CUSTOMER);
		customerField.setWidthFull();
		customerField.setItemLabelGenerator(new ItemLabelGenerator<InvCustomer>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvCustomer item) {
				return item != null && item.getCustomerName() != null ? item.getCustomerName() : "";
			}
		});
		DataProvider<InvCustomer, String> customerDataProvider = getCustomers();
		customerField.setDataProvider(customerDataProvider);

		if(editedElement!=null)
		customerField.setValue(UcmdbServices.getInstance().getInvCustomerService().findCustomerByNeIdAndNeTypeAndVersionId(editedElement.getId(), editedElement.getNodeType(), getSelectedVersionId()));

		if (customerField != null) {

			customerField.addValueChangeListener(event -> {
				if (event.getValue() != null) {
					serviceAccountField.setDataProvider(getServiceAccounts(event.getValue().getCustomerId(), true));
				} else {
					serviceAccountField.setDataProvider(getServiceAccounts("", true));
				}
			});
		} else {
			throw new NullPointerException("customerField cannot be null");
		}

		serviceAccountField = new ComboBox<>(SERVICE_ACCOUNT);
		serviceAccountField.setWidthFull();
		serviceAccountField.setItemLabelGenerator(new ItemLabelGenerator<InvServiceAccount>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvServiceAccount item) {
				return item != null && item.getAccountNumber() != null ? item.getAccountNumber() : "";
			}
		});
		if(customerField.getValue()==null)
			serviceAccountField.setDataProvider(getServiceAccounts("", false));
		else
			serviceAccountField.setDataProvider(getServiceAccounts(this.customerField.getValue().getId(), true));
		
//		if(editedElement!=null)
//		serviceAccountField.setValue(UcmdbServices.getInstance().getInvServiceAccountService().findServiceAccountByNeIdAndNeTypeAndVersionId(editedElement.getId(), editedElement.getNodeType(), getSelectedVersionId()));

		if (serviceAccountField != null) {
			serviceAccountField.addValueChangeListener(event -> {
				if (event.getValue() != null && event.getValue().getBandwidth() != null) {
					bandwidthField.setValue(event.getValue().getBandwidth().toString());
				} else {
					bandwidthField.setValue("");
				}

			});
		} else {
			throw new NullPointerException("serviceAccountField cannot be null");
		}

		configuredRingField = new ComboBox<InvConfiguredRing>(RING_NAME);
		configuredRingField.setWidthFull();

		configuredRingField.setItemLabelGenerator(new ItemLabelGenerator<InvConfiguredRing>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvConfiguredRing item) {
				return item != null && item.getRingName() != null ? item.getRingName() : "";
			}
		});
		configuredRingField.setDataProvider(getConfiguredRing());
		if(getEditedElement()!=null)
		configuredRingField.setValue(UcmdbServices.getInstance().getInvConfiguredRingService().findConfiguredRingByNeIdAndNeTypeAndVersionId(editedElement.getId(),editedElement.getNodeType(), getSelectedVersionId()));

		if (configuredRingField == null) {
			throw new NullPointerException("configured RingField cannot be null");
		}

		slaConfigurationField = new ComboBox<>(SLA_CONFIGURATION);
		slaConfigurationField.setWidthFull();
		slaConfigurationField.setItemLabelGenerator(new ItemLabelGenerator<InvSlaConfiguration>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvSlaConfiguration item) {
				return item != null && item.getName() != null ? item.getName() : "";
			}
		});

		DataProvider<InvSlaConfiguration, String> dataSlaConfiguration = getSlaConfigurations();
		java.util.List<InvSlaConfiguration> uniqueSlaConfigurations = StreamSupport
				.stream(dataSlaConfiguration.fetch(new Query<>()).spliterator(), false)
				.collect(
						Collectors.toMap(InvSlaConfiguration::getName, sla -> sla, (existing, replacement) -> existing))
				.values().stream().collect(Collectors.toList());
		slaConfigurationField.setDataProvider(new ListDataProvider<>(uniqueSlaConfigurations));
		if(getEditedElement()!=null)
		slaConfigurationField.setValue(UcmdbServices.getInstance().getSlaConfigurationService().findSlaConfigurationByNeIdAndNeTypeAndVersionId(editedElement.getId(), editedElement.getNodeType(), getSelectedVersionId()));
		if (slaConfigurationField == null) {
			throw new NullPointerException("slaConfigurationField cannot be null");
		}


		elementPropertiesformLayout.add(customerField,serviceAccountField,bandwidthField,configuredRingField,slaConfigurationField);
		storeOriginalValues(elementPropertiesformLayout.getChildren());
	}
    
	
	protected DataProvider<InvConfiguredRing, String> getConfiguredRing() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvConfiguredRing(getSelectedVersionId());
	}

	protected DataProvider<InvCustomer, String> getCustomers() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvCustomer();
	}

	@Override
	protected PointElementType getPointElementType() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getSelectedVersionId() {
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		return selectedVersion.getIdVersion();
	}

	protected DataProvider<InvServiceAccount, String> getServiceAccounts(String customerId,
			boolean applyCustomerIdFilter) {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvServiceAccount(customerId,applyCustomerIdFilter);
	}

	protected DataProvider<InvSlaConfiguration, String> getSlaConfigurations() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvSlaConfiguration();
	}

	@Override
	public boolean includeMap() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	protected InvNode loadElement(String elementObjectId) {
		if (elementObjectId != null) {
			editedElement =(InvNode) UcmdbServices.getInstance().getVersionService().loadNepObject(nodeType,elementObjectId, getSelectedVersionId());
		}
		invElementBinder = new Binder<>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}
	@Override
	protected void saveAction() throws UcmdbException {
	    if (getEditedElement() == null) {
	        throw new UcmdbException("No node loaded for saving");
	    }

	    InvNode editedNode = getEditedElement();

	    NeAssociationDto dto = new NeAssociationDto();
	    dto.setNodeId(editedNode.getId());
	    dto.setVersionId(getSelectedVersionId());
	    dto.setNodeType(
	        editedNode.getNodeType() != null
	            ? editedNode.getNodeType().name()
	            : null
	    );

	    // Directly retrieve values from ComboBox fields
	    dto.setCustomer(customerField.getValue());

	    InvServiceAccount selected = serviceAccountField.getValue();
	    List<InvServiceAccount> accounts;
	    if (selected != null) {
	        accounts = new ArrayList<>();
	        accounts.add(selected);
	    } else {
	        accounts = new ArrayList<>();
	    }
	    dto.setServiceAccounts(accounts);

	    dto.setConfiguredRing(configuredRingField.getValue());
	    dto.setSlaConfiguration(slaConfigurationField.getValue());

	    if (dto.getCustomer() == null) {
	        customerField.focus();
	        throw new UcmdbException("Customer is mandatory");
	    }

	    try {
	        UcmdbServices.getInstance()
	                     .getNeAssociationService()
	                     .saveOrUpdateNeAssociations(dto);

	        forcePageLeaving = true;
	    } catch (UcmdbException e) {
	        throw e;
	    } catch (Exception e) {
	        throw new UcmdbException(
	            "Failed to save associations: " + e.getMessage(),
	            e
	        );
	    }
	}
}