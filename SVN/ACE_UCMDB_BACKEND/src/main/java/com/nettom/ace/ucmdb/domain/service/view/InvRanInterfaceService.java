package com.nettom.ace.ucmdb.domain.service.view;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.InterfacesTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.RanInterfaceTransmissionTechnology;
import com.nettom.ace.ucmdb.domain.model.network.logical.PointCode;
import com.nettom.ace.ucmdb.domain.model.network.logical.QPointCode;
import com.nettom.ace.ucmdb.domain.model.network.logical.QRanInterfaceParticipant;
import com.nettom.ace.ucmdb.domain.model.network.logical.QRanLogicalInterfacePort;
import com.nettom.ace.ucmdb.domain.model.network.logical.RanInterfaceParticipant;
import com.nettom.ace.ucmdb.domain.model.network.logical.RanLogicalInterface;
import com.nettom.ace.ucmdb.domain.model.network.logical.RanLogicalInterfacePort;
import com.nettom.ace.ucmdb.domain.model.network.logical.RanVirtualInterfacePort;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QLogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QSubInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface;
import com.nettom.ace.ucmdb.domain.model.view.logical.InvRanInterface;
import com.nettom.ace.ucmdb.domain.model.view.logical.InvRanInterfacePort;
import com.nettom.ace.ucmdb.domain.model.view.logical.QInvRanInterface;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBsc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBts;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvENodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRnc;
import com.nettom.ace.ucmdb.domain.repository.view.InvRanInterfaceRepository;
import com.nettom.ace.ucmdb.domain.service.LogicalInterfaceService;
import com.nettom.ace.ucmdb.domain.service.PointCodeService;
import com.nettom.ace.ucmdb.domain.service.RanInterfaceParticipantService;
import com.nettom.ace.ucmdb.domain.service.RanLogicalInterfacePortService;
import com.nettom.ace.ucmdb.domain.service.RanLogicalInterfaceService;
import com.nettom.ace.ucmdb.domain.service.RanVirtualInterfacePortService;
import com.nettom.ace.ucmdb.domain.service.SubInterfaceService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.querydsl.core.types.dsl.BooleanExpression;

@Service
public class InvRanInterfaceService extends UcmdbGenericEntityService<InvRanInterface, String, InvRanInterfaceRepository> {
	@Autowired
	private RanLogicalInterfaceService ranLogicalInterfaceService;
	@Autowired
	private InvNetworkElementService invNetworkElementService;
	@Autowired
	private RanInterfaceParticipantService ranInterfaceParticipantService;
	@Autowired
	private PointCodeService pointCodeService;
	@Autowired
	private RanLogicalInterfacePortService ranLogicalInterfacePortService;
	@Autowired
	private RanVirtualInterfacePortService ranVirtualInterfacePortService;
	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	@Autowired
	private SubInterfaceService subInterfaceService;
	@Autowired
	private InvBscService invBscService;
	@Autowired
	private InvBtsService invBtsService;
	@Autowired
	private InvRncService invRncService;
	@Autowired
	private InvNodeBService invNodeBService;
	@Autowired
	private InvENodeBService invENodeBService;

	public InvRanInterface findByNameAndVersionId(String elementName, String selectedVersionId)  {
		return getRepository().findByNameAndVersionId(elementName, selectedVersionId);
	}
	@Transactional
	public void saveInvRanInterface(InvRanInterface invRanInterface, String versionId,boolean isAutoImport) throws UcmdbException {
		if (invRanInterface == null)
			throw new RuntimeException(UcmdbI18nManager.getTextParam("exception.mandatory.field.is.missing", "Site"));
		if (invRanInterface.getName() == null || invRanInterface.getName().trim().isEmpty()) {
			throw new UcmdbException(UcmdbI18nManager.getText("exception.node.fillName"));
		}
		RanLogicalInterface ranInterface = null;
		RanInterfaceParticipant participantA = null,participantB = null;//source A,destination B
		//String realInstanceIdA=null;
		//String realInstanceIdB=null;

		if(invRanInterface.getParticipants().get("source")!=null)
		{

			participantA =invRanInterface.getParticipants().get("source");
			//realInstanceIdA =participantA.getRealInstanceId();
			if(participantA.getId()!=null)
				participantA = ranInterfaceParticipantService.loadById(participantA.getId());



		}
		if(invRanInterface.getParticipants().get("destination")!=null)
		{
			participantB =invRanInterface.getParticipants().get("destination");
			//	realInstanceIdB =participantB.getRealInstanceId();
			if(participantB.getId()!=null)
				participantB = ranInterfaceParticipantService.loadById(participantB.getId());

		}
		if (invRanInterface.getId() == null) {
			ranInterface = new RanLogicalInterface(getIdStatic());
			ranInterface.setVersionId(versionId);
			ranInterface.setName(invRanInterface.getName());
			ranInterface.setType(invRanInterface.getType());
			ranInterface.setTechnology(invRanInterface.getTechnology());
			ranInterface.setRxbw(invRanInterface.getRxbw());
			ranInterface.setTxbw(invRanInterface.getTxbw());


			//test logical interface
			String name = invRanInterface.getName();
			String type = invRanInterface.getType() == null ? "" : invRanInterface.getType().toString();
			String technology = invRanInterface.getTechnology() == null ? "" : invRanInterface.getTechnology().toString();
			String sourceId = participantA == null ? null : participantA.getInstanceId();
			String destId = participantB == null ? null : participantB.getInstanceId();

			testRanLogicalInterface(invRanInterface.getId(),name, type , technology, sourceId, destId, versionId, isAutoImport);

			ranLogicalInterfaceService.save(ranInterface);

			if(participantA!=null && participantA.getInstanceId() != null && participantA.getNodeType() != null)
			{

				participantA.setId(getIdStatic());
				participantA.setInterfaceRef(ranInterface.getId());
				ranInterfaceParticipantService.save(participantA);
			}

			if(participantB!=null && participantB.getInstanceId() != null && participantB.getNodeType() != null)
			{

				participantB.setId(getIdStatic());
				participantB.setInterfaceRef(ranInterface.getId());
				ranInterfaceParticipantService.save(participantB);
			}


			//physical ports
			//Map<String, List<RanLogicalInterfacePort>> portMap = new HashMap<String, List<RanLogicalInterfacePort>>();
			for(String key : invRanInterface.getPhysicalPorts().keySet())
			{
				List<InvRanInterfacePort> ports = invRanInterface.getPhysicalPorts().get(key);
				for(InvRanInterfacePort portVw : ports)
				{
					RanLogicalInterfacePort port = new RanLogicalInterfacePort();
					if(key.equals(findRealObject(participantA.getInstanceId()))) {
						port.setParticipant(participantA.getId());
					}else if(participantB!=null && key.equals(findRealObject(participantB.getInstanceId()))) {
						port.setParticipant(participantB.getId());
					}
					port.setSubInterfaceIndex(portVw.getSubInterfaceIndex());
					port.setPortKey(portVw.getPortKey());
					port.setAdditionalInfo(portVw.getAdditionalInfo());
					port.setNextHopIp(portVw.getGateway());
					port.setIp(portVw.getIp());
					port.setSubnet(portVw.getSubnet());
					port.setVlan(portVw.getVlan());
					port.setId(getIdStatic());
					/*	RanInterfaceParticipant ranInterfaceParticipant = ranInterfaceParticipantService.loadById(port.getParticipant());
					if(port.getParticipant() == null || participantMap.get(ranInterfaceParticipant.getInstanceId()) == null)
						continue;

					port.setParticipant(participantMap.get(ranInterfaceParticipant.getInstanceId()).getId());
					/*if(portMap.get(key) == null)
						portMap.put(key, new ArrayList<RanLogicalInterfacePort>());
					portMap.get(key).add(port);*/
					ranLogicalInterfacePortService.save(port);
				}
			}
			//ranLogicalInterface.setPhysicalPorts(portMap);
			//virtual ports
			//Map<String, List<RanVirtualInterfacePort>> virtualPortMap = new HashMap<String, List<RanVirtualInterfacePort>>();
			for(String key : invRanInterface.getVirtualPorts().keySet())
			{

				List<InvRanInterfacePort> ports = invRanInterface.getVirtualPorts().get(key);
				for(InvRanInterfacePort portVw : ports)
				{
					RanVirtualInterfacePort port = new RanVirtualInterfacePort();
					//String invNodeId=key;
					if(key.equals(findRealObject(participantA.getInstanceId()))) {
						port.setParticipant(participantA.getId());
						/*if(realInstanceIdA!=null)
							invNodeId=realInstanceIdA;*/
					}else if(participantB!=null && key.equals(findRealObject(participantB.getInstanceId()))) {
						port.setParticipant(participantB.getId());
						/*if(realInstanceIdB!=null)
							invNodeId=realInstanceIdB;*/
					}
					port.setSubInterfaceIndex(portVw.getSubInterfaceIndex());
					port.setPortKey(portVw.getPortKey());
					port.setAdditionalInfo(portVw.getAdditionalInfo());
					port.setNextHopIp(portVw.getGateway());
					port.setIp(portVw.getIp());
					port.setSubnet(portVw.getSubnet());
					port.setVlan(portVw.getVlan());
					port.setPortKey(portVw.getPortKey());
					port.setId(getIdStatic());
					/*RanInterfaceParticipant ranInterfaceParticipant = ranInterfaceParticipantService.loadById(port.getParticipant());
					if(port.getParticipant() == null || participantMap.get(ranInterfaceParticipant.getInstanceId()) == null)
						continue;
					port.setParticipant(participantMap.get(ranInterfaceParticipant.getInstanceId()).getId());
					/*if(virtualPortMap.get(key) == null)
						virtualPortMap.put(key, new ArrayList<RanVirtualInterfacePort>());*/

					LogicalInterface logicalInterf = logicalInterfaceService
							.findAnyMatching(QLogicalInterface.logicalInterface.versionId.eq(versionId)
									.and(QLogicalInterface.logicalInterface.nodeId.eq(findRealObject(key)))
									.and(QLogicalInterface.logicalInterface.interfaceName
											.equalsIgnoreCase(port.getPortKey()).or(QLogicalInterface.logicalInterface.interfaceId
													.eq(port.getPortKey())))).stream().findFirst().orElse(null);

					if(logicalInterf != null)
					{
						port.setPortKey(logicalInterf.getId());
						//	virtualPortMap.get(key).add(port);
						ranVirtualInterfacePortService.save(port);
					}

				}
			}
			//	ranLogicalInterface.setVirtualPorts(virtualPortMap);
			//point code
			//Map<String, List<PointCode>> pointCodeMap = new HashMap<String, List<PointCode>>();
			for(String key : invRanInterface.getPointCodes().keySet())
			{
				List<PointCode> pointCodes = invRanInterface.getPointCodes().get(key);

				if(pointCodes!=null)
					for(PointCode pointCode : pointCodes)
					{
						if(key.equals(findRealObject(participantA.getInstanceId()))) {
							pointCode.setParticipant(participantA.getId());
						}else if(participantB!=null && key.equals(findRealObject(participantB.getInstanceId()))) {
							pointCode.setParticipant(participantB.getId());
						}
						pointCode.setId(getIdStatic());
						/*	RanInterfaceParticipant ranInterfaceParticipant = ranInterfaceParticipantService.loadById(pointCode.getParticipant());

						if(pointCode.getParticipant() == null || participantMap.get(ranInterfaceParticipant.getInstanceId()) == null)
							continue;
						pointCode.setParticipant(participantMap.get(ranInterfaceParticipant.getInstanceId()).getId());
						/*if(pointCodeMap.get(key) == null)
							pointCodeMap.put(key, new ArrayList<PointCode>());
						pointCodeMap.get(key).add(pointCode);*/
						pointCodeService.save(pointCode);
					}
			}
			//	ranLogicalInterface.setPointCodeMap(pointCodeMap);

		}else{


			ranInterface = ranLogicalInterfaceService.loadById(invRanInterface.getId());
			if (ranInterface == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Ran Interface"));
			}

			String sourceId = null, newSourceId = null ,destId = null, newDestId = null;
			Map<String, RanInterfaceParticipant> oldParticipants = new HashMap<String, RanInterfaceParticipant>();
			Iterator<RanInterfaceParticipant> iterator = ranInterfaceParticipantService
					.findAnyMatching(QRanInterfaceParticipant.ranInterfaceParticipant.interfaceRef.eq(invRanInterface.getId())).iterator();
			boolean enodeBparticipant = false;
			Map<String, List<RanLogicalInterfacePort>> oldPhysicalPorts = new HashMap<>();
			Map<String, List<RanVirtualInterfacePort>> oldVirtualPorts = new HashMap<>();
			Map<String,List<PointCode>> oldPointCodes = new HashMap<>();
			if(iterator.hasNext())
			{
				RanInterfaceParticipant participant = iterator.next();
				sourceId =  participant.getInstanceId();
				oldParticipants.put(findRealObject(participant.getInstanceId()), participant);
				if(participant.getNodeType().equals(PossibleNodeType.eNodeB))
					enodeBparticipant = true;
				List<RanLogicalInterfacePort> ports = ranLogicalInterfacePortService.
						findAnyMatching(QRanLogicalInterfacePort.ranLogicalInterfacePort.participant.eq(participant.getId()));
				if(!ports.isEmpty()) {
					oldPhysicalPorts.put(findRealObject(participant.getInstanceId()), ports.stream().filter(port -> !(port instanceof RanVirtualInterfacePort))
							.collect(Collectors.toList()));

					oldVirtualPorts.put(findRealObject(participant.getInstanceId()),ports.stream().filter(port -> (port instanceof RanVirtualInterfacePort))
							.map(elt->(RanVirtualInterfacePort)elt)
							.collect(Collectors.toList()));
				}
				List<PointCode> ports__ = pointCodeService.findAnyMatching(QPointCode
						.pointCode.participant.eq(participant.getId()));
				if(!ports__.isEmpty())

					oldPointCodes.put(findRealObject(participant.getInstanceId()),ports__);
			}
			if(iterator.hasNext())
			{
				RanInterfaceParticipant participant = iterator.next();
				destId =  participant.getInstanceId();
				oldParticipants.put(findRealObject(participant.getInstanceId()), participant);
				if(participant.getNodeType().equals(PossibleNodeType.eNodeB))
					enodeBparticipant = true;
				List<RanLogicalInterfacePort> ports = ranLogicalInterfacePortService.
						findAnyMatching(QRanLogicalInterfacePort.ranLogicalInterfacePort.participant.eq(participant.getId()));
				if(!ports.isEmpty()) {
					oldPhysicalPorts.put(findRealObject(participant.getInstanceId()), ports.stream().filter(port -> !(port instanceof RanVirtualInterfacePort))
							.collect(Collectors.toList()));

					oldVirtualPorts.put(findRealObject(participant.getInstanceId()),ports.stream().filter(port -> port instanceof RanVirtualInterfacePort).map(elt->(RanVirtualInterfacePort)elt)
							.collect(Collectors.toList()));
				}
				List<PointCode> ports__ = pointCodeService.findAnyMatching(QPointCode
						.pointCode.participant.eq(participant.getId()));
				if(!ports__.isEmpty())

					oldPointCodes.put(findRealObject(participant.getInstanceId()),ports__);
			}


			//old ports
			Map<String, Map<String, RanLogicalInterfacePort>> oldPortMap = new HashMap<String, Map<String, RanLogicalInterfacePort>>();


			for (String key : oldPhysicalPorts.keySet())
			{
				oldPortMap.put(key, new HashMap<String, RanLogicalInterfacePort>());
				for (RanLogicalInterfacePort port : oldPhysicalPorts.get(key))
				{
					oldPortMap.get(key).put(port.toString(), port);
				}
			}

			//old virtual ports
			Map<String, Map<String, RanVirtualInterfacePort>> oldVirtualMap = new HashMap<String, Map<String, RanVirtualInterfacePort>>();
			for (String key : oldVirtualPorts.keySet())
			{

				oldVirtualMap.put(key, new HashMap<String, RanVirtualInterfacePort>());

				// old key is interface id but the port key coming from client or automimporter is interface name
				// so we need to get interface name for old value
				for (RanVirtualInterfacePort port : oldVirtualPorts.get(key))
				{
					LogicalInterface logicalInterface = logicalInterfaceService.loadById(port.getPortKey());
					/*
							.findAnyMatching(QLogicalInterface.logicalInterface.versionId.eq(versionId)
									.and(QLogicalInterface.logicalInterface.nodeId.eq(key))
									.and(QLogicalInterface.logicalInterface.interfaceName
											.equalsIgnoreCase(port.getPortKey()).or(QLogicalInterface.logicalInterface.interfaceId
													.eq(port.getPortKey())))).stream().findFirst().orElse(null);*/
					if(logicalInterface != null)
						oldVirtualMap.get(key).put(logicalInterface.getInterfaceName()+(port.getSubInterfaceIndex() == null ? "" :"_" +port.getSubInterfaceIndex()), port);
				}
			}


			Map<String, Map<Integer, PointCode>> oldPointCode = new HashMap<String, Map<Integer, PointCode>>();
			for (String key : oldPointCodes.keySet())
			{
				oldPointCode.put(key, new HashMap<Integer, PointCode>());
				for (PointCode pointCode : oldPointCodes.get(key))
				{
					oldPointCode.get(key).put(pointCode.getDecValue(), pointCode);
				}
			}

			if(invRanInterface.getName() != null && invRanInterface.getName().length() > 100)
			{
				UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("exception.ran.interface.name.less.characters"));
				throw e;

			}

			if(invRanInterface.getType() == null || invRanInterface.getType().toString().isEmpty())
			{
				UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("exception.no.type.defined.interface", ranInterface.getName()));
				throw e;
			}

			if(!enodeBparticipant && (invRanInterface.getTechnology() == null || invRanInterface.getTechnology().toString().isEmpty()))
			{
				UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("exception.no.technology.defined.interface", ranInterface.getName()));
				throw e;
			}

			if(invRanInterface.getParticipants().isEmpty())
			{
				UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("exception.ran.interface.undefined.source", ranInterface.getName()));
				throw e;
			}

			if(invRanInterface.getParticipants().get("source")!=null)
			{

				RanInterfaceParticipant participant = invRanInterface.getParticipants().get("source");
				newSourceId =  participant.getInstanceId();
			}
			if(invRanInterface.getParticipants().get("destination")!=null)
			{
				RanInterfaceParticipant participant = invRanInterface.getParticipants().get("destination");
				newDestId =  participant.getInstanceId();
			}
			if(!invRanInterface.getName().equals(ranInterface.getName())
					|| !invRanInterface.getType().equals(ranInterface.getType().toString())
					|| (!enodeBparticipant && !invRanInterface.getTechnology().equals(ranInterface.getTechnology().toString()))
					|| (!newSourceId.equals(sourceId) && !newSourceId.equals(destId)) || (!newDestId.equals(destId) && !newDestId.equals(sourceId)))
			{
				if(ranLogicalInterfaceExist(invRanInterface.getId(),versionId, invRanInterface.getName(), invRanInterface.getType(), invRanInterface.getTechnology(), newSourceId, newDestId))
				{
					UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("exception.ran.interface.same.name", ranInterface.getName()));
					throw e;
				}
			}
			Map<String, RanInterfaceParticipant> newparticipants = new HashMap<String, RanInterfaceParticipant>();
			for (RanInterfaceParticipant participant : invRanInterface.getParticipants().values()){
				if(participant.getInstanceId() != null && participant.getNodeType() != null)
				{

					RanInterfaceParticipant newParticipant = oldParticipants.get(findRealObject(participant.getInstanceId()));
					if(newParticipant == null)
					{
						// new participant
						newParticipant = participant;
						newParticipant.setId(getIdStatic());
						newParticipant.setInterfaceRef(invRanInterface.getId());
						ranInterfaceParticipantService.save(newParticipant);
					}

					newParticipant.setNextHopIp(participant.getNextHopIp());

					newparticipants.put(findRealObject(newParticipant.getInstanceId()), newParticipant);

				}

			}


			Map<String, Map<String, RanLogicalInterfacePort>> newPortMap = new HashMap<String, Map<String, RanLogicalInterfacePort>>();
			Map<String, Map<String, RanVirtualInterfacePort>> newVirtualPortMap = new HashMap<String, Map<String, RanVirtualInterfacePort>>();
			//physical ports
			for (String key : invRanInterface.getPhysicalPorts().keySet())
			{
				List<InvRanInterfacePort> ports = invRanInterface.getPhysicalPorts().get(key);
				newPortMap.put(key, new HashMap<String, RanLogicalInterfacePort>());
				for (InvRanInterfacePort portVw : ports)
				{
					RanLogicalInterfacePort port = new RanLogicalInterfacePort();
					port.setId(portVw.getId());
					if(key.equals(findRealObject(participantA.getInstanceId()))) {
						port.setParticipant(participantA.getId());
					}else if(participantB!=null && key.equals(findRealObject(participantB.getInstanceId()))) {
						port.setParticipant(participantB.getId());
					}
					port.setPortKey(portVw.getPortKey());
					port.setSubInterfaceIndex(portVw.getSubInterfaceIndex());
					if(port.getParticipant() == null || newparticipants.get(key) == null)
						continue;
					Map<String, RanLogicalInterfacePort> portsList = oldPortMap.get(key);
					RanLogicalInterfacePort newPort;
					if(portsList == null || portsList.get(port.toString()) == null)
					{
						// new port
						newPort = port;
						newPort.setId(getIdStatic());

					}
					else
						newPort = portsList.get(port.toString());
					//newPort.setParticipant(newparticipants.get(key).getId());//A voir
					if(key.equals(findRealObject(participantA.getInstanceId()))) {
						newPort.setParticipant(participantA.getId());
					}else if(participantB!=null && key.equals(findRealObject(participantB.getInstanceId()))) {
						newPort.setParticipant(participantB.getId());
					}
					newPort.setIp(port.getIp());
					newPort.setSubnet(port.getSubnet());
					newPort.setNextHopIp(port.getNextHopIp());
					newPort.setVlan(port.getVlan());
					newPort.setSubInterfaceIndex(port.getSubInterfaceIndex());
					newPort.setAdditionalInfo(port.getAdditionalInfo());
					newPortMap.get(key).put(newPort.toString(), newPort);
					ranLogicalInterfacePortService.save(newPort);
				}
			}
			//virtual ports
			for (String key : invRanInterface.getVirtualPorts().keySet())
			{
				List<InvRanInterfacePort> ports = invRanInterface.getVirtualPorts().get(key);
				newVirtualPortMap.put(key, new HashMap<String, RanVirtualInterfacePort>());
				for (InvRanInterfacePort portVw : ports)
				{
					RanVirtualInterfacePort newPort = new RanVirtualInterfacePort();
					newPort.setId(portVw.getId());
					//String invNodeId=key;
					if(key.equals(findRealObject(participantA.getInstanceId()))) {
						newPort.setParticipant(participantA.getId());
						/*	if(realInstanceIdA!=null)
							invNodeId=realInstanceIdA;*/
					}else if(participantB!=null && key.equals(findRealObject(participantB.getInstanceId()))) {
						newPort.setParticipant(participantB.getId());
						/*if(realInstanceIdB!=null)
							invNodeId=realInstanceIdB;*/
					}
					newPort.setPortKey(portVw.getPortKey());
					newPort.setSubInterfaceIndex(portVw.getSubInterfaceIndex());
					if(newPort.getParticipant() == null || newparticipants.get(key) == null)
						continue;
					Map<String, RanVirtualInterfacePort> portsList = oldVirtualMap.get(key);
					if(portsList == null || portsList.get(newPort.toString()) == null)
					{
						newPort.setId(getIdStatic());

					}
					else
						newPort = portsList.get(newPort.toString());

					LogicalInterface virtualPort = versionService.getLogicalInterfaceByNodeAndName(versionId,findRealObject(key), portVw.getPortKey());
					if(virtualPort != null)
					{
						newPort.setPortKey(virtualPort.getId());
						//newPort.setParticipant(newparticipants.get(key).getId());
						if(key.equals(findRealObject(participantA.getInstanceId()))) {
							newPort.setParticipant(participantA.getId());
						}else if(participantB!=null && key.equals(findRealObject(participantB.getInstanceId()))) {
							newPort.setParticipant(participantB.getId());
						}
						newPort.setIp(portVw.getIp());
						newPort.setSubnet(portVw.getSubnet());
						newPort.setVlan(portVw.getVlan());
						newPort.setNextHopIp(portVw.getGateway());
						Integer index= null;
						newPort.setSubInterfaceIndex(portVw.getSubInterfaceIndex());
						if(portVw.getSubInterfaceIndex() != null)
						{
							List<SubInterface> subInterfaces = subInterfaceService
									.findAnyMatching(QSubInterface.subInterface.nodeInterfaceId.eq(virtualPort.getId()))
									.stream().collect(Collectors.toList());
							for(SubInterface sub : subInterfaces)
							{
								if(portVw.getSubInterfaceIndex().equals(sub.getIndex()))

								{
									index = sub.getIndex();
									break;
								}
							}
						}
						newPort.setSubInterfaceIndex(index);
						newPort.setAdditionalInfo(portVw.getAdditionalInfo());
						//	newVirtualPortMap.get(key).put(newPort.toString(), newPort);
						newVirtualPortMap.get(key).put(virtualPort.getInterfaceName()+(portVw.getSubInterfaceIndex() == null ? "" :"_" +portVw.getSubInterfaceIndex()),newPort);
						ranVirtualInterfacePortService.save(newPort);
					}

				}
			}
			for (String key : oldPortMap.keySet())
			{
				Map<String, RanLogicalInterfacePort> ports = oldPortMap.get(key);
				for (String portkey : ports.keySet())
				{
					if((newPortMap.get(key) == null /*&& newVirtualPortMap.get(key) == null*/) ||
							(!newPortMap.get(key).containsKey(portkey) /*&& !newVirtualPortMap.get(key).containsKey(portkey)*/))
					{
						ranLogicalInterfacePortService.delete(ports.get(portkey));
					}
				}
			}
			/*Map<String, List<RanLogicalInterfacePort>> portsMap = new HashMap<String, List<RanLogicalInterfacePort>>();
			for (String key : newPortMap.keySet())
			{
				portsMap.put(key, new ArrayList<RanLogicalInterfacePort>(newPortMap.get(key).values()));

			}
			//ranInterface.setPhysicalPorts(portsMap);


			Map<String, List<RanVirtualInterfacePort>> virtualPortsMap = new HashMap<String, List<RanVirtualInterfacePort>>();
			for (String key : newVirtualPortMap.keySet())
			{
				virtualPortsMap.put(key, new ArrayList<RanVirtualInterfacePort>(newVirtualPortMap.get(key).values()));

			}*/
			//ranInterface.setVirtualPorts(virtualPortsMap);
			//Delete Old Virtual Ports
			for (String key : oldVirtualMap.keySet())
			{
				Map<String, RanVirtualInterfacePort> ports = oldVirtualMap.get(key);
				for (String portkey : ports.keySet()) {
					if ((/*newPortMap.get(key) == null &&*/ newVirtualPortMap.get(key) == null)
							|| (/*!newPortMap.get(key).containsKey(portkey)
									&&*/ !newVirtualPortMap.get(key).containsKey(portkey)))
						ranVirtualInterfacePortService.delete(ports.get(portkey));
				}
			}

			// point code part
			Map<String, Map<String, PointCode>> newPointCodeMap = new HashMap<String, Map<String, PointCode>>();
			for (String key : invRanInterface.getPointCodes().keySet())
			{
				List<PointCode> pointCodes = invRanInterface.getPointCodes().get(key);
				newPointCodeMap.put(key, new HashMap<String, PointCode>());
				for (PointCode pointCode : pointCodes)
				{
					if(pointCode.getParticipant() == null || newparticipants.get(key) == null)
						continue;
					Map<Integer, PointCode> pointCodesList = oldPointCode.get(pointCode.getDecValue());
					PointCode newPointCode;
					if(pointCodesList == null || pointCodesList.get(pointCode.getDecValue()) == null)
					{
						// new port
						newPointCode = new PointCode();
						newPointCode.setDecValue(pointCode.getDecValue());

						newPointCode.setId(getIdStatic());

					}
					else
						newPointCode = pointCodesList.get(pointCode.getDecValue());
					newPointCode.setParticipant(newparticipants.get(key).getId());
					newPointCodeMap.get(key).put(newPointCode.getId(), newPointCode);
					pointCodeService.save(newPointCode);
				}
			}
			for (String key : oldPointCode.keySet())
			{
				Map<Integer, PointCode> pointCodes = oldPointCode.get(key);
				for (Integer pointCodeVal : pointCodes.keySet())
				{
					if(newPointCodeMap.get(key) == null || !newPointCodeMap.get(key).containsKey(pointCodeVal))
					{
						pointCodeService.delete(pointCodes.get(pointCodeVal));
					}
				}
			}
			/*	Map<String, List<PointCode>> pointCodeMap = new HashMap<String, List<PointCode>>();
			for (String key : newPointCodeMap.keySet())
			{
				pointCodeMap.put(key, new ArrayList<PointCode>(newPointCodeMap.get(key).values()));

			}
			//	ranInterface.setPointCodeMap(pointCodeMap);*/

			netStatusService.setStatus(ranInterface, invRanInterface.getInvNetStatus(), invRanInterface.getProvisionedDate());
			//RanLogicalInterface oldInterface = ranLogicalInterfaceService.loadById(invRanInterface.getId());
			//	BeanServices.getDefaultService().fillFromMap(oldInterface,BeanServices.getDefaultService().toMap(ranInterface));

			for (RanInterfaceParticipant participant : oldParticipants.values())
			{
				if(!newparticipants.containsKey(findRealObject(participant.getInstanceId())))
				{
					ranInterfaceParticipantService.delete(participant);

				}
			}

			ranInterface.setVersionId(versionId);
			ranInterface.setName(invRanInterface.getName());
			ranInterface.setType(invRanInterface.getType());
			ranInterface.setTechnology(invRanInterface.getTechnology());
			ranInterface.setRxbw(invRanInterface.getRxbw());
			ranInterface.setTxbw(invRanInterface.getTxbw());
			ranLogicalInterfaceService.save(ranInterface);
		}


		System.out.println("finished!");


	}
	public void testRanLogicalInterface(String id,String name, String type, String technology, String sourceId, String destId, String versionId, boolean isAutoImport) throws UcmdbException {
		boolean added = true;
		String message = "";
		if(name == null || name.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("exception.node.fillName");
			added = false;
		}

		InterfacesTypes interfaceType = null;
		if(type == null || type.isEmpty())
		{
			message += getMissingTypeMessage(name, type, NeTypes.RanLogicalInterface);
			added = false;
		}
		else
		{
			try
			{
				interfaceType = InterfacesTypes.valueOfType(type);
			}
			catch(IllegalArgumentException e)
			{
				message += getMissingTypeMessage(name, type, NeTypes.RanLogicalInterface);
				added = false;
			}
		}
		RanInterfaceTransmissionTechnology ranTechnology = null;
		if(technology == null || technology.isEmpty())
		{
			if(interfaceType != InterfacesTypes.X2 && interfaceType != InterfacesTypes.S1MME && interfaceType != InterfacesTypes.S1U)
			{
				message += UcmdbI18nManager.getTextParam("exception.no.technology.defined.interface", name);
				added = false;
			}
		}
		else
		{
			try
			{
				ranTechnology = RanInterfaceTransmissionTechnology.valueOf(technology);
			}
			catch(IllegalArgumentException e)
			{
				message += UcmdbI18nManager.getTextParam("exception.ran.interface.undefined.technology", technology, name);
				added = false;
			}
		}
		if(interfaceType != null)
		{

			InvNetworkElement src = null, dest = null;

			src = invNetworkElementService.loadById(sourceId);

			if(destId != null && !destId.isEmpty())
			{
				dest = invNetworkElementService.loadById(destId);
			}
			if(src == null)
			{
				message = UcmdbI18nManager.getTextParam("exception.ran.interface.undefined.source", name);
				added = false;
			}
			else if((destId != null && !destId.isEmpty()) && dest == null)
			{
				message = UcmdbI18nManager.getTextParam("exception.ran.interface.undefined.source", name);
				added = false;
			}
			else if(!isAutoImport)
			{
				if(ranLogicalInterfaceExist(id,versionId, name, interfaceType, ranTechnology, sourceId, destId))
				{
					message = UcmdbI18nManager.getTextParam("exception.ran.interface.same.name", name);
					added = false;
				}
			}

		}

		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("exception.ran.interface.name.less.characters");
			added = false;
		}

		if(!added)
		{
			UcmdbException e = new UcmdbException(message);
			throw e;
		}

	}
	public boolean ranLogicalInterfaceExist(String id,String versionId, String name, InterfacesTypes interfaceType,
			RanInterfaceTransmissionTechnology ranTechnology, String sourceId, String destId) {

		BooleanExpression bE;
		if(destId==null) {
			bE = (QInvRanInterface.invRanInterface.node1Id.eq(sourceId)
					.and(QInvRanInterface.invRanInterface.node2Id.isNull()))
					.or(QInvRanInterface.invRanInterface.node1Id.isNull()
							.and(QInvRanInterface.invRanInterface.node2Id.eq(sourceId)));
		}else
			if(sourceId==null) {
				bE = (QInvRanInterface.invRanInterface.node1Id.isNull()
						.and(QInvRanInterface.invRanInterface.node2Id.eq(destId)))
						.or(QInvRanInterface.invRanInterface.node1Id.eq(destId)
								.and(QInvRanInterface.invRanInterface.node2Id.isNull()));
			}else {
				bE = (QInvRanInterface.invRanInterface.node1Id.eq(sourceId)
						.and(QInvRanInterface.invRanInterface.node2Id.eq(destId)))
						.or(QInvRanInterface.invRanInterface.node1Id.eq(destId)
								.and(QInvRanInterface.invRanInterface.node2Id.eq(sourceId)));
			}
		boolean res = countAnyMatching(
				QInvRanInterface.invRanInterface.versionId.eq(versionId)
				.and(QInvRanInterface.invRanInterface.name.eq(name))
				.and(QInvRanInterface.invRanInterface.type.eq(interfaceType))
				.and(QInvRanInterface.invRanInterface.technology.eq(ranTechnology))
				.and(
						bE
						)
				)>0;
				if(id!=null) {
					res = countAnyMatching(
							QInvRanInterface.invRanInterface.versionId.eq(versionId)
							.and(QInvRanInterface.invRanInterface.name.eq(name))
							.and(QInvRanInterface.invRanInterface.id.ne(id))
							.and(QInvRanInterface.invRanInterface.type.eq(interfaceType))
							.and(QInvRanInterface.invRanInterface.technology.eq(ranTechnology))
							.and(
									bE
									)
							)>0;

				}


				return res;
	}
	public static String getMissingTypeMessage(String ne, String type, com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes neType) {
		if(type == null)
			type = "";
		if(ne == null)
			ne = "";
		return "Missing type : [ " + type + " ] for NE [ " + ne + " ] of type [ " + neType + " ].";
	}
	public String findRealObject(String elementId){
		InvNetworkElement node = invNetworkElementService.loadById(elementId);
		String roleContainer=elementId;
		switch(node.getNodeType()) {
		case Role2GController:
			InvBsc bsc = invBscService.loadById(elementId);
			if (bsc != null && bsc.getRoleContainer()!=null) {
				roleContainer= bsc.getRoleContainer();

			}
			break;
		case Role3GController:
			InvRnc rnc = invRncService.loadById(elementId);
			if (rnc != null && rnc.getRoleContainer()!=null) {
				roleContainer= rnc.getRoleContainer();

			}
			break;
		case Role2G:
			InvBts bts = invBtsService.loadById(elementId);
			if (bts != null && bts.getRoleContainer()!=null) {
				roleContainer= bts.getRoleContainer();

			}
			break;
		case Role3G:
			InvNodeB nodeb = invNodeBService.loadById(elementId);
			if (nodeb != null && nodeb.getRoleContainer()!=null) {
				roleContainer= nodeb.getRoleContainer();

			}
			break;
		case Role4G:
			InvENodeB enodeb = invENodeBService.loadById(elementId);
			if (enodeb != null && enodeb.getRoleContainer()!=null) {
				roleContainer= enodeb.getRoleContainer();


			}
			break;
		default:
			break;

		}

		return roleContainer;
	}
}
