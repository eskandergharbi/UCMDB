package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mobinets.nep.model.qosConfiguration.Pointer;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.Command;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.CommandInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.CommandInstanceDto;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.NEConfigurationItem;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.Parameter;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.ParameterDescriptor;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.ParameterInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.ParameterInstanceDto;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QCommandInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QParameter;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QParameterInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QQosConfigurationItem;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationItem;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.repository.CommandInstanceRepository;
import com.nettom.ace.ucmdb.domain.utils.SerializationUtils;
import com.nettom.ace.ucmdb.support.qosconfigration.NEConfigurationItemValidationResult;
import com.nettom.ace.ucmdb.support.qosconfigration.NEConfigurationItemValidator;
import com.nettom.ace.ucmdb.support.qosconfigration.QosConfigurationScriptGenerator;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class CommandInstanceService
		extends UcmdbGenericEntityService<CommandInstance, String, CommandInstanceRepository> {

	@Autowired
	private ParameterInstanceService parameterInstanceService;
	@Autowired
	private QosConfigurationService qosConfigurationService;

	public Map<String, ParameterInstance> getGroupedParameterInstancesByParameterId(String id) {
		HashMap<String, ParameterInstance> groupedParameterById = new HashMap<String, ParameterInstance>();
		List<ParameterInstance> parameterInstances = parameterInstanceService
				.findAnyMatching(QParameterInstance.parameterInstance.commandInstance.eq(id));
		if (parameterInstances != null) {
			for (ParameterInstance parameterInstance : parameterInstances) {
				groupedParameterById.put(parameterInstance.getParameter(), parameterInstance);
			}
		}
		return groupedParameterById;
	}

	@Transactional
	public List<CommandInstance> findCommandInstances(String commandId, String nodeId,
			PossibleNodeType possibleNodeType, String versionId) {
		if (commandId == null) {
			return Collections.emptyList();
		}
		return getJPAQueryFactory().select(QCommandInstance.commandInstance).from(QCommandInstance.commandInstance)
				.innerJoin(QQosConfigurationItem.qosConfigurationItem)
				.on(QCommandInstance.commandInstance.qosConfigurationItem
						.eq(QQosConfigurationItem.qosConfigurationItem.id))
				.where(QCommandInstance.commandInstance.command.eq(commandId)
						.and(QQosConfigurationItem.qosConfigurationItem.versionId.eq(versionId)
								.and(QQosConfigurationItem.qosConfigurationItem.neId.eq(nodeId))))
				.fetch();
	}

	private Collection<String> getParentCommandIds(Command command) {
		Set<String> pointersList = new HashSet<>();
		List<Parameter> parameters = UcmdbServiceProvider.getInstance().getParameterService()
				.findAnyMatching(QParameter.parameter.command.eq(command.getId()));
		for (Parameter parameter : parameters) {
			try {
				ParameterDescriptor descriptor = SerializationUtils.readJackson(parameter.getDescriptor(),
						ParameterDescriptor.class);
				List<Pointer> pointers = descriptor.getValueValidators().stream()
						.filter(validator -> validator instanceof Pointer).map(validator -> (Pointer) validator)
						.collect(Collectors.toList());
				if (pointers != null)
					pointersList.addAll(pointers.stream().map(Pointer::getCommandName).collect(Collectors.toSet()));
			} catch (Exception e) {
				// Log the error and continue
				continue;
			}
		}
		if (pointersList.size() > 0)
			return pointersList;
		return null;
	}

	@Transactional
	public void saveCommandInstances(CommandInstanceDto commandInstanceDto, List<ParameterInstance> parameterInstances)
			throws UcmdbException {

		try {
			InvNetworkElement element = commandInstanceDto.getInvNetworkElement();
			String commandId = commandInstanceDto.getCommandId();
			CommandInstance commandInstance = null;
			if (commandInstanceDto.getId() != null) {
				commandInstance = loadById(commandInstanceDto.getId());
			} else {
				commandInstance = new CommandInstance();
				commandInstance.setId(generateId(commandInstance));
				commandInstance.setCommand(commandId);
				commandInstanceDto.setId(commandInstance.getId());
			}
			Collection<NEConfigurationItem> neConfigurationItems = UcmdbServiceProvider.getInstance()
					.getQosConfigurationItemService().findByNeIdAndVersionId(element.getId(), element.getVersionId());

			NEConfigurationItem newNeConfigurationItem = UcmdbServiceProvider.getInstance()
					.getQosConfigurationItemService().getNEConfigurationItem(element, commandInstance);
			List<CommandInstance> oldInstances = findCommandInstances(commandInstanceDto.getCommandId(),
					element.getId(), element.getNodeType(), element.getVersionId());
			List<CommandInstance> commandInstances = Arrays.asList(commandInstanceDto.toCommandInstance());
			NEConfigurationItemValidator validator = new NEConfigurationItemValidator(qosConfigurationService);
			List<CommandInstanceDto> commandInstanceDtoList = Arrays.asList(commandInstanceDto);

			NEConfigurationItemValidationResult result = validator.validate(newNeConfigurationItem, element,
					commandInstanceDtoList);

			if (commandInstances.size() > 0) {
				if (neConfigurationItems == null || neConfigurationItems.isEmpty()) {
					NEConfigurationItem item = new NEConfigurationItem();
					item.setNeId(element.getId());

					item.setNepType(element.getNodeType().toString());
					item.setVersionId(element.getVersionId());
					item.setId(generateId(item));
					item.setName(element.getNodeName());
					neConfigurationItems.add(item);

					UcmdbServiceProvider.getInstance().getQosConfigurationItemService()._validateBasicAttributes(item);
					UcmdbServiceProvider.getInstance().getQosConfigurationItemService()._saveQosConfigurationItem(item,
							element, NEConfigurationItem.class);

				}
			}

			mergeNEConfigurationItems(oldInstances, commandInstances, neConfigurationItems, parameterInstances);

		} catch (Exception e) {
			getLogger().error(e.getMessage());
			throw new RuntimeException(e.getMessage());
		}

	}
	
	private void mergeNEConfigurationItems(List<CommandInstance> oldCommands, List<CommandInstance> clientCommands, Collection<NEConfigurationItem> oldItems,List<ParameterInstance> parameterInstances) throws UcmdbException {
	    
	    NEConfigurationItem anyItem = oldItems.stream().findAny().orElse(null);

	    if(anyItem == null)
	        return;

	    Map<String, CommandInstance> oldCommandMap = new HashMap<String, CommandInstance>();
	    List<CommandInstance> duplicatedCommands = new ArrayList<CommandInstance>();
	    for(CommandInstance cInstance : oldCommands) {
	    	CommandInstanceDto commandInstanceDto = cInstance.toCommandInstance();
	    	String commandValue = QosConfigurationScriptGenerator.generateCommandStatement(commandInstanceDto);
	        if(commandValue == null || commandValue.trim().isEmpty())
	            continue;
	        if(oldCommandMap.containsKey(commandValue))
	            duplicatedCommands.add(cInstance);
	        oldCommandMap.put(commandValue, cInstance);
	    }

	
	    Map<String, CommandInstance> clientCommandsMap = clientCommands
	    		.stream()
	    		.collect(Collectors.toMap(c-> QosConfigurationScriptGenerator.generateCommandStatement(c.toCommandInstance()), Function.identity(), (key1, key2) -> key2));
	    Map<String, NEConfigurationItem> oldItemsMap = oldItems.stream()
	        .collect(Collectors.toMap(NEConfigurationItem::getId, Function.identity(), (key1, key2) -> key2));

	    Set<String> newCommands = new HashSet<String>(clientCommandsMap.keySet());
	   // newCommands.removeAll(oldCommandMap.keySet());

	   // Set<String> commandsToDelete = new HashSet<String>(oldCommandMap.keySet());
	    //commandsToDelete.removeAll(clientCommandsMap.keySet());

	    Set<CommandInstance> newCommandInstances = new HashSet<>();
	   
	    for (String value : newCommands) {
	        CommandInstance newCommand = clientCommandsMap.get(value);
	        newCommand.setQosConfigurationItem(anyItem.getId());
	        newCommandInstances.add(newCommand);
	    }
	 
	    if (!newCommandInstances.isEmpty()) {
	        Map<CommandInstance, List<ParameterInstance>> commandInstanceMap = new HashMap<>();
	        for (CommandInstance commandInstance : newCommandInstances) {
	            commandInstanceMap.put(commandInstance, parameterInstances);
	        }
	        saveCommandInstance(commandInstanceMap);
	    }
	    
	    UcmdbServiceProvider.getInstance().getQosConfigurationItemService().save(anyItem);
	   
	    
	}

	@Transactional
	public void saveCommandInstance(Map<CommandInstance, List<ParameterInstance>> commandInstances)
			throws UcmdbException {
		List<ParameterInstance> instances = new ArrayList<ParameterInstance>();
		for (CommandInstance commandInstance : commandInstances.keySet()) {
			instances = commandInstances.get(commandInstance);
			if (commandInstance.getId() == null) {
				commandInstance.setId(getIdStatic());
			}
			save(commandInstance);
			for (ParameterInstance parameterInstance : instances) {
				parameterInstance.setCommandInstance(commandInstance.getId());
				if (parameterInstance.getId() == null) {
					parameterInstance.setId(getIdStatic());
				}
				UcmdbServiceProvider.getInstance().getParameterInstanceService().save(parameterInstance);
			}

		}

	}

	@Transactional
	public void deleteCommandeInstance(CommandInstance commandInstance, String commandName, InvNetworkElement element)
			throws UcmdbException {

		List<ParameterInstance> parameterInstances = new ArrayList<ParameterInstance>();

		parameterInstances = UcmdbServiceProvider.getInstance().getParameterInstanceService()
				.findAnyMatching(QParameterInstance.parameterInstance.commandInstance.eq(commandInstance.getId()));
		for (ParameterInstance parameterInstance : parameterInstances) {
			// getDeletePersister().addParameterInstance(parameterInstance);
			UcmdbServiceProvider.getInstance().getParameterInstanceService().delete(parameterInstance);

		}
		// getDeletePersister().addCommandInstance(commandInstance);
		delete(commandInstance);

	}

	public CommandInstance findCommandInstance(String commandId, String qosId) {
		if (commandId == null) {
			return getJPAQueryFactory().select(QCommandInstance.commandInstance).from(QCommandInstance.commandInstance)
					.where(QCommandInstance.commandInstance.command.isNull()
							.and(QCommandInstance.commandInstance.qosConfigurationItem.eq(qosId)))
					.fetchOne();
		}
		return getJPAQueryFactory().select(QCommandInstance.commandInstance).from(QCommandInstance.commandInstance)
				.where(QCommandInstance.commandInstance.command.eq(commandId)
						.and(QCommandInstance.commandInstance.qosConfigurationItem.eq(qosId)))
				.fetchOne();
	}

	@Transactional
	public CommandInstance saveCommandInstance(CommandInstance commandInstance) {
		CommandInstance cmdInstanceToSave = null;
		if (commandInstance.getId() == null) {
			cmdInstanceToSave = commandInstance;
			cmdInstanceToSave.setId(generateId(commandInstance));
			cmdInstanceToSave.setInsertedBy(AuthenticationUtils.getUserName());
			cmdInstanceToSave.setInsertDate(new Date());
		} else {
			cmdInstanceToSave = loadById(commandInstance.getId());
			cmdInstanceToSave.setUpdatedBy(AuthenticationUtils.getUserName());
			cmdInstanceToSave.setUpdateDate(new Date());
		}
		cmdInstanceToSave.setQosConfigurationItem(commandInstance.getQosConfigurationItem());
		cmdInstanceToSave.setCommand(commandInstance.getCommand());
		cmdInstanceToSave.setStartLine(commandInstance.getStartLine());
		cmdInstanceToSave.setEndLine(commandInstance.getEndLine());
		cmdInstanceToSave.setPath(commandInstance.getPath());
		return save(cmdInstanceToSave);
	}

public Map<CommandInstance, List<ParameterInstance>>  getIFH248CommandInstance(String mgId, String mgPort, String mgIp) {
		
	Map<CommandInstance, List<ParameterInstance>> commandInstances = new HashMap<CommandInstance, List<ParameterInstance>>();
	CommandInstance instance =new CommandInstance();
	 List<ParameterInstance> instanceParams =  new ArrayList<>();
		instance.setCommand("IFH248");
		List<Parameter> params = UcmdbServiceProvider.getInstance().getParameterService().findParameterByCommand("IFH248");
		for(Parameter parameter : params)
		{
			if("MGIDIFH248".equals(parameter.getId()))
			{
				ParameterInstance parameterInstance = new ParameterInstance();
				parameterInstance.setParameter(parameter.getId());
				parameterInstance.setCommandInstance(instance.getId());
				parameterInstance.setParameterValue(mgId);
				instanceParams.add(parameterInstance);
			}
			
			if("MGIPIFH248".equals(parameter.getId()))
			{
				ParameterInstance parameterInstance = new ParameterInstance();
				parameterInstance.setParameter(parameter.getId());
				parameterInstance.setCommandInstance(instance.getId());
				
				parameterInstance.setParameterValue(mgIp);
				instanceParams.add(parameterInstance);
			}
			if("MGPORTIFH248".equals(parameter.getId()))
			{
				ParameterInstance parameterInstance = new ParameterInstance();
				parameterInstance.setParameter(parameter.getId());
				parameterInstance.setCommandInstance(instance.getId());
				
				parameterInstance.setParameterValue(mgPort);
				instanceParams.add(parameterInstance);
			}
			
		}
		commandInstances.put(instance, instanceParams);
		return commandInstances;
	}



public void saveCommandInstances(String nodeId, String commandName, List<CommandInstance> instances,
		List<ParameterInstance> paramInstances, String versionId) throws UcmdbException {
		Collection<NEConfigurationItem> neConfigurationItems = UcmdbServiceProvider.getInstance().getQosConfigurationItemService().findByNeIdAndVersionId(nodeId, versionId);
		List<CommandInstance> oldInstances =
				 
						UcmdbServiceProvider.getInstance().getCommandInstanceService()
						.getCommandInstancesByName(nodeId, commandName, versionId).stream().collect(Collectors.toList());
			
			NEConfigurationItem item = new NEConfigurationItem();
			
			item.setNeId(versionId);
			InvNetworkElement node = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(nodeId);
			item.setNepType(node.getTypeName());
			item.setVersionId(versionId);
			
			
	
		
		NEConfigurationItemValidator validator = new NEConfigurationItemValidator(qosConfigurationService);		
		List<CommandInstanceDto> CommandInstanceDtos = new ArrayList<>();
		for(CommandInstance instance :instances ){
			if(instance.getId()!=null)
				paramInstances=UcmdbServiceProvider.getInstance().getParameterInstanceService().findByCommandInstanceId(instance.getId());
			List<ParameterInstanceDto> parameterInstanceDtos = new ArrayList<ParameterInstanceDto>();
			paramInstances.forEach(param->{
				Parameter parameter = UcmdbServiceProvider.getInstance().getParameterService().loadById(param.getParameter());
				parameterInstanceDtos.add(new ParameterInstanceDto(param,instance,parameter));
			});
			CommandInstanceDtos.add(new CommandInstanceDto(instance.getId(),node,commandName,
			 parameterInstanceDtos,instance.getCommand(),instance.getQosConfigurationItem()));
		}
		NEConfigurationItemValidationResult result = validator.validate(item, node,CommandInstanceDtos);
		
		if(CommandInstanceDtos.size() > 0)
		{
			if(neConfigurationItems == null || neConfigurationItems.isEmpty())
			{
				NEConfigurationItem item_ = new NEConfigurationItem();
				item_.setNeId(nodeId);
				item_.setNepType(node.getTypeName());
				item_.setVersionId(versionId);
				item_.setId(getIdStatic());
				neConfigurationItems.add(item);
				
				UcmdbServiceProvider.getInstance().getQosConfigurationItemService().
				_saveQosConfigurationItem(item_,node,NEConfigurationItem.class);
				
			}
			
		}
		mergeNEConfigurationItems(oldInstances, instances, neConfigurationItems,paramInstances);
		
		
		/*
		for (ParameterInstance parameterInstance : paramInstances) {
			UcmdbServiceProvider.getInstance().getParameterInstanceService().save(parameterInstance);

		}
		*/
	
	
}
public Collection<CommandInstance> getCommandInstancesByName(String nodeId, String commandName, String versionId) throws UcmdbException {
	
	Collection<NEConfigurationItem> neConfigurationItems = UcmdbServiceProvider.getInstance().getQosConfigurationItemService().findByNeIdAndVersionId(nodeId, versionId);
	
	return getCommandInstancesByName(neConfigurationItems, commandName, versionId);
	
}


private Collection<CommandInstance> getCommandInstancesByName(Collection<NEConfigurationItem> neConfigurationItems, String commandName, String versionId) throws UcmdbException {
	List<CommandInstance> commandInstances = new ArrayList<>();		
	List<CommandInstance> instances = new ArrayList<>();	
	if(neConfigurationItems != null) {
		for(NEConfigurationItem neConfigurationItem :neConfigurationItems )
		 instances.addAll(
				findAnyMatching(QCommandInstance.commandInstance.qosConfigurationItem.eq(neConfigurationItem.getId())));
		return instances.stream().filter(commandInstance -> commandInstance.getCommand() != null && 
				
				UcmdbServiceProvider.getInstance().getCommandService().loadById(commandInstance.getCommand()).getShortName().equals(commandName)).collect(Collectors.toSet());
	}
	return commandInstances;
	
}

public List<Map<String, String>> getCmdsParameterValueByCmdName(String nodeId, String commandName, String versionId) {
	List<Map<String, String>> result = new ArrayList<>();

	Collection<NEConfigurationItem> neConfigurationsItems =UcmdbServiceProvider.getInstance().getQosConfigurationItemService()
			.findByNeIdAndVersionIdNative(nodeId, versionId);

	for(NEConfigurationItem config :neConfigurationsItems) {
		List<CommandInstance> commandInstances=findAnyMatching
				(QCommandInstance.commandInstance.qosConfigurationItem.eq(config.getId()));
		for (CommandInstance command : commandInstances)
			if (command.getCommand()!=null && command.getCommand().equalsIgnoreCase(commandName))
				result.add(UcmdbServiceProvider
						.getInstance()
						.getParameterInstanceService()
						.getGroupedParameterInstanceValueByParameterId(command));
	}
	return result;
	
}
public void saveH248Instance(String nodeId, String mgIp, String mgPort, String mgId, String versionId) throws UcmdbException{
	
		CommandInstance instance = new CommandInstance();
		instance.setCommand("IFH248");
		List<ParameterInstance> paramInstances=new ArrayList<>();
		List<Parameter> params=UcmdbServiceProvider.getInstance().getParameterService().findParameterByCommand("IFH248");
		for (Parameter parameter : params) {
			if ("MGPORTIFH248".equals(parameter.getId())) {
				ParameterInstance parameterInstance = new ParameterInstance();
				parameterInstance.setParameter(parameter.getId());
				parameterInstance.setCommandInstance(instance.getId());
				parameterInstance.setParameterValue(mgPort);
				paramInstances.add(parameterInstance);
			}

			if ("MGIDIFH248".equals(parameter.getId())) {
				ParameterInstance parameterInstance = new ParameterInstance();
				parameterInstance.setParameter(parameter.getId());
				parameterInstance.setCommandInstance(instance.getId());
				parameterInstance.setParameterValue(mgId);
				paramInstances.add(parameterInstance);
			}

			if ("MGIPIFH248".equals(parameter.getId())) {
				ParameterInstance parameterInstance = new ParameterInstance();
				parameterInstance.setParameter(parameter.getId());
				parameterInstance.setCommandInstance(instance.getId());
				parameterInstance.setParameterValue(mgIp);
				paramInstances.add(parameterInstance);
			}
		}
		List<CommandInstance> instances = new ArrayList<>();
		instances.add(instance);
		saveCommandInstances(nodeId, "IFH248", instances,paramInstances, versionId);
}
public String getTid(String nodeId , String nodeName, String subno,  NodeInterfaceBean activePort, String versionId) throws UcmdbException{
	
	//Case of already configured TID
	List<Map<String, String>> cmdsInstance = new ArrayList<>();
	List<ParameterInstance> parameterInstances=new ArrayList<ParameterInstance>();
	String mgid ="";
	
		cmdsInstance = getCmdsParameterValueByCmdName(nodeId, "MGPSTNUSER", versionId);
	
	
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
	Set<String> numberedAccessNodes = UcmdbServiceProvider.getInstance().getVersionService().getNumberedAccessNodes();
	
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
					//log.error("error while counting tid " + e.getMessage(), e);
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
		//	Command command = UgetCommand("MGPSTNUSER");
			
			CommandInstance instance = new CommandInstance();
			instance.setCommand("MGPSTNUSER");
			List<Parameter> params=UcmdbServiceProvider.getInstance().getParameterService().findParameterByCommand("MGPSTNUSER");
			for(Parameter parameter : params)
			{
				if("PORTMGPSTNUSER".equals(parameter.getId()))
				{
					ParameterInstance parameterInstance = new ParameterInstance();
					parameterInstance.setParameter(parameter.getId());
					parameterInstance.setCommandInstance(instance.getId());
					parameterInstance.setParameterValue(activePort.getKey());
					parameterInstances.add(parameterInstance);
				}
				
				if("TERMINALIDMGPSTNUSER".equals(parameter.getId()))
				{
					ParameterInstance parameterInstance = new ParameterInstance();
					parameterInstance.setParameter(parameter.getId());
					parameterInstance.setCommandInstance(instance.getId());
					parameterInstance.setParameterValue(newTid);
					parameterInstances.add(parameterInstance);
				}
				
				if("MGIDMGPSTNUSER".equals(parameter.getId()))
				{
					ParameterInstance parameterInstance = new ParameterInstance();
					parameterInstance.setParameter(parameter.getId());
					parameterInstance.setCommandInstance(instance.getId());
					parameterInstance.setParameterValue(mgid);
					parameterInstances.add(parameterInstance);
				}
				
				if("TELNOMGPSTNUSER".equals(parameter.getId()))
				{
					ParameterInstance parameterInstance = new ParameterInstance();
					parameterInstance.setParameter(parameter.getId());
					parameterInstance.setCommandInstance(instance.getId());
					parameterInstance.setParameterValue(subno);
					parameterInstances.add(parameterInstance);
				}
			}
			List<CommandInstance>  instances = new ArrayList<>();
			instances.add(instance);
			try
			{
				saveCommandInstances(nodeId, "MGPSTNUSER", instances,parameterInstances, versionId);
			}
			catch(UcmdbException e)
			{
			//	log.error("Unable to save CommandInstance due to : " +e.getMessage(), e);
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


public Collection<CommandInstance> getCommandInstancesById(String nodeId, String commandName, String versionId)
		throws UcmdbException {
	Set<String> nodeIdSet = new HashSet<String>();
	nodeIdSet.add(nodeId);
	List<QosConfigurationItem> neConfigurationItems = UcmdbServiceProvider.getInstance()
			.getQosConfigurationItemService().getNEConfigurationItems(versionId, nodeIdSet);
	return getCommandInstancesById(neConfigurationItems, commandName).stream().collect(Collectors.toList());
	
}

private Set<CommandInstance> getCommandInstancesById(List<QosConfigurationItem> neConfigurationItems, String commandId)
		throws UcmdbException {

	if (neConfigurationItems == null || neConfigurationItems.isEmpty())
		return null;

	Set<CommandInstance> result = new HashSet<>();

	for (QosConfigurationItem item : neConfigurationItems) {

		List<CommandInstance> instances = getJPAQueryFactory().selectFrom(QCommandInstance.commandInstance)
				.where(QCommandInstance.commandInstance.qosConfigurationItem.eq(item.getId())).fetch();

		if (instances != null) {
			result.addAll(instances);
		}
	}

	return result;
}



}
