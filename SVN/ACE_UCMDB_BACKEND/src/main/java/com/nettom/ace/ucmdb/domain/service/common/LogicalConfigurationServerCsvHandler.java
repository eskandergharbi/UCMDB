package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.NodeType;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.Command;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.CommandInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.CommandInstanceDto;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.OS;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.Parameter;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.ParameterInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.ParameterInstanceDto;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvNetworkElement;
import com.nettom.ace.ucmdb.domain.service.CommandService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class LogicalConfigurationServerCsvHandler extends ServerCsvHandler{

	private CommandService commandService;
	private Set<PossibleNodeType> compatibleTypes;
	private static final Log log = LogFactory.getLog(LogicalConfigurationServerCsvHandler.class);
	private Map<PossibleNodeType, Map<String, NodeType>> nodesByTypeandObjectID;
	private StringBuffer buffer = new StringBuffer();
	private Map<String, List<ComplexCommandInstance>> commandInstanceNyObjectOd;
	private InvNetworkElement invNetworkElement = null;
	private String commandId;
	private Command command;
	
	public LogicalConfigurationServerCsvHandler(Attribute[] attributes, String versionId, String commandId) {
		super(attributes, versionId);
		this.commandId = commandId;
		buffer = new StringBuffer();
		this.commandInstanceNyObjectOd = new HashMap<>();
		command = UcmdbServiceProvider.getInstance().getCommandService().loadById(commandId);
	}
	
	@Override
	public void startDocument() {
		super.startDocument();
		log.info("Start Preperations");
		// Data preparation
		setcompatibleTypes();
		dataPreparation();
		log.info("End Preperations");
	}
	
	@Override
	public void line(String[] _cols, int _lineNumber) {
		super.line(_cols, _lineNumber);

		if (valueTab == null)
			return;
		String objectID = valueTab[0];
		if (objectID == null || objectID.isEmpty()) {
			buffer.append("\nOvject ID  is empty @ line " + _lineNumber);
			return;
		}

		String neType = valueTab[1];
		if (neType == null || neType.isEmpty()) {
			buffer.append("\nNE type  is empty @ line " + _lineNumber);
			return;
		}

		PossibleNodeType type = null;
		try {
			type = PossibleNodeType.valueOfType(neType);
		} catch (Exception e) {
			log.error(e.getMessage());
			buffer.append("\nNE type '" + neType + "' is not valid @ line " + _lineNumber);
			return;
		}

		if (type == null) {
			buffer.append("\nNE type '" + neType + "' is not valid @ line " + _lineNumber);
			return;
		}

		if (!nodesByTypeandObjectID.containsKey(type)) {
			buffer.append("\nNE type '" + neType + "' is supported for logical configurations @ line " + _lineNumber);
			return;
		}

		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
				.findAnyMatching(QInvNetworkElement.invNetworkElement.objectId.eq(objectID)
				.and(QInvNetworkElement.invNetworkElement.nodeType.stringValue().eq(neType)))
				.stream()
				.findFirst().orElse(null);
		
		if (invNetworkElement == null) {
			buffer.append("\nThe node '" + objectID + " of type: '" + neType + "' @ line " + _lineNumber
					+ " does not exist in the network!");
			return;
		}
		
		List<String> b = new ArrayList<>();

	
	    for (int i = 0; i < valueTab.length; i++) {
	        String colValue = valueTab[i] != null ? valueTab[i].trim() : "";
	        b.add(colValue);
	    }

	    if (b.isEmpty() && _cols != null) {
	        for (String s : _cols) {
	            b.add(s != null ? s.trim() : "");
	        }
	    }

	    lineList.add(b);
		
	}

	@Override
	public void endDocument() {
	    try {
	        if (lineList.isEmpty()) return;

	        for (int lineNum = 0; lineNum < lineList.size(); lineNum++) {
	            List<String> line = lineList.get(lineNum);
	            if (line == null || line.size() < 2) continue;

	            String objectID = line.get(0);
	            String neType = line.get(1);

	            InvNetworkElement invNode = UcmdbServiceProvider.getInstance()
	                    .getInvNetworkElementService()
	                    .findAnyMatching(
	                            QInvNetworkElement.invNetworkElement.objectId.eq(objectID)
	                                    .and(QInvNetworkElement.invNetworkElement.nodeType.stringValue().eq(neType))
	                    )
	                    .stream()
	                    .findFirst()
	                    .orElse(null);

	            if (invNode == null) {
	                addError("ucmdb.error.node.notfound", Category.UNKNOWN_CATEGORY,
	                         "Node not found: " + objectID + " type: " + neType + " at line " + (lineNum + 1));
	                continue;
	            }

	            if (commandId == null) continue;

	            Command command = UcmdbServiceProvider.getInstance()
	                    .getCommandService().loadById(commandId);
	            List<Parameter> parameters = UcmdbServiceProvider.getInstance()
	                    .getParameterService()
	                    .findParameterByCommand(commandId);

	            CommandInstanceDto commandInstanceDto = new CommandInstanceDto();
	            commandInstanceDto.setCommandId(command.getId());
	            commandInstanceDto.setCommandName(command.getDisplayName());
	            commandInstanceDto.setInvNetworkElement(invNode);

	            List<ParameterInstance> parameterInstances = new ArrayList<>();
	            List<ParameterInstanceDto> parameterInstanceDtos = new ArrayList<>();

	            for (Parameter parameter : parameters) {
	                int index = parameter.getParamterIndex() + 2;
	                if (index >= line.size()) continue;

	                String value = line.get(index);
	                if (value == null || value.trim().isEmpty()) continue;

	                ParameterInstance pi = new ParameterInstance();
	                pi.setParameter(parameter.getId());
	                pi.setCommandInstance(command.getId());
	                pi.setParameterValue(value.trim());
	                parameterInstances.add(pi);

	                ParameterInstanceDto dto = new ParameterInstanceDto(pi, command, parameter);
	                parameterInstanceDtos.add(dto);
	            }

	            commandInstanceDto.setParameterInstances(parameterInstanceDtos);

	            try {
	                UcmdbServiceProvider.getInstance()
	                        .getCommandInstanceService()
	                        .saveCommandInstances(commandInstanceDto, parameterInstances);
	            } catch (Exception e) {
	                addError("ucmdb.error.save.failed", Category.UNKNOWN_CATEGORY,
	                         "Failed to save CommandInstance for Node " + objectID + " at line " + (lineNum + 1) + ": " + e.getMessage());
	            }
	        }

	        if (getErrorList().size() > 0) {
	            ucmdbErrorImportLineService.saveAll(getErrorList());
	            throw new RuntimeException("Errors occurred during import. See error list.");
	        }

	    } catch (Exception e) {
	        log.error("Error in endDocument", e);
	        addError("ucmdb.exception.logical-configuration.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
	        ucmdbErrorImportLineService.saveAll(getErrorList());
	    }
	}


	public Collection<Command> getCommandByOS(OS os) throws UcmdbException {
        return UcmdbServiceProvider.getInstance().getCommandService().getCommandByOS(os);
    }
	 private Collection<Command> fetchCommandsForNode(InvNetworkElement invNode) {
	        try {
	            return getCommandByOS(getOS(invNode));
	        } catch (UcmdbException e) {
	            e.printStackTrace();
	            return Collections.emptyList();
	        }
	    }

	 private OS getOS(InvNetworkElement nodeBean) {
	        String osType = "any";
	        String neType = null;
	        String neModel = null;
	        String manufacturer = null;
	        if (nodeBean != null) {
	            neType = nodeBean.getNodeType().name();
	            neModel = nodeBean.getModel();
	            manufacturer = nodeBean.getManufacturer() != null ? nodeBean.getManufacturer() : "any";
	        }

	        return new OS(neType, neModel, osType, manufacturer);
	    }
	private class ComplexCommandInstance {
		NodeType node;
		CommandInstance instance;

		ComplexCommandInstance(NodeType node, CommandInstance instance) {
			this.node = node;
			this.instance = instance;
		}
	}
	
	private void setcompatibleTypes() {
		Set<PossibleNodeType> compatableTypes = new HashSet<>();
		compatableTypes.add(PossibleNodeType.MultiTechnologyAccess);
		compatableTypes.add(PossibleNodeType.MDU);
		compatableTypes.add(PossibleNodeType.ONT);
		compatableTypes.add(PossibleNodeType.Router);
		this.compatibleTypes = compatableTypes;
	}

	private void dataPreparation() {
		nodesByTypeandObjectID = new HashMap<>();
		Map<PossibleNodeType, Collection<NodeType>> nodesByType = UcmdbServiceProvider.getInstance()
				.getVersionService().getAllNodeTypes();
		for (PossibleNodeType type : nodesByType.keySet()) {

			if (!nodesByTypeandObjectID.containsKey(type))
				nodesByTypeandObjectID.put(type, new HashMap<>());

			for (NodeType node : nodesByType.get(type)) {
				nodesByTypeandObjectID.get(type).put(node.getId(), node);
				
			}
		}
	}
}
