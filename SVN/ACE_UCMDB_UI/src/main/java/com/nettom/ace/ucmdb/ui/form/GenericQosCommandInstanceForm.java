package com.nettom.ace.ucmdb.ui.form;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Vector;

import com.mobinets.nep.client.app.HasLogger;
import com.nettom.ace.ucmdb.domain.exception.ValidationException;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.ManufacturerValue;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.CiscoClassMap;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.CiscoPolicyMap;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.Command;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.CommandInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.HuaweiBehavior;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.HuaweiClassifier;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.HuaweiPolicy;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.ParameterInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationEnums.CiscoDirection;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationEnums.HuaweiDirection;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationEnums.LogicalOperator;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationEnums.Protocol;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationItem;
import com.nettom.ace.ucmdb.domain.model.view.network.qos.InvCiscoClassMap;
import com.nettom.ace.ucmdb.domain.model.view.network.qos.InvCiscoPolicyMap;
import com.nettom.ace.ucmdb.domain.model.view.network.qos.InvHuaweiBehavior;
import com.nettom.ace.ucmdb.domain.model.view.network.qos.InvHuaweiClassifier;
import com.nettom.ace.ucmdb.domain.model.view.network.qos.InvHuaweiPolicy;
import com.nettom.ace.ucmdb.domain.service.CommandInstanceService;
import com.nettom.ace.ucmdb.domain.service.CommandService;
import com.nettom.ace.ucmdb.domain.service.ParameterInstanceService;
import com.nettom.ace.ucmdb.domain.service.QosConfigurationItemService;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.provider.ListDataProvider;

// main purpose of class is to create a command instance for a Huawei classifier
public class GenericQosCommandInstanceForm<T extends NepObject> extends CommonEditForm<T> implements HasLogger {

	/**
	 * 
	 */
	private static final long serialVersionUID = -1774896055054809456L;
	private static final String CLASSIFIER = getTranslation("ucmdb.view.router.edit.qos.os.configuration.classifier");
	private static final String COMMAND = getTranslation("ucmdb.view.router.edit.qos.os.configuration.command");
	private static final String PARAMETERS = getTranslation("ucmdb.view.router.edit.qos.os.configuration.parameters");
	private static final String DESCRIPTION = getTranslation("ucmdb.view.router.edit.qos.os.configuration.description");
	private static final String LOGICAL_OPERATOR = getTranslation(
			"ucmdb.view.router.edit.qos.os.configuration.logical.operator");
	private static final String NAME = getTranslation("ucmdb.view.router.edit.qos.os.configuration.name");
	private static final String BEHAVIOR = getTranslation("ucmdb.view.router.edit.qos.os.configuration.behavior");
	private static final String POLICY = getTranslation("ucmdb.view.router.edit.qos.os.configuration.policy");
	private static final String CLASS_MAP = getTranslation("ucmdb.view.router.edit.qos.os.configuration.class.map");
	private static final String POLICY_MAP = getTranslation("ucmdb.view.router.edit.qos.os.configuration.policy.map");
	private static final String ATTRIBUTES = getTranslation("ucmdb.view.router.edit.qos.os.configuration.attributes");
	private static final String DIRECTION = getTranslation("ucmdb.view.router.edit.qos.os.configuration.direction");
	private static final String PRECEDENCE = getTranslation("ucmdb.view.router.edit.qos.os.configuration.precedence");
	private static final String SHARE_MODE = getTranslation("ucmdb.view.router.edit.qos.os.configuration.share.mode");
	private static final String STATISTICS = getTranslation("ucmdb.view.router.edit.qos.os.configuration.statistics");
	public static final String VALIDATION_NO_NAME_CHOSEN = getTranslation(
			"ucmdb.view.router.edit.qos.os.configuration.validation.no.name.chosen");
	public static final String VALIDATION_NO_LOGICAL_OPERATOR_CHOSEN = getTranslation(
			"ucmdb.view.router.edit.qos.os.configuration.validation.no.logical.operator.chosen");
	public static final String VALIDATION_NO_CLASSIFIER_CHOSEN = getTranslation(
			"ucmdb.view.router.edit.qos.os.configuration.validation.no.classifier.chosen");
	public static final String VALIDATION_NO_BEHAVIOR_CHOSEN = getTranslation(
			"ucmdb.view.router.edit.qos.os.configuration.validation.no.behavior.chosen");
	public static final String VALIDATION_NO_CLASS_MAP_CHOSEN = getTranslation(
			"ucmdb.view.router.edit.qos.os.configuration.validation.no.class.map.chosen");

	private boolean hasNameField = false;
	private boolean hasNameCBox = false;
	private boolean hasDescriptionField = false;
	private boolean hasLogicalOperatorCBox = false;
	private boolean hasCommandsCBox = false;
	private boolean hasAttributesSection = false;
	private boolean hasClassifierCBox = false;
	private boolean hasBehaviorCBox = false;
	private boolean hasClassMapCBox = false;
	private boolean isEditing = false;
	private ComboBox<QosConfigurationItem> qosItemsCBox;
	private TextField nameTextField, descriptionField;
	private ComboBox<LogicalOperator> logicalOperatorCBox;
	private ComboBox<Command> commandsCBox;
	private ParameterInstanceValueEditForm paramInstanceForm;
	private ComboBox<HuaweiClassifier> classifiersCBox;
	private ComboBox<HuaweiBehavior> behaviorsCBox;
	private ComboBox<CiscoClassMap> classMapCBox;
	// attributes section
	private ComboBox<HuaweiDirection> huaweiDirectionCBox;
	private IntegerField precedenceField;
	private Checkbox shareModeCheckBox, statisticsCheckBox;

	private String nodeId;
	private CommandService commandService;
	private CommandInstanceService commandInstanceService;
	private QosConfigurationItemService qosConfigurationItemService;
	private Protocol protocol;
	private ManufacturerValue manufacturer;
	private CommandInstance commandInstance;
	private ParameterInstanceService parameterInstanceService;
	private ComboBox<CiscoDirection> ciscoDirectionCBox;

	public GenericQosCommandInstanceForm(String nodeId, Protocol protocol) {
		this.protocol = protocol;
		resolveDependencies();
		this.nodeId = nodeId;
		commandService = UcmdbServiceProvider.getInstance().getCommandService();
		commandInstanceService = UcmdbServiceProvider.getInstance().getCommandInstanceService();
		parameterInstanceService = UcmdbServiceProvider.getInstance().getParameterInstanceService();
		qosConfigurationItemService = UcmdbServiceProvider.getInstance().getQosConfigurationItemService();
		// which manufacturer
		manufacturer = ManufacturerValue.Huawei;

		if (this.protocol == Protocol.classMap || this.protocol == Protocol.policyMap)
			manufacturer = ManufacturerValue.Cisco;

		// title
		switch (this.protocol) {
		case classifier:
			addSectionTitle(CLASSIFIER);
			break;
		case behavior:
			addSectionTitle(BEHAVIOR);
			break;
		case classMap:
			addSectionTitle(CLASS_MAP);
			break;
		case policy:
			addSectionTitle(POLICY);
			break;
		case policyMap:
			addSectionTitle(POLICY_MAP);
			break;
		default:
			break;
		}

		// description
		if (hasDescriptionField) {
			descriptionField = new TextField(DESCRIPTION);
		}

		// init logical operator CBOX based on which manufacturer
		if (hasLogicalOperatorCBox) {
			logicalOperatorCBox = new ComboBox<LogicalOperator>(LOGICAL_OPERATOR);
			Vector<LogicalOperator> logicalOperators = new Vector<LogicalOperator>();
			logicalOperators.add(LogicalOperator.empty);
			logicalOperators.addAll(LogicalOperator.getLogicalOperatorByManufacturer(manufacturer));
			logicalOperatorCBox.setItems(logicalOperators);
			logicalOperatorCBox.setValue(LogicalOperator.empty);

		}

		// commands combo box
		if (hasCommandsCBox) {
			commandsCBox = new ComboBox<Command>(COMMAND);
			fillCommandCBox();
			commandsCBox.setItemLabelGenerator(command -> command != null ? command.getDisplayName() : "");
			add(commandsCBox);
			paramInstanceForm = new ParameterInstanceValueEditForm(commandInstance, commandsCBox.getValue());
			add(paramInstanceForm.getLayout());
			commandsCBox.addValueChangeListener(event -> {
				paramInstanceForm.setCommand(event.getValue());
			});
		}

		// qos items CBOX
		if (hasNameCBox) {
			qosItemsCBox = new ComboBox<QosConfigurationItem>(NAME);
			fillQosItemsCBox();
			// handling value change
			qosItemsCBox.addValueChangeListener(event -> {
				handleQosItemsCBoxValueChange();
			});
			// label
			qosItemsCBox.setItemLabelGenerator(value -> value != null ? value.getName() : "");
			// allowing custom values
			qosItemsCBox.setAllowCustomValue(true);
			qosItemsCBox.addCustomValueSetListener(event -> {
				String customValue = event.getDetail().trim();
				handleCustomValue(customValue);
			});

		} 
		if (hasNameField) {
			nameTextField = new TextField(NAME);
		}

		if (hasClassifierCBox) {
			classifiersCBox = new ComboBox<HuaweiClassifier>(CLASSIFIER);
			fillClassifierCBox();
		}

		if (hasBehaviorCBox) {
			behaviorsCBox = new ComboBox<HuaweiBehavior>(BEHAVIOR);
			fillBehaviorCBox();
		}

		if (hasClassMapCBox) {
			classMapCBox = new ComboBox<CiscoClassMap>(CLASS_MAP);
			fillClassMapCBox();
		}

		if (hasAttributesSection) {
			if (manufacturer == ManufacturerValue.Huawei) {
				huaweiDirectionCBox = new ComboBox<HuaweiDirection>(DIRECTION);
				huaweiDirectionCBox.setItems(HuaweiDirection.values());
				huaweiDirectionCBox.setValue(HuaweiDirection.inbound);
			} else {
				ciscoDirectionCBox = new ComboBox<CiscoDirection>(DIRECTION);
				ciscoDirectionCBox.setItems(CiscoDirection.values());
				ciscoDirectionCBox.setValue(CiscoDirection.input);
			}
			precedenceField = new IntegerField(PRECEDENCE);
			precedenceField.setMin(1);
			precedenceField.setMax(255);
			precedenceField.setValue(null);
			precedenceField.addValueChangeListener(event -> {
				Integer value = event.getValue();
				if (value != null)
					if (value < precedenceField.getMin())
						value = precedenceField.getMin();
					else if (value > precedenceField.getMax())
						value = precedenceField.getMax();
				precedenceField.setValue(value);
			});
			shareModeCheckBox = new Checkbox(SHARE_MODE);
			statisticsCheckBox = new Checkbox(STATISTICS);
		}

		addFields();
	}

	private void handleCustomValue(String customValue) {
		if (!isEditing) {
			QosConfigurationItem existing = findQosByName(customValue);
			if (existing != null) {
				qosItemsCBox.setValue(existing);
				return;
			}

			QosConfigurationItem newItem = null;
			switch (this.protocol) {
			case classifier:
				newItem = new HuaweiClassifier();
				break;
			case behavior:
				newItem = new HuaweiBehavior();
				break;
			case classMap:
				newItem = new CiscoClassMap();
				break;
			case policy:
				newItem = new HuaweiPolicy();
				break;
			case policyMap:
				newItem = new CiscoPolicyMap();
				break;
			default:
				newItem = new QosConfigurationItem();
				break;
			}
			newItem.setName(customValue);
			qosItemsCBox.setValue(newItem);
		}
	}

	private void resolveDependencies() {
		if (protocol == Protocol.classifier || protocol == Protocol.classMap) {
			hasNameCBox = true;
			hasNameField = true;
			hasDescriptionField = true;
			hasLogicalOperatorCBox = true;
			hasCommandsCBox = true;
		} else if (protocol == Protocol.behavior) {
			hasNameCBox = true;
			hasNameField = true;
			hasDescriptionField = true;
			hasCommandsCBox = true;
		} else if (protocol == Protocol.policy) {
			hasNameField = true;
			hasDescriptionField = true;
			hasAttributesSection = true;
			hasClassifierCBox = true;
			hasBehaviorCBox = true;
		} else if (protocol == Protocol.policyMap) {
			hasNameCBox = true;
			hasNameField = true;
			hasCommandsCBox = true;
			hasClassMapCBox = true;
		}
	}

	private void addFields() {
		if (hasNameCBox) {
			add(qosItemsCBox);
			add(nameTextField);
		} else if (hasNameField)
			add(nameTextField);

		if (hasDescriptionField)
			add(descriptionField);
		if (hasLogicalOperatorCBox)
			add(logicalOperatorCBox);

		if (hasClassifierCBox)
			add(classifiersCBox);

		if (hasBehaviorCBox)
			add(behaviorsCBox);

		if (hasClassMapCBox)
			add(classMapCBox);

		if (hasCommandsCBox) {
			add(commandsCBox);
			addSectionTitle(PARAMETERS);
			add(paramInstanceForm.getLayout());
		}

		if (hasAttributesSection) {
			addSectionTitle(ATTRIBUTES);
			if (manufacturer == ManufacturerValue.Cisco)
				add(ciscoDirectionCBox);
			else
				add(huaweiDirectionCBox);
			HorizontalLayout layout = new HorizontalLayout(shareModeCheckBox, statisticsCheckBox);
			layout.setMargin(false);
			layout.setPadding(false);
			add(precedenceField, layout);
		}
	}

	private void addSectionTitle(String title) {
		H3 sectionTitle = new H3(title);
		sectionTitle.getStyle().set("margin-top", "0.25em").set("margin-bottom", "0.1em");
		Hr divider = new Hr();
		add(sectionTitle, divider);
		setColspan(sectionTitle, 2);
		setColspan(divider, 2);
	}

	private Command findCommandByDisplayName(String name) {
		if (name == null || name.isEmpty())
			return null;
		@SuppressWarnings("unchecked")
		ListDataProvider<Command> dataProvider = (ListDataProvider<Command>) commandsCBox.getDataProvider();
		return dataProvider.getItems().stream().filter(item -> name.equalsIgnoreCase(item.getDisplayName())).findFirst()
				.orElse(null);
	}

	private QosConfigurationItem findQosByName(String name) {
		if (name == null || name.isEmpty())
			return null;
		@SuppressWarnings("unchecked")
		ListDataProvider<QosConfigurationItem> dataProvider = (ListDataProvider<QosConfigurationItem>) qosItemsCBox
				.getDataProvider();

		return dataProvider.getItems().stream().filter(item -> name.equalsIgnoreCase(item.getName())).findFirst()
				.orElse(null);
	}
	
	private CiscoClassMap findClassMapByName(String name) {
		if (name == null || name.isEmpty())
			return null;
		@SuppressWarnings("unchecked")
		ListDataProvider<CiscoClassMap> dataProvider = (ListDataProvider<CiscoClassMap>) classMapCBox
				.getDataProvider();

		return dataProvider.getItems().stream().filter(item -> name.equalsIgnoreCase(item.getName())).findFirst()
				.orElse(null);
	}
	
	private HuaweiClassifier findClassifierByName(String name) {
		if (name == null || name.isEmpty())
			return null;
		@SuppressWarnings("unchecked")
		ListDataProvider<HuaweiClassifier> dataProvider = (ListDataProvider<HuaweiClassifier>) classifiersCBox
				.getDataProvider();

		return dataProvider.getItems().stream().filter(item -> name.equalsIgnoreCase(item.getName())).findFirst()
				.orElse(null);
	}
	
	private HuaweiBehavior findBehaviorByName(String name) {
		if (name == null || name.isEmpty())
			return null;
		@SuppressWarnings("unchecked")
		ListDataProvider<HuaweiBehavior> dataProvider = (ListDataProvider<HuaweiBehavior>) behaviorsCBox
				.getDataProvider();

		return dataProvider.getItems().stream().filter(item -> name.equalsIgnoreCase(item.getName())).findFirst()
				.orElse(null);
	}

	private void handleQosItemsCBoxValueChange() {
		QosConfigurationItem selected = qosItemsCBox.getValue();
		if (selected == null)
			return;

		nameTextField.setValue(selected.getName() != null ? selected.getName() : "");
		 
		if (hasDescriptionField) {
			descriptionField.clear();
			if (selected.getDescription() != null)
				descriptionField.setValue(selected.getDescription());
		}

		if (hasLogicalOperatorCBox) {
			logicalOperatorCBox.setValue(LogicalOperator.empty);
			LogicalOperator op = LogicalOperator.empty;
			if (selected instanceof HuaweiClassifier)
				op = ((HuaweiClassifier) selected).getLogicalOperator();
			else if (selected instanceof CiscoClassMap)
				op = ((CiscoClassMap) selected).getLogicalOperator();

			if (op != null)
				logicalOperatorCBox.setValue(op);
		}

	}

	private void fillCommandCBox() {
		try {
			List<Command> commands = commandService.getByProtocol(protocol);
			commandsCBox.setItems(commands);
			if (!commands.isEmpty())
				commandsCBox.setValue(commands.get(0));
		} catch (Exception e) {
			getLogger().warn("Error Fetching Commands", e);
		}
	}

	private void fillClassifierCBox() {
		try {
			Collection<HuaweiClassifier> items = qosConfigurationItemService
					.getHuaweiClassifiersByVerionIdAndNodeId(getSelectedVersionId(), nodeId);
			if (items != null)
				classifiersCBox.setItems(items);
		} catch (Exception e) {
			getLogger().warn("Error Fetching Qos Config Items", e);
		}
	}

	private void fillBehaviorCBox() {
		try {
			Collection<HuaweiBehavior> items = qosConfigurationItemService
					.getHuaweiBehaviorsByVersionIdAndNodeId(getSelectedVersionId(), nodeId);
			if (items != null)
				behaviorsCBox.setItems(items);
		} catch (Exception e) {
			getLogger().warn("Error Fetching Qos Config Items", e);
		}
	}

	private void fillClassMapCBox() {
		try {
			Collection<CiscoClassMap> items = qosConfigurationItemService
					.getCiscoClassMapsByVersionIdAndNodeId(getSelectedVersionId(), nodeId);
			if (items != null)
				classMapCBox.setItems(items);
		} catch (Exception e) {
			getLogger().warn("Error Fetching Qos Config Items", e);
		}
	}

	private void fillQosItemsCBox() {
		try {
			Collection<? extends QosConfigurationItem> items = null;

			switch (protocol) {
			case classifier:
				items = qosConfigurationItemService.getHuaweiClassifiersByVerionIdAndNodeId(getSelectedVersionId(),
						nodeId);
				break;
			case behavior:
				items = qosConfigurationItemService.getHuaweiBehaviorsByVersionIdAndNodeId(getSelectedVersionId(),
						nodeId);
				break;
			case classMap:
				items = qosConfigurationItemService.getCiscoClassMapsByVersionIdAndNodeId(getSelectedVersionId(),
						nodeId);
				break;
			case policyMap:
				items = qosConfigurationItemService.getCiscoPolicyMapsByVersionIdAndNodeId(getSelectedVersionId(),
						nodeId);
				break;
			default:
				items = new ArrayList<QosConfigurationItem>();
			}
			qosItemsCBox.setItems(new ArrayList<QosConfigurationItem>(items));
		} catch (Exception e) {
			getLogger().warn("Error Fetching Qos Config Items", e);
		}
	}

	public void save() {
		try {
			validate();
			// save first the selected Qos Config Item
			QosConfigurationItem selectedQos = null;
			if (hasNameCBox) {
				selectedQos = qosItemsCBox.getValue();
				String name = nameTextField.getValue().trim();
				selectedQos.setName(name);
			}	
			else if (hasNameField) {
				selectedQos = new HuaweiPolicy();
				selectedQos.setName(nameTextField.getValue());
			}

			if (hasDescriptionField)
				selectedQos.setDescription(descriptionField.getValue());

			selectedQos.setNepType(PossibleNodeType.Router.toString());
			selectedQos.setNeId(nodeId);
			selectedQos.setVersionId(getSelectedVersionId());

			switch (protocol) {
			case classifier:
				HuaweiClassifier classifier = (HuaweiClassifier) selectedQos;
				LogicalOperator op = logicalOperatorCBox.getValue();
				classifier.setLogicalOperator(op);
				selectedQos = qosConfigurationItemService.saveQosConfigurationItem(classifier);
				break;

			case behavior:
				HuaweiBehavior behavior = (HuaweiBehavior) selectedQos;
				selectedQos = qosConfigurationItemService.saveQosConfigurationItem(behavior);
				break;

			case classMap:
				CiscoClassMap classMap = (CiscoClassMap) selectedQos;
				op = logicalOperatorCBox.getValue();
				classMap.setLogicalOperator(op);
				selectedQos = qosConfigurationItemService.saveQosConfigurationItem(classMap);
				break;

			case policy:
				HuaweiPolicy policy = (HuaweiPolicy) selectedQos;
				policy.setDirection(huaweiDirectionCBox.getValue());
				policy.setPrecendence(precedenceField.getValue());
				policy.setShareMode(shareModeCheckBox.getValue());
				policy.setStatistics(statisticsCheckBox.getValue());
				policy.setHuaweiBehavior(behaviorsCBox.getValue().getId());
				policy.setHuaweiClassifier(classifiersCBox.getValue().getId());
				selectedQos = qosConfigurationItemService.saveQosConfigurationItem(policy);
				break;

			case policyMap:
				CiscoPolicyMap policyMap = (CiscoPolicyMap) selectedQos;
				policyMap.setClassMap(classMapCBox.getValue().getId());
				selectedQos = qosConfigurationItemService.saveQosConfigurationItem(policyMap);
				break;

			default:
				throw new IllegalStateException("Unsupported protocol: " + protocol);
			}

			if (!isEditing) {
				updateQosItemsCBox(true, selectedQos);
				if (hasCommandsCBox)
					commandInstance.setCommand(commandsCBox.getValue().getId());
				commandInstance.setQosConfigurationItem(selectedQos.getId());
				commandInstance = commandInstanceService.saveCommandInstance(commandInstance);
			}

			if (hasCommandsCBox) {
				List<ParameterInstance> instances = paramInstanceForm.getParameterInstances();
				for (ParameterInstance instance : instances) {
					instance.setCommandInstance(commandInstance.getId());
				}
				parameterInstanceService.saveInstances(instances);
			}
			NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully", 3000);
		} catch (Exception e) {
			getLogger().warn("Error While Saving In Huawei Behavior Process", e);
			NotificationManager.autoCloseableErrorNotification("Error " + e.getMessage() != null ? e.getMessage() : "",
					5000);
			throw new ValidationException(e);
		}
	}

	
	// TODO: assign values to classifier, classmap and behavior CBoxes
	public void assignCmdInstance(NepObject item) {
		initializeFieldsValues();
		String commandName = null, qosName = null;
		String classMapName = null, classifierName = null, behaviorName = null;
		commandInstance = null;
		isEditing = true;
		
		// getting necessary info based on which qos config item we have
		if (item instanceof InvHuaweiClassifier) {
			commandName = ((InvHuaweiClassifier) item).getCommandName();
			qosName = ((InvHuaweiClassifier) item).getName();
		} else if (item instanceof InvHuaweiBehavior) {
			commandName = ((InvHuaweiBehavior) item).getCommandName();
			qosName = ((InvHuaweiBehavior) item).getName();
		} else if (item instanceof InvCiscoClassMap) {
			commandName = ((InvCiscoClassMap) item).getCommandName();
			qosName = ((InvCiscoClassMap) item).getClassMapName();
		} else if (item instanceof InvCiscoPolicyMap) {
			commandName = ((InvCiscoPolicyMap) item).getCommandName();
			qosName = ((InvCiscoPolicyMap) item).getPolicyMapName();
			classMapName = ((InvCiscoPolicyMap) item).getClassMapName();
		} else if (item instanceof InvHuaweiPolicy) {
			InvHuaweiPolicy policy = (InvHuaweiPolicy) item;
			qosName = policy.getName();
			classifierName = policy.getHuaweiClassifier();
			behaviorName = policy.getHuaweiBehavior();
			shareModeCheckBox.setValue(policy.getShareMode());
			statisticsCheckBox.setValue(policy.getStatistics());
			if (policy.getDirection() != null)
				huaweiDirectionCBox.setValue(policy.getDirection());
			precedenceField.setValue(policy.getPrecendence());
			if(policy.getDescription() != null)
				descriptionField.setValue(policy.getDescription());
		}

		// are we editing or nah
		Command command = null;
		if (commandName != null) {
			command = findCommandByDisplayName(commandName);
			commandsCBox.setValue(command);
		}

		if (command == null)
			command = new Command();

		if (item != null && item.getId() != null) {
			commandInstance = commandInstanceService.findCommandInstance(command.getId(), item.getId());
		
			// setting the value of nameCBox and name field
			if (hasNameCBox) {
				QosConfigurationItem qosItem = findQosByName(qosName);
				qosItemsCBox.setValue(qosItem);

			}
			if (hasNameField) {
				if (qosName != null)
					nameTextField.setValue(qosName);
			}
		}

		// we create a new command instance
		if (commandInstance == null) {
			commandInstance = new CommandInstance();
			isEditing = false;
		}

		// update the param instance form according to the command instance
		if (hasCommandsCBox)
			paramInstanceForm.setCommandInstance(commandInstance);
		
		// update classifier CBox 
		if(hasClassifierCBox && classifierName != null) {
			HuaweiClassifier classifier = findClassifierByName(classifierName);
			if(classifier != null)
				classifiersCBox.setValue(classifier);
			
		}
		// update behavior CBox
		if(hasBehaviorCBox && behaviorName != null) {
			HuaweiBehavior behavior = findBehaviorByName(behaviorName);
			if(behavior != null)
				behaviorsCBox.setValue(behavior);
			
		}
		// update classMap CBox
		if(hasClassMapCBox && classMapName != null) {
			CiscoClassMap classMap = findClassMapByName(classMapName);
			if(classMap != null)
				classMapCBox.setValue(classMap);
			
		}
		initFieldsBehavior();
	}

	// we are not allowed to change commands if we are editing
	private void initFieldsBehavior() {
		if (hasCommandsCBox)
			commandsCBox.setReadOnly(isEditing);

		if (hasNameField) {
			nameTextField.setVisible(!hasNameCBox || isEditing);
			nameTextField.setEnabled(!hasNameCBox || isEditing);
		}

		if (hasNameCBox) {
			qosItemsCBox.setVisible(!isEditing);
			qosItemsCBox.setEnabled(!isEditing);
		}
	}

	private void validate() throws ValidationException {
		if (hasNameCBox) {
			QosConfigurationItem selectedQos = qosItemsCBox.getValue();
			String name = nameTextField.getValue();
			if (selectedQos == null || name == null || name.isEmpty())
				throw new ValidationException(VALIDATION_NO_NAME_CHOSEN);
			QosConfigurationItem existing = findQosByName(name);
			if(existing != null) {
				if(!existing.getName().equals(selectedQos.getName()) && existing.getName().equals(name))
					throw new ValidationException("Name Already Taken");
			}
		} else if (hasNameField) {
			String name = nameTextField.getValue();
			if (name == null || name.isEmpty())
				throw new ValidationException(VALIDATION_NO_NAME_CHOSEN);
		}
		if (hasLogicalOperatorCBox) {
			LogicalOperator op = logicalOperatorCBox.getValue();
			if (op == null)
				throw new ValidationException(VALIDATION_NO_LOGICAL_OPERATOR_CHOSEN);
		}

		if (hasClassifierCBox) {
			HuaweiClassifier classifier = classifiersCBox.getValue();
			if (classifier == null)
				throw new ValidationException(VALIDATION_NO_CLASSIFIER_CHOSEN);
		}

		if (hasBehaviorCBox) {
			HuaweiBehavior behavior = behaviorsCBox.getValue();
			if (behavior == null)
				throw new ValidationException(VALIDATION_NO_BEHAVIOR_CHOSEN);
		}

		if (hasClassMapCBox) {
			CiscoClassMap behavior = classMapCBox.getValue();
			if (behavior == null)
				throw new ValidationException(VALIDATION_NO_CLASS_MAP_CHOSEN);
		}
	}

	public void updateQosItemsCBox(boolean isAdded, QosConfigurationItem item) {
		if (!hasNameCBox)
			return;
		@SuppressWarnings("unchecked")
		ListDataProvider<QosConfigurationItem> dataProvider = (ListDataProvider<QosConfigurationItem>) qosItemsCBox
				.getDataProvider();
		Collection<QosConfigurationItem> items = dataProvider.getItems();
		QosConfigurationItem existing = items.stream()
		        .filter(i -> i.getId() != null && i.getId().equals(item.getId()))
		        .findFirst()
		        .orElse(null);
		// if is added we add it, if not then we delete it
		if (isAdded) {
	        if (existing != null) {
	        	// remove old reference
	            items.remove(existing);
	        }
	        items.add(item);
		}
		else
			items.remove(item);

		qosItemsCBox.setItems(items);
	}
	
	private void initializeFieldsValues() {
	    // Text fields
	    if (hasNameField) nameTextField.clear();
	    if (hasDescriptionField) descriptionField.clear();

	    // ComboBoxes
	    if (hasNameCBox) qosItemsCBox.clear();;
	    if (hasClassifierCBox) classifiersCBox.clear();
	    if (hasBehaviorCBox) behaviorsCBox.clear();
	    if (hasClassMapCBox) classMapCBox.clear();

	    // Logical operator: reset to empty instead of null
	    if (hasLogicalOperatorCBox) logicalOperatorCBox.setValue(LogicalOperator.empty);

	    // Attributes section
	    if (hasAttributesSection) {
	        if (manufacturer == ManufacturerValue.Huawei) huaweiDirectionCBox.setValue(HuaweiDirection.inbound);
	        else if (manufacturer == ManufacturerValue.Cisco) ciscoDirectionCBox.setValue(CiscoDirection.input);

	        precedenceField.setValue(null);
	        shareModeCheckBox.setValue(false);
	        statisticsCheckBox.setValue(false);
	    }
	}
}
