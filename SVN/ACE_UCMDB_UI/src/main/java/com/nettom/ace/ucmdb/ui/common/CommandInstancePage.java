package com.nettom.ace.ucmdb.ui.common;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.stream.Collectors;

import com.mobinets.nep.client.app.HasLogger;
import com.mobinets.nep.model.qosConfiguration.BoardValueValidator;
import com.mobinets.nep.model.qosConfiguration.ConstantValueValidator;
import com.mobinets.nep.model.qosConfiguration.IntegerValueValidator;
import com.mobinets.nep.model.qosConfiguration.NodeInterfaceValueValidator;
import com.mobinets.nep.model.qosConfiguration.Pointer;
import com.mobinets.nep.model.qosConfiguration.RegexValidator;
import com.mobinets.nep.model.qosConfiguration.ValueValidator;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.Command;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.CommandInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.CommandInstanceDto;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.Parameter;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.ParameterDescriptor;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.ParameterInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.ParameterInstanceDto;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QCommand;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QCommandInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QParameter;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QParameterInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QQosConfigurationItem;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvBoard;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.QInvBoard;
import com.nettom.ace.ucmdb.domain.utils.SerializationUtils;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.dm.ui.DMConstants;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.DialogUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.AbstractField;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.ValidationException;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.RouterLayout;

public class CommandInstancePage extends VerticalLayout implements BeforeEnterObserver, RouterLayout, HasLogger{

    private static final long serialVersionUID = 835818543643170934L;

    public static final String DELETE_ITEM = getTranslation("ucmdb.view.delete.item");
    public static final String EDIT_ELEMENT = getTranslation("ucmdb.view.edit-item");
    public static final String CANCEL_BTN = getTranslation("ucmdb.ui.page.button.cancel");
    public static final String SAVE_BTN = getTranslation("ucmdb.ui.page.button.save");
    private static final String ADD_NEW = getTranslation("ucmdb.ui.page.add.new");
    private static final String EDIT = getTranslation("ucmdb.ui.page.edit");
    
    private String objectId;
    private String commandName;
    private PossibleNodeType nodeType;
    private Grid<CommandInstance> commandInstanceGrid;
    private final static String EMPTY = "";

	

	
    private HashMap<ParameterInstance, Binder<ParameterInstance>> binderParameterInstanceMaps;

    private Button addCommandInstance;
    private String delete_permission;
    private String edit_permission;
    private List<Parameter> parameters = new ArrayList<>();
    private FormLayout elementPropertiesformLayout = null;
    private H3 title = new H3();
    private  Command command;
    private InvNetworkElement invNetworkElement = null;
    private CommandInstance editedElement;
    private String url;
    private Map<String, Parameter> parametersMap=new HashMap<String, Parameter>();
   
    public CommandInstancePage(String objectId, String commandName, PossibleNodeType possibleNodeType) {
        this.objectId = objectId;
        this.commandName = commandName;
        this.nodeType = possibleNodeType;
        this.command = findCommand(commandName);
        
        if(command != null) {
        	parameters = UcmdbServiceProvider.getInstance()
                    .getParameterService()
                    .findAnyMatching(QParameter.parameter.command.eq(command.getId()));
            parametersMap=parameters.stream().collect(Collectors.toMap(Parameter::getId, Function.identity())) ;

        }
        delete_permission = UcmdbActionConst.getElementAdditionalInformationPermission(possibleNodeType).get("delete");
        edit_permission = UcmdbActionConst.getElementAdditionalInformationPermission(possibleNodeType).get("update");

        this.commandInstanceGrid = new Grid<>(CommandInstance.class);
        binderParameterInstanceMaps = new HashMap<>();
        url = UcmdbServices.getInstance().getVersionService().getElementPrefixUrl(possibleNodeType);

        setWidthFull();
        commandInstanceGrid.setSizeFull();
        setHeightFull();
        initData();

        addCommandInstance = new Button(DMConstants.COMMAND_INSTANCE);
        addCommandInstance.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        addCommandInstance.addClickListener(event -> addNewCommandInstance());

        addCommandInstance.setClassName("addCommandInstance-ucmdb-command-instance-page");
        addCommandInstance.getStyle().set("margin-top", "0px");
        setClassName("CommandInstancePage-ucmdb-command-instance-page");
        HorizontalLayout buttonLayout = new HorizontalLayout();
        buttonLayout.setSpacing(false);
        buttonLayout.setPadding(false);
        buttonLayout.setWidthFull();
        buttonLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        buttonLayout.add(addCommandInstance);

        VerticalLayout gridWithButtonLayout = new VerticalLayout();
        gridWithButtonLayout.setWidthFull();
        gridWithButtonLayout.setPadding(false);
        gridWithButtonLayout.setSpacing(false);
        gridWithButtonLayout.getStyle().set("margin-top", "0px");
        gridWithButtonLayout.add(buttonLayout, commandInstanceGrid);

        VerticalLayout mainLayout = new VerticalLayout();
        mainLayout.setSizeFull();
        mainLayout.setSpacing(false);
        mainLayout.setPadding(false);
        mainLayout.getStyle().set("margin-top", "0px");
        mainLayout.add(gridWithButtonLayout);
        mainLayout.setFlexGrow(1, gridWithButtonLayout);
       

        add(mainLayout);
    }

        
    private void initData() {
        
        if (objectId == null || nodeType == null) {
            throw new RuntimeException("Error: objectId or nodeType is null. Unable to initialize data.");
        }

        invNetworkElement = UcmdbServiceProvider.getInstance()
                .getInvNetworkElementService()
                .findByObjectIdAndNodeType(objectId, nodeType, UcmdbConstantUtils.getSelectedVersionId());
        
        if (invNetworkElement == null) {
            throw new RuntimeException("Error: invNetworkElement is null for objectId=" + objectId + ", nodeType=" + nodeType);
        }

        if (command == null) {
            Notification.show("Unknown command: " + commandName);
            return;
        }

        List<CommandInstance> commandInstances = UcmdbServiceProvider.getInstance()
                .getCommandInstanceService()
                .findCommandInstances(
                        command.getId(),
                        invNetworkElement.getId(),
                        invNetworkElement.getNodeType(),
                        invNetworkElement.getVersionId()
                );

        if (commandInstances == null) {
            commandInstances = Collections.emptyList();
        }

        updateGridColumns(command, commandInstances);
    }
    private Command findCommand(String commandName) {
       
        Command command = UcmdbServiceProvider.getInstance()
                .getCommandService()
                .findAnyMatching(QCommand.command.displayName.eq(commandName))
                .stream()
                .findAny()
                .orElse(null);
        
        
        if (command == null) {
            command = UcmdbServiceProvider.getInstance()
                    .getCommandService()
                    .findAll()
                    .stream()
                    .filter(c -> c.getDisplayName().equalsIgnoreCase(commandName))
                    .findFirst()
                    .orElse(null);
        }
        
        return command;
    }
    @Override
    public void beforeEnter(BeforeEnterEvent event) {
        // TODO Auto-generated method stub
    }

    
    public void updateGridColumns(Command command, List<CommandInstance> commandInstances) {
        List<Parameter> parameters = UcmdbServiceProvider.getInstance()
                .getParameterService()
                .findAnyMatching(QParameter.parameter.command.eq(command.getId()));
        commandInstanceGrid.removeAllColumns();

        commandInstanceGrid.addComponentColumn(commandInstance -> {
            IronIcon trashIcon = new IronIcon("vaadin", "trash");
            Button deleteButton = new Button(trashIcon);
            deleteButton.addThemeVariants(ButtonVariant.LUMO_ERROR, ButtonVariant.LUMO_TERTIARY_INLINE,
                    ButtonVariant.LUMO_SMALL);
            deleteButton.getElement().setAttribute("title", DELETE_ITEM);

            if (!SecurityUtils.isAccessGranted(delete_permission))
                deleteButton.setEnabled(false);
            else
                deleteButton.setEnabled(true);

            IronIcon eyeIcon = new IronIcon("vaadin", "edit");
            Button editButton = new Button(eyeIcon);
            editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
                    ButtonVariant.LUMO_LARGE);
            editButton.getElement().setAttribute("title", EDIT_ELEMENT);

            if (!SecurityUtils.isAccessGranted(edit_permission))
                editButton.setEnabled(false);
            else
                editButton.setEnabled(true);

            HorizontalLayout buttonsLayout = new HorizontalLayout(editButton, deleteButton);
            buttonsLayout.setSpacing(false);
            buttonsLayout.setPadding(false);
            buttonsLayout.setMargin(false);
            buttonsLayout.setClassName("buttonsLayout-ucmdb-command-instance-page");

            editButton.setClassName("editButton-ucmdb-command-instance-page");
            deleteButton.setClassName("deleteButton-ucmdb-command-instance-page");

            editButton.addClickListener(event -> editCommandInstance(commandInstance));

            deleteButton.addClickListener(event -> {
                DialogUtils.createConfirmDialog(
                    "Confirm Delete", 
                    "Are you sure you want to delete this command instance?", 
                    "Delete", 
                    confirmEvent -> removeCommandInstance(commandInstance, commandName, invNetworkElement), 
                    cancelEvent -> {}
                );
            });

            return buttonsLayout;
        }).setFlexGrow(0);

 
        Map<String, List<ParameterInstance>> parameterInstancesByCommandInstanceId = new HashMap<>();
        for (CommandInstance commandInstance : commandInstances) {
            List<ParameterInstance> parameterInstances = UcmdbServiceProvider.getInstance()
                    .getParameterInstanceService()
                    .findAnyMatching(QParameterInstance.parameterInstance.commandInstance.eq(commandInstance.getId()));
            parameterInstancesByCommandInstanceId.put(commandInstance.getId(), parameterInstances);
        }

      
        parameters.forEach(parameter -> 
            commandInstanceGrid.addColumn(ci -> {
                List<ParameterInstance> instances = parameterInstancesByCommandInstanceId.get(ci.getId());
                
                if (instances == null || instances.isEmpty()) {
                    return EMPTY;
                }
                List<String> parameterValue = instances.stream()
                    .filter(paramInstance -> paramInstance.getParameter() != null && paramInstance.getParameter().equals(parameter.getId()))
                    .map(ParameterInstance::getParameterValue)
                    .collect(Collectors.toList());
                if(parameterValue.size() > 0) return parameterValue.get(0);
                return EMPTY;
            }).setHeader(parameter.getDisplayName())
        );

        commandInstanceGrid.setItems(commandInstances);
    }


    private void editCommandInstance(CommandInstance commandInstance) {
    	editedElement=commandInstance ;
        openEditForm(commandInstance);
    }

    private void addNewCommandInstance() {
        this.editedElement = new CommandInstance();
        if(command != null) {
        	 this.editedElement.setCommand(command.getId());
        }

        elementPropertiesformLayout = new FormLayout();
        elementPropertiesformLayout
                .setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 3, LabelsPosition.TOP));
        elementPropertiesformLayout.setWidthFull();

        VerticalLayout formContainer = new VerticalLayout();
        formContainer.setClassName("formContainer-ucmdb-command-instance-page");
        formContainer.setWidthFull();
        formContainer.add(elementPropertiesformLayout);

        VerticalLayout formLayout = new VerticalLayout();
        formLayout.setSpacing(true);
        formLayout.setPadding(true);
        formLayout.setWidthFull();
       
        List<Parameter> sortedParameters = new ArrayList<>(parameters);
        sortedParameters.sort(Comparator.comparing(Parameter::getParamterIndex));

        for (Parameter parameter : sortedParameters) {
            Binder<ParameterInstance> binder = new Binder<>();
            Component field = createFieldForParameter(parameter, binder);
            
            if (field != null) {
            	ParameterInstance parameterInstance = new ParameterInstance();
            	parameterInstance.setParameter(parameter.getId()); 
                parameterInstance.setCommandInstance(this.editedElement.getId());
                binderParameterInstanceMaps.put(parameterInstance, binder);
                elementPropertiesformLayout.add(field);
                binder.readBean(parameterInstance);
            }
        }

        if(command != null) {
        	title.setText(ADD_NEW + command.getDisplayName());
        }
        formLayout.add(title, formContainer);

        Button saveButton = new Button(SAVE_BTN);
        saveButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        Dialog dialog = new Dialog();
        saveButton.addClickListener(event -> {
            handleSaveAction().thenAccept(success -> {
                if (success) {
                    dialog.close();
//                    UcmdbUIUtils.navigate(BuilCommandInstancePath(invNetworkElement.getObjectId()));
                    navigateToPath(invNetworkElement.getObjectId());
                } else {
                    NotificationManager.autoCloseableErrorNotification("ace.ucmdb.saving.error", 3000);
                }
            });
        });

        Button cancelButton = new Button(CANCEL_BTN);
        cancelButton.addThemeVariants(ButtonVariant.LUMO_ERROR);
        cancelButton.addClickListener(event -> dialog.close());

        HorizontalLayout buttonLayout = new HorizontalLayout(cancelButton, saveButton);
        buttonLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        buttonLayout.setWidthFull();
        formLayout.add(buttonLayout);

        dialog.setWidth("700px");
        dialog.add(formLayout);
        dialog.open();
    }

    // not used anymore
    private String BuilCommandInstancePath(String nodeBean) {
    	String cName = null;
    	try {
    		cName = URLEncoder.encode(command.getDisplayName(), StandardCharsets.UTF_8.name());
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		return url + nodeBean + "/logical-configuration/"+cName;
	}
    private void removeCommandInstance(CommandInstance commandInstance, String commandName, InvNetworkElement netElement) {
        try {
            
            UcmdbServiceProvider.getInstance().getCommandInstanceService().deleteCommandeInstance(commandInstance,commandName,netElement);
            
            initData();
            
            NotificationManager.autoCloseableSuccessNotification("Command instance deleted and saved successfully", 3000);
        } catch (Exception e) {
            NotificationManager.autoCloseableErrorNotification("Error deleting and saving command instance: " + e.getMessage(), 3000);
        }
    }


    private void openEditForm(CommandInstance commandInstance) {
        elementPropertiesformLayout = new FormLayout();
        elementPropertiesformLayout
                .setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 3, LabelsPosition.TOP));
        elementPropertiesformLayout.setWidthFull();

        VerticalLayout formContainer = new VerticalLayout();
        formContainer.setClassName("formContainer-ucmdb-command-instance-page");
        formContainer.setWidthFull();
        formContainer.add(elementPropertiesformLayout);

        VerticalLayout formLayout = new VerticalLayout();
        formLayout.setSpacing(true);
        formLayout.setPadding(true);
        formLayout.setWidthFull();

        List<Parameter> sortedParameters = new ArrayList<>(parameters);
        sortedParameters.sort(Comparator.comparing(Parameter::getParamterIndex));

        for (Parameter parameter : sortedParameters) {
            Binder<ParameterInstance> binder = new Binder<>();
            ParameterInstance parameterInstance = UcmdbServiceProvider.getInstance()
                    .getParameterInstanceService()
                    .findAnyMatching(
                            QParameterInstance.parameterInstance.parameter.eq(parameter.getId())
                                    .and(QParameterInstance.parameterInstance.commandInstance.eq(commandInstance.getId()))
                    )
                    .stream().findAny().orElse(null);

            if (parameterInstance != null) {
                title.setText(EDIT + command.getDisplayName());
                binderParameterInstanceMaps.put(parameterInstance, binder);
                Component field = createFieldForParameter(parameter, binder);
                
                if (field != null) {
                    elementPropertiesformLayout.add(field);
                    binder.readBean(parameterInstance);
                }
            }
        }

        formLayout.add(title, formContainer);
        Dialog dialog = new Dialog();
        Button saveButton = new Button(SAVE_BTN);
        saveButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        Button cancelButton = new Button(CANCEL_BTN);
        cancelButton.addThemeVariants(ButtonVariant.LUMO_ERROR);

        saveButton.addClickListener(event -> {
            handleSaveAction().thenAccept(success -> {
                if (success) {
                    dialog.close();
//                    UcmdbUIUtils.navigate(BuilCommandInstancePath(invNetworkElement.getObjectId()));
                    navigateToPath(invNetworkElement.getObjectId());
                } else {
                    NotificationManager.autoCloseableErrorNotification("ace.ucmdb.saving.error", 3000);
                }
            });
        });

        cancelButton.addClickListener(event -> dialog.close());

        HorizontalLayout buttonLayout = new HorizontalLayout(cancelButton, saveButton);
        buttonLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        buttonLayout.setWidthFull();

        formLayout.add(buttonLayout);

        dialog.setWidth("700px");
        dialog.add(formLayout);
        dialog.open();
    }

    private AbstractField<?,?> createFieldForParameter(Parameter parameter, Binder<ParameterInstance> binder) {
        ParameterDescriptor descriptor = SerializationUtils.readJackson(parameter.getDescriptor(), ParameterDescriptor.class);

        if (descriptor == null || descriptor.getValueValidators() == null) {
            return createDefaultComboBox(parameter, binder);
        }

        AbstractField<?,?> field = null;
        for (ValueValidator validator : descriptor.getValueValidators()) {
            if (validator instanceof Pointer) {
                field = createComboBoxForPointer(parameter, binder, (Pointer) validator);
            } else if (validator instanceof IntegerValueValidator) {
                field = createIntegerField(parameter, binder, (IntegerValueValidator) validator);
            } else if (validator instanceof RegexValidator) {
                field = createTextFieldForRegex(parameter, binder, (RegexValidator) validator);
            } else if (validator instanceof NodeInterfaceValueValidator) {
                field = createComboBoxForNodeInterface(parameter, binder, (NodeInterfaceValueValidator) validator);
            } else if (validator instanceof BoardValueValidator) {
                field = createComboBoxForBoard(parameter, binder, (BoardValueValidator) validator);
            } else if (validator instanceof ConstantValueValidator) {
                field = createComboBoxForConstant(parameter, binder, (ConstantValueValidator) validator);
            }
        }

        if (field == null) {
            field = createDefaultComboBox(parameter, binder);
        }

        return field;
    }

    private ComboBox<String> createDefaultComboBox(Parameter parameter, Binder<ParameterInstance> binder) {
        ComboBox<String> lists = new ComboBox<>();
        binder.forField(lists).bind(ParameterInstance::getStringValue, ParameterInstance::setParameterValue);
        lists.setLabel(parameter.getDisplayName());
        return lists;
    }
    private IntegerField createIntegerField(Parameter parameter, Binder<ParameterInstance> binder, IntegerValueValidator validator) {
        IntegerField integerField = new IntegerField(parameter.getDisplayName());

        if (validator.getMax() != null) {
            integerField.setMax(validator.getMax());
        }

    
        binder.forField(integerField)
              .withValidator(value -> {
             
                  if (value == null) {
                      return true; 
                  }

                  
                  if (validator.getMax() == null) {
                      return true;
                  }

                 
                  return value <= validator.getMax();
              }, "Value exceeds maximum allowed")
              .bind(
                  pi -> pi.getParameterValue() != null ? Integer.valueOf(pi.getParameterValue()) : null,
                  (pi, value) -> pi.setParameterValue(value != null ? value.toString() : null)
              );

        return integerField;
    }
    private TextField createTextFieldForRegex(Parameter parameter, Binder<ParameterInstance> binder, RegexValidator validator) {
        TextField textField = new TextField(parameter.getDisplayName());

        binder.forField(textField)
              .withValidator(value -> value.matches(validator.getRegex()), "Invalid format")
              .bind(ParameterInstance::getParameterValue, ParameterInstance::setParameterValue);

        return textField;
    }
    
    private ComboBox<String> createComboBoxForNodeInterface(Parameter parameter, Binder<ParameterInstance> binder, NodeInterfaceValueValidator validator) {
        ComboBox<String> comboBox = new ComboBox<>(parameter.getDisplayName());

        Map<String, NodeInterfaceBean> nodeInterfaces = UcmdbServiceProvider
                .getInstance()
                .getNodeInterfaceService()
                .getAllInterfacesMap(invNetworkElement.getId(), nodeType, invNetworkElement.getVersionId());

        List<String> interfaces = nodeInterfaces.values().stream()
                .filter(inter -> validator.getInterfaceType() == null
                        || inter.getInterfaceType().toString().equals(validator.getInterfaceType()))
                .map(NodeInterfaceBean::getKey)
                .collect(Collectors.toList());

        comboBox.setItems(interfaces);

        binder.forField(comboBox)
              .bind(ParameterInstance::getStringValue, ParameterInstance::setParameterValue);

        return comboBox;
    }
    
    private ComboBox<String> createComboBoxForBoard(Parameter parameter, Binder<ParameterInstance> binder, BoardValueValidator validator) {
        ComboBox<String> comboBox = new ComboBox<>(parameter.getDisplayName());

        List<InvBoard> nodeBoards = UcmdbServiceProvider
                .getInstance()
                .getInvBoardService()
                .findAnyMatching(QInvBoard.invBoard.nodeId.eq(invNetworkElement.getId()));

        List<String> boards = nodeBoards.stream()
                .map(InvBoard::getNodeIndex)
                .collect(Collectors.toList());

        comboBox.setItems(boards);

        binder.forField(comboBox)
              .bind(ParameterInstance::getStringValue, ParameterInstance::setParameterValue);

        return comboBox;
    }
    
    private ComboBox<String> createComboBoxForConstant(Parameter parameter, Binder<ParameterInstance> binder, ConstantValueValidator validator) {
        ComboBox<String> comboBox = new ComboBox<>(parameter.getDisplayName());

        if (validator.getPossibleValues() != null) {
            comboBox.setItems(validator.getPossibleValuesList());
        }

        binder.forField(comboBox)
              .bind(ParameterInstance::getStringValue, ParameterInstance::setParameterValue);

        return comboBox;
    }
    
    
    private ComboBox<String> createComboBoxForPointer(Parameter parameter, Binder<ParameterInstance> binder, Pointer pointer) {
        ComboBox<String> lists = new ComboBox<>();
        try {
            List<CommandInstance> commandInstances = UcmdbServiceProvider.getInstance()
                    .getCommandInstanceService()
                    .getJPAQueryFactory()
                    .select(QCommandInstance.commandInstance)
                    .from(QCommandInstance.commandInstance)
                    .innerJoin(QQosConfigurationItem.qosConfigurationItem)
                    .on(QQosConfigurationItem.qosConfigurationItem.id.eq(QCommandInstance.commandInstance.qosConfigurationItem))
                    .where(QCommandInstance.commandInstance.command.eq(command.getId())
                            .and(QQosConfigurationItem.qosConfigurationItem.neId.eq(invNetworkElement.getId())))
                    .fetch();

            commandInstances.forEach(e -> {
                lists.setItems(
                        UcmdbServiceProvider.getInstance()
                                .getParameterInstanceService()
                                .findAnyMatching(QParameterInstance.parameterInstance.commandInstance.eq(e.getId()))
                                .stream()
                                .filter(param -> param.getParameter().equals(pointer.getParameterName()))
                                .findFirst()
                                .orElse(new ParameterInstance("", parameter.getId(), e.getId(), ""))
                                .getParameterValue()
                );
            });

            binder.forField(lists).bind(ParameterInstance::getStringValue, ParameterInstance::setParameterValue);
            lists.setLabel(parameter.getDisplayName());
        } catch (Exception e1) {
            getLogger().error(e1.getMessage(), e1);
            e1.printStackTrace();
        }
        return lists;
    }

   

    public static String getTranslation(String key) {
        return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
    } 

	public InvNetworkElement getInvNetworkElement() {
		return invNetworkElement;
	}

	public void setInvNetworkElement(InvNetworkElement invNetworkElement) {
		this.invNetworkElement = invNetworkElement;
	}

	public CompletableFuture<Boolean> handleSaveAction() {
		CompletableFuture<Boolean> resultFuture = new CompletableFuture<>();
		for(Binder<ParameterInstance> binder : binderParameterInstanceMaps.values()) {
			if (!binder.isValid()) {
				resultFuture.complete(false);
				return resultFuture;
			}
		}
		
		DialogUtils.createConfirmDialog("", UcmdbI18NProvider.getTranslation("ace.ucmdb.save.confirm.message"), "Save",
				event -> {
					try {

						saveAction();

						NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully",
								3000);
						resultFuture.complete(true);
					} catch (Exception e) {
						//getLogger().error("Error while Saving Element :", e);
						NotificationManager.autoCloseableErrorNotification(
								e.getMessage() != null ? e.getMessage() : "Error while saving", 3000);
						resultFuture.complete(false);
					}

				}, event -> {
					resultFuture.complete(false);

				});

		return resultFuture;
	    
	}
	
	protected void saveAction() throws UcmdbException {

	    for (ParameterInstance key : binderParameterInstanceMaps.keySet()) {
	        try {
	            binderParameterInstanceMaps.get(key).writeBean(key);
	        } catch (ValidationException e) {
	            e.printStackTrace();
	        }
	    }
	
	        List<ParameterInstance> list = new ArrayList<>(binderParameterInstanceMaps.keySet());
	        
	        CommandInstanceDto commandInstanceDto = new CommandInstanceDto();
	        commandInstanceDto.setId(this.editedElement.getId());
	        commandInstanceDto.setCommandName(commandName);
	        commandInstanceDto.setInvNetworkElement(invNetworkElement);
	        commandInstanceDto.setCommandId(this.command.getId());
	        List<ParameterInstanceDto> parameterInstanceDtos = list.stream().map(e-> new ParameterInstanceDto(e,this.editedElement,parametersMap.get(e.getParameter()))).collect(Collectors.toList());
	        commandInstanceDto.setParameterInstances(parameterInstanceDtos);
	        //try {
	        	 UcmdbServiceProvider.getInstance().getCommandInstanceService()
	             .saveCommandInstances(commandInstanceDto,list);
			/*} catch (Exception e2) {
				getLogger().error(e2.getMessage());
				throw new RuntimeException(e2.getMessage());
			}*/
	        
	}
	
	private void navigateToPath(String nodeBean) {
	    if (command == null) {
	        Notification.show("Command not found", 3000, Notification.Position.BOTTOM_CENTER);
	        return;
	    }

	    String cName;
	    try {
	        cName = URLEncoder.encode(command.getDisplayName(), StandardCharsets.UTF_8.name());
	    } catch (UnsupportedEncodingException e) {
	        e.printStackTrace();
	        return;
	    }

	    // Ajouter un paramètre "tab" pour forcer la sélection
	    Map<String, List<String>> parameters = new HashMap<>();
	    parameters.put(AppConst.ELEMENT_ID, Arrays.asList(nodeBean));
	    parameters.put(AppConst.COMMAND_NAME, Arrays.asList(cName));
	    parameters.put("tab", Arrays.asList("logical_configuration"));


	    QueryParameters param = new QueryParameters(parameters);

	    String targetUrl = url + AppRouteConstant.LOGICAL_CONFIGURATION_COMMAND;

	    UcmdbUIUtils.navigate(targetUrl, param);
	}


}

	