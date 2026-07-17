package com.nettom.ace.ucmdb.ui.form;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.jasperreports.NetworkServiceProvisionningWoReport;
import com.nettom.ace.ucmdb.domain.jasperreports.TransferredNetworkServiceProvisionningWOInfo;
import com.nettom.ace.ucmdb.domain.jasperreports.WOReportType;
import com.nettom.ace.ucmdb.domain.jasperreports.WorkorderConfiguration;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;

import net.sf.dynamicreports.jasper.builder.JasperReportBuilder;

public class NetworkCommissioningReportPanel extends AbstractCommissioningReportPanel<WorkorderConfiguration> {

    private static final long serialVersionUID = 28322348464190742L;
    private static final String EXPORT_BUTTON_CAPTION = UcmdbI18nManager.getText("ucmd.exportImporterErrorsAction.export");
    private static final String CANCEL_BUTTON_CAPTION = UcmdbI18nManager.getText("ucmd.exportImporterErrorsAction.cancel");

    private List<TransferredNetworkServiceProvisionningWOInfo> list;
    private NetworkServiceProvisionningWoReport networkServiceProvisionningWoReport;
    private Map<String, JasperReportBuilder> reportsByTitle;

    private Tabs tabbedPanel;
    private VerticalLayout rootLayout; 

    public NetworkCommissioningReportPanel(List<TransferredNetworkServiceProvisionningWOInfo> list) {
        this.list = list;
        reportsByTitle = new HashMap<>();
        rootLayout = new VerticalLayout();
        rootLayout.setSizeFull();
        generateReport();
        getElement().appendChild(rootLayout.getElement()); 
    }

    public void generateReport() {
        build();
        initLayout();

        addReport(UcmdbI18nManager.getText("ucmd.networkservice.provisioning.title"), WOReportType.MW_CONFIGURATION, networkServiceProvisionningWoReport);
    }

    private void build() {
        tabbedPanel = new Tabs();

        try {
            for (TransferredNetworkServiceProvisionningWOInfo woInfo : list) {
                networkServiceProvisionningWoReport = new NetworkServiceProvisionningWoReport(woInfo, new WorkorderConfiguration(), reportsByTitle);
                networkServiceProvisionningWoReport.buildReport();
                
                Tab tab = new Tab(woInfo.getTitle());
                tabbedPanel.add(tab);
                //reportsByTitle.put(woInfo.getTitle(), networkServiceProvisionningWoReport);
            }
        } catch (Exception e) {
            Notification.show("Error while generating the report: " + e.getMessage(), 3000, Notification.Position.MIDDLE);
        }
    }

    private void initLayout() {
        Button exportBtn = new Button(EXPORT_BUTTON_CAPTION, click -> export());
        Button cancelBtn = new Button(CANCEL_BUTTON_CAPTION, click -> cancel());

        HorizontalLayout buttonBar = new HorizontalLayout(exportBtn, cancelBtn);

        rootLayout.add(tabbedPanel, buttonBar);
        rootLayout.setPadding(true);
        rootLayout.setSpacing(true);
    }

    private void export() {
        if (!reportsByTitle.isEmpty()) {
            Notification.show("Export functionality triggered.", 3000, Notification.Position.BOTTOM_START);
        }
    }

    private void cancel() {
        Notification.show("Cancelled.", 2000, Notification.Position.BOTTOM_START);
    }
}
