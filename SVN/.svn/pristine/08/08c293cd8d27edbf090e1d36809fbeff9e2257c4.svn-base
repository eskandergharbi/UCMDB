package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.dto.ConnectivitySubscriberDTO;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.AdminStatus;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.LightSubscriber;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.QSubscriber;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceType;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.Subscriber;
import com.nettom.ace.ucmdb.domain.model.dwdm.NetworkStatus;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.QVrf;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.Vrf;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.CloudTechnology;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.QServiceTrail;
import com.nettom.ace.ucmdb.domain.model.network.QServiceTrailHop;
import com.nettom.ace.ucmdb.domain.model.network.mpls.TransferredMplsDetails;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QSubInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.ServiceTypeConfiguration;
import com.nettom.ace.ucmdb.domain.repository.common.SubscriberRepository;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.dsl.BooleanExpression;

@Service
public class SubscriberService extends UcmdbGenericEntityService<Subscriber, String, SubscriberRepository> {
	private static final Log log = LogFactory.getLog(SubscriberService.class);

	public List<Subscriber> getSubscribersByServiceProfile(String serviceProfileId) {
		return findAnyMatching(QSubscriber.subscriber.serviceProfileId.eq(serviceProfileId));
	}

	public List<String> getSubscribersBysubscriberNo(String subscriberNo) {
		return findAnyMatching(QSubscriber.subscriber.subscribreNumber.eq(subscriberNo)).stream().map(Subscriber::getId)
				.collect(Collectors.toList());
	}

	public List<Subscriber> getSubscribersByCustomerName(String customerName) {
		return findAnyMatching(QSubscriber.subscriber.fullName.eq(customerName));
	}

	
	public String _getSubscriberId(String subscriberNo) throws UcmdbException {
		try {
			List<String> subscribers = _getSubscriberIds(Arrays.asList(subscriberNo));
			if (subscribers == null || subscribers.isEmpty())
				throw new Exception("Subscribers with numbers: " + subscriberNo + " does not exist");
			return subscribers.stream().findFirst().get();
		} catch (Exception e) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.error.loading", "Subscriber") + e.getMessage());
		}
	}

	public List<String> _getSubscriberIds(Collection<String> subscriberNos) throws UcmdbException {
		try {
			List<String> subscribers = getSubscriberIDsByNo(subscriberNos);
			if (subscribers == null)
				throw new Exception("Subscribers with numbers: " + subscriberNos + " does not exist");
			return subscribers;
		} catch (Exception e) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.error.loading", "Subscriber") + e.getMessage());
		}
	}

	public List<String> getSubscriberIDsByNo(Collection<String> subscriberNo) throws UcmdbException {

		return findAnyMatching(QSubscriber.subscriber.subscribreNumber.in(subscriberNo)).stream().map(Subscriber::getId)
				.collect(Collectors.toList());

	}

	public List<Subscriber> getSubscribersByIds(Set<String> suscriberIds) {
		return findAnyMatching(QSubscriber.subscriber.id.in(suscriberIds));
	}

	public Subscriber findByNameOrObjectId(String subscriberNumber) {
		Subscriber sub = findAnyMatching(QSubscriber.subscriber.fullName.eq(subscriberNumber)).stream().findFirst()
				.orElse(null);
		if (sub == null)
			sub = findAnyMatching(QSubscriber.subscriber.subscribreNumber.eq(subscriberNumber)).stream().findFirst()
					.orElse(null);
		return sub;
	}
	/*
	 * public boolean ospConnectionHasActiveSubscriber(String connectionId, String
	 * subNo,String versionId) { QServiceTrail trail = QServiceTrail.serviceTrail;
	 * QSubscriber sub = QSubscriber.subscriber; QServiceTrailHop hop =
	 * QServiceTrailHop.serviceTrailHop; NetStatus statusPending =
	 * UcmdbServiceProvider.getInstance().getNetStatusService().findNetStatusByName(
	 * Subscriber.PENDING_INSTALLATION_STATUS.toLowerCase()); NetStatus
	 * statusActive=
	 * UcmdbServiceProvider.getInstance().getNetStatusService().findNetStatusByName(
	 * Subscriber.ACTIVE_STATUS.toLowerCase()); BooleanExpression statusPredicate =
	 * sub.netStatus.eq(statusPending.getId())
	 * .or(sub.netStatus.eq(statusActive.getId()));
	 * 
	 * List<String> o =
	 * findAnyMatching(statusPredicate).stream().filter(sub_->!sub_.
	 * getSubscribreNumber().equals(subNo)).map(Subscriber::getId).collect(
	 * Collectors.toList()); List<String> tailIds =
	 * UcmdbServiceProvider.getInstance() .getServiceTrailHopService()
	 * .findAnyMatching(hop.ospConnectionId.eq(connectionId).and(hop.versionId.eq(
	 * versionId)))
	 * .stream().map(ServiceTrailHop::getServiceTrailId).collect(Collectors.toList()
	 * ); // Predicate for version + connection + status BooleanExpression predicate
	 * = trail.versionId.eq(versionId)
	 * .and(trail.id.in(tailIds)).and(trail.subscriber.in(o));
	 * 
	 * 
	 * 
	 * return
	 * UcmdbServiceProvider.getInstance().getServiceTrailService().countAnyMatching(
	 * predicate)>0; }
	 */

	public List<ConnectivitySubscriberDTO> getConnectivitySubscribesFromPENodes(String versionId)
			throws UcmdbException {
		try {
			log.info("START --> getConnectivitySubscribesFromPENodes");
			List<ConnectivitySubscriberDTO> subscribers = new ArrayList<>();

			Set<String> values = new HashSet<>();
			values.add("PE");

			List<ElementAdditionalInfo> elementsAdditionalInfos = new ArrayList<>(
					UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
							.getElementAdditionalInfoByAttributeByValues(versionId, "NE_Network_Position", values));
			List<String> nodesIds = new ArrayList<>();
			for (ElementAdditionalInfo elementAdditionalInfo : elementsAdditionalInfos)
				nodesIds.add(elementAdditionalInfo.getElementId());
			/*
			 * Collection<InvNetworkElement> telecomNodes
			 * =UcmdbServiceProvider.getInstance().getInvNetworkElementService()
			 * .findAnyMatching(QInvNetworkElement.invNetworkElement.id.in(nodesIds)
			 * 
			 * );
			 */

			// if(telecomNodes != null && !telecomNodes.isEmpty())
			if (nodesIds != null) {
				log.info("START --> getNodeInterfacesList");
				List<NodeInterface> interfaces = new ArrayList<>(UcmdbServiceProvider.getInstance()
						.getNodeInterfaceService().findAnyMatching(QNodeInterface.nodeInterface.nodeId.in(nodesIds)
								.and(QNodeInterface.nodeInterface.versionId.eq(versionId))));

				log.info("END --> getNodeInterfacesList");
				return getConnectivitySubscribersFromInterfaces(versionId, interfaces);

			}
			log.info("END --> getConnectivitySubscribesFromPENodes");
			return subscribers;
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return null;
		}
	}

	private List<ConnectivitySubscriberDTO> getConnectivitySubscribersFromInterfaces(String versionId,
			List<NodeInterface> interfaces) {
		log.info("START --> getConnectivitySubscribersFromInterfaces");
		List<ConnectivitySubscriberDTO> subscribers = new ArrayList<>();
		List<String> subNos = new ArrayList<>();
		ConnectivitySubscriberDTO connectivitySubscriber;

		for (NodeInterface nodeInterfaceBean : interfaces) {

			AdminStatus adminStatus = nodeInterfaceBean.getAdminStatus();
			NetworkStatus status = NetworkStatus.Deleted;
			if (adminStatus != null)
				if (AdminStatus.SHUTDOWN.equals(adminStatus))
					status = NetworkStatus.Disconnected;
				else if (AdminStatus.NOSHUTDOWN.equals(adminStatus))
					status = NetworkStatus.Active;
			String subNo;
			if (nodeInterfaceBean.getDescription() != null && !nodeInterfaceBean.getDescription().isEmpty()) {
				subNo = getSubNoFromDescription(nodeInterfaceBean.getDescription());
				if (subNo != null && !subNo.isEmpty()) {
					connectivitySubscriber = new ConnectivitySubscriberDTO();
					Collection<Vrf> vrfs = UcmdbServiceProvider.getInstance().getVrfService()
							.findAnyMatching(QVrf.vrf.nepInterfaceId.eq(nodeInterfaceBean.getId())
									.and(QVrf.vrf.versionId.eq(versionId)));

					if (vrfs != null && !vrfs.isEmpty())
						for (Vrf vrf : vrfs) {
							Vpn vpn = UcmdbServiceProvider.getInstance().getVpnService().loadById(vrf.getVpn());
							connectivitySubscriber.setVpnName(vpn.getName());
							if (CloudTechnology.L3VPN.equals(vpn.getTechnology()))
								connectivitySubscriber.setServiceTechnology("MPLS");
							if (CloudTechnology.L3VPN.equals(vpn.getTechnology())
									&& (vpn.getName().equalsIgnoreCase("ADSL")
											|| vpn.getName().equalsIgnoreCase("IPv6-ADSL")))
								connectivitySubscriber.setServiceTechnology("ILL");
							else if (CloudTechnology.L2VPLS.equals(vpn.getTechnology()))
								connectivitySubscriber.setServiceTechnology("P2P");

							if (connectivitySubscriber.getServiceTechnology() != null)
								break;
						}
					connectivitySubscriber.setSubNo(subNo);
					connectivitySubscriber.setNetworkStatus(status);
					subscribers.add(connectivitySubscriber);
					subNos.add(subNo);
				}
			}
			List<SubInterface> subInterfaces = UcmdbServiceProvider.getInstance().getSubInterfaceService()
					.findAnyMatching(QSubInterface.subInterface.nodeInterfaceId
							.in(interfaces.stream().map(NodeInterface::getId).collect(Collectors.toList())));
			for (SubInterface subInterface : subInterfaces) {
				if (subInterface.getDescription() != null && !subInterface.getDescription().isEmpty()) {
					subNo = getSubNoFromDescription(subInterface.getDescription());
					adminStatus = nodeInterfaceBean.getAdminStatus();
					status = NetworkStatus.Deleted;
					if (adminStatus != null)
						if (AdminStatus.SHUTDOWN.equals(adminStatus))
							status = NetworkStatus.Disconnected;
						else if (AdminStatus.NOSHUTDOWN.equals(adminStatus))
							status = NetworkStatus.Active;

					if (subNo != null && !subNo.isEmpty()) {
						connectivitySubscriber = new ConnectivitySubscriberDTO();
						connectivitySubscriber.setSubNo(subNo);
						connectivitySubscriber.setNetworkStatus(status);
						subscribers.add(connectivitySubscriber);
						subNos.add(subNo);
					}
				}
			}
		}
		try {
			List<Subscriber> nonConnectivitySubscribers = getDeletedConnectivitySubscribers();
			for (Subscriber subscriber : nonConnectivitySubscribers) {
				if (!subNos.contains(subscriber.getSubscribreNumber())) {
					connectivitySubscriber = new ConnectivitySubscriberDTO();
					connectivitySubscriber.setSubNo(subscriber.getSubscribreNumber());
					connectivitySubscriber.setNetworkStatus(NetworkStatus.Deleted);
					connectivitySubscriber.setServiceTechnology(subscriber.getServiceProfileDescription());
					subscribers.add(connectivitySubscriber);
				}
			}
		} catch (UcmdbException e) {
			log.error(e.getMessage(), e);
		}
		log.info("END --> getConnectivitySubscribersFromInterfaces");
		return subscribers;

	}

	private String getSubNoFromDescription(String description) {
		Pattern p = Pattern.compile("[9]\\d+");
		Matcher m = p.matcher(description);
		while (m.find())
			if (m.group().length() >= 6)
				return m.group();
		return null;
	}

	public List<Subscriber> getDeletedConnectivitySubscribers() throws UcmdbException {
		try {
			ArrayList<ServiceType> serviceCategories = new ArrayList<>();
			serviceCategories.add(ServiceType.MPLS);
			serviceCategories.add(ServiceType.iLL);
			serviceCategories.add(ServiceType.LL);
			serviceCategories.add(ServiceType.P2P);
			List<ServiceTypeConfiguration> serviceTypes = UcmdbServiceProvider.getInstance()
					.getServiceTypeConfigurationService()
					.getServiceTypeConfigurationByServiceCategories(serviceCategories);
			List<String> serviceTypesIds = new ArrayList<>();
			serviceTypes.forEach(item -> serviceTypesIds.add(item.getId()));
			return findAnyMatching(QSubscriber.subscriber.subscribreNumber.startsWith("9")
					.and(QSubscriber.subscriber.networkStatus.notIn(NetworkStatus.Deleted)
							.or(QSubscriber.subscriber.networkStatus.isNull()))
					.and(QSubscriber.subscriber.serviceTypeId.in(serviceTypesIds)));
		} catch (Throwable e) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.error.loading", "Subscriber") + e.getMessage());
		}

	}

	public List<LightSubscriber> getLightSubscribers(Subscriber filter, String versionId) throws UcmdbException {

		List<LightSubscriber> lightSubscribers = new ArrayList<>();
		List<Subscriber> subscribers = getSubscribers(filter);
		if (subscribers == null || subscribers.isEmpty())
			return lightSubscribers;

		Map<String, List<ServiceType>> serviceTypesMap = _fillServiceTypeMap();
		Map<String, Integer> mplscountBySubscId = _fillMplsCountMap(versionId);

		for (Subscriber subscriber : subscribers) {
			String serviceTypeId = subscriber.getServiceTypeId();
			if (serviceTypeId != null && !serviceTypeId.isEmpty()) {
				List<ServiceType> serviceTypes = new ArrayList<>(serviceTypesMap.get(serviceTypeId));

				if (serviceTypes.contains(ServiceType.LL) || serviceTypes.contains(ServiceType.iLL)
						|| serviceTypes.contains(ServiceType.P2P) || serviceTypes.contains(ServiceType.MPLS)) {

					if (!mplscountBySubscId.containsKey(subscriber.getId())
							|| (mplscountBySubscId.containsKey(subscriber.getId())
									&& mplscountBySubscId.get(subscriber.getId()) < 2
									&& serviceTypes.contains(ServiceType.P2P))) {
						LightSubscriber lightSubscriber = new LightSubscriber();
						lightSubscriber.setId(subscriber.getId());
						lightSubscriber.setSubscriberNumber(subscriber.getSubscribreNumber());
						lightSubscriber.setFullName(subscriber.getFullName());
						lightSubscriber.setContractNumber(subscriber.getContractNumber());
						lightSubscriber.setAccountNo(subscriber.getAccountNo());
						lightSubscriber.setCustomerCategory(subscriber.getCustomerCategory());
						lightSubscriber.setCustomerGroup(subscriber.getCustomerGroup());
						lightSubscriber.setCustomerId(subscriber.getCustomerId());

						lightSubscribers.add(lightSubscriber);
					}
				}
			}
		}

		return lightSubscribers;
	}

	public List<Subscriber> getSubscribers(Subscriber filter) throws UcmdbException {

		List<BooleanExpression> predicates = new ArrayList<>();

		if (filter.getSubscribreNumber() != null && !filter.getSubscribreNumber().isEmpty()) {
			predicates.add(QSubscriber.subscriber.subscribreNumber.containsIgnoreCase(filter.getSubscribreNumber()));
		}
		if (filter.getCpeSerialNumber() != null && !filter.getCpeSerialNumber().isEmpty()) {
			predicates.add(QSubscriber.subscriber.cpeSerialNumber.containsIgnoreCase(filter.getCpeSerialNumber()));
		}
		if (filter.getFullName() != null && !filter.getFullName().isEmpty()) {
			predicates.add(QSubscriber.subscriber.fullName.containsIgnoreCase(filter.getFullName()));
		}

		if (predicates.size() > 0) {
			BooleanExpression predicateRes = predicates.get(0);
			for (int i = 1; i < predicates.size(); i++) {
				predicateRes = predicateRes.and(predicates.get(i));
			}
			return findAnyMatching(predicateRes);
		}
		return new ArrayList<>();
	}

	private Map<String, List<ServiceType>> _fillServiceTypeMap() throws UcmdbException {
		Map<String, List<ServiceType>> serviceTypesMap = new HashMap<>();
		List<ServiceTypeConfiguration> serviceTypeConfigurations = UcmdbServiceProvider.getInstance()
				.getServiceTypeConfigurationService().getServiceTypeConfigurations();
		for (ServiceTypeConfiguration serviceTypeConfiguration : serviceTypeConfigurations)
			serviceTypesMap.put(serviceTypeConfiguration.getId(), serviceTypeConfiguration.getClassOfServices());
		return serviceTypesMap;
	}

	private Map<String, Integer> _fillMplsCountMap(String versionId) throws UcmdbException {
		Map<String, Integer> mplscountBySubscId = new HashMap<>();
		List<TransferredMplsDetails> allMpls = UcmdbServiceProvider.getInstance().getMplsDetailsService()
				.getAllMplsDetails(versionId);
		for (TransferredMplsDetails transferredMplsDetails : allMpls) {
			int mplsCount = 1;
			if (transferredMplsDetails.getSubscriber() != null) {
				String subId = transferredMplsDetails.getSubscriber().getId();
				if (mplscountBySubscId.keySet().contains(subId))
					mplsCount = mplscountBySubscId.get(subId) + 1;
				mplscountBySubscId.put(subId, mplsCount);
			}
		}
		return mplscountBySubscId;
	}

	public boolean subscriberExists(String subscriberNo) throws UcmdbException {
		return getRepository().exists( QSubscriber.subscriber.subscribreNumber.equalsIgnoreCase(subscriberNo));
	}
	
	public List<String> getSubscribersByConnection(String connectionId, String versionId) {
		QServiceTrail trail = QServiceTrail.serviceTrail;
		QServiceTrailHop hop = QServiceTrailHop.serviceTrailHop;
		QSubscriber sub = QSubscriber.subscriber;

		return getJPAQueryFactory().select(sub.subscribreNumber).distinct().from(hop).innerJoin(trail)
				.on(trail.id.eq(hop.serviceTrailId)).innerJoin(sub).on(trail.subscriber.eq(sub.id))
				.where(hop.ospConnectionId.eq(connectionId).and(trail.versionId.eq(versionId))).fetch();
	}
	}
