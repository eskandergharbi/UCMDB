package com.nettom.ace.ucmdb.ui.views.container;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.Command;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.OS;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.common.CommandInstancePage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.treegrid.TreeGrid;
import com.vaadin.flow.data.provider.hierarchy.TreeData;
import com.vaadin.flow.data.provider.hierarchy.TreeDataProvider;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.ParentLayout;
import com.vaadin.flow.router.RouterLayout;


@ParentLayout(AbstractTabComponent.class)
public class OpenNEConfigurationPage extends HorizontalLayout implements BeforeEnterObserver, RouterLayout {

    private static final long serialVersionUID = 1L;

    protected TreeGrid<Command> commandTreeGrid; 
    protected Collection<Command> commands;
    protected InvNetworkElement invNode;
    protected String objectId;
    protected PossibleNodeType nodeType;
    protected Map<String, List<String>> queryParameters;
    protected Component component;

    public OpenNEConfigurationPage() {
    }

    public OpenNEConfigurationPage(String elementObjectId, PossibleNodeType possibleNodeType) {
       buildUI(elementObjectId, possibleNodeType);
    }

    protected void buildUI(String elementObjectId, PossibleNodeType possibleNodeType) {
        this.objectId = elementObjectId;
        this.nodeType = possibleNodeType;

        setSizeFull();
        setSpacing(false);
        setPadding(false);

        commandTreeGrid = new TreeGrid<>();
        commandTreeGrid.setWidthFull();
        commandTreeGrid = new TreeGrid<>();
        commandTreeGrid.setWidthFull();
        commandTreeGrid.setHeight("88%");
        commandTreeGrid.getStyle().set("margin-top", "35px");
        commandTreeGrid.getStyle().set("margin-left", "20px");

        commandTreeGrid.addHierarchyColumn(Command::getDisplayName)
                      .setHeader("NE Configuration");

        commandTreeGrid.addItemClickListener(event -> {
            Command item = event.getItem();
            if (item != null && !item.getId().startsWith("CATEGORY_")) {
                handleCommandSelection(item);
            }
        });

        invNode = fetchInvNode(objectId, nodeType);
        commands = fetchCommandsForNode(invNode);
        
        //commands = fetchCommandsForNode(invNode);

        if (commands != null && !commands.isEmpty()) {
            prepareAndDisplayCommands(commands);
        }

        add(commandTreeGrid);
    }

    private void prepareAndDisplayCommands(Collection<Command> commands) {
        List<Command> normalizedCommands = commands.stream()
                .map(cmd -> {
                    Command normalized = new Command();
                    normalized.setId(cmd.getId());
                    normalized.setDisplayName(cmd.getDisplayName());
                    if (cmd.getCategory() == null || cmd.getCategory().trim().isEmpty()) {
                        normalized.setCategory("UNDEFINED");
                    } else {
                        normalized.setCategory(cmd.getCategory().trim());
                    }
                    return normalized;
                })
                .collect(Collectors.toList());

        Map<String, Command> uniqueCommandsMap = new HashMap<>();
        for (Command command : normalizedCommands) {
            if (!uniqueCommandsMap.containsKey(command.getId())) {
                uniqueCommandsMap.put(command.getId(), command);
            }
        }
        
        List<Command> deduplicatedCommands = new ArrayList<>(uniqueCommandsMap.values());

        TreeData<Command> treeData = new TreeData<>();
        
        Map<String, List<Command>> commandsByCategory = deduplicatedCommands.stream()
                .collect(Collectors.groupingBy(
                        Command::getCategory,
                        TreeMap::new,
                        Collectors.toList()
                ));

        List<Command> categoryCommands = new ArrayList<>();
        commandsByCategory.forEach((category, commandList) -> {
            Command categoryCommand = new Command();
            categoryCommand.setId("CATEGORY_" + category);
            categoryCommand.setDisplayName(category);
            
            treeData.addItem(null, categoryCommand);
            categoryCommands.add(categoryCommand);
            commandList.sort(Comparator.comparing(Command::getDisplayName));
            
            for (Command command : commandList) {
                treeData.addItem(categoryCommand, command);
            }
        });

        TreeDataProvider<Command> dataProvider = new TreeDataProvider<>(treeData);
        commandTreeGrid.setDataProvider(dataProvider);
        
    }
    private Collection<Command> fetchCommandsForNode(InvNetworkElement invNode) {
        try {
            return getCommandByOS(getOS(invNode));
        } catch (UcmdbException e) {
            e.printStackTrace();
            UI.getCurrent().access(() -> {
                Notification.show("Failed to load commands. Please try again later.", 5000,
                        Notification.Position.BOTTOM_CENTER);
            });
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

    public Collection<Command> getCommandByOS(OS os) throws UcmdbException {
        return UcmdbServiceProvider.getInstance().getCommandService().getCommandByOS(os);
    }

    private InvNetworkElement fetchInvNode(String elementObjectId, PossibleNodeType possibleNodeType) {
        return UcmdbServiceProvider.getInstance()
                .getInvNetworkElementService()
                .findByObjectIdAndNodeType(elementObjectId, possibleNodeType, getSelectedVersionId());
    }

    private String getSelectedVersionId() {
        Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
        return selectedVersion.getIdVersion();
    }

    protected void handleCommandSelection(Command command) {
        if (command == null || command.getId().startsWith("CATEGORY_")) {
            return; 
        }

        try {
            CommandInstancePage instancePage = new CommandInstancePage(
                    objectId,               
                    command.getDisplayName(), 
                    nodeType                 
            );

            
            setContent(instancePage); 

        } catch (Exception e) {
            e.printStackTrace();
            Notification.show("Error displaying command instances: " + e.getMessage(), 5000,
                    Notification.Position.BOTTOM_CENTER);
        }
    }


    @Override
    public void beforeEnter(BeforeEnterEvent event) {
        // TODO Auto-generated method stub
    }

    protected void getElementIDFromParams(BeforeEnterEvent event) {
        queryParameters = event.getLocation().getQueryParameters().getParameters();
        Optional<String> elementIdOpt = queryParameters.getOrDefault(AppConst.ELEMENT_ID, Collections.emptyList())
                                      .stream()
                                      .findFirst();

        elementIdOpt.ifPresent(id -> this.objectId = UcmdbUIUtils.urlDecode(id));
    }
    
    public void setContent(Component component) {
        removeAll();
        this.component = component;

        if (component != null) {
            add(commandTreeGrid);
            add(component);

            commandTreeGrid.setWidth("30%");
            setFlexGrow(1, commandTreeGrid);
            setFlexGrow(2, component);

        } else {
            add(commandTreeGrid);
            commandTreeGrid.setWidthFull();
        }

        setSizeFull();
    }

}