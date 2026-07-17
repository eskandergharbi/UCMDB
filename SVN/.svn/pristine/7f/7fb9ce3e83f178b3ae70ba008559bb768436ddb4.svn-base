package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ForkJoinPool;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bilgi.geokit.kernel.coordsys.GKCoordSysWarehouse;
import com.bilgi.geokit.kernel.coordsys.model.GKICoordinateSystem;
import com.bilgi.geokit.kernel.feature.geom.GKPoint;
import com.bilgi.geokit.kernel.util.GKDistance;
import com.mobinets.nep.client.backend.support.EnvironmentUtil;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.dto.CutoverInput;
import com.nettom.ace.ucmdb.domain.dto.ServiceTrailInput;
import com.nettom.ace.ucmdb.domain.dto.TransferredOspConnection;
import com.nettom.ace.ucmdb.domain.dto.TransferredServiceTrail;
import com.nettom.ace.ucmdb.domain.dto.TransferredServiceTrailHop;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.NepStatusAttribute;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.StatusAttributeSubNetStatusRelation;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.BoardType;
import com.nettom.ace.ucmdb.domain.model.catalog.CopperDistributionFrameType;
import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.TransferredServiceTypeConfiguration;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.CustomerServiceNeRelationStatus;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.QSubscriber;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.Request;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceTechnology;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceType;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.Subscriber;
import com.nettom.ace.ucmdb.domain.model.dwdm.ActivePort;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperDistributionCategoryType;
import com.nettom.ace.ucmdb.domain.model.dwdm.FiberDistributionCategoryType;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement.OspConnectionNodeType;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspPort;
import com.nettom.ace.ucmdb.domain.model.dwdm.QOspConnection;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.Exchange;
import com.nettom.ace.ucmdb.domain.model.network.MDU;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.MultiTechnologyAccess;
import com.nettom.ace.ucmdb.domain.model.network.ONT;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.OpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.network.QMdf;
import com.nettom.ace.ucmdb.domain.model.network.QOdf;
import com.nettom.ace.ucmdb.domain.model.network.QServiceTrail;
import com.nettom.ace.ucmdb.domain.model.network.QServiceTrailHop;
import com.nettom.ace.ucmdb.domain.model.network.ServiceTrail;
import com.nettom.ace.ucmdb.domain.model.network.ServiceTrailHop;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.odf.OdfPort;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.Command;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.CommandInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.Parameter;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.ParameterInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QParameter;
import com.nettom.ace.ucmdb.domain.model.service.model.APFeasibiltyResult;
import com.nettom.ace.ucmdb.domain.model.serviceType.LightServiceTrail;
import com.nettom.ace.ucmdb.domain.model.serviceType.LightServiceTrailHop;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.ServiceTypeConfiguration;
import com.nettom.ace.ucmdb.domain.model.view.dwdm.InvOspConnection;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.repository.version.ServiceTrailRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.CopperDistributionFrameTypeService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
@Service
public class ServiceTrailService extends UcmdbGenericEntityService<ServiceTrail,String,ServiceTrailRepository>{
	private static final Log log = LogFactory.getLog(ServiceTrailService.class);
	@Autowired
	private ServiceTrailHopService trailHopService;
	
public List<ServiceTrail> getServiceTrailsByNode(String nodeId, String versionId) throws UcmdbException {
		
		
		Collection<OspConnection> ospConnections = versionService.getOspConnectionByNode1OrNode2( nodeId,versionId);
		if(ospConnections != null && ospConnections.size() > 0)
		{
			
			List<ServiceTrailHop> serviceTrailHops = trailHopService.findByOspConnectionIdAndVersionId(nodeId,versionId);
			if(serviceTrailHops != null && serviceTrailHops.size() > 0)
			{
				
				List<ServiceTrail> serviceTrails = getServiceTrailsByIdAndVersionId(nodeId,versionId);
				return serviceTrails != null && serviceTrailHops.size() > 0 ? serviceTrails : new ArrayList<>();
			}
		}
		
		return new ArrayList<>();
	}

	public List<ServiceTrail> getServiceTrailsByIdAndVersionId(String id, String versionId){
		return getRepository().getServiceTrailsByIdAndVersionId(id,versionId);
	}
	
	public Set<String> getSubscriberIdsByServiceTrails( List<ServiceTrail> serviceTrails,String versionId) {
		if(serviceTrails != null && serviceTrails.size() > 0)
		{
			Set<String> subscriberIds = serviceTrails.stream().filter(o -> o.getSubscriber() != null).map(o -> o.getSubscriber()).collect(Collectors.toSet());
			return subscriberIds;
		}
		return new HashSet<>();
	}

	public List<ServiceTrail> getServiceTrails( String subscriberId, String woNo,String versionId) throws UcmdbException {
		List<ServiceTrail> trails = findAnyMatching( QServiceTrail.serviceTrail.subscriber
		        .isNotNull().and(QServiceTrail.serviceTrail.subscriber.eq(subscriberId).and(QServiceTrail.serviceTrail.woNo.isNotNull().and(QServiceTrail.serviceTrail.woNo.eq(woNo))))
		        .and(QServiceTrail.serviceTrail.versionId.eq(versionId))).stream().collect(Collectors.toList());
	/*	for (ServiceTrail serviceTrail : trails)
		{
			serviceTrail.setHops(_setServiceTrailHopProxyAttributes(serviceTrail.getHops()));
			serviceTrail.setSubscriber(_setSubscriberProxyAttributes(serviceTrail.getSubscriber()));
		}*/
		return trails;
	}

	public void saveCutoverData( String newExchange,CutoverInput input,String versionId) throws Exception {
		try
		{
			Subscriber subscriber = UcmdbServiceProvider.getInstance().getSubscriberService()
					.findAnyMatching(QSubscriber.subscriber.subscribreNumber.in(input.getSubscriberNumber())).stream().findFirst().orElse(null);
			
		List<TransferredServiceTrail> oldTrails = getServiceTrailBySubscriberId(subscriber.getId(), versionId);
			if(oldTrails == null || oldTrails.isEmpty())
				throw new Exception("No Trails Found for Subscriber : " + input.getSubscriberNumber());
			ServiceTrailInput trailInput =getServiceTrailInput(subscriber.getServiceTechnology(), oldTrails);
			String oldExchange = oldTrails.get(0).getExchange();
			String oldCabinet = trailInput.getCabinetCode();
			List<String> newCabinets =  UcmdbServiceProvider.getInstance().getMdfService().getCabinetByExchange(newExchange, versionId);
			String errorMessage = null;
			ArrayList<CutoverInput> inputs = new ArrayList<CutoverInput>();
			inputs.add(input);
			for (String newCabinet : newCabinets)
			{
				try {					
					 runCutover( oldExchange, oldCabinet,newExchange, newCabinet,  inputs,versionId);
					errorMessage = null;
					break;
				}catch(Exception e) {
					errorMessage = e.getMessage();
				}
			}
			
			if(errorMessage!=null)
				throw new Exception(errorMessage);
		}
		catch(Exception e)
		{
			throw e;
		}
	}
	
	public void runCutover( String oldExchange, String oldCabinet, String newExchange, String newCabinet, List<CutoverInput> inputs,String versionId) throws UcmdbException {
		
		for (CutoverInput input : inputs)
		{
			Subscriber subscriber =
					UcmdbServiceProvider.getInstance().getSubscriberService().
					findAnyMatching(QSubscriber.subscriber.subscribreNumber.equalsIgnoreCase(input.getSubscriberNumber())).stream().findFirst().orElse(null);
			if(subscriber==null)
				continue;
			List<TransferredServiceTrail> trails =  geTransferredServiceTrailsBySubscriberId( subscriber.getId(),versionId);
			Map<String, List<TransferredServiceTrail>> trailMap = new HashMap<>();
			trailMap.put(subscriber.toString(), trails);
		}
		
		Map<String, List<ServiceTrail>> map = cutover( oldExchange, newExchange, oldCabinet, newCabinet, inputs,versionId);

		if(map != null && !map.isEmpty())
		{
			for(Entry<String, List<ServiceTrail>> e : map.entrySet())
				saveOrUpdateServiceTrailsForSubscriber( e.getKey(), e.getValue(),true,versionId);
		}
	}

	public List<TransferredServiceTrail> geTransferredServiceTrailsBySubscriberId( String subscriberId,String versionId) throws UcmdbException {
		return convertToTransferredServiceTrails( getServiceTrails( subscriberId,versionId),versionId);
	}
	
	public List<ServiceTrail> getServiceTrails( String subscriberId,String versionId) throws UcmdbException {
		List<ServiceTrail> trails = findAnyMatching(QServiceTrail.serviceTrail.versionId.eq(versionId).and(
		        QServiceTrail.serviceTrail.subscriber.isNotNull().and(QServiceTrail.serviceTrail.subscriber.eq(subscriberId))));
		
		
		return trails;
	}

public List<ServiceTrail> saveOrUpdateServiceTrailsForSubscriber( String subscriberId, List<ServiceTrail> serviceTrails, boolean override,String versionId) throws UcmdbException {
		
		if(versionId == null || versionId.isEmpty())
			throw new UcmdbException( UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "versionId"));
		
		if(serviceTrails == null || serviceTrails.isEmpty())
			throw new UcmdbException( UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "serviceTrails"));
		
		if(subscriberId == null || subscriberId.isEmpty())
			throw new UcmdbException( UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "subscriberId"));
		
		Subscriber subscriber = UcmdbServiceProvider.getInstance().getSubscriberService().loadById(subscriberId);
		
		if(subscriber == null)
			throw new UcmdbException( UcmdbI18nManager.getTextParam("Subscriber not found"));
		
		log.info("Start Execution saveOrUpdateServiceTrailsForSubscriber : "+ subscriber.getSubscribreNumber());
		
		List<ServiceTrail> oldTrails = getServiceTrails( subscriberId,versionId);
		log.info("Old Trails : " +(oldTrails!=null? oldTrails.size():0));
		
		/*for (ServiceTrail serviceTrail : oldTrails)
		{
			log.info("Old Trail : " + (serviceTrail.getTrailLabel()!=null? serviceTrail.getTrailLabel() :serviceTrail.getServiceType()) + "Has " + (serviceTrail.getHops()!=null?serviceTrail.getHops().size():0 ) +" Hops");
		}
		*/
		Map<String, ServiceTrail> oldTrailsByKey = new HashMap<>();
		
		if(oldTrails != null && !oldTrails.isEmpty())
		{
			if(override)
			{
				log.info("Overriding trails: Start executing delete trails for subscriber : " + subscriber.getSubscribreNumber());
				deleteServiceTrails(oldTrails);
				log.info("Overriding trails: End executing delete trails for subscriber : " + subscriber.getSubscribreNumber());

			}
			else
			{
				for (ServiceTrail serviceTrail : oldTrails)
					oldTrailsByKey.put(serviceTrail.getTrailLabel() + "_" + serviceTrail.getServiceType(), serviceTrail);
				
			}
		}
		
		Set<OspConnection> connections = new HashSet<>();
		
		for (ServiceTrail trail : serviceTrails)
		{
			log.info("Start validating trail" + ( trail.getTrailLabel()!=null? trail.getTrailLabel(): trail.getServiceType()));
			validateTrail(trail);
			log.info("End validating trail" + ( trail.getTrailLabel()!=null? trail.getTrailLabel(): trail.getServiceType()));

			String key = trail.getTrailLabel() + "_" + trail.getServiceType();
			if(oldTrailsByKey.containsKey(key))
			{
				log.info("Start Deleting old trail with key : " + key);
				deleteServiceTrails(Arrays.asList(oldTrailsByKey.get(key)));
				log.info("End Deleting old trail with key : " + key);
				
			}
			trail.setId(getIdStatic());
			trail.setVersionId(versionId);
			trail.setFollowedAttributes(AuthenticationUtils.getUserName(),LocalDateTime.now());
			trail.setSubscriber(subscriber.getId());
			List<ServiceTrailHop> hops = UcmdbServiceProvider.getInstance().getServiceTrailHopService()
					.findAnyMatching(QServiceTrailHop.serviceTrailHop.serviceTrailId.eq(trail.getId()));
		
			for (ServiceTrailHop hop : hops)
			{
				hop.setId(getIdStatic());
				hop.setVersionId(versionId);
				hop.setFollowedAttributes(AuthenticationUtils.getUserName(),LocalDateTime.now());
				hop.setServiceTrailId(trail.getId());
				connections.add(UcmdbServiceProvider.getInstance().getOspConnectionService().loadById(hop.getOspConnectionId()));
			}
			subscriber.setStatus(trail.getStatus());
			
		}
		
		log.info("Start Saving trails : " + (serviceTrails!=null? serviceTrails.size():0) + " For subscriber " + subscriber.getSubscribreNumber());
	/*	for (ServiceTrail trail : serviceTrails)
		{
			log.info("Trail : " + (trail.getTrailLabel()!=null? trail.getTrailLabel() :trail.getServiceType()) + " Has " + (trail.getHops()!=null?trail.getHops().size():0 ) +" Hops");
		}
		*/
		List<ServiceTrail> result = saveAll( serviceTrails);
		log.info("End Saving trails : " + (serviceTrails!=null? serviceTrails.size():0) + " For subscriber " + subscriber.getSubscribreNumber());
	/*	
		for (ServiceTrail trail : result)
		{
			log.info("Saved Trail : " + (trail.getTrailLabel()!=null? trail.getTrailLabel() :trail.getServiceType()) + " Has " + (trail.getHops()!=null?trail.getHops().size():0 ) +" Hops");
		}
*/
		if(CustomerServiceNeRelationStatus.reserved.equals(subscriber.getStatus()))
			
			subscriber.setNetStatus(UcmdbServiceProvider.getInstance().getNetStatusService().
					findByNepStatusAttributeElementTypeAndName(PointElementType.Customer,Subscriber.PENDING_INSTALLATION_STATUS).getId());
		else if(CustomerServiceNeRelationStatus.allocated.equals(subscriber.getStatus()))
			subscriber.setNetStatus(UcmdbServiceProvider.getInstance().getNetStatusService().
					findByNepStatusAttributeElementTypeAndName(PointElementType.Customer,Subscriber.ACTIVE_STATUS).getId() 
					 );
		
		UcmdbServiceProvider.getInstance().getSubscriberService().save(subscriber);
		NetStatus status = UcmdbServiceProvider.getInstance().getNetStatusService().
				findByNepStatusAttributeElementTypeAndName(PointElementType.Pair,subscriber.getStatus().getPairStatus());
			 
		
		for (OspConnection connection : connections)
		{
			NetStatus status_ = UcmdbServiceProvider.getInstance().getNetStatusService().loadById(connection.getNetStatus());
			if(connection.getNetStatus() != null && status_.getName() != null && status_.getName().equalsIgnoreCase(OspConnection.WORKING))
			{
				connection.setVersionId(versionId);
				UcmdbServiceProvider.getInstance().getOspConnectionService().saveOspConnection(connection);
				continue;
			}
			
			if(status != null)
			{
				connection.setNetStatus(status.getId());
				connection.setVersionId(versionId);
				UcmdbServiceProvider.getInstance().getOspConnectionService().saveOspConnection(connection);
			}
			
			if(OspConnectionNodeType.MdfPort.equals(connection.getElement1Type()))
			{
				UcmdbServiceProvider.getInstance().getMdfService().autocreateBswByMdfPortId( connection.getElement1Id(),versionId);
			}
			
			if(OspConnectionNodeType.MdfPort.equals(connection.getElement2Type()))
			{
				UcmdbServiceProvider.getInstance().getMdfService().autocreateBswByMdfPortId( connection.getElement2Id(),versionId);
			}
			
		}
		
		_setSubscriberExchanges(serviceTrails, subscriber, versionId);
		return result;
	}

private void _setSubscriberExchanges(List<ServiceTrail> serviceTrails, Subscriber subscriber, String versionId) {
	
	try
	{
		List<String> exchangeCodes = deduceExchangeCode(serviceTrails, versionId);
		
		if(!exchangeCodes.isEmpty())
		{
			subscriber.setExchange1(exchangeCodes.get(0));
			if(exchangeCodes.size() > 1)
				subscriber.setExchange2(exchangeCodes.get(1));
			
			UcmdbServiceProvider.getInstance().getSubscriberService().save(subscriber);
		}
		
	}
	catch(Exception e)
	{
		log.error(e.getMessage(), e);
	}
}

private List<String> deduceExchangeCode(List<ServiceTrail> serviceTrails, String versionId) {
	List<String> exchangeCodes = new ArrayList<>();
	for (ServiceTrail serviceTrail : serviceTrails)
	{
		List<ServiceTrailHop> hops_ = UcmdbServiceProvider.getInstance().getServiceTrailHopService()
				.findAnyMatching(QServiceTrailHop.serviceTrailHop.serviceTrailId.eq(serviceTrail.getId()));
		for (ServiceTrailHop hop : hops_)
		{
			OspConnection trailConnection = UcmdbServiceProvider.getInstance().getOspConnectionService()
					.loadById(hop.getOspConnectionId());
			
			if(trailConnection != null)
			{
				String nodeId = null;
				if(OspConnectionNodeType.NodeInterface.equals(trailConnection.getElement1Type()))
					nodeId = trailConnection.getNodeId();
				else if(OspConnectionNodeType.NodeInterface.equals(trailConnection.getElement2Type()))
					nodeId = trailConnection.getNode2Id();
				
				if(nodeId != null && !nodeId.isEmpty())
				{
					InvNetworkElement node =UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(nodeId);
					if(node != null)
					{
						if(PossibleNodeType.MultiTechnologyAccess.equals(node.getNodeType()))
						{
							MultiTechnologyAccess msan =UcmdbServiceProvider.getInstance().getMultiTechnologyAccessService().loadById(nodeId);
							if(msan != null && !exchangeCodes.contains(msan.getExchangeCode()) && msan.getExchangeCode() != null && !msan.getExchangeCode().isEmpty())
								exchangeCodes.add(msan.getExchangeCode());
						}
						else if(PossibleNodeType.MDU.equals(node.getNodeType()))
						{
							MDU mdu = UcmdbServiceProvider.getInstance().getMduService().loadById(nodeId);
							if(mdu != null && !exchangeCodes.contains(mdu.getExchangeCode()) && mdu.getExchangeCode() != null && !mdu.getExchangeCode().isEmpty())
								exchangeCodes.add(mdu.getExchangeCode());
						}
						else if(PossibleNodeType.ONT.equals(node.getNodeType()))
						{
							ONT ont = UcmdbServiceProvider.getInstance().getOntService().loadById(nodeId);
							if(ont != null && !exchangeCodes.contains(ont.getExchangeCode()) && ont.getExchangeCode() != null && !ont.getExchangeCode().isEmpty())
								exchangeCodes.add(ont.getExchangeCode());
						}
					}
				}
			}
		}
		if(!exchangeCodes.isEmpty())
			break;
	}
	return exchangeCodes;
}

	private ServiceTrailInput getServiceTrailInput(ServiceTechnology serviceTechnology,
			List<TransferredServiceTrail> trails) {
	
			ServiceTrailInput result = new ServiceTrailInput();
			
			
		 TransferredServiceTrail.sort(trails);
		 Set<String> activeNodeId = new HashSet<>();
		 Map<ServiceType, String> boardType = new HashMap<>();
			for(TransferredServiceTrail oldTrail : trails)
			{
				
				result.setExchangeId(oldTrail.getExchange());
				result.setExchangeBId(oldTrail.getExchange2());
				result.getClassesOfService().add(oldTrail.getServiceType());
				result.setTid(oldTrail.getTid());
				if(oldTrail.getRequest() != null)
				{
					result.setRequestNo(oldTrail.getRequest().getRequestNo());
					result.setRequestType(oldTrail.getRequest().getServiceType());
					result.setTag(oldTrail.getRequest().getTag());
				}
				
				for(TransferredServiceTrailHop hop : oldTrail.getHops())
				{
					if(hop.getOspConnection() == null)
						continue;
					
					int order = -1;
					if(hop.getOrder() != null)
						order = hop.getOrder().intValue();
					
					String dpId = null;
					String dpCode = null;
					String cabinetId = null;
					String cabinetCode = null;
					String atbId = null;
					String ftpCode = null;
					OdfPort apPort  = null;
					String apPortKey = null;
					OdfPort odfPrimaryPort = null;
					OdfPort odfSecondaryPort = null;
					NodeInterfaceBean odfFdhPort = null;
					NodeInterfaceBean fdhApPort = null;
					String odfCode = null;
					
					
					if(hop.getOspConnection().getNode1Type().equals(PossibleNodeType.Optical_Splitter) && FiberDistributionCategoryType.AP.toString().equals(hop.getOspConnection().getNode2TypeCategory()))
					{
						dpId = hop.getOspConnection().getNode2ObjectId();
						dpCode = hop.getOspConnection().getNode2Code();
						apPort = UcmdbServiceProvider.getInstance().getOdfPortService().loadById(hop.getOspConnection().getOspConnection().getElement2Id());
						apPortKey = hop.getOspConnection().getPort2Key();
						ftpCode = hop.getOspConnection().getFtp();
						atbId = hop.getOspConnection().getAtbName();
						cabinetId = hop.getOspConnection().getNode1ObjectId();
						cabinetCode = hop.getOspConnection().getNode1Code();
						InvNetworkElement fdh = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById( hop.getOspConnection().getOspConnection().getNodeId());
						if(fdh.getExchangeCode()!=null && !fdh.getExchangeCode().equals(result.getExchangeId()))
							result.setExchangeId(fdh.getExchangeCode());
						fdhApPort = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
								.getNodeInterfaceByKey(fdh, hop.getOspConnection().getPort1Key());
					}
					
					if(hop.getOspConnection().getNode1Type().equals(PossibleNodeType.Optical_Splitter) && FiberDistributionCategoryType.ODF.toString().equals(hop.getOspConnection().getNode2TypeCategory()))
					{
						odfSecondaryPort =UcmdbServiceProvider.getInstance().getOdfPortService().loadById(hop.getOspConnection().getOspConnection().getElement2Id());
						InvNetworkElement fdh = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(hop.getOspConnection().getOspConnection().getNodeId());
						odfFdhPort = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
								.getNodeInterfaceByKey(fdh, hop.getOspConnection().getPort1Key());
						odfCode = hop.getOspConnection().getNode2Code();
					}
					
					if(hop.getOspConnection().getNode2Type().equals(PossibleNodeType.Optical_Splitter) && FiberDistributionCategoryType.AP.toString().equals(hop.getOspConnection().getNode1TypeCategory()))
					{
						dpId = hop.getOspConnection().getNode1ObjectId();
						dpCode = hop.getOspConnection().getNode1Code();
						apPort = UcmdbServiceProvider.getInstance().getOdfPortService().loadById(hop.getOspConnection().getOspConnection().getElement1Id());
						apPortKey = hop.getOspConnection().getPort1Key();
						ftpCode = hop.getOspConnection().getFtp();
						atbId = hop.getOspConnection().getAtbName();
						cabinetId = hop.getOspConnection().getNode2ObjectId();
						cabinetCode = hop.getOspConnection().getNode2Code();
						InvNetworkElement fdh =  UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(hop.getOspConnection().getOspConnection().getNode2Id());
						if(fdh.getExchangeCode()!=null && !fdh.getExchangeCode().equals(result.getExchangeId()))
							result.setExchangeId(fdh.getExchangeCode());
						fdhApPort = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
								.getNodeInterfaceByKey(fdh, hop.getOspConnection().getPort2Key());
					}
					
					if(hop.getOspConnection().getNode2Type().equals(PossibleNodeType.Optical_Splitter) && FiberDistributionCategoryType.ODF.toString().equals(hop.getOspConnection().getNode1TypeCategory()))
					{
						odfSecondaryPort = UcmdbServiceProvider.getInstance().getOdfPortService().loadById( hop.getOspConnection().getOspConnection().getElement1Id());
						InvNetworkElement fdh = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById( hop.getOspConnection().getOspConnection().getNode2Id());
						odfFdhPort = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
								.getNodeInterfaceByKey(fdh, hop.getOspConnection().getPort2Key());
						odfCode = hop.getOspConnection().getNode1Code();

					}


					PossibleNodeType nodeType = null;
					String typeCategory = null;
					String nodeObjectId = null;
					String activeNodeName = null;
					String activeNodeModel = null;
					String activePortKey = null;
					String activePortStatus = null;
					String activeExchange = result.getExchangeId();
					
					
					
					if(hop.getOspConnection().getNode1Type().equals(PossibleNodeType.MultiTechnologyAccess))
					{
						nodeType = hop.getOspConnection().getNode1Type();
						typeCategory = hop.getOspConnection().getNode1TypeCategory();
						activePortKey = hop.getOspConnection().getPort1Key();
						activeNodeName = hop.getOspConnection().getNode1Name();
						activeNodeModel = hop.getOspConnection().getNode1Model();
						activePortStatus = hop.getOspConnection().getPort1Status();
						nodeObjectId = hop.getOspConnection().getNode1ObjectId();
						InvNetworkElement activeNode =UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById( hop.getOspConnection().getOspConnection().getNodeId());
						activeExchange = activeNode.getExchangeCode();
						if(activeExchange!=null && !activeExchange.trim().isEmpty())
							result.setActiveNodeExchange(activeExchange);
						else 
							result.setActiveNodeExchange(result.getExchangeId());
						odfPrimaryPort = UcmdbServiceProvider.getInstance().getOdfPortService().loadById( hop.getOspConnection().getOspConnection().getElement2Id());
						NodeInterfaceBean port = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
								.getNodeInterfaceByKey(activeNode, activePortKey);
						if(port != null)
							boardType.put(oldTrail.getServiceType(), port.getBoardBean().getBoardType() );
						activeNodeId.add(hop.getOspConnection().getOspConnection().getNodeId());

					}
					if(hop.getOspConnection().getNode2Type().equals(PossibleNodeType.MultiTechnologyAccess))
					{
						nodeType = hop.getOspConnection().getNode2Type();
						typeCategory = hop.getOspConnection().getNode2TypeCategory();
						activePortKey = hop.getOspConnection().getPort2Key();
						nodeObjectId = hop.getOspConnection().getNode2ObjectId();
						activeNodeName = hop.getOspConnection().getNode2Name();
						activeNodeModel = hop.getOspConnection().getNode2Model();
						activePortStatus = hop.getOspConnection().getPort2Status();
						odfPrimaryPort = UcmdbServiceProvider.getInstance().getOdfPortService().loadById(hop.getOspConnection().getOspConnection().getElement1Id());
						InvNetworkElement activeNode = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById( hop.getOspConnection().getOspConnection().getNode2Id());
						activeExchange = activeNode.getExchangeCode();
						if(activeExchange!=null && !activeExchange.trim().isEmpty())
							result.setActiveNodeExchange(activeExchange);
						else 
							result.setActiveNodeExchange(result.getExchangeId());
						NodeInterfaceBean port = UcmdbServiceProvider.getInstance().getNodeInterfaceService().getNodeInterfaceByKey(activeNode, activePortKey);
						if(port != null)
							boardType.put(oldTrail.getServiceType(), port.getBoardBean().getBoardType() );
						activeNodeId.add(hop.getOspConnection().getOspConnection().getNode2Id());
					}

					
					
					if(dpId != null && !dpId.isEmpty())
					{

						if (order <= 2) {
								result.setDpId(dpId);
								result.setDpCode(dpCode);
								result.setFtpCode(ftpCode);
								result.setAtbName(atbId);
								result.setApPortColumnIndex(apPort.getColumnIndex()+"");
								result.setApPortkey(apPortKey);

								result.setApPortName(apPort.getPortName());
						} else {
								result.setDpBId(dpId);
								result.setDpBCode(dpCode);
								result.setFtpBCode(ftpCode);
								result.setAtbBName(atbId);
						}
					}
					if(cabinetId != null && !cabinetId.isEmpty())
					{
						if (order <= 2) {

								result.setCabinetId(cabinetId);
								result.setCabinetCode(cabinetCode);
						} else {
								result.setCabinetBId(cabinetId);
								result.setCabinetBCode(cabinetCode);
						}
					}
							
				
					
					
					
					if(nodeType != null)
					{
						if(order <= 2)
							{
								result.setNodeAType(nodeType);
								result.setTypeCategoryA(typeCategory);
								result.setActiveNodeObjectId(nodeObjectId);
								result.setActiveNodeAName(activeNodeName);
								result.setActivePortAKey(activePortKey);
								result.setActiveNodeAModel(activeNodeModel);
								result.setActivePortAStatus(activePortStatus);
								result.setBoardATypes(boardType);
								result.setActiveNodeAIds(activeNodeId);
								if(odfPrimaryPort != null)
								{
									result.setOdfPrimaryPortKey(odfPrimaryPort.getKey());
									result.setOdfPrimaryPortName(odfPrimaryPort.getPortName());
								}
								
							}
						else
							{
								result.setNodeBType(nodeType);
								result.setTypeCategoryB(typeCategory);
								result.setActiveNodeBObjectId(nodeObjectId);
								result.setActiveNodeBName(activeNodeName);
								result.setActivePortBKey(activePortKey);
								result.setActiveNodeBModel(activeNodeModel);
								result.setActivePortBStatus(activePortStatus);
								result.setBoardBTypes(boardType);
								result.setActiveNodeBIds(activeNodeId);
							}
					}
					

					if(odfCode != null)
					{
						if(order <=2 )
						{
							result.setOdfACode(odfCode);
						}
						else
						{
							result.setOdfBCode(odfCode);
						}
					}
					
					if(odfSecondaryPort != null)
					{
						result.setOdfSecondaryPortKey(odfSecondaryPort.getKey());
						result.setOdfSecondaryPortName(odfSecondaryPort.getPortName());
					}
					
					if(odfFdhPort != null)
					{

						if(order <=2 )
						{
							result.setOdfFdhPort(odfFdhPort.getKey());
							result.setOdfFdhPortName(odfFdhPort.getNodeInterfaceName());
							result.setSplitterIndex(odfFdhPort.getSlot());
						}
						else
						{
							result.setOdfFdhBPort(odfFdhPort.getKey());
							result.setOdfFdhBPortName(odfFdhPort.getNodeInterfaceName());
							result.setSplitterBIndex(odfFdhPort.getSlot());
						}
					
					}
					
					if(fdhApPort != null)
					{

						if(order <=2 )
						{
							result.setFdhApPort(fdhApPort.getKey());
							result.setFdhApPortName(fdhApPort.getNodeInterfaceName());
						}
						else
						{
							result.setFdhApBPort(fdhApPort.getKey());
							result.setFdhApBPortName(fdhApPort.getNodeInterfaceName());

						}
					
					}
						
				}
			}
			return result;
		
		
	}
	
	public List<TransferredServiceTrail> getServiceTrailBySubscriberId(String subscriberId, String versionId) throws UcmdbException {
		List<TransferredServiceTrail> result = new ArrayList<>();
		
		List<ServiceTrail> trails = findAnyMatching(QServiceTrail.serviceTrail.versionId.eq(versionId)
				.and(QServiceTrail.serviceTrail.subscriber.eq(subscriberId))
				
				);
				
		if(trails != null && trails.size() > 0){
			result = convertToTransferredServiceTrails( trails,versionId);
		}
		return result;

	}
	
	public List<TransferredServiceTrail> convertToTransferredServiceTrails( List<ServiceTrail> serviceTrails,String versionId) throws UcmdbException {
		try
		{
			
			if(versionId == null || versionId.isEmpty())
				throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.mandatory", " Version ID "));
			
			if(serviceTrails == null)
				throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.mandatory", " Service Trails "));
			
			List<TransferredServiceTrail> result = new ArrayList<>();
			
			if(!serviceTrails.isEmpty())
			{
				List<OspConnection> trailConnections =new ArrayList<>();
	for(ServiceTrail service_ :serviceTrails) {
		List<ServiceTrailHop> hops = UcmdbServiceProvider.getInstance().getServiceTrailHopService()
				.findAnyMatching(QServiceTrailHop.serviceTrailHop.serviceTrailId.eq(service_.getId()));
		
		trailConnections.addAll(UcmdbServiceProvider.getInstance().getOspConnectionService()
				.findAnyMatching(QOspConnection.ospConnection.id.in(hops.stream().map(ServiceTrailHop::getOspConnectionId).collect(Collectors.toList()))));
		
	
						
				    
	}
				if(trailConnections != null)
					trailConnections.forEach(o -> {
						
						if(o.getNetStatus() != null)
							o.setNetStatus(o.getNetStatus());
						if(o.getSubNetStatus() != null)
							o.setSubNetStatus(o.getSubNetStatus());
						
					});
				
				
				Boolean isValidTrail = true;
			for (ServiceTrail serviceTrail : serviceTrails)
				{
					isValidTrail = true;
					Subscriber subscriber =  UcmdbServiceProvider.getInstance().getSubscriberService().loadById(serviceTrail.getSubscriber());
					
					

							
						
					TransferredServiceTrail transferredServiceTrail = new TransferredServiceTrail(serviceTrail.getId(), serviceTrail.getInsertBy(),
							serviceTrail.getInsertdate(),
					        serviceTrail.getChangedby(), serviceTrail.getChangedate(), 
					        serviceTrail.getTrailLabel(), subscriber, serviceTrail.getServiceType(),
					        serviceTrail.getStatus(), serviceTrail.getVersionId(), serviceTrail.getWoNo(), null,serviceTrail.getTid());
					if(serviceTrail.getRequest() != null){
						Request request = UcmdbServiceProvider.getInstance().getRequestService().loadById(serviceTrail.getRequest());
						transferredServiceTrail.setRequest(request);
						
						}
					if(serviceTrail.getSubscriber()!= null && subscriber.getServiceTypeId()!=null)
					{
						TransferredServiceTypeConfiguration transferredServiceTypeConfiguration = 
							getTransferredServiceTypeConfigurationById(subscriber.getServiceTypeId());
						if(transferredServiceTypeConfiguration != null)
							transferredServiceTrail.setTransferredServiceTypeConfiguration(transferredServiceTypeConfiguration);
					}
					List<TransferredServiceTrailHop> transferredServiceTrailHops = new ArrayList<>();
					transferredServiceTrail.setHops(transferredServiceTrailHops);
					
					String exc = "", exc2 = "";
					List<ServiceTrailHop> hops_ = UcmdbServiceProvider.getInstance().getServiceTrailHopService()
							.findAnyMatching(QServiceTrailHop.serviceTrailHop.serviceTrailId.eq(serviceTrail.getId()));
					
					if (hops_ != null && !hops_.isEmpty()) {
						List<ServiceTrailHop> hops = new ArrayList<>(hops_);
						Collections.sort(hops, (o1, o2) -> o1.getOrder().compareTo(o2.getOrder()));
						
						ServiceTrailHop lastHop = hops.stream().max((t1,t2) -> t1.getOrder().compareTo(t2.getOrder())).orElse(null);
						int lastHopIndex = lastHop.getOrder();
						
						for (ServiceTrailHop serviceTrailHop : hops) {
							TransferredServiceTrailHop transferredServiceTrailHop = new TransferredServiceTrailHop(
									serviceTrailHop.getId(), serviceTrailHop.getInsertBy(),
									serviceTrailHop.getInsertdate(), serviceTrailHop.getChangedby(),
									serviceTrailHop.getChangedate(), serviceTrailHop.getServiceTrailId(),
									serviceTrailHop.getOrder(), serviceTrailHop.getVersionId(),
									serviceTrailHop.getPairStatus());
							
//							// Old implementation before LS-529 fix
//							TransferredOspConnection transferredOspConnection = getTransferredOspConnection(
//									serviceTrailHop.getOspConnection(), cache);
							// LS-529 fix
							TransferredOspConnection transferredOspConnection = null;
							OspConnection rawOspConnection = null;
							try {
								rawOspConnection =UcmdbServiceProvider.getInstance().getOspConnectionService().loadById( serviceTrailHop.getOspConnectionId());
									
								if (rawOspConnection != null) {
									transferredOspConnection = UcmdbServiceProvider.getInstance().getOspConnectionService()
											.getTransferredOspConnection(rawOspConnection);
								}
							} catch (Exception e) {
								log.error("An unexpected error occurred while processing hop ID: "
										+ serviceTrailHop.getId() + " for ServiceTrail ID: " + serviceTrail.getId()
										+ ". Marking this trail as invalid and skipping.", e);
								isValidTrail = false;
								break; // Immediately break out of the inner loop for hops
							}
							// End of LS-529 fix
                            
                            
							if (transferredOspConnection == null) {
								isValidTrail = false;
								break;
							} else {
								_fixDirection(serviceTrail.getServiceType(), serviceTrailHop.getOrder(),
										transferredOspConnection, lastHopIndex);
								transferredServiceTrailHop.setOspConnection(transferredOspConnection);
								transferredServiceTrailHops.add(transferredServiceTrailHop);
							}

							if (!isValidTrail)
								break;
						}
					}else
						log.error(serviceTrail.getTrailLabel() + " does not have hops!");
					
					if(isValidTrail)
					{
						result.add(transferredServiceTrail);
						
						for (TransferredServiceTrailHop hop : transferredServiceTrailHops)
						{
							InvNetworkElement node = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
									.findByObjectIdAndNodeType(hop.getOspConnection().getNode1ObjectId(),
											hop.getOspConnection().getNode1Type(), versionId);
								
							if(node != null)
							{
								String connExc = null;
								Mdf mdfNode = UcmdbServiceProvider.getInstance().getMdfService().findAnyMatching(QMdf.mdf.id.eq(node.getId()))
										.stream().findFirst().orElse(null);
								if(mdfNode!=null)
									connExc = mdfNode.getExchangeCode();
								Odf odfNode = UcmdbServiceProvider.getInstance().getOdfService().findAnyMatching(QOdf.odf.id.eq(node.getId()))
										.stream().findFirst().orElse(null);
								if(odfNode!=null)
									connExc = odfNode.getExchangeCode();
								if(node.getNodeType().toString().equals(PossibleNodeType.MultiTechnologyAccess.toString())
										||node.getNodeType().toString().equals(PossibleNodeType.MDU.toString())
										||node.getNodeType().toString().equals(PossibleNodeType.ONT.toString())){
									
									if(transferredServiceTrail.getTid() == null || transferredServiceTrail.getTid().trim().isEmpty()){
										String tid = getTid(hop.getOspConnection().getOspConnection().getNodeId(), hop.getOspConnection().getNode1Name(),
												serviceTrail.getSubscriber()!=null? subscriber.getSubscribreNumber():"",UcmdbServiceProvider
														.getInstance()
														.getNodeInterfaceService().getNodeInterfaceByKey(node, hop.getOspConnection().getPort1Key()), node.getVersionId());
										transferredServiceTrail.setTid(tid);
									}
								}
								
								if(connExc != null && !connExc.isEmpty())
								{
									if(exc == null || exc.isEmpty())
										exc = connExc;
									else if((exc2 == null || exc2.isEmpty()) && !exc.equals(connExc))
										exc2 = connExc;
									
									if(exc != null && !exc.isEmpty() && exc2 != null && !exc2.isEmpty())
										break;
								}
							}
						}
						
						transferredServiceTrail.setExchange(exc);
						transferredServiceTrail.setExchange2(exc2);
						
					}
					else
						log.error(serviceTrail.getTrailLabel() + " is not valid !");
					
				}
				log.info("End iterating thru service trails count:"+serviceTrails.size());
			}
			return result;
		}
		catch(Exception e)
		{
			log.error("Error while converting trails " + e.getMessage(), e);
			throw new UcmdbException(e);
		}
	}

	
	public TransferredServiceTypeConfiguration getTransferredServiceTypeConfigurationById(
			String serviceTypeConfigurationId) throws UcmdbException {

		try {
			ServiceTypeConfiguration serviceTypeConfiguration = UcmdbServiceProvider.getInstance()
					.getServiceTypeConfigurationService().loadById(serviceTypeConfigurationId);
					
			return UcmdbServiceProvider.getInstance()
					.getServiceTypeConfigurationService().convertToTransferredServiceTypeConfiguration_(serviceTypeConfiguration);
		} catch (Throwable e) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.error.loading", " ServiceTypeConfiguration ")
							+ e.getMessage());
		}

	}

	public String getTid(String nodeId , String nodeName, String subno,  NodeInterfaceBean activePort, String versionId) {
		
		//Case of already configured TID
		List<Map<String, String>> cmdsInstance = new ArrayList<>();
		String mgid ="";
		
			cmdsInstance = UcmdbServiceProvider.getInstance().getCommandInstanceService().getCmdsParameterValueByCmdName(nodeId, "MGPSTNUSER", versionId);
		
		for(Map<String,String> cmdInstance : cmdsInstance)
		{
			if(cmdInstance.containsKey("PORTMGPSTNUSER") && cmdInstance.get("PORTMGPSTNUSER").equals(activePort.getKey()))
			{
				if(cmdInstance.containsKey("TERMINALIDMGPSTNUSER"))
					return cmdInstance.get("TERMINALIDMGPSTNUSER");
			}
			if(cmdInstance.containsKey("MGIDMGPSTNUSER"))
				mgid = cmdInstance.get("MGIDMGPSTNUSER");
		}
		
		//Numbered nodes
		Set<String> numberedAccessNodes =UcmdbServiceProvider.getInstance().getVersionService().getNumberedAccessNodes();
		
		Set<Integer> oldTids = new HashSet<>();
		
		if(numberedAccessNodes.contains(nodeName))
		{
			Integer maxTerminalId = 0;
			for(Map<String,String> cmdInstance : cmdsInstance)
			{
				
				if(cmdInstance.containsKey("TERMINALIDMGPSTNUSER") )
				{
					Integer  tid = 0;	
					
					try
					{
						tid  = Integer.valueOf(cmdInstance.get("TERMINALIDMGPSTNUSER").trim());
						oldTids.add(tid);
					}
					catch(Exception e) 
					{
						log.error("error while counting tid " + e.getMessage(), e);
					}
					
					if(tid > maxTerminalId)
						maxTerminalId = tid;					
				}
				
			}
			String newTid = null;
			for(int i = 1 ; i < maxTerminalId ; i++) {
				
				if(!oldTids.contains(i)){
					newTid =  String.valueOf(i);
					break;
				}
			}
			
			if(newTid ==null)
				newTid =  String.valueOf(maxTerminalId+1);
			if(subno!=null && !subno.trim().isEmpty()){
				Command command =  UcmdbServiceProvider.getInstance().getCommandService().loadById("MGPSTNUSER");
				
				CommandInstance instance = new CommandInstance();
				instance.setCommand(command.getId());
				List<Parameter> params = UcmdbServiceProvider.getInstance().getParameterService()
		                .findAnyMatching(QParameter.parameter.command.eq(command.getId()));
				List<ParameterInstance> paramInstances = new ArrayList<>();
				for(Parameter parameter : params)
				{
					if("PORTMGPSTNUSER".equals(parameter.getId()))
					{
						ParameterInstance parameterInstance = new ParameterInstance();
						parameterInstance.setParameter(parameter.getId());
						parameterInstance.setCommandInstance(instance.getId());
						parameterInstance.setParameterValue(activePort.getKey());
						paramInstances.add(parameterInstance);
					}
					
					if("TERMINALIDMGPSTNUSER".equals(parameter.getId()))
					{
						ParameterInstance parameterInstance = new ParameterInstance();
						parameterInstance.setParameter(parameter.getId());
						parameterInstance.setCommandInstance(instance.getId());
						parameterInstance.setParameterValue(newTid);
						paramInstances.add(parameterInstance);
					}
					
					if("MGIDMGPSTNUSER".equals(parameter.getId()))
					{
						ParameterInstance parameterInstance = new ParameterInstance();
						parameterInstance.setParameter(parameter.getId());
						parameterInstance.setCommandInstance(instance.getId());
						parameterInstance.setParameterValue(mgid);
						paramInstances.add(parameterInstance);
					}
					
					if("TELNOMGPSTNUSER".equals(parameter.getId()))
					{
						ParameterInstance parameterInstance = new ParameterInstance();
						parameterInstance.setParameter(parameter.getId());
						parameterInstance.setCommandInstance(instance.getId());
						parameterInstance.setParameterValue(subno);
						paramInstances.add(parameterInstance);
					}
				}
				List<CommandInstance>  instances = new ArrayList<>();
				instances.add(instance);
				try
				{
					UcmdbServiceProvider.getInstance().getCommandInstanceService().saveCommandInstances(nodeId, "MGPSTNUSER", instances,paramInstances, versionId);
				}
				catch(UcmdbException e)
				{
					log.error("Unable to save CommandInstance due to : " +e.getMessage(), e);
				}
			}
			return newTid;
		}
		
		
		//Case of hierachal nodes 
		 String[] nodeNameSplit = nodeName.split("_");
		 if(nodeNameSplit.length>=2)
		 {
			 Integer nodeNumber = 0;
			 String letter = null;
				try
				{
					nodeNumber  = Integer.valueOf(nodeNameSplit[1]);
				}
				catch(Exception e) 
				{
					
				}
				
				
			 String[] ALPHABET = { "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N",
						"O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z" };
			 
			 if(nodeNumber <= ALPHABET.length)
			 {
				 if(nodeNumber==0)
					 nodeNumber=1;
				 letter = ALPHABET[nodeNumber-1];
			 }
								
			 if(letter != null)
				 return letter+activePort.getShelf()+"/"+activePort.getSlot()+"/"+activePort.getIndexOnBoard();
					 
		 }
		 
		
		 return null;
		
		
	}


	public void _fixDirection(ServiceType type, Integer order, TransferredOspConnection ospConnection, Integer lastHopIndex ) {
		if(ServiceType.P2P.equals(type) && order != null && order <= 2 && (lastHopIndex==null || (lastHopIndex!=null && lastHopIndex>2)))
		{
			
			if((OspConnectionNodeType.NodeInterface.equals(ospConnection.getOspConnection().getElement1Type())
			        && OspConnectionNodeType.MdfPort.equals(ospConnection.getOspConnection().getElement2Type()))
			        || (OspConnectionNodeType.NodeInterface.equals(ospConnection.getOspConnection().getElement1Type()) && !PossibleNodeType.Optical_Splitter.equals(ospConnection.getNode1Type())
			                && OspConnectionNodeType.OdfPort.equals(ospConnection.getOspConnection().getElement2Type()))
			        || (CopperDistributionCategoryType.MDF.toString().equals(ospConnection.getNode1TypeCategory())
			                && CopperDistributionCategoryType.IDF.toString().equals(ospConnection.getNode2TypeCategory()))
			        || (FiberDistributionCategoryType.ODF.toString().equals(ospConnection.getNode1TypeCategory()) && PossibleNodeType.Optical_Splitter.equals(ospConnection.getNode2Type()))
			        || (CopperDistributionCategoryType.IDF.toString().equals(ospConnection.getNode1TypeCategory())
			                && CopperDistributionCategoryType.DP.toString().equals(ospConnection.getNode2TypeCategory()))
			        || (PossibleNodeType.Optical_Splitter.equals(ospConnection.getNode1Type()) && FiberDistributionCategoryType.AP.toString().equals(ospConnection.getNode2TypeCategory())))
				_changeDirection(ospConnection);
		}
		else
		{
			if((OspConnectionNodeType.NodeInterface.equals(ospConnection.getOspConnection().getElement2Type())
			        && OspConnectionNodeType.MdfPort.equals(ospConnection.getOspConnection().getElement1Type()))
			        || (OspConnectionNodeType.NodeInterface.equals(ospConnection.getOspConnection().getElement2Type()) && !PossibleNodeType.Optical_Splitter.equals(ospConnection.getNode2Type())
			                && OspConnectionNodeType.OdfPort.equals(ospConnection.getOspConnection().getElement1Type()))
			        || (CopperDistributionCategoryType.MDF.toString().equals(ospConnection.getNode2TypeCategory())
			                && CopperDistributionCategoryType.IDF.toString().equals(ospConnection.getNode1TypeCategory()))
			        || (FiberDistributionCategoryType.ODF.toString().equals(ospConnection.getNode2TypeCategory()) && PossibleNodeType.Optical_Splitter.equals(ospConnection.getNode1Type()))
			        || (CopperDistributionCategoryType.IDF.toString().equals(ospConnection.getNode2TypeCategory())
			                && CopperDistributionCategoryType.DP.toString().equals(ospConnection.getNode1TypeCategory()))
			        || (PossibleNodeType.Optical_Splitter.equals(ospConnection.getNode2Type()) && FiberDistributionCategoryType.AP.toString().equals(ospConnection.getNode1TypeCategory())))
				
				_changeDirection(ospConnection);
		}
	}
	
	public void _fixDirection(ServiceType serviceType, Integer order, LightServiceTrailHop transferredServiceTrailHop, OspConnection ospConnection) {
		if(ServiceType.P2P.equals(serviceType) && order != null && order <= 2)
		{
		
			if((OspConnectionNodeType.NodeInterface.equals(ospConnection.getElement1Type())
			        && OspConnectionNodeType.MdfPort.equals(ospConnection.getElement2Type()))
			        || (OspConnectionNodeType.NodeInterface.equals(ospConnection.getElement1Type()) && !PossibleNodeType.Optical_Splitter.equals(transferredServiceTrailHop.getNode1Type())
			                && OspConnectionNodeType.OdfPort.equals(ospConnection.getElement2Type()))
			        || (CopperDistributionCategoryType.MDF.toString().equals(transferredServiceTrailHop.getNode1TypeCategory())
			                && CopperDistributionCategoryType.IDF.toString().equals(transferredServiceTrailHop.getNode2TypeCategory()))
			        || (FiberDistributionCategoryType.ODF.toString().equals(transferredServiceTrailHop.getNode1TypeCategory()) && PossibleNodeType.Optical_Splitter.equals(transferredServiceTrailHop.getNode2Type()))
			        || (CopperDistributionCategoryType.IDF.toString().equals(transferredServiceTrailHop.getNode1TypeCategory())
			                && CopperDistributionCategoryType.DP.toString().equals(transferredServiceTrailHop.getNode2TypeCategory()))
			        || (PossibleNodeType.Optical_Splitter.equals(transferredServiceTrailHop.getNode1Type()) && FiberDistributionCategoryType.AP.toString().equals(transferredServiceTrailHop.getNode2TypeCategory())))
				_changeDirection(transferredServiceTrailHop);
		}
		else
		{
			if((OspConnectionNodeType.NodeInterface.equals(ospConnection.getElement2Type())
			        && OspConnectionNodeType.MdfPort.equals(ospConnection.getElement1Type()))
			        || (OspConnectionNodeType.NodeInterface.equals(ospConnection.getElement2Type()) && !PossibleNodeType.Optical_Splitter.equals(transferredServiceTrailHop.getNode2Type())
			                && OspConnectionNodeType.OdfPort.equals(ospConnection.getElement1Type()))
			        || (CopperDistributionCategoryType.MDF.toString().equals(transferredServiceTrailHop.getNode2TypeCategory())
			                && CopperDistributionCategoryType.IDF.toString().equals(transferredServiceTrailHop.getNode1TypeCategory()))
			        || (FiberDistributionCategoryType.ODF.toString().equals(transferredServiceTrailHop.getNode2TypeCategory()) && PossibleNodeType.Optical_Splitter.equals(transferredServiceTrailHop.getNode1Type()))
			        || (CopperDistributionCategoryType.IDF.toString().equals(transferredServiceTrailHop.getNode2TypeCategory())
			                && CopperDistributionCategoryType.DP.toString().equals(transferredServiceTrailHop.getNode1TypeCategory()))
			        || (PossibleNodeType.Optical_Splitter.equals(transferredServiceTrailHop.getNode2Type()) && FiberDistributionCategoryType.AP.toString().equals(transferredServiceTrailHop.getNode1TypeCategory())))
				
				_changeDirection(transferredServiceTrailHop);
		}
	}

	private void _changeDirection(LightServiceTrailHop transferredServiceTrailHop) {
		
		String node2Name = transferredServiceTrailHop.getNode1Name();
		String node2ObjectId = transferredServiceTrailHop.getNode1ObjectId();
		String site2ObjectId = transferredServiceTrailHop.getSite1ObjectId();
		PossibleNodeType node2Type = transferredServiceTrailHop.getNode1Type();
		String node2TypeCategory = transferredServiceTrailHop.getNode1TypeCategory();
		String node2Code = transferredServiceTrailHop.getNode1Code();
		String port2Key = transferredServiceTrailHop.getPort1Key();
		String port2Status = transferredServiceTrailHop.getPort1Status();
		String node2Vendor = transferredServiceTrailHop.getNode1Vendor();

		
		String node1Name = transferredServiceTrailHop.getNode2Name();
		String node1ObjectId = transferredServiceTrailHop.getNode2ObjectId();
		String site1ObjectId = transferredServiceTrailHop.getSite2ObjectId();
		PossibleNodeType node1Type = transferredServiceTrailHop.getNode2Type();
		String node1TypeCategory = transferredServiceTrailHop.getNode2TypeCategory();
		String node1Code = transferredServiceTrailHop.getNode2Code();
		String port1Key = transferredServiceTrailHop.getPort2Key();
		String port1Status = transferredServiceTrailHop.getPort2Status();
		String node1Vendor = transferredServiceTrailHop.getNode2Vendor();

		
		String port1Name = transferredServiceTrailHop.getPort1Name(), port2Name = transferredServiceTrailHop.getPort2Name();
		
	
		
		
		transferredServiceTrailHop.init( node1Name, node1Type, node1TypeCategory, node1Code, port1Key, node2Name, node2Type, node2TypeCategory, node2Code, port2Key, port1Name,
		        port2Name);
		
		transferredServiceTrailHop.setNode1ObjectId(node1ObjectId);
		transferredServiceTrailHop.setSite1ObjectId(site1ObjectId);
		transferredServiceTrailHop.setPort1Status(port1Status);
		transferredServiceTrailHop.setNode1Vendor(node1Vendor);
		
		transferredServiceTrailHop.setNode2ObjectId(node2ObjectId);
		transferredServiceTrailHop.setSite2ObjectId(site2ObjectId);
		transferredServiceTrailHop.setPort2Status(port2Status);
		transferredServiceTrailHop.setNode2Vendor(node2Vendor);

	}

	

	private void _changeDirection(TransferredOspConnection ospConnection) {
		
		String node2Name = ospConnection.getNode1Name();
		String node2ObjectId = ospConnection.getNode1ObjectId();
		String site2ObjectId = ospConnection.getSite1ObjectId();
		PossibleNodeType node2Type = ospConnection.getNode1Type();
		String node2TypeCategory = ospConnection.getNode1TypeCategory();
		String node2Code = ospConnection.getNode1Code();
		String port2Key = ospConnection.getPort1Key();
		String port2Status = ospConnection.getPort1Status();
		
		String node1Name = ospConnection.getNode2Name();
		String node1ObjectId = ospConnection.getNode2ObjectId();
		String site1ObjectId = ospConnection.getSite2ObjectId();
		PossibleNodeType node1Type = ospConnection.getNode2Type();
		String node1TypeCategory = ospConnection.getNode2TypeCategory();
		String node1Code = ospConnection.getNode2Code();
		String port1Key = ospConnection.getPort2Key();
		String port1Status = ospConnection.getPort2Status();
		
		String port1Name = ospConnection.getPort1Name(), port2Name = ospConnection.getPort2Name();
		
		String element1Id = ospConnection.getOspConnection().getElement2Id();
		OspConnectionNodeType element1Type = ospConnection.getOspConnection().getElement2Type();
		String element2Id = ospConnection.getOspConnection().getElement1Id();
		OspConnectionNodeType element2Type = ospConnection.getOspConnection().getElement1Type();
		String nodeId = ospConnection.getOspConnection().getNode2Id();// the node id where this connection is occured: wdm node id, odf id, mdf id, splice module id
		String node2Id = ospConnection.getOspConnection().getNodeId();
		String element1End = ospConnection.getOspConnection().getElement2End();
		String element2End = ospConnection.getOspConnection().getElement1End();
		
		ospConnection.getOspConnection().init(element1Id, element1Type, element1End, element2Id, element2Type, element2End, nodeId, node2Id, ospConnection.getOspConnection().getVersionId());
		
		ospConnection.init(ospConnection.getOspConnection(), node1Name, node1Type, node1TypeCategory, node1Code, port1Key, node2Name, node2Type, node2TypeCategory, node2Code, port2Key, port1Name,
		        port2Name);
		
		ospConnection.setNode1ObjectId(node1ObjectId);
		ospConnection.setSite1ObjectId(site1ObjectId);
		ospConnection.setPort1Status(port1Status);
		
		ospConnection.setNode2ObjectId(node2ObjectId);
		ospConnection.setSite2ObjectId(site2ObjectId);
		ospConnection.setPort2Status(port2Status);
	}
	

	public Map<String, List<ServiceTrail>> cutover( String oldExchangeCode, String newExchangeCode,
			String oldCabinetCode, String newCabinetCode, List<CutoverInput> cutoverInputs,String versionId)
			throws UcmdbException {

		CopperDistributionFrameType defaultMdfType = UcmdbServiceProvider.getInstance().getCopperDistributionFrameTypeService().findByName(CopperDistributionFrameTypeService.DEFAULT_MDF_TYPE) ;
				 
		if(defaultMdfType== null)
			throw new UcmdbException("Default MDFH Type: '"+CopperDistributionFrameTypeService.DEFAULT_MDF_TYPE+"' for Exchange Cutover does not ecist. Please create it with the needed naming rule!");
		
		Map<String, List<ServiceTrail>> results = new HashMap<>();
		log.info("Loading Data");
		// Load Data
	/*	NetworkElementCache<Mdf> mdfCache = new NetworkElementCache<Mdf>(o -> o.getName(), o -> o.getObjectId());
		mdfCache.init(NepRegistry.getVersion().getMdfRepository().findAll(versionId));

		NetworkElementCache<MDU> mduCache = new NetworkElementCache<MDU>(o -> o.getName(), o -> o.getObjectId());
		mduCache.init(NepRegistry.getVersion().getMduRepository().findAll(versionId));
		
		NetworkElementCache<ONT> bontCache = new NetworkElementCache<ONT>(o -> o.getName(), o -> o.getObjectId());
		bontCache.init(NepRegistry.getVersion().getOntRepository().findONTByExchangeCodeByCategory(newExchangeCode, OntTypeCategory.BONT, versionId));

		NetworkElementCache<MultiTechnologyAccess> mtanCache = new NetworkElementCache<MultiTechnologyAccess>(
				o -> o.getName(), o -> o.getObjectId());
		mtanCache.init(NepRegistry.getVersion().getMultiTechnologyAccessRepository().findAll(versionId));

		
		NetworkElementCache<Subscriber> subscriberCache = new NetworkElementCache<Subscriber>(
				s -> s.getSubscribreNumber(), s -> s.getId());
		try {
			subscriberCache.init(NepServices.getSubscriberManagementService().getAllLightSubscribers());
		} catch (NptException e) {
			log.error("Couldn't load subscribers", e);
			throw e;
		}

		Map<String, NetworkElementCache<OspPort>> ospPortCache = new HashMap<>();

		log.info("Ending Loading Data");*/
		Map<String, NodeInterfaceBean> voicePortBySubscriber = new HashMap<>();
		Map<String, NodeInterfaceBean> dataPortBySubscriber = new HashMap<>();

		log.info("Validating Data");
		// Validate Data
		Exchange oldExchange = UcmdbServiceProvider.getInstance().getExchangeService().findByCodeAndVersionId(oldExchangeCode,versionId);
		if (oldExchange == null)
			throw new UcmdbException("Old exchange not found " + oldExchangeCode);

		Mdf oldCabinet =  UcmdbServiceProvider.getInstance().getMdfService().getCabinetByCode(oldCabinetCode,oldExchangeCode,versionId);
		if (oldCabinet == null)
			throw new UcmdbException("Old cabinet not found " + oldCabinetCode);

		Exchange newExchange = UcmdbServiceProvider.getInstance().getExchangeService().getExchangeByExchangeCode(newExchangeCode,versionId);
		if (newExchange == null)
			throw new UcmdbException("New  exchange not found " + newExchangeCode);

		Mdf newCabinet = UcmdbServiceProvider.getInstance().getMdfService().getCabinetByCode( newExchangeCode, newCabinetCode,versionId);
		if (newCabinet == null)
			throw new UcmdbException("New cabinet not found  " + newCabinetCode);

		List<Mdf> collocatedMdfs = UcmdbServiceProvider.getInstance().getMdfService().getMdfsByExchangeCode( newExchangeCode,versionId);

		if (collocatedMdfs == null || collocatedMdfs.isEmpty())
			throw new UcmdbException("No MDF found on Exchange " + newExchange.getCode());

		collocatedMdfs = collocatedMdfs.stream()
				.filter(mdf -> CopperDistributionCategoryType.MDF.equals(
						CopperDistributionCategoryType.fromString(
								UcmdbServiceProvider.getInstance().getCopperDistributionFrameTypeService()
								.loadById(mdf.getType()).getTypeCategory())
						
						))
				.collect(Collectors.toList());

		if (collocatedMdfs == null || collocatedMdfs.isEmpty())
			throw new UcmdbException("No MDF found on Exchange " + newExchange.getCode());

		log.info("Ending Validating Data");

		Map<String, CutoverInput> inputsBySubcriber = cutoverInputs.stream().filter(input -> {
			return isValid(input, voicePortBySubscriber, dataPortBySubscriber);
		}).collect(Collectors.toMap(CutoverInput::getSubscriberNumber, Function.identity(), (k1, k2) -> k2));

		log.info("Get Subscriber Input Data");
		O: for (CutoverInput entry : inputsBySubcriber.values()) {
			try{
				log.info("Start Processing Cutover for Subscriber : " + entry.getSubscriberNumber());

				Subscriber subscriber = UcmdbServiceProvider.getInstance().getSubscriberService().findByNameOrObjectId(entry.getSubscriberNumber());
				List<TransferredServiceTrail> oldTrails = geTransferredServiceTrailsBySubscriberId(subscriber.getId(),versionId);
				if (oldTrails == null || oldTrails.isEmpty()) {
					log.info(UcmdbI18nManager.getTextParam("exception.subscriber.has.no.trail",
							subscriber.getSubscribreNumber()));
					entry.setError(
							UcmdbI18nManager.getTextParam("exception.subscriber.has.no.trail", subscriber.getSubscribreNumber()),
							true);
					continue;
				}
							
				boolean hasOnlyVoice = true;
				for (TransferredServiceTrail oldTrail : oldTrails) {
					if (!oldTrail.getServiceType().equals(ServiceType.Voice))
						hasOnlyVoice = false;
				}
				List<ServiceTrail> serviceTrails = new ArrayList<>();

				OspConnection cabinetToMdfvPair = null;
				OspConnection newSecondaryPair = null;
				T: for (TransferredServiceTrail oldTrail : oldTrails) {
					
					if(!validateOldExchangeAndCabinet(entry, oldTrail, oldExchange, oldCabinet))
						continue O;			 
					
					List<NodeInterfaceBean> nodeInterfaceBeans = findMSANPort(entry, oldTrail.getServiceType(), voicePortBySubscriber, dataPortBySubscriber);

					if (nodeInterfaceBeans == null || nodeInterfaceBeans.isEmpty()) {
						log.info("Active port " + entry.getTid() + " Not suitable for " + oldTrail.getServiceType());
						entry.setError("Active port " + entry.getTid() + " Not suitable for " + oldTrail.getServiceType(),
								true);
						continue O;
						//					throw new ActivePortNotFound("Active port " + entry.getTid() + " Not suitable for " + oldTrail.getServiceType());
					}
					for (NodeInterfaceBean nodeInterfaceBean : nodeInterfaceBeans) {
						log.info("Start processing port: " + nodeInterfaceBean.getKey() + " of type: "
								+ nodeInterfaceBean.getInterfaceType());
						ServiceTrailInput serviceTrailInput = getServiceTrailInput(oldTrail);
						fillHops(serviceTrailInput, oldTrail);

						Mdf oldMdf = UcmdbServiceProvider.getInstance().getMdfService().findByNameOrObjectId(serviceTrailInput.getMdfHId(),versionId);

						if (oldMdf == null)
							continue;

						Mdf mdfH = null;
						String mdfhCode = entry.getMdfh_code().trim();
						String mdfhCode2 = entry.getMdfh_code2().trim();
						String mdfhPortName = entry.getMdfh_port_name().trim();

						try {
							mdfH = UcmdbServiceProvider.getInstance().getMdfService().getNewMdf( newExchange, oldMdf,
									nodeInterfaceBean.getNode().getSiteObjectId(), mdfhCode, mdfhCode2,versionId);
						} catch (Exception e1) {
							String message = e1.getMessage() != null ? e1.getMessage() : e1.getLocalizedMessage();
							entry.setError(message, true);
							log.error(message, e1);
							continue;
						}

						OspConnection activePair = null;

						try {
							activePair =UcmdbServiceProvider.getInstance().getOspConnectionService(). getOspConnection( nodeInterfaceBean.getNode(), nodeInterfaceBean, mdfH,
									mdfhPortName,versionId);
						} catch (Exception e1) {
							String message = e1.getMessage() != null ? e1.getMessage() : e1.getLocalizedMessage();
							entry.setError("Exchange pair not found for subscriber: " + subscriber.getSubscribreNumber()
							+ ". " + message, true);
							log.error("Exchange pair not found for subscriber: " + subscriber.getSubscribreNumber() + ". "
									+ message, e1);
							continue O;
							//						throw new ExchangePairNotFound(subscriber.getSubscribreNumber());
						}

						if (cabinetToMdfvPair == null || oldTrail.getServiceType().isMPLS())
							for (Mdf mdf : collocatedMdfs) {
								List<OspConnection> cabinetToMdfvPairs = UcmdbServiceProvider.getInstance().getOspConnectionService()
										.getOspConnectionsBetweenNodes( newCabinet.getID_NPT(), mdf.getID_NPT(),versionId);

								if (cabinetToMdfvPairs != null && !cabinetToMdfvPairs.isEmpty()) {
									cabinetToMdfvPair = cabinetToMdfvPairs.stream().filter(connection ->

									UcmdbServiceProvider.getInstance().getOspConnectionService().
									getIsFree(connection)).findAny().orElse(null);
									if (cabinetToMdfvPair != null)
										break;

								}
							}

						if (cabinetToMdfvPair == null) {
							log.error("No pairs found between cabinet " + newCabinet.getNptName() + " and MDFV ");
							entry.setError("No pairs found between cabinet " + newCabinet.getNptName() + " and MDFV ",
									true);
							continue O;
							//						throw new PrimaryPairNotFound("No pairs found between cabinet " + newCabinet.getNptName() + " and MDFV ");
						}

						Mdf oldDP = UcmdbServiceProvider.getInstance().getMdfService().findByNameOrObjectId(serviceTrailInput.getDpId(),versionId);

						if (oldDP == null)
							continue;

						Mdf newDP = null;
						try {
							newDP =UcmdbServiceProvider.getInstance().getMdfService(). getNewDP(versionId, newExchange, newCabinet, oldCabinet, oldDP);
						} catch (Exception e) {
							String message = e.getMessage() != null ? e.getMessage() : e.getLocalizedMessage();
							log.error(message, e);
							entry.setError(message, true);
							continue;
						}

						if (newSecondaryPair == null) {
							List<OspConnection> cabinetToDPPairs = UcmdbServiceProvider.getInstance().getOspConnectionService()
									.getOspConnectionsBetweenNodes( newCabinet.getID_NPT(), newDP.getID_NPT(),versionId);

							if (cabinetToDPPairs != null && !cabinetToDPPairs.isEmpty()) {
								newSecondaryPair = cabinetToDPPairs.stream().filter(connection -> {
									try {
										return UcmdbServiceProvider.getInstance()
												.getOspConnectionService().getIsFree(connection);
									} catch (Exception e) {
										log.error(e.getMessage(), e);
										return false;
									}
								}).findFirst().orElse(null);
							}

							if (newSecondaryPair == null) {
								try {
									newSecondaryPair =UcmdbServiceProvider.getInstance().getOspConnectionService(). getNewOspConnection(versionId,
											serviceTrailInput.getSecondaryPairs1ToBeReused().get(0), oldCabinet, oldDP,
											newCabinet, newDP);
								}catch(Exception e) {
									String message = "Secondary Pair Not Found, Reason : "+ e.getMessage() != null ? e.getMessage() : e.getLocalizedMessage();
									log.error(message, e);
									entry.setError(message, true);
									continue O;						
								}
							}
						}
						if (newSecondaryPair == null) {
							entry.setError("No pairs found between DP " + newDP.getNptName() + " and cabinet "
									+ newCabinet.getNptName(), true);
							continue O;
							//						throw new SecondaryPairNotFound("No pairs found between DP " + newDP.getNptName() + " and cabinet " + newCabinet.getNptName());
						}

						ServiceTrail serviceTrail = new ServiceTrail();
						serviceTrail.setVersionId(versionId);
						serviceTrail.setSubscriber(subscriber.getId());
						serviceTrail.setServiceType(getServiceTrailType(nodeInterfaceBean, hasOnlyVoice));
						serviceTrail.setTrailLabel(oldTrail.getTrailLabel());
						serviceTrail.setStatus(oldTrail.getStatus());

						if (addError(activePair, entry, "Active Pair"))
							continue O;
						ServiceTrailHop activeHop = new ServiceTrailHop(activePair.getId(), 0, versionId, null);

						if (addError(cabinetToMdfvPair, entry, "MDFV to Cabinet Pair"))
							continue O;
						ServiceTrailHop mdfvToCabinet = new ServiceTrailHop(cabinetToMdfvPair.getId(), 1, versionId, null);

						if (addError(newSecondaryPair, entry, "Cabinet to DP Pair"))
							continue O;
						ServiceTrailHop cabinetToDP = new ServiceTrailHop(newSecondaryPair.getId(), 2, versionId, null);

						List<ServiceTrailHop> hops = new ArrayList<>();
						hops.add(activeHop);
						hops.add(mdfvToCabinet);
						hops.add(cabinetToDP);
						serviceTrail.setHops(hops);
						serviceTrails.add(serviceTrail);
						if (nodeInterfaceBean.getInterfaceType().equals(NodeInterfaceType.COMBO))
							break T;
					}
				}

				results.put(subscriber.getId(), serviceTrails);
				// getSubscriberManagementService().saveOrUpdateServiceTrailsForSubscriber(versionId,
				// subscriber.getId(), serviceTrails, true);
				log.info("End Processing Cutover for Subscriber : " + entry.getSubscriberNumber());
			}catch(Exception e) {
			String message = e.getMessage() != null ? e.getMessage() : e.getLocalizedMessage();
			log.error(message, e);
			entry.setError(message, true);
			continue O;
		}
		}

		log.info("Ending Getting Subscriber Input Data");
		return results;
	}
	public void deleteServiceTrails(List<ServiceTrail> serviceTrails) throws UcmdbException {
		deleteServiceTrails(serviceTrails, null);
	}
	
public void deleteServiceTrails(List<ServiceTrail> serviceTrails, String status) throws UcmdbException {
		
		NetStatus netStatus = null;
		SubNetStatus subNetStatus = null;
		
		try
		{
			if(status != null)
			{
				netStatus = UcmdbServiceProvider.getInstance().getNetStatusService().findNetStatusByName(status);
				if(netStatus == null)
					log.error("Status " + status + " not found!");
				else
				{
					List<NepStatusAttribute> sub = new ArrayList<>(UcmdbServiceProvider.getInstance().getNepStatusAttributeService()
							.getNepStatusAttributesByElementTypeAndNetStatus(PointElementType.Pair, status));
					if(sub != null && !sub.isEmpty() && sub.get(0) != null ) {
						List<StatusAttributeSubNetStatusRelation> oo = UcmdbServiceProvider.getInstance().getStatusAttributeSubNetStatusRelationService()
						.findByNepStatusAttribute_Id(sub.get(0).getId());
						if( oo != null && !oo.isEmpty())
							subNetStatus=UcmdbServiceProvider
							.getInstance().getSubNetStatusService().loadById(oo.get(0).getSubNetStatusId());
					}
							
				}
			}
		}
		catch(Exception e)
		{
			log.error(e, e);
		}
		
		for (ServiceTrail trail : serviceTrails)
		{
			try
			{  
				Subscriber sub_= trail.getSubscriber() != null ?
						UcmdbServiceProvider.getInstance().getSubscriberService().loadById(trail.getSubscriber()) :null;
						String subNo =sub_!=null?	sub_.getSubscribreNumber() : "";
				if(trail.getHops() != null)
					for (ServiceTrailHop hop : trail.getHops())
					{

 
						// If OSP connection has other trails then the deleted ones
						boolean isUsed = ospConnectionHasActiveSubscriber(hop.getOspConnectionId(),  subNo,hop.getVersionId());
						InvOspConnection osp  = UcmdbServiceProvider.getInstance()
								.getInvOspConnectionService().loadById(hop.getOspConnectionId());
						if(!isUsed)
						{
							osp.setNetStatus(netStatus.getId());
							osp.setSubNetStatus(subNetStatus.getId());
						}
						if(osp.getInfo()!=null){
							if(osp.getInfo().contains(","+subNo))
								osp.setInfo(osp.getInfo().replace(","+subNo,""));
							else if(osp.getInfo().contains(subNo+","))
								osp.setInfo(osp.getInfo().replace(subNo+",",""));
							else if(osp.getInfo().contains(subNo))
								osp.setInfo(osp.getInfo().replace(subNo,""));
							
						}
						UcmdbServiceProvider.getInstance()
						.getOspConnectionService().saveOspConnection(osp, hop.getVersionId());
					}
		/*		log.info("Deleting hops for trail : " + (trail.getTrailLabel()!=null?trail.getTrailLabel(): trail.getServiceType()) +
						(trail.getSubscriber()!=null? (" For subscriber : "+sub_.getSubscribreNumber())
								: trail.getRequest()!=null? (" For Request : "+sub_.getRequestNo()):""));
				*/
				log.info("Hops count: " + (trail.getHops()!=null? trail.getHops().size():0));
				trail.getHops().forEach(hop ->{
					UcmdbServiceProvider.getInstance().getServiceTrailHopService().delete(hop);
					
				});
				
				trail.setHops(null);
				
				log.info("Start deleting trail : " + (trail.getTrailLabel()!=null?trail.getTrailLabel(): trail.getServiceType()));
				UcmdbServiceProvider.getInstance().getServiceTrailService().delete( trail);
				log.info("End deleting trail : " + (trail.getTrailLabel()!=null?trail.getTrailLabel(): trail.getServiceType()));
				
			}
			catch(Exception e)
			{
				throw new UcmdbException("Error while deleting trail " + trail.getTrailLabel() + (trail.getSubscriber()!=null? (" For subscriber : "+trail.getSubscriber())
						: trail.getRequest()!=null? (" For Request : "+ trail.getRequest()):"") + " :" + e.getMessage());
			}
		}
	}

private void validateTrail(ServiceTrail trail) throws UcmdbException {
	
	if(trail.getTrailLabel() == null || trail.getTrailLabel().isEmpty())
		throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "trailLabel"));
	if(trail.getServiceType() == null)
		throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "serviceType"));
	if(trail.getStatus() == null)
		throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "status"));
	List<ServiceTrailHop> hops = UcmdbServiceProvider.getInstance()
			.getServiceTrailHopService().findAnyMatching(QServiceTrailHop.serviceTrailHop.serviceTrailId.eq(trail.getId()));
	if(hops == null || hops.isEmpty())
		throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "hops"));
	for (ServiceTrailHop hop : hops)
		UcmdbServiceProvider.getInstance().getServiceTrailHopService().validateTrailHop(hop);
	
}


private boolean validateOldExchangeAndCabinet(CutoverInput entry, TransferredServiceTrail oldTrail,
		Exchange oldExchange, Mdf oldCabinet) {
	String message = null;
	String subscriberExchange = oldTrail.getExchange();
	if (oldExchange!= null && (subscriberExchange == null || !oldExchange.getCode().equals(subscriberExchange))) {
		message = UcmdbI18nManager.getTextParam("Subscriber Number: " + oldTrail.getSubscriber().getSubscribreNumber()
				+ " is on a different Exchange: " + subscriberExchange + " than the input Old Exchange in UI: "
				+ oldExchange);
		log.info(message);
		entry.setError(message, true);
		return false;
	}

	String subscriberCabinet = null;
	for (TransferredServiceTrailHop hop : oldTrail.getHops()) {
		if ("IDF".equalsIgnoreCase(hop.getOspConnection().getNode1TypeCategory()))
			subscriberCabinet = hop.getOspConnection().getNode1Code();
		if ("IDF".equalsIgnoreCase(hop.getOspConnection().getNode2TypeCategory()))
			subscriberCabinet = hop.getOspConnection().getNode2Code();
	}
	if (oldCabinet!= null && (subscriberCabinet == null || !oldCabinet.getCode().equals(subscriberCabinet))) {
		message = UcmdbI18nManager.getTextParam("Subscriber Number: " + oldTrail.getSubscriber().getSubscribreNumber()
				+ " is on a different Cabinet: " + subscriberCabinet + " than the input Old Cabinet in UI: "
				+ oldCabinet);
		log.info(message);
		entry.setError(message, true);
		return false;
	}
	return true;
}

private boolean isValid(CutoverInput input, Map<String, NodeInterfaceBean> voicePortBySubno, Map<String, NodeInterfaceBean> dataPortBySubno) {
	String subscriberNumber = input.getSubscriberNumber();
	if (subscriberNumber == null || subscriberNumber.trim().isEmpty()) {
		log.info(UcmdbI18nManager.getTextParam("exception.exchange.missing.mandatoryFields", "Subscriber Number"));
		input.setError(UcmdbI18nManager.getTextParam("exception.exchange.missing.mandatoryFields", "Subscriber Number"),
				true);
		return false;
	}

	Subscriber subscriber = UcmdbServiceProvider.getInstance().getSubscriberService().findByNameOrObjectId(subscriberNumber);
	if (subscriber == null) {
		log.info(UcmdbI18nManager.getTextParam("exception.service.trail.invalid.value.for.subscriber", subscriberNumber,
				"Subscriber Number"));
		input.setError(UcmdbI18nManager.getTextParam("exception.service.trail.invalid.value.for.subscriber",
				subscriberNumber, "Subscriber Number"), true);
		return false;
	}
					
	String device_name_v = input.getDevice_name_v();
	if (device_name_v == null || device_name_v.trim().isEmpty()) {
		log.info(UcmdbI18nManager.getTextParam("exception.exchange.missing.mandatoryFields", "device_name_v"));
		input.setError(UcmdbI18nManager.getTextParam("exception.exchange.missing.mandatoryFields", "device_name_v"),
				true);
		return false;
	}

	String mdfh_code = input.getMdfh_code();
	if (mdfh_code == null || mdfh_code.trim().isEmpty()) {
		log.info(UcmdbI18nManager.getTextParam("exception.exchange.missing.mandatoryFields", "mdfh_code"));
		input.setError(UcmdbI18nManager.getTextParam("exception.exchange.missing.mandatoryFields", "mdfh_code"), true);
		return false;
	}

	InvNetworkElement newMsan = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
			
			.findByNameOrObjectId(device_name_v);
	/*if (newMsan == null)
		newMsan = mduCache.findByNameOrObjectId(device_name_v);
	
	if(newMsan == null)
		newMsan = bontCache.findByNameOrObjectId(device_name_v);
*/
	if (newMsan == null) {
		log.info(UcmdbI18nManager.getTextParam("exception.service.trail.invalid.value.for.subscriber", "Subscriber",
				subscriberNumber, "New Voice Active NE", newMsan));
		input.setError(UcmdbI18nManager.getTextParam("exception.service.trail.invalid.value.for.subscriber",
				"Subscriber", subscriberNumber, "New Voice Active NE", newMsan), true);
		return false;
	}

	String newMsanPort = getPortFromTid(input.getTid());
	if (newMsanPort == null) {
		log.info(UcmdbI18nManager.getTextParam("exception.exchange.missing.mandatoryFields", "New Port"));
		input.setError(UcmdbI18nManager.getTextParam("exception.exchange.missing.mandatoryFields", "New Port"), true);
		return false;
	}

	NodeInterfaceBean nodeInterfaceBean = UcmdbServiceProvider.getInstance().getNodeInterfaceService().getNodeInterfaceByKey(newMsan, newMsanPort);
	if (nodeInterfaceBean == null) {
		log.info(UcmdbI18nManager.getTextParam("exception.service.trail.invalid.value.for.subscriber", "Subscriber",
				subscriberNumber, "New Voice Port", newMsanPort));
		input.setError(UcmdbI18nManager.getTextParam("exception.service.trail.invalid.value.for.subscriber",
				"Subscriber", subscriberNumber, "New Voice Port", newMsanPort), true);
		return false;
	}

	voicePortBySubno.put(subscriberNumber, nodeInterfaceBean);
	log.info("Found voice port " + nodeInterfaceBean.getKey() + " for the subscriber: " + subscriberNumber);

	NodeInterfaceBean dataInterface = null;
	if (input.getDevice_name_d() != null && !input.getDevice_name_d().trim().isEmpty()
			&& !input.getDevice_name_d().equals(input.getDevice_name_v())) {
		InvNetworkElement dataDevice = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
				
				.findByNameOrObjectId(input.getDevice_name_d());
	/*	if (dataDevice == null)
			dataDevice = mduCache.findByNameOrObjectId(input.getDevice_name_d());
		
		if (dataDevice == null)
			dataDevice = bontCache.findByNameOrObjectId(input.getDevice_name_d());
*/
		if (dataDevice == null) {
			log.info(UcmdbI18nManager.getTextParam("exception.service.trail.invalid.value.for.subscriber", "Subscriber",
					subscriberNumber, "New Data Active NE", input.getDevice_name_d()));
			input.setError(UcmdbI18nManager.getTextParam("exception.service.trail.invalid.value.for.subscriber",
					"Subscriber", subscriberNumber, "New Data Active NE", input.getDevice_name_d()), true);
			return false;
		}

		dataInterface = UcmdbServiceProvider.getInstance().getNodeInterfaceService().getNodeInterfaceByKey(dataDevice, newMsanPort);

		if (dataInterface == null)
			log.info("Could not find " + newMsanPort + "for the node : " + dataDevice
					+ "using : getNodeInterfaceByKey()");

	}
	if (dataInterface == null) {
		log.info("Trying to find equivelent data port having the key: " + nodeInterfaceBean.getKey());

		List<NodeInterfaceBean> dataBeans = null;
		
			dataBeans = UcmdbServiceProvider.getInstance().getVersionService().getEquivalentPorts(newMsan.getVersionId(), nodeInterfaceBean);
		

		if (dataBeans == null)
			log.info("Could not find active node port d: " + newMsanPort);
		else {
			for (NodeInterfaceBean port : dataBeans) {
				log.info("The port: " + port.getName() + " was selected for the key " + newMsanPort
						+ " for the node " + port.getNode().getObjectId());
			}
		}

		if (input.getDevice_name_d() != null && !input.getDevice_name_d().trim().isEmpty())
			dataInterface = dataBeans == null ? null
					: dataBeans.stream()
							.filter(item -> (item.getInterfaceType().isXDSL()
									|| NodeInterfaceType.COMBO.equals(item.getInterfaceType()))
									&& item.getKey().equals(newMsanPort)
									&& input.getDevice_name_d().equalsIgnoreCase(item.getNode().getName()))
							.findFirst().orElse(null);

		if (dataInterface == null)
			dataInterface = dataBeans == null ? null
					: dataBeans.stream()
							.filter(item -> (item.getInterfaceType().isXDSL()
									|| NodeInterfaceType.COMBO.equals(item.getInterfaceType()))
									&& item.getKey().equals(newMsanPort))
							.findFirst().orElse(null);

		if (dataInterface == null) {
			log.info("Could not find active data port : " + newMsanPort);
			input.setError(UcmdbI18nManager.getTextParam("exception.service.trail.invalid.value.for.subscriber",
					"Subscriber", subscriberNumber, "New Data Port", newMsanPort), true);
			return false;
		}
		input.setDevice_name_d(dataInterface.getNode().getName());
	}
	if (dataInterface != null)
		dataPortBySubno.put(subscriberNumber, dataInterface);
//	}

	return true;
}



private List<NodeInterfaceBean> findMSANPort(CutoverInput cutoverInput, ServiceType serviceType,
		Map<String, NodeInterfaceBean> voicePortBySubscriber, Map<String, NodeInterfaceBean> dataPortBySubscriber) {

	List<NodeInterfaceBean> result = new ArrayList<>();

	{

		NodeInterfaceBean nodeInterfaceBean = null;
		BoardType boardType =null;
		switch (serviceType) {
		case Voice:
			nodeInterfaceBean = voicePortBySubscriber.get(cutoverInput.getSubscriberNumber());
			if (nodeInterfaceBean == null)
				log.info("Could not find a voice interface for the subscriber: " + cutoverInput.getSubscriberNumber()
						+ " for the tid : " + cutoverInput.getTid());

			boardType = UcmdbServiceProvider.getInstance().getBoardTypeService()
					.findByBoardTypeCode(nodeInterfaceBean.getBoardBean().getBoardView().getBoardTypeCode());

			if (nodeInterfaceBean != null) {
				log.info("The selected voice interface for the subscriber " + cutoverInput.getSubscriberNumber()
						+ " for the device: " + cutoverInput.getDevice_name_v() + " for the tid: "
						+ cutoverInput.getTid() + " is: " + nodeInterfaceBean.getName());
				if (NodeInterfaceType.POTS.equals(nodeInterfaceBean.getInterfaceType())
						|| NodeInterfaceType.COMBO.equals(nodeInterfaceBean.getInterfaceType())) {
					if (nodeInterfaceBean.getBoardBean() != null && boardType.getIsVoiceCapable())
						result.add(nodeInterfaceBean);
					else
						log.info("The board for the interface: " + nodeInterfaceBean.getName()
								+ " is not voice capable!");
				} else
					log.info("The nodeinterface: " + nodeInterfaceBean.getName() + " type is: "
							+ nodeInterfaceBean.getInterfaceType() + ". This type is neither POTS nor Combo.");
			} 			break;
		case Data:
			nodeInterfaceBean = dataPortBySubscriber.get(cutoverInput.getSubscriberNumber());

			 boardType = UcmdbServiceProvider.getInstance()
					.getBoardTypeService()
					.findByBoardTypeCode(nodeInterfaceBean.getBoardBean().getBoardView().getBoardTypeCode());
		
			if (nodeInterfaceBean != null) {
				log.info("The selected data interface for the subscriber " + cutoverInput.getSubscriberNumber()
						+ " for the device: " + cutoverInput.getDevice_name_d() + " for the tid: "
						+ cutoverInput.getTid() + " is: " + nodeInterfaceBean.getName());
				if (nodeInterfaceBean.getBoardBean()!=null && boardType.getIsDataCapable()) {
					if (nodeInterfaceBean.getInterfaceType().isXDSL()
							|| NodeInterfaceType.COMBO.equals(nodeInterfaceBean.getInterfaceType())) {
						result.add(nodeInterfaceBean);
						log.info("The selected nodeinterface: " + nodeInterfaceBean.getID_NPT());
					} else
						log.info("The nodeinterface: " + nodeInterfaceBean.getName() + " type is: "
								+ nodeInterfaceBean.getInterfaceType() + ". This type is neither XDSL nor Combo.");
				} else
					log.info("The board for the interface: " + nodeInterfaceBean.getName()
							+ " is not data capable!");
			} else
				log.info("Could not find a data interface for the subscriber: " + cutoverInput.getSubscriberNumber()
						+ " for the tid : " + cutoverInput.getTid());
			break;
		case CopperCombo:
			nodeInterfaceBean = voicePortBySubscriber.get(cutoverInput.getSubscriberNumber());

			 boardType = UcmdbServiceProvider.getInstance()
					.getBoardTypeService()
					.findByBoardTypeCode(nodeInterfaceBean.getBoardBean().getBoardView().getBoardTypeCode());
		
			if (nodeInterfaceBean != null)
				if (NodeInterfaceType.COMBO.equals(nodeInterfaceBean.getInterfaceType()))
					result.add(nodeInterfaceBean);
			break;
		case Data_IPTV:
		case IPTV:
			nodeInterfaceBean = dataPortBySubscriber.get(cutoverInput.getSubscriberNumber());

			 boardType = UcmdbServiceProvider.getInstance()
					.getBoardTypeService()
					.findByBoardTypeCode(nodeInterfaceBean.getBoardBean().getBoardView().getBoardTypeCode());
		
			if (nodeInterfaceBean != null)
				if (NodeInterfaceType.VDSL.equals(nodeInterfaceBean.getInterfaceType())
						|| NodeInterfaceType.VDSL2.equals(nodeInterfaceBean.getInterfaceType()))
					if (nodeInterfaceBean.getBoardBean()!= null && boardType.getIsIPTVCapable())
						result.add(nodeInterfaceBean);
		default:
			if (boardType.getIsMplsCapable())
				result.add(nodeInterfaceBean);
			break;
		}

		if (serviceType.equals(ServiceType.CopperCombo) && result.isEmpty()) {
			NodeInterfaceBean voicePort = voicePortBySubscriber.get(cutoverInput.getSubscriberNumber());
			NodeInterfaceBean dataPort = dataPortBySubscriber.get(cutoverInput.getSubscriberNumber());

			if (voicePort != null && dataPort != null) {
				result.add(voicePort);
				result.add(dataPort);
			}

		}

	}

	return result;
}


private ServiceTrailInput getServiceTrailInput(TransferredServiceTrail oldTrail) {
	ServiceTrailInput result = new ServiceTrailInput();

	for (TransferredServiceTrailHop hop : oldTrail.getHops()) {
		if (hop.getOspConnection() == null)
			continue;

		int order = -1;
		if (hop.getOrder() != null)
			order = hop.getOrder().intValue();

		String dpId = null;
		String dpCode = null;

		if (hop.getOspConnection().getNode1Type().equals(PossibleNodeType.MDF) && CopperDistributionCategoryType.DP
				.toString().equals(hop.getOspConnection().getNode1TypeCategory())) {
			dpId = hop.getOspConnection().getNode1ObjectId();
			dpCode = hop.getOspConnection().getNode1Code();
		}

		if (hop.getOspConnection().getNode2Type().equals(PossibleNodeType.MDF) && CopperDistributionCategoryType.DP
				.toString().equals(hop.getOspConnection().getNode2TypeCategory())) {
			dpId = hop.getOspConnection().getNode2ObjectId();
			dpCode = hop.getOspConnection().getNode2Code();
		}

		String cabinetId = null;
		String cabinetCode = null;

		if (hop.getOspConnection().getNode1Type().equals(PossibleNodeType.MDF) && CopperDistributionCategoryType.IDF
				.toString().equals(hop.getOspConnection().getNode1TypeCategory())) {
			cabinetId = hop.getOspConnection().getNode1ObjectId();
			cabinetCode = hop.getOspConnection().getNode1Code();
		}

		if (hop.getOspConnection().getNode2Type().equals(PossibleNodeType.MDF) && CopperDistributionCategoryType.IDF
				.toString().equals(hop.getOspConnection().getNode2TypeCategory())) {
			cabinetId = hop.getOspConnection().getNode2ObjectId();
			cabinetCode = hop.getOspConnection().getNode2Code();
		}

		PossibleNodeType nodeType = null;
		String typeCategory = null;
		String mdfhId = null;
		String mdfhCode = null;

		if (hop.getOspConnection().getNode1Type().equals(PossibleNodeType.MultiTechnologyAccess)
				|| hop.getOspConnection().getNode1Type().equals(PossibleNodeType.MDU)
				|| hop.getOspConnection().getNode1Type().equals(PossibleNodeType.ONT)) {
			nodeType = hop.getOspConnection().getNode1Type();
			typeCategory = hop.getOspConnection().getNode1TypeCategory();
			mdfhId = hop.getOspConnection().getNode2ObjectId();
			mdfhCode = hop.getOspConnection().getNode2Code();
		}

		if (hop.getOspConnection().getNode2Type().equals(PossibleNodeType.MultiTechnologyAccess)
				|| hop.getOspConnection().getNode2Type().equals(PossibleNodeType.MDU)
				|| hop.getOspConnection().getNode2Type().equals(PossibleNodeType.ONT)) {
			nodeType = hop.getOspConnection().getNode2Type();
			typeCategory = hop.getOspConnection().getNode2TypeCategory();
			mdfhId = hop.getOspConnection().getNode1ObjectId();
			mdfhCode = hop.getOspConnection().getNode1Code();
		}

		String exchangeId = oldTrail.getExchange();

		if (dpId != null && !dpId.isEmpty()) {

			if (order <= 2) {
				result.setDpId(dpId);
				result.setDpCode(dpCode);
			} else {
				result.setDpBId(dpId);
				result.setDpBCode(dpCode);
			}
		}
		if (cabinetId != null && !cabinetId.isEmpty()) {
			if (order <= 2) {
				result.setCabinetId(cabinetId);
				result.setCabinetCode(cabinetCode);
			} else {
				result.setCabinetBId(cabinetId);
				result.setCabinetBCode(cabinetCode);
			}
		}

		if (exchangeId != null && !exchangeId.isEmpty()) {
			if (order <= 2)
				result.setExchangeId(exchangeId);
			else
				result.setExchangeBId(exchangeId);
		}

		if (nodeType != null) {
			if (order <= 2) {
				result.setNodeAType(nodeType);
				result.setTypeCategoryA(typeCategory);
			} else {
				result.setNodeBType(nodeType);
				result.setTypeCategoryB(typeCategory);
			}
		}

		if (mdfhId != null && !mdfhId.isEmpty()) {
			if (order <= 2) {
				result.setMdfHId(mdfhId);
				result.setMdfHCode(mdfhCode);
			} else {
				result.setMdfHBId(mdfhId);
				result.setMdfHBCode(mdfhCode);
			}
		}

	}

	return result;
}

public void fillHops(ServiceTrailInput serviceTrailInput, TransferredServiceTrail oldTrail) {
	for (TransferredServiceTrailHop hop : oldTrail.getHops()) {
		if (hop.getOspConnection() == null)
			continue;

		int order = -1;
		if (hop.getOrder() != null)
			order = hop.getOrder().intValue();

		if (hop.getOspConnection().getNode1Type().equals(PossibleNodeType.MDU)
				|| hop.getOspConnection().getNode1Type().equals(PossibleNodeType.MultiTechnologyAccess)
				|| hop.getOspConnection().getNode2Type().equals(PossibleNodeType.MDU)
				|| hop.getOspConnection().getNode2Type().equals(PossibleNodeType.MultiTechnologyAccess)) {
			if (order <= 2) {
				ServiceType serviceType = oldTrail.getServiceType();
				switch (serviceType) {
				case Data:
					serviceTrailInput.getDataPairsToBeReused().add(hop.getOspConnection().getOspConnection());
					break;
				case Voice:
					serviceTrailInput.getVoicePairsToBeReused().add(hop.getOspConnection().getOspConnection());
					break;
				case CopperCombo:
					serviceTrailInput.getDataPairsToBeReused().add(hop.getOspConnection().getOspConnection());
					serviceTrailInput.getVoicePairsToBeReused().add(hop.getOspConnection().getOspConnection());
					break;
				default:
					serviceTrailInput.getActivePairsToBeReused().add(hop.getOspConnection().getOspConnection());
					break;

				}
			} else {
				serviceTrailInput.getActiveBPairsToBeReused().add(hop.getOspConnection().getOspConnection());
			}

		}

		else if ((CopperDistributionCategoryType.MDF.toString()
				.equals(hop.getOspConnection().getNode1TypeCategory())
				&& CopperDistributionCategoryType.IDF.toString()
						.equals(hop.getOspConnection().getNode2TypeCategory()))
				|| (CopperDistributionCategoryType.MDF.toString()
						.equals(hop.getOspConnection().getNode2TypeCategory())
						&& CopperDistributionCategoryType.IDF.toString()
								.equals(hop.getOspConnection().getNode1TypeCategory()))) {
			if (order <= 2) {
				if (hop.getOspConnection().getNode1ObjectId().equals(serviceTrailInput.getCabinetId())
						|| hop.getOspConnection().getNode2ObjectId().equals(serviceTrailInput.getCabinetId()))
					serviceTrailInput.getPrimaryPairs1ToBeReused().add(hop.getOspConnection().getOspConnection());
				else if (hop.getOspConnection().getNode1ObjectId().equals(serviceTrailInput.getCabinet2Id())
						|| hop.getOspConnection().getNode2ObjectId().equals(serviceTrailInput.getCabinet2Id()))
					serviceTrailInput.getPrimaryPairs2ToBeReused().add(hop.getOspConnection().getOspConnection());
			} else {
				if (hop.getOspConnection().getNode1ObjectId().equals(serviceTrailInput.getCabinetBId())
						|| hop.getOspConnection().getNode2ObjectId().equals(serviceTrailInput.getCabinetBId()))
					serviceTrailInput.getPrimaryPairsB1ToBeReused().add(hop.getOspConnection().getOspConnection());
				else if (hop.getOspConnection().getNode1ObjectId().equals(serviceTrailInput.getCabinet2BId())
						|| hop.getOspConnection().getNode2ObjectId().equals(serviceTrailInput.getCabinet2BId()))
					serviceTrailInput.getPrimaryPairsB2ToBeReused().add(hop.getOspConnection().getOspConnection());

			}
		}

		else if ((CopperDistributionCategoryType.IDF.toString()
				.equals(hop.getOspConnection().getNode1TypeCategory())
				&& CopperDistributionCategoryType.DP.toString()
						.equals(hop.getOspConnection().getNode2TypeCategory()))
				|| (CopperDistributionCategoryType.IDF.toString()
						.equals(hop.getOspConnection().getNode2TypeCategory())
						&& CopperDistributionCategoryType.DP.toString()
								.equals(hop.getOspConnection().getNode1TypeCategory()))) {
			if (order <= 2) {
				if (hop.getOspConnection().getNode1ObjectId().equals(serviceTrailInput.getDpId())
						|| hop.getOspConnection().getNode2ObjectId().equals(serviceTrailInput.getDpId()))
					serviceTrailInput.getSecondaryPairs1ToBeReused().add(hop.getOspConnection().getOspConnection());
				else if (hop.getOspConnection().getNode1ObjectId().equals(serviceTrailInput.getDp2Id())
						|| hop.getOspConnection().getNode2ObjectId().equals(serviceTrailInput.getDp2Id()))
					serviceTrailInput.getSecondaryPairs2ToBeReused().add(hop.getOspConnection().getOspConnection());
			} else {
				if (hop.getOspConnection().getNode1ObjectId().equals(serviceTrailInput.getDpBId())
						|| hop.getOspConnection().getNode2ObjectId().equals(serviceTrailInput.getDpBId()))
					serviceTrailInput.getSecondaryPairsB1ToBeReused()
							.add(hop.getOspConnection().getOspConnection());
				else if (hop.getOspConnection().getNode1ObjectId().equals(serviceTrailInput.getDp2BId())
						|| hop.getOspConnection().getNode2ObjectId().equals(serviceTrailInput.getDp2BId()))
					serviceTrailInput.getSecondaryPairsB2ToBeReused()
							.add(hop.getOspConnection().getOspConnection());
			}
		}

	}

}

private boolean addError(OspConnection osp, CutoverInput input, String ospName) {
	if (osp.getElement1Id() == null || osp.getElement1Id().isEmpty()) {
		log.info(ospName + " element 1 id is null. Connection ID: " + osp.getId() + " type: "
				+ osp.getElement1Type());
		input.setError("Could not create " + ospName + " connection. Internal error!", true);
		return true;
	}
	if (osp.getElement2Id() == null || osp.getElement2Id().isEmpty()) {
		log.info(ospName + " element 2 id is null. Connection ID: " + osp.getId() + " type: "
				+ osp.getElement2Type());
		input.setError("Could not create " + ospName + " connection. Internal error!", true);
		return true;
	}
	return false;
}
public List<ServiceTrail> getServiceTrailsForSubscribers( List<String> subscriberIds,String versionId) throws UcmdbException {
	
//	// Old implementation before LS-529 fix
//	List<ServiceTrail> trails = IterableConverter.toList(NepRegistry.getVersion().getServiceTrailRepository().findAllWhere(versionId,
//	        QServiceTrail.serviceTrail.subscriber.isNotNull().and(QServiceTrail.serviceTrail.subscriber.id.in(subscriberIds))));

	// LS-529 fix
	List<ServiceTrail> trails = new ArrayList<>();
	try {
		trails = findAnyMatching(QServiceTrail.serviceTrail.subscriber.isNotNull()
						.and(QServiceTrail.serviceTrail.subscriber.in(subscriberIds)));

	} catch (Exception e) {
		log.error("An unexpected error occurred while loading ServiceTrails for subscribers " + subscriberIds
				+ ". Returning an empty list of trails.", e);
		return new ArrayList<>(); // Explicitly return empty list if a severe loading error occurred
	}
	// End LS-529 fix
        
	for (ServiceTrail serviceTrail : trails)
	{
	/*	serviceTrail.setHops(_setServiceTrailHopProxyAttributes(serviceTrail.getHops()));
		serviceTrail.setSubscriberserviceTrail.getSubscriber()));*/
	}
	
	return trails;
}

public List<TransferredServiceTrail> getTransferredServiceTrailListBySubscriberNos(Collection<String> subscriberNos, String versionId) throws UcmdbException {
	try
	{
		List<TransferredServiceTrail> result = new ArrayList<>();
		List<String> subscriberIds = UcmdbServiceProvider.getInstance().getSubscriberService()._getSubscriberIds(subscriberNos);
		List<ServiceTrail> serviceTrails = getServiceTrailsForSubscribers( subscriberIds,versionId);
		
		if(serviceTrails != null && !serviceTrails.isEmpty())
			result = convertToTransferredServiceTrails( serviceTrails,versionId);
		
		return result;
	}
	catch(Exception e)
	{
		log.error(UcmdbI18nManager.getTextParam("general.exception.error.loading", "Trails") + e.getMessage(), e);
		throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.error.loading", "Trails") + e.getMessage());
	}
}
public Map<String, String> getVaprocCmdValueByName(String subno, Set<String> acceptableServiceTypes, String additionalService, String versionId) throws UcmdbException {
	Map<String, String> cmdvalueByName = new HashMap<>();
	Map<String, String> additionalcmdvalueByName = new HashMap<>();
	Map<String, String> result = new HashMap<>();
	List<TransferredServiceTrail> transferredServiceTrails = null;
	List<ServiceType> acceptableServiceTypes1 = acceptableServiceTypes.stream().map( e-> ServiceType.valueOf(e)).collect(Collectors.toList());
	ServiceType additionalService1 = ServiceType.valueOf(additionalService);
	try
	{
		transferredServiceTrails = getTransferredServiceTrailListBySubscriberNos(Arrays.asList(subno), versionId);
		
		if(transferredServiceTrails != null && !transferredServiceTrails.isEmpty())
		{
			
			for (TransferredServiceTrail trail : transferredServiceTrails)
			{
				
				if(!acceptableServiceTypes1.contains(trail.getServiceType()) && !(additionalService1 != null && additionalService1.equals(trail.getServiceType())))
					continue;
				
				for (TransferredServiceTrailHop hop : trail.getHops())
				{
					
					if(hop.getOspConnection() == null)
						continue;
					
					if(PossibleNodeType.MDU.equals(hop.getOspConnection().getNode1Type()) || PossibleNodeType.MultiTechnologyAccess.equals(hop.getOspConnection().getNode1Type())
					        || PossibleNodeType.ONT.equals(hop.getOspConnection().getNode1Type()))
					{
						if(additionalService1 != null && additionalService1.equals(trail.getServiceType()))
						{
							Set<String> nodeIds = new HashSet<>();
							nodeIds.add(hop.getOspConnection().getOspConnection().getNodeId());
							Map<String, List<Map<String, String>>> mgpstncommands = UcmdbServiceProvider.getInstance().getQosConfigurationItemService().getCmdParameterValueByCmdName(nodeIds, "MGPSTNUSER", versionId);
							Map<String, List<Map<String, String>>> mgidcommands = UcmdbServiceProvider.getInstance().getQosConfigurationItemService().getCmdParameterValueByCmdName(nodeIds, "IFH248", versionId);
							Map<String, List<Map<String, String>>> mgBracommands =UcmdbServiceProvider.getInstance().getQosConfigurationItemService().getCmdParameterValueByCmdName(nodeIds, "MGBRAUSER", versionId);
							if(mgpstncommands.containsKey(hop.getOspConnection().getOspConnection().getNodeId()))
								additionalcmdvalueByName.putAll(mgpstncommands.get(hop.getOspConnection().getOspConnection().getNodeId()).stream()
								        .filter(e -> e.get("PORTMGPSTNUSER") != null && e.get("PORTMGPSTNUSER").equals(hop.getOspConnection().getPort1Key())).findFirst()
								        .orElse(new HashMap<String, String>()));
							if(mgidcommands.containsKey(hop.getOspConnection().getOspConnection().getNodeId())
							        && !mgidcommands.get(hop.getOspConnection().getOspConnection().getNodeId()).isEmpty())
								additionalcmdvalueByName.putAll(mgidcommands.get(hop.getOspConnection().getOspConnection().getNodeId()).iterator().next());
							if(mgBracommands.containsKey(hop.getOspConnection().getOspConnection().getNodeId()))
								additionalcmdvalueByName.putAll(mgBracommands.get(hop.getOspConnection().getOspConnection().getNodeId()).stream()
								        .filter(e -> e.get("MGBRAUSER-PORT") != null && e.get("MGBRAUSER-PORT").equals(hop.getOspConnection().getPort1Key())).findFirst()
								        .orElse(new HashMap<String, String>()));
						}
						else
							cmdvalueByName.putAll(_fillVaprocData(result, hop.getOspConnection().getOspConnection().getNodeId(), hop.getOspConnection().getNode1Name(),
							        hop.getOspConnection().getNode1ObjectId(), hop.getOspConnection().getPort1Key(), versionId));
						break;
					}
					
					if(PossibleNodeType.MDU.equals(hop.getOspConnection().getNode2Type()) || PossibleNodeType.MultiTechnologyAccess.equals(hop.getOspConnection().getNode2Type())
					        || PossibleNodeType.ONT.equals(hop.getOspConnection().getNode2Type()))
					{
						if(additionalService1 != null && additionalService1.equals(trail.getServiceType()))
						{
							Set<String> nodeIds = new HashSet<>();
							nodeIds.add(hop.getOspConnection().getOspConnection().getNode2Id());
							Map<String, List<Map<String, String>>> mgpstncommands = UcmdbServiceProvider.getInstance().getQosConfigurationItemService().getCmdParameterValueByCmdName(nodeIds, "MGPSTNUSER", versionId);
							Map<String, List<Map<String, String>>> mgidcommands = UcmdbServiceProvider.getInstance().getQosConfigurationItemService().getCmdParameterValueByCmdName(nodeIds, "IFH248", versionId);
							Map<String, List<Map<String, String>>> mgBracommands = UcmdbServiceProvider.getInstance().getQosConfigurationItemService().getCmdParameterValueByCmdName(nodeIds, "MGBRAUSER", versionId);
							if(mgpstncommands.containsKey(hop.getOspConnection().getOspConnection().getNode2Id()))
								additionalcmdvalueByName.putAll(mgpstncommands.get(hop.getOspConnection().getOspConnection().getNode2Id()).stream()
								        .filter(e -> e.get("PORTMGPSTNUSER") != null && e.get("PORTMGPSTNUSER").equals(hop.getOspConnection().getPort2Key())).findFirst()
								        .orElse(new HashMap<String, String>()));
							if(mgidcommands.containsKey(hop.getOspConnection().getOspConnection().getNode2Id())
							        && !mgidcommands.get(hop.getOspConnection().getOspConnection().getNode2Id()).isEmpty())
								additionalcmdvalueByName.putAll(mgidcommands.get(hop.getOspConnection().getOspConnection().getNode2Id()).iterator().next());
							if(mgBracommands.containsKey(hop.getOspConnection().getOspConnection().getNode2Id()))
								additionalcmdvalueByName.putAll(mgBracommands.get(hop.getOspConnection().getOspConnection().getNode2Id()).stream()
								        .filter(e -> e.get("MGBRAUSER-PORT") != null && e.get("MGBRAUSER-PORT").equals(hop.getOspConnection().getPort2Key())).findFirst()
								        .orElse(new HashMap<String, String>()));
							
						}
						else
							cmdvalueByName.putAll(_fillVaprocData(result, hop.getOspConnection().getOspConnection().getNode2Id(), hop.getOspConnection().getNode2Name(),
							        hop.getOspConnection().getNode2ObjectId(), hop.getOspConnection().getPort2Key(), versionId));
						break;
					}
				}
				
			}
		}
		
		cmdvalueByName.putAll(result);
		if(!result.isEmpty())
			cmdvalueByName.putAll(additionalcmdvalueByName);
		return cmdvalueByName;
	}
	catch(Exception e)
	{
		log.error(e.getMessage(), e);
		throw new UcmdbException(e.getMessage());
	}
}
private Map<String, String> _fillVaprocData(Map<String, String> result, String nodeId, String nodeName, String nodeObjectId, String portKey, String versionId) throws Exception {
	try
	{
		Map<String, String> resultCmd = new HashMap<>();
		
		String type = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(nodeId).getNodeType().name();
		result.put("DeviceType", type != null ? type.toString() : null);
		result.put("MsanName", nodeName);
		String key = "";
		if(portKey != null)
		{
			String[] indexes = portKey.split("/");
			if(indexes.length == 5)
			{
				if(indexes[1].length() == 1)
					key += "0" + indexes[1] + "-";
				else
					key += indexes[1] + "-";
				
				if(indexes[2].length() == 1)
					key += "0" + indexes[2] + "-";
				else
					key += indexes[2] + "-";
				
				if(indexes[4].length() == 1)
					key += "0" + indexes[4];
				else
					key += indexes[4];
				
			}
		}
		
		result.put("MsanPort", key.isEmpty() ? portKey : key);
		result.put("IpAddr", nodeObjectId);
		Set<String> nodeIds = new HashSet<>();
		nodeIds.add(nodeId);
		Map<String, List<Map<String, String>>> mgpstncommands =UcmdbServiceProvider.getInstance().getQosConfigurationItemService().getCmdParameterValueByCmdName(nodeIds, "MGPSTNUSER", versionId);
		Map<String, List<Map<String, String>>> mgidcommands = UcmdbServiceProvider.getInstance().getQosConfigurationItemService().getCmdParameterValueByCmdName(nodeIds, "IFH248", versionId);
		Map<String, List<Map<String, String>>> mgBracommands = UcmdbServiceProvider.getInstance().getQosConfigurationItemService().getCmdParameterValueByCmdName(nodeIds, "MGBRAUSER", versionId);
		if(mgpstncommands.containsKey(nodeId))
			resultCmd.putAll(
			        mgpstncommands.get(nodeId).stream().filter(e -> e.get("PORTMGPSTNUSER") != null && e.get("PORTMGPSTNUSER").equals(portKey)).findFirst().orElse(new HashMap<String, String>()));
		if(mgidcommands.containsKey(nodeId) && !mgidcommands.get(nodeId).isEmpty())
			resultCmd.putAll(mgidcommands.get(nodeId).iterator().next());
		if(mgBracommands.containsKey(nodeId))
			resultCmd.putAll(
			        mgBracommands.get(nodeId).stream().filter(e -> e.get("MGBRAUSER-PORT") != null && e.get("MGBRAUSER-PORT").equals(portKey)).findFirst().orElse(new HashMap<String, String>()));
		
		return resultCmd;
	}
	catch(Exception e)
	{
		log.error(e.getMessage(), e);
		throw new Exception(e.getMessage());
	}
}

public boolean ospConnectionHasActiveSubscriber(String connectionId, String subNo, String versionId) {
	String status1 = Subscriber.PENDING_INSTALLATION_STATUS.toLowerCase();
	String status2 = Subscriber.ACTIVE_STATUS.toLowerCase();

	List<String> results = getRepository().findActiveOrPendingSubscribersByConnectionAndVersion(connectionId, versionId,
			subNo, status1, status2);

	return !results.isEmpty();
}

public List<LightServiceTrail> convertToLightServiceTrails(String versionId, List<ServiceTrail> serviceTrails) throws UcmdbException {
	try
	{
		
		if(versionId == null || versionId.isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", " Version ID "));
		
		if(serviceTrails == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", " Service Trails "));
		
		for (ServiceTrail serviceTrail : serviceTrails) {
			serviceTrail.setHops(UcmdbServiceProvider.getInstance().getServiceTrailHopService().findByServiceTrailIdAndVersionId(serviceTrail.getId(), versionId));
		}
		List<LightServiceTrail> result = new ArrayList<>();
		
		if(!serviceTrails.isEmpty())
		{
			
			List<String> trailConnectionIds = serviceTrails.parallelStream().filter(o -> o.getHops() != null).flatMap(o -> o.getHops().stream()).map(o -> o.getOspConnectionId()).filter(o -> o != null)
			        .collect(Collectors.toList());
			List<OspConnection>  trailConnections = new ArrayList<OspConnection>();

			
			if(trailConnectionIds != null && !trailConnectionIds.isEmpty())
			{
			    trailConnections = UcmdbServiceProvider.getInstance().getOspConnectionService().findAnyMatching(QOspConnection.ospConnection.id.in(trailConnectionIds));
				trailConnections.forEach(o -> {
					
					if(o.getNetStatus() != null)
						o.setNetStatus(o.getNetStatus());
					if(o.getSubNetStatus() != null)
						o.setSubNetStatus(o.getSubNetStatus());
					
				});
		}
			
		
			
			Boolean isValidTrail = true;
			for (ServiceTrail serviceTrail : serviceTrails) {
				isValidTrail = true;
				Subscriber subscriber = serviceTrail.getSubscriber() != null ? UcmdbServiceProvider.getInstance()
						.getSubscriberService().loadById(serviceTrail.getSubscriber()) : null;
				Request request = serviceTrail.getRequest() != null
						? UcmdbServiceProvider.getInstance().getRequestService().loadById(serviceTrail.getRequest())
						: null;

				LightServiceTrail transferredServiceTrail = new LightServiceTrail(serviceTrail.getTrailLabel(),
						subscriber != null ? subscriber.getSubscribreNumber() : null, serviceTrail.getServiceType(),
						subscriber != null ? subscriber.getServiceTechnology() : null, serviceTrail.getStatus(),
						serviceTrail.getVersionId(), serviceTrail.getWoNo(),
						request != null ? request.getRequestNo() : null, request != null ? request.getTag() : null,
						serviceTrail.getOntConnectivityStatus());			
				
				List<LightServiceTrailHop> transferredServiceTrailHops = new ArrayList<>();
				transferredServiceTrail.setHops(transferredServiceTrailHops);
				
				List<ServiceTrailHop> hops = new ArrayList<>(serviceTrail.getHops());
				Collections.sort(hops, (o1, o2) -> o1.getOrder().compareTo(o2.getOrder()));
				String exc = "", exc2 = "";
	
				for (ServiceTrailHop serviceTrailHop : hops)
				{

					LightServiceTrailHop transferredServiceTrailHop = UcmdbServiceProvider.getInstance().getOspConnectionService().getLightServiceTrailHop(serviceTrailHop);
					if(transferredServiceTrailHop == null)
					{
						isValidTrail = false;
						break;
					}
					else
					{
						_fixDirection(serviceTrail.getServiceType(), serviceTrailHop.getOrder(),
								transferredServiceTrailHop,
								trailConnections.stream()
										.filter(trail -> serviceTrailHop.getOspConnectionId().equals(trail.getId()))
										.findFirst().orElse(null));
						transferredServiceTrailHops.add(transferredServiceTrailHop);

					}
					
					if(!isValidTrail)
						break;
				}
				
				if(isValidTrail)
				{
					result.add(transferredServiceTrail);
					
					for (LightServiceTrailHop hop : transferredServiceTrailHops)
					{
						InvNetworkElement node = UcmdbServiceProvider.getInstance().getInvNetworkElementService().findNodeByVersionIdAndObjectId(versionId, hop.getNode1ObjectId());

						if(node != null)
						{
							String connExc = null;
							
								if(node.getNodeType().equals(PossibleNodeType.MDF) || node.getNodeType().equals(PossibleNodeType.ODF))
								connExc = node.getExchangeCode();
								
						
							
							
							if(connExc != null && !connExc.isEmpty())
							{
								if(exc == null || exc.isEmpty())
									exc = connExc;
								else if((exc2 == null || exc2.isEmpty()) && !exc.equals(connExc))
									exc2 = connExc;
								
								if(exc != null && !exc.isEmpty() && exc2 != null && !exc2.isEmpty())
									break;
							}
						}
					}
					
					transferredServiceTrail.setExchange(exc);
					transferredServiceTrail.setExchange2(exc2);
											
				}
				else
					log.error(serviceTrail.getTrailLabel() + " is not valid !");
				
			}
		}
		return result;
	}
	catch(Exception e)
	{
		log.error("Error while converting trails " + e.getMessage(), e);
		throw new UcmdbException(e);
	}
}

public List<APFeasibiltyResult> checkNewActivationGponTrailFeasibility(Double siteLat, Double siteLong, Double maxApDistanceInMeters, ServiceTypeConfiguration serviceType,
        List<LightServiceTrail> reservedServiceTrailList, Integer numberOfTrails, String versionId) throws UcmdbException {
	
	
	List<APFeasibiltyResult> result =  new ArrayList<>();
	
	log.info("Fetch Nearby APs ");

	List<Odf> aps = UcmdbServiceProvider.getInstance().getExchangeService().getNearbyAp(siteLong, siteLat, maxApDistanceInMeters, versionId);
	
	log.info("End fetching near by APs : "+aps.size());
	
	Set<String> excludedConnections = new HashSet<>();
	
	if(reservedServiceTrailList != null )
		for(LightServiceTrail reservedTrail : reservedServiceTrailList)
		{
			for(LightServiceTrailHop hop : reservedTrail.getHops())
			{
				excludedConnections.add(hop.getOspConnectionId());
			}
		}
	
	
		Function<Odf, APFeasibiltyResult> reductionFunction = ap -> 
	{
		
		
		OpticalSplitter fdh = UcmdbServiceProvider.getInstance().getOpticalSplitterService().findByVersionIdAndElementId(versionId, ap.getParentId());
		
		if(fdh == null)
			return  new APFeasibiltyResult(ap.getCode(), null, ap.getExchangeCode());
		
		APFeasibiltyResult apResult = new APFeasibiltyResult(ap.getCode(), fdh.getCode(), ap.getExchangeCode());
		
		if(ap.getExchangeCode() != null)
	{
		Exchange exc =UcmdbServiceProvider.getInstance().getExchangeService().getExchangeByExchangeCode( ap.getExchangeCode() , versionId);
		if(exc != null)
		{
			if(exc.getMotherExchange() != null && !exc.getMotherExchange().isEmpty())
			{
				apResult.setMotherCode(exc.getMotherExchange());
			}
			else
			{
				apResult.setMotherCode(exc.getCode());
			}
		}
	}
		
		
		final List<OspConnection> secondaryPair = new ArrayList<>();
		log.info("Fetching Secondary Pair for Exchange :  "+ap.getExchangeCode()+" , FDH  "+fdh.getCode()+"  ,AP "+ap.getCode());
		try
		{
			secondaryPair.addAll(UcmdbServiceProvider.getInstance().getOspConnectionService().getSecondaryPair(fdh, ap, versionId, numberOfTrails, excludedConnections));
			
		}
		catch(UcmdbException e)
		{
			log.info(e.getMessage(), e);
		}
		
		if(secondaryPair.size() < numberOfTrails)
		{
			List<NodeInterfaceBean> fdhOntPorts = new ArrayList<>();
//			try
//			{
				//To implement 
//				fdhOntPorts = fiberConnectivityManager.getFreeFdhOntPort(fdh, numberOfTrails - secondaryPair.size(), versionId);
//			}
//			catch(UcmdbException e1)
//			{
//				log.info(e1.getMessage(), e1);
//			}
			
			if(fdhOntPorts.size() < numberOfTrails - secondaryPair.size())
				apResult.setErrorForSecondaryPair((numberOfTrails - secondaryPair.size() - fdhOntPorts.size()) + " extra ont port are needed on fdh");
			else
				apResult.setPrimaryPairAvailable(true);
			
			List<OspPort> apPorts = new ArrayList<>();
			try
			{
				apPorts = UcmdbServiceProvider.getInstance().getOspConnectionService().getFreeAPPort(ap, numberOfTrails, versionId);
			}
			catch(UcmdbException e1)
			{
				log.info(e1.getMessage(), e1);
			}
			
			if(apPorts.size() < numberOfTrails - secondaryPair.size())
				apResult.setErrorForSecondaryPair((numberOfTrails - secondaryPair.size() - apPorts.size()) + " extra ap port are needed");
			
			if(apPorts.size() >= numberOfTrails - secondaryPair.size() && fdhOntPorts.size() >= numberOfTrails - secondaryPair.size())
			{
				Iterator<NodeInterfaceBean> fdhOntPortIterator = fdhOntPorts.iterator();
				Iterator<OspPort> apPortIterator = apPorts.iterator();
				
				while (fdhOntPortIterator.hasNext() && apPortIterator.hasNext() && secondaryPair.size() < numberOfTrails)
					try
					{
						secondaryPair.add(UcmdbServiceProvider.getInstance().getOspConnectionService().createConnectionBetweenNodes(versionId, fdh.getId(), new ActivePort(fdhOntPortIterator.next()), ap.getId(), apPortIterator.next()));
					}
					catch(UcmdbWarning e)
					{
						log.info(e.getMessage(), e);
					}
					catch(UcmdbException e)
					{
						log.info(e.getMessage(), e);
					}
			}
		}
		
		apResult.setSecondaryPairAvailable(secondaryPair != null && secondaryPair.size() >= numberOfTrails);
		
		log.info("End Fetching Secondary Pair for Exchange :  "+ap.getExchangeCode()+" , FDH  "+fdh.getCode()+"  ,AP "+ap.getCode());

		Map<String, List<OspConnection>> secondaryByFdhPort = new HashMap<String, List<OspConnection>>();
		Map<String, OspPort> fdhOltPortById = new HashMap<>();
		
		
		log.info("Grouping Secondary Pairs by FDH OLT port for  Exchange :  "+ap.getExchangeCode()+" , FDH  "+fdh.getCode()+"  ,AP "+ap.getCode());
		for (OspConnection connection : secondaryPair)
		{
			NodeInterfaceBean fdhOntPort = null;
			String ontPortId = null;
			
			if(OspConnectionNodeType.NodeInterface.equals(connection.getElement1Type()))
				ontPortId = connection.getElement1Id();
			else if(OspConnectionNodeType.NodeInterface.equals(connection.getElement2Type()))
				ontPortId = connection.getElement2Id();
			
			String[] keys = ontPortId.split("-");
			if(keys.length == 2)
			{
				//To be implemented 
//				fdhOntPort = NepServices.getPhyInfoService().getNodeInterfaceByKey(fdh, keys[1]);
			}
			else
			{
				//To be implemented 

//				fdhOntPort = NepServices.getVersionService().getNodeInterfaceBean(versionId, ontPortId);
			}
			
			NodeInterfaceBean oltFdhPort = null;
//			try
//			{
				//To be Implemented
//				oltFdhPort = fiberConnectivityManager.getFdhOltPort(fdhOntPort);
//			}
//			catch(UcmdbException e)
//			{
//				log.info(e.getMessage(), e);
//			}
			if(oltFdhPort != null)
			{
				ActivePort port = new ActivePort(oltFdhPort);
				fdhOltPortById.put(port.getId(), port);
				if(!secondaryByFdhPort.containsKey(port.getId()))
					secondaryByFdhPort.put(port.getId(), new ArrayList<>());
				secondaryByFdhPort.get(port.getId()).add(connection);
			}
		}
		log.info("Grouping Secondary Pairs by FDH OLT port for  Exchange :  "+ap.getExchangeCode()+" , FDH  "+fdh.getCode()+"  ,AP "+ap.getCode());

		for (Entry<String, List<OspConnection>> entry : secondaryByFdhPort.entrySet())
		{
			OspPort oltFdhPort = fdhOltPortById.get(entry.getKey());
			if(oltFdhPort != null)
				apResult.setPrimaryPairAvailable(true);

			log.info("Getting active path for  Exchange :  "+ap.getExchangeCode()+" , FDH  "+fdh.getCode()+ " [ "+oltFdhPort.getPortKey()+" ]  ,AP "+ap.getCode());

			
			TransferredServiceTypeConfiguration transferredServiceTypeConfiguration = null;
			try
			{
				transferredServiceTypeConfiguration =getTransferredServiceTypeConfigurationById(serviceType.getId());
			}
			catch(UcmdbException e1)
			{
				log.info(e1.getMessage(), e1);
			}
			
			List<ServiceTrailHop> hops = null;
//			try
//			{
//		To be Implemented		
//				hops = fiberConnectivityManager.getExistingConnectivityToActive(versionId, oltFdhPort, reservedServiceTrailList);
//			}
//			catch(UcmdbException e)
//			{
//				log.info(e.getMessage(),e);
//			}
			
			if(hops == null || hops.isEmpty())
				try
				{
					hops = UcmdbServiceProvider.getInstance().getServiceTrailHopService().getNewConnectivityToActive(versionId, fdh, ap, oltFdhPort, transferredServiceTypeConfiguration);
				}
				catch(UcmdbException e)
				{
					log.info(e.getMessage(),e);
				}
			
			log.info("End Getting active path for  Exchange :  "+ap.getExchangeCode()+" , FDH  "+fdh.getCode()+ " [ "+oltFdhPort.getPortKey()+" ]  ,AP "+ap.getCode());

			if(hops != null && !hops.isEmpty())
			{
				log.info("Converting trails for  Exchange :  "+ap.getExchangeCode()+" , FDH  "+fdh.getCode()+ " [ "+oltFdhPort.getPortKey()+" ]  ,AP "+ap.getCode());
				
				apResult.setActivePairAvailable(true);
				apResult.setPrimaryPairAvailable(true);
				List<ServiceTrail> trails = new ArrayList<>();
				for (OspConnection pair : entry.getValue())
				{
					List<ServiceTrailHop> finalHops = new ArrayList<>(hops);
					finalHops.add(new ServiceTrailHop(pair.getId(), 2, versionId, null));
					ServiceTrail trail = new ServiceTrail("GPON", null, ServiceType.FiberCombo, null, finalHops, null,versionId);
					trails.add(trail);
				}
				try
				{
					apResult.getResult().addAll(convertToLightServiceTrails(versionId, trails));
				}
				catch(UcmdbException e)
				{
					log.info(e.getMessage(), e);
				}
				
				log.info("End Converting trails for  Exchange :  "+ap.getExchangeCode()+" , FDH  "+fdh.getCode()+ " [ "+oltFdhPort.getPortKey()+" ]  ,AP "+ap.getCode());
			}
			else
			{
				apResult.setErrorForActivePair("No free pair is found on active node");
				
			}				
		}
		
		apResult.setDistanceToExchange(getDistanceToExchange(ap.getID_NPT(), ap.getExchangeCode(), versionId));
		return apResult;
	};
		
	if(aps != null)	
	getAPSecondaryPairs(aps, reductionFunction, result);
		
		return result;
}


private Double getDistanceToExchange(String elementId, String exchangeCode, String versionId) {
	ElementAdditionalInfo longInfo = UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().getAdditionalInfoByAttributeByElementId(elementId, "GLONG", versionId);
	ElementAdditionalInfo latInfo =UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().getAdditionalInfoByAttributeByElementId(elementId, "GLAT", versionId);
	
	if(longInfo != null && latInfo != null)
	{
		Double long2 = null;
		try
		{
			long2 = Double.valueOf(longInfo.getValue().trim());
		}
		catch(Exception e)
		{
			
		}
		Double lat2 = null;
		try
		{
			lat2 = Double.valueOf(latInfo.getValue());
			
		}
		catch(Exception e)
		{
			
		}
		
		Exchange exc = UcmdbServiceProvider.getInstance().getExchangeService().getExchangeByExchangeCode(versionId, exchangeCode);
		if(exc != null)
		{
			Site site = UcmdbServiceProvider.getInstance().getSiteService().loadById(exc.getSite());
			GKICoordinateSystem coordSys = GKCoordSysWarehouse.getGeographicCoordinateSystem("geo_wgs84");

			return GKDistance.distance(coordSys, new GKPoint(site.getLongitude(), site.getLatitude()), new GKPoint(long2, lat2));
		}
		

	}
	
	return null;
}

private void getAPSecondaryPairs(List<Odf> dps, Function<Odf, APFeasibiltyResult> reductionFunction, List<APFeasibiltyResult> result) {
	
	ForkJoinPool customPool = new ForkJoinPool(EnvironmentUtil.defaultParallelismLevel());
	
	try
	{
		customPool.submit(() -> dps.parallelStream().forEach(dp -> result.add(reductionFunction.apply(dp)))).get();
	}
	catch(InterruptedException e)
	{
		log.info(e.getMessage(), e);
	}
	catch(ExecutionException e)
	{
		log.info(e.getMessage(), e);
		
	}
	finally
	{
		customPool.shutdown();
	}
	
}

}
