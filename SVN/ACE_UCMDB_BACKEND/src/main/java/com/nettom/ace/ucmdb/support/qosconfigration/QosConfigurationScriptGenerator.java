package com.nettom.ace.ucmdb.support.qosconfigration;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.model.qosConfiguration.CommandInstanceDto;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.ParameterInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationEnums;

public class QosConfigurationScriptGenerator {

	public static String generateCommandStatement(CommandInstanceDto commandInstanceDto) {
			if (commandInstanceDto != null && commandInstanceDto.getCommandId() != null) {
				String commandId = commandInstanceDto.getCommandId();
				if (commandId.equals(QosConfigurationEnums.COMMAND_KEY_CARCIR))
					return generateCarCirCommandStatement(commandInstanceDto);
				return generateDefaultCommandStatement(commandInstanceDto);
			}
			return "";
		
	}

	private static String generateDefaultCommandStatement(CommandInstanceDto commandInstanceDto){
		
		StringBuffer commandStatement= new StringBuffer();
		List<ParameterInstance> parameterInstances = commandInstanceDto.getParameterInstances().stream()
				.map(el -> el.toParameterInstance()).collect(Collectors.toList());
		if(commandInstanceDto!=null && parameterInstances !=null){
			List<ParameterInstance> params = new ArrayList<>(parameterInstances);
			Collections.sort(params, new Comparator<ParameterInstance>() {

				@Override
				public int compare(ParameterInstance o1, ParameterInstance o2) {
					return o1.getParameterOb().getParamterIndex().compareTo(o2.getParameterOb().getParamterIndex());
				}
			});
			
			for (ParameterInstance instance : params) {
				if(instance.getParameterValue()!=null) 
					commandStatement.append(instance.getFormattedValue()).append(QosConfigurationEnums.DISPLAY_SPACE);
			}
		}
		return commandStatement.toString(); 
		
	}

	private static String generateCarCirCommandStatement(CommandInstanceDto commandInstanceDto){
		
		StringBuffer commandStatement= new StringBuffer();
		List<ParameterInstance> parameterInstances = commandInstanceDto.getParameterInstances().stream()
				.map(el -> el.toParameterInstance()).collect(Collectors.toList());
		HashMap<String, ParameterInstance> groupedParameterById = new HashMap<String, ParameterInstance>();
		if(parameterInstances != null) {
			for (ParameterInstance parameterInstance : parameterInstances) {
				groupedParameterById.put(parameterInstance.getParameter(), parameterInstance);
			}
		}
		if(commandInstanceDto!=null && parameterInstances!=null){
			

			String redStatement= generateCarCirCommandRedStatement(groupedParameterById, QosConfigurationEnums.PARAMETER_KEY_RED_COLOR, QosConfigurationEnums.PARAMETER_KEY_POLICY_RED_CLASS,  QosConfigurationEnums.PARAMETER_KEY_POLICY_RED_TYPE);
			String yellowStatement= generateCarCirCommandRedStatement(groupedParameterById, QosConfigurationEnums.PARAMETER_KEY_POLICY_YELLOW_COLOR, QosConfigurationEnums.PARAMETER_KEY_POLICY_YELLOW_CLASS,  QosConfigurationEnums.PARAMETER_KEY_POLICY_YELLOW_TYPE);
			String greenStatement= generateCarCirCommandRedStatement(groupedParameterById, QosConfigurationEnums.PARAMETER_KEY_GREEN_COLOR, QosConfigurationEnums.PARAMETER_KEY_POLICY_GREEN_CLASS,  QosConfigurationEnums.PARAMETER_KEY_POLICY_GREEN_TYPE);

			if(redStatement!=null) {
				commandStatement.append(redStatement).append(QosConfigurationEnums.DISPLAY_SPACE);
//				commandStatement+=redStatement+QosConfigurationEnums.DISPLAY_SPACE;
			}
			if(yellowStatement!=null) {
				commandStatement.append(yellowStatement).append(QosConfigurationEnums.DISPLAY_SPACE);
//				commandStatement+=yellowStatement+QosConfigurationEnums.DISPLAY_SPACE;
			}
			if(greenStatement!=null) {
				commandStatement.append(greenStatement).append(QosConfigurationEnums.DISPLAY_SPACE);
//				commandStatement+=greenStatement+QosConfigurationEnums.DISPLAY_SPACE;
			}

		}
		
		return commandStatement.toString();
	}
	

	private static String generateCarCirCommandRedStatement(Map<String,ParameterInstance> groupedParameter,String colorKey,String classKey,String typeKey){
		StringBuffer statement=null;
		ParameterInstance classParameter=groupedParameter.get(classKey);
		ParameterInstance colorParameter=groupedParameter.get(colorKey);
		ParameterInstance typeParameter=groupedParameter.get(typeKey);
		if(colorParameter!=null && colorParameter.getFormattedValue().length()>0){
			statement = new StringBuffer();
			statement.append(colorParameter.getFormattedValue()).append(QosConfigurationEnums.DISPLAY_SPACE);
			if(classParameter!=null && classParameter.getFormattedValue().length()>0)
				statement.append(classParameter.getFormattedValue()).append(QosConfigurationEnums.DISPLAY_SPACE);
			if(typeParameter!=null && typeParameter.getFormattedValue().length()>0)
				statement.append(typeParameter.getFormattedValue()).append(QosConfigurationEnums.DISPLAY_SPACE);
			if(classParameter!=null && classParameter.getFormattedValue().length()>0)
				statement.append(classParameter.getFormattedValue()).append(QosConfigurationEnums.DISPLAY_SPACE);
		}
		
		return statement == null ? null : statement.toString();
	}

}