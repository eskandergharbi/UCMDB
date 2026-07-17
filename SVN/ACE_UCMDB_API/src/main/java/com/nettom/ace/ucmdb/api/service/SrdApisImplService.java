package com.nettom.ace.ucmdb.api.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.dto.EditAtbDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.EditBontDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.LightAbstractInterface;
import com.nettom.ace.ucmdb.domain.dto.LightCustomerExtended;
import com.nettom.ace.ucmdb.domain.dto.LightFnObject;
import com.nettom.ace.ucmdb.domain.dto.LightServiceAccount;
import com.nettom.ace.ucmdb.domain.dto.LightSiteDTO;
import com.nettom.ace.ucmdb.domain.dto.LightTelecomNodeBeanContextHolder;
import com.nettom.ace.ucmdb.domain.dto.MdfTypeDto;
import com.nettom.ace.ucmdb.domain.dto.OdfTypeDTO;
import com.nettom.ace.ucmdb.domain.dto.SaveOrUpdateOspConnectionDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.TransferredHqCeRelation;
import com.nettom.ace.ucmdb.domain.dto.TransferredOspConnection;
import com.nettom.ace.ucmdb.domain.dto.TransferredServiceTrail;
import com.nettom.ace.ucmdb.domain.dto.TransferredServiceTrailHop;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.CustomNeDetails;
import com.nettom.ace.ucmdb.domain.model.CustomNeDetailsMPLS;
import com.nettom.ace.ucmdb.domain.model.NepStatusAttribute;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.CopperDistributionFrameType;
import com.nettom.ace.ucmdb.domain.model.catalog.OdfType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.MTATypeCategory;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.OntTypeCategory;
import com.nettom.ace.ucmdb.domain.model.common.customer.Customer;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.LightSubscriber;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceType;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.Subscriber;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance.INodeType;
import com.nettom.ace.ucmdb.domain.model.mpls.AccessDeviceType;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.ServiceTrail;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.network.mpls.CustomNeDetailsMPLSContext;
import com.nettom.ace.ucmdb.domain.model.network.mpls.TransferredMplsDetails;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.odf.OdfPort;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.service.model.APFeasibiltyResult;
import com.nettom.ace.ucmdb.domain.model.service.model.IPCoreResult;
import com.nettom.ace.ucmdb.domain.model.service.model.MwGEFeasibilityResult;
import com.nettom.ace.ucmdb.domain.model.serviceType.LightServiceTrail;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.ServiceTypeConfiguration;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrame;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class SrdApisImplService implements SrdApis {

	private final NepApiService nepApiService;
	private static final Log LOG = LogFactory.getLog(SrdApisImplService.class);

	public SrdApisImplService(NepApiService nepApiService) {
		this.nepApiService = nepApiService;

	}

	@Override
	public LightSiteDTO getSiteByName(String name, String versionName) throws UcmdbException {
		String version = getVersionId(versionName);
		return UcmdbServiceProvider.getInstance().getSiteService().getSiteByName(name, version);

	}

	@Override
	public String getVersionId(String versionName) throws UcmdbException {
		Version version = UcmdbServiceProvider.getInstance().getVersionService().getVersionByName(versionName);
		if (version == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", versionName));
		return version.getId();
	}

	@Override
	public NetStatus getNetStatusByName(String status) throws UcmdbException {
		return UcmdbServiceProvider.getInstance().getNetStatusService().findNetStatusByName(status);
	}

	@Override
	public LightFnObject getLightFnObjectById(OspParentType type, String id, String versionName) throws UcmdbException {
		String versionId = getVersionId(versionName);
		return UcmdbServiceProvider.getInstance().getVersionService().getLightFnObjectById(type, id, versionId);
	}

	@Override
	public OdfTypeDTO getOdfType(String name) throws UcmdbException {
		return UcmdbServiceProvider.getInstance().getOdfTypeService().findOdfTypeDTOByName(name);
	}

	@Override
	public LightFnObject getLightFnObjectByName(OspParentType type, String name, String versionName)
			throws UcmdbException {
		String version = getVersionId(versionName);
		return UcmdbServiceProvider.getInstance().getVersionService().getLightFnObjectByName(type, name, version);
	}

	@Override
	public MdfTypeDto getMdfType(String name) throws UcmdbException {
		try {
			MdfTypeDto mdfType = UcmdbServiceProvider.getInstance().getCopperDistributionFrameTypeService()
					.findMdfTypeDTOByName(name);
			return mdfType;
		} catch (Exception e) {
			throw e;
		}
	}

	@Override
	public List<String> getPossibleNodes(PossibleNodeType node1Type, String typeCategory, String exchangeCode,
			String parentName, String versionName) throws UcmdbException {
		return nepApiService.getPossibleNodes(node1Type, typeCategory, exchangeCode, parentName, versionName);
	}

	@Override
	public List<TransferredMplsDetails> getMplsDetailsBySubNo(String versionName, String subNo) throws UcmdbException {
		String versionId = getVersionId(versionName);
		return UcmdbServiceProvider.getInstance().getMplsDetailsService().getMplsDetailsBySubNo(subNo, versionId);

	}

	@Override
	public List<TransferredMplsDetails> getAllMplsDetails(String versionName) throws UcmdbException {
		try {
			if (versionName == null)
				throw new UcmdbException(
						UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionName"));

			String versionId = getVersionId(versionName);
			return UcmdbServiceProvider.getInstance().getMplsDetailsService().getAllMplsDetails(versionId);

		} catch (Exception e) {
			LOG.error(e.getMessage(), e);
			throw e;
		}
	}

	@Override
	public LightTelecomNodeBeanContextHolder getCeNeList(String versionName, String customerId) throws UcmdbException {

		if (customerId == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "customerId"));

		if (versionName == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionName"));

		String versionId = getVersionId(versionName);

		try {
			return UcmdbServiceProvider.getInstance().getMplsDetailsService().getCeNeList(versionId, customerId);
		} catch (Exception e) {

			LOG.error(e.getMessage(), e);
			throw e;
		}
	}

	@Override
	public void editBont(EditBontDtoRequest request) throws UcmdbException {
		String versionId = getVersionId(request.getVersionName());
		UcmdbServiceProvider.getInstance().getOntService().editBont(request.getBontId(), request.getBontName(),
				request.getSiteName(), request.getExc(), request.getType(), request.getBontId(), versionId);

	}

	@Override
	public LightTelecomNodeBeanContextHolder getAccessNeList(String versionName, AccessDeviceType accessType)
			throws UcmdbException {
		if (accessType == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "accessType"));

		if (versionName == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionName"));

		String versionId = getVersionId(versionName);

		try {

			return UcmdbServiceProvider.getInstance().getMplsDetailsService().getAccessNeList(versionId, accessType);

		} catch (Exception e) {

			LOG.error(e.getMessage(), e);
			throw e;
		}
	}

	@Override
	public LightTelecomNodeBeanContextHolder getPeNeList(String versionName) throws UcmdbException {

		if (versionName == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionName"));

		String versionId = getVersionId(versionName);

		try {

			return UcmdbServiceProvider.getInstance().getMplsDetailsService().getPeNeList(versionId);

		} catch (Exception e) {

			LOG.error(e.getMessage(), e);
			throw e;
		}
	}

	@Override
	public Set<Integer> getVlansSetForSelectedPeInterface(String versionName, LightAbstractInterface lightInterface)
			throws UcmdbException {

		if (versionName == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionName"));

		String versionId = getVersionId(versionName);

		try {

			return UcmdbServiceProvider.getInstance().getMplsDetailsService()
					.getVlansSetForSelectedPeInterface(versionId, lightInterface);

		} catch (Exception e) {

			LOG.error(e.getMessage(), e);
			throw e;
		}
	}

	@Override
	public CustomNeDetailsMPLSContext getCeNeDetailsContext(String versionName, CustomNeDetailsMPLS customNeDetailsMPLS)
			throws UcmdbException {

		if (versionName == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionName"));

		if (customNeDetailsMPLS == null)
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.input", "customNeDetailsMPLS"));

		String versionId = getVersionId(versionName);

		try {

			return UcmdbServiceProvider.getInstance().getMplsDetailsService().getCeNeDetailsContext(versionId,
					customNeDetailsMPLS);

		} catch (Exception e) {

			LOG.error(e.getMessage(), e);
			throw e;
		}
	}

	@Override
	public CustomNeDetailsMPLSContext getAccessNeDetailsContext(String versionName,
			CustomNeDetailsMPLS customNeDetailsMPLS) throws UcmdbException {

		if (versionName == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionName"));

		if (customNeDetailsMPLS == null)
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.input", "customNeDetailsMPLS"));

		String versionId = getVersionId(versionName);

		try {

			return UcmdbServiceProvider.getInstance().getMplsDetailsService().getAccessNeDetailsContext(versionId,
					customNeDetailsMPLS);

		} catch (Exception e) {

			LOG.error(e.getMessage(), e);
			throw e;
		}
	}

	@Override
	public CustomNeDetailsMPLSContext getPeNeDetailsContext(String versionName, CustomNeDetailsMPLS customNeDetailsMPLS)
			throws UcmdbException {

		if (versionName == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionName"));

		if (customNeDetailsMPLS == null)
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.input", "customNeDetailsMPLS"));

		String versionId = getVersionId(versionName);

		try {

			return UcmdbServiceProvider.getInstance().getMplsDetailsService().getPeNeDetailsContext(versionId,
					customNeDetailsMPLS);

		} catch (Exception e) {

			LOG.error(e.getMessage(), e);
			throw e;
		}
	}

	@Override
	public CustomNeDetailsMPLS getAccessDeviceDetails(String subscriberNo, String versionName) throws UcmdbException {
		if (versionName == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionName"));

		if (subscriberNo == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "subscriberNo"));

		String versionId = getVersionId(versionName);
		PossibleNodeType nodeType = null;
		String deviceId = null, deviceName = null, portNo = null, typeCategory = null;

		List<TransferredServiceTrail> trails = UcmdbServiceProvider.getInstance().getServiceTrailService()
				.getTransferredServiceTrailListBySubscriberNos(Arrays.asList(subscriberNo), versionId);
		if (trails != null && !trails.isEmpty()) {
			TransferredServiceTrail trail = trails.get(0);
			List<TransferredServiceTrailHop> hops = trail.getHops();

			if (hops != null && !hops.isEmpty()) {
				for (TransferredServiceTrailHop hop : hops) {
					TransferredOspConnection ospConnection = hop.getOspConnection();

					if (ospConnection != null) {
						if (ospConnection.getNode1Type() != null
								&& ((PossibleNodeType.MultiTechnologyAccess).equals(ospConnection.getNode1Type())
										|| (PossibleNodeType.MDU).equals(ospConnection.getNode1Type()))) {
							nodeType = ospConnection.getNode1Type();
							deviceId = ospConnection.getOspConnection().getNodeId();
							portNo = ospConnection.getPort1Key();
							deviceName = ospConnection.getNode1Name();
							typeCategory = ospConnection.getNode1TypeCategory();
							break;
						}

						else if (ospConnection.getNode2Type() != null
								&& ((PossibleNodeType.MultiTechnologyAccess).equals(ospConnection.getNode2Type())
										|| (PossibleNodeType.MDU).equals(ospConnection.getNode2Type()))) {
							nodeType = ospConnection.getNode2Type();
							deviceId = ospConnection.getOspConnection().getNode2Id();
							portNo = ospConnection.getPort2Key();
							deviceName = ospConnection.getNode2Name();
							typeCategory = ospConnection.getNode2TypeCategory();
							break;
						}
					}
				}
			}

		}

		CustomNeDetailsMPLS accessNeDetails = null;

		if (deviceName != null && !deviceName.isEmpty()) {
			INodeType accesDeviceType = null;
			InvNetworkElement accessDevice = null;
			NodeInterfaceBean accessInterface = null;
			LightAbstractInterface lightAccessInterface = null;

			AccessDeviceType accessDeviceTypeEnum = null;
			if (MTATypeCategory.MSAN.name().equalsIgnoreCase(typeCategory))
				accessDeviceTypeEnum = AccessDeviceType.MSAN;
			else if (MTATypeCategory.OLT.name().equalsIgnoreCase(typeCategory))
				accessDeviceTypeEnum = AccessDeviceType.GPON;
			else if (OntTypeCategory.BONT.name().equalsIgnoreCase(typeCategory))
				accessDeviceTypeEnum = AccessDeviceType.BONT;
			else if (PossibleNodeType.MDU.equals(nodeType))
				accessDeviceTypeEnum = AccessDeviceType.MDU;

			if (deviceId != null && nodeType != null) {
				accessDevice = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
						.findByVersionIdAndId(versionId, deviceId);
				if (accessDevice != null) {
					accessNeDetails = CustomNeDetailsMPLS.convertToCustomNeDetailsMPLS(accessDevice, null);
					accessNeDetails.setAccessDeviceType(accessDeviceTypeEnum);
					if (portNo != null)
						try {
							accessInterface = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
									.getNodeInterfaceByName(versionId, accessDevice.toInvNode(), portNo);
						} catch (Exception e) {
							LOG.warn("Error while getting nodeInterface by Name " + e.getMessage());
						}
					// Todo
//					if (accessInterface == null)
//						accessInterface = NepServices.getPhyInfoService().getNodeInterfaceByKey(accessDevice, portNo);

					if (accessInterface != null) {
						// Todo
//						lightAccessInterface = LightAbstractInterface.fromNodeInterfaceBean(accessInterface,
//								accessDevice.getID_NPT(), accessDevice.getNeType());
						accessNeDetails.setLightInterface(lightAccessInterface);
					}
				} else if (deviceName != null)
					accessNeDetails = new CustomNeDetailsMPLS(deviceName);

			}

		}
		return accessNeDetails;
	}

	@Override
	public void editAtb(EditAtbDtoRequest request) throws UcmdbException {
		String versionId = getVersionId(request.getVersionName());
		OdfPort odfport = UcmdbServiceProvider.getInstance().getOdfPortService().loadById(request.getOdfportId());
		if (odfport != null) {
			odfport.setAtbName(request.getAtbName());
			odfport.setAtbSize(request.getAtbSize());
			odfport.setAtbLongitude(request.getAtbLongitude());
			odfport.setAtbLatitude(request.getAtbLatitude());
			UcmdbServiceProvider.getInstance().getOdfPortService().updateOdfMagazinePorts(Arrays.asList(odfport),
					versionId);

		}
	}

	@Override
	public List<TransferredOspConnection> getTransferedOspConnectionsByNode1OrNode2(String versionName, String nodeId)
			throws UcmdbException {
		String versionId = getVersionId(versionName);
		try {
			return UcmdbServiceProvider.getInstance().getOspConnectionService()
					.getTransferedOspConnectionsByNode1OrNode2(versionId, nodeId);
		} catch (Exception e) {
			LOG.error(e.getMessage(), e);
			throw e;
		}

	}

	@Override
	public List<LightCustomerExtended> getActiveLightCustomersExtended() throws UcmdbException {
		List<LightCustomerExtended> lightExtendedCustomers = new ArrayList<LightCustomerExtended>();
		List<Customer> customers = UcmdbServiceProvider.getInstance().getCustomerService().getActiveCustomers();
		for (Customer customer : customers) {
			lightExtendedCustomers.add(LightCustomerExtended.toLightCustomerExtended(customer));
		}
		return lightExtendedCustomers;
	}

	@Override
	public TransferredMplsDetails saveMplsDetailsTO(String userName, String versionName,
			TransferredMplsDetails mplsDetailsTO) throws UcmdbException {
		try {
			if (mplsDetailsTO == null)
				throw new UcmdbException(
						UcmdbI18nManager.getTextParam("general.exception.missing.input", "mplsDetailsTO"));

			if (versionName == null)
				throw new UcmdbException(
						UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionName"));
			String versionId = getVersionId(versionName);
//			setUser(userName, versionId);
			mplsDetailsTO.setVersionId(versionId);
			UcmdbServiceProvider.getInstance().getMplsDetailsService().saveMplsDetailsTO(mplsDetailsTO);

			return mplsDetailsTO;
		} catch (Exception e) {
			LOG.error(e.getMessage(), e);
			throw e;
		}
	}

	@Override
	public void updateMdfAdditionalInfos(String versionName, String mdfObjectId, String info) throws UcmdbException {
		String versionId = getVersionId(versionName);

		UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().updateMdfAdditionalInfos(versionId,
				mdfObjectId, info);

	}

	@Override
	public List<LightSubscriber> getLightSubscribers(Subscriber filter, String versionName) throws UcmdbException {

		if (filter == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "filter"));

		if (versionName == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionName"));

		String versionId = getVersionId(versionName);

		List<LightSubscriber> result = new ArrayList<>();
		try {
			result = UcmdbServiceProvider.getInstance().getSubscriberService().getLightSubscribers(filter, versionId);
		} catch (Exception e) {
			LOG.error(e.getMessage(), e);
			throw e;
		}
		return result;
	}

	@Override
	public List<TransferredServiceTrail> getTransferredServiceTrailsBySubscriberNo(String subscriberNo,
			String versionName) throws UcmdbException {
		return UcmdbServiceProvider.getInstance().getServiceTrailService()
				.getTransferredServiceTrailListBySubscriberNos(Arrays.asList(subscriberNo), versionName);

	}

	@Override
	public CustomNeDetails getHQ(String customerName, Double hqLat, Double hqLong, String versionName)
			throws UcmdbException {
		String id = UcmdbServiceProvider.getInstance().getCustomerService().getCustomerIdByName(customerName);
		String versionId = getVersionId(versionName);
//		setUser(null, versionId);
		if (id != null && !id.isEmpty() && versionId != null && !versionId.isEmpty()) {
			List<TransferredHqCeRelation> hqCeRelations = UcmdbServiceProvider.getInstance().getHqCeRelationService()
					.getHqCeRelationByHqCustomerId(id, versionId);
			return hqCeRelations.isEmpty() ? null : hqCeRelations.get(0).getHqNe();
		}
		return null;
	}

	@Override
	public double getDistanceToExc(String exc, String objectId, PossibleNodeType nodeType, String versionName)
			throws UcmdbException {
		String versionId = getVersionId(versionName);
//		setUser(null, versionId);
		return UcmdbServiceProvider.getInstance().getExchangeService().getDistanceToExc(exc, objectId, nodeType,
				versionId);
	}

	@Override
	public CustomNeDetails getSubscriberCE(String subscriberNumber, String versionName) throws UcmdbException {
		LOG.info("The received version is : " + versionName);
		String versionId = getVersionId(versionName);
//		setUser(null, versionId);
		return UcmdbServiceProvider.getInstance().getVersionService().getSubscriberCE(subscriberNumber, versionId);
	}

	@Override
	public Boolean subscriberExists(String subscriberNo) throws UcmdbException {
		try {
//			setUser(null, null);
			return UcmdbServiceProvider.getInstance().getSubscriberService().subscriberExists(subscriberNo);
		} catch (Exception e) {
			LOG.error(UcmdbI18nManager.getTextParam("general.exception.error.loading", "Subscriber") + e.getMessage(),
					e);
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.error.loading", "Subscriber") + e.getMessage());
		}
	}

	@Override
	public List<LightServiceTrail> getLightServiceTrailBySubscriberNo(String subscriberNo, String versionName)
			throws UcmdbException {

		try {
			String versionId = getVersionId(versionName);
//			setUser(null, versionId);
			List<LightServiceTrail> result = new ArrayList<>();
			String subscriberId = UcmdbServiceProvider.getInstance().getSubscriberService()
					._getSubscriberId(subscriberNo);
			List<ServiceTrail> serviceTrails = UcmdbServiceProvider.getInstance().getServiceTrailService()
					.getServiceTrails(subscriberId, versionId);

			if (serviceTrails != null && !serviceTrails.isEmpty())
				result = UcmdbServiceProvider.getInstance().getServiceTrailService()
						.convertToLightServiceTrails(versionId, serviceTrails);

			return result;
		} catch (Exception e) {
			LOG.error(UcmdbI18nManager.getTextParam("general.exception.error.loading", "Trails") + e.getMessage(), e);
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.error.loading", "Trails") + e.getMessage());
		}

	}

	@Override
	public Mdf createMdf(String id, String name, String siteObjectId, String parentId, OspParentType parentType,
			String versionName, CopperDistributionFrameType mdftype, String userName, String workArea,
			LocalDateTime work, String workBy, String code, String exchange, String status, String code2)
			throws UcmdbException {
		String versionId = null;
		try {
			versionId = getVersionId(versionName);
		} catch (Exception e1) {
			LOG.error(e1.getMessage(), e1);

		}
//		setUser(userName, versionId);
		NetStatus mdfStatus = null;
		if (status != null && !status.isEmpty())
			try {
				mdfStatus = getNetStatusByName(status);
			} catch (Exception e) {
				e.printStackTrace();
			}
		List<NepStatusAttribute> attributes = mdfStatus != null
				? UcmdbServiceProvider.getInstance().getNepStatusAttributeService()
						.getNepStatusAttributesByElementTypeAndNetStatus(PointElementType.MDF, mdfStatus.toString())
				: new ArrayList<>();
		return UcmdbServiceProvider.getInstance().getMdfService().createMdf(id, name, siteObjectId, parentId,
				parentType, versionId, false, mdftype.getId(), userName, workArea, work, workBy, code, exchange,
				attributes != null && !attributes.isEmpty() ? mdfStatus : null, code2);
	}

	@Override
	public boolean isExchangeNearby(Double siteLat, Double siteLong, Double maxDistanceInMeters, String utmZone,
			String systemCoordinates, String versionName) throws UcmdbException {
		try {
			String versionId = getVersionId(versionName);
//			setUser(null, versionId);
			return UcmdbServiceProvider.getInstance().getExchangeService().isExchangeNearby(siteLat, siteLong,
					maxDistanceInMeters, utmZone, systemCoordinates, versionId);
		} catch (Exception e) {
			LOG.error(e.getMessage(), e);
		}
		return false;

	}

	@Override
	public List<APFeasibiltyResult> checkGponTrailFeasibility(Double siteLat, Double siteLong,
			Double maxApDistanceInMeters, String serviceTypeName, Integer numberOfTrails,
			List<LightServiceTrail> reservedServiceTrailList, String versionName) throws UcmdbException {

		try {
			String versionId = getVersionId(versionName);
//			setUser(null, versionId);
			ServiceTypeConfiguration serviceType = UcmdbServiceProvider.getInstance()
					.getServiceTypeConfigurationService().getServiceType(serviceTypeName);

			return UcmdbServiceProvider.getInstance().getServiceTrailService().checkNewActivationGponTrailFeasibility(
					siteLat, siteLong, maxApDistanceInMeters, serviceType, reservedServiceTrailList, numberOfTrails,
					versionId);
		} catch (Exception e) {
			LOG.error(e.getMessage(), e);
			throw e;
		}
	}

	@Override
	public List<IPCoreResult> getIPCoreRoute(List<String> siteIds, String versionName) throws UcmdbException {
		String versionId = getVersionId(versionName);
//		setUser(null, versionId);
		return UcmdbServiceProvider.getInstance().getRouterService().getIPCoreRoute(siteIds, versionId);
	}

	@Override
	public List<LightServiceAccount> getActiveLightServiceAccounts(String versionName, String customerId)
			throws UcmdbException {
		if (customerId == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "customerId"));

		if (versionName == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionName"));

		try {
			return UcmdbServiceProvider.getInstance().getServiceAccountService()
					.getActiveLightServiceAccounts(customerId);
		} catch (Exception e) {

			LOG.error(e.getMessage(), e);
			throw e;
		}
	}

	@Override
	public List<TransferredOspConnection> getPossibleOspConnections(PossibleNodeType nodeType, String node1Name,
			PossibleNodeType node2Type, String node2Name, String versionName, ServiceType serviceType, Integer order)
			throws UcmdbException {
		try {
			String versionId = getVersionId(versionName);

			if (nodeType == null)
				throw new UcmdbException(
						UcmdbI18nManager.getTextParam("general.exception.missing.input", "Node 1 Type"));
			if (node1Name == null || node1Name.trim().isEmpty())

				throw new UcmdbException(
						UcmdbI18nManager.getTextParam("general.exception.missing.input", "Node 1 Name"));

			if (node2Type == null)
				throw new UcmdbException(
						UcmdbI18nManager.getTextParam("general.exception.missing.input", "Node 2 Type"));

			if (node2Name == null || node2Name.trim().isEmpty())
				throw new UcmdbException(
						UcmdbI18nManager.getTextParam("general.exception.missing.input", "Node 2 Name"));

//			setUser(null, versionId);
			InvNetworkElement node1 = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
					.findNodeByVersionIdAndNodeTypeAndName(versionId, nodeType, node1Name);

			if (node1 == null)
				throw new UcmdbException("There is no " + nodeType + " with the name " + node1Name);

			InvNetworkElement node2 = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
					.findNodeByVersionIdAndNodeTypeAndName(versionId, node2Type, node2Name);

			if (node2 == null)
				throw new UcmdbException("There is no " + nodeType + " with the name " + node1Name);

			List<OspConnection> connections = UcmdbServiceProvider.getInstance().getOspConnectionService()
					.getFreeOspConnectionBetweenNodes(versionId, nodeType, node1.getId(), node2Type, node2.getId());
			if (connections != null)
				return UcmdbServiceProvider.getInstance().getOspConnectionService()
						.convertToTransferredOspConnection(serviceType, order, versionId, connections);
			else
				return new ArrayList<>();

		} catch (Exception e) {
			LOG.error(e.getMessage(), e);
			throw e;
		}
	}

	@Override
	public List<MwGEFeasibilityResult> checkExsitingMWorGENetwork(String subscriberNo, Double bandWith, String nodeId,
			String nodeType, String versionName) throws UcmdbException {
		String versionId = getVersionId(versionName);
//		setUser(null, versionId);		
		return UcmdbServiceProvider.getInstance().getMplsDetailsService().checkExsitingMWorGENetwork(subscriberNo,
				bandWith, nodeId, nodeType, versionId);
	}

	@Override
	public List<MwGEFeasibilityResult> checkExsitingMWorGENetwork(Double siteLat, Double siteLong, String customerName,
			Double maxDistanceInMeters, Double bandWith, Double nbLines, Double nbChannels, String versionName)
			throws UcmdbException {
		String versionId = getVersionId(versionName);
//		setUser(null, versionId);		
		return UcmdbServiceProvider.getInstance().getMplsDetailsService().checkExsitingMWorGENetwork(siteLat, siteLong,
				customerName, maxDistanceInMeters, bandWith, nbLines, nbChannels, versionId);
	}

	@Override
	public Odf createOdf(String id, String name, String siteObjectId, OdfType odfType, String parentId,
			OspParentType parentType, String versionName, String userName, String workArea, Date work, String workBy,
			String code, String code2, String exchange, String status, String address, String address2)
			throws UcmdbException {
		String versionId = null;
		Odf odf = null;

//		setUser(userName, versionId);
		try {

			versionId = getVersionId(versionName);
			odf = UcmdbServiceProvider.getInstance().getOdfService().createOdf(id, name, siteObjectId,
					odfType != null ? odfType.toString() : null, parentId, parentType, false, userName, workArea, work,
					workBy, code, code2, exchange, getNetStatus(status), versionId);

			InvFiberDistributionFrame invFiberDistributionFrame = new InvFiberDistributionFrame();
			UcmdbServiceProvider.getInstance().getOdfService().editOdf(
					invFiberDistributionFrame.toInvFiberDistributionFrame(odf), versionId, address, address2, false);
		} catch (Exception e) {
			LOG.error(e.getMessage(), e);
		}

		return odf;

	}

	@Override
	public Mdf editMdf(String id, String[] data, String versionName, String status, String userName)
			throws UcmdbException {
		String versionId = null;
		try {
			versionId = getVersionId(versionName);
		} catch (UcmdbException e1) {
			LOG.error(e1.getMessage(), e1);
		}
//		setUser(userName, versionId);
		return UcmdbServiceProvider.getInstance().getMdfService().editMdf(id, data, false, versionId,
				getNetStatus(status), null);
	}

	private NetStatus getNetStatus(String status) {
		try {
			NetStatus netStatus = UcmdbServiceProvider.getInstance().getNetStatusService().findNetStatusByName(status);
			if (netStatus == null)
				LOG.error("Net Status '" + status + "' not found!");
			return netStatus;
		} catch (Exception e) {
			LOG.error(e.getMessage(), e);
			return null;
		}
	}
	
	@Override
	public void saveOrUpdateOspConnection(SaveOrUpdateOspConnectionDtoRequest request) throws UcmdbException {
		String versionId =getVersionId(request.getVersionName());
	UcmdbServiceProvider.getInstance().getOspConnectionService().saveOrUpdateOspConnection(request.getPort1(), request.getPort2(),
		request.getNetStatus(), request.getElement1Type(), request.getElement1End(),
		request.getElement2Type(), request.getElement2End(), request.getInfo(), request.getNode1Id(),
		request.getNode2Id(), request.getVersionName(), request.getExistingOspConnection(),versionId);
		
	}
	
	@Override
	public String getAdditionalInfoValue(String elementId, String attribute, String userName, String versionName) throws UcmdbException {
		String result = null;
		try {
			String versionId = getVersionId(versionName);
//			setUser(userName, versionId);
			ElementAdditionalInfo element = UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().getAdditionalInfoByAttributeByElementId(elementId, attribute, versionId);
			if(element!=null && element.getValue()!=null) return  element.getValue();
		} catch (UcmdbException e) {
			LOG.error(e.getMessage(), e);
		}
		return result;
	}
	
	@Override
	public Map<String, String> getAdditionalInfoAttributeValueByElementId(String attributeName, String userName,  String versionName)throws UcmdbException {
		try {
			String versionId = getVersionId(versionName);
//			setUser(userName, versionId);
			return UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().getAdditionalInfoAttributeValueByElementId(attributeName, versionId);

		} catch (UcmdbException e) {
			LOG.error(e.getMessage(), e);
		}
		return null;
	}
	
	
	@Override
	public List<IPCoreResult> getRoutersRoute(List<String> siteIds, Set<String> pesObjectId, String versionName)
			throws UcmdbException {
		return UcmdbServiceProvider.getInstance().getRouterService().getRoutersRoute(siteIds, pesObjectId, versionName);
	}

	
	@Override
	public String getTid(String nodeId, String nodeName, String subno, String activePortKey, String versionName) throws UcmdbException{

		String versionId =getVersionId(versionName);  
			return UcmdbServiceProvider.getInstance().getInvNetworkElementService().getTid(nodeId, nodeName, subno,activePortKey, versionId);
 
	}

}
