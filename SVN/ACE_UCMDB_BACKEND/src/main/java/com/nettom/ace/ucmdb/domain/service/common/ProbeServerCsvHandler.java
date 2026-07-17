package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.Command;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.CommandInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.CommandInstanceDto;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.Parameter;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.ParameterInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.ParameterInstanceDto;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QParameter;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvNetworkElement;
import com.nettom.ace.ucmdb.domain.service.CommandInstanceService;
import com.nettom.ace.ucmdb.domain.service.CommandService;
import com.nettom.ace.ucmdb.domain.service.ParameterService;
import com.nettom.ace.ucmdb.support.qosconfigration.NEConfigurationItemValidationResult;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class ProbeServerCsvHandler extends ServerCsvHandler {

	Command command;
	Map<InvNode, Collection<CommandInstance>> commandInstancesByRouter;
	InvNode telNode;
	NEConfigurationItemValidationResult result;

	private ParameterService parameterService;
	private CommandService commandService;
	private CommandInstanceService commandInstanceService;

	public ProbeServerCsvHandler(Attribute[] attributes, String versionId, ParameterService parameterService,
			CommandService commandService, CommandInstanceService commandInstanceService) {
		super(attributes, versionId);

		this.parameterService = parameterService;
		this.commandService = commandService;
		this.commandInstanceService = commandInstanceService;

		command = commandService.loadById("PROBE");
		commandInstancesByRouter = new HashMap<>();

	}

	public void line(String[] _cols, int _lineNumber) {
		super.line(_cols, _lineNumber);
		if (valueTab != null) {
			try {
				CommandInstance commandInstance = getCommandsToApply(valueTab, command);
				String routerId = valueTab[0];
				String probeId = valueTab[1];
				// Check attributes
				if (routerId == null || routerId.isEmpty()) {
					addError("ucmdb.exception.probe.fill.router.id", Category.MISSING_DATA, _lineNumber, routerId);
					return;
				} else {
					if (versionService.findByVersionIdAndObjectIdOrName(versionId, routerId) == null) {
						addError("ucmdb.exception.probe.router.id.should.be", Category.MISSING_DATA, _lineNumber,
								routerId);
						return;
					} else
						telNode = versionService.findByVersionIdAndObjectIdOrName(versionId, routerId);
				}
				if (probeId == null || probeId.isEmpty()) {
					addError("ucmdb.exception.probe.fill.prob.id", Category.MISSING_DATA, _lineNumber, routerId);
					return;
				}

				if (!commandInstancesByRouter.containsKey(telNode))
					commandInstancesByRouter.put(telNode, new ArrayList<>());

				commandInstancesByRouter.get(telNode).add(commandInstance);

			} catch (Exception e) {
				getLogger().error("Error in line " + _lineNumber, e);
			}
		}
	}

	@Override
	public void endDocument() {
		InvNetworkElement invNode = null;

		if (telNode != null)
			invNode = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
					.findAnyMatching(QInvNetworkElement.invNetworkElement.objectId.eq(telNode.getObjectId())
							.and(QInvNetworkElement.invNetworkElement.nodeType.eq(telNode.getNodeType())))
					.stream().findFirst().orElse(null);

		List<ParameterInstanceDto> parameterInstanceDtos = new ArrayList<>();
		List<ParameterInstance> parameterInstances = new ArrayList<>();
		
		CommandInstanceDto commandInstanceDto = new CommandInstanceDto();
		commandInstanceDto.setCommandId(command.getId());
		commandInstanceDto.setCommandName(command.getDisplayName());
		commandInstanceDto.setInvNetworkElement(invNode);

		for (Parameter parameter : parameterService.findAnyMatching(QParameter.parameter.command.eq(command.getId()))) {
			String value = valueTab[parameter.getParamterIndex() + 1];

			if (!value.isEmpty()) {
				ParameterInstance parameterInstance = new ParameterInstance();
				parameterInstance.setParameter(parameter.getId());
				parameterInstance.setCommandInstance(commandInstanceDto.getId());
				parameterInstance.setParameterValue(value.toString());
				
				parameterInstances.add(parameterInstance);
				parameterInstanceDtos.add(parameterInstance.toParameterInstanceDto());
//				instance.getParameterInstances().add(parameterInstance);
			}
		}
		commandInstanceDto.setParameterInstances(parameterInstanceDtos);

		commandInstancesByRouter.entrySet().stream().forEach(e -> {
			for (CommandInstance instance : e.getValue()) {
				try {
					commandInstanceService.saveCommandInstances(commandInstanceDto, parameterInstances);
				} catch (UcmdbException e1) {
					e1.printStackTrace();
				}
			}
		});

		if (result.getErrors() != null && !result.getErrors().isEmpty())
			result.getErrors().forEach(error -> addError(error.getMessage(), NeTypes.GlobalValidationError,
					new Category("Error While saving command instance for Probe")));

		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

	private CommandInstance getCommandsToApply(String[] rowData, Command command) {
		CommandInstance instance = new CommandInstance();
		instance.setCommand(command.getId());

		for (Parameter parameter : parameterService.findAnyMatching(QParameter.parameter.command.eq(command.getId()))) {
			String value = rowData[parameter.getParamterIndex() + 1];

			if (!value.isEmpty()) {
				ParameterInstance parameterInstance = new ParameterInstance();
				parameterInstance.setParameter(parameter.getId());
				parameterInstance.setCommandInstance(instance.getId());
				parameterInstance.setParameterValue(value.toString());
//				instance.getParameterInstances().add(parameterInstance);
			}
		}

		return instance;
	}
}