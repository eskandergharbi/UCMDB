package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPData;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.CiscoClassMap;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.CiscoPolicyMap;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.CommandInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.HuaweiBehavior;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.HuaweiClassifier;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.HuaweiPolicy;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.NEConfigurationItem;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.ParameterInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QCommandInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QNEConfigurationItem;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QParameter;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QParameterInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QQosConfigurationItem;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationItem;
import com.nettom.ace.ucmdb.domain.model.utils.ipmpls.IPSubnetUtils;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.repository.QosConfigurationItemRepository;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.Tuple;
import com.querydsl.core.types.Predicate;

@Service
public class QosConfigurationItemService extends UcmdbGenericEntityService<QosConfigurationItem, String, QosConfigurationItemRepository> {
	public final String POOL_NAME = "Pool Name";
    public final String START_IP = "Start_IP";
    public final String END_IP = "End_IP";
    public final String MASK = "Mask";
    public final String IP_ADDRESS = "IP address";
    public final String CATEGORY_IP_POOL = "IP_Pool";
    public final String COMMAND_GATEWAY = "GATEWAY";
    public final String COMMAND_SECTION = "SECTION";
	
	public List<NEConfigurationItem> findByNeIdAndVersionIdNative(String nodeId, String versionId) {
		 
	       List<QosConfigurationItem> allItems = getRepository().findByNeIdAndVersionIdNative(nodeId, versionId);

	        return allItems.stream()
	                .filter(item -> item instanceof NEConfigurationItem)   
	                .map(item -> (NEConfigurationItem) item)               
	                .collect(Collectors.toList());}
	public List<NEConfigurationItem> findByNeIdAndVersionId(String nodeId, String versionId) {
		return getRepository().findByNeIdAndVersionId(nodeId,versionId);
	}
	public NEConfigurationItem findByName(String nodeName) {
		return getRepository().findByName(nodeName);
	}
	
	public void _validateBasicAttributes(QosConfigurationItem configurationItem)throws UcmdbException {
		if(configurationItem==null)
			throw new UcmdbException("Illegal argument null");
		
		if(configurationItem.getName() == null && !(configurationItem instanceof NEConfigurationItem))
			throw new UcmdbException("Illegal argument , name must be filled");
		
		if(configurationItem.getVersionId()==null)
			throw new UcmdbException("Illegal argument , versionId must be filled");
		
		if(configurationItem.getNeId() ==null || configurationItem.getNepType()==null)
			throw new UcmdbException("Illegal argument , node ID and node Type must be filled");
		
		if(configurationItem.getId()==null){
			configurationItem.setId(getIdStatic());
			configurationItem.setInsertDate(new Date());
			configurationItem.setInsertedBy(AuthenticationUtils.getUserName());
		}
		else {
			configurationItem.setUpdateDate(new Date());
			configurationItem.setUpdatedBy(AuthenticationUtils.getUserName());
		}
		
	}

	@Transactional
	public void _saveQosConfigurationItem(QosConfigurationItem configurationItem, InvNetworkElement element,Class<NEConfigurationItem> clazz) throws UcmdbException{
		QosConfigurationItem existingConfigurationItem = null;
		
		
			Predicate prd=(configurationItem.getName()==null)?
					QQosConfigurationItem.qosConfigurationItem.name.isNull()
					.and(QQosConfigurationItem.qosConfigurationItem.versionId.eq(configurationItem.getVersionId()))
					.and(QQosConfigurationItem.qosConfigurationItem.neId.eq(configurationItem.getNeId()))
					:QQosConfigurationItem.qosConfigurationItem.name.eq(configurationItem.getName())
					.and(QQosConfigurationItem.qosConfigurationItem.versionId.eq(configurationItem.getVersionId()))
					.and(QQosConfigurationItem.qosConfigurationItem.neId.eq(configurationItem.getNeId()));
			existingConfigurationItem = findAnyMatching(prd).stream()
	                .filter(item -> item instanceof NEConfigurationItem)   
	                .map(item -> (NEConfigurationItem) item)               
	                .collect(Collectors.toList()).stream().findFirst().orElse(null);
		
			
		
		if(!(configurationItem instanceof NEConfigurationItem) && existingConfigurationItem!=null && !existingConfigurationItem.getId().equals(configurationItem.getId()))
			throw new UcmdbException("An existing configuration item with the same Name already exsit");
		
		if(existingConfigurationItem!=null){
			delete(existingConfigurationItem);
		}
		
		_deleteOrphanedCommandInstances(configurationItem, existingConfigurationItem);
		
		save(configurationItem);
		List<CommandInstance> commandInstances = UcmdbServiceProvider
				.getInstance().getCommandInstanceService()
				.findAnyMatching(QCommandInstance.commandInstance.qosConfigurationItem.eq(configurationItem.getId()));
		if(commandInstances != null)
		{
			for(CommandInstance commandInstance : commandInstances)
			{
				List<ParameterInstance> parameterInstances = UcmdbServiceProvider
						.getInstance()
						.getParameterInstanceService()
						.findAnyMatching(QParameterInstance.parameterInstance.commandInstance.eq(commandInstance.getId()));
			    UcmdbServiceProvider.getInstance().getCommandInstanceService().save(commandInstance);
				if(parameterInstances != null)
					for(ParameterInstance parameterInstance : parameterInstances)
						{
						 UcmdbServiceProvider
							.getInstance().getParameterInstanceService().save(parameterInstance);
						}
			}
		}
			
	}
	
	public NEConfigurationItem getNEConfigurationItem(InvNetworkElement element, CommandInstance commandInstance) {
		
		NEConfigurationItem item = new NEConfigurationItem();
		
		item.setNeId(element.getId());
		item.setNepType(element.getTypeName());
		item.setVersionId(element.getVersionId());
		UcmdbServiceProvider.getInstance().getCommandInstanceService().save(commandInstance);
		
		
		return item;
	}
	private void _deleteOrphanedCommandInstances(QosConfigurationItem configurationItem,QosConfigurationItem oldConfigurationItem){
		
		List<CommandInstance> commandInstances = UcmdbServiceProvider
				.getInstance()
				.getCommandInstanceService().findAnyMatching(QQosConfigurationItem.qosConfigurationItem.id.eq(configurationItem.getId()));
		List<CommandInstance> oldCommandInstances = null;
		if(oldConfigurationItem != null) {
			oldCommandInstances = UcmdbServiceProvider
			.getInstance()
			.getCommandInstanceService().findAnyMatching(QQosConfigurationItem.qosConfigurationItem.id.eq(oldConfigurationItem.getId()));
		}
		if(configurationItem!=null && oldConfigurationItem!=null && commandInstances !=null && oldCommandInstances!=null){
			Set<String>  allCommandInstances = new HashSet<String>();
			for (CommandInstance commandInstance : commandInstances) {
				allCommandInstances.add(commandInstance.getId());
			}

			for (CommandInstance commandInstance : oldCommandInstances) {
				if(!allCommandInstances.contains(commandInstance.getId()))
						UcmdbServiceProvider
						.getInstance()
						.getCommandInstanceService().save(commandInstance);
			}
		}
	}
	
	public List<QosConfigurationItem> getNEConfigurationItems(String versionId, Set<String> nodeIds) {
		QNEConfigurationItem qNEConfigurationItem = QNEConfigurationItem.nEConfigurationItem;
		return findAnyMatching(
	            qNEConfigurationItem._super.versionId.eq(versionId)
	                .and(qNEConfigurationItem._super.neId.in(nodeIds).
	                		and(qNEConfigurationItem.instanceOf(NEConfigurationItem.class))));
	}	

	public List<IPData> getIPPoolData(List<Tuple> dataTuples) throws UcmdbException {
		List<IPData> ipDataList = new ArrayList<IPData>();
		QNEConfigurationItem neConfigurationItem = QNEConfigurationItem.nEConfigurationItem;
		QCommandInstance commandInstance = QCommandInstance.commandInstance;
		QParameterInstance parameterInstance = QParameterInstance.parameterInstance;
		QParameter parameter = QParameter.parameter;
		// structure {configId
		// -> {paramInstance value of a parameter with display name "Pool Name"
		// -> list of {display name of parameter in the sectionFields set
		// -> parameter value of that parameter instance}}}
		Map<String, Map<String, List<Map<String, String>>>> sectionByIpPoolName = new HashMap<>();
		// structure {configId
		// -> {paramInstance value of a parameter with display name "Pool Name"
		// -> {display name of parameter in gatewayFields set
		// -> parameter value of that parameter instance}}}
		Map<String, Map<String, Map<String, String>>> gatewayByIpPoolName = new HashMap<>();
	
		// Temporary structure to accumulate values until pool name is found
		Map<String, Map<String, String>> gatewayTemp = new HashMap<>();
		Map<String, List<Map<String, String>>> sectionTemp = new HashMap<>();
		
		Set<String> gatewayFields = new HashSet<>(Arrays.asList(POOL_NAME, MASK, IP_ADDRESS));
		Set<String> sectionFields = new HashSet<>(Arrays.asList(POOL_NAME, START_IP, END_IP));
		
		for (Tuple tuple : dataTuples) {
			String configId = tuple.get(neConfigurationItem.id);
			String command_Id = tuple.get(commandInstance.command).toLowerCase();
			String displayName = tuple.get(parameter.displayName);
			String paramValue = tuple.get(parameterInstance.parameterValue);
	
			if ("gateway".equals(command_Id) && gatewayFields.contains(displayName)) {
				// Store temporarily in case Pool Name comes later
				gatewayTemp.computeIfAbsent(configId, k -> new LinkedHashMap<>()).put(displayName, paramValue);
	
				if ("Pool Name".equals(displayName)) {
					String poolName = paramValue;
	
					// Move from temp to final structure
					Map<String, String> paramMap = new LinkedHashMap<>(gatewayTemp.get(configId));
					gatewayByIpPoolName.computeIfAbsent(configId, k -> new HashMap<>()).put(poolName, paramMap);
	
					// remove from temp memo
					gatewayTemp.remove(configId);
				}
			} else if ("section".equals(command_Id) && sectionFields.contains(displayName)) {
	
				if ("Pool Name".equals(displayName)) {
					String poolName = paramValue;
	
					List<Map<String, String>> paramList = sectionTemp.getOrDefault(configId, new ArrayList<>());
	
					sectionByIpPoolName.computeIfAbsent(configId, k -> new HashMap<>()).put(poolName, paramList);
	
					// remove it from temp memo
					sectionTemp.remove(configId);
				} else {
					// accumulate until we find the matching Pool Name
					Map<String, String> paramMap = new HashMap<>();
					paramMap.put(displayName, paramValue);
	
					sectionTemp.computeIfAbsent(configId, k -> new ArrayList<>()).add(paramMap);
				}
			}
		}
	
		for (Map.Entry<String, Map<String, List<Map<String, String>>>> configEntry : sectionByIpPoolName
				.entrySet()) {
			// get the config Id
			String configId = configEntry.getKey();
			// get the section map
			Map<String, List<Map<String, String>>> sectionMap = configEntry.getValue();
			// get the gateway map of that config Id
			Map<String, Map<String, String>> gatewayMap = gatewayByIpPoolName.get(configId);
			for (Map.Entry<String, List<Map<String, String>>> poolEntry : sectionMap.entrySet()) {
				// check same pool name exists for both maps
				if (!gatewayMap.containsKey(poolEntry.getKey()))
					continue;
				String gwIP = gatewayMap.get(poolEntry.getKey()).get(IP_ADDRESS);
				String mask = gatewayMap.get(poolEntry.getKey()).get(MASK);
	
				if (isInvalidIpOrMask(gwIP, mask))
					continue;
	
				String startIP = null;
				String endIP = null;
				for (Map<String, String> section : poolEntry.getValue()) {
					if (section.get(START_IP) != null)
						startIP = section.get(START_IP);
					if (section.get(END_IP) != null)
						endIP = section.get(END_IP);
				}
				if (startIP == null || endIP == null)
					continue;
				IPSubnetUtils utils1 = new IPSubnetUtils(startIP + "/" + mask);
				mask = utils1.getNetmask();
	
				int startInt = IPSubnetUtils.toInteger(startIP);
				int endInt = IPSubnetUtils.toInteger(endIP);
				List<String> list = utils1.getAllAddressesAsList();
				for (String ip : list) {
					int ipInt = IPSubnetUtils.toInteger(ip);
	
					if (ipInt >= startInt && ipInt <= endInt) {
						IPData ipData = new IPData();
						ipData.setIpAddress(ip);
						ipData.setMask(mask);
						ipData.setGateway(gwIP);
						ipData.setIpStatus(IPStatus.UsedByNetwork);
	
						ipDataList.add(ipData);
					}
				}
			}
		}
		return ipDataList;
	}
	
	private boolean isInvalidIpOrMask(String gwIP, String mask) {
	    if (gwIP == null || gwIP.isEmpty()) return true;
	    if (mask == null || mask.isEmpty()) return true;
	    return !(mask.trim().equals("30") || mask.trim().equals("31"));
	}
	public Map<String, String> getCmdParameterValueByCmdName(String nodeId, String commandName, String versionId) {
		Map<String, String> result= new HashMap<>();

		Collection<NEConfigurationItem> neConfigurationsItems = findByNeIdAndVersionIdNative(nodeId,versionId);
		for(NEConfigurationItem config :neConfigurationsItems) {
			
			List<CommandInstance> commandInstances = UcmdbServiceProvider
					.getInstance()
					.getCommandInstanceService().findAnyMatching(QCommandInstance.commandInstance.qosConfigurationItem.eq(config.getId()));
		
			for (CommandInstance command : commandInstances) {
				if (command.getCommand()!=null && command.getCommand().equalsIgnoreCase(commandName)) {
					result.putAll(getGroupedParameterInstanceValueByParameterId(command));
				}}}

		return result;
	}
	public Map<String, List<Map<String, String>>> getCmdParameterValueByCmdName(Set<String> nodeIds, String commandId,String versionId) throws UcmdbException {
		Map<String, List<Map<String, String>>> result = new HashMap<>();

		if (versionId == null || versionId.isEmpty() || nodeIds == null || nodeIds.isEmpty())
			return new HashMap<>();

		Map<String, List<NEConfigurationItem>> neConfigsByNodeIdMap = new HashMap<>();
		Collection<NEConfigurationItem> items =findAnyMatching(QQosConfigurationItem.qosConfigurationItem.versionId.eq(versionId)).stream()
                .filter(item -> item instanceof NEConfigurationItem)   
                .map(item -> (NEConfigurationItem) item)               
                .collect(Collectors.toList());
		for (NEConfigurationItem neConfigurationItem : items) {
			String nodeId = neConfigurationItem.getNeId();
			if (nodeId != null && nodeIds.contains(nodeId)) {
				if (!neConfigsByNodeIdMap.containsKey(nodeId))
					neConfigsByNodeIdMap.put(nodeId, new ArrayList<>());
				neConfigsByNodeIdMap.get(nodeId).add(neConfigurationItem);
			}
		}

		for (String nodeId : neConfigsByNodeIdMap.keySet()) {
			for (NEConfigurationItem config : neConfigsByNodeIdMap.get(nodeId)) {
				List<CommandInstance> commandInstances = UcmdbServiceProvider
						.getInstance()
						.getCommandInstanceService().findAnyMatching(QCommandInstance.commandInstance.qosConfigurationItem.eq(config.getId()));
			
			
				for (CommandInstance command :commandInstances) {
					if (command.getCommand() != null && command.getCommand().equalsIgnoreCase(commandId)
							&& getGroupedParameterInstanceValueByParameterId(command) != null) {
						if (!result.containsKey(nodeId)) {
							result.put(nodeId, new ArrayList<>());
						}
						result.get(nodeId).add(getGroupedParameterInstanceValueByParameterId(command));
					}}}
		}
		return result;
	}
	public Map<String, String> getGroupedParameterInstanceValueByParameterId(CommandInstance command ){
		HashMap<String, String> groupedParameterInstanceValueByName = new HashMap<String, String>();
		List<ParameterInstance> parameterInstances = UcmdbServiceProvider
				.getInstance()
				.getParameterInstanceService().findAnyMatching(QParameterInstance.parameterInstance.commandInstance.eq(command.getId()));
	
	
		if(parameterInstances!=null){
			for (ParameterInstance parameterInstance : parameterInstances) {
				groupedParameterInstanceValueByName.put(parameterInstance.getParameter(), parameterInstance.getParameterValue());
			}
		}
		return groupedParameterInstanceValueByName;
	}
	public Collection<HuaweiClassifier> getHuaweiClassifiersByVerionIdAndNodeId(String versionId,String nodeId){
		return getRepository().getHuaweiClassifiersByVersionIdAndNeId(versionId, nodeId);
	}
	
	public Collection<HuaweiBehavior> getHuaweiBehaviorsByVersionIdAndNodeId(String versionId,String nodeId){
		return getRepository().getHuaweiBehaviorsByVersionIdAndNeId(versionId, nodeId);
	}
	
	public Collection<HuaweiPolicy> getHuaweiPoliciesByVersionIdAndNodeId(String versionId,String nodeId){
		return getRepository().getHuaweiPoliciesByVersionIdAndNeId(versionId, nodeId);
	}
	
	public Collection<CiscoClassMap> getCiscoClassMapsByVersionIdAndNodeId(String versionId,String nodeId){
		return getRepository().getCiscoClassMapsByVersionIdAndNeId(versionId, nodeId);
	} 
	
	public Collection<CiscoPolicyMap> getCiscoPolicyMapsByVersionIdAndNodeId(String versionId, String nodeId){
		return getRepository().getCiscoPolicyMapsByVersionIdAndNeId(versionId, nodeId);
	}
	
	@Transactional
	public QosConfigurationItem saveQosConfigurationItem(QosConfigurationItem item) throws UcmdbException {
	    _validateBasicAttributes(item);
	    return (QosConfigurationItem) save(item);
	}

	
	@Transactional
	public void deleteQosConfigurationItem(String qosConfigItemId) {
		deleteById(qosConfigItemId);
	}
	
	
}