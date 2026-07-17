package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel;
import com.nettom.ace.ucmdb.domain.model.UserTypes.RoutingProtocolType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.IsisInterfaceConfiguration;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IsisCommand;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IsisNextHop;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IsisPreference;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IsisRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.QIsisRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvNetworkElement;
import com.nettom.ace.ucmdb.domain.repository.version.IsisRoutingProtocolRepository;
import com.nettom.ace.ucmdb.utils.IpUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class IsisRoutingProtocolService
		extends UcmdbGenericEntityService<IsisRoutingProtocol, String, IsisRoutingProtocolRepository> {

	public List<IsisRoutingProtocol> findByRouterIdAndVersionId(String routerId, String versionId) {
		return getRepository().findByRouterIdAndVersionId(routerId, versionId);
	}
	
	public List<IsisRoutingProtocol> findByNodeIdAndVersionId(String nodeId, String versionId) {
		return getRepository().findByNodeIdAndVersionId(nodeId, versionId);
	}

	// TODO
	@Transactional
	public void deleteIsIsRoutingProtocol(IsisRoutingProtocol protocol, String versionId) {
		// those commented should be implemented
//		cfgService.saveCfg(telecomNodeBean, getPhyInfoService().getTelPhyInfo(telecomNodeBean), versionId);
		deleteById(protocol.getId());
//		List<RoutingProtocolType> protocolsForReRouting = new ArrayList<RoutingProtocolType>();
//		protocolsForReRouting.add(RoutingProtocolType.ISISPROTOCOL);
//		routingTableManager.updateRoutingTables(protocolsForReRouting, null, false, versionId);
	}

	// TODO
	public IsisRoutingProtocol saveIsis(IsisRoutingProtocol protocol) {
		if(protocol.getId() != null) {
			IsisRoutingProtocol existing = loadById(protocol.getId());
			protocol.setId(existing.getId());
		}else {
			protocol.setId(getIdStatic());
		}
		return save(protocol);
	}

	public String validateIsisProtocol(IsisRoutingProtocol protocol) {
		String result = "";
		if (protocol.getProcessId() == null) {
			result += "Process Id must be filled";
		}
		
		if(checkIfProcessIdExists(protocol.getNodeId(), protocol.getVersionId(), protocol.getProcessId()))
			result += "Process Id Already Exists";
		return result;
	}

	private String extractSubDomain(String nsap) {
		if (nsap == null || nsap.isEmpty()) {
			return null;
		}
		String[] parts = nsap.split("\\.");
		if (parts.length < 4)
			return null;

		StringBuilder sb = new StringBuilder(parts[0]).append(".").append(parts[1]);
		if (parts.length == 6) {
			sb.append(".").append(parts[3]);
		}
		return sb.toString();
	}
	
	public String generateNSAP(String routerId, String areaId, String selId) throws Exception {
		return IpUtils.generateNsap(routerId, areaId, selId);
	}
	
	public List<Integer> getProcessIdsByNodeIdAndVersionId(String nodeId, String versionId){
		QIsisRoutingProtocol protocol = QIsisRoutingProtocol.isisRoutingProtocol;
		return getJPAQueryFactory().select(protocol.processId).from(protocol).where(protocol.versionId.eq(versionId)
				.and(protocol.nodeId.eq(nodeId))).fetch();
	}
	
	public Boolean checkIfProcessIdExists(String nodeId, String versionId, Integer processId) {
		QIsisRoutingProtocol protocol = QIsisRoutingProtocol.isisRoutingProtocol;
		return getRepository().exists(protocol.versionId.eq(versionId)
				.and(protocol.nodeId.eq(nodeId))
				.and(protocol.processId.eq(processId)));
	}
	
	@Transactional
	public void saveIsis(String nodeId, List<IsisRoutingProtocol> protocols, Set<Integer> processToDelete, boolean processRoutingTable, boolean validatePssibleLvl, String versionId) throws UcmdbException{
		try {
			getLogger().debug("Calling Service 'SaveIsis'");
			Category cat = null;
			StringBuilder resultMessage = new StringBuilder();
			
			
			// TelecomNodeBean<?> telecomNodeBean = versionService.getTelecomNode(versionId,nodeId);
			/*if(telecomNodeBean == null)
			{
				NptException e = new NptException(I18nManager.getText("exception.node.notFound"));
				e.setCat(Category.MISSING_NODE);
				throw e;
			}*/
			InvNetworkElement invNetworkElement = null;
			if(nodeId != null) invNetworkElement = UcmdbServiceProvider.getInstance()
					.getInvNetworkElementService()
					.findAnyMatching(QInvNetworkElement.invNetworkElement.id.eq(nodeId)
					.and(QInvNetworkElement.invNetworkElement.versionId.eq(versionId)))
					.stream().findFirst().orElse(null);
			List<IsisRoutingProtocol> forSave = new ArrayList<IsisRoutingProtocol>();
			Set<Integer> processIds = new HashSet<Integer>();
			Map<Integer, Integer> mappingOldToNewProcess = new HashMap<Integer, Integer>();//To edit the related interface if the process is changed
			for(IsisRoutingProtocol protocol : protocols)
			{
				
				if(protocol != null && protocol.getId() != null && !protocol.getId().isEmpty())
				{
					IsisRoutingProtocol oldProtocol = UcmdbServiceProvider.getInstance().getIsisRoutingProtocolService()
							.findAnyMatching(QIsisRoutingProtocol.isisRoutingProtocol.id.eq(protocol.getId())
									.and(QIsisRoutingProtocol.isisRoutingProtocol.versionId.eq(versionId)))
							.stream().findFirst().orElse(null);
					if(oldProtocol != null && !oldProtocol.getProcessId().equals(protocol.getProcessId()))
					{
						mappingOldToNewProcess.put(oldProtocol.getProcessId(), protocol.getProcessId());
					}
				}
				
				if(protocol.getProcessId() == null)
				{
					resultMessage.append("Process Id must be filled");
					continue;
				}
				if(processIds.contains(protocol.getProcessId()))
				{
					resultMessage.append("Process Id already exist");
					continue;
				}
				
				processIds.add(protocol.getProcessId());
				forSave.add(protocol);
			}
			
			Collection<IsisRoutingProtocol> oldProtocols = versionService.getIsisProtocolByNodeId(versionId,nodeId);
			for (IsisRoutingProtocol routingProtocol : oldProtocols)
			{
				String routingId = routingProtocol.getId();
				IsisRoutingProtocol protocol = UcmdbServiceProvider.getInstance().getIsisRoutingProtocolService()
						.findAnyMatching(QIsisRoutingProtocol.isisRoutingProtocol.versionId.eq(versionId)
								.and(QIsisRoutingProtocol.isisRoutingProtocol.id.eq(routingId)))
						.stream().findFirst().orElse(null);
				if(protocol != null)
				{
					/*getAddPersister().removeIsisInstance(routingId);
					getDeletePersister().addIsisProtocol(protocol);
					NepRegistry.getVersion().getIsisRoutingProtocolRepository().remove(versionId, protocol);*/
				}
				
			}
			
			Map<Integer, PossibleIsisLevel> processLevel = new HashMap<Integer, UserTypes.PossibleIsisLevel>();
			for (IsisRoutingProtocol routingProtocol : forSave)
			{
			    processLevel.put(routingProtocol.getProcessId(), routingProtocol.getPossibleLevel());

			    routingProtocol.setSubDomain(null);
			    if(routingProtocol.getNsap() != null && !routingProtocol.getNsap().isEmpty())
			    {
			        String subDomain = "";
			        String[] s = routingProtocol.getNsap().split("\\.");
			        if(s.length >= 4)
			        {
			            subDomain += s[0] + "." + s[1];
			            if(s.length == 6)
			            {
			                subDomain += "." + s[3];
			            }
			        }
			        routingProtocol.setSubDomain(subDomain);
			    }

			   
			    if (routingProtocol.getId() == null || routingProtocol.getId().isEmpty()) {

			        routingProtocol.setId(getIdStatic());
			        routingProtocol.setInsertdate(LocalDateTime.now());

			    } else {

			        IsisRoutingProtocol old = UcmdbServiceProvider.getInstance()
			            .getIsisRoutingProtocolService()
			            .findAnyMatching(QIsisRoutingProtocol.isisRoutingProtocol.id.eq(routingProtocol.getId())
			                .and(QIsisRoutingProtocol.isisRoutingProtocol.versionId.eq(versionId)))
			            .stream().findFirst().orElse(null);

			        if (old != null) {
			            old.setProcessId(routingProtocol.getProcessId());
			            old.setPossibleLevel(routingProtocol.getPossibleLevel());
			            old.setSubDomain(routingProtocol.getSubDomain());
			            old.setNsap(routingProtocol.getNsap());
			            old.setNextHops(routingProtocol.getNextHops());
			            old.setCommands(routingProtocol.getCommands());
			            old.setIsisPreferences(routingProtocol.getIsisPreferences());

			            routingProtocol = old; 
			        }
			    }
			   

			    routingProtocol.setVersionId(versionId);
			    routingProtocol.setNodeType(invNetworkElement.getNodeType());

			    // assign IDs to sub-entities only when new
			    if(routingProtocol.getNextHops() != null)
			    {
			        for (IsisNextHop nextHop : routingProtocol.getNextHops())
			        {
			            if (nextHop.getId() == null)
			                nextHop.setId(getIdStatic());

			            nextHop.setIsisId(routingProtocol.getId());
			        }
			    }

			    if(routingProtocol.getCommands() != null) {
			        for (IsisCommand command : routingProtocol.getCommands())
			        {
			            if (command.getId() == null)
			                command.setId(getIdStatic());

			            command.setIsisId(routingProtocol.getId());
			        }
			    }

			    if(routingProtocol.getIsisPreferences() != null) {
			        for (IsisPreference pref : routingProtocol.getIsisPreferences())
			        {
			            if (pref.getId() == null)
			                pref.setId(getIdStatic());

			            pref.setIsisId(routingProtocol.getId());
			        }
			    }

			    // save final protocol
			    IsisRoutingProtocol saved = save(routingProtocol);
			   
				PossibleIsisLevel possibleIsisLevel = routingProtocol.getPossibleLevel();
				if(validatePssibleLvl && possibleIsisLevel == PossibleIsisLevel.L1)
				{
					if(validatePossibleLevel(routingProtocol.getNodeId(), routingProtocol, versionId))
					{
						resultMessage.append(UcmdbI18nManager.getText("exception.L1Router.couldnotHave.neighbors"));
						cat = Category.MISSING_NEIGHBORS;
					}
					// throw new NptException(I18nManager.getText("exception.L1Router.couldnotHave.neighbors"));
				}
				else if(validatePssibleLvl && possibleIsisLevel == PossibleIsisLevel.L1L2)
				{
					if(!validatePossibleLevel(routingProtocol.getNodeId(), routingProtocol, versionId))
					{
						resultMessage.append(UcmdbI18nManager.getText("exception.L1L2Router.mustHave.1PossibleNeighbor"));
						cat = Category.MISSING_NEIGHBORS;
					}// throw new NptException(I18nManager.getText("exception.L1L2Router.mustHave.1PossibleNeighbor"));
				}
				
			}
			
			Set<Integer> processs = new HashSet<Integer>();
			processs.addAll(mappingOldToNewProcess.keySet());
			processs.addAll(processLevel.keySet());
			Map<Integer, Map<IsisInterfaceConfiguration, NepObject>> oList = versionService.getIsisInterfaceByProcess(versionId,nodeId, processs);
			
			for(Integer process : oList.keySet())
			{

				Map<IsisInterfaceConfiguration, NepObject> oMap = oList.get(process);
				if(mappingOldToNewProcess.keySet().contains(process))
				{
					int newProcess = mappingOldToNewProcess.get(process);
					for(IsisInterfaceConfiguration oIsisInterfaceConfiguration : oMap.keySet())
					{
						oIsisInterfaceConfiguration.setProcessId(newProcess);
						//VersionUpdateManager.getInstance().addIsisInterfaceConfiguration(versionId, oIsisInterfaceConfiguration);
						//getAddPersister().addIpInterfaceProtocol(oIsisInterfaceConfiguration);
						UcmdbServiceProvider.getInstance().getIsisInterfaceConfigurationService().save(oIsisInterfaceConfiguration);
						
					}
				}else
				{
					PossibleIsisLevel oLevel = processLevel.get(process);
					for(IsisInterfaceConfiguration oIsisInterfaceConfiguration : oMap.keySet())
					{
						//Monitor mon12 = MonitorFactory.start("gsaveIsis.for4.for2");
						if(oLevel != null && oLevel == PossibleIsisLevel.L1L2)
						{
							//mon12.stop();
							continue;
						}
						oIsisInterfaceConfiguration.setIsisLevel(oLevel);
						//VersionUpdateManager.getInstance().addIsisInterfaceConfiguration(versionId, oIsisInterfaceConfiguration);
						//getAddPersister().addIpInterfaceProtocol(oIsisInterfaceConfiguration);
						//mon12.stop();
						UcmdbServiceProvider.getInstance().getIsisInterfaceConfigurationService().save(oIsisInterfaceConfiguration);
					}
				}
				//mon10.stop();
			}
			
			if(processToDelete != null)
			{
				oList = versionService.getIsisInterfaceByProcess(versionId,nodeId, processToDelete);
				for(Integer process : oList.keySet())
				{
					//Monitor mon13 = MonitorFactory.start("gsaveIsis.for5");

					Map<IsisInterfaceConfiguration, NepObject> oMap = oList.get(process);
					for(IsisInterfaceConfiguration oIsisInterfaceConfiguration : oMap.keySet())
					{
						//Monitor mon14 = MonitorFactory.start("gsaveIsis.for6");
						UcmdbServiceProvider
						.getInstance()
						.getIpAddressingService().deleteIsisInterfaceConfiguration(oIsisInterfaceConfiguration.getNepInterfaceId(), versionId);
		
						//mon14.stop();
					}
					//mon13.stop();
				}
			}
			// imekkawi: Constraint removed as per Rabih K request NEPX-3678
			/*
			 * if(possibleIsisLevel == PossibleIsisLevel.L2) { for (IsisRoutingProtocol obj : version.getIsisProtocolMap().values()) { if(isis != null) if(!obj.getId().equals(isis.getId())) {
			 * if(obj.getSubDomain()!= null && obj.getSubDomain().equals(subDomain)) { resultMessage.append(I18nManager.getTextParam("exception.L2Router.mustbe.dedicatedSubDomain.notShared",
			 * getRouterNameByIgpId(obj.getNodeId(), versionId))); cat = Category.MUST_BE_DEDICATED; break; } // throw new
			 * NptException(I18nManager.getTextParam("exception.L2Router.mustbe.dedicatedSubDomain.notShared", getRouterNameByIgpId(obj.getNodeId(), versionId))); } } } else
			 */
			
			if(processRoutingTable)
			{
				//Monitor mon15 = MonitorFactory.start("gsaveIsis.processRoutingTable");
				processRoutingTable(RoutingProtocolType.ISISPROTOCOL,versionId);
				//mon15.stop();
			}
			/*
			StringBuffer possibleLevelMessage = new StringBuffer();
			for (NodeInterfaceBean nodeInterfaceBean : getPhyInfoService().getNodeInterfacesList(node))
			{
				if(nodeInterfaceBean.hasConnection())
				{
					TransmissionLinkBean trLinkBean = NepServices.getVersionService().getTrLink(versionId,nodeInterfaceBean.getFirstLinkId());
					if(trLinkBean != null)
					{
						if(trLinkBean.getNodeInterface1() != null && trLinkBean.getNodeInterface2() != null && trLinkBean.getNodeInterface1().getNode() != null
						        && trLinkBean.getNodeInterface2().getNode() != null)
						{
							if(trLinkBean.getNodeInterface1().getNode() instanceof RouterBean && trLinkBean.getNodeInterface2().getNode() instanceof RouterBean)
							{
								if(trLinkBean.getNodeInterface1().getPossibleLevel() != null && trLinkBean.getNodeInterface2().getPossibleLevel() != null
								        && !trLinkBean.getNodeInterface1().getPossibleLevel().equals(trLinkBean.getNodeInterface2().getPossibleLevel()))
								{
									possibleLevelMessage.append(I18nManager.getTextParam("exception.trlink.differentL1L2", trLinkBean.getObjectId()));
									cat = Category.NOT_COMPATIBLE;
								}
							}
						}
					}
				}
			}
			
			if(possibleLevelMessage.length() > 0)
			{
				resultMessage.append("\n" + possibleLevelMessage.toString());
			}*/
			if(resultMessage.toString().length() > 0)
			{
				//UcmdbWarning e = new UcmdbWarning(resultMessage.toString(), null);
				//e.setCat(cat);
				throw new UcmdbException(resultMessage.toString());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	

	private void processRoutingTable(RoutingProtocolType protocolType,String versionId) throws UcmdbException{
		getLogger().info("Start processing routing table");
		List<RoutingProtocolType> protocolsForReRouting = new ArrayList<RoutingProtocolType>();
		protocolsForReRouting.add(protocolType);
		//routingTableManager.updateRoutingTables(protocolsForReRouting, null, false, versionId);
		getLogger().info("End processing routing table");
	}
	
	//To Be implemente
	private boolean validatePossibleLevel(String sourceId, IsisRoutingProtocol isis, String versionId) {
		
		boolean isNeighbor = true;
		/*List<Router> routers = UcmdbServiceProvider.getInstance().getRouterService()
				.findAnyMatching(QRouter.router.versionId.eq(versionId));
		List<Route> routes;
		
		routes = routingTableManager.findIsisRoutes(null, null, sourceId, routers, isis, versionId);
		if(routes.size() == 0)
			isNeighbor = false;
		else
			for (Route route : routes)
			{
				isNeighbor = true;
				for (int i = 1; i < route.getHops().size() - 1; i++)
				{
					Node<Followed> obj = route.getHops().get(i).getFromNode();
					if(obj instanceof Router)
					{
						isNeighbor = false;
					}
				}
			}*/
		//mon.stop();
		return isNeighbor;
	}

	
	public void deleteIsIsRoutingProtocol(IsisRoutingProtocol isisRoutingProtocol) throws UcmdbException {
		if(isisRoutingProtocol != null) {
			delete(isisRoutingProtocol);
		}
		else
		{
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.object.notFound"));
		}
	}
	
}
