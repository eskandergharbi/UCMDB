package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.failure.ElementFailureInput;
import com.nettom.ace.ucmdb.domain.model.failure.ElementFailureInput.FailerMode;
import com.nettom.ace.ucmdb.domain.model.failure.ElementFailureResult;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLink;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvBoard;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.service.VersionService;
import com.nettom.ace.ucmdb.ui.common.AbstractDetailsComponent;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.views.failure.AffectedLinksReport;
import com.nettom.ace.ucmdb.ui.explorer.views.failure.AffectedTrafficsCountReport;
import com.nettom.ace.ucmdb.ui.explorer.views.failure.ElementImpactFailureReport;
import com.nettom.ace.ucmdb.ui.explorer.views.failure.ServiceDependentNEsReport;
import com.nettom.ace.ucmdb.ui.explorer.views.failure.TopologyDependentNEsReport;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.componentfactory.multiselect.MultiComboBox;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;

public class FailureImpactAnalysisReport extends AbstractDetailsComponent {

	/**
	 * 
	 */
	private static final long serialVersionUID = 151537555030109370L;
	private static final String TAB_TITLE_ELEMENT_IMPACT_FAILURE = "Element Impact Failure";
	private static final String TAB_TITLE_SUMMARY_REPORT = "Summary Report";
	private static final String TAB_TITLE_AFFECTED_LINKS = "Affected Links";
	private static final String TAB_TITLE_SERVICE_DEPENDENT_NES = "Service Dependent NEs";
	private static final String TAB_TITLE_TOPOLOGY_DEPENDENT_NES = "Topology Dependent NEs";
	private static final String NONE =  "None";
	private static final String MODE =  "Mode";
	private static final String PROCEED = "Proceed";
	private static final String MCBOX_LABEL = "Select Link's Net Statuses to filter out";
	
	private List<String> elementIds;
	private MultiComboBox<NetStatus> netStatusMCBox;
	private ComboBox<FailerMode> modeCBox;
	private Button generateReportButton;
	private VerticalLayout mainLayout, tabContentLayout;
	private boolean displayMode;
	// map to store the content for each tab
	private Map<Tab, Component> tabContentMap = new HashMap<>();
	private VersionService versionService;
	private ElementFailureInput elementFailureInput;


	public FailureImpactAnalysisReport(String elementObjectId, PossibleNodeType possibleNodeType,
			boolean displayFailureMode) {
		super();
		this.versionService = UcmdbServiceProvider.getInstance().getVersionService();
		setPadding(false);
		setMargin(false);
		setSizeFull();
		try {
			loadElement(elementObjectId, possibleNodeType, getSelectedVersionId());
			if (elementIds == null)
				throw new UcmdbException("Error: Element not found");

			initFailureInput(possibleNodeType);
			setWidthFull();
			displayMode = displayFailureMode;
			initNetStatusForm();
			modeCBox = new ComboBox<FailerMode>(MODE);
			modeCBox.setItems(new FailerMode[] { FailerMode.OR, FailerMode.AND });
			modeCBox.setValue(FailerMode.OR);

			modeCBox.setEnabled(displayMode);
			modeCBox.setVisible(displayMode);
			netStatusMCBox.setEnabled(!displayMode);
			netStatusMCBox.setVisible(!displayMode);
			
			HorizontalLayout hzLayout = new HorizontalLayout(netStatusMCBox, modeCBox, generateReportButton);
			hzLayout.setSizeFull();
			tabContentLayout = new VerticalLayout();
			tabContentLayout.setPadding(false);
			tabContentLayout.setMargin(false);
			tabContentLayout.setSizeFull();

			mainLayout = new VerticalLayout();
			mainLayout.setPadding(false);
			mainLayout.setMargin(false);
			mainLayout.setSizeFull();
			mainLayout.add(hzLayout);

			add(mainLayout);
			expand(mainLayout);
		} catch (UcmdbException e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 5000);
		}
	}

	private void initFailureInput(PossibleNodeType possibleNodeType) {
		this.elementFailureInput = new ElementFailureInput();
		switch (possibleNodeType) {
		case trlink:
			elementFailureInput.getFailedLinks().addAll(elementIds);
			break;

		case Site:
			elementFailureInput.getFailedSites().addAll(elementIds);
			break;

		case NodeInterface:
			elementFailureInput.getFailedNodeInterfaces().addAll(elementIds);
			break;

		case Board:
			elementFailureInput.getFailedBoards().addAll(elementIds);
			break;

		default:
			elementFailureInput.getFailedNodes().addAll(elementIds);
			break;
		}
	}

	private void initNetStatusForm() {
		netStatusMCBox = new MultiComboBox<NetStatus>(MCBOX_LABEL);
		netStatusMCBox.setItemLabelGenerator(item -> item != null ? item.getName() : "");
		List<NetStatus> netStatusList = UcmdbServiceProvider.getInstance().getNetStatusService()
				.findByNepStatusAttributeElementType(PointElementType.trlink);
		if (netStatusList != null) {
			NetStatus netStatusNone = new NetStatus();
			netStatusNone.setName(NONE);
			netStatusList.add(0, netStatusNone);
			netStatusMCBox.setItems(netStatusList);
		}
	
		generateReportButton = new Button(PROCEED);
		generateReportButton.addClickListener(event -> {
			startImpactAnalysisProcess();
		});
	}

	private void startImpactAnalysisProcess() {
		try {
			elementFailureInput.setFailerMode(modeCBox.getValue());
			if (!displayMode)
				elementFailureInput.setListStatus(new ArrayList<NetStatus>(netStatusMCBox.getValue()));
			ElementFailureResult result = UcmdbServiceProvider.getInstance().getRootCauseAnalysisService()
					.startElementFailureRCA(elementFailureInput, getSelectedVersionId());
			initReport(result);
		} catch (UcmdbException exception) {
			NotificationManager.autoCloseableErrorNotification("Error: " + exception.getMessage(), 5000);
		}
	}

	protected void loadElement(String elementObjectId, PossibleNodeType possibleNodeType,
			String versionId) {
		elementIds = new ArrayList<String>();
		if (elementObjectId == null)
			return;
		UcmdbServiceProvider instance = UcmdbServiceProvider.getInstance();

		switch (possibleNodeType) {
		case trlink:
			
			InvTransmissionLink link = instance.getInvTransmissionLinkService()
					.findByObjectIdAndVersionId(elementObjectId, versionId);
			if(link != null)
				elementIds.add(link.getId());
			break;

		case Site:
			InvSite site = instance.getInvSiteService()
					.findByObjectIdAndVersionId(elementObjectId, versionId);
			if(site != null)
				elementIds.add(site.getId());
			break;

		case NodeInterface:
			List<InvNodeInterface> nodeInterfaces = instance.getInvNodeInterfaceService()
					.findByObjectIdAndVersionId(elementObjectId, versionId);
			for(InvNodeInterface nodeInterface: nodeInterfaces) {
				elementIds.add(nodeInterface.getId());
			}
			break;

		case Board:
			InvBoard board =  instance.getInvBoardService()
					.findByObjectIdAndVersionId(elementObjectId, versionId);
			if(board != null)
				elementIds.add(board.getId());
			break;

		default:
			TelecomNodeBean<?> telNode = versionService.getTelecomNodeByNodeTypeAndObjectId(possibleNodeType.toString(),
					elementObjectId, versionId);
			if(telNode != null)
				elementIds.add(telNode.getID_NPT());
			break;
		}
	}

	private void initReport(ElementFailureResult result) {
		mainLayout.removeAll();
		// tabs
		Tab elementImpactFailureTab = new Tab(TAB_TITLE_ELEMENT_IMPACT_FAILURE);
		Tab summaryReportTab = new Tab(TAB_TITLE_SUMMARY_REPORT);
		Tab affectedLinksTab = new Tab(TAB_TITLE_AFFECTED_LINKS);
		Tab serviceDependentNESTab = new Tab(TAB_TITLE_SERVICE_DEPENDENT_NES);
		Tab topologyDependentNESTab = new Tab(TAB_TITLE_TOPOLOGY_DEPENDENT_NES);

		Tabs tabs = new Tabs(elementImpactFailureTab, summaryReportTab, affectedLinksTab, serviceDependentNESTab,
				topologyDependentNESTab);
		tabs.setWidthFull();
		
		ElementImpactFailureReport elementImpactFailureReport = buildElementFailureImpact(result);
		AffectedTrafficsCountReport affectedTrafficsCountReport =  buildSummaryReport(result);
		AffectedLinksReport affectedLinksReport = buildAffectedLinksReport(result);
		ServiceDependentNEsReport serviceDependentNEsReport = buildServiceDependentNEsReport(result);
		TopologyDependentNEsReport topologyDependentNEsReport = buildTopologyDependentNEsReport(result);

		tabContentMap.put(elementImpactFailureTab, elementImpactFailureReport);
		tabContentMap.put(summaryReportTab, affectedTrafficsCountReport);
		tabContentMap.put(affectedLinksTab, affectedLinksReport);
		tabContentMap.put(serviceDependentNESTab, serviceDependentNEsReport);
		tabContentMap.put(topologyDependentNESTab, topologyDependentNEsReport);

		tabContentLayout.removeAll();
		tabContentLayout.add(tabContentMap.get(elementImpactFailureTab));

		tabs.addSelectedChangeListener(event -> {
			Tab selected = event.getSelectedTab();
			tabContentLayout.removeAll();
			tabContentLayout.add(tabContentMap.get(selected));
			tabContentLayout.expand(tabContentMap.get(selected));
		});

		mainLayout.add(tabs, tabContentLayout);
		mainLayout.expand(tabContentLayout);
	}

	private ElementImpactFailureReport buildElementFailureImpact(ElementFailureResult result) {
		ElementImpactFailureReport elementImpactFailureReport = new ElementImpactFailureReport(result);
		return elementImpactFailureReport;
	}

	private AffectedLinksReport buildAffectedLinksReport(ElementFailureResult result) {
		AffectedLinksReport affectedLinksReport = new AffectedLinksReport(result.getAffectedLinks());
		return affectedLinksReport;
	}

	private AffectedTrafficsCountReport buildSummaryReport(ElementFailureResult result) {
		AffectedTrafficsCountReport summaryReport = new AffectedTrafficsCountReport(result.getSummaryReportData());
		return summaryReport;
	}

	private ServiceDependentNEsReport buildServiceDependentNEsReport(ElementFailureResult result) {
		ServiceDependentNEsReport serviceDependentNEsReport = new ServiceDependentNEsReport(
				result.getServiceDependentNEsData().values());
		return serviceDependentNEsReport;
	}

	private TopologyDependentNEsReport buildTopologyDependentNEsReport(ElementFailureResult result) {
		TopologyDependentNEsReport topologyDependentNEsReport = new TopologyDependentNEsReport(
				result.getTopologyDependentNEsData().values());
		return topologyDependentNEsReport;
	}
}