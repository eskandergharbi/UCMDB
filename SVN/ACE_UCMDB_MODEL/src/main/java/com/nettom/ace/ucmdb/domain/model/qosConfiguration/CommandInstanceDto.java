package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;

public class CommandInstanceDto {
	
	private String id;
	private InvNetworkElement invNetworkElement;
	private String commandName;
	private List<ParameterInstanceDto> parameterInstances = new ArrayList<ParameterInstanceDto>();
	private String commandId;
	private String qosConfigurationItem;
	public CommandInstanceDto() {

	}
	public CommandInstanceDto(String id,InvNetworkElement invNetworkElement, String commandName,
			List<ParameterInstanceDto> parameterInstances,String commandId,String qosConfigurationItem) {
		super();
		this.id = id;
		this.invNetworkElement = invNetworkElement;
		this.commandName = commandName;
		this.parameterInstances = parameterInstances;
		this.commandId = commandId;
		this.qosConfigurationItem = qosConfigurationItem;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public InvNetworkElement getInvNetworkElement() {
		return invNetworkElement;
	}

	public void setInvNetworkElement(InvNetworkElement invNetworkElement) {
		this.invNetworkElement = invNetworkElement;
	}

	public String getCommandName() {
		return commandName;
	}

	public void setCommandName(String commandName) {
		this.commandName = commandName;
	}
	public List<ParameterInstanceDto> getParameterInstances() {
		return parameterInstances;
	}
	public void setParameterInstances(List<ParameterInstanceDto> parameterInstances) {
		this.parameterInstances = parameterInstances;
	}
	public String getCommandId() {
		return commandId;
	}
	public void setCommandId(String commandId) {
		this.commandId = commandId;
	}
	public CommandInstance toCommandInstance() {
		CommandInstance instance=new CommandInstance();
		
		instance.setCommand(getCommandId());
		instance.setId(getId());
	
		return instance;
	}
	public String getQosConfigurationItem() {
		return qosConfigurationItem;
	}
	public void setQosConfigurationItem(String qosConfigurationItem) {
		this.qosConfigurationItem = qosConfigurationItem;
	}

	

}
