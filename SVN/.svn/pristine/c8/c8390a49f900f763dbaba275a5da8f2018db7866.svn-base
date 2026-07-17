package com.nettom.ace.ucmdb.domain.service.dwdm;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ForkJoinPool;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionCallback;
import org.springframework.transaction.support.TransactionTemplate;

import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.mobinets.nep.client.backend.support.EnvironmentUtil;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.dto.AutoLoadFullOspConnectionsDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.TransferredOspConnection;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.exception.ValidationException;
import com.nettom.ace.ucmdb.domain.model.NepStatusAttribute;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.QNetStatus;
import com.nettom.ace.ucmdb.domain.model.StatusAttributeSubNetStatusRelation;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.CopperDistributionFrameType;
import com.nettom.ace.ucmdb.domain.model.catalog.OdfType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.MTATypeCategory;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.OntTypeCategory;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceType;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.Subscriber;
import com.nettom.ace.ucmdb.domain.model.dwdm.ActivePort;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperDistributionCategoryType;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperPort;
import com.nettom.ace.ucmdb.domain.model.dwdm.FiberDistributionCategoryType;
import com.nettom.ace.ucmdb.domain.model.dwdm.FiberPort;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement.OspConnectionNodeType;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspPort;
import com.nettom.ace.ucmdb.domain.model.dwdm.QOspConnection;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.OpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.network.QServiceTrailHop;
import com.nettom.ace.ucmdb.domain.model.network.ServiceTrail;
import com.nettom.ace.ucmdb.domain.model.network.ServiceTrailHop;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinet;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfMagazine;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfPort;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.odf.OdfCabinet;
import com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine;
import com.nettom.ace.ucmdb.domain.model.odf.OdfPort;
import com.nettom.ace.ucmdb.domain.model.odf.QOdfCabinet;
import com.nettom.ace.ucmdb.domain.model.odf.QOdfMagazine;
import com.nettom.ace.ucmdb.domain.model.odf.QOdfPort;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.serviceType.LightServiceTrailHop;
import com.nettom.ace.ucmdb.domain.model.view.dwdm.InvOspConnection;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.domain.repository.dwdm.OspConnectionRepository;
import com.nettom.ace.ucmdb.domain.service.NodeInterfaceService;
import com.nettom.ace.ucmdb.domain.service.ServiceTrailHopService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.service.model.exception.Port1NotFound;
import com.nettom.ace.ucmdb.service.model.exception.Port2NotFound;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class OspConnectionService extends UcmdbGenericEntityService<OspConnection, String, OspConnectionRepository> {
	private static final Log log = LogFactory.getLog(OspConnectionService.class);
	@Autowired
	private ServiceTrailHopService serviceTrailHopService;
	@Autowired
	private NodeInterfaceService nodeInterfaceService;
	@Autowired
	private TransactionTemplate txTemplate;


	public void deleteOspConnections(Set<String> ospConnectionIds, boolean forceDelete, String versionId)
			throws UcmdbException {
		if (ospConnectionIds != null && !ospConnectionIds.isEmpty() && versionId != null && !versionId.isEmpty()) {
			// List<OspConnection> ospConnections = new ArrayList<>();
			for (String ospConnectionId : ospConnectionIds) {
				OspConnection connection = loadById(ospConnectionId);
				if (connection != null) {
					Collection<ServiceTrailHop> hops = serviceTrailHopService
							.findByOspConnectionIdAndVersionId(ospConnectionId, versionId);
					if (hops != null && hops.size() > 0)
						throw new UcmdbException(
								"OSP Connections cannot be deleted because already used in service trail");

					// ospConnections.add(connection);
					delete(connection);
				} else
					throw new UcmdbException(UcmdbI18nManager.getTextParam(
							"exception.object.of.type.of.id.does.not.exist", "OSP Connection", ospConnectionId));
			}

			/*
			 * for(OspConnection connection : ospConnections) { OspConnectionElement
			 * element1 =
			 * versionService.getOspConnectionElement(versionId,connection.getElement1Id());
			 * OspConnectionElement element2 =
			 * versionService.getOspConnectionElement(versionId,connection.getElement2Id());
			 * // remove connection on element1 if(element1 != null &&
			 * connection.getElement1End() != null) {
			 * if(connection.getElement1End().equals(OspConnection.FRONT))
			 * element1.setFrontConnection(null); else
			 * if(connection.getElement1End().equals(OspConnection.BACK))
			 * element1.setBackConnection(null);
			 * VersionUpdateManager.getInstance().updateOspConnectionElement(versionId,
			 * element1, connection.getElement1Type()); } // remove connection on element2
			 * if(element2 != null && connection.getElement2End() != null) {
			 * if(connection.getElement2End().equals(OspConnection.FRONT))
			 * element2.setFrontConnection(null); else
			 * if(connection.getElement2End().equals(OspConnection.BACK))
			 * element2.setBackConnection(null);
			 * VersionUpdateManager.getInstance().updateOspConnectionElement(versionId,
			 * element2, connection.getElement2Type()); } // remove connection on splice
			 * tray if exist
			 * 
			 * if(connection.getNodeId() != null) { SpliceModule spliceModule =
			 * versionService.getSpliceModule(versionId,connection.getNodeId());
			 * if(spliceModule != null) {
			 * spliceModule.getOspConnections().remove(connection);
			 * VersionUpdateManager.getInstance().addSpliceModule(versionId, spliceModule);
			 * } }
			 * 
			 * VersionUpdateManager.getInstance().deleteOspConnection(versionId,
			 * connection.getId());
			 * getAddPersister().removeOspConnection(connection.getId());
			 * getDeletePersister().addOspConnection(connection);
			 */
		}
	}

	public List<OspConnection> getOspConnectionByElementId(String versionId, String elementId) {
		List<OspConnection> ospConnections = findAnyMatching(
				QOspConnection.ospConnection.versionId.eq(versionId).and(QOspConnection.ospConnection.element2Id
						.eq(elementId).or(QOspConnection.ospConnection.element1Id.eq(elementId))));
		return ospConnections;
	}

	@Transactional
	public OspConnection saveOspConnection(String nodeId, InvOspConnection ospConnection, String versionId) throws UcmdbException {

		return saveOspConnection(ospConnection, versionId);

	}
	@Transactional
	public void saveOspConnection(OspConnection ospConnection) {
		OspConnectionElement element1 = versionService.getOspConnectionElement(ospConnection.getVersionId(),
				ospConnection.getElement1Id());
		OspConnectionElement element2 = versionService.getOspConnectionElement(ospConnection.getVersionId(),
				ospConnection.getElement2Id());
		// save for element 1
		/**
		 * if(ospConnection.getElement1End().equals(OspConnection.BACK))
		 * element1.setBackConnection(ospConnection.getId()); else
		 * if(ospConnection.getElement1End().equals(OspConnection.FRONT))
		 * element1.setFrontConnection(ospConnection.getId()); // save for element 2
		 * if(ospConnection.getElement2End().equals(OspConnection.BACK))
		 * element2.setBackConnection(ospConnection.getId()); else
		 * if(ospConnection.getElement2End().equals(OspConnection.FRONT))
		 * element2.setFrontConnection(ospConnection.getId());
		 **/
		// save connection
		save(ospConnection);
	}

	private void saveOspConnection(String nodeId, List<InvOspConnection> connections, String versionId) {
		
		for (InvOspConnection invOspConnection : connections) {
			try {
				saveOspConnection(invOspConnection, versionId);
			} catch (UcmdbException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

	}

	private boolean validateNodeInterfaceForOspConnection(String nodeId, NodeInterface nodeInterface, String versionId)
			throws ValidationException {
		InvNetworkElement node = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(nodeId);
		if (node != null) {
			if (PossibleNodeType.ODF.equals(node.getNodeType()))
				if (nodeInterface != null && NodeInterfaceType.validateODfPort(nodeInterface.getInterfaceType(),
						nodeInterfaceService.getTechnologies(nodeInterface.getId())))
					return true;
			if (PossibleNodeType.MDF.equals(node.getNodeType()))
				if (nodeInterface != null && NodeInterfaceType.validateMDFPort(nodeInterface.getInterfaceType(),
						nodeInterfaceService.getTechnologies(nodeInterface.getId())))
					return true;
			if (node instanceof TelecomNodeBean<?>)
				return true;
			return false;
		} else
			throw new ValidationException(I18nManager.getText("exception.object.does.not.exist"));
	}

	//@Transactional
	public void deleteOspConnection(String ospConnectionId, boolean forceDelete, String versionId)
			throws UcmdbException {
		OspConnection connection = loadById(ospConnectionId);
		if (connection != null) {
			List<ServiceTrailHop> hops = serviceTrailHopService.findByOspConnectionIdAndVersionId(ospConnectionId,
					versionId);
			if (hops != null && hops.size() > 0)
				if (!forceDelete)
					throw new UcmdbException("OSP Connection cannot be deleted because already used in service trail");
				else {
					hops.forEach(hop -> {
						hop.setVersionId(versionId);
						serviceTrailHopService.delete(hop);
					});
					
				}

			OspConnectionElement element1 = versionService.getOspConnectionElement(versionId,
					connection.getElement1Id());
			OspConnectionElement element2 = versionService.getOspConnectionElement(versionId,
					connection.getElement2Id());
			// remove connection on element1
			if (element1 != null && connection.getElement1End() != null) {
				if (connection.getElement1End().equals(OspConnection.FRONT))
					element1.setFrontConnection(null);
				else if (connection.getElement1End().equals(OspConnection.BACK))
					element1.setBackConnection(null);
				versionService.updateOspConnectionElement(versionId, element1, connection.getElement1Type());
			}
			// remove connection on element2
			if (element2 != null && connection.getElement2End() != null) {
				if (connection.getElement2End().equals(OspConnection.FRONT))
					element2.setFrontConnection(null);
				else if (connection.getElement2End().equals(OspConnection.BACK))
					element2.setBackConnection(null);
				versionService.updateOspConnectionElement(versionId, element2, connection.getElement2Type());
			}

			
			        deleteById(connection.getId());
			   
		} else
			throw new UcmdbException(I18nManager.getText("exception.object.does.not.exist"));
	}
	@Transactional
	public OspConnection saveOspConnection(InvOspConnection ospCon, String versionId) throws UcmdbException {
		OspConnection exisitngOspConnection = findSameConnection(ospCon.toOspConnection(), versionId);

		if (exisitngOspConnection != null) {
			exisitngOspConnection.setNetStatus(ospCon.getNetStatus());
			exisitngOspConnection.setSubNetStatus(ospCon.getSubNetStatus());
			exisitngOspConnection.setInfo(ospCon.getInfo());
			exisitngOspConnection.setChangedby(ospCon.getChangedby());
			exisitngOspConnection.setChangedate(ospCon.getChangedate());
            
			save(exisitngOspConnection);

			return exisitngOspConnection;
		}
		List<OspConnection> connections = findByElement1IdOrElement2Id(versionId, ospCon.getElement1Id());
		
		if(connections != null && !connections.isEmpty())
		{
			boolean isValid = false;
			
			if(OspConnectionNodeType.MdfPort.equals(ospCon.getElement1Type()) || OspConnectionNodeType.OdfPort.equals(ospCon.getElement1Type()))
			{
				if(OspConnectionNodeType.NodeInterface.equals(ospCon.getElement2Type()))
				{
					InvNetworkElement node2 = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(ospCon.getNode2Id());
					for (OspConnection ospConnection : connections)
					{
						String activeId = ospConnection.getElement1Id().equals(ospCon.getElement1Id()) ? ospConnection.getNode2Id() : ospConnection.getNodeId();
						String activePortId = ospConnection.getElement1Id().equals(ospCon.getElement1Id()) ? ospConnection.getElement2Id() : ospConnection.getElement1Id();
						
						InvNetworkElement active = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(activeId);
						if(getNodeKey(active).equals(getNodeKey(node2)))
						{
							
							String port2 = getPortKey(node2.getId(), ospCon.getElement2Id(), "Port1", versionId).replaceAll(node2.getNodeName() + ":", "");
							String activePort = getPortKey(activeId, activePortId, "Port1", versionId).replaceAll(active.getNodeName() + ":", "");
							
							if(port2.equals(activePort))
							{
								isValid = true;
								break;
							}
							
							if(port2.replaceAll("1", "0").equals(activePort.replace("1", "0")))
							{
								isValid = true;
								break;
							}
							
						}
					}
				}
			}
			if(!isValid)
			{
				try {
					String port1 = getPortDisplayName(ospCon.getNodeId(), ospCon.getElement1Id(), "Port1", versionId);
					String connectedPorts = connections.stream().map(p -> getPortDisplayName(p.getElement1Id().equals(ospCon.getElement1Id()) ? p.getNode2Id() : p.getNodeId(),
							p.getElement1Id().equals(ospCon.getElement1Id()) ? p.getElement2Id() : p.getElement1Id(), "a different port", versionId)).collect(Collectors.joining(","));
					throw new UcmdbException(port1 + " already connected to " + connectedPorts);
				}catch(Exception e) {
					getLogger().error(e.getMessage(), e);
					throw new UcmdbException("Error while saving connection: "+e.getMessage());
				}
			}
		}
		connections = findByElement1IdOrElement2Id(versionId, ospCon.getElement2Id());
		if(connections != null && !connections.isEmpty())
		{
			
			boolean isValid = false;
			
			if(OspConnectionNodeType.MdfPort.equals(ospCon.getElement2Type()) || OspConnectionNodeType.OdfPort.equals(ospCon.getElement2Type()))
			{
				if(OspConnectionNodeType.NodeInterface.equals(ospCon.getElement1Type()))
				{
					InvNetworkElement node2 = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(ospCon.getNodeId());
					for (OspConnection ospConnection : connections)
					{
						String activeId = ospConnection.getElement1Id().equals(ospCon.getElement2Id()) ? ospConnection.getNode2Id() : ospConnection.getNodeId();
						String activePortId = ospConnection.getElement1Id().equals(ospCon.getElement2Id()) ? ospConnection.getElement2Id() : ospConnection.getElement1Id();
						
						InvNetworkElement active = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(activeId);
						if(getNodeKey(node2).equals(getNodeKey(active)))
						{
							String port2 = getPortKey(node2.getId(), ospCon.getElement1Id(), "Port1", versionId).replaceAll(node2.getNodeName() + ":", "");
							String activePort = getPortKey(activeId, activePortId, "Port1", versionId).replaceAll(active.getNodeName() + ":", "");
							if(port2.equals(activePort))
							{
								isValid = true;
								break;
							}
							
							if(port2.replaceAll("1", "0").equals(activePort.replace("1", "0")))
							{
								isValid = true;
								break;
							}
							
						}
					}
				}
			}
			
			if(!isValid)
			{
				try {
					String port2 = getPortDisplayName(ospCon.getNode2Id(), ospCon.getElement2Id(), "Port2", versionId);
					String connectedPorts = connections.stream().map(p -> getPortDisplayName(p.getElement1Id().equals(ospCon.getElement2Id()) ? p.getNode2Id() : p.getNodeId(),
							p.getElement1Id().equals(ospCon.getElement2Id()) ? p.getElement2Id() : p.getElement1Id(), "a different port", versionId)).collect(Collectors.joining(","));
					throw new UcmdbException(port2 + " already connected to " + connectedPorts);
				}catch(Exception e) {
					getLogger().error(e.getMessage(), e);
					throw new UcmdbException("Error while saving connection: "+e.getMessage());
				}
			}
		}
		OspConnection newOspConnection = new OspConnection();
		//newOspConnection.setId(generateId(newOspConnection));
		newOspConnection.setInsertBy(AuthenticationUtils.getUserName());
		newOspConnection.setInsertdate(LocalDateTime.now());
		newOspConnection.setId(generateId(newOspConnection));
		newOspConnection.setNodeId(ospCon.getNodeId());
		newOspConnection.setElement1Id(ospCon.getElement1Id());
		newOspConnection.setElement1Type(ospCon.getElement1Type());
		newOspConnection.setElement1End(ospCon.getElement1End());
		newOspConnection.setNode2Id(ospCon.getNode2Id());
		newOspConnection.setElement2Id(ospCon.getElement2Id());
		newOspConnection.setElement2Type(ospCon.getElement2Type());
		newOspConnection.setElement2End(ospCon.getElement2End());
		newOspConnection.setNetStatus(ospCon.getNetStatus());
		newOspConnection.setSubNetStatus(ospCon.getSubNetStatus());
		newOspConnection.setInfo(ospCon.getInfo());
		newOspConnection.setChangedby(ospCon.getChangedby());
		newOspConnection.setChangedate(ospCon.getChangedate());
		newOspConnection.setVersionId(versionId);
		save(newOspConnection);
		return newOspConnection;

	}
	private String getNodeKey(InvNetworkElement node) {
		String key = node.getNodeName();
		String[] split = node.getNodeName().split("_");
		
		if(split.length >= 2)
		{
			key = split[0] + "_" + split[1];
		}
		
		return key;
	}
	
	private String getPortKey(String nodeId, String portId, String defaultValue, String versionId) {
		try
		{
			InvNetworkElement ne = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(nodeId);
			if(ne != null)
			{
				StringBuffer sb = new StringBuffer();
				
				InvNodeInterface port=UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().loadById(portId);
				if(port != null)
				{
					return port.getKey();
				}
				else if(portId.contains("-"))
				{
					return portId.substring(portId.indexOf("-") + 1);
				}
			}
		}
		catch(Exception e)
		{
			
		}
		
		return defaultValue;
	}
private String getPortDisplayName(String nodeId, String portId, String defaultValue, String versionId) {
		
		// TODO
		try
		{
			InvNetworkElement ne = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(nodeId);
			if(ne != null)
			{
				StringBuffer sb = new StringBuffer();
				sb.append(ne);
				if(PossibleNodeType.MDF.equals(ne.getNodeType()))
				{
					MdfPort port = UcmdbServiceProvider.getInstance().getMdfPortService().loadById(portId);
					if(port != null)
					{
						sb.append(":");
						sb.append((port.getPortName() != null && !port.getPortName().isEmpty()) ? port.getPortName() : port.getKey());
					}
				}
				else if(PossibleNodeType.ODF.equals(ne.getNodeType()))
				{
					OdfPort port = UcmdbServiceProvider.getInstance().getOdfPortService().loadById(portId);
					if(port != null)
					{
						sb.append(":");
						sb.append((port.getPortName() != null && !port.getPortName().isEmpty()) ? port.getPortName() : port.getKey());
					}
				}
				
				else
				{
					InvNodeInterface port = UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().loadById( portId);
					if(port != null)
					{
						sb.append(":");
						sb.append((port.getInterfaceName() != null && !port.getInterfaceName().isEmpty()) ? port.getInterfaceName() : port.getKey());
					}
					else if(portId.contains("-"))
					{
						sb.append(":");
						sb.append(portId.substring(portId.indexOf("-") + 1));
					}
				}
				return sb.toString();
			}
		}
		catch(Exception e)
		{
			// TODO: handle exception
		}
		return defaultValue;
	}
	private List<OspConnection> findByElement1IdOrElement2Id(String versionId, String element1Id) {
		if (element1Id == null || element1Id.isEmpty())
			return new ArrayList<>();
		return findAnyMatching(QOspConnection.ospConnection.versionId.eq(versionId)
				.and(QOspConnection.ospConnection.element1Id.eq(element1Id)
						.or(QOspConnection.ospConnection.element2Id.eq(element1Id))));
	}

	public OspConnection findSameConnection(OspConnection ospConnection, String versionId) {
		if (ospConnection == null)
			return null;
		if (ospConnection.getElement1Id() == null || ospConnection.getElement2Id() == null)
			return null;
		return findAnyMatching(QOspConnection.ospConnection.versionId.eq(versionId)
				.and(QOspConnection.ospConnection.element1Id.eq(ospConnection.getElement1Id())
						.and(QOspConnection.ospConnection.element2Id.eq(ospConnection.getElement2Id())))).stream()
								.findFirst().orElse(null);
	}

	public void _updateOspConnections(String newStatus, String versionId, List<ServiceTrail> serviceTrails) {
		if(serviceTrails != null && !serviceTrails.isEmpty())
		{
			String subNo = "";
			List<OspConnection> ospConnections = new ArrayList<>();
			for (ServiceTrail serviceTrail : serviceTrails)
			{
				List<ServiceTrailHop> hops= serviceTrailHopService.findAnyMatching(QServiceTrailHop.serviceTrailHop.serviceTrailId.eq(serviceTrail.getId())
						.and(QServiceTrailHop.serviceTrailHop.versionId.eq(versionId)));
						
				if(hops != null)
					for (ServiceTrailHop hop : hops) {
						ospConnections.add(loadById(hop.getOspConnectionId()));
					}
				Subscriber sub = UcmdbServiceProvider.getInstance().getSubscriberService().loadById(serviceTrail.getSubscriber());
				subNo = serviceTrail.getSubscriber() != null ? sub.getSubscribreNumber() : "";
			}
			updateOspConnectionsStatus(newStatus, subNo, versionId, ospConnections);
			
		}
		
	}

	private void updateOspConnectionsStatus(String newStatus, String subNo, String versionId,
			List<OspConnection> ospConnections) {
		if(ospConnections != null && !ospConnections.isEmpty())
		{
			//setUser(null, versionId);
			String subNetStatus = null;
			List<NepStatusAttribute> sub = new ArrayList<>(UcmdbServiceProvider.getInstance().getNepStatusAttributeService()
					.getNepStatusAttributesByElementTypeAndNetStatus(PointElementType.Pair, newStatus));
			if(sub != null && !sub.isEmpty() && sub.get(0) != null ) {
			List<StatusAttributeSubNetStatusRelation> list = UcmdbServiceProvider.getInstance().getStatusAttributeSubNetStatusRelationService().findByNepStatusAttribute_Id( sub.get(0).getId());
			if(list!=null && list.get(0)!=null &&
				 list.get(0).getSubNetStatusId() != null )
			
				subNetStatus = list.get(0).getSubNetStatusId();
			}
			NetStatus netStatus = UcmdbServiceProvider.getInstance().getNetStatusService()
					.findAnyMatching(QNetStatus.netStatus.name.equalsIgnoreCase(newStatus)).stream().findFirst().orElse(null);
			for (OspConnection ospConnection : ospConnections)
			{
				if(newStatus.equalsIgnoreCase(OspConnection.WORKING))
				{
					ospConnection.setNetStatus(netStatus.getId());
					ospConnection.setSubNetStatus(subNetStatus);
					if(ospConnection.getInfo() == null || (ospConnection.getInfo() != null && !ospConnection.getInfo().contains(subNo)))
						ospConnection.setInfo(ospConnection.getInfo() != null ? ospConnection.getInfo() + ", " + subNo : subNo);
				}
				else
				{
					NetStatus oldstatus = UcmdbServiceProvider.getInstance().getNetStatusService()
							.loadById(ospConnection.getNetStatus());
				
					
				  	boolean isUsed = UcmdbServiceProvider.getInstance().getServiceTrailService()
				  			.ospConnectionHasActiveSubscriber(ospConnection.getId(), subNo, versionId);
					 
					String oldsubNetStatus = ospConnection.getSubNetStatus();
					if(newStatus.equalsIgnoreCase(OspConnection.SPARE))
					{
						if(ospConnection.getInfo() != null)
						{
							if(ospConnection.getInfo().contains("," + subNo))
								ospConnection.setInfo(ospConnection.getInfo().replace("," + subNo, ""));
							else if(ospConnection.getInfo().contains(subNo + ","))
								ospConnection.setInfo(ospConnection.getInfo().replace(subNo + ",", ""));
							else if(ospConnection.getInfo().contains(subNo))
								ospConnection.setInfo(ospConnection.getInfo().replace(subNo, ""));
							
						}
					}
					if(newStatus.equalsIgnoreCase(OspConnection.PENDING))
					{
						if(ospConnection.getInfo() == null || (ospConnection.getInfo() != null && !ospConnection.getInfo().contains(subNo)))
							ospConnection.setInfo(ospConnection.getInfo() != null ? ospConnection.getInfo() + ", " + subNo : subNo);
					}
					
					if(!isUsed)
					{
						ospConnection.setNetStatus(netStatus.getId());
						ospConnection.setSubNetStatus(subNetStatus);
					}
					else if(oldstatus != null)
						if(isUsed && !oldstatus.getName().equalsIgnoreCase(OspConnection.WORKING) && !oldstatus.getName().equalsIgnoreCase(OspConnection.PENDING))
						{
							
							NetStatus newNetStatus = getNetStatus(OspConnection.WORKING);
							List<NepStatusAttribute> subnetS = new ArrayList<>(UcmdbServiceProvider.getInstance().getNepStatusAttributeService().getNepStatusAttributesByElementTypeAndNetStatus(PointElementType.Pair, OspConnection.WORKING));
							if(subnetS != null && !subnetS.isEmpty() && subnetS.get(0) != null ) {
								List<StatusAttributeSubNetStatusRelation> list = UcmdbServiceProvider.getInstance().getStatusAttributeSubNetStatusRelationService().findByNepStatusAttribute_Id( subnetS.get(0).getId());
								if(list!=null && list.get(0)!=null &&
									 list.get(0).getSubNetStatusId() != null )
								
									subNetStatus = list.get(0).getSubNetStatusId();
								}
							ospConnection.setNetStatus(newNetStatus.getId());
							ospConnection.setSubNetStatus(subNetStatus);
							
						}
					
						else if(isUsed && oldstatus != null)
						{
							ospConnection.setNetStatus(oldstatus.getId());
							ospConnection.setSubNetStatus(oldsubNetStatus);
						}
						else if(isUsed)
						{
							NetStatus newNetStatus = getNetStatus(OspConnection.WORKING);
							List<NepStatusAttribute> subnetS = new ArrayList<>(UcmdbServiceProvider.getInstance().getNepStatusAttributeService().getNepStatusAttributesByElementTypeAndNetStatus(PointElementType.Pair, OspConnection.WORKING));
						
							if(subnetS != null && !subnetS.isEmpty() && subnetS.get(0) != null ) {
								List<StatusAttributeSubNetStatusRelation> list = UcmdbServiceProvider.getInstance().getStatusAttributeSubNetStatusRelationService().findByNepStatusAttribute_Id( subnetS.get(0).getId());
								if(list!=null && list.get(0)!=null &&
									 list.get(0).getSubNetStatusId() != null )
								
									subNetStatus = list.get(0).getSubNetStatusId();
								}
							ospConnection.setNetStatus(newNetStatus.getId());
							ospConnection.setSubNetStatus(subNetStatus);
							
						}
				}
			}
			try
			{
				saveOrUpdateOspConnections(ospConnections, versionId);
			}
			catch(UcmdbException e)
			{
				
			}
		}
		
	}
	private NetStatus getNetStatus(String status) {
		 
			return UcmdbServiceProvider.getInstance().getNetStatusService().findNetStatusByName(status);
	}
	 
	public List<OspConnection> saveOrUpdateOspConnections(List<OspConnection> connections, String versionId) throws  UcmdbException{
		List<OspConnection>res = new ArrayList<>();
		if(connections!=null){
			for (OspConnection osp : connections) {
				try{
					InvOspConnection invOsp = new InvOspConnection();
					invOsp.setElement1Id(osp.getElement1Id());
					invOsp.setElement1Type(osp.getElement1Type());
					invOsp.setElement1End(osp.getElement1End());

					invOsp.setElement2Id(osp.getElement2Id());
					invOsp.setElement2Type(osp.getElement2Type());
					invOsp.setElement2End(osp.getElement2End());

					invOsp.setNodeId(osp.getNodeId());

					invOsp.setNode2Id(osp.getNode2Id());
					
					invOsp.setCable(osp.getCable());
					invOsp.setCablePair(osp.getCablePair());
					invOsp.setInfo(osp.getInfo());
					invOsp.setVersionId(osp.getVersionId());
					invOsp.setChangedate(osp.getChangedate());
					invOsp.setChangedby(osp.getChangedby());
					invOsp.setInsertBy(osp.getInsertBy());
					invOsp.setExternalCode(osp.getExternalCode());
					invOsp.setInsertdate(osp.getInsertdate());
					invOsp.setProvisionedDate(osp.getProvisionedDate());
					invOsp.setNetStatus(osp.getNetStatus());
					invOsp.setSubNetStatus(osp.getSubNetStatus());
					res.add(saveOspConnection(invOsp, versionId));
				} catch (Exception e) {
					
				}
			}
		}
		return res;
	}
	
	public LightServiceTrailHop getLightServiceTrailHop(ServiceTrailHop serviceTrailHop) {

		OspConnection ospConnection = UcmdbServiceProvider.getInstance().getOspConnectionService()
				.loadById(serviceTrailHop.getOspConnectionId());

		String node1Name = getNodeName(ospConnection.getNodeId(), ospConnection.getElement1Type());
		PossibleNodeType node1Type = getNodeType(ospConnection.getNodeId(), ospConnection.getElement1Type());
		String node1TypeCategory = getNodeTypeCategory(ospConnection.getNodeId(), ospConnection.getElement1Type());
		String node1Code = getNodeCode(ospConnection.getNodeId(), ospConnection.getElement1Type());
		String port1Key = getPortKey(ospConnection.getElement1Id(), ospConnection.getElement1Type());
		String port1Name = getPortName(ospConnection.getElement1Id(), ospConnection.getElement1Type());
		String port1Status = getPortStatus(ospConnection.getElement1Id(), ospConnection.getElement1Type());
		String node1ObjectId = getNodeObjectId(ospConnection.getNodeId(), ospConnection.getElement1Type());
		String site1ObjectId = getNodeSiteObjectId(ospConnection.getNodeId(), ospConnection.getElement1Type());
		String node1Model = getNodeModel(ospConnection.getNodeId(), ospConnection.getElement1Type());
		String node1Vendor = getNodeVendor(ospConnection.getNodeId(), ospConnection.getElement1Type());

		String node2Name = getNodeName(ospConnection.getNode2Id(), ospConnection.getElement2Type());
		PossibleNodeType node2Type = getNodeType(ospConnection.getNode2Id(), ospConnection.getElement2Type());
		String node2TypeCategory = getNodeTypeCategory(ospConnection.getNode2Id(), ospConnection.getElement2Type());
		String node2Code = getNodeCode(ospConnection.getNode2Id(), ospConnection.getElement2Type());
		String port2Key = getPortKey(ospConnection.getElement2Id(), ospConnection.getElement2Type());
		String port2Name = getPortName(ospConnection.getElement2Id(), ospConnection.getElement2Type());
		String port2Status = getPortStatus(ospConnection.getElement2Id(), ospConnection.getElement2Type());
		String node2ObjectId = getNodeObjectId(ospConnection.getNode2Id(), ospConnection.getElement2Type());
		String site2ObjectId = getNodeSiteObjectId(ospConnection.getNode2Id(), ospConnection.getElement2Type());
		String node2Model = getNodeModel(ospConnection.getNode2Id(), ospConnection.getElement2Type());
		String node2Vendor = getNodeVendor(ospConnection.getNode2Id(), ospConnection.getElement2Type());

		if (node1Name == null || node1Name.isEmpty() || node2Name == null || node2Name.isEmpty())
			return null;
		if (node1TypeCategory == null)
			node1TypeCategory = node1Type.toString();

		if (node2TypeCategory == null)
			node2TypeCategory = node2Type.toString();
		NetStatus mainStatus = null;
		SubNetStatus secondaryStatus = null;
		if (ospConnection.getNetStatus() != null) {
			mainStatus = UcmdbServiceProvider.getInstance().getNetStatusService()
					.loadById(ospConnection.getNetStatus());
		}
		if (ospConnection.getSubNetStatus() != null) {
			secondaryStatus = UcmdbServiceProvider.getInstance().getSubNetStatusService()
					.loadById(ospConnection.getSubNetStatus());
		}

		String info = ospConnection.getInfo();
		String changedBy = ospConnection.getChangedby();
		LocalDateTime changedDate = ospConnection.getChangedate();

		String bsw = "";
		String bswPair = "";

		MdfPort mdfPort = null;
		Mdf mdf = null;
		if (CopperDistributionCategoryType.DP.toString().equals(node1TypeCategory)) {
			mdfPort = UcmdbServiceProvider.getInstance().getVersionService().getMdfPort(ospConnection.getVersionId(),
					ospConnection.getElement1Id());
			mdf = UcmdbServiceProvider.getInstance().getVersionService().getMdf(ospConnection.getVersionId(),
					ospConnection.getNodeId());
		}

		if (CopperDistributionCategoryType.DP.toString().equals(node2TypeCategory)) {
			mdfPort = UcmdbServiceProvider.getInstance().getVersionService().getMdfPort(ospConnection.getVersionId(),
					ospConnection.getElement2Id());
			mdf = UcmdbServiceProvider.getInstance().getVersionService().getMdf(ospConnection.getVersionId(),
					ospConnection.getNode2Id());
		}

		if (mdfPort != null && mdf != null) {
			if (mdfPort.getBsw() != null && !mdfPort.getBsw().isEmpty())
				bsw = mdfPort.getBsw();
//			else if(mdf.getCatalogType() != null  && ((MdfType)mdf.getCatalogType()).isAutoCreateBsw())
//				bsw = "1";

			if (mdfPort.getBswPair() != null && !mdfPort.getBswPair().isEmpty())
				bswPair = mdfPort.getBswPair();
//			else if(mdf.getCatalogType() != null  && ((MdfType)mdf.getCatalogType()).isAutoCreateBsw())
//				bswPair = mdfPort.getColumnIndex() + "";
		}

		String atbName = null;
		String atbLongitude = null;
		String atbLatitude = null;
		String atbSize = null;
		String ftpCode = null;
		Odf ftp = null;

		OdfPort odfPort = null;
		Odf ap = null;
		List<Odf> ftps = null;

		if (FiberDistributionCategoryType.AP.toString().equals(node1TypeCategory)) {
			odfPort = UcmdbServiceProvider.getInstance().getVersionService().getOdfPort(ospConnection.getVersionId(),
					ospConnection.getElement1Id());
			try {
				ftps = UcmdbServiceProvider.getInstance().getOdfService().getOdfByCategoryByParentId(
						ospConnection.getVersionId(), FiberDistributionCategoryType.FTP, ospConnection.getNodeId());
			} catch (UcmdbException e) {

			}
		}

		if (FiberDistributionCategoryType.AP.toString().equals(node2TypeCategory)) {
			odfPort = UcmdbServiceProvider.getInstance().getVersionService().getOdfPort(ospConnection.getVersionId(),
					ospConnection.getElement2Id());
			try {
				ftps = UcmdbServiceProvider.getInstance().getOdfService().getOdfByCategoryByParentId(
						ospConnection.getVersionId(), FiberDistributionCategoryType.FTP, ospConnection.getNode2Id());
			} catch (UcmdbException e) {

			}
		}

		if (ftps != null && !ftps.isEmpty()) {
			ftp = ftps.get(0);
			ftpCode = ftp.getCode();
		}

		if (odfPort != null && ftp != null) {
			List<OdfCabinet> odfCabintes = UcmdbServiceProvider.getInstance().getOdfCabinetService()
					.findAnyMatching(QOdfCabinet.odfCabinet.odfId.eq(ftp.getId()));
			if (odfCabintes != null)
				for (OdfCabinet cab : odfCabintes) {
					List<OdfMagazine> odfMagazines = UcmdbServiceProvider.getInstance().getOdfMagazineService()
							.findAnyMatching(QOdfMagazine.odfMagazine.cabinet.eq(cab.getId()));
					if (odfMagazines != null)
						for (OdfMagazine mag : odfMagazines) {
							List<OdfPort> ports = UcmdbServiceProvider.getInstance().getOdfPortService()
									.findAnyMatching(QOdfPort.odfPort.magazine.eq(cab.getId()));

							if (ports != null)
								for (OdfPort p : ports) {
									if (p.getColumnIndex() == odfPort.getColumnIndex()
											&& p.getRowIndex() == odfPort.getRowIndex() && atbName == null) {
										atbName = p.getAtbName();
										atbLongitude = p.getAtbLongitude();
										atbLatitude = p.getAtbLatitude();
										atbSize = p.getAtbSize();
									}
								}
						}
				}

		}

		LightServiceTrailHop hop = new LightServiceTrailHop(serviceTrailHop.getOrder(), ospConnection.getVersionId(),
				serviceTrailHop.getPairStatus(), node1Name, node1ObjectId, site1ObjectId, node1Type, node1TypeCategory,
				node1Code, node1Model, port1Key, port1Name, port1Status, node2Name, node2ObjectId, site2ObjectId,
				node2Type, node2TypeCategory, node2Code, node2Model, port2Key, port2Name, port2Status,
				ospConnection.getNetStatus() != null ? mainStatus.getName() : null,
				ospConnection.getSubNetStatus() != null ? secondaryStatus.getName() : null, info, changedBy,
				changedDate, bsw, bswPair, atbName, atbLongitude, atbLatitude, atbSize, ftpCode, node1Vendor,
				node2Vendor);
		hop.setOspConnectionId(ospConnection.getId());
		return hop;
	}



	public TransferredOspConnection getTransferredOspConnection(OspConnection ospConnection) {
		String node1Name =  getNodeName(ospConnection.getNodeId(), ospConnection.getElement1Type());
		PossibleNodeType node1Type = getNodeType(ospConnection.getNodeId(), ospConnection.getElement1Type());
		String node1TypeCategory = getNodeTypeCategory(ospConnection.getNodeId(), ospConnection.getElement1Type());
		String node1Code = getNodeCode(ospConnection.getNodeId(), ospConnection.getElement1Type());
		String port1Key = getPortKey(ospConnection.getElement1Id(), ospConnection.getElement1Type());
		String port1Name = getPortName(ospConnection.getElement1Id(), ospConnection.getElement1Type());
		String port1Status = getPortStatus(ospConnection.getElement1Id(), ospConnection.getElement1Type());
		String node1ObjectId = getNodeObjectId(ospConnection.getNodeId(), ospConnection.getElement1Type());
		String site1ObjectId = getNodeSiteObjectId(ospConnection.getNodeId(), ospConnection.getElement1Type());
		String node1Model = getNodeModel(ospConnection.getNodeId(), ospConnection.getElement1Type());
		
		String node2Name = getNodeName(ospConnection.getNode2Id(), ospConnection.getElement2Type());
		PossibleNodeType node2Type =  getNodeType(ospConnection.getNode2Id(), ospConnection.getElement2Type());
		String node2TypeCategory =  getNodeTypeCategory(ospConnection.getNode2Id(), ospConnection.getElement2Type());
		String node2Code =  getNodeCode(ospConnection.getNode2Id(), ospConnection.getElement2Type());
		String port2Key =  getPortKey(ospConnection.getElement2Id(), ospConnection.getElement2Type());
		String port2Name = getPortName(ospConnection.getElement2Id(), ospConnection.getElement2Type());
		String port2Status =  getPortStatus(ospConnection.getElement2Id(), ospConnection.getElement2Type());
		String node2ObjectId =  getNodeObjectId(ospConnection.getNode2Id(), ospConnection.getElement2Type());
		String site2ObjectId =  getNodeSiteObjectId(ospConnection.getNode2Id(), ospConnection.getElement2Type());
		String node2Model =  getNodeModel(ospConnection.getNode2Id(), ospConnection.getElement2Type());
		
		if(node1Name == null || node1Name.isEmpty() || node2Name == null || node2Name.isEmpty())
			return null;
		if(node1TypeCategory == null)
			node1TypeCategory = getNodeCategory(node1Type);
		
		if(node2TypeCategory == null)
			node2TypeCategory = getNodeCategory(node2Type);
		
		NetStatus mainStatus =null;
		SubNetStatus secondaryStatus =null;
		if(ospConnection.getNetStatus()!= null){
			mainStatus = UcmdbServiceProvider.getInstance().getNetStatusService().loadById(ospConnection.getNetStatus());
			}
		if(ospConnection.getSubNetStatus()!= null){
			secondaryStatus =  UcmdbServiceProvider.getInstance().getSubNetStatusService().loadById(ospConnection.getSubNetStatus());
			}
		String info = ospConnection.getInfo();
		String changedBy = ospConnection.getChangedby();
		LocalDateTime changedDate = ospConnection.getChangedate();
		
		String bsw = "";
		String bswPair = "";
		
		MdfPort mdfPort = null;
		Mdf mdf = null;
		if(CopperDistributionCategoryType.DP.toString().equals(node1TypeCategory))
		{
			if(ospConnection.getElement1Id()!=null)
				mdfPort = UcmdbServiceProvider.getInstance().getMdfPortService().loadById(ospConnection.getElement1Id());
			if(ospConnection.getNodeId()!=null)
				mdf = UcmdbServiceProvider.getInstance().getMdfService().loadById(  ospConnection.getNodeId());
		}
		
		if(CopperDistributionCategoryType.DP.toString().equals(node2TypeCategory))
		{
			if(ospConnection.getElement2Id()!=null)
				mdfPort = UcmdbServiceProvider.getInstance().getMdfPortService().loadById( ospConnection.getElement2Id());
			if(ospConnection.getNode2Id()!=null)
				mdf = UcmdbServiceProvider.getInstance().getMdfService().loadById( ospConnection.getNode2Id());
		}
		
		if(mdfPort != null && mdf != null)
		{
			if(mdfPort.getBsw() != null && !mdfPort.getBsw().isEmpty())
				bsw = mdfPort.getBsw();
			else {
				if(mdf.getType()!=null){

				CopperDistributionFrameType type =
						UcmdbServiceProvider.getInstance().getCopperDistributionFrameTypeService().loadById(mdf.getType());
				if(type != null  && type.isAutoCreateBsw())
					bsw = "1";
				}
			}
			if(mdfPort.getBswPair() != null && !mdfPort.getBswPair().isEmpty())
				bswPair = mdfPort.getBswPair();
			else  {
				if(mdf.getType()!=null){
					CopperDistributionFrameType type =
							UcmdbServiceProvider.getInstance().getCopperDistributionFrameTypeService().loadById(mdf.getType()); 
					if(type.isAutoCreateBsw())
						bswPair = mdfPort.getColumnIndex() + "";
					}
			}
				}
		
		String atbName = null;
		String atbLongitude = null;
		String atbLatitude = null;
		String atbSize = null;
		String ftpCode = null;
		Odf ftp = null;
		
		OdfPort odfPort = null;
		Odf ap = null;
		List<Odf> ftps = null;
		
		if(FiberDistributionCategoryType.AP.toString().equals(node1TypeCategory))
		{
			if(ospConnection.getElement1Id()!=null)
				odfPort =UcmdbServiceProvider.getInstance().getOdfPortService().loadById(ospConnection.getElement1Id());
					
					
			try
			{
				ftps = UcmdbServiceProvider.getInstance().getOdfService().getOdfByCategoryByParentId(ospConnection.getVersionId(), FiberDistributionCategoryType.FTP, ospConnection.getNodeId());
			}
			catch(UcmdbException e)
			{

			}
		}
		
		if(FiberDistributionCategoryType.AP.toString().equals(node2TypeCategory))
		{
			if(ospConnection.getElement2Id()!=null)
				odfPort =UcmdbServiceProvider.getInstance().getOdfPortService().loadById(ospConnection.getElement2Id());
			try
			{
				ftps = UcmdbServiceProvider.getInstance().getOdfService().getOdfByCategoryByParentId(ospConnection.getVersionId(), FiberDistributionCategoryType.FTP, ospConnection.getNode2Id());
			}
			
			
			
			
			
			
			
			
			
			
			
			
			catch(UcmdbException e)
			{

			}
		}
		
		if(ftps != null && !ftps.isEmpty())
		{
			ftp = ftps.get(0);
			ftpCode  = ftp.getCode();
		}
		
		if(odfPort != null && ftp != null )
		{
			List<OdfCabinet> odfCabintes=UcmdbServiceProvider.getInstance().getOdfCabinetService()
					.findAnyMatching(QOdfCabinet.odfCabinet.odfId.eq(ftp.getId()));
					if(odfCabintes!= null)
				for(OdfCabinet cab : odfCabintes)
				{
					List<OdfMagazine> odfMagazines = UcmdbServiceProvider.getInstance()
							.getOdfMagazineService().findAnyMatching(QOdfMagazine.odfMagazine.cabinet.eq(cab.getId()));
					if(odfMagazines != null)
						for(OdfMagazine mag : odfMagazines)
						{
							List<OdfPort> ports =  UcmdbServiceProvider.getInstance()
									.getOdfPortService().findAnyMatching(QOdfPort.odfPort.magazine.eq(cab.getId()));
							
							if(ports != null)
								for(OdfPort p : ports)
								{
									if(p.getColumnIndex() == odfPort.getColumnIndex() && p.getRowIndex()  == odfPort.getRowIndex() && atbName ==null )
									{
										atbName = p.getAtbName();
										atbLongitude = p.getAtbLongitude();
										atbLatitude = p.getAtbLatitude();
										atbSize = p.getAtbSize();
									}
								}
						}
				}
			
		}
		
		
		return new TransferredOspConnection(ospConnection, node1Name, node1ObjectId, site1ObjectId, node1Type, node1TypeCategory, node1Code, port1Key, port1Status, node2Name, node2ObjectId, site2ObjectId,
		        node2Type, node2TypeCategory, node2Code, port2Key, port2Status,mainStatus, secondaryStatus, info, changedBy, changedDate, bsw, bswPair, node1Model, node2Model, port1Name, port2Name, atbName, atbLongitude, atbLatitude, atbSize, ftpCode);
	}
	
	private String getNodeCode(String nodeId, OspConnectionNodeType ospConnectionNodeType) {
		if(nodeId == null)
			return null;
		switch (ospConnectionNodeType)
		{
			case MdfPort:
				Mdf mdf = UcmdbServiceProvider.getInstance().getMdfService().loadById(nodeId);
				if(mdf!=null)
					return mdf.getCode();
				else
					return null;
				
			case OdfPort:
				Odf odf  = UcmdbServiceProvider.getInstance().getOdfService().loadById(nodeId);
				if(odf!=null)
					return odf.getCode();
			case NodeInterface:
				//ToDO
//				OpticalSplitter op = UcmdbServiceProvider.getInstance().getOpticalSplitterService().loadById(nodeId);
//				if(op != null)
//					return op.getCode();
//				else
//					return null;
				
			default:
				return null;
		}
	}
	private String getNodeModel(String nodeId, OspConnectionNodeType ospConnectionNodeType) {
		
		switch (ospConnectionNodeType)
		{
			case NodeInterface:
				InvNetworkElement node =UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(nodeId);
				if(node!=null)
					return node.getModel();
				else
					return null;
			case MdfPort:
				Mdf mdf = UcmdbServiceProvider.getInstance().getMdfService().loadById(nodeId);
				if(mdf!=null) {
					CopperDistributionFrameType type= UcmdbServiceProvider.getInstance().getCopperDistributionFrameTypeService().loadById(mdf.getType());
					return type.getName();
				}
				else
					return null;
				
			case OdfPort:
				Odf odf  = UcmdbServiceProvider.getInstance().getOdfService().loadById(nodeId);
				if(odf!=null) {
				OdfType type= UcmdbServiceProvider.getInstance().getOdfTypeService().loadById(odf.getType());
				return type.getName();
		}else return null;
				
			default:
				return null;
		}
	}
	
	
	
	private String getNodeName(String nodeId, OspConnectionNodeType ospConnectionNodeType) {
		
		switch (ospConnectionNodeType)
		{
			case NodeInterface:
				InvNetworkElement node =UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(nodeId);
				if(node!=null)
					return node.getNodeName();
				else
					return null;
				 
			case MdfPort:
				Mdf mdf = UcmdbServiceProvider.getInstance().getMdfService().loadById(nodeId);
				if(mdf!=null) {
					return mdf.getName();
				}
				else
					return null;
				
			case OdfPort:
				Odf odf = UcmdbServiceProvider.getInstance().getOdfService().loadById(nodeId);
				if(odf!=null) {
					return odf.getName();
				}
				else
					return null;
				
			default:
				return null;
		}
	}
	
	private PossibleNodeType getNodeType(String nodeId, OspConnectionNodeType ospConnectionNodeType) {
		switch (ospConnectionNodeType)
		{
			case NodeInterface:
				InvNetworkElement node =UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(nodeId);
				if(node!=null)
					return node.getNodeType();
				else
					return null;
				
				
			case MdfPort:
				Mdf mdf = UcmdbServiceProvider.getInstance().getMdfService().loadById(nodeId);
				if(mdf!=null)
					return mdf.getNeType();
				else
					return null;
				
			case OdfPort:
				Odf odf = UcmdbServiceProvider.getInstance().getOdfService().loadById(nodeId);
				if(odf!=null)
					return odf.getNeType();
				else
					return null;
				
			default:
				return null;
		}
	}
	
	private String getNodeObjectId(String nodeId, OspConnectionNodeType ospConnectionNodeType) {
		
		switch (ospConnectionNodeType)
		{
			case NodeInterface:
				InvNetworkElement node =UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(nodeId);
				if(node!=null)
					return node.getObjectId();
				else
					return null;
				
				
			case MdfPort:
				Mdf mdf = UcmdbServiceProvider.getInstance().getMdfService().loadById(nodeId);
				if(mdf!=null)
					return mdf.getObjectId();
				else
					return null;
				
			case OdfPort:
				Odf odf  = UcmdbServiceProvider.getInstance().getOdfService().loadById(nodeId);
				if(odf!=null)
					return odf.getObjectId();
			
			default:
				return null;
		}
	}
	
	private String getNodeTypeCategory(String nodeId, OspConnectionNodeType ospConnectionNodeType) {
		switch (ospConnectionNodeType)
		{
			case NodeInterface:
				InvNetworkElement node =UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(nodeId);
				if(node!=null)
					return node.getTypeCategory();
				else
					return null;
				
			case MdfPort:
				Mdf mdf = UcmdbServiceProvider.getInstance().getMdfService().loadById(nodeId);
				if(mdf!=null) {
					CopperDistributionFrameType type= UcmdbServiceProvider.getInstance().getCopperDistributionFrameTypeService().loadById(mdf.getType());
					return type.getTypeCategory();
				}
				else
					return null;
				
			case OdfPort:
				Odf odf  = UcmdbServiceProvider.getInstance().getOdfService().loadById(nodeId);
				if(odf!=null) {
				OdfType type= UcmdbServiceProvider.getInstance().getOdfTypeService().loadById(odf.getType());
				return type.getTypeCategory();
				}
				else
					return null;
			default:
				return null;
		}
	}
	
	private String getPortKey(String nodeId, OspConnectionNodeType ospConnectionNodeType) {
		
		switch (ospConnectionNodeType)
		{
			case NodeInterface:
				/**
				 * TODO
				 */
				/*NodeInterface nodeInterface = UcmdbServiceProvider.getInstance().getNodeInterfaceService().loadById(nodeId)
				Port port = activePortsKeys.get(nodeId);
				if(port != null)
					return port.key;
				else
					return null;
				*/
				return null;
			case MdfPort:
				MdfPort mdf = UcmdbServiceProvider.getInstance().getMdfPortService().loadById(nodeId);
				if(mdf!=null)
					return mdf.getKey();
				else
					return null;
				
			case OdfPort:
				OdfPort odf  = UcmdbServiceProvider.getInstance().getOdfPortService().loadById(nodeId);
				if(odf!=null)
					return odf.getKey();
				
			default:
				return null;
		}
	}
	
	private String getNodeVendor(String nodeId, OspConnectionNodeType ospConnectionNodeType) {

		switch (ospConnectionNodeType) {
		case MdfPort:
		case OdfPort:
		case NodeInterface:

			InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
					.loadById(nodeId);
			return invNetworkElement != null ? invNetworkElement.getManufacturer() : null;
		default:
			return null;
		}
	}
	
	private String getPortName(String nodeId, OspConnectionNodeType ospConnectionNodeType) {
		
		switch (ospConnectionNodeType)
		{
			case NodeInterface:
				/**
				 * TODO
				 */
			/*	Port port = activePortsKeys.get(nodeId);
				if(port != null)
					return port.portName;
				else
					return null;
				*/
				return null;
			case MdfPort:
				MdfPort mdf = UcmdbServiceProvider.getInstance().getMdfPortService().loadById(nodeId);
				if(mdf!=null)
					return mdf.getPortName();
				else
					return null;
				
			case OdfPort:
				OdfPort odf  = UcmdbServiceProvider.getInstance().getOdfPortService().loadById(nodeId);
				if(odf!=null)
					return odf.getPortName();
				
			default:
				return null;
		}
	}
	
	
	
	private String getNodeSiteObjectId(String nodeId, OspConnectionNodeType ospConnectionNodeType) {
		
		switch (ospConnectionNodeType)
		{
		case NodeInterface:
			InvNetworkElement node =UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(nodeId);
			if(node!=null)
				return node.getSiteObjectId();
			else
				return null;
				
			
		case MdfPort:
			Mdf mdf = UcmdbServiceProvider.getInstance().getMdfService().loadById(nodeId);
			if(mdf!=null) {
				Site site = UcmdbServiceProvider.getInstance().getSiteService().loadById(mdf.getSite());
				return site.getObjectId();
			}
			else
				return null;
			
		case OdfPort:
			Odf odf  = UcmdbServiceProvider.getInstance().getOdfService().loadById(nodeId);
			if(odf!=null) {
				Site site = UcmdbServiceProvider.getInstance().getSiteService().loadById(odf.getSite());
				return site.getObjectId();
			}		
			else
			return null;
				
			default:
				return null;
		}
	}
public String getPortStatus(String nodeId, OspConnectionNodeType ospConnectionNodeType) {

		
		switch (ospConnectionNodeType)
		{
			case NodeInterface:
				/**
				 * TODO
				 */
				/*Port port = activePortsKeys.get(nodeId);
				if(port != null)
					return port.portStatus;
				else
					return null;
				*/
				return null;
			case MdfPort:
				MdfPort mdf = UcmdbServiceProvider.getInstance().getMdfPortService().loadById(nodeId);
				if(mdf!=null && mdf.getNetStatus()!=null) {
					NetStatus status = UcmdbServiceProvider.getInstance().getNetStatusService().findById(mdf.getNetStatus());
					return status.getName();
				}
				else
					return null;
				
			case OdfPort:
				OdfPort odf  = UcmdbServiceProvider.getInstance().getOdfPortService().loadById(nodeId);
				if(odf!=null && odf.getNetStatus()!=null) {
					NetStatus status = UcmdbServiceProvider.getInstance().getNetStatusService().findById(odf.getNetStatus());
					return status.getName();
				}
				else
					return null;
				
			default:
				return null;
		}
	
	}
private String getNodeCategory(PossibleNodeType nodeType) {
	
	switch (nodeType)
	{
		case Optical_Splitter:
			return "FDH";
		default:
			return nodeType.toString();
	}
}
public List<OspConnection> getOspConnectionsBetweenNodes( String node1Id, String node2Id,String versionId) {
    return findAnyMatching(
        QOspConnection.ospConnection.versionId.eq(versionId)
        .and(
            QOspConnection.ospConnection.nodeId.eq(node1Id)
                .and(QOspConnection.ospConnection.node2Id.eq(node2Id))
            .or(
                QOspConnection.ospConnection.nodeId.eq(node2Id)
                .and(QOspConnection.ospConnection.node2Id.eq(node1Id))
            )
        )
    );
}
public boolean getIsFree(OspConnection ospConnection) {
	if (ospConnection.getNetStatus() != null) {
		NetStatus netStatus = UcmdbServiceProvider.getInstance().getNetStatusService().loadById(ospConnection.getNetStatus());
				
		String status = netStatus.getName();
		if (status != null) {
			String contractedStatus = status.replace(" ", "").toLowerCase();

			if (contractedStatus.contains("shift") || contractedStatus.equalsIgnoreCase("pendinginstallation")
					|| contractedStatus.equalsIgnoreCase("pendingdisconnection")
					|| contractedStatus.equalsIgnoreCase("reservedpair")
					|| contractedStatus.equalsIgnoreCase("workingpair")
					|| contractedStatus.equalsIgnoreCase("movedtomsan")
					|| contractedStatus.equalsIgnoreCase("faultypair")
					|| contractedStatus.equalsIgnoreCase("temp.disconnected"))
				return false;
		}
	}
	return true;
}

private OspPort getEquivalentPort(String versionId, OspConnectionNodeType type, String portId,
		TelecomNodeBean node) {
	OspPort result = null;
	switch (type) {
	case MdfPort:
		MdfPort mdfPort = UcmdbServiceProvider.getInstance().getMdfPortService().loadById(portId);
		MdfMagazine magazine = UcmdbServiceProvider.getInstance().getMdfMagazineService().loadById(mdfPort.getMagazine());
		MdfCabinet oldMdfCabinet = UcmdbServiceProvider.getInstance().getMdfCabinetService().loadById(magazine.getCabinet());
		if (node instanceof Mdf) {
			Mdf mdf = (Mdf) node;
		//	MdfCabinet newMdfCabinet = mdf.getMdfCabinetByName(oldMdfCabinet.getName());
			if (oldMdfCabinet != null) {
				List<MdfMagazine> mdfMagazines = UcmdbServiceProvider.getInstance().
						getMdfMagazineService().findByCabinetId(oldMdfCabinet.getId());
				if (mdfMagazines != null)
					M: for (MdfMagazine mdfMagazine : mdfMagazines) {
						List<MdfPort> ports = UcmdbServiceProvider.getInstance().getMdfPortService()
								.findByMagazine(mdfMagazine.getId());
						for (MdfPort port : ports) {
							if (port.getRowIndex() == mdfPort.getRowIndex()
									&& port.getColumnIndex() == mdfPort.getColumnIndex()) {
								result = new CopperPort(port, oldMdfCabinet);
								break M;
							}
						}
					}
			}
		}
		break;
	case OdfPort:
		OdfPort odfPort = UcmdbServiceProvider.getInstance().getOdfPortService().loadById(portId);
		OdfMagazine odfMagazine_ = UcmdbServiceProvider.getInstance().getOdfMagazineService().loadById(odfPort.getMagazine());
		OdfCabinet oldOdfCabinet = UcmdbServiceProvider.getInstance().getOdfCabinetService().loadById(odfMagazine_.getCabinet());
				
		if (node instanceof Mdf) {
			Odf odf = (Odf) node;
		//	OdfCabinet newOdfCabinet = odf.getOdfCabinetByName(oldOdfCabinet.getName());
			if (oldOdfCabinet != null) {
				List<OdfMagazine> odfMagazines_ = UcmdbServiceProvider.getInstance().
						getOdfMagazineService().findByCabinetId(oldOdfCabinet.getId());
			//	List<OdfMagazine> odfMagazines = newOdfCabinet.getMagazines();
				if (odfMagazines_ != null)
					M: for (OdfMagazine odfMagazine : odfMagazines_) {
						List<OdfPort> ports_ = UcmdbServiceProvider.getInstance().getOdfPortService()
								.findByMagazine(odfMagazine.getId());
						
						for (OdfPort port :ports_) {
							if (port.getRowIndex() == odfPort.getRowIndex()
									&& port.getColumnIndex() == odfPort.getColumnIndex()) {
								result = new FiberPort(port, oldOdfCabinet);
								break M;
							}
						}
					}
			}
		}
		break;
	case NodeInterface:
		NodeInterfaceBean nodeInterfaceBean =UcmdbServiceProvider.getInstance().getVersionService().getNodeInterfaceBean(versionId, portId);
		InvNetworkElement invNode =UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(node.getID_NPT());
		String portKey = null;
		if (nodeInterfaceBean == null) {
			if (portId.contains("-")) {
				String[] split = portId.split("-");
				portKey = split.length == 2 ? split[1] : null;
			}
		} else {
			portKey = nodeInterfaceBean.getKey();
		}

		if (portKey != null) {
			NodeInterfaceBean newNodeInterfaceBean = UcmdbServiceProvider.getInstance().getNodeInterfaceService().getNodeInterfaceByKey(invNode, portKey);
			if (newNodeInterfaceBean != null)
				result = new ActivePort(newNodeInterfaceBean);
		}

		break;
	default:
		break;

	}
	return result;
}
public OspConnection getOspConnection(InvNode newMsan,
		NodeInterfaceBean nodeInterfaceBean, Mdf mdfH,
		String mdfhPortName,String versionId) throws UcmdbException {

	OspPort port1 = new ActivePort(nodeInterfaceBean);

	List<OspConnection> ospConnection = getOspConnectionByElementId(versionId,
			newMsan.getId() + '-' + nodeInterfaceBean.getKey());
	if ((ospConnection == null || ospConnection.isEmpty()) && nodeInterfaceBean.getID_NPT() != null)
		ospConnection = getOspConnectionByElementId(versionId, nodeInterfaceBean.getID_NPT());
	if (ospConnection != null && !ospConnection.isEmpty()) {
		for (OspConnection osp : ospConnection)
			log.info(osp.getId());

		ospConnection = ospConnection.stream().filter(
				osp -> osp.getNodeId().equals(mdfH.getID_NPT()) || osp.getNode2Id().equals(mdfH.getID_NPT()))
				.collect(Collectors.toList());

		if (ospConnection == null || ospConnection.isEmpty()) {
			throw new UcmdbException("Port " + port1.getPortKey() + " of " + newMsan.getName()
					+ " is already connected to a different MDFH than: " + mdfH.getCode());
		}

		ospConnection = ospConnection.stream().filter(connection ->

		isFreeAndCompatible(versionId, connection, mdfhPortName)

		).collect(Collectors.toList());

		if (ospConnection == null || ospConnection.isEmpty())
			throw new UcmdbException(
					"Port " + port1.getPortKey() + " of " + newMsan.getName() + " is already reserved OR Connected to another MDFH port different "
							+ "than the requested port: "+ mdfhPortName);

		OspConnection connection = ospConnection.get(0);

		return connection;
	} else {
		List<NodeInterfaceBean> equivalentPorts = null;
		try {
			equivalentPorts = UcmdbServiceProvider.getInstance().getVersionService().getEquivalentPorts(versionId,
					nodeInterfaceBean);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
		}

		OspPort port2 = null;
		if (equivalentPorts != null && !equivalentPorts.isEmpty()) {
			for (NodeInterfaceBean equivalentPort : equivalentPorts) {
				OspPort port = new ActivePort(equivalentPort);
				List<OspConnection> ospConnections = getOspConnectionByElementId(versionId,
						port.getId());
				if (ospConnections != null)
					for (OspConnection connection : ospConnections) {
						MdfPort mdfPort = null;
						if (OspConnectionNodeType.MdfPort.equals(connection.getElement1Type())
								&& mdfH.getID_NPT().equals(connection.getNodeId())
								&& OspConnectionNodeType.NodeInterface.equals(connection.getElement2Type()))
							mdfPort = UcmdbServiceProvider.getInstance().getMdfPortService().loadById(connection.getElement1Id());

						if (OspConnectionNodeType.MdfPort.equals(connection.getElement2Type())
								&& mdfH.getID_NPT().equals(connection.getNode2Id())
								&& OspConnectionNodeType.NodeInterface.equals(connection.getElement1Type()))
							mdfPort = UcmdbServiceProvider.getInstance().getMdfPortService().loadById(connection.getElement2Id());

						if (mdfPort != null && !mdfPort.getPortName().equals(mdfhPortName))
							port2 = new CopperPort(mdfPort, null);
					}
			}
		}

		if (port2 == null)
			port2 = findPortWithNoOspConnection(versionId, mdfH, mdfhPortName);

		if (port2 == null)
			throw new UcmdbException("Could not find a matching MDFH Port with a name: " + mdfhPortName + " on MDFH: "+ mdfH.getName() + ".");

		return
				saveOspConnection(new InvOspConnection(port1.getId(), port1.getOspConnectionElementType(),
						OspConnection.BACK, port2.getId(), port2.getOspConnectionElementType(), OspConnection.BACK,
						newMsan.getId(), mdfH.getID_NPT(), versionId), versionId);
	}
}

@ToBeImplemented
private OspPort findPortWithNoOspConnection(String versionId, TelecomNodeBean node,
	 String mdfhPortName) {
	/*List<OspPort> nodePortsCache = ospPortCache.get(node.getID_NPT());
		if (nodePortsCache != null) {
		Iterator<OspPort> nodePortsIterator = nodePortsCache.iterator();
		while (nodePortsIterator.hasNext()) {

			OspPort next = nodePortsIterator.next();

			MdfPort mdfPort = null;
			if (next.getSrcPort() instanceof MdfPort)
				mdfPort = (MdfPort) next.getSrcPort();
			else
				continue;
			if (!mdfhPortName.equals(mdfPort.getPortName()))
				continue;

			List<OspConnection> connections = getOspConnectionByElementId(versionId,
					next.getId());
			if (connections == null || connections.isEmpty())
				return next;

		}
	}*/

	return null;
}


public OspConnection getNewOspConnection(String versionId, OspConnection oldOspConnection,
		TelecomNodeBean oldNode1, TelecomNodeBean oldNode2, TelecomNodeBean newNode1, TelecomNodeBean newNode2)
		throws UcmdbException{
	InvOspConnection result = new InvOspConnection();

	result.setNodeId(newNode1.getID_NPT());
	result.setElement1Type(getOspConnectionNodeTye(newNode1));
	result.setNode2Id(newNode2.getID_NPT());
	result.setElement2Type(getOspConnectionNodeTye(newNode2));
	result.setVersionId(versionId);

	if (oldOspConnection.getNodeId().equals(oldNode1.getID_NPT())) {
		result.setElement1End(oldOspConnection.getElement1End());
		OspPort ospPort = getEquivalentPort(versionId, result.getElement1Type(), oldOspConnection.getElement1Id(),
				newNode1);
		if (ospPort != null)
			result.setElement1Id(ospPort.getId());
	}

	if (oldOspConnection.getNode2Id().equals(oldNode1.getID_NPT())) {
		result.setElement1End(oldOspConnection.getElement2End());
		OspPort ospPort = getEquivalentPort(versionId, result.getElement1Type(), oldOspConnection.getElement2Id(),
				newNode1);
		if (ospPort != null)
			result.setElement1Id(ospPort.getId());
	}

	if (oldOspConnection.getNode2Id().equals(oldNode2.getID_NPT())) {
		result.setElement2End(oldOspConnection.getElement2End());
		OspPort ospPort = getEquivalentPort(versionId, result.getElement2Type(), oldOspConnection.getElement2Id(),
				newNode2);
		if (ospPort != null)
			result.setElement2Id(ospPort.getId());

	}

	if (oldOspConnection.getNodeId().equals(oldNode2.getID_NPT())) {
		result.setElement2End(oldOspConnection.getElement1End());
		OspPort ospPort = getEquivalentPort(versionId, result.getElement2Type(), oldOspConnection.getElement1Id(),
				newNode2);
		if (ospPort != null)
			result.setElement2Id(ospPort.getId());
	}
	if (result.getElement1Id() == null || result.getElement1Id().isEmpty()) {
		log.error("Could not find an equivalent port to old OSP Connection having ID: " + oldOspConnection.getId()
				+ " Type: " + result.getElement1Type() + " element1ID: " + oldOspConnection.getElement1Id()
				+ " Element2ID: " + oldOspConnection.getElement2Id() + " for new Node1: ObjectID: "
				+ newNode1.getObjectId() + " ID: " + newNode1.getID_NPT());
		return null;
	}

	if (result.getElement2Id() == null || result.getElement2Id().isEmpty()) {
		log.error("Could not find an equivalent port to old OSP Connection having ID: " + oldOspConnection.getId()
				+ " Type: " + result.getElement2Type() + "  element1ID: " + oldOspConnection.getElement1Id()
				+ " Element2ID: " + oldOspConnection.getElement2Id() + " for new Node2: ObjectID: "
				+ newNode2.getObjectId() + " ID: " + newNode2.getID_NPT());
		return null;
	}

	return saveOspConnection(result, versionId);
}


private OspConnectionNodeType getOspConnectionNodeTye(TelecomNodeBean node) {
	if (node instanceof Mdf)
		return OspConnectionNodeType.MdfPort;
	else if (node instanceof Odf)
		return OspConnectionNodeType.OdfPort;
	else
		return OspConnectionNodeType.NodeInterface;
}
public boolean isFreeAndCompatible(String versionId, OspConnection connection, String mdfhPortName) {
	if (getIsFree(connection)) {
		MdfPort mdfPort = null;
		if (OspConnectionNodeType.MdfPort.equals(connection.getElement1Type()))
			mdfPort = UcmdbServiceProvider.getInstance().getMdfPortService().loadById(connection.getElement1Id());
		else
			mdfPort = UcmdbServiceProvider.getInstance().getMdfPortService().loadById(connection.getElement2Id());
		if (mdfPort == null)
			return false;
		if (mdfPort.getPortName().equals(mdfhPortName))
			return true;
	}
	return false;
}

public void updateOspConnectionsStatus(String newStatus, String subNo, String versionId, Set<String> connectionsIds) {
	List<OspConnection> connections = findAnyMatching(QOspConnection.ospConnection.id.in(connectionsIds));
	updateOspConnectionsStatus(newStatus,subNo,versionId,connections);
	
}

public String autoLoadFullOspConnections(AutoLoadFullOspConnectionsDtoRequest request, String versionId)throws UcmdbException {
		
		//setUser(null, versionId);
		String result = "";
		Mdf mdf1 = UcmdbServiceProvider.getInstance().getMdfService().findByObjectIdAndVersionId(request.getNode1(), versionId);
		Mdf mdf2 =  UcmdbServiceProvider.getInstance().getMdfService().findByObjectIdAndVersionId(request.getNode2(), versionId);
		Iterator<MdfPort> mdf1Ports = null;
		Iterator<MdfPort> mdf2Ports = null;
		
		if(CopperDistributionCategoryType.MDF.toString().equalsIgnoreCase(request.getNode1Category()) && CopperDistributionCategoryType.IDF.toString().equalsIgnoreCase(request.getNode2Category())){
			mdf1Ports = UcmdbServiceProvider.getInstance().getMdfPortService().getSortedPorts(mdf1, null).iterator();
			mdf2Ports = UcmdbServiceProvider.getInstance().getMdfPortService().getSortedPorts(mdf2, "Principal").iterator();
		}
		
		if(CopperDistributionCategoryType.IDF.toString().equalsIgnoreCase(request.getNode1Category()) && CopperDistributionCategoryType.DP.toString().equalsIgnoreCase(request.getNode2Category())){
			mdf1Ports = UcmdbServiceProvider.getInstance().getMdfPortService().getSortedPorts(mdf1, "Secondary").iterator();
			mdf2Ports = UcmdbServiceProvider.getInstance().getMdfPortService().getSortedPorts(mdf2, null).iterator();
		}
		
		int created = 0;
		int failed =0;
		while (mdf1Ports.hasNext() && mdf2Ports.hasNext())
		{
			//		if(mdfvexists && cabinetexists)
			//			break;
			MdfPort mdf1Port = mdf1Ports.next();
			MdfPort mdf2Port = mdf2Ports.next();
			
			InvOspConnection ospConnection = new InvOspConnection(mdf1Port.getId(), OspConnectionNodeType.MdfPort, OspConnection.BACK, mdf2Port.getId(),
					OspConnectionNodeType.MdfPort, OspConnection.BACK, mdf1.getID_NPT(), mdf2.getID_NPT(), null);
			try
			{
				
				ospConnection.setVersionId(versionId);
				NetStatus netStatus = getNetStatus(OspConnection.SPARE);
				ospConnection.setNetStatus(netStatus.getId());
				saveOspConnection(ospConnection, versionId);
				
				created++;										
			}
			catch(Exception e)
			{
				failed++;									
			}
		}
		
		if(created!=0 || failed!=0){
			result += "Connections between "+request.getNode1()+" and " + request.getNode2() +":"+ created + " Connections Created successfully and "+ failed + " Connections Not Imported";
		}
		return result;
	}

public void updateOspConnectionStatusBykey(String subscriberNo, String status, String id, String versionId) throws UcmdbException{
		List<OspConnection> connections = new ArrayList<OspConnection>();
		OspConnection osp = loadById(id);
		connections.add(osp);
		updateOspConnectionsStatus(status, subscriberNo, versionId, connections);
		
	
	
}

public void saveOrUpdateOspConnection(String port1, String port2, String netStatus, String element1Type,
		String element1End, String element2Type, String element2End, String info, String node1Id, String node2Id,
		String versionName, OspConnection existingOspConnection, String versionId) throws UcmdbException{
		InvOspConnection ospConnection = null;
		NetStatus status = getNetStatus(netStatus);
		if (existingOspConnection == null) {
			ospConnection = new InvOspConnection();
			List<OspPort> freePorts1 = UcmdbServiceProvider.getInstance().getVersionService().getFreeOspPorts(node1Id, versionId);
			OspPort ospPort1 = findOspPortbyName(freePorts1, port1);
			
			List<OspPort> freePorts2 = UcmdbServiceProvider.getInstance().getVersionService().getFreeOspPorts(node2Id, versionId);
			OspPort ospPort2 = findOspPortbyName(freePorts2, port2);
			
			
			ospConnection.setElement1Id(ospPort1.getId());
			ospConnection.setElement2Id(ospPort2.getId());
			ospConnection.setNodeId(node1Id);
			ospConnection.setNode2Id(node2Id);
			ospConnection.setElement1End(OspConnection.BACK);
			ospConnection.setElement2End(OspConnection.BACK);
			ospConnection.setElement1Type(deduceOspConnectionNodeType(element1Type));
			ospConnection.setElement2Type(deduceOspConnectionNodeType(element2Type));
			ospConnection.setNetStatus(status.getId());
			ospConnection.setInvNetStatus(status);
			ospConnection.setNetStatusName(status.getName());
			ospConnection.setInfo(info);
			ospConnection.setVersionId(versionId);
		}
		else {
				ospConnection.setId(existingOspConnection.getId());
				
				ospConnection.setElement1Id(existingOspConnection.getElement1Id());
		         ospConnection.setElement1End(existingOspConnection.getElement1End());
		        ospConnection.setNodeId(existingOspConnection.getNodeId());
		        ospConnection.setElement1Type(existingOspConnection.getElement1Type());
		        
		        
		        ospConnection.setCable(existingOspConnection.getCable());
		        
		        ospConnection.setNode2Id(existingOspConnection.getNode2Id());
		        ospConnection.setElement2Id(existingOspConnection.getElement2Id());
		        ospConnection.setElement2End(existingOspConnection.getElement2End());
		        ospConnection.setElement2Type(existingOspConnection.getElement2Type());
		        
		        ospConnection.setNetStatus(existingOspConnection.getNetStatus());
		        ospConnection.setProvisionedDate(existingOspConnection.getProvisionedDate());
		        ospConnection.setVersionId(existingOspConnection.getVersionId());
		        ospConnection.setInfo(existingOspConnection.getInfo());
		        ospConnection.setInsertBy(existingOspConnection.getInsertBy());
		        ospConnection.setInsertdate(existingOspConnection.getInsertdate());
		        ospConnection.setChangedate(existingOspConnection.getChangedate());
		        ospConnection.setChangedby(existingOspConnection.getChangedby());
		        
			
		        ospConnection.setNetStatus(status.getId());
				ospConnection.setInvNetStatus(status);
				ospConnection.setNetStatusName(status.getName());
			SubNetStatus subNetStatus = null;
			List<NepStatusAttribute> sub = new ArrayList<>(UcmdbServiceProvider.getInstance().getNepStatusAttributeService()
					.getNepStatusAttributesByElementTypeAndNetStatus(PointElementType.Pair, status!=null ? status.getName() : ""));
			if(sub != null && !sub.isEmpty() && sub.get(0) != null ) {
				List<StatusAttributeSubNetStatusRelation> oo = UcmdbServiceProvider.getInstance().getStatusAttributeSubNetStatusRelationService()
				.findByNepStatusAttribute_Id(sub.get(0).getId());
				if( oo != null && !oo.isEmpty())
					subNetStatus=UcmdbServiceProvider
					.getInstance().getSubNetStatusService().loadById(oo.get(0).getSubNetStatusId());
				ospConnection.setSubNetStatus(subNetStatus.getId());
				ospConnection.setInvSubNetStatus(subNetStatus);
			}
			
			ospConnection.setInfo(info);
		}
		
		saveOspConnection(ospConnection, versionId);
		
	
	
}


public Collection<OspConnection> getOspConnectionByNode1OrNode2(String versionId, String neId) {
	
	if(neId == null || neId.isEmpty())
	{
		log.warn("Node ID should be filled");
	}
	if(neId == null)
		return null;
	return findAnyMatching(QOspConnection.ospConnection.versionId.eq(versionId)
			.and(QOspConnection.ospConnection.nodeId.eq(neId).or(QOspConnection.ospConnection.node2Id.eq(neId))));
}

private OspPort findOspPortbyName(List<OspPort> freePorts , String port) {
	
	OspPort resultOspPort = null;
	for (OspPort ospPort : freePorts)
	{
		if (ospPort.getPortName()!=null &&  ospPort.getPortName().equalsIgnoreCase(port)) {
			resultOspPort = ospPort;
			break;
		}
		else if (ospPort.getPortKey() !=null && ospPort.getPortKey().equalsIgnoreCase(port)) {
			resultOspPort = ospPort;
			break;
		}
	}	
	return resultOspPort;
}

private OspConnectionNodeType deduceOspConnectionNodeType(String nodeTypeCategory) {
	
	PossibleNodeType nodeType = deduceType(nodeTypeCategory);
	return deduceOspConnectionNodeType(nodeType);
}

private OspConnectionNodeType deduceOspConnectionNodeType(PossibleNodeType nodeType) {
	
	switch (nodeType)
	{
		case ODF:
			return OspConnectionNodeType.OdfPort;
		case MDF:
			return OspConnectionNodeType.MdfPort;
			
		default:
			return OspConnectionNodeType.NodeInterface;
	}
}

protected PossibleNodeType deduceType(String neType) {
	
	if(neType.equalsIgnoreCase("fdh"))
		neType = PossibleNodeType.Optical_Splitter.toString();
	
	if(MTATypeCategory.MSAN.toString().equals(neType) || MTATypeCategory.DSLAM.toString().equals(neType) || MTATypeCategory.MTAN.toString().equals(neType)
			|| MTATypeCategory.OLT.toString().equals(neType))
		return PossibleNodeType.MultiTechnologyAccess;
	
	else if(FiberDistributionCategoryType.ODF.toString().equals(neType) || FiberDistributionCategoryType.AP.toString().equals(neType) || FiberDistributionCategoryType.FTP.toString().equals(neType)
			|| FiberDistributionCategoryType.ATB.toString().equals(neType))
		return PossibleNodeType.ODF;
	
	else if(CopperDistributionCategoryType.MDF.toString().equals(neType) || CopperDistributionCategoryType.IDF.toString().equals(neType)
			|| CopperDistributionCategoryType.DP.toString().equals(neType))
		return PossibleNodeType.MDF;
	
	else if(PossibleNodeType.MDU.toString().equals(neType))
		return PossibleNodeType.MDU;
	
	else if(PossibleNodeType.Optical_Splitter.toString().equals(neType))
		return PossibleNodeType.Optical_Splitter;
	
	else if(OntTypeCategory.BONT.toString().equals(neType))
		return PossibleNodeType.ONT;
	
	return null;
}

public List<TransferredOspConnection> getTransferedOspConnectionsByNode1OrNode2(String versionId, String neId) {

    if (neId == null || neId.isEmpty()) {
        log.warn("Node ID should be filled");
    }

    List<OspConnection> ospConnections = findAnyMatching(
        QOspConnection.ospConnection.versionId.eq(versionId)
            .and(
                QOspConnection.ospConnection.nodeId.eq(neId)
                    .or(QOspConnection.ospConnection.node2Id.eq(neId))
            )
    );

    List<TransferredOspConnection> list = new ArrayList<>();

    if (ospConnections != null && !ospConnections.isEmpty()) {
        for (OspConnection ospConnection : ospConnections) {
            list.add(getTransferredOspConnection(ospConnection));
        }
    }

    return list;
}

public List<OspConnection> getSecondaryPair(OpticalSplitter fdh, Odf ap, String versionId, Integer numberOfTrails, Set<String> excludedOspConnection) throws UcmdbException
{
			
	List<OspConnection> connections = getFreeOspConnectionBetweenNodes(versionId, fdh.getNeType(), fdh.getID_NPT(), ap.getNeType(), ap.getID_NPT());
	List<OspConnection> result = new ArrayList<OspConnection>();
	if(connections != null &&  !connections.isEmpty())
	{
		
		
		int i = 0;
		for(OspConnection connection : connections)
		{
			if(excludedOspConnection == null  ||  !excludedOspConnection.contains(connection.getId())) 
			{
				result.add(connection);
				i++;
				if(numberOfTrails.equals(i))
					break;
			}
		}

	}
	return result;
}

public List<OspConnection> getFreeOspConnectionBetweenNodes(String versionId, PossibleNodeType node1Type, String node1Id, PossibleNodeType node2Type, String node2Id) throws UcmdbException {
	
	List<OspConnection> allOspConnections = getOspConnectionsBetweenNodes( node1Id, node2Id,versionId);
	// return allOspConnections.stream().filter(connection -> getIsFree(versionId, connection, node1Type, node1Id, node2Type, node2Id)).collect(Collectors.toList());
	
	ForkJoinPool pool = new ForkJoinPool(EnvironmentUtil.defaultParallelismLevel());
	try
	{
		return pool.submit(
		        () -> allOspConnections.stream().parallel().filter(connection -> transactionalIsFree(versionId, connection, node1Type, node1Id, node2Type, node2Id)).collect(Collectors.toList()))
		        .join();
		
	}
	finally
	{
		pool.shutdown();
	}
	
}

private boolean transactionalIsFree(String versionId, OspConnection ospConnection, PossibleNodeType node1Type, String node1Id, PossibleNodeType node2Type, String node2Id) {
	return txTemplate.execute(new TransactionCallback<Boolean>() {
		@Override
		public Boolean doInTransaction(TransactionStatus status) {
			try
			{
				return getIsFree(versionId, ospConnection, node1Type, node1Id, node2Type, node2Id);
			}
			catch(Exception e)
			{
				log.error(e.getMessage());
				status.setRollbackOnly();
				return false;
			}
		}
	});
}

public List<OspConnection> getUnusedOspConnectionBetweenNodes(String versionId, String node1Id, String node2Id)
		throws UcmdbException {
	List<OspConnection> allOspConnections = getOspConnectionsBetweenNodes(versionId, node1Id, node2Id);
	// return allOspConnections.stream().filter(connection -> getIsUnused(versionId,
	// connection)).collect(Collectors.toList());

	ForkJoinPool pool = new ForkJoinPool(EnvironmentUtil.defaultParallelismLevel());

	try {
		List<OspConnection> unusedconnections = pool.submit(() -> allOspConnections.stream().parallel()
				.filter(connection -> transactionalIsUnused(versionId, connection)).collect(Collectors.toList()))
				.join();
		if (unusedconnections != null && !unusedconnections.isEmpty()) {
			log.info("unusedconnections size = " + unusedconnections.size());
			return unusedconnections;
		}

		List<OspConnection> freeConnections = pool
				.submit(() -> allOspConnections.stream().parallel()
						.filter(connection -> transactionalIsFree(versionId, connection)).collect(Collectors.toList()))
				.join();
		return freeConnections;

	} finally {
		pool.shutdown();
	}

}

public boolean getIsUnused(String versionId, OspConnection ospConnection) {

	NodeInterfaceBean nodeInterfaceBean = _getActivePort(ospConnection, versionId);
	List<OspConnection> equivalentOspConnection = new ArrayList<>();
	equivalentOspConnection.add(ospConnection);

	if (nodeInterfaceBean != null) {
		List<NodeInterfaceBean> twinPorts = versionService.getEquivalentPorts(versionId, nodeInterfaceBean);

		for (NodeInterfaceBean twinPort : twinPorts) {
			ActivePort port = new ActivePort(twinPort);
			List<OspConnection> connections = getOspConnectionByElementId(versionId, port.getId());
			if (connections != null)
				equivalentOspConnection.addAll(connections);
		}
	}

	for (OspConnection connection : equivalentOspConnection) {
		InvNetworkElement node1 = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
				.loadById(connection.getNodeId());
		if (node1 == null) {
			return false;
		}
		String typeCategory1 = node1.getTypeCategory() != null ? node1.getTypeCategory().toString()
				: node1.getTypeName();

		InvNetworkElement node2 = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
				.loadById(connection.getNode2Id());
		if (node2 == null) {
			return false;
		}
		String typeCategory2 = node2.getTypeCategory() != null ? node2.getTypeCategory().toString()
				: node2.getTypeName();

		if (!FiberDistributionCategoryType.ODF.toString().equals(typeCategory1)
				&& !FiberDistributionCategoryType.ODF.toString().equals(typeCategory2))
			if (_checkOspConnectionStatus(connection))
				return true;

		List<ServiceTrailHop> hops = UcmdbServiceProvider.getInstance().getServiceTrailHopService()
				.findByOspConnectionIdAndVersionId(connection.getId(), versionId);

		return (hops == null || hops.isEmpty());

	}

	return false;

}

public OspConnection createConnectionBetweenNodes(String versionId, String node1Id, OspPort port1, String node2Id,
		OspPort port2) throws UcmdbException, UcmdbWarning {
	InvNetworkElement node1 = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(node1Id);
	InvNetworkElement node2 = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(node1Id);

	log.info("Start creating connection between : " + node1.getNodeName() + " and " + node2.getNodeName());
	Predicate<OspPort> filter1 = node1.getNodeType().equals(PossibleNodeType.ODF)
			&& FiberDistributionCategoryType.ODF.equals(node1.getTypeCategory())
			&& node2.getNodeType().equals(PossibleNodeType.Optical_Splitter)
					? port -> port.getPortKey().toLowerCase().contains("back")
					: node1.getNodeType().equals(PossibleNodeType.MultiTechnologyAccess)
							? port -> ((ActivePort) port).getSrcPort().getInterfaceType().isGPON()
							: null;

	if (port1 == null) {
		log.info("finding free port on node 1");
		port1 = findPortWithNoOspConnection(versionId, node1, filter1);

		if (port1 == null)
			throw new Port1NotFound("No Free Ports Found on : " + node1.getNodeName());

	}
	Predicate<OspPort> filter2 = node1.getNodeType().equals(PossibleNodeType.MultiTechnologyAccess)
			&& node2.getNodeType().equals(PossibleNodeType.ODF)
					? port -> port.getPortKey().toLowerCase().contains("front")
					: null;

	if (port2 == null) {
		log.info("finding free port on node 2");
		port2 = findPortWithNoOspConnection(versionId, node2, filter2);
	}

	if (port2 == null)
		throw new Port2NotFound("No Free Ports Found on : " + node1.getNodeName());

	if (port1 != null && port2 != null) {
		OspConnection connection = new OspConnection(port1.getId(), port1.getOspConnectionElementType(),
				OspConnection.BACK, port2.getId(), port2.getOspConnectionElementType(), OspConnection.BACK,
				node1.getId(), node2.getId(), versionId);
		return saveOrUpdateOspConnections(Arrays.asList(connection), versionId).get(0);
	}
	log.info("no enough ports found to create connection");
	return null;
}

@ToBeImplemented

public List<OspPort> getFreeAPPort(Odf ap, Integer numberOfTrails, String versionId) throws UcmdbException {

	List<OspPort> result = new ArrayList<>();

//	int i = 0;
//	if(ap.getOdfCabinets() != null)
//	{
//		for (OdfCabinet cabinet : ap.getOdfCabinets())
//		{
//			if(cabinet.getMagazines() != null)
//			{
//				for (OdfMagazine magazine : cabinet.getMagazines())
//				{
//					if(magazine.getPorts() != null)
//					{
//						for (OdfPort port : magazine.getPorts())
//						{
//							List<OspConnection> connections = NepServices.getVersionService().getOspConnectionByElementId(versionId, port.getId());
//							if(connections == null || connections.isEmpty())
//							{
//								result.add(new FiberPort(port, cabinet));
//								i++;
//								if(numberOfTrails!=null && numberOfTrails.equals(i))
//									break;
//								
//							}
//							
//						}
//					}
//				}
//			}
//		}
//	}
	return result;
}

@ToBeImplemented
public OspPort findPortWithNoOspConnection(String versionId, InvNetworkElement node, Predicate<OspPort> filter) {

//	NetworkElementCache<OspPort> nodePortsCache = getNEPortsCache(node);
//	if(nodePortsCache != null)
//	{
//		Iterator<OspPort> nodePortsIterator = nodePortsCache.iterator();
//		while(nodePortsIterator.hasNext())
//		{
//			
//			OspPort next = nodePortsIterator.next();
//			if(filter != null && !filter.test(next))
//				continue;
//			
//				List<OspConnection> connections = NepServices.getVersionService().getOspConnectionByElementId(versionId, next.getId());
//			if(connections == null || connections.isEmpty())
//				return next;
//				
//		}
//	}

	return null;
}


public List<TransferredOspConnection> convertToTransferredOspConnection(ServiceType serviceType, Integer order, String versionId, List<OspConnection> ospConnections) throws UcmdbException {
	List<TransferredOspConnection> list = new ArrayList<>();
	
	try {

		if(ospConnections != null && ospConnections.size() > 0)
		{
			for (OspConnection ospConnection : ospConnections)
			{
				TransferredOspConnection osp = getTransferredOspConnection(ospConnection);
				UcmdbServiceProvider.getInstance().getServiceTrailService()._fixDirection(serviceType, order, osp, null);
				list.add(getTransferredOspConnection(ospConnection));
			}
			
		}
	}
	finally {
	}
	return list;
}


public boolean getIsFree(String versionId, OspConnection ospConnection, PossibleNodeType node1Type, String node1Id,
		PossibleNodeType node2Type, String node2Id) {
	try {
//		NodeInterfaceBean nodeInterfaceBean = _getActivePort(ospConnection, versionId);

		List<OspConnection> equivalentOspConnection = new ArrayList<>();
		equivalentOspConnection.add(ospConnection);

//		if(nodeInterfaceBean != null)
//		{
//			log.info("check  if connection is free on port : " + nodeInterfaceBean.getKey());
//			List<NodeInterfaceBean> twinPorts = getEquivalentPorts(versionId, nodeInterfaceBean);
//			
//			for (NodeInterfaceBean twinPort : twinPorts)
//			{
//				
//				ActivePort port = new ActivePort(twinPort);
//				List<OspConnection> connections = getVersionService().getOspConnectionByElementId(versionId, port.getId());
//				if(connections != null)
//					equivalentOspConnection.addAll(connections);
//			}
//		}

		for (OspConnection connection : equivalentOspConnection) {
			if (OspConnectionNodeType.MdfPort.equals(connection.getElement1Type())
					|| OspConnectionNodeType.MdfPort.equals(connection.getElement2Type()))
				return _checkOspConnectionStatus(connection);

			InvNetworkElement node1 = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
					.findByVersionIdAndId(versionId, node1Id);
			if (node1 == null) {
				return false;
			}
			String typeCategory1 = node1.getTypeCategory() != null ? node1.getTypeCategory().toString()
					: node1.getNodeType().toString();

			InvNetworkElement node2 = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
					.findByVersionIdAndId(versionId, node2Id);
			if (node2 == null) {
				return false;
			}
			String typeCategory2 = node2.getTypeCategory() != null ? node2.getTypeCategory().toString()
					: node2.getNodeType().toString();

			if (!FiberDistributionCategoryType.ODF.toString().equals(typeCategory1)
					&& !FiberDistributionCategoryType.ODF.toString().equals(typeCategory2)) {
				return _checkOspConnectionStatus(connection);

			}
			if (PossibleNodeType.ODF.equals(node1.getNodeType()) || PossibleNodeType.ODF.equals(node2.getNodeType())) {

//				List<ServiceTrailHop> hops = IterableConverter
//				        .toList(NepRegistry.getVersion().getServiceTrailHopRepository().findAllWhere(versionId, QServiceTrailHop.serviceTrailHop.ospConnection.id.eq(connection.getId())));
//				
//				if(hops != null && !hops.isEmpty())
//				{
				if ((FiberDistributionCategoryType.ODF.toString().equals(typeCategory1)
						&& PossibleNodeType.Optical_Splitter.toString().equals(typeCategory2))
						|| (FiberDistributionCategoryType.ODF.toString().equals(typeCategory2)
								&& PossibleNodeType.Optical_Splitter.toString().equals(typeCategory1))
						|| (MTATypeCategory.OLT.toString().equals(typeCategory1)
								&& FiberDistributionCategoryType.ODF.toString().equals(typeCategory2))
						|| (MTATypeCategory.OLT.toString().equals(typeCategory2)
								&& FiberDistributionCategoryType.ODF.toString().equals(typeCategory1))) {
					List<String> subscribers = UcmdbServiceProvider.getInstance().getSubscriberService()
							.getSubscribersByConnection(connection.getId(), versionId);

					Integer subscriberCount = subscribers != null && !subscribers.isEmpty() ? subscribers.size() : 0;
//						Set<String> subscriberIds = new HashSet<>();
//						for (ServiceTrailHop hop : hops)
//						{
//							ServiceTrail trail = NepServices.getVersionService().getServiceTrailById(versionId, hop.getServiceTrailId());
//							
//							if(trail != null && trail.getSubscriber() != null)
//							{
//								subscriberIds.add(trail.getSubscriber().getId());
//								
//							}
//						}
//						log.info("connection used by " + subscriberIds.size());
//						return subscriberIds.size() < 32;

					return subscriberCount < 32;
				}
//				}
//				else
//					return true;
			}
		}

		return false;
	} finally {
	}
}

@SuppressWarnings("rawtypes")
private NodeInterfaceBean _getActivePort(OspConnection ospConnection, String versionId) {
	String interfaceId = null;
	if (OspConnectionNodeType.NodeInterface.equals(ospConnection.getElement1Type()))
		interfaceId = ospConnection.getElement1Id();

	if (OspConnectionNodeType.NodeInterface.equals(ospConnection.getElement2Type()))
		interfaceId = ospConnection.getElement2Id();

	if (interfaceId != null) {
		NodeInterfaceBean nodeInterfaceBean = null;
		if (interfaceId.contains("-")) {
			String[] split = interfaceId.split("-");
			if (split.length == 2) {
				// To implement
//				TelecomNodeBean node = NepServices.getVersionService().getTelecomNode(versionId, split[0]);
//				if(node != null)
//				{
//					nodeInterfaceBean = NepServices.getPhyInfoService().getNodeInterfaceByKey(node, split[1]);
//				}
			}

		} else {
			// To implement

//			nodeInterfaceBean = NepServices.getVersionService().getNodeInterfaceBean(versionId, interfaceId);
		}

		return nodeInterfaceBean;
	}
	return null;
}

private boolean _checkOspConnectionStatus(OspConnection ospConnection) {
	if (ospConnection.getNetStatus() != null) {
		String status = UcmdbServiceProvider.getInstance().getNetStatusService().loadById(ospConnection.getNetStatus())
				.getName();
		if (status != null) {
			String contractedStatus = status.replace(" ", "").toLowerCase();

			if (contractedStatus.contains("shift") || contractedStatus.equalsIgnoreCase("pendinginstallation")
					|| contractedStatus.equalsIgnoreCase("pendingdisconnection")
					|| contractedStatus.equalsIgnoreCase("reservedpair")
					|| contractedStatus.equalsIgnoreCase("workingpair")
					|| contractedStatus.equalsIgnoreCase("movedtomsan")
					|| contractedStatus.equalsIgnoreCase("faultypair")
					|| contractedStatus.equalsIgnoreCase("temp.disconnected"))
				return false;
		}
	}
	return true;
}

private boolean transactionalIsUnused(String versionId, OspConnection ospConnection) {
	return txTemplate.execute(new TransactionCallback<Boolean>() {
		@Override
		public Boolean doInTransaction(TransactionStatus status) {
			return getIsUnused(versionId, ospConnection);
		}
	});
}

private boolean transactionalIsFree(String versionId, OspConnection ospConnection) {
	return txTemplate.execute(new TransactionCallback<Boolean>() {
		@Override
		public Boolean doInTransaction(TransactionStatus status) {
			return getIsFree(versionId, ospConnection, null, ospConnection.getNodeId(), null,
					ospConnection.getNode2Id());
		}
	});
}

}
