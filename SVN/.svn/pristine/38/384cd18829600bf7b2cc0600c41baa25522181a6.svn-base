package com.nettom.ace.ucmdb.ui.form;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.mobinets.nep.client.app.HasLogger;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.Command;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.CommandInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.Parameter;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.ParameterInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationEnums;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationEnums.ParameterType;
import com.nettom.ace.ucmdb.domain.service.ParameterInstanceService;
import com.nettom.ace.ucmdb.domain.service.ParameterService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.componentfactory.multiselect.MultiComboBox;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.HasSize;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;

public class ParameterInstanceValueEditForm implements HasLogger {

	private final ParameterService parameterService;
	private final ParameterInstanceService paramInstanceService;
	private CommandInstance commandInstance;
	private Command command;
	private final VerticalLayout layout;
	private List<ParameterInstance> parameterInstances = new ArrayList<>();
	// small cache to avoid reloading parameters repeatedly
	private static final Map<String, List<Parameter>> parameterCache = new HashMap<>();

	public ParameterInstanceValueEditForm(CommandInstance cmdInstance, Command cmd) {
		this.parameterService = UcmdbServiceProvider.getInstance().getParameterService();
		this.paramInstanceService = UcmdbServiceProvider.getInstance().getParameterInstanceService();
		this.commandInstance = cmdInstance;
		this.command = cmd;
		this.layout = new VerticalLayout();
		this.layout.setSpacing(false);
		this.layout.setMargin(false);
		this.layout.setPadding(true);
		this.layout.setHeight("10%");  
		this.layout.getStyle().set("overflow", "auto"); 
		this.layout.getStyle().set("border", "0.1rem solid var(--lumo-contrast-20pct)").set("border-radius", "0.5rem");
		initializeParameters();
	}

	// Handles loading parameters or parameter instances as needed.
	private void initializeParameters() {
		// Check if CommandInstance already has ParameterInstances
		if (commandInstance == null)
			return;

		List<ParameterInstance> paramInstances = paramInstanceService.findByCommandInstanceId(commandInstance.getId());
		// if not
		if (paramInstances == null || paramInstances.isEmpty()) {
			List<Parameter> parameters = getParametersForCommand(command.getId());

			if (parameters != null && !parameters.isEmpty()) {
				// create ParameterInstances for each Parameter
				paramInstances = createParameterInstances(parameters);
			}
		}
		parameterInstances = paramInstances != null ? paramInstances : new ArrayList<>();
		refreshLayout(parameterInstances);
	}

	private List<Parameter> getParametersForCommand(String commandId) {
		if (parameterCache.containsKey(commandId)) {
			return parameterCache.get(commandId);
		}

		List<Parameter> result = null;
		try {
			result = parameterService.findParameterByCommand(commandId);
			if (result != null) {
				parameterCache.put(commandId, result);
			}
		} catch (Exception e) {
			getLogger().warn("Error while fetching parameters for command ID " + commandId, e);
		}

		return result;
	}

	private List<ParameterInstance> createParameterInstances(List<Parameter> parameters) {
		List<ParameterInstance> paramInstances = new ArrayList<ParameterInstance>();
		for (Parameter param : parameters) {
			ParameterInstance instance = new ParameterInstance();
			instance.setParameter(param.getId());
			paramInstances.add(instance);
		}
		return paramInstances;
	}

	// rebuilds the layout from the parameter instances
	private void refreshLayout(List<ParameterInstance> paramInstances) {
		layout.removeAll();

		if (paramInstances == null) {
			return;
		}

		for (ParameterInstance instance : paramInstances) {
			Component component = getComponent(instance);
			if (component != null) {
				((HasSize) component).setWidthFull();
				layout.add(component);
			}

		}
	}

	// external update of the Command and reloads parameters
	public void setCommand(Command newCommand) {
		if (newCommand == null || newCommand.getId() == null || newCommand.getId().equals(command.getId())) {
			return;
		}

		command = newCommand;
		initializeParameters();
	}

	public VerticalLayout getLayout() {
		return layout;
	}

	private Parameter getParameterById(String parameterId) {
		if (parameterId == null || command == null || command.getId() == null) {
			return null;
		}

		List<Parameter> parameters = getParametersForCommand(command.getId());
		if (parameters == null || parameters.isEmpty()) {
			return null;
		}

		for (Parameter p : parameters) {
			if (parameterId.equals(p.getId())) {
				return p;
			}
		}

		return null;
	}

	// create the appropriate component based on parameter type
	private Component getComponent(ParameterInstance instance) {
		Parameter parameter = getParameterById(instance.getParameter());
		if (parameter == null) {
			return null;
		}

		ParameterType type = parameter.getParameterType();
		switch (type) {

		// either a combo box or a text field
		case string:
			String possible = parameter.getPossibleValues();
			if (possible != null && !possible.isEmpty()) {
				ComboBox<String> combo = new ComboBox<>(parameter.getDisplayName());
				String[] possibleValues = possible.split(QosConfigurationEnums.SPLIT_SEPERATOR);
				combo.setItems(possibleValues);
				combo.setValue(null);
				if (instance.getParameterValue() != null) {
					combo.setValue(instance.getParameterValue());
				}

				combo.addValueChangeListener(e -> instance.setParameterValue(e.getValue()));

				return combo;

			} else {
				TextField textField = new TextField(parameter.getDisplayName());
				textField.setValue(instance.getParameterValue() != null ? instance.getParameterValue() : "");
				textField.addValueChangeListener(e -> instance.setParameterValue(e.getValue()));
				return textField;
			}

			// multi select combo box
		case stringCollection:
			MultiComboBox<String> multiBox = new MultiComboBox<String>(parameter.getDisplayName());
			Set<String> possibleValues = new HashSet<>(Arrays.asList(
			        parameter.getPossibleValues().split(QosConfigurationEnums.SPLIT_SEPERATOR)
			));
			multiBox.setItems(possibleValues);

			if (instance.getParameterValue() != null) {
				Set<String> selected = new HashSet<>(
						Arrays.asList(instance.getParameterValue().split(QosConfigurationEnums.SPLIT_SEPERATOR)));
				multiBox.setValue(selected);
			}

			multiBox.addValueChangeListener(e -> {
				String joined = String.join(QosConfigurationEnums.SPLIT_SEPERATOR, e.getValue());
				instance.setParameterValue(joined);
			});

			return multiBox;

		// normal check box
		case bool:
			Checkbox checkBox = new Checkbox(parameter.getDisplayName());
			checkBox.setValue(Boolean.parseBoolean(instance.getParameterValue()));
			checkBox.addValueChangeListener(e -> instance.setParameterValue(String.valueOf(e.getValue())));
			return checkBox;

		// normal integer field
		case integer:
			IntegerField intField = new IntegerField(parameter.getDisplayName());
			if (parameter.getMinValue() != null)
				intField.setMin(parameter.getMinValue());
			if (parameter.getMaxValue() != null)
				intField.setMax(parameter.getMaxValue());
			try {
				intField.setValue(
						instance.getParameterValue() != null ? Integer.parseInt(instance.getParameterValue()) : null);
			} catch (NumberFormatException ex) {
				intField.setValue(null);
			}
			intField.addValueChangeListener(e -> {
				Integer value = e.getValue();
				if (value != null)
					if (value < intField.getMin())
						value = intField.getMin();
					else if (value > intField.getMax())
						value = intField.getMax();
				instance.setParameterValue(String.valueOf(value));
				intField.setValue(value);
			});

			return intField;

		default:
			return null;
		}
	}

	public List<ParameterInstance> getParameterInstances() {
		return parameterInstances;
	}

	public void setCommandInstance(CommandInstance commandInstance) {
		this.commandInstance = commandInstance;
		initializeParameters();
	}
}
