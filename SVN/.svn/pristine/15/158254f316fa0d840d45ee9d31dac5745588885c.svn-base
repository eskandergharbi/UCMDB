package com.nettom.ace.ucmdb.domain.service.network.mpls;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bilgi.geokit.kernel.coordsys.GKCoordSysWarehouse;
import com.bilgi.geokit.kernel.coordsys.model.GKICoordinateSystem;
import com.bilgi.geokit.kernel.feature.geom.GKPoint;
import com.bilgi.geokit.kernel.util.GKDistance;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.dto.CustomNeInterfaceDetails;
import com.nettom.ace.ucmdb.domain.dto.IpDataDetails;
import com.nettom.ace.ucmdb.domain.dto.LightAbstractInterface;
import com.nettom.ace.ucmdb.domain.dto.LightCustomerExtended;
import com.nettom.ace.ucmdb.domain.dto.LightIpData;
import com.nettom.ace.ucmdb.domain.dto.LightServiceAccount;
import com.nettom.ace.ucmdb.domain.dto.LightTelecomNodeBeanContextHolder;
import com.nettom.ace.ucmdb.domain.dto.LightTelecomNodeBeanExtended;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.CustomNeDetailsMPLS;
import com.nettom.ace.ucmdb.domain.model.UserTypes.IPType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.NodeType;
import com.nettom.ace.ucmdb.domain.model.common.NeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.common.customer.Customer;
import com.nettom.ace.ucmdb.domain.model.common.customer.CustomerNERelation;
import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.ServiceAccount;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.LightSubscriber;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.Subscriber;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.Vrf;
import com.nettom.ace.ucmdb.domain.model.mpls.AccessDeviceType;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn;
import com.nettom.ace.ucmdb.domain.model.network.LightVPNRouterInstance;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.AccessConfiguration;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.CustomizableAttributesConstants;
import com.nettom.ace.ucmdb.domain.model.network.mpls.CustomNeDetailsMPLSContext;
import com.nettom.ace.ucmdb.domain.model.network.mpls.MplsDetails;
import com.nettom.ace.ucmdb.domain.model.network.mpls.QMplsDetails;
import com.nettom.ace.ucmdb.domain.model.network.mpls.TransferredMplsDetails;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.VirtualInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.VirtualInterface.VirtualInterfaceName;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.service.model.MwGEFeasibilityResult;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;
import com.nettom.ace.ucmdb.domain.model.utils.Pair;
import com.nettom.ace.ucmdb.domain.model.utils.VlanUtils;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.repository.network.mpls.MplsDetailsRepository;
import com.nettom.ace.ucmdb.domain.service.SubscriberService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import org.apache.log4j.Logger;

@Service
@Transactional(readOnly = true)
public class MplsDetailsService extends UcmdbGenericEntityService<MplsDetails, String, MplsDetailsRepository> {
	private Logger log = Logger.getLogger(MplsDetailsService.class);

	@Autowired
	private SubscriberService subscriberService;

	public List<String> getBontName(String subscriberNo, String versionId) {

		List<String> subscribers = subscriberService.getSubscribersBysubscriberNo(subscriberNo);
		return findAnyMatching(QMplsDetails.mplsDetails.versionId.eq(versionId)
				.and(QMplsDetails.mplsDetails.subscriber.isNotNull()
						.and(QMplsDetails.mplsDetails.subscriber.in(subscribers))
						.and(QMplsDetails.mplsDetails.accessDeviceType.eq(AccessDeviceType.BONT)))).stream()
								.map(MplsDetails::getAccessDeviceName).collect(Collectors.toList());

	}

	public void deleteMplsDetailsBySubSo(String subscriberNo, String versionId) throws UcmdbException {

		if (versionId == null || versionId.isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionId"));

		if (subscriberNo == null || subscriberNo.isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "Subscriber No"));

		try {
			List<String> subscribers = subscriberService.getSubscribersBysubscriberNo(subscriberNo);
			List<MplsDetails> result = findAnyMatching(QMplsDetails.mplsDetails.versionId.eq(versionId)
					.and(QMplsDetails.mplsDetails.subscriber.isNotNull())
					.and(QMplsDetails.mplsDetails.subscriber.in(subscribers)));
			result.forEach(mpls -> {
				delete(mpls);
			});

		} catch (Exception e) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.error.deleting", "MplsDetails") + e.getMessage());
		}

	}

	public List<TransferredMplsDetails> getMplsDetailsBySubNo(String subNo, String versionId) throws UcmdbException {
		List<String> subscriberIds = subscriberService.getSubscribersBysubscriberNo(subNo);
		List<MplsDetails> allMplsDetails = findAnyMatching(
				QMplsDetails.mplsDetails.versionId.eq(versionId).and(QMplsDetails.mplsDetails.subscriber.isNotNull())
						.and(QMplsDetails.mplsDetails.subscriber.in(subscriberIds)));
		return _getTransferredMplsDetailsFromMplsDetails(allMplsDetails, versionId);
	}

	public List<TransferredMplsDetails> getAllMplsDetails(String versionId) throws UcmdbException {
		List<MplsDetails> allMplsDetails = findAnyMatching(QMplsDetails.mplsDetails.versionId.eq(versionId));
		return _getTransferredMplsDetailsFromMplsDetails(allMplsDetails, versionId);
	}

	private List<TransferredMplsDetails> _getTransferredMplsDetailsFromMplsDetails(List<MplsDetails> allMplsDetails,
			String versionId) throws UcmdbException {

		List<TransferredMplsDetails> result = new ArrayList<TransferredMplsDetails>();
		LightCustomerExtended lightCustomer = null;
		Customer customer;
		ServiceAccount serviceAccount = null;
		LightServiceAccount lightServiceAccount = null;
		Subscriber subscriber = null;
		LightSubscriber lightSubscriber = null;

		Map<String, Customer> customersById = Customer
				.getCustomersById(UcmdbServiceProvider.getInstance().getCustomerService().findAll());
		Map<String, ServiceAccount> serviceAccountById = ServiceAccount
				.getServiceAccountsById(UcmdbServiceProvider.getInstance().getServiceAccountService().findAll());

		Map<String, InvNetworkElement> telecomNodeBeanById = new HashMap<String, InvNetworkElement>();
		_fillNodesMap(telecomNodeBeanById, allMplsDetails, versionId);

		NodeType ceType = null, peType = null, accesDeviceType = null;
		InvNetworkElement peNe = null, accessDevice = null;
		NodeInterface accessInterface = null;
		LightAbstractInterface lightAccessInterface = null, lightPeInterface = null;
		InvNetworkElement ceNe = null;

		Map<String, Subscriber> subscriberById = new HashMap<>();

		Set<String> suscriberIds = allMplsDetails.stream().filter(o -> o.getSubscriber() != null)
				.map(o -> o.getSubscriber()).collect(Collectors.toSet());

		if (!suscriberIds.isEmpty()) {
			List<Subscriber> subscribers = UcmdbServiceProvider.getInstance().getSubscriberService()
					.getSubscribersByIds(suscriberIds);

			if (subscribers != null && subscribers.size() > 0) {
				for (Subscriber sub : subscribers)
					subscriberById.put(sub.getId(), sub);

			}
		}

		String[] additionalInfoAttributes = { CustomizableAttributesConstants.NE_SITE_MAIN_CONTACT_NAME,
				CustomizableAttributesConstants.NE_SITE_MAIN_CONTACT_NO,
				CustomizableAttributesConstants.NE_SITE_AUXILIARY_CONTACT1_NAME,
				CustomizableAttributesConstants.NE_SITE_AUXILIARY_CONTACT1_NO,
				CustomizableAttributesConstants.NE_SITE_AUXILIARY_CONTACT2_NAME,
				CustomizableAttributesConstants.NE_SITE_AUXILIARY_CONTACT2_NO,
				CustomizableAttributesConstants.NE_SITE_CONTACT_EMAIL,
				CustomizableAttributesConstants.NE_ATTIBUTE_MONITORED, CustomizableAttributesConstants.SERIAL_NUMBER,
				CustomizableAttributesConstants.NE_ATTIBUTE_SNMP_READ_COMMUNITY,
				CustomizableAttributesConstants.NE_ATTIBUTE_SNMP_WRITE_COMMUNITY,
				CustomizableAttributesConstants.NE_ATTIBUTE_SNMP_VERSION,
				CustomizableAttributesConstants.SOFTWARE_VERSION };

		Map<String, Map<String, String>> neAttributesValuesByAttributeByElementId = UcmdbServiceProvider.getInstance()
				.getAdditionalInfoAttributeTypeService().getAdditionalInfoAttributesValuesByElementId(
						new HashSet<>(Arrays.asList(additionalInfoAttributes)), versionId);

		for (MplsDetails mplsDetails : allMplsDetails) {
			customer = null;
			lightCustomer = null;
			serviceAccount = null;
			lightServiceAccount = null;
			subscriber = null;
			lightSubscriber = null;

			if (mplsDetails.getCustomer() != null) {
				if (customersById.containsKey(mplsDetails.getCustomer())) {
					customer = customersById.get(mplsDetails.getCustomer());
					if (customer != null)
						lightCustomer = LightCustomerExtended.toLightCustomerExtended(customer);
				}

			}

			subscriber = mplsDetails.getSubscriber() != null ? subscriberById.get(mplsDetails.getSubscriber()) : null;
			if (subscriber != null)
				lightSubscriber = LightSubscriber.toLightSubscriber(subscriber);

			serviceAccount = null;
			lightServiceAccount = null;

			if (lightCustomer != null && serviceAccountById.containsKey(mplsDetails.getServiceAccount())) {
				serviceAccount = serviceAccountById.get(mplsDetails.getServiceAccount());
				if (serviceAccount != null) {
					lightServiceAccount = LightServiceAccount.toLightServiceAccount(serviceAccount);
				}
			}

			ceType = null;
			peType = null;
			accesDeviceType = null;
			peNe = null;
			accessDevice = null;
			accessInterface = null;
			lightAccessInterface = null;
			lightPeInterface = null;
			ceNe = null;

			ceNe = telecomNodeBeanById.get(mplsDetails.getCeId());
			CustomNeDetailsMPLS ceNeDetails = null;
			if (ceNe != null) {
				ceType = UcmdbServiceProvider.getInstance().getVersionService().findNodeType(ceNe.getTypeId(),
						ceNe.getNodeType());
				List<AccessConfiguration> configurations = UcmdbServiceProvider.getInstance()
						.getAccessConfigurationService()

						.getAccessConfigurationByTelNode(versionId, ceNe.getId());
				AccessConfiguration configuration = configurations != null && !configurations.isEmpty()
						? configurations.get(0)
						: null;
				ceNeDetails = CustomNeDetailsMPLS.convertToCustomNeDetailsMPLS(ceNe, ceType, configuration,
						neAttributesValuesByAttributeByElementId);
			} else {
				if (mplsDetails.getCeNeName() != null) {
					ceNeDetails = new CustomNeDetailsMPLS(mplsDetails.getCeNeName());
				}

			}

			CustomNeDetailsMPLS peNeDetails = null;
			if (mplsDetails.getPeTerminatedDeviceId() != null && mplsDetails.getPeDeviceType() != null) {
				peNe = telecomNodeBeanById.get(mplsDetails.getPeTerminatedDeviceId());
				if (peNe != null) {
					peType = UcmdbServiceProvider.getInstance().getVersionService().findNodeType(peNe.getTypeId(),
							peNe.getNodeType());
					lightPeInterface = _getPeLightInterface(peNe, mplsDetails);
					peNeDetails = CustomNeDetailsMPLS.convertToCustomNeDetailsMPLS(peNe, null, peType);
					if(peNeDetails.getSiteId()!=null) {
						peNeDetails.setSiteName(UcmdbServiceProvider.getInstance().getSiteService().loadById(peNeDetails.getSiteId()).getName());
					}
					if(peNe.getManufacturer()!=null) {
						peNeDetails.setVendor(peNe.getManufacturer());
					}
				} else {
					if (mplsDetails.getPeDeviceName() != null) {
						peNeDetails = new CustomNeDetailsMPLS(mplsDetails.getPeDeviceName());
					}

				}
			}

			CustomNeDetailsMPLS accessNeDetails = null;
			if (mplsDetails.getAccessDeviceId() != null && mplsDetails.getAccessNodeType() != null) {
				accessDevice = telecomNodeBeanById.get(mplsDetails.getAccessDeviceId());
				if (accessDevice != null) {
					accesDeviceType = UcmdbServiceProvider.getInstance().getVersionService()
							.findNodeType(accessDevice.getTypeId(), accessDevice.getNodeType());
					accessNeDetails = CustomNeDetailsMPLS.convertToCustomNeDetailsMPLS(accessDevice, null,
							accesDeviceType);
					if(accessDevice.getSiteId()!=null) {
						accessNeDetails.setSiteName(UcmdbServiceProvider.getInstance().getSiteService().loadById(accessDevice.getSiteId()).getName());
					}
					if(accessDevice.getManufacturer()!=null) {
						accessNeDetails.setVendor(accessDevice.getManufacturer());
					}
					if (mplsDetails.getAccessPortNo() != null)
						try {
							accessInterface = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
									.findByTelecomNodeIdAndVersionIdAndInterfaceName(accessDevice.getId(),
											mplsDetails.getVersionId(), mplsDetails.getAccessPortNo());
						} catch (Exception e) {
						}

					if (accessInterface == null) {
						InvNetworkElement ne = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
								.loadById(accessDevice.getId());
						NodeInterfaceBean bean = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
								.getNodeInterfaceByKey(ne, mplsDetails.getAccessPortNo());
						if (bean != null)
							accessInterface = bean.getNodeInterface();
					}

					if (accessInterface != null) {
						String key = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
								.getKey(accessInterface);
						String portCaption = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
								.getPortCaption(accessDevice, accessInterface,null);
						lightAccessInterface = LightAbstractInterface.fromNodeInterface(accessInterface, key,
								portCaption, accessDevice.getId(), accessDevice.getNodeType());
					}
				} else {
					if (mplsDetails.getAccessDeviceName() != null) {
						accessNeDetails = new CustomNeDetailsMPLS(mplsDetails.getAccessDeviceName());
					} else
						continue;
				}
			}
			result.add(mplsDetails.convertToTransferredObject(lightCustomer, lightSubscriber, ceNeDetails,
					neAttributesValuesByAttributeByElementId, peNeDetails, accessNeDetails, lightServiceAccount,
					lightAccessInterface, lightPeInterface));

		}
		return result;

	}

	public LightTelecomNodeBeanContextHolder getCeNeList(String versionId, String customerId) throws UcmdbException {
		LightTelecomNodeBeanContextHolder contextHolder = null;
		List<PossibleNodeType> neTypes = new ArrayList<PossibleNodeType>();
		neTypes.add(PossibleNodeType.Router);
		List<String> neCustomizedAttributes = new ArrayList<String>();
		neCustomizedAttributes.add(CustomizableAttributesConstants.NE_ATTIBUTE_NE_NETWORK_POSITION);
		try {
			List<LightTelecomNodeBeanExtended> res = new ArrayList<>();

			contextHolder = versionService.getLightTelecomNodeBeanContextHolder(versionId, neTypes, new HashSet<>(),
					neCustomizedAttributes, new ArrayList<String>());

			List<CustomerNERelation> customerNeRelations = UcmdbServiceProvider.getInstance()
					.getCustomerNERelationService()
					.getCustomerNeRelationByCustomerIdByNeType(customerId, versionId, PossibleNodeType.Router);
			Set<String> customerNes = customerNeRelations != null
					? customerNeRelations.stream().map(relation -> relation.getNeId()).collect(Collectors.toSet())
					: new HashSet<>();

			if (customerNes != null && customerNes.size() > 0) {
				for (LightTelecomNodeBeanExtended ceNE : contextHolder.getLightTelecomNodeBeanExtendeds()) {
					if (!customerNes.contains(ceNE.getID_NPT()) || !_verifyCeNeConditions(ceNE)) {
						continue;
					}
					res.add(ceNE);
				}
			} else {
				for (LightTelecomNodeBeanExtended ceNE : contextHolder.getLightTelecomNodeBeanExtendeds()) {
					if (!_verifyCeNeConditions(ceNE)) {
						continue;
					}
					res.add(ceNE);
				}
			}
			contextHolder.getLightTelecomNodeBeanExtendeds().clear();
			contextHolder.getLightTelecomNodeBeanExtendeds().addAll(res);
		} catch (Exception e) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.error.loading", "Ce Routers ") + e.getMessage());
		}
		return contextHolder;
	}

	public LightTelecomNodeBeanContextHolder getAccessNeList(String versionId, AccessDeviceType accessType)
			throws UcmdbException {
		LightTelecomNodeBeanContextHolder contextHolder = null;
		Pair<PossibleNodeType, Enum<?>> possibleNodeTypeByAccessTypes = accessType.toPossibleNodeType();
		try {
			contextHolder = versionService.getLightTelecomNodeBeanContextHolder(versionId,
					Arrays.asList(possibleNodeTypeByAccessTypes.fst),
					Stream.of(possibleNodeTypeByAccessTypes.snd).collect(Collectors.toSet()), new ArrayList<String>(),
					new ArrayList<String>());
		} catch (Exception e) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.error.loading", "Access Devices ")
					+ e.getMessage());
		}
		return contextHolder;
	}

	public LightTelecomNodeBeanContextHolder getPeNeList(String versionId) throws UcmdbException {
		LightTelecomNodeBeanContextHolder contextHolder = null;
		List<PossibleNodeType> routerType = new ArrayList<PossibleNodeType>();
		routerType.add(PossibleNodeType.Router);
		List<String> neCustomizedAttributes = new ArrayList<String>();
		neCustomizedAttributes.add(CustomizableAttributesConstants.NE_ATTIBUTE_NE_NETWORK_POSITION);
		try {
			List<LightTelecomNodeBeanExtended> res = new ArrayList<>();

			contextHolder = versionService.getLightTelecomNodeBeanContextHolder(versionId, routerType, new HashSet<>(),
					neCustomizedAttributes, new ArrayList<String>());

			for (LightTelecomNodeBeanExtended peNE : contextHolder.getLightTelecomNodeBeanExtendeds()) {
				if (!_verifyPeNeConditions(peNE)) {
					continue;
				}
				res.add(peNE);
			}
			contextHolder.getLightTelecomNodeBeanExtendeds().clear();
			contextHolder.getLightTelecomNodeBeanExtendeds().addAll(res);
		} catch (Exception e) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.error.loading", "Pe Routers ") + e.getMessage());
		}

		return contextHolder;
	}

	private boolean _verifyCeNeConditions(LightTelecomNodeBeanExtended ceNE) {
		if (!ceNE.getNeAdditionalInfo().isEmpty() && checkCeCpeNetworkPosition(ceNE.getNeAdditionalInfo().get(0)))
			return true;
		return false;
	}

	private boolean _verifyPeNeConditions(LightTelecomNodeBeanExtended peNE) {
		if (!peNE.getNeAdditionalInfo().isEmpty() && checkPeNetworkPosition(peNE.getNeAdditionalInfo().get(0)))
			return true;

		return false;
	}

	private void _fillNodesMap(Map<String, InvNetworkElement> nodesById, Collection<MplsDetails> mplsDetails,
			String versionId) {
		if (mplsDetails == null || mplsDetails.size() == 0)
			return;
		Map<PossibleNodeType, Set<String>> nodesIdsByType = new HashMap<>();
		for (MplsDetails mplsDetail : mplsDetails) {
			if (mplsDetail.getCeId() != null && mplsDetail.getCeNeType() != null) {
				if (!nodesIdsByType.containsKey(mplsDetail.getCeNeType())) {
					nodesIdsByType.put(mplsDetail.getCeNeType(), new HashSet<>());
				}
				nodesIdsByType.get(mplsDetail.getCeNeType()).add(mplsDetail.getCeId());
			}
			if (mplsDetail.getPeTerminatedDeviceId() != null && mplsDetail.getPeDeviceType() != null) {
				if (!nodesIdsByType.containsKey(mplsDetail.getPeDeviceType())) {
					nodesIdsByType.put(mplsDetail.getPeDeviceType(), new HashSet<>());
				}
				nodesIdsByType.get(mplsDetail.getPeDeviceType()).add(mplsDetail.getPeTerminatedDeviceId());
			}
			if (mplsDetail.getAccessDeviceId() != null && mplsDetail.getAccessNodeType() != null) {
				if (!nodesIdsByType.containsKey(mplsDetail.getAccessNodeType())) {
					nodesIdsByType.put(mplsDetail.getAccessNodeType(), new HashSet<>());
				}
				nodesIdsByType.get(mplsDetail.getAccessNodeType()).add(mplsDetail.getAccessDeviceId());
			}
		}

		for (PossibleNodeType nodeType : nodesIdsByType.keySet()) {
			try {
				for (InvNetworkElement node : UcmdbServiceProvider.getInstance().getInvNetworkElementService()
						.findNodeByVersionIdAndNodeType(versionId, nodeType)) {

					try {
						if (node != null)
							nodesById.put(node.getId(), node);
					} catch (Exception e) {
						String errorMessage = e.getMessage() + ". for type: " + nodeType.name();
						if (node != null && node.getObjectId() != null)
							errorMessage = e.getMessage() + ". Objject ID: " + node.getObjectId() + ". for type: "
									+ nodeType.name();

					}
				}
			} catch (Exception e) {

			}
		}

	}

	private LightAbstractInterface _getPeLightInterface(InvNetworkElement peNe, MplsDetails mplsDetails) {

		NeInterfaceType neInterfaceType = mplsDetails.getPeInterfaceKind();
		if (neInterfaceType != null)
			switch (neInterfaceType) {
			case physical: {
				NodeInterface peInterface = null;

				peInterface = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
						.findByTelecomNodeIdAndVersionIdAndInterfaceName(peNe.getId(), mplsDetails.getVersionId(),
								mplsDetails.getInterfaceName());

				if (peInterface != null) {
					String key = UcmdbServiceProvider.getInstance().getNodeInterfaceService().getKey(peInterface);
					String portCaption = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
							.getPortCaption(peNe, peInterface,null);
					return LightAbstractInterface.fromNodeInterface(peInterface, key, portCaption, peNe.getId(),
							peNe.getNodeType());
				}
				return null;
			}

			case logical: {
				LogicalInterface peInterface = versionService.getLogicalInterfaceByNodeAndName(
						mplsDetails.getVersionId(), peNe.getId(), mplsDetails.getInterfaceName());
				if (peInterface != null)
					return LightAbstractInterface.fromLogicalInterface(peInterface, peNe.getId(), peNe.getNodeType());

				return null;
			}

			case subInterface: {
				SubInterface peInterface = null;

				peInterface = versionService.getSubInterfaceByIndex(mplsDetails.getVersionId(), peNe,
						mplsDetails.getPeInterfaceParentName(), mplsDetails.getPeInterfaceIndex());

				if (peInterface != null)
					return LightAbstractInterface.fromSubInterface(peInterface, mplsDetails.getPeInterfaceParentName(),
							null, peNe.getId(), mplsDetails.getPeDeviceType());

				return null;
			}

			case management1: {
				VirtualInterface management1 = UcmdbServiceProvider.getInstance().getVirtualInterfaceService()
						.getManagementInterface1(peNe.getId());
				if (management1 != null)
					return LightAbstractInterface.fromVirtualInterface(management1, VirtualInterfaceName.MANAGEMENT1,
							peNe.getId(), mplsDetails.getPeDeviceType());
				return null;
			}

			case management2: {
				VirtualInterface management2 = UcmdbServiceProvider.getInstance().getVirtualInterfaceService()
						.getManagementInterface2(peNe.getId());
				if (management2 != null)
					return LightAbstractInterface.fromVirtualInterface(management2, VirtualInterfaceName.MANAGEMENT2,
							peNe.getId(), mplsDetails.getPeDeviceType());
				return null;
			}

			default:
				break;
			}
		return null;
	}

	public String getCustomerName(MplsDetails mplsDetails) {
		Customer customer = null;
		if (mplsDetails != null && mplsDetails.getCustomer() != null) {
			customer = UcmdbServiceProvider.getInstance().getCustomerService().loadById(mplsDetails.getCustomer());
			return customer.getCustomerName();
		}
		return null;
	}

	public Boolean getCustomerHasSla(MplsDetails mplsDetails) {
		Customer customer = null;
		if (mplsDetails != null && mplsDetails.getCustomer() != null) {
			customer = UcmdbServiceProvider.getInstance().getCustomerService().loadById(mplsDetails.getCustomer());
			return customer.isHasSla();
		}
		return null;
	}

	public Object getServiceAccountAccountNumber(MplsDetails ent) {
		ServiceAccount serviceAccount = null;
		if (ent != null && ent.getServiceAccount() != null) {
			serviceAccount = UcmdbServiceProvider.getInstance().getServiceAccountService()
					.loadById(ent.getServiceAccount());
			return serviceAccount.getAccountNumber();
		}
		return null;
	}

	public Object getCustomerEmail(MplsDetails ent) {
		Customer customer = null;
		if (ent != null && ent.getCustomer() != null) {
			customer = UcmdbServiceProvider.getInstance().getCustomerService().loadById(ent.getCustomer());
			return customer.getEmail();
		}
		return null;
	}

	public boolean checkCeCpeNetworkPosition(String networkPositionValue) {
		if (networkPositionValue != null) {
			if (networkPositionValue.equalsIgnoreCase(CustomizableAttributesConstants.NE_NETWORK_POSITION_CE)
					|| networkPositionValue.equalsIgnoreCase(CustomizableAttributesConstants.NE_NETWORK_POSITION_CPE)
					|| networkPositionValue
							.equalsIgnoreCase(CustomizableAttributesConstants.NE_NETWORK_POSITION_DASH_CE)
					|| networkPositionValue
							.equalsIgnoreCase(CustomizableAttributesConstants.NE_NETWORK_POSITION_DASH_CPE)
					|| networkPositionValue.equalsIgnoreCase(CustomizableAttributesConstants.NE_NETWORK_POSITION_P2P)
					|| networkPositionValue
							.equalsIgnoreCase(CustomizableAttributesConstants.NE_NETWORK_POSITION_ILL_CE))
				return true;
		}
		return false;
	}

	public boolean checkPeNetworkPosition(String networkPositionValue) {
		if (networkPositionValue != null) {
			if (networkPositionValue.equalsIgnoreCase(CustomizableAttributesConstants.NE_NETWORK_POSITION_PE)
					|| networkPositionValue
							.equalsIgnoreCase(CustomizableAttributesConstants.NE_NETWORK_POSITION_DASH_PE))
				return true;
		}
		return false;
	}

	public Set<Integer> getVlansSetForSelectedPeInterface(String versionId, LightAbstractInterface lightInterface)
			throws UcmdbException {
		Set<Integer> vlansSet = new HashSet<>();
		if (lightInterface != null)
			vlansSet = VlanUtils.getInterfacesVlans(lightInterface.getInterfaceVlanId(),
					lightInterface.getVlanSetTrunk());

		return vlansSet;
	}

	public CustomNeDetailsMPLSContext getCeNeDetailsContext(String versionId, CustomNeDetailsMPLS customNeDetailsMPLS)
			throws UcmdbException {
		CustomNeDetailsMPLSContext mplsContext = new CustomNeDetailsMPLSContext();
		mplsContext.setCustomNeDetailsMPLS(customNeDetailsMPLS);

		List<AccessConfiguration> accCfgs = UcmdbServiceProvider.getInstance().getAccessConfigurationService()
				.getAccessConfigurationByTelNode(versionId, customNeDetailsMPLS.getId());
		if (accCfgs != null && !accCfgs.isEmpty() && accCfgs.size() > 0) {

			mplsContext.getCustomNeDetailsMPLS().setUserName(accCfgs.get(0).getUserName());
			mplsContext.getCustomNeDetailsMPLS().setPassword(accCfgs.get(0).getNePassword());
		}

		_fillSiteAdditionalInfo(customNeDetailsMPLS.getSiteId(), mplsContext.getCustomNeDetailsMPLS());
		_fillNeAdditionalInfo(customNeDetailsMPLS.getId(), mplsContext.getCustomNeDetailsMPLS());
		Collection<IpDataDetails> nodeIPData = versionService.getIpDataDetailsByNeId(versionId,
				customNeDetailsMPLS.getId());

		for (IpDataDetails ipDataDetails : nodeIPData) {
			if (ipDataDetails.getIpData() != null && ipDataDetails.getIpData().getIpAddress() != null) {

				if (CustomNeInterfaceDetails.INTERFACE_NAME_LOOPBACK0
						.equalsIgnoreCase(ipDataDetails.getInterfaceName()))
					mplsContext.getCustomNeDetailsMPLS().setCeLoopBackIp(ipDataDetails.getIpData().getIpAddress());
				else {
					IPType ipType = UcmdbServiceProvider.getInstance().getNetworkService()
							.getIPType(LightIpData.toLightIpData(ipDataDetails));
					if (IPType.Public.equals(ipType)) {
						mplsContext.getWanIps().add(LightIpData.toLightIpData(ipDataDetails));
					}

					else if (IPType.Private.equals(ipType)) {
						mplsContext.getCeLanIp().add(LightIpData.toLightIpData(ipDataDetails));
					}
				}
			}
		}
		return mplsContext;
	}

	public CustomNeDetailsMPLSContext getAccessNeDetailsContext(String versionId,
			CustomNeDetailsMPLS customNeDetailsMPLS) throws UcmdbException {
		CustomNeDetailsMPLSContext mplsContext = new CustomNeDetailsMPLSContext();
		mplsContext.setCustomNeDetailsMPLS(customNeDetailsMPLS);

		List<LightAbstractInterface> nodeInterfaceBeans = versionService.getPhysicalInterfacesByNeIdNeType(versionId,
				customNeDetailsMPLS.getId(), customNeDetailsMPLS.getType());

		for (LightAbstractInterface nodeInterface : nodeInterfaceBeans) {
			if (!getHasMplsDetails(customNeDetailsMPLS.getName(), nodeInterface))
				mplsContext.getInterfaces().add(nodeInterface);
		}
		LightIpData defaultIp = null;
		Collection<IpDataDetails> nodeIPData = versionService.getIpDataDetailsByNeId(versionId,
				customNeDetailsMPLS.getId());

		List<LightIpData> selectedDeviceIps = new ArrayList<LightIpData>();

		for (IpDataDetails ipDataDetails : nodeIPData) {
			if (ipDataDetails.getInterfaceName() != null) {
				if (NeInterfaceType.management1.toString().equalsIgnoreCase(ipDataDetails.getInterfaceName())) {
					defaultIp = LightIpData.toLightIpData(ipDataDetails);
					continue;
				}
				if (defaultIp == null && CustomNeInterfaceDetails.INTERFACE_NAME_LOOPBACK0
						.equalsIgnoreCase(ipDataDetails.getInterfaceName())) {
					defaultIp = LightIpData.toLightIpData(ipDataDetails);
					continue;
				}
			}
			selectedDeviceIps.add(LightIpData.toLightIpData(ipDataDetails));
		}
		if (defaultIp != null)
			selectedDeviceIps.add(0, defaultIp);
		mplsContext.getDeviceIps().addAll(selectedDeviceIps);
		return mplsContext;
	}

	public boolean getHasMplsDetails(String deviceName, LightAbstractInterface bontInterface) {
		long count = countAnyMatching((QMplsDetails.mplsDetails.accessDeviceName.eq(deviceName))
				.and(QMplsDetails.mplsDetails.accessPortNo.eq(bontInterface.getCaption()))
				.and(QMplsDetails.mplsDetails.accessPortType.eq(bontInterface.getInterfaceType())));
		return count > 0;

	}

	public CustomNeDetailsMPLSContext getPeNeDetailsContext(String versionId, CustomNeDetailsMPLS customNeDetailsMPLS)
			throws UcmdbException {

		CustomNeDetailsMPLSContext mplsContext = new CustomNeDetailsMPLSContext();
		mplsContext.setCustomNeDetailsMPLS(customNeDetailsMPLS);

		List<LightAbstractInterface> interfaces = versionService.getAllInterfacesByNeIdNeType(versionId,
				customNeDetailsMPLS.getId(), PossibleNodeType.Router);

		for (LightAbstractInterface lightInterface : interfaces) {
			_fillVrfInfos(versionId, lightInterface);
			mplsContext.getInterfaces().add(lightInterface);
		}

		LightIpData defaultIp = null;
		Collection<IpDataDetails> nodeIPData = versionService.getIpDataDetailsByNeId(versionId,
				customNeDetailsMPLS.getId());

		List<LightIpData> selectedDeviceIps = new ArrayList<LightIpData>();

		for (IpDataDetails ipDataDetails : nodeIPData) {
			if (ipDataDetails.getInterfaceName() != null) {
				if (NeInterfaceType.management1.toString().equalsIgnoreCase(ipDataDetails.getInterfaceName())) {
					defaultIp = LightIpData.toLightIpData(ipDataDetails);
					continue;
				}
				if (defaultIp == null && CustomNeInterfaceDetails.INTERFACE_NAME_LOOPBACK0
						.equalsIgnoreCase(ipDataDetails.getInterfaceName())) {
					defaultIp = LightIpData.toLightIpData(ipDataDetails);
					continue;
				}
			}
			selectedDeviceIps.add(LightIpData.toLightIpData(ipDataDetails));
		}
		if (defaultIp != null)
			selectedDeviceIps.add(0, defaultIp);
		mplsContext.getDeviceIps().addAll(selectedDeviceIps);

		return mplsContext;
	}

	private void _fillVrfInfos(String versionId, LightAbstractInterface lightInterface) {
		Collection<Vrf> vrfs = null;
		if (lightInterface.getId() != null) {
			vrfs = UcmdbServiceProvider.getInstance().getVrfService().getVrfsByNepInterfaceId(versionId,
					lightInterface.getId());
		}
		Vrf selectedVrf = null;
		if (vrfs != null && !vrfs.isEmpty()) {
			for (Vrf vrf : vrfs) {
				if (vrf.getNepInterfaceId().equalsIgnoreCase(lightInterface.getId())) {
					selectedVrf = vrf;
					break;
				}
			}
		}
		String rdIdVpn = null;
		LightVPNRouterInstance vpnInstance = null;
		Vpn selectedVpnData = null;
		if (selectedVrf != null) {
			vpnInstance = UcmdbServiceProvider.getInstance().getVrfService()
					.getVpnRouterInstanceNodeIdAndVpnId(versionId, lightInterface.getNeId(), selectedVrf.getVpn());
			selectedVpnData = UcmdbServiceProvider.getInstance().getVpnService().loadById(selectedVrf.getVpn());
		}

		if (vpnInstance != null && selectedVrf != null) {
			if (vpnInstance.getRd() != null && !vpnInstance.getRd().isEmpty())
				rdIdVpn = vpnInstance.getRd();
			else
				rdIdVpn = selectedVpnData.getRd();
		}

		if (selectedVrf != null)
			lightInterface.setVrfName(selectedVpnData.getName());
		if (rdIdVpn != null)
			lightInterface.setRdIdVpn(rdIdVpn);
	}
	@Transactional
	public MplsDetails saveMplsDetails(MplsDetails mplsDetails) throws UcmdbException {
		try {
			_validateMplsDetailsFields(mplsDetails);
			mplsDetails.setId(UcmdbServiceProvider.getInstance().getGeneratorService().generateId(mplsDetails));

			_validateMplsDetailsFieldsUniqueness(mplsDetails);
			mplsDetails.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
			save(mplsDetails);
			return mplsDetails;
		} catch (Exception e) {
			throw new UcmdbException(e.getMessage());
		}
	}

	private void _validateMplsDetailsFieldsUniqueness(MplsDetails mplsDetails) throws UcmdbException {
		Optional<MplsDetails> existingMplsDetails = getRepository().findOne(QMplsDetails.mplsDetails.versionId
				.eq(mplsDetails.getVersionId())/*
												 * .and(QMplsDetails.mplsDetails.serviceAccount.id.eq(mplsDetails.
												 * getServiceAccount().getId()))
												 */
				.and(QMplsDetails.mplsDetails.ceId.eq(mplsDetails.getCeId())));
		if (existingMplsDetails.isPresent() && existingMplsDetails.get().getId() != null
				&& !existingMplsDetails.get().getId().equalsIgnoreCase(mplsDetails.getId()))
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.error.duplicate", "Mpls Details: \n")
							+ UcmdbI18nManager.getText("exception.mplsdetails.duplicated"));
	}
	@Transactional
	public void updateMplsDetails(MplsDetails mplsDetails) throws UcmdbException {

		try {
			_validateMplsDetailsFields(mplsDetails);

			   getRepository().findById(mplsDetails.getId())
		                .orElseThrow(() -> new UcmdbException(
		                        UcmdbI18nManager.getTextParam("general.exception.doesnotexist", "MplsDetails")));

	   

			_validateMplsDetailsFieldsUniqueness(mplsDetails);

			mplsDetails.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
			

			save(mplsDetails);
		} catch (Exception e) {
			throw new UcmdbException(e.getMessage());
		}

	}
	@Transactional
  public TransferredMplsDetails saveMplsDetailsTO(TransferredMplsDetails mplsDetailsTO) throws UcmdbException {
		try {
			_validateTransferredMplsDetails(mplsDetailsTO);
			if (mplsDetailsTO.getId() == null || mplsDetailsTO.getId().isEmpty()) {
				MplsDetails insertedMpls = saveMplsDetails(mplsDetailsTO.toMplsDetails());
				mplsDetailsTO.setId(insertedMpls.getId());

				if (mplsDetailsTO.getVersionId() != null && mplsDetailsTO.getSubscriber() != null
						&& mplsDetailsTO.getSubscriber().getSubscriberNumber() != null) {
					List<TransferredMplsDetails> mpls = getMplsDetailsBySubNo(mplsDetailsTO.getVersionId(),
							mplsDetailsTO.getSubscriber().getSubscriberNumber());
					if (mpls != null && !mpls.isEmpty())
						mplsDetailsTO = mpls.get(0);
				}

				postSaveMplsDetailsTO(mplsDetailsTO, true);
				return mplsDetailsTO;
			} else {
				updateMplsDetails(mplsDetailsTO.toMplsDetails());

				if (mplsDetailsTO.getVersionId() != null && mplsDetailsTO.getSubscriber() != null
						&& mplsDetailsTO.getSubscriber().getSubscriberNumber() != null) {
					List<TransferredMplsDetails> mpls = getMplsDetailsBySubNo(mplsDetailsTO.getVersionId(),
							mplsDetailsTO.getSubscriber().getSubscriberNumber());
					if (mpls != null && !mpls.isEmpty())
						mplsDetailsTO = mpls.get(0);
				}
				postSaveMplsDetailsTO(mplsDetailsTO, false);
			}
			return mplsDetailsTO;

		} catch (UcmdbException e) {
			log.error(e, e);
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.error.saving", "Mpls Details.\n")
					+ e.getMessage());
		}
	}
	
public List<MwGEFeasibilityResult> checkExsitingMWorGENetwork(String subscriberNo, Double bandWith, String nodeId, String nodeType, String versionId) throws UcmdbException {
		
		List<MwGEFeasibilityResult> result = new ArrayList<>();
		
			
			
					List<MplsDetails> mplsDetails = getMplsDetailsBySubno(versionId, subscriberNo);
					for(MplsDetails details : mplsDetails)
					{
						if(details.getAccessDeviceType() != null)
						{
							TelecomNodeBean accessNode = null;
							
							if(AccessDeviceType.BONT.equals(details.getAccessDeviceType()))
							{
								accessNode = versionService.getONT(versionId, details.getAccessDeviceId());
							}
							else if(AccessDeviceType.ROUTER.equals(details.getAccessDeviceName()))
							{
								accessNode = versionService.getRouter(versionId, details.getAccessDeviceId());
							}
							
							if(accessNode != null)
							{
								
								
								GKICoordinateSystem coordSys = GKCoordSysWarehouse.getGeographicCoordinateSystem("geo_wgs84");

						
								if(!accessNode.getObjectId().equals(nodeId))
									continue;
								
								List<TransmissionLink> links = UcmdbServiceProvider.getInstance().getTransmissionLinkService().getTransmissionLinksBySiteId(versionId, accessNode.getSite());
								if(links != null)
								{
									for(TransmissionLink link : links)
									{
										if(link.isInternalTrLink())
											continue;
										if(UcmdbServiceProvider.getInstance().getTransmissionLinkService().isSdhLink(link))
											continue;
										if(UcmdbServiceProvider.getInstance().getTransmissionLinkService().getTotalMbpsCapacity(link) >= bandWith)
										{
											MwGEFeasibilityResult  fr = new MwGEFeasibilityResult();
											fr.setSubscriberNumber(subscriberNo);
											fr.setDeviceName(details.getAccessDeviceName());
											fr.setDeviceType(accessNode.getNeType());
											fr.setLinkObjectId(link.getObjectId());
											fr.setLinkCapacity(UcmdbServiceProvider.getInstance().getTransmissionLinkService().getTotalMbpsCapacity(link));
											if(UcmdbServiceProvider.getInstance().getTransmissionLinkTypeService().isMicrowaveLink(link.getType()))
												fr.setNetworkType("MW");
											else
												fr.setNetworkType("GE");
											
											result.add(fr);
										}
											
											
									}
								}
							}
						}
					}
				
			
		return result;
	}
	

public List<MwGEFeasibilityResult> checkExsitingMWorGENetwork(Double siteLat, Double siteLong, String customerName, Double maxDistanceInMeters, Double bandWith, Double nbLines, Double nbChannels,
        String versionId) throws UcmdbException {
	
	List<MwGEFeasibilityResult> result = new ArrayList<>();
	
	List<Subscriber> subscribers = UcmdbServiceProvider.getInstance().getSubscriberService().getSubscribersByCustomerName(customerName);
	if(subscribers != null)
	{
		for (Subscriber subscriber : subscribers)
		{
			List<MplsDetails> mplsDetails = UcmdbServiceProvider.getInstance().getMplsDetailsService().getMplsDetailsBySubno(versionId, subscriber.getSubscribreNumber());
			for (MplsDetails details : mplsDetails)
			{
				if(details.getAccessDeviceType() != null)
				{
					TelecomNodeBean accessNode = null;
					
					if(AccessDeviceType.BONT.equals(details.getAccessDeviceType()))
					{
						accessNode = versionService.getONT(versionId, details.getAccessDeviceId());
					}
					else if(AccessDeviceType.ROUTER.equals(details.getAccessDeviceName()))
					{
						accessNode = versionService.getRouter(versionId, details.getAccessDeviceId());
					}
					
					if(accessNode != null)
					{
						
						GKICoordinateSystem coordSys = GKCoordSysWarehouse.getGeographicCoordinateSystem("geo_wgs84");
						Site site  =UcmdbServiceProvider.getInstance().getSiteService().loadById(accessNode.getSite()); 
						
						double distance = GKDistance.distance(coordSys, new GKPoint(siteLong, siteLat), new GKPoint(site.getLongitude(),site.getLatitude()));
						if(distance > maxDistanceInMeters)
							continue;
						
						List<TransmissionLink> links =  UcmdbServiceProvider.getInstance().getTransmissionLinkService().getTransmissionLinksBySiteId(versionId, accessNode.getSite());
						if(links != null)
						{
							for (TransmissionLink link : links)
							{
								if(link.isInternalTrLink())
									continue;
								if(UcmdbServiceProvider.getInstance().getTransmissionLinkService().isSdhLink(link))
									continue;
								if(UcmdbServiceProvider.getInstance().getTransmissionLinkService().getTotalMbpsCapacity(link) >= bandWith)
								{
									MwGEFeasibilityResult fr = new MwGEFeasibilityResult();
									fr.setSubscriberNumber(subscriber.getSubscribreNumber());
									fr.setDeviceName(details.getAccessDeviceName());
									fr.setDeviceType(accessNode.getNeType());
									fr.setLinkObjectId(link.getObjectId());
									fr.setLinkCapacity(UcmdbServiceProvider.getInstance().getTransmissionLinkService().getTotalMbpsCapacity(link));
									
									if(UcmdbServiceProvider.getInstance().getTransmissionLinkTypeService().isMicrowaveLink(link.getType()))
										fr.setNetworkType("MW");
									else
									{
										fr.setExchangeCode(subscriber.getExchange1());
										fr.setNetworkType("GE");
									}
									
									result.add(fr);
								}
								
							}
						}
					}
				}
			}
		}
	}
	return result;
}



	public List<MplsDetails> getMplsDetailsBySubno(String versionId, String subNo) throws UcmdbException {

		if (versionId == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionId"));

		if (subNo == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "subNo"));
		try {

			List<String> subscribers = subscriberService.getSubscribersBysubscriberNo(subNo);
			return findAnyMatching(QMplsDetails.mplsDetails.versionId.eq(versionId)
					.and(QMplsDetails.mplsDetails.subscriber.isNotNull())
					.and(QMplsDetails.mplsDetails.subscriber.in(subscribers)));

		} catch (Exception e) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.error.loading", "MplsDetails") + e.getMessage());
		}
	}

	private void postSaveMplsDetailsTO(TransferredMplsDetails mplsDetailsTO, boolean isNew) {
		// nothing to do - removing old FINS System Synchronization
	}

	private void _validateTransferredMplsDetails(TransferredMplsDetails mplsDetails) throws UcmdbException {

		// CustomerRelationService customerRelationService =
		// NepServices.getCustomerRelationService();

		if (mplsDetails == null)
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "MplsDetails"));

		if (mplsDetails.getSubscriber() == null || mplsDetails.getSubscriber().getId() == null
				|| mplsDetails.getSubscriber().getId().isEmpty())
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "MplsDetails Subscriber"));

//		if(mplsDetails.getCustomer() == null || mplsDetails.getCustomer().getId() == null || mplsDetails.getCustomer().getId().isEmpty())
//			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "MplsDetails Customer"));

//		if(mplsDetails.getCustomer().getHasSla() == null)
//			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "MplsDetails Customer has SLA"));

		if (mplsDetails.getCeRouter() == null || mplsDetails.getCeRouter().getId() == null
				|| mplsDetails.getCeRouter().getType() == null)
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "MplsDetails Ce Router"));

		TelecomNodeBean<?> ceNe = versionService.getTelecomNodeByIdByType(mplsDetails.getVersionId(),
				mplsDetails.getCeRouter().getId(), mplsDetails.getCeRouter().getType());
		if (ceNe == null)
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.doesnotexist", "MplsDetails CE NE"));

		if (mplsDetails.getCeRouter().getSiteName() == null || mplsDetails.getCeRouter().getSiteId() == null)
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "MplsDetails Ce Router Site"));

		if (mplsDetails.getCeRouter().getCeWanIp1() == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "Wan Ip1"));

		if (mplsDetails.getTypeOfMaintenance() == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.mandatory",
					"MplsDetails Type of Maintenance"));

//		Customer customer = customerRelationService.getCustomerById(mplsDetails.getCustomer().getId());
//		if(customer == null)
//			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.doesnotexist", "MplsDetails Customer"));
//
//		if(customer.isHasSla()==null)
//			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.doesnotexist", "MplsDetails Customer SLA"));

		Site site = versionService.getSite(mplsDetails.getVersionId(), mplsDetails.getCeRouter().getSiteId());
		if (site == null)
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.doesnotexist", "MplsDetails Ce Router Site"));

//		ServiceAccount serviceAccount = customerRelationService.getServiceAccountById(mplsDetails.getServiceAccount() != null ? mplsDetails.getServiceAccount().getId() : null);
//		if(serviceAccount == null)
//			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.doesnotexist", "MplsDetails Service Account"));

		if (mplsDetails.getAccessDevice() != null && mplsDetails.getAccessDevice().getId() != null
				&& mplsDetails.getCeRouter() != null && mplsDetails.getPeDevice() != null) {
			if (mplsDetails.getAccessDevice().getId() != null
					&& mplsDetails.getAccessDevice().getId().equalsIgnoreCase(mplsDetails.getCeRouter().getId()))
				throw new UcmdbException(
						UcmdbI18nManager.getText("exception.mplsdetails.accessdevice.selection.cerouter"));
			if (mplsDetails.getAccessDevice().getId() != null
					&& mplsDetails.getAccessDevice().getId().equalsIgnoreCase(mplsDetails.getPeDevice().getId()))
				throw new UcmdbException(
						UcmdbI18nManager.getText("exception.mplsdetails.accessdevice.selection.perouter"));
		}

		TelecomNodeBean<?> peNe = null;
		if (mplsDetails.getPeDevice() != null) {
			if (mplsDetails.getPeDevice().getId() != null && mplsDetails.getPeDevice().getType() != null) {
				peNe = versionService.getTelecomNodeByIdByType(mplsDetails.getVersionId(),
						mplsDetails.getPeDevice().getId(), mplsDetails.getPeDevice().getType());
				if (peNe == null)
					throw new UcmdbException(
							UcmdbI18nManager.getTextParam("general.exception.doesnotexist", "MplsDetails PE NE"));
			}
		}

	}

	private void _validateMplsDetailsFields(MplsDetails mplsDetails) throws UcmdbException {

		if (mplsDetails == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "MplsDetails"));

		if (mplsDetails.getVersionId() == null || mplsDetails.getVersionId().isEmpty())
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "Version Id"));

		if (mplsDetails.getSubscriber() == null || mplsDetails.getSubscriber().isEmpty())
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "Subscriber Id"));

		if (mplsDetails.getCeId() == null || mplsDetails.getCeId().isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "CE Id"));

		if (mplsDetails.getCeNeType() == null)
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "CE NE Type"));

		if (mplsDetails.getCustomer() != null
				&& (mplsDetails.getServiceAccount() == null || mplsDetails.getServiceAccount().isEmpty()))
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "Service Account Id"));

		if (mplsDetails.getTypeOfMaintenance() == null)
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "Type of Maintenance"));

//		if(mplsDetails.getCeWanIp1() == null || mplsDetails.getCeWanIp1().isEmpty())
//			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "CE Wan IP 1"));

		if (mplsDetails.getCeConfiguration() != null && mplsDetails.getCeConfiguration().length() > 4000)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.error.field.exceed.max.length",
					"CE Configuration", "4000"));

		if (mplsDetails.getPeConfiguration() != null && mplsDetails.getPeConfiguration().length() > 4000)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.error.field.exceed.max.length",
					"PE Configuration", "4000"));

		if (mplsDetails.getNotes() != null && mplsDetails.getNotes().length() > 4000)
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.error.field.exceed.max.length", "Notes", "4000"));

	}

	private void _fillSiteAdditionalInfo(String siteId, CustomNeDetailsMPLS customNeDetailsMPLS) {
		Map<String, String> addInfo = UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
				.getAdditionInformationAttributeValueMap(siteId, true);
		customNeDetailsMPLS.setSiteMainContactName(
				addInfo.get(CustomizableAttributesConstants.NE_SITE_MAIN_CONTACT_NAME.toUpperCase()));
		customNeDetailsMPLS.setSiteMainContactNo(
				addInfo.get(CustomizableAttributesConstants.NE_SITE_MAIN_CONTACT_NO.toUpperCase()));
		customNeDetailsMPLS.setSiteAuxiliaryCont1Name(
				addInfo.get(CustomizableAttributesConstants.NE_SITE_AUXILIARY_CONTACT1_NAME.toUpperCase()));
		customNeDetailsMPLS.setSiteAuxiliaryCont1No(
				addInfo.get(CustomizableAttributesConstants.NE_SITE_AUXILIARY_CONTACT1_NO.toUpperCase()));
		customNeDetailsMPLS.setSiteAuxiliaryCont2Name(
				addInfo.get(CustomizableAttributesConstants.NE_SITE_AUXILIARY_CONTACT2_NAME.toUpperCase()));
		customNeDetailsMPLS.setSiteAuxiliaryCont2No(
				addInfo.get(CustomizableAttributesConstants.NE_SITE_AUXILIARY_CONTACT2_NO.toUpperCase()));
		customNeDetailsMPLS
				.setSiteContactEmail(addInfo.get(CustomizableAttributesConstants.NE_SITE_CONTACT_EMAIL.toUpperCase()));
	}

	private void _fillNeAdditionalInfo(String elementNeId, CustomNeDetailsMPLS customNeDetailsMPLS) {
		Map<String, String> addInfo = UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
				.getAdditionInformationAttributeValueMap(elementNeId, true);
		customNeDetailsMPLS.setSerialNumber(addInfo.get(CustomizableAttributesConstants.SERIAL_NUMBER.toUpperCase()));
		customNeDetailsMPLS.setSnmpRead(
				addInfo.get(CustomizableAttributesConstants.NE_ATTIBUTE_SNMP_READ_COMMUNITY.toUpperCase()));
		customNeDetailsMPLS.setSnmpWrite(
				addInfo.get(CustomizableAttributesConstants.NE_ATTIBUTE_SNMP_WRITE_COMMUNITY.toUpperCase()));
		customNeDetailsMPLS
				.setSnmpVersion(addInfo.get(CustomizableAttributesConstants.NE_ATTIBUTE_SNMP_VERSION.toUpperCase()));
		customNeDetailsMPLS.setSwVersion(addInfo.get(CustomizableAttributesConstants.SOFTWARE_VERSION.toUpperCase()));
		customNeDetailsMPLS.setMonitored(NptUtils
				.parseBoolean(addInfo.get(CustomizableAttributesConstants.NE_ATTIBUTE_MONITORED.toUpperCase())));
	}
	

}
