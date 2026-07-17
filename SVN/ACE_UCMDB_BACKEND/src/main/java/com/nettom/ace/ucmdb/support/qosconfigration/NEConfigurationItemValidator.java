
package com.nettom.ace.ucmdb.support.qosconfigration;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.log4j.Logger;

import com.hazelcast.scheduledexecutor.impl.operations.GetStatisticsOperation;
import com.mobinets.nep.client.app.HasLogger;
import com.mobinets.nep.model.qosConfiguration.BoardValueValidator;
import com.mobinets.nep.model.qosConfiguration.NodeInterfaceValueValidator;
import com.mobinets.nep.model.qosConfiguration.Pointer;
import com.mobinets.nep.model.qosConfiguration.ValueValidator;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.ValidationException;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.Command;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.CommandDescriptor;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.CommandInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.CommandInstanceDto;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.NEConfigurationItem;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.OS;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.Parameter;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.ParameterConstraint;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.ParameterDescriptor;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.ParameterInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.ParameterInstanceDto;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QCommand;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QCommandInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QParameter;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QParameterInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QQosConfigurationItem;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.service.ErrorHandlerService;
import com.nettom.ace.ucmdb.domain.service.PhysicalConfigurationService;
import com.nettom.ace.ucmdb.domain.service.QosConfigurationService;
import com.nettom.ace.ucmdb.domain.utils.SerializationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class NEConfigurationItemValidator implements HasLogger{

	private static Logger log = Logger.getLogger(NEConfigurationItemValidator.class);

	private Map<String, Command> commandByName = new HashMap<>();
	private Map<String, CommandDescriptor> commandDescriptors = new HashMap<>();
	private Map<String, ParameterDescriptor> parameterDescriptors = new HashMap<>();
	private QosConfigurationService qosConfigurationService;
	private PhysicalConfigurationService physicalConfigurationService;

	public NEConfigurationItemValidator(QosConfigurationService qosConfigurationService) {
		this.qosConfigurationService = qosConfigurationService;
		initCommandsMap();
	}

	private void initCommandsMap() {
		try {
			commandByName = qosConfigurationService.getAllCommands().stream()
					.collect(Collectors.toMap(Command::getShortName, Function.identity(), (key1, key2) -> key2));
		} catch (Exception e) {
			log.error("Error while loading commands " + e.getMessage());
		}
	}

	public NEConfigurationItemValidationResult validate(NEConfigurationItem item, InvNetworkElement nodeBean,List<CommandInstanceDto> commandInstanceDtos){

		try {
			NEConfigurationItemValidationResult result = new NEConfigurationItemValidationResult();
			if (item != null) {
			
				Map<String, Set<String>> values = new HashMap<>();
				checkCommands(item, result,commandInstanceDtos.get(0));
				if (commandInstanceDtos != null) {
					commandInstanceDtos.stream().forEach(commandInstanceDto -> {
							validate(commandInstanceDto, result, nodeBean, values);
					});
				}

				result.getNeConfigurationItem().setNeId(nodeBean.getId());
				result.getNeConfigurationItem().setNepType(nodeBean.getNodeType().name());
				result.getNeConfigurationItem().setVersionId(nodeBean.getVersionId());
				checkConsistency(result, nodeBean, values);
			}

			return result;
		} catch (Exception e) {
			getLogger().error("Error while validating ne conf item ",e);
			throw new ValidationException(e.getMessage());
		}
	}

	private void checkCommands(NEConfigurationItem item, NEConfigurationItemValidationResult result,CommandInstanceDto commandInstanceDto) {
		
		/*if(item.getCommandInstances() == null) To check the equivalence 
			return; 
		*/
		List<CommandInstance> commandInstances = Arrays.asList(commandInstanceDto.toCommandInstance());
		if(commandInstances == null)
		return; 
			List<CommandInstance> filteredInstances = new ArrayList<>();
			Command command = null;
			for (CommandInstance instance : commandInstances)
			{
				command = UcmdbServiceProvider.getInstance().getCommandService().findAnyMatching(QCommand.command.id.eq(instance.getCommand())).stream().findFirst().orElse(null);
				if(command == null || command.getDisplayName() == null || command.getDisplayName().isEmpty())
				{
					new ValidationException("Some command instances are not mapped to any command", NeTypes.NEConfiguration, Category.UNVALID_COMMAND);
					continue;
				}
				
				commandByName.get(command.getShortName());
				
				instance.setCommand(command.getId());
				if(instance.getId()==null)
					instance.setId(getIdStatic());
				filteredInstances.add(instance);
				
				if(!commandDescriptors.containsKey(command.getId()))
				{
					commandDescriptors.put(command.getId(), SerializationUtils.readJackson(command.getDescriptor(), CommandDescriptor.class));
				}
				List<Parameter> parameters = UcmdbServiceProvider.getInstance().getParameterService().findAnyMatching(QParameter.parameter.command.eq(command.getId()));
				if(parameters != null)
				{
					for (Parameter parameter : parameters)
					{
						if(!parameterDescriptors.containsKey(parameter.getId())) {
							parameterDescriptors.put(parameter.getId(), SerializationUtils.readJackson(parameter.getDescriptor(), ParameterDescriptor.class));
						}
					}
				}
				
			}
			UcmdbServiceProvider.getInstance().getCommandInstanceService().saveAll(filteredInstances);
			//item.setCommandInstances(new HashSet<>(filteredInstances));
		
	}
	
	private CommandInstanceDto convertToDto(CommandInstance commandInstance) {
	    CommandInstanceDto dto = new CommandInstanceDto();
	    dto.setId(commandInstance.getId());
	    dto.setCommandId(commandInstance.getCommand());
	    return dto;
	}

	private void validate(CommandInstanceDto instance, NEConfigurationItemValidationResult result,
			InvNetworkElement nodeBean, Map<String, Set<String>> values) {

		Command command = UcmdbServiceProvider.getInstance().getCommandService()
				.findAnyMatching(QCommand.command.id.eq(instance.getCommandId())).stream().findFirst().orElse(null);


		List<ParameterInstance> parameterInstances = instance.getParameterInstances().stream()
				.map(ParameterInstanceDto::toParameterInstance).collect(Collectors.toList());

		if (parameterInstances == null || parameterInstances.isEmpty()) {
			throw new ValidationException(UcmdbI18nManager.getTextParam(
					"No parameters found for command " + command.getDisplayName() + " on "
							+ nodeBean.getNodeType().toString() + " : " + nodeBean.getTypeName(),
					NeTypes.NEConfiguration, Category.NO_PARAMETERS));
		}


		List<Parameter> parameters = UcmdbServiceProvider.getInstance().getParameterService()
				.findAnyMatching(QParameter.parameter.command.eq(command.getId()));

		Map<String, Parameter> parameterMap = parameters.stream()
				.collect(Collectors.toMap(Parameter::getId, Function.identity()));

		Map<String, Parameter> parametersByName = parameters.stream()
				.collect(Collectors.toMap(Parameter::getShortName, Function.identity()));

		OS os = getOS(nodeBean);

		ParameterInstance invalidParameterInstance = parameterInstances.stream().filter(parameterInstance -> {
			Parameter param = parameterMap.get(parameterInstance.getParameter());


			ParameterInstanceDto instanceDto = new ParameterInstanceDto(parameterInstance, param);

			return !validate(command, instanceDto, parametersByName, nodeBean, os, result, values, instance);
		}).findFirst().orElse(null);

		if (invalidParameterInstance != null) {
			return; 
		}

		CommandDescriptor commandDescriptor = commandDescriptors.get(command.getId());

		ParameterConstraint parametersConstraint = commandDescriptor.getParameterConstraints().stream()
				.filter(constraint -> constraint.evaluate(instance)).findFirst().orElse(null);

		if (parametersConstraint == null && commandDescriptor.getParameterConstraints() != null
				&& !commandDescriptor.getParameterConstraints().isEmpty()) {

			String message = "Command " + command.getDisplayName() + " on " + nodeBean.getNodeType().toString() + " : "
					+ nodeBean.getTypeName() + " doesn't respect any of the following rules : \n";

			for (ParameterConstraint constraint : commandDescriptor.getParameterConstraints()) {
				message += constraint.toString() + "\n";
			}

			new ValidationException(message, NeTypes.NEConfiguration, Category.SYNTAX_ERROR);
			return;
		}

		instance.setId(UcmdbServiceProvider.getInstance().getIdGeneratorService().generateId(instance));
		instance.setCommandId(command.getId());

		CommandInstance commandInstance = new CommandInstance();
		commandInstance.setId(instance.getId());
		commandInstance.setCommand(instance.getCommandId());

		UcmdbServiceProvider.getInstance().getCommandInstanceService().save(commandInstance);
	}

	private boolean validate(Command command, ParameterInstanceDto parameterInstanceDto, Map<String, Parameter> parametersByName,
			InvNetworkElement nodeBean, OS instanceOS, NEConfigurationItemValidationResult result,
			Map<String, Set<String>> values,CommandInstanceDto commandInstanceDto) {
		String paramId = null;
		if(parameterInstanceDto.getParameterId() == null) {
			paramId = parameterInstanceDto.getId();
		}else {
			paramId = parameterInstanceDto.getParameterId();
		}
		
		Parameter param = UcmdbServiceProvider.getInstance().getParameterService().loadById(paramId);
		Parameter parameter = parametersByName.get(param.getShortName());
		if (parameter == null) {
			throw new ValidationException(
					"Invalid parameter name : " + param.getDisplayName() + " for command : " + command.getDisplayName()
							+ " on " + nodeBean.getNodeType().toString() + " : " + nodeBean.getNodeName(),
					NeTypes.NEConfiguration, Category.UNVALID_PARAMETER);
			//return false;
		}

		ParameterDescriptor descriptor = parameterDescriptors.get(parameter.getId());

		if (parameterDescriptors.get(parameter.getId()) == null) {
			
			throw new ValidationException(UcmdbI18nManager.getTextParam("No Descriptor found for parameter " + command.getDisplayName() + " on "
					+ nodeBean.getNodeType().toString() + " : " + nodeBean.getNodeName(),
			NeTypes.NEConfiguration, Category.NO_PARAMETERS));
			
		}

		ValueValidator valueValidator = null;
		
		try {
			valueValidator = descriptor.getValueValidators().stream().filter(
					validator -> valueValidate(parameterInstanceDto.getParameterValue(), validator, command, parameter, result, nodeBean))
					.findFirst().orElse(null);
		} catch (Exception e) {
			getLogger().error("Error while validating parameter instance",e);
		}

		if (valueValidator == null) {
			throw new ValidationException(UcmdbI18nManager.getTextParam(
							"Invalid  parameter value [ " + parameterInstanceDto.getParameterValue() + " ] for parameter : "
									+ param.getDisplayName() + " for command : " + command.getDisplayName() + " on "
									+ nodeBean.getNodeType().toString() + " : " + nodeBean.getNodeName(),
							NeTypes.NEConfiguration, Category.NO_PARAMETERS));
			//return false;
		}

		if (!values.containsKey(param.getId()))
			values.put(param.getId(), new HashSet<String>());

		values.get(param.getId()).add(parameterInstanceDto.getParameterValue());
		//parameterInstanceDto.setId(UcmdbServiceProvider.getInstance().getGeneratorService().generateId(parameterInstanceDto));
		parameterInstanceDto.setId(getIdStatic());
		parameterInstanceDto.setParameterId(param.getId());
		

		return true;
	}

	private boolean valueValidate(String value, ValueValidator valueValidator, Command command, Parameter parameter,
			NEConfigurationItemValidationResult result, InvNetworkElement nodeBean) {
		boolean unique = true;

		boolean isUniquePerNe = valueValidator.isUniquePerNe();

		if (isUniquePerNe)
		
		unique = checkUnicity(value, command, parameter, nodeBean, result);
			

		if (valueValidator instanceof BoardValueValidator) {
			if (value != null)
				value = value.replace("/", "_");
			boolean returnResult = (physicalConfigurationService.getBoardByKey(nodeBean, value) != null && unique);
			return returnResult;
		}

		else if (valueValidator instanceof NodeInterfaceValueValidator) {

			NodeInterfaceBean interfaceBean = UcmdbServiceProvider.getInstance().getNodeInterfaceService().getNodeInterfaceByKey(nodeBean, value);
			if (interfaceBean == null) {

				return false;
			}
			String interfaceType = ((NodeInterfaceValueValidator) valueValidator).getInterfaceType();

			if ((interfaceType == null || interfaceType.isEmpty()) && unique) {
				return true;
			}

			Set<NodeInterfaceType> interfaceTypes = interfaceBean.getTechnologies();
			if (interfaceTypes.isEmpty() && interfaceBean.getInterfaceType() != null)
				interfaceTypes.add(interfaceBean.getInterfaceType());

			boolean isInterfaceTypeCompatible = false;

			for (NodeInterfaceType instanceType : interfaceTypes) {
				if (instanceType.toString().equals(interfaceType)) {
					isInterfaceTypeCompatible = true;
					break;
				}
			}

			return isInterfaceTypeCompatible && unique;
		} else
			return unique && valueValidator.isValidFormat(value);

	}

	private boolean checkUnicity(String value, Command command, Parameter parameter, InvNetworkElement nodeBean,
			NEConfigurationItemValidationResult result){

		List<CommandInstance> commandInstances = UcmdbServiceProvider.getInstance()
				.getCommandInstanceService()
				.getJPAQueryFactory().select(QCommandInstance.commandInstance)
				.from(QCommandInstance.commandInstance)
				.innerJoin(QQosConfigurationItem.qosConfigurationItem)
				.on(QQosConfigurationItem.qosConfigurationItem.id.eq(QCommandInstance.commandInstance.qosConfigurationItem))
				.where(QCommandInstance.commandInstance.command.eq(command.getId()).and(QQosConfigurationItem.qosConfigurationItem.neId.eq(nodeBean.getId())))
				.fetch();
				
		
		List<CommandInstance> commands = commandInstances.stream()
				.filter(instance -> instance.getCommand().equals(command.getId())).collect(Collectors.toList());
	
		List<ParameterInstance> parameterInstances = new ArrayList<ParameterInstance>();
		
		for (CommandInstance commandInstance : commands) {
			parameterInstances = UcmdbServiceProvider.getInstance().getParameterInstanceService()
					.findAnyMatching(QParameterInstance.parameterInstance.commandInstance.eq(commandInstance.getId()));
			
			Set<String> usedValues = parameterInstances.stream()
					.filter(instance -> instance.getParameter().equals(parameter.getId()))
					.map(instance -> instance.getParameterValue()).collect(Collectors.toSet());

			if (usedValues.contains(value)) {
				throw new ValidationException(UcmdbI18nManager.getTextParam(
								"Duplicated Parameter Value [ " + value + " ] for parameter : "
										+ parameter.getDisplayName() + " for command : " + command.getDisplayName()
										+ " on " + nodeBean.getNodeType() + " : " + nodeBean.getNodeName(),
								NeTypes.NEConfiguration, Category.DUPLICATE_VALUES));
				//return false;
			}

		}
		return true;
	}

	private OS getOS(InvNetworkElement nodeBean) {
	    String osType = "any";
	    String neType = nodeBean.getNodeType().toString();
	    
	    String neModel = (nodeBean.getNodeType().equals(PossibleNodeType.Router)) ? "any" : nodeBean.getTypeName();
	    
	    return new OS(neType, neModel, osType);
	}

   private void checkConsistency(NEConfigurationItemValidationResult result,InvNetworkElement nodeBean, Map<String, Set<String>> values ) {
	
	   List<CommandInstance> commandInstances = UcmdbServiceProvider
			   .getInstance()
			   .getCommandInstanceService()
			   .findAnyMatching(QCommandInstance.commandInstance.qosConfigurationItem.eq(nodeBean.getId()));
	   List<ParameterInstance> parameterInstances = new ArrayList<ParameterInstance>();
	   Command command = null;
	   Parameter parameter = null;
		for (CommandInstance instance : commandInstances)
			
			// To complete result.getNeConfigurationItem().getCommandInstances())
		{
			parameterInstances=UcmdbServiceProvider
					.getInstance()
					.getParameterInstanceService()
					.findAnyMatching(QParameterInstance.parameterInstance.commandInstance.eq(instance.getId()));
			command = UcmdbServiceProvider.getInstance().getCommandService().findAnyMatching(QCommand.command.id.eq(instance.getCommand())).stream().findFirst().orElse(null);
			boolean isNotValid = false;
			Map<String, String> localValues = new HashMap<>();
			for (ParameterInstance parameterInstance : parameterInstances)
			{
				parameter = UcmdbServiceProvider.getInstance().getParameterService().findAnyMatching(QParameter.parameter.id.eq(parameterInstance.getParameter())).stream().findFirst().orElse(null);
				localValues.put(parameterInstance.getParameter(), parameterInstance.getParameterValue());
			}
			for (ParameterInstance parameterInstance : parameterInstances)
			{
				ParameterDescriptor descriptor = parameterDescriptors.get(parameterInstance.getParameter());
				for (ValueValidator valueValidator : descriptor.getValueValidators())
				{
					if(valueValidator instanceof Pointer)
					{
						
						if(!values.containsKey(((Pointer) valueValidator).getParameterName())
						        || !values.get(((Pointer) valueValidator).getParameterName()).contains(parameterInstance.getParameterValue()))
							ErrorHandlerService.getInstance().addImportWarn(
							        "Invalid  parameter value [ " + parameterInstance.getParameterValue() + " ] for parameter : " + parameter.getDisplayName()
							                + " for command : " + command.getDisplayName() + " on " + nodeBean.getNodeType().toString() + " : " + nodeBean.getTypeName(),
							        NeTypes.NEConfiguration, Category.NO_PARAMETERS);
						
					}
					
					if(valueValidator.getPointers() != null && !valueValidator.getPointers().isEmpty())
					{
						for (Pointer pointer : valueValidator.getPointers())
						{
							String parentValue = localValues.get(pointer.getParameterName());
							if(parentValue == null)
								ErrorHandlerService.getInstance().addImportWarn(
								        "Invalid  parameter value [ " + parameterInstance.getParameterValue() + " ] for parameter : " + parameter.getDisplayName()
								                + " for command : " + command.getDisplayName() + " on " + nodeBean.getNodeType().toString() + " : " + nodeBean.getTypeName(),
								        NeTypes.NEConfiguration, Category.NO_PARAMETERS);
							
							for (ValueValidator validator : pointer.getValidators())
							{
								if(valueValidator instanceof BoardValueValidator)
									isNotValid = UcmdbServiceProvider
									.getInstance()
									.getPhysicalConfigurationService().getBoardByKey(nodeBean, parentValue) == null;
									
								
								else if(valueValidator instanceof NodeInterfaceValueValidator)
								{
									NodeInterfaceBean interfaceBean = UcmdbServiceProvider
											.getInstance()
											.getNodeInterfaceService().getNodeInterfaceByKey(nodeBean, parentValue);
									String interfaceType = ((NodeInterfaceValueValidator) valueValidator).getInterfaceType();
									isNotValid = !(interfaceBean != null && (interfaceType == null || interfaceType.isEmpty()))
									        && !(interfaceBean != null && interfaceType != null && !interfaceType.isEmpty() && interfaceBean.getInterfaceType().toString().equals(interfaceType));
									
								}
								else
									isNotValid = !validator.isValidFormat(parentValue);
								
							}
							if(isNotValid)
								ErrorHandlerService.getInstance().addImportWarn(
								        "Invalid  parameter value [ " + parameterInstance.getParameterValue() + " ] for parameter : " + parameter.getDisplayName()
								                + " for command : " + command.getDisplayName() + " on " + nodeBean.getNodeType().toString() + " : " + nodeBean.getNodeName(),
								        NeTypes.NEConfiguration, Category.NO_PARAMETERS);
						}
					}
				}
			}
			
		}
  }
   public static String getIdStatic() {
		return UUID.randomUUID().toString().replaceAll("-", "").toUpperCase();
	}
}
