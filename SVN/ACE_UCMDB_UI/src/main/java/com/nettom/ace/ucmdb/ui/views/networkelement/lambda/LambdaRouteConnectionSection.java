package com.nettom.ace.ucmdb.ui.views.networkelement.lambda;

import static com.nettom.ace.ucmdb.ui.common.CommonForm.createSectionHeader;
import static com.nettom.ace.ucmdb.ui.common.CommonForm.getTranslation;
import static com.nettom.ace.ucmdb.ui.common.CommonForm.getTranslationWithParams;
import static com.nettom.ace.ucmdb.ui.utils.FieldFactory.clearAndDisableCombo;
import static com.nettom.ace.ucmdb.ui.utils.FieldFactory.createLightBoardDtoComboBox;
import static com.nettom.ace.ucmdb.ui.utils.FieldFactory.createLightInterfaceDtoComboBox;
import static com.nettom.ace.ucmdb.ui.utils.FieldFactory.createLightNodeSiteDtoComboBox;
import static com.nettom.ace.ucmdb.ui.utils.FieldFactory.createLightWdmDtoComboBox;

import java.util.List;
import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.nettom.ace.ucmdb.domain.dto.LightBoardDTO;
import com.nettom.ace.ucmdb.domain.dto.LightInterfaceDTO;
import com.nettom.ace.ucmdb.domain.dto.LightNodeSiteDto;
import com.nettom.ace.ucmdb.domain.dto.LightWdmDTO;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaRoute;
import com.nettom.ace.ucmdb.domain.model.network.Wdm;
import com.nettom.ace.ucmdb.domain.service.NodeInterfaceService;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.provider.DataProvider;

public class LambdaRouteConnectionSection {

    private static final Logger LOG = LoggerFactory.getLogger(LambdaRouteConnectionSection.class);

    private static final String KEY_SITE1 = "ucmdb.view.tab.site1";
    private static final String KEY_SITE2 = "ucmdb.view.tab.site2";
    private static final String KEY_NODES1 = "ucmdb.view.tab.nodes1";
    private static final String KEY_NODES2 = "ucmdb.view.tab.nodes2";
    private static final String KEY_BOARDS1 = "ucmdb.view.boards1";
    private static final String KEY_BOARDS2 = "ucmdb.view.boards2";
    private static final String KEY_LINE_INTERFACE1 = "ucmdb.view.line.interface1";
    private static final String KEY_LINE_INTERFACE2 = "ucmdb.view.line.interface2";
    private static final String KEY_SITE_CONNECTIONS = "ucmdb.view.tab.site.connections";
    private static final String KEY_REQUIRED = "ucmdb.validation.required";

    private static final String INTERFACE_KEY_SEPARATOR = "/";
    private static final int MIN_INTERFACE_KEY_PARTS = 5;

    private final ComboBox<LightNodeSiteDto> site1Combo;
    private final ComboBox<LightNodeSiteDto> site2Combo;
    private final ComboBox<LightWdmDTO> nodes1Combo;
    private final ComboBox<LightWdmDTO> nodes2Combo;
    private final ComboBox<LightBoardDTO> boards1Combo;
    private final ComboBox<LightBoardDTO> boards2Combo;
    private final ComboBox<LightInterfaceDTO> lineInterface1Combo;
    private final ComboBox<LightInterfaceDTO> lineInterface2Combo;

    private final String versionId;
    private final LambdaRoute editedElement;
    private final Binder<LambdaRoute> binder;
    private final String preselectedWdmObjectId;

    private Float frequency;
    private String lambdaName;
    private Runnable onLineInterface1ChangeCallback;
    private final boolean node1Locked;

    public LambdaRouteConnectionSection(String versionId, LambdaRoute editedElement, Binder<LambdaRoute> binder) {
        this(versionId, editedElement, binder, null);
    }

    public LambdaRouteConnectionSection(String versionId, LambdaRoute editedElement, 
                                        Binder<LambdaRoute> binder, String preselectedWdmObjectId) {
        this.versionId = Objects.requireNonNull(versionId);
        this.editedElement = editedElement;
        this.binder = Objects.requireNonNull(binder);
        this.preselectedWdmObjectId = preselectedWdmObjectId;
        this.node1Locked = preselectedWdmObjectId != null && !preselectedWdmObjectId.isEmpty();

        this.site1Combo = createLightNodeSiteDtoComboBox(getTranslation(KEY_SITE1));
        this.site2Combo = createLightNodeSiteDtoComboBox(getTranslation(KEY_SITE2));
        this.nodes1Combo = createLightWdmDtoComboBox(getTranslation(KEY_NODES1));
        this.nodes2Combo = createLightWdmDtoComboBox(getTranslation(KEY_NODES2));
        this.boards1Combo = createLightBoardDtoComboBox(getTranslation(KEY_BOARDS1));
        this.boards2Combo = createLightBoardDtoComboBox(getTranslation(KEY_BOARDS2));
        this.lineInterface1Combo = createLightInterfaceDtoComboBox(getTranslation(KEY_LINE_INTERFACE1));
        this.lineInterface2Combo = createLightInterfaceDtoComboBox(getTranslation(KEY_LINE_INTERFACE2));

        disableDependentCombos();
    }

    public Component build() {
        initializeSiteCombos();
        setupBindings();
        setupInteractions();
        loadExistingValues();
        return buildFormLayout();
    }

    private void setupBindings() {
        binder.forField(nodes1Combo)
            .asRequired(e -> getTranslationWithParams(KEY_REQUIRED, getTranslation(KEY_NODES1)))
            .bind(
                route -> null,
                (route, node) -> route.setStartNodeId(node != null ? node.getId() : null)
            );

        binder.forField(nodes2Combo)
            .asRequired(e -> getTranslationWithParams(KEY_REQUIRED, getTranslation(KEY_NODES2)))
            .bind(
                route -> null,
                (route, node) -> route.setEndNodeId(node != null ? node.getId() : null)
            );

        binder.forField(lineInterface1Combo)
            .asRequired(e -> getTranslationWithParams(KEY_REQUIRED, getTranslation(KEY_LINE_INTERFACE1)))
            .bind(
                route -> null,
                (route, iface) -> route.setStartLineInterface(iface != null ? iface.getId() : null)
            );

        binder.forField(lineInterface2Combo)
            .asRequired(e -> getTranslationWithParams(KEY_REQUIRED, getTranslation(KEY_LINE_INTERFACE2)))
            .bind(
                route -> null,
                (route, iface) -> route.setEndLineInterface(iface != null ? iface.getId() : null)
            );
    }

    private void disableDependentCombos() {
        nodes1Combo.setEnabled(false);
        nodes2Combo.setEnabled(false);
        boards1Combo.setEnabled(false);
        boards2Combo.setEnabled(false);
        lineInterface1Combo.setEnabled(false);
        lineInterface2Combo.setEnabled(false);
    }

    private void initializeSiteCombos() {
        DataProvider<LightNodeSiteDto, String> siteDataProvider =
            UcmdbServices.getInstance().getUcmdbDataProvider().fetchSitesWithWdms(versionId);

        site1Combo.setDataProvider(siteDataProvider);
        site1Combo.setEnabled(true);

        site2Combo.setDataProvider(siteDataProvider);
        site2Combo.setEnabled(true);
    }

    private void setupInteractions() {
        site1Combo.addValueChangeListener(e -> handleSiteChange(e.getValue(), Side.SIDE1));
        site2Combo.addValueChangeListener(e -> handleSiteChange(e.getValue(), Side.SIDE2));
        nodes1Combo.addValueChangeListener(e -> handleNodeChange(e.getValue(), Side.SIDE1));
        nodes2Combo.addValueChangeListener(e -> handleNodeChange(e.getValue(), Side.SIDE2));
        boards1Combo.addValueChangeListener(e -> handleBoardChange(e.getValue(), Side.SIDE1));
        boards2Combo.addValueChangeListener(e -> handleBoardChange(e.getValue(), Side.SIDE2));
        lineInterface1Combo.addValueChangeListener(e -> handleLineInterface1Change(e.getValue()));
    }

    private void handleSiteChange(LightNodeSiteDto site, Side side) {
        ComboBox<LightWdmDTO> nodeCombo = getNodeCombo(side);
        clearAndDisableCombo(nodeCombo);
        clearDependentFields(side);

        if (site != null && site.getId() != null) {
            try {
                nodeCombo.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
                    .fetchWdmsBySiteId(versionId, site.getId()));
                nodeCombo.setEnabled(true);
            } catch (Exception e) {
                LOG.error("Error loading nodes for site: {}", site.getId(), e);
            }
        }
    }

    private void handleNodeChange(LightWdmDTO node, Side side) {
        ComboBox<LightBoardDTO> boardCombo = getBoardCombo(side);
        clearAndDisableCombo(boardCombo);
        clearDependentFields(side);

        if (node != null && node.getId() != null) {
            try {
                boardCombo.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
                    .fetchTransponderBoards(versionId, node.getId()));
                boardCombo.setEnabled(true);
            } catch (Exception e) {
                LOG.error("Error loading boards for node: {}", node.getId(), e);
            }
        }
    }

    private void handleBoardChange(LightBoardDTO board, Side side) {
        ComboBox<LightInterfaceDTO> ifaceCombo = getLineInterfaceCombo(side);
        clearAndDisableCombo(ifaceCombo);

        if (board == null) {
            return;
        }

        LightWdmDTO node = getNodeCombo(side).getValue();
        if (node == null || node.getId() == null) {
            return;
        }

        try {
            Float targetFreq = (side == Side.SIDE2) ? frequency : null;
            String excludeRouteId = (editedElement != null) ? editedElement.getId() : null;

            ifaceCombo.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
                .fetchLineInterfacesForLambdaRoute(versionId, node.getId(), board, targetFreq, excludeRouteId));
            ifaceCombo.setEnabled(true);
        } catch (Exception e) {
            LOG.error("Error loading interfaces for board: {}", board.getId(), e);
        }
    }

    private void handleLineInterface1Change(LightInterfaceDTO iface) {
        if (iface == null) {
            resetFrequencyAndLambda();
            return;
        }

        LightWdmDTO node = nodes1Combo.getValue();
        if (node == null) {
            resetFrequencyAndLambda();
            return;
        }

        detectFrequencyAndLambda(node.getId(), iface);
        refreshBoard2Interfaces();
        notifyLineInterface1Change();
    }

    private void detectFrequencyAndLambda(String nodeId, LightInterfaceDTO iface) {
        LightBoardDTO board = boards1Combo.getValue();
        String boardTypeCode = (board != null) ? board.getBoardTypeCode() : null;

        getNodeInterfaceService().detectFrequencyAndLambda(
            nodeId, iface, boardTypeCode,
            f -> this.frequency = f,
            l -> this.lambdaName = l
        );
    }

    private void resetFrequencyAndLambda() {
        frequency = null;
        lambdaName = null;
    }

    private void loadExistingValues() {
        if (node1Locked) {
            loadPreselectedWdm();
        } else if (editedElement != null) {
            loadStartNode();
        }
        
        if (editedElement != null) {
            loadEndNode();
            loadStartLineInterface();
            loadEndLineInterface();
        }
    }

    private void loadPreselectedWdm() {
        if (preselectedWdmObjectId == null || preselectedWdmObjectId.isEmpty()) {
            return;
        }

        try {
            Wdm wdm = UcmdbServiceProvider.getInstance().getWdmService()
                .findByObjectIdAndVersionId(preselectedWdmObjectId, versionId);
            
            if (wdm == null) {
                LOG.warn("Could not find WDM with objectId: {}", preselectedWdmObjectId);
                return;
            }

            String siteId = wdm.getSite();
            LightNodeSiteDto site = loadSiteById(siteId);
            
            if (site != null) {
                site1Combo.setValue(site);
                handleSiteChange(site, Side.SIDE1);
                site1Combo.setEnabled(false);

                LightWdmDTO node = new LightWdmDTO(wdm.getId(), wdm.getObjectId(), wdm.getName());
                nodes1Combo.setValue(node);
                handleNodeChange(node, Side.SIDE1);
                nodes1Combo.setEnabled(false);
            }
        } catch (Exception e) {
            LOG.error("Error loading preselected WDM: {}", preselectedWdmObjectId, e);
        }
    }

    private void loadStartNode() {
        if (editedElement.getStartNodeId() == null) {
            return;
        }

        String siteId = loadSiteIdFromNode(editedElement.getStartNodeId());
        LightNodeSiteDto site = loadSiteById(siteId);
        if (site != null) {
            site1Combo.setValue(site);
            handleSiteChange(site, Side.SIDE1);

            LightWdmDTO node = loadWdmById(editedElement.getStartNodeId());
            if (node != null) {
                nodes1Combo.setValue(node);
                handleNodeChange(node, Side.SIDE1);
            }
        }
    }

    private void loadEndNode() {
        if (editedElement.getEndNodeId() == null) {
            return;
        }

        String siteId = loadSiteIdFromNode(editedElement.getEndNodeId());
        LightNodeSiteDto site = loadSiteById(siteId);
        if (site != null) {
            site2Combo.setValue(site);
            handleSiteChange(site, Side.SIDE2);

            LightWdmDTO node = loadWdmById(editedElement.getEndNodeId());
            if (node != null) {
                nodes2Combo.setValue(node);
                handleNodeChange(node, Side.SIDE2);
            }
        }
    }

    private void loadStartLineInterface() {
        if (editedElement.getStartLineInterface() != null) {
            loadInterfaceFromKey(editedElement.getStartLineInterface(), Side.SIDE1);
        }
    }

    private void loadEndLineInterface() {
        if (editedElement.getEndLineInterface() != null) {
            loadInterfaceFromKey(editedElement.getEndLineInterface(), Side.SIDE2);
        }
    }

    private void loadInterfaceFromKey(String key, Side side) {
        if (key == null || key.isEmpty()) {
            return;
        }

        String[] parts = key.split(INTERFACE_KEY_SEPARATOR);
        if (parts.length < MIN_INTERFACE_KEY_PARTS) {
            return;
        }

        try {
            LightWdmDTO node = getNodeCombo(side).getValue();
            if (node == null) {
                return;
            }

            LightBoardDTO board = loadBoardFromInterfaceKey(key, side);
            if (board == null) {
                return;
            }

            getBoardCombo(side).setValue(board);
            handleBoardChange(board, side);

            int ifaceIndex = Integer.parseInt(parts[parts.length - 1]);
            List<LightInterfaceDTO> ifaces = getNodeInterfaceService()
                .filterLineInterfacesForLambdaRoute(versionId, node.getId(), board, null, editedElement.getId());

            ifaces.stream()
                .filter(i -> i.getInterfaceIndex() != null && i.getInterfaceIndex().equals(ifaceIndex))
                .findFirst()
                .ifPresent(i -> getLineInterfaceCombo(side).setValue(i));

        } catch (Exception e) {
            LOG.error("Error loading interface from key: {}", key, e);
        }
    }

    private LightBoardDTO loadBoardFromInterfaceKey(String key, Side side) {
        String[] parts = key.split(INTERFACE_KEY_SEPARATOR);
        if (parts.length < MIN_INTERFACE_KEY_PARTS) {
            return null;
        }

        try {
            int cabinetIdx = Integer.parseInt(parts[0]);
            int shelfIdx = Integer.parseInt(parts[1]);
            int partIdx = 2;
            Integer cartRidgeIdx = null;

            if (parts.length == 6) {
                cartRidgeIdx = Integer.parseInt(parts[2]);
                partIdx = 3;
            }

            int slotIdx = Integer.parseInt(parts[partIdx]);
            int boardIdx = Integer.parseInt(parts[partIdx + 1]);

            LightWdmDTO node = getNodeCombo(side).getValue();
            if (node == null) {
                return null;
            }

            List<LightBoardDTO> boards = UcmdbServiceProvider.getInstance().getNodeBoardService()
                .findTransponderBoards(versionId, node.getId(), "%%", 0, Integer.MAX_VALUE);

            final int fCab = cabinetIdx, fShelf = shelfIdx, fSlot = slotIdx, fBoard = boardIdx;
            final Integer fCart = cartRidgeIdx;

            return boards.stream()
                .filter(b -> b.getCabinetIndex() == fCab
                    && b.getShelfIndex() == fShelf
                    && Objects.equals(b.getIndexOnCartRidge(), fCart)
                    && b.getSlotIndex() == fSlot
                    && b.getBoardIndexOnSlot() == fBoard)
                .findFirst()
                .orElse(null);

        } catch (NumberFormatException e) {
            LOG.error("Invalid board position in key: {}", key, e);
            return null;
        }
    }

    private LightWdmDTO loadWdmById(String nodeId) {
        if (nodeId == null || nodeId.isEmpty()) {
            return null;
        }
        try {
            Wdm wdm = UcmdbServiceProvider.getInstance().getVersionService().getWdm(versionId, nodeId);
            return wdm != null ? new LightWdmDTO(wdm.getId(), wdm.getObjectId(), wdm.getName()) : null;
        } catch (Exception e) {
            LOG.error("Error loading WDM: {}", nodeId, e);
            return null;
        }
    }

    private String loadSiteIdFromNode(String nodeId) {
        if (nodeId == null || nodeId.isEmpty()) {
            return null;
        }
        try {
            Wdm wdm = UcmdbServiceProvider.getInstance().getVersionService().getWdm(versionId, nodeId);
            return wdm != null ? wdm.getSite() : null;
        } catch (Exception e) {
            LOG.error("Error loading site from node: {}", nodeId, e);
            return null;
        }
    }

    private LightNodeSiteDto loadSiteById(String siteId) {
        if (siteId == null || siteId.isEmpty()) {
            return null;
        }
        try {
            com.nettom.ace.ucmdb.domain.model.network.Site site = 
                UcmdbServiceProvider.getInstance().getVersionService().getSite(versionId, siteId);
            return site != null ? new LightNodeSiteDto(site.getId(), site.getObjectId(), site.getName()) : null;
        } catch (Exception e) {
            LOG.error("Error loading site: {}", siteId, e);
            return null;
        }
    }

    public boolean validate() {
        return nodes1Combo.getValue() != null
            && nodes2Combo.getValue() != null
            && boards1Combo.getValue() != null
            && boards2Combo.getValue() != null
            && lineInterface1Combo.getValue() != null
            && lineInterface2Combo.getValue() != null;
    }

    private FormLayout buildFormLayout() {
        FormLayout form = new FormLayout();
        form.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 2, LabelsPosition.TOP));

        form.add(createSectionHeader(getTranslation(KEY_SITE_CONNECTIONS)), 2);
        form.add(site1Combo, site2Combo);
        form.add(nodes1Combo, nodes2Combo);
        form.add(boards1Combo, boards2Combo);
        form.add(lineInterface1Combo, lineInterface2Combo);

        return form;
    }

    private void clearDependentFields(Side side) {
        if (side == Side.SIDE1) {
            clearAndDisableCombo(boards1Combo);
            clearAndDisableCombo(lineInterface1Combo);
        } else {
            clearAndDisableCombo(boards2Combo);
            clearAndDisableCombo(lineInterface2Combo);
        }
    }

    private ComboBox<LightWdmDTO> getNodeCombo(Side side) {
        return side == Side.SIDE1 ? nodes1Combo : nodes2Combo;
    }

    private ComboBox<LightBoardDTO> getBoardCombo(Side side) {
        return side == Side.SIDE1 ? boards1Combo : boards2Combo;
    }

    private ComboBox<LightInterfaceDTO> getLineInterfaceCombo(Side side) {
        return side == Side.SIDE1 ? lineInterface1Combo : lineInterface2Combo;
    }

    private NodeInterfaceService getNodeInterfaceService() {
        return UcmdbServiceProvider.getInstance().getNodeInterfaceService();
    }

    private void notifyLineInterface1Change() {
        if (onLineInterface1ChangeCallback != null) {
            onLineInterface1ChangeCallback.run();
        }
    }

    public void refreshBoard2Interfaces() {
        LightBoardDTO board = boards2Combo.getValue();
        if (board != null) {
            handleBoardChange(board, Side.SIDE2);
        }
    }

    public void setOnLineInterface1ChangeCallback(Runnable callback) {
        this.onLineInterface1ChangeCallback = Objects.requireNonNull(callback);
    }

    public Float getFrequency() {
        return frequency;
    }

    public String getLambdaName() {
        return lambdaName;
    }

    public ComboBox<LightInterfaceDTO> getLineInterface1Combo() {
        return lineInterface1Combo;
    }

    public ComboBox<LightInterfaceDTO> getLineInterface2Combo() {
        return lineInterface2Combo;
    }

    public ComboBox<LightWdmDTO> getNodes1Combo() {
        return nodes1Combo;
    }

    public ComboBox<LightWdmDTO> getNodes2Combo() {
        return nodes2Combo;
    }

    private enum Side { SIDE1, SIDE2 }
}
