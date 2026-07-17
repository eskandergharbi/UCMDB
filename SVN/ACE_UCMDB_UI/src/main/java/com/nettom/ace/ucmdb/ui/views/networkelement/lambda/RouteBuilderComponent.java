package com.nettom.ace.ucmdb.ui.views.networkelement.lambda;

import static com.nettom.ace.ucmdb.ui.common.CommonForm.createSectionHeader;

import com.nettom.ace.ucmdb.domain.dto.LightInterfaceDTO;
import com.nettom.ace.ucmdb.domain.dto.LightWdmDTO;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaPossibility.LambdaDirection;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaRouteHop;
import com.nettom.ace.ucmdb.domain.model.network.Wdm;
import com.nettom.ace.ucmdb.domain.service.NodeInterfaceService;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.data.provider.DataProvider;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RouteBuilderComponent extends VerticalLayout {

    private static final long serialVersionUID = 1L;
    private static final Logger LOG = LoggerFactory.getLogger(RouteBuilderComponent.class);

    private static final String KEY_ROUTE_BUILDER = "ucmdb.view.route.builder";
    private static final String KEY_NEXT_INTERFACE = "ucmdb.view.route.next.interface";
    private static final String KEY_BTN_ADD = "ucmdb.view.route.btn.add";
    private static final String KEY_BTN_UNDO = "ucmdb.view.route.btn.undo";
    private static final String KEY_BTN_CLEAR = "ucmdb.view.route.btn.clear";
    private static final String KEY_CURRENT = "ucmdb.view.route.current";
    private static final String KEY_NOT_INITIALIZED = "ucmdb.view.route.not.initialized";
    private static final String KEY_PLACEHOLDER = "ucmdb.view.route.placeholder";
    private static final String KEY_REACHED_TARGET = "ucmdb.view.route.reached.target";

    private final String versionId;
    private final NodeInterfaceService nodeInterfaceService;
    private final List<RouteStep> routeSteps = new ArrayList<>();
    private final List<RouteChangeListener> listeners = new ArrayList<>();
    private final Map<String, String> nodeNameCache = new HashMap<>();

    private LightWdmDTO startNode;
    private LightInterfaceDTO startInterface;
    private LightInterfaceDTO targetEndInterface;

    private final RoutePathComponent routePathComponent;
    private final ComboBox<LightInterfaceDTO> nextInterfaceCombo;
    private final Span positionLabel;
    private final Button addBtn;
    private final Button undoBtn;
    private final Button clearBtn;

    public RouteBuilderComponent(String versionId) {
        this.versionId = Objects.requireNonNull(versionId);
        this.nodeInterfaceService = UcmdbServiceProvider.getInstance().getNodeInterfaceService();

        this.routePathComponent = new RoutePathComponent();
        this.nextInterfaceCombo = createInterfaceCombo();
        this.positionLabel = new Span();
        this.addBtn = createButton(getTranslation(KEY_BTN_ADD), VaadinIcon.PLUS, ButtonVariant.LUMO_PRIMARY);
        this.undoBtn = createButton(getTranslation(KEY_BTN_UNDO), VaadinIcon.ARROW_BACKWARD);
        this.clearBtn = createButton(getTranslation(KEY_BTN_CLEAR), VaadinIcon.TRASH, ButtonVariant.LUMO_ERROR);

        addBtn.addClickListener(e -> addStep());
        undoBtn.addClickListener(e -> removeLastStep());
        clearBtn.addClickListener(e -> clearSteps());

        configureLayout();
        buildUI();
        syncButtonState();
    }

    public void initialize(LightWdmDTO startNode, LightInterfaceDTO startInterface,
                           LightWdmDTO endNode, LightInterfaceDTO endInterface) {
        this.startNode = Objects.requireNonNull(startNode);
        this.startInterface = Objects.requireNonNull(startInterface);
        this.targetEndInterface = endInterface;
        routeSteps.clear();
        cacheNodeName(startNode.getId(), startNode.getName());
        if (endNode != null) {
            cacheNodeName(endNode.getId(), endNode.getName());
        }
        routePathComponent.setStartPoint(startNode, startInterface);
        refresh();
        fireChange();
    }

    public void setTargetEndInterface(LightInterfaceDTO endInterface) {
        this.targetEndInterface = endInterface;
        refresh();
    }

    public boolean hasReachedTarget() {
        if (targetEndInterface == null) {
            return false;
        }
        LightInterfaceDTO current = getCurrentInterface();
        return current != null && current.getId().equals(targetEndInterface.getId());
    }

    private void cacheNodeName(String nodeId, String nodeName) {
        if (nodeId != null && nodeName != null) {
            nodeNameCache.put(nodeId, nodeName);
        }
    }

    public void addRouteChangeListener(RouteChangeListener listener) {
        listeners.add(Objects.requireNonNull(listener));
    }

    public List<RouteStep> getRouteSteps() {
        return Collections.unmodifiableList(routeSteps);
    }

    public LightWdmDTO getCurrentNode() {
        return routeSteps.isEmpty() ? startNode : routeSteps.get(routeSteps.size() - 1).getToNode();
    }

    public LightInterfaceDTO getCurrentInterface() {
        return routeSteps.isEmpty() ? startInterface : routeSteps.get(routeSteps.size() - 1).getToInterface();
    }

    public boolean isInitialized() {
        return startNode != null && startInterface != null && targetEndInterface != null;
    }

    public List<LambdaRouteHop> buildMainRouteHops() {
        List<LambdaRouteHop> hops = new ArrayList<>();
        if (!isInitialized() || routeSteps.isEmpty()) {
            return hops;
        }

        int index = 1;
        LightWdmDTO fromNode = startNode;
        LightInterfaceDTO fromInterface = startInterface;

        for (RouteStep step : routeSteps) {
            LambdaRouteHop hop = new LambdaRouteHop();
            hop.setNode1Id(fromNode.getId());
            hop.setNode2Id(step.getToNode().getId());
            hop.setInterface1Key(fromInterface.getId());
            hop.setInterface2Key(step.getToInterface().getId());
            hop.setDirection(LambdaDirection.Main);
            hop.setIsHopLink(step.isCrossNodeStep());
            hop.setIsHopDefected(false);
            hop.setIndexOnRoute(index++);

            hops.add(hop);

            fromNode = step.getToNode();
            fromInterface = step.getToInterface();
        }

        return hops;
    }

    private void configureLayout() {
        setSpacing(false);
        setPadding(false);
        setMargin(false);
        setWidthFull();
    }

    private void buildUI() {
        FormLayout form = new FormLayout();
        form.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 2, LabelsPosition.TOP));
        form.add(createSectionHeader(getTranslation(KEY_ROUTE_BUILDER)), 2);
        form.add(positionLabel, 2);
        form.add(nextInterfaceCombo, 2);

        HorizontalLayout buttons = new HorizontalLayout(addBtn, undoBtn, clearBtn);
        buttons.setSpacing(true);
        form.add(buttons, 2);

        form.add(routePathComponent, 2);
        add(form);
    }

    private ComboBox<LightInterfaceDTO> createInterfaceCombo() {
        ComboBox<LightInterfaceDTO> combo = new ComboBox<>(getTranslation(KEY_NEXT_INTERFACE));
        combo.setWidthFull();
        combo.setClearButtonVisible(true);
        combo.setPlaceholder(getTranslation(KEY_PLACEHOLDER));
        combo.setItemLabelGenerator(this::formatInterfaceLabel);
        combo.addValueChangeListener(e -> addBtn.setEnabled(e.getValue() != null));
        return combo;
    }

    private String formatInterfaceLabel(LightInterfaceDTO iface) {
        if (iface == null) {
            return "";
        }
        String nodeName = getNodeName(iface.getNodeId());
        boolean isCrossNode = !iface.getNodeId().equals(getCurrentNodeId());
        if (isCrossNode) {
            return nodeName + " ⇄ " + iface.getInterfaceName();
        }
        return nodeName + " → " + iface.getInterfaceName();
    }

    private String getNodeName(String nodeId) {
        if (nodeId == null) {
            return "Unknown";
        }
        return nodeNameCache.getOrDefault(nodeId, nodeId);
    }

    private String getCurrentNodeId() {
        LightWdmDTO current = getCurrentNode();
        return current != null ? current.getId() : null;
    }

    private Button createButton(String text, VaadinIcon icon, ButtonVariant... variants) {
        Button btn = new Button(text, icon.create());
        btn.addThemeVariants(ButtonVariant.LUMO_SMALL);
        btn.addThemeVariants(variants);
        btn.setEnabled(false);
        return btn;
    }

    private void addStep() {
        LightInterfaceDTO selected = nextInterfaceCombo.getValue();
        if (selected == null || !isInitialized()) {
            return;
        }

        LightWdmDTO toNode = resolveNode(selected);
        if (toNode == null) {
            LOG.warn("Cannot resolve node for interface: {}", selected.getId());
            return;
        }

        RouteStep step = RouteStep.builder()
            .fromNode(getCurrentNode())
            .fromInterface(getCurrentInterface())
            .toNode(toNode)
            .toInterface(selected)
            .build();

        routeSteps.add(step);
        LOG.debug("Added: {}", step);
        refresh();
        fireChange();
    }

    private void removeLastStep() {
        if (!routeSteps.isEmpty()) {
            RouteStep removed = routeSteps.remove(routeSteps.size() - 1);
            LOG.debug("Removed: {}", removed);
            refresh();
            fireChange();
        }
    }

    private void clearSteps() {
        if (!routeSteps.isEmpty()) {
            routeSteps.clear();
            LOG.debug("Cleared route");
            refresh();
            fireChange();
        }
    }

    private void refresh() {
        updatePositionLabel();
        syncButtonState();
        loadInterfaceOptions();
        routePathComponent.refresh(routeSteps);
    }

    private void updatePositionLabel() {
        if (!isInitialized()) {
            positionLabel.setText(String.format("%s: %s",
                getTranslation(KEY_CURRENT), getTranslation(KEY_NOT_INITIALIZED)));
            positionLabel.getElement().getStyle().remove("color");
            return;
        }

        if (hasReachedTarget()) {
            positionLabel.setText(String.format("✓ %s: %s → %s",
                getTranslation(KEY_REACHED_TARGET), getCurrentNode().getName(), getCurrentInterface().getInterfaceName()));
            positionLabel.getElement().getStyle().set("color", "#4caf50");
        } else {
            positionLabel.setText(String.format("%s: %s → %s",
                getTranslation(KEY_CURRENT), getCurrentNode().getName(), getCurrentInterface().getInterfaceName()));
            positionLabel.getElement().getStyle().remove("color");
        }
    }

    private void syncButtonState() {
        boolean hasSteps = !routeSteps.isEmpty();
        undoBtn.setEnabled(hasSteps);
        clearBtn.setEnabled(hasSteps);
    }

    private void loadInterfaceOptions() {
        if (!isInitialized()) {
            nextInterfaceCombo.setItems();
            nextInterfaceCombo.setEnabled(false);
            return;
        }

        try {
            LightInterfaceDTO current = getCurrentInterface();
            List<LightInterfaceDTO> options = nodeInterfaceService.findAllLinkedInterfaces(
                getCurrentNode().getId(), current.getId(), current.getTrlinkIds());

            prefetchNodeNames(options);

            List<LightInterfaceDTO> filteredOptions = options.stream()
                .filter(iface -> !isInterfaceAlreadyVisited(iface))
                .collect(Collectors.toList());

            nextInterfaceCombo.setDataProvider(DataProvider.ofCollection(filteredOptions));
            nextInterfaceCombo.setEnabled(!filteredOptions.isEmpty());
            nextInterfaceCombo.clear();
        } catch (Exception e) {
            LOG.error("Failed to load interfaces", e);
            nextInterfaceCombo.setItems();
            nextInterfaceCombo.setEnabled(false);
        }
    }

    private boolean isInterfaceAlreadyVisited(LightInterfaceDTO iface) {
        if (iface == null) {
            return true;
        }
        if (startInterface.getId().equals(iface.getId())) {
            return true;
        }
        return routeSteps.stream()
            .anyMatch(step -> step.getToInterface().getId().equals(iface.getId()));
    }

    private void prefetchNodeNames(List<LightInterfaceDTO> interfaces) {
        String currentNodeId = getCurrentNodeId();
        Set<String> unknownNodeIds = interfaces.stream()
            .map(LightInterfaceDTO::getNodeId)
            .filter(id -> id != null && !id.equals(currentNodeId) && !nodeNameCache.containsKey(id))
            .collect(Collectors.toSet());

        for (String nodeId : unknownNodeIds) {
            try {
                Wdm wdm = UcmdbServiceProvider.getInstance().getVersionService().getWdm(versionId, nodeId);
                if (wdm != null) {
                    cacheNodeName(nodeId, wdm.getName());
                }
            } catch (Exception e) {
                LOG.debug("Failed to load node name for: {}", nodeId);
            }
        }
    }

    private LightWdmDTO resolveNode(LightInterfaceDTO iface) {
        String nodeId = iface.getNodeId();
        if (nodeId.equals(getCurrentNode().getId())) {
            return getCurrentNode();
        }

        try {
            Wdm wdm = UcmdbServiceProvider.getInstance().getVersionService().getWdm(versionId, nodeId);
            if (wdm != null) {
                cacheNodeName(wdm.getId(), wdm.getName());
                return new LightWdmDTO(wdm.getId(), wdm.getObjectId(), wdm.getName());
            }
            return null;
        } catch (Exception e) {
            LOG.error("Failed to load node: {}", nodeId, e);
            return null;
        }
    }

    private void fireChange() {
        List<RouteStep> snapshot = Collections.unmodifiableList(new ArrayList<>(routeSteps));
        for (RouteChangeListener listener : listeners) {
            try {
                listener.onRouteChanged(snapshot);
            } catch (Exception e) {
                LOG.error("Listener error", e);
            }
        }
    }
}
