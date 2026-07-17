package com.nettom.ace.ucmdb.ui.form;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dto.ServedNode;
import com.nettom.ace.ucmdb.domain.model.network.LogicalConnectionParticipant;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLocationArea;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrackingArea;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.nettom.ace.ucmdb.ui.common.CommonForm;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.componentfactory.multiselect.MultiComboBox;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.data.provider.Query;

public class ServedNodeForm extends CommonForm {

    private static final long serialVersionUID = 1991120983664200851L;

    private String nodeId;
    private List<ServedNode> servedNodes;
    private Set<PossibleNodeType> nodeTypeSet;
    private Map<PossibleNodeType, MultiComboBox<InvNode>> nodeTypeComboBoxes;
    private Map<PossibleNodeType, Set<LogicalConnectionParticipant>> logicalConnectionsByNodeType;
    private Map<PossibleNodeType, Set<InvNode>> connectedNodesByNodeType;
    private Map<PossibleNodeType, Set<InvLocationArea>> connectedNodesByNodeTypela;
    private Map<PossibleNodeType, Set<InvTrackingArea>> connectedNodesByNodeTypeta;
    Map<PossibleNodeType, MultiComboBox<InvLocationArea>> locationAreaComboBoxes = new HashMap<>();
    Map<PossibleNodeType, MultiComboBox<InvTrackingArea>> trackingAreaComboBoxes = new HashMap<>();
    Map<PossibleNodeType, MultiComboBox<InvNode>> nodeComboBoxes = new HashMap<>();
    Map<PossibleNodeType ,Binder<InvNode>> binders=new HashMap<PossibleNodeType, Binder<InvNode>>();
    Set<String> excludedIds;
   
    public ServedNodeForm(String nodeId, List<ServedNode> servedNodes) {
        super();
        removeClassName("border-resize");
        this.nodeId = nodeId;
        this.servedNodes = servedNodes;
        this.nodeTypeComboBoxes = new HashMap<>();
       
        initData();
        initUI();
    }

    private void initUI() {
    	excludedIds = new HashSet<String>();
        if (servedNodes == null) {
            return;
        }

        for (ServedNode servedNode : servedNodes) {
            if (servedNode == null || servedNode.getNodeTypeSet() == null) {
                continue;
            }

            Set<PossibleNodeType> nodeTypeSet = servedNode.getNodeTypeSet();
           // for (PossibleNodeType nodeType : nodeTypeSet) {
                if (nodeTypeSet == null) {
                    continue;
                }

                if (nodeTypeSet.contains(PossibleNodeType.GSM_LAC) ||nodeTypeSet.contains(PossibleNodeType.UMTS_LAC)) {
                    MultiComboBox<InvLocationArea> locationAreaComboBox = new MultiComboBox<>();
                    locationAreaComboBox.setWidthFull();
                    locationAreaComboBox.setItemLabelGenerator(item -> item != null && item.getName() != null ? item.getName() : "");

                    DataProvider<InvLocationArea, String> locationAreaDataProvider = getCombinedLocationAreaDataProvider(nodeTypeSet);
                    if (locationAreaDataProvider != null) {
                        locationAreaComboBox.setDataProvider(locationAreaDataProvider);
                    }

                    Set<InvLocationArea> selectedLocations = new HashSet<>();
                    if (logicalConnectionsByNodeType != null && connectedNodesByNodeTypela != null &&
                        logicalConnectionsByNodeType.containsKey(nodeTypeSet.iterator().next())) {
                        selectedLocations.addAll(
                            connectedNodesByNodeTypela.get(nodeTypeSet.iterator().next()).stream()
                                .filter(InvLocationArea.class::isInstance)
                                .map(InvLocationArea.class::cast)
                                .collect(Collectors.toSet())
                        );
                    }
                    locationAreaComboBox.setValue(selectedLocations);

                    getFormLayout().addFormItem(locationAreaComboBox, servedNode.getLabel() != null ? servedNode.getLabel() : "");
                    locationAreaComboBoxes.put(nodeTypeSet.iterator().next(), locationAreaComboBox);

                } else if (nodeTypeSet.iterator().next() == PossibleNodeType.TAC) {
                    MultiComboBox<InvTrackingArea> trackingAreaComboBox = new MultiComboBox<>();
                    trackingAreaComboBox.setWidthFull();
                    trackingAreaComboBox.setItemLabelGenerator(item -> item != null && item.getName() != null ? item.getName() : "");

                    DataProvider<InvTrackingArea, String> trackingAreaDataProvider = getCombinedTrackingAreaDataProvider(nodeTypeSet);
                    if (trackingAreaDataProvider != null) {
                        trackingAreaComboBox.setDataProvider(trackingAreaDataProvider);
                    }

                    Set<InvTrackingArea> selectedTrackingAreas = new HashSet<>();
                    if (logicalConnectionsByNodeType != null && connectedNodesByNodeTypeta != null &&
                        logicalConnectionsByNodeType.containsKey(nodeTypeSet.iterator().next())) {
                        selectedTrackingAreas.addAll(
                            connectedNodesByNodeTypeta.get(nodeTypeSet.iterator().next()).stream()
                                .filter(InvTrackingArea.class::isInstance)
                                .map(InvTrackingArea.class::cast)
                                .collect(Collectors.toSet())
                        );
                    }
                    trackingAreaComboBox.setValue(selectedTrackingAreas);

                    getFormLayout().addFormItem(trackingAreaComboBox, servedNode.getLabel() != null ? servedNode.getLabel() : "");
                    trackingAreaComboBoxes.put(nodeTypeSet.iterator().next(), trackingAreaComboBox);

                } else {
                    MultiComboBox<InvNode> invNodeComboBox = new MultiComboBox<>();
                    invNodeComboBox.setWidthFull();
                    invNodeComboBox.setItemLabelGenerator(item -> item != null && item.getName() != null ? item.getName() : "");
                 excludedIds.add(this.nodeId);
                 DataProvider<InvNode, String> invNodeDataProvider = getCombinedDataProvider(nodeTypeSet, excludedIds);
                 if (invNodeDataProvider != null) {
                     invNodeComboBox.setDataProvider(invNodeDataProvider);
                 }

                 Binder<InvNode> binder = new Binder<>();
                 binders.put(nodeTypeSet.iterator().next(), binder);

                 binder.forField(invNodeComboBox)
                     .bind(invNode -> invNodeComboBox.getValue(), (invNode, value) -> invNodeComboBox.setValue(value));

                 Set<InvNode> selectedNodes = new HashSet<>();
                 if (logicalConnectionsByNodeType != null && connectedNodesByNodeType != null &&
                		 connectedNodesByNodeType.containsKey(nodeTypeSet.iterator().next())) {
                     selectedNodes.addAll(
                         connectedNodesByNodeType.get(nodeTypeSet.iterator().next()).stream()
                             .filter(InvNode.class::isInstance)
                             .map(InvNode.class::cast)
                             .collect(Collectors.toSet())
                     );
                    }
                    invNodeComboBox.setValue(selectedNodes);

                    getFormLayout().addFormItem(invNodeComboBox, servedNode.getLabel() != null ? servedNode.getLabel() : "");
                    nodeTypeComboBoxes.put(nodeTypeSet.iterator().next(), invNodeComboBox);
                    nodeComboBoxes.put(nodeTypeSet.iterator().next(), invNodeComboBox);
                }
           // }
        }

        getFormLayout().setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 3, LabelsPosition.TOP));
    }



    private void initData() {
        this.nodeTypeSet = new HashSet<>();
        this.logicalConnectionsByNodeType = UcmdbServices.getInstance().getLogicalConnectionParticipantService().findLogicalConnectionParticipantByVersionIdAndInstanceId(getSelectedVersion(), this.nodeId);
       this.connectedNodesByNodeType=UcmdbServices.getInstance().getInvNetworkElementService().findNodeByVersionIdAndInstanceId(getSelectedVersion(), this.nodeId);
//       this.connectedNodesByNodeTypela=UcmdbServices.getInstance().getInvLocationAreaService().findNodeByVersionIdAndInstanceIdla(getSelectedVersion(), this.nodeId);
//       this.connectedNodesByNodeTypeta=UcmdbServices.getInstance().getInvTrackingAreaService().findNodeByVersionIdAndInstanceIdta(getSelectedVersion(), this.nodeId);
       for (Entry<PossibleNodeType, Set<LogicalConnectionParticipant>> entry :this.logicalConnectionsByNodeType.entrySet()) {
    	   getLogger().info(entry.getKey()+ " : "+ entry.getValue().size());
       }
    	   
        for (ServedNode servedNode : servedNodes) {
            nodeTypeSet.addAll(servedNode.getNodeTypeSet());
        }
    }

    private DataProvider<InvNode, String> getCombinedDataProvider(Set<PossibleNodeType> nodeTypes,Set<String> excludedIds) {
        return DataProvider.fromFilteringCallbacks(
            query -> {
                String filter = query.getFilter().orElse("");
                int limit = query.getLimit();
                int offset = query.getOffset();
                return nodeTypes.stream()
                    .flatMap(nodeType -> getDataProviderForNodeType(nodeType,excludedIds)
                        .fetch(new Query<>(offset, limit, query.getSortOrders(), query.getInMemorySorting(), filter))
                    ).distinct();
            },
            query -> {
                String filter = query.getFilter().orElse("");
                return nodeTypes.stream()
                    .mapToInt(nodeType -> getDataProviderForNodeType(nodeType,excludedIds)
                        .size(new Query<>(query.getOffset(), query.getLimit(), query.getSortOrders(), query.getInMemorySorting(), filter))
                    ).sum();
            }
        );
    }

    
    private DataProvider<InvTrackingArea, String> getCombinedTrackingAreaDataProvider(Set<PossibleNodeType> nodeTypes) {
        return DataProvider.fromFilteringCallbacks(
            query -> {
                String filter = query.getFilter().orElse("");
                int limit = query.getLimit();
                int offset = query.getOffset();
                return nodeTypes.stream()
                    .filter(nodeType -> nodeType == PossibleNodeType.TAC)
                    .flatMap(nodeType -> {
                        DataProvider<InvTrackingArea, String> dataProvider = (DataProvider<InvTrackingArea, String>) getDataProviderForType(nodeType);
                        return dataProvider.fetch(new Query<>(offset, limit, query.getSortOrders(), query.getInMemorySorting(), filter));
                    })
                    .distinct();
            },
            query -> {
                String filter = query.getFilter().orElse("");
                return nodeTypes.stream()
                    .filter(nodeType -> nodeType == PossibleNodeType.TAC)
                    .mapToInt(nodeType -> {
                        DataProvider<InvTrackingArea, String> dataProvider = (DataProvider<InvTrackingArea, String>) getDataProviderForType(nodeType);
                        return dataProvider.size(new Query<>(query.getOffset(), query.getLimit(), query.getSortOrders(), query.getInMemorySorting(), filter));
                    })
                    .sum();
            }
        );
    }

    
    private DataProvider<InvLocationArea, String> getCombinedLocationAreaDataProvider(Set<PossibleNodeType> nodeTypes) {
        return DataProvider.fromFilteringCallbacks(
            query -> {
                String filter = query.getFilter().orElse("");
                int limit = query.getLimit();
                int offset = query.getOffset();
                return nodeTypes.stream()
                    .filter(nodeType -> nodeType == PossibleNodeType.GSM_LAC || nodeType == PossibleNodeType.UMTS_LAC)
                    .flatMap(nodeType -> {
                        DataProvider<InvLocationArea, String> dataProvider = (DataProvider<InvLocationArea, String>) getDataProviderForType(nodeType);
                        return dataProvider.fetch(new Query<>(offset, limit, query.getSortOrders(), query.getInMemorySorting(), filter));
                    })
                    .distinct();
            },
            query -> {
                String filter = query.getFilter().orElse("");
                return nodeTypes.stream()
                    .filter(nodeType -> nodeType == PossibleNodeType.GSM_LAC || nodeType == PossibleNodeType.UMTS_LAC)
                    .mapToInt(nodeType -> {
                        DataProvider<InvLocationArea, String> dataProvider = (DataProvider<InvLocationArea, String>) getDataProviderForType(nodeType);
                        return dataProvider.size(new Query<>(query.getOffset(), query.getLimit(), query.getSortOrders(), query.getInMemorySorting(), filter));
                    })
                    .sum();
            }
        );
    }

    private DataProvider<InvNode, String> getDataProviderForNodeType(PossibleNodeType nodeType,Set<String> excludedIds) {
        return (DataProvider<InvNode, String>) UcmdbServices.getInstance().getUcmdbDataProvider()
                .getDataProviderForNodeType(getSelectedVersion(), nodeType,excludedIds);
    }
    
    private DataProvider<?, String> getDataProviderForType(PossibleNodeType nodeType) {
        return UcmdbServices.getInstance().getUcmdbDataProvider()
                .getDataProviderForType(getSelectedVersion(), nodeType);
    }


    public String getNodeId() {
        return nodeId;
    }

    public Set<PossibleNodeType> getNodeTypeSet() {
        return nodeTypeSet;
    }
    
    public Map<PossibleNodeType, MultiComboBox<InvNode>> getNodeTypeComboBoxes() {
        return nodeTypeComboBoxes;
    }
    public Map<PossibleNodeType, Set<LogicalConnectionParticipant>> getLogicalConnectionsByNodeType() {
		return logicalConnectionsByNodeType;
	}
    
    public Map<PossibleNodeType, MultiComboBox<InvLocationArea>> getLocationAreaComboBoxes() {
		return locationAreaComboBoxes;
	}
    public Map<PossibleNodeType, MultiComboBox<InvTrackingArea>> getTrackingAreaComboBoxes() {
		return trackingAreaComboBoxes;
	}
}
