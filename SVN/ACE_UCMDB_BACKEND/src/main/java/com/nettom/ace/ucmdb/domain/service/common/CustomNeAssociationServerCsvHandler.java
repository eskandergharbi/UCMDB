package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.common.configuredring.ConfiguredRingNeRelation;
import com.nettom.ace.ucmdb.domain.model.common.customer.Customer;
import com.nettom.ace.ucmdb.domain.model.common.customer.CustomerNERelation;
import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.QServiceAccountNeRelation;
import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.ServiceAccount;
import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.ServiceAccountNeRelation;
import com.nettom.ace.ucmdb.domain.model.common.sla.SlaCategory;
import com.nettom.ace.ucmdb.domain.model.common.sla.SlaConfiguration;
import com.nettom.ace.ucmdb.domain.model.common.sla.SlaNERelation;
import com.nettom.ace.ucmdb.domain.model.common.sla.enums.SlaConfigObjectType;
import com.nettom.ace.ucmdb.domain.model.network.ConfiguredRing;
import com.nettom.ace.ucmdb.domain.model.network.QConfiguredRing;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.service.ConfiguredRingNeRelationService;
import com.nettom.ace.ucmdb.domain.service.CustomerNERelationService;
import com.nettom.ace.ucmdb.domain.service.CustomerService;
import com.nettom.ace.ucmdb.domain.service.ServiceAccountNeRelationService;
import com.nettom.ace.ucmdb.domain.service.ServiceAccountService;
import com.nettom.ace.ucmdb.domain.service.SlaNERelationService;
import com.nettom.ace.ucmdb.domain.service.common.sla.SlaConfigurationService;
import com.nettom.ace.ucmdb.domain.service.network.ConfiguredRingService;

public class CustomNeAssociationServerCsvHandler extends ServerCsvHandler {

	private SlaConfigurationService slaConfigurationService;
	private CustomerService customerService;
	private ServiceAccountService serviceAccountService;
	private ConfiguredRingService configuredRingService;
	private ServiceAccountNeRelationService serviceAccountNeRelationService;
	private CustomerNERelationService customerNERelationService;
	private SlaNERelationService slaNERelationService;
	private ConfiguredRingNeRelationService configuredRingNeRelationService;

	private Set<String> relationsUpperKeys = new HashSet<>();
	private Map<PossibleNodeType, Set<String>> objectIdsByNodeType = new HashMap<>();
	private Map<PossibleNodeType, Map<String, List<ServiceAccountNeRelation>>> serviceAccountNeRelationToImport;
	private Map<PossibleNodeType, Map<String, CustomerNERelation>> customerRelationsToImport;
	private Map<PossibleNodeType, Map<String, SlaNERelation>> slaRelationsToImport;
	private Map<PossibleNodeType, Map<String, ConfiguredRingNeRelation>> configuredRingRelationsToImport;

	public CustomNeAssociationServerCsvHandler(Attribute[] attributes, String versionId,
			CustomerService customerService, ConfiguredRingNeRelationService configuredRingNeRelationService,
			ServiceAccountService serviceAccountService, CustomerNERelationService customerNERelationService,
			ServiceAccountNeRelationService serviceAccountNeRelationService, SlaNERelationService slaNERelationService,
			ConfiguredRingService configuredRingService, SlaConfigurationService slaConfigurationService) {
		super(attributes, versionId);

		serviceAccountNeRelationToImport = new HashMap<PossibleNodeType, Map<String, List<ServiceAccountNeRelation>>>();
		customerRelationsToImport = new HashMap<PossibleNodeType, Map<String, CustomerNERelation>>();
		slaRelationsToImport = new HashMap<PossibleNodeType, Map<String, SlaNERelation>>();
		configuredRingRelationsToImport = new HashMap<PossibleNodeType, Map<String, ConfiguredRingNeRelation>>();

		this.customerService = customerService;
		this.configuredRingNeRelationService = configuredRingNeRelationService;
		this.serviceAccountService = serviceAccountService;
		this.customerNERelationService = customerNERelationService;
		this.serviceAccountNeRelationService = serviceAccountNeRelationService;
		this.slaNERelationService = slaNERelationService;
		this.configuredRingService = configuredRingService;
		this.slaConfigurationService = slaConfigurationService;
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {
		super.line(_cols, _lineNumber);
		if (valueTab != null) {
			String neType = NptUtils.trimAll(valueTab[0]);
			String neId = NptUtils.trimAll(valueTab[1]);
			String customerId = NptUtils.trimAll(valueTab[2]);
			String category = NptUtils.trimAll(valueTab[3]);
			String serviceAccountId = NptUtils.trimAll(valueTab[4]);
			String configuredRing = NptUtils.trimAll(valueTab[5]);
			try {
				validateCustomNeRelation(neType, neId, customerId, serviceAccountId, configuredRing);
			} catch (UcmdbException e) {
				addError(
						e.getMessage() + ". For NE Relation of Node: " + neId
								+ " associated to Service account Number: " + serviceAccountId + ".",
						NeTypes.CUSTOM_NE_ASSOCIATION, Category.INVALID_FORMAT);
				return;
			}

			PossibleNodeType type = PossibleNodeType.valueOfType(neType);
			String key = neType.toUpperCase() + "_" + neId.toUpperCase();

			if (customerId != null && !customerId.isEmpty()) {
				if (!customerRelationsToImport.containsKey(type))
					customerRelationsToImport.put(type, new HashMap<String, CustomerNERelation>());
				customerRelationsToImport.get(type).put(neId.toUpperCase(),
						new CustomerNERelation(neId, type, versionId, customerId));
			}
			if (category != null && !category.isEmpty()) {
				SlaCategory slaCategory = SlaCategory.valueOfString(category);
				if (slaCategory != null) {
					if (!slaRelationsToImport.containsKey(type))
						slaRelationsToImport.put(type, new HashMap<String, SlaNERelation>());
					slaRelationsToImport.get(type).put(neId.toUpperCase(),
							new SlaNERelation(neId.toUpperCase(), type, versionId, category));

				} else
					addError(
							"ucmdb.exception.missing.invalid.value.neRelation.ofNode.associatedToService.account.number",
							Category.INVALID_FORMAT, _lineNumber, "SLA Category", category, neId, serviceAccountId);
			}

			if (serviceAccountId != null && !serviceAccountId.isEmpty()) {
				if (!serviceAccountNeRelationToImport.containsKey(type))
					serviceAccountNeRelationToImport.put(type, new HashMap<String, List<ServiceAccountNeRelation>>());

				if (!serviceAccountNeRelationToImport.get(type).containsKey(neId.toUpperCase()))
					serviceAccountNeRelationToImport.get(type).put(neId.toUpperCase(),
							new ArrayList<ServiceAccountNeRelation>());

				serviceAccountNeRelationToImport.get(type).get(neId.toUpperCase())
						.add(new ServiceAccountNeRelation(neId, type, versionId, serviceAccountId));
			}

			if (configuredRing != null && !configuredRing.isEmpty()) {
				if (!configuredRingRelationsToImport.containsKey(type))
					configuredRingRelationsToImport.put(type, new HashMap<String, ConfiguredRingNeRelation>());
				configuredRingRelationsToImport.get(type).put(neId.toUpperCase(),
						new ConfiguredRingNeRelation(neId, type, versionId, configuredRing));
			}

			if (!objectIdsByNodeType.containsKey(type))
				objectIdsByNodeType.put(type, new HashSet<>());

			objectIdsByNodeType.get(type).add(neId);

			relationsUpperKeys.add(key);
		}
	}

	@Override
	public void endDocument() {
		if (!customerRelationsToImport.isEmpty() || !slaRelationsToImport.isEmpty()
				|| !serviceAccountNeRelationToImport.isEmpty() || !configuredRingRelationsToImport.isEmpty())
			try {
				Map<PossibleNodeType, Map<String, InvNode>> nodesByTypeByUpperObjectId = new HashMap<PossibleNodeType, Map<String, InvNode>>();
				List<ServiceAccountNeRelation> serviceAccountValidRelation = new ArrayList<>();
				List<CustomerNERelation> customerValidRelation = new ArrayList<>();
				List<SlaNERelation> slaNERelationValidRelation = new ArrayList<>();
				List<ConfiguredRingNeRelation> configuredRingValidRelation = new ArrayList<>();
				Map<SlaCategory, SlaConfiguration> existingSlaConfigurationsByCategory = SlaConfiguration
						.getSlaConfigurationByCategory(getActiveSlaConfigurationsByType(SlaConfigObjectType.NE));
				Map<String, ServiceAccount> existingServiceAccountByAccountNumber = ServiceAccount
						.getServiceAccountsByUpperAccountNumber(serviceAccountService.findAnyMatching());
				List<Customer> existingCustomersList = customerService.findAnyMatching();
				Map<String, Customer> customersById = Customer.getCustomersById(existingCustomersList);
				Set<String> relatedNeIDsByserviceAccount = ServiceAccountNeRelation
						.getAssociatedNeIds(serviceAccountNeRelationService.findAnyMatching(
								QServiceAccountNeRelation.serviceAccountNeRelation.versionId.eq(versionId)));
				List<ConfiguredRing> existingConfiguredRingList = new ArrayList<>(
						configuredRingService.findAnyMatching(QConfiguredRing.configuredRing.versionId.eq(versionId)));
				Map<String, ConfiguredRing> existingConfiguredRingListByName = ConfiguredRing
						.getConfiguredRingByUpperName(existingConfiguredRingList);
				Map<String, ConfiguredRing> existingConfiguredRingListByObjectId = ConfiguredRing
						.getConfiguredRingByUpperObjectID(existingConfiguredRingList);
				List<SlaConfiguration> slaConfiguration = getActiveSlaConfigurationsByType(SlaConfigObjectType.NE);
				Map<String, SlaConfiguration> slaConfigurationById = slaConfiguration.stream()
						.collect(Collectors.toMap(SlaConfiguration::getId, e -> e));

				InvNode nodeBean;

				for (PossibleNodeType neType : objectIdsByNodeType.keySet()) {
					if (!nodesByTypeByUpperObjectId.containsKey(neType))
						nodesByTypeByUpperObjectId.put(neType, new HashMap<>());

					for (String neObjectId : objectIdsByNodeType.get(neType)) {
						nodeBean = null;

						if (!nodesByTypeByUpperObjectId.get(neType).containsKey(neObjectId.toUpperCase())) {
							nodeBean = versionService.findByObjectIdAndNodeTypeAndVersionId(neObjectId, neType,
									versionId);

							if (nodeBean != null)
								nodesByTypeByUpperObjectId.get(neType).put(neObjectId.toUpperCase(), nodeBean);
						} else
							nodeBean = nodesByTypeByUpperObjectId.get(neType).get(neObjectId.toUpperCase());

						if (nodeBean == null) {
							addError("ucmdb.exception.missing.invalid.neType.objectId", Category.UNDEFINED_TYPE,
									neType.toString(), neObjectId);
							continue;
						}
					}
				}

				nodeBean = null;
				boolean addCustomer = true;
				Set<String> nodeCustomer = new HashSet<String>();

				for (PossibleNodeType neType : nodesByTypeByUpperObjectId.keySet())
					for (String neObjectI1d : nodesByTypeByUpperObjectId.get(neType).keySet()) {
						InvNode node = nodesByTypeByUpperObjectId.get(neType).get(neObjectI1d);
						ServiceAccountNeRelation serviceAccountNeRelation = null;
						addCustomer = true;

						if (serviceAccountNeRelationToImport.containsKey(neType))
							if (serviceAccountNeRelationToImport.get(neType).containsKey(neObjectI1d.toUpperCase()))
								for (ServiceAccountNeRelation neRelation : serviceAccountNeRelationToImport.get(neType)
										.get(neObjectI1d.toUpperCase())) {
									ServiceAccount serviceAccount = null;

									if (neRelation.getServiceAccount() != null) {
										serviceAccount = serviceAccountService.findByAccountNumber(neRelation.getServiceAccount());
										String serviceAccountNumber = serviceAccount.getAccountNumber();
										serviceAccountNeRelation = processServiceAccountNeRelation(neRelation, node,
												existingServiceAccountByAccountNumber);
										if (serviceAccountNeRelation != null) {
											serviceAccountValidRelation.add(serviceAccountNeRelation);
											String neCustomerID = serviceAccountNeRelation.getNeId()
													+ existingServiceAccountByAccountNumber.get(serviceAccountNumber)
															.getCustomerId();
											if (neCustomerID != null && !nodeCustomer.contains(neCustomerID)) {
												customerValidRelation
														.add(new CustomerNERelation(serviceAccountNeRelation.getNeId(),
																serviceAccountNeRelation.getNeType(),
																serviceAccountNeRelation.getVersionId(),
																customersById.get(existingServiceAccountByAccountNumber
																		.get(serviceAccountNumber).getCustomerId())
																		.getId()));
												nodeCustomer.add(neCustomerID);
											}

											addCustomer = false;
										}
									}
								}

						CustomerNERelation customerNERelation = null;

						if (addCustomer && customerRelationsToImport.containsKey(neType)) {
							if (customerRelationsToImport.get(neType).containsKey(neObjectI1d.toUpperCase())) {
								customerNERelation = processCustomerNeRelation(
										customerRelationsToImport.get(neType).get(neObjectI1d.toUpperCase()), node,
										existingCustomersList);
								if (customerNERelation != null) {
									if (relatedNeIDsByserviceAccount.contains(node.getId()))
										addError("ucmdb.exception.neRelation.customer.exists", Category.INVALID_FORMAT,
												neType.toString(), node.getName(), node.getName());
									else
										customerValidRelation.add(customerNERelation);
								}
							}
						}

						SlaNERelation slaNERelation = null;
						if (slaRelationsToImport.containsKey(neType)
								&& slaRelationsToImport.get(neType).containsKey(neObjectI1d.toUpperCase())) {
							slaNERelation = processSlaRelationRelation(
									slaRelationsToImport.get(neType).get(neObjectI1d.toUpperCase()), node,
									existingSlaConfigurationsByCategory);
							if (slaNERelation != null)
								slaNERelationValidRelation.add(slaNERelation);

						} else {
							SlaConfiguration defaultSlaConfiguration = null;
							ServiceAccount sa = null;

							if (serviceAccountNeRelation.getServiceAccount() != null) {
								sa = serviceAccountService.loadById(serviceAccountNeRelation.getServiceAccount());

								if (serviceAccountNeRelation != null
										&& serviceAccountNeRelation.getServiceAccount() != null
										&& sa.getSlaConfigurationId() != null)
									defaultSlaConfiguration = slaConfigurationById.get(sa.getSlaConfigurationId());

								if (defaultSlaConfiguration != null) {
									slaNERelation = processSlaRelationRelation(
											new SlaNERelation(neObjectI1d.toUpperCase(), neType, versionId,
													defaultSlaConfiguration.getId()),
											node, existingSlaConfigurationsByCategory);

									if (slaNERelation != null)
										slaNERelationValidRelation.add(slaNERelation);
								}
							}
						}

						ConfiguredRingNeRelation configuredRingNeRelation = null;

						if (configuredRingRelationsToImport.containsKey(neType))
							if (configuredRingRelationsToImport.get(neType).containsKey(neObjectI1d.toUpperCase())) {
								configuredRingNeRelation = processConfiguredRingNeRelation(
										configuredRingRelationsToImport.get(neType).get(neObjectI1d.toUpperCase()),
										node, existingConfiguredRingListByName, existingConfiguredRingListByObjectId);
								if (configuredRingNeRelation != null)
									configuredRingValidRelation.add(configuredRingNeRelation);
							}

						relatedNeIDsByserviceAccount.add(node.getId());
					}

				if (customerValidRelation.size() > 0)
					customerNERelationService.saveCustomerNeRelations(versionId, customerValidRelation.get(0));

				if (slaNERelationValidRelation.size() > 0)
					slaNERelationService.saveSlaNeRelations(versionId, slaNERelationValidRelation.get(0));

				if (serviceAccountValidRelation.size() > 0)
					serviceAccountNeRelationService.saveServiceAccounts(versionId, serviceAccountValidRelation.get(0));

				if (configuredRingValidRelation.size() > 0)
					configuredRingNeRelationService.saveConfiguredRingNeRelations(versionId,
							configuredRingValidRelation.get(0));
			} catch (UcmdbException e) {
				getLogger().error(e.toString());
				addError(e.getMessage(), NeTypes.CUSTOMER_NE_RELATION, e.getCat());
				throw new RuntimeException(new UcmdbWarning(e.getMessage()));
			} catch (Exception e1) {
				e1.printStackTrace();
			}

		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

	private ServiceAccountNeRelation processServiceAccountNeRelation(ServiceAccountNeRelation relation,
			InvNode instance, Map<String, ServiceAccount> serviceAccountByAccountNumber) throws Exception {
		ServiceAccount sa = null;

		if (relation.getServiceAccount() != null) {
			sa = serviceAccountService.findByAccountNumber(relation.getServiceAccount());
			ServiceAccount serviceAccount = serviceAccountByAccountNumber.get(sa.getAccountNumber());

			if (serviceAccount == null) {
				addError("ucmdb.exception.missing.invalid.field", Category.INVALID_FORMAT, "Service Account",
						relation.getServiceAccount());
				return null;
			}

			relation.setServiceAccount(serviceAccount.getId());

			if (instance == null) {
				addError("ucmdb.exception.missing.invalid.ne.id", Category.INVALID_FORMAT,
						relation.getNeType().toString(), relation.getNeId());
				return null;
			}

			relation.setNeId(instance.getId());
		}

		return relation;
	}

	private CustomerNERelation processCustomerNeRelation(CustomerNERelation relation, InvNode instance,
			List<Customer> allCustomersList) throws Exception {
		Map<String, Customer> customersByCustomersId = Customer.getCustomersByUpperCustomerId(allCustomersList);
		Map<String, Customer> customersByCustomersName = Customer.getCustomersByUpperName(allCustomersList);

		Customer cr = null;
		if (relation.getCustomer() != null) {
			cr = customerService.loadById(relation.getCustomer());
			Customer customer = customersByCustomersId.get(cr.getCustomerId().toUpperCase());

			if (customer == null)
				customer = customersByCustomersName.get(cr.getCustomerName().toUpperCase());

			if (customer == null) {
				addError("ucmdb.exception.missing.invalid.field", Category.INVALID_FORMAT, "Customer Id",
						relation.getCustomerId());
				return null;
			}

			relation.setCustomer(customer.getId());

			if (instance == null) {
				addError("ucmdb.exception.missing.invalid.ne.id", Category.INVALID_FORMAT,
						relation.getNeType().toString(), relation.getNeId());
				return null;
			}

			relation.setNeId(instance.getId());
		}

		return relation;

	}

	private SlaNERelation processSlaRelationRelation(SlaNERelation relation, InvNode instance,
			Map<SlaCategory, SlaConfiguration> slaConfigurationsByCategory) throws Exception {

//		SlaConfiguration slac = null;
		
		if (relation.getSlaConfiguration() != null) {
//			slac = slaConfigurationService.loadById(relation.getSlaConfiguration());
			SlaConfiguration sla = slaConfigurationsByCategory.get(SlaCategory.valueOfString(relation.getSlaConfiguration()));

			if (sla == null) {
				addError("ucmdb.exception.missing.invalid.field", Category.INVALID_FORMAT, "SLA Category",
						relation.getSlaConfiguration());
				return null;
			}

			relation.setSlaConfiguration(sla.getId());

			if (instance == null) {
				addError("ucmdb.exception.missing.invalid.ne.id", Category.INVALID_FORMAT,
						relation.getNeType().toString(), relation.getNeId());
				return null;
			}

			relation.setNeId(instance.getId());
		}

		return relation;
	}

	private ConfiguredRingNeRelation processConfiguredRingNeRelation(ConfiguredRingNeRelation relation,
			InvNode instance, Map<String, ConfiguredRing> configuredRingByName,
			Map<String, ConfiguredRing> configuredRingByObjectId) throws Exception {

//		ConfiguredRing cr = null;

		if (relation.getConfiguredRing() != null) {
//			cr = configuredRingService.findByObjectIdAndVersionId(relation.getConfiguredRing(), versionId);

			ConfiguredRing configuredRing = configuredRingByName.get(relation.getConfiguredRing().toUpperCase());
			if (configuredRing == null)
				configuredRing = configuredRingByObjectId.get(relation.getConfiguredRing().toUpperCase());

			if (configuredRing == null) {
				addError("ucmdb.exception.missing.invalid.field", Category.INVALID_FORMAT, "Configured Ring",
						relation.getConfiguredRing());
				return null;
			}

			relation.setConfiguredRing(configuredRing.getId());

			if (instance == null) {
				addError("ucmdb.exception.missing.invalid.ne.id", Category.INVALID_FORMAT,
						relation.getNeType().toString(), relation.getNeId());
				return null;
			}

			relation.setNeId(instance.getId());
		}

		return relation;
	}

	public void validateCustomNeRelation(String neType, String neId, String customerId, String serviceAccount,
			String configuredRing) throws UcmdbException {

		StringBuffer message = new StringBuffer();

		if (neType == null || neType.isEmpty())
			message.append(UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "NE Type"));
		else if (PossibleNodeType.valueOfType(neType) == null)
			message.append(
					UcmdbI18nManager.getTextParam("general.exception.missing.invalid.value", "NE Type") + " " + neType);

		if (neId == null || neId.isEmpty())
			message.append(UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "NE Name"));

		if ((customerId == null || customerId.isEmpty()) && (serviceAccount == null || serviceAccount.isEmpty())
				&& (configuredRing == null || configuredRing.isEmpty()))
			message.append(UcmdbI18nManager.getTextParam("general.exception.missing.mandatory",
					"customer or category or service Account or configured Ring"));

		if (message.length() > 0)
			throw new UcmdbException(message.toString(), NeTypes.CUSTOM_NE_ASSOCIATION,
					Category.MISSING_MANDATAROY_ATTRIBUTES);
	}

	public List<SlaConfiguration> getActiveSlaConfigurationsByType(SlaConfigObjectType configObjectType)
			throws UcmdbException {
		try {
			if (configObjectType == null)
				throw new UcmdbException(
						UcmdbI18nManager.getTextParam("general.exception.missing.input", "configObjectType"));

			return slaConfigurationService.findByObjectTypeAndActivationStatus(configObjectType,
					ActivationStatus.ACTIVE);
		} catch (Exception e) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.error.loading", "Sla Configurations")
							+ e.getMessage());
		}
	}
}