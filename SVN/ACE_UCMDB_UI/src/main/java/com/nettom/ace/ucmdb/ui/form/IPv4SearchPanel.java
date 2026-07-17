package com.nettom.ace.ucmdb.ui.form;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;

import com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvIPDataSearch;
import com.nettom.ace.ucmdb.domain.service.view.InvIPDataService;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.progressbar.ProgressBar;
import com.vaadin.flow.data.provider.Query;
import com.vaadin.flow.server.StreamResource;

public class IPv4SearchPanel extends VerticalLayout {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private static final Logger logger = Logger.getLogger(IPv4SearchPanel.class.getName());

	@Autowired
	private InvIPDataService invIPDataService;
    
	private Grid<InvIPDataSearch> resultGrid;
    private IpAddressField ipField;
    private ProgressBar progressBar;
    private Button searchButton;
    private Button exportButton;

    public IPv4SearchPanel(InvIPDataService invIPDataService) {
        this.invIPDataService = invIPDataService;
        createComponents();
        setupLayout();
        
    }
    
    private void createComponents() {
        ipField = new IpAddressField("Enter IP Address");
        ipField.setShowPrefix(false);

        searchButton = new Button("Search", event -> searchIPData(ipField.getValue()));

        progressBar = new ProgressBar();
        progressBar.setVisible(false);

        resultGrid = new Grid<>(InvIPDataSearch.class, false);
        resultGrid.addColumn(InvIPDataSearch::getIpAddress).setHeader("IP");
        resultGrid.addColumn(InvIPDataSearch::getMask).setHeader("Mask");
        resultGrid.addColumn(InvIPDataSearch::getIpStatus).setHeader("Status");
        resultGrid.getColumns().forEach(col -> col.setAutoWidth(true));

        exportButton = new Button("Export", event -> exportToCsv());
        exportButton.setEnabled(false);
    }

    private void setupLayout() {
        HorizontalLayout searchLayout = new HorizontalLayout(ipField, searchButton);
        searchLayout.setDefaultVerticalComponentAlignment(Alignment.BASELINE);
        HorizontalLayout exportLayout = new HorizontalLayout();
        exportLayout.setWidthFull();
        exportLayout.add(exportButton);
        exportLayout.setJustifyContentMode(JustifyContentMode.END);
        add(searchLayout, progressBar, resultGrid, exportLayout);
    }

    private void searchIPData(String inputIp) {
        if (inputIp == null || inputIp.isEmpty()) {
            Notification.show("Please enter a valid IP address.");
            return;
        }

        if ("0.0.0.0".equals(inputIp.trim())) {
            Notification.show("0.0.0.0 is not a valid search input.");
            return;
        }

        progressBar.setVisible(true);

        String baseIp = inputIp.substring(0, inputIp.lastIndexOf("."));
        List<InvIPDataSearch> staticIpList = generateStaticIpList(baseIp);
        List<String> ipList = staticIpList.stream().map(InvIPDataSearch::getIpAddress).collect(Collectors.toList());
        List<InvIPDataSearch> usedIps = invIPDataService.findIPDataByAddresses(ipList,getSelectedVersionId());

        logger.info("Used IPs returned from service: " + usedIps.stream()
                .map(InvIPDataSearch::getIpAddress)
                .collect(Collectors.joining(", ")));
        
        InvIPDataSearch detailedIpInfo = invIPDataService.findIPAddressInfo(inputIp, getSelectedVersionId());

        InvIPDataSearch searchedIpData = null;
        for (InvIPDataSearch usedIp : usedIps) {
            if (usedIp.getIpAddress().equals(inputIp)) {
                searchedIpData = usedIp;
                break;
            }
        }

        if (detailedIpInfo != null) {
            Grid<InvIPDataSearch> newGrid = new Grid<>(InvIPDataSearch.class, false);
            newGrid.addColumn(InvIPDataSearch::getIpAddress).setHeader("IP Address");
            newGrid.addColumn(InvIPDataSearch::getMask).setHeader("SubNet Mask");
            newGrid.addColumn(InvIPDataSearch::getGateway).setHeader("Gateway");
            newGrid.addColumn(InvIPDataSearch::getObjectId).setHeader("Object ID");
            newGrid.addColumn(InvIPDataSearch::getName).setHeader("Name");
            newGrid.addColumn(InvIPDataSearch::getNodeType).setHeader("Node Type");
            newGrid.addColumn(InvIPDataSearch::getTypeCategory).setHeader("Type Category");
            newGrid.addColumn(InvIPDataSearch::getInterfaceName).setHeader("Interface Name");
            newGrid.addColumn(InvIPDataSearch::getResultSubInterfaceIndex).setHeader("Interface Index");
            newGrid.addColumn(InvIPDataSearch::getVpnName).setHeader("VRF");
            newGrid.addColumn(InvIPDataSearch::getSVlan).setHeader("S-Vlan");
            newGrid.addColumn(InvIPDataSearch::getDumpsDescription).setHeader("Description");
            newGrid.addColumn(InvIPDataSearch::getIpStatus).setHeader("IP Status");
            newGrid.addColumn(InvIPDataSearch::getRange).setHeader("IP Range");
            newGrid.addColumn(InvIPDataSearch::getDescription).setHeader("IPAM Description"); 
            newGrid.addColumn(InvIPDataSearch::getRequester).setHeader("Requester");
            newGrid.addColumn(InvIPDataSearch::getAssignedBy).setHeader("Assigned By");
            newGrid.addColumn(InvIPDataSearch::getZoneName).setHeader("Zone");
            newGrid.addColumn(InvIPDataSearch::getIpDate).setHeader("Date");
            newGrid.addColumn(InvIPDataSearch::getSiteName).setHeader("Site");
            newGrid.getColumns().forEach(col -> col.setAutoWidth(true));
            newGrid.setItems(Collections.singletonList(detailedIpInfo));

            this.remove(resultGrid);
            this.add(newGrid);
            resultGrid = newGrid;

            exportButton.setEnabled(false);
        }else if(searchedIpData!= null) {
        	
                 Grid<InvIPDataSearch> newGrid = new Grid<>(InvIPDataSearch.class, false);
                 newGrid.addColumn(InvIPDataSearch::getIpAddress).setHeader("IP Address");
                 newGrid.addColumn(InvIPDataSearch::getMask).setHeader("SubNet Mask");
                 newGrid.addColumn(InvIPDataSearch::getGateway).setHeader("Gateway");
                 newGrid.addColumn(InvIPDataSearch::getObjectId).setHeader("Object ID");
                 newGrid.addColumn(InvIPDataSearch::getName).setHeader("Name");
                 newGrid.addColumn(InvIPDataSearch::getNodeType).setHeader("Node Type");
                 newGrid.addColumn(InvIPDataSearch::getTypeCategory).setHeader("Type Category");
                 newGrid.addColumn(InvIPDataSearch::getInterfaceName).setHeader("Interface Name");
                 newGrid.addColumn(InvIPDataSearch::getResultSubInterfaceIndex).setHeader("Interface Index");
                 newGrid.addColumn(InvIPDataSearch::getVpnName).setHeader("VRF");
                 newGrid.addColumn(InvIPDataSearch::getSVlan).setHeader("S-Vlan");
                 newGrid.addColumn(InvIPDataSearch::getDumpsDescription).setHeader("Description");
                 newGrid.addColumn(InvIPDataSearch::getIpStatus).setHeader("IP Status");
                 newGrid.addColumn(InvIPDataSearch::getRange).setHeader("IP Range");
                 newGrid.addColumn(InvIPDataSearch::getDescription).setHeader("IPAM Description"); 
                 newGrid.addColumn(InvIPDataSearch::getRequester).setHeader("Requester");
                 newGrid.addColumn(InvIPDataSearch::getAssignedBy).setHeader("Assigned By");
                 newGrid.addColumn(InvIPDataSearch::getZoneName).setHeader("Zone");
                 newGrid.addColumn(InvIPDataSearch::getIpDate).setHeader("Date");
                 newGrid.addColumn(InvIPDataSearch::getSiteName).setHeader("Site");
                 newGrid.getColumns().forEach(col -> col.setAutoWidth(true));
                 newGrid.setItems(Collections.singletonList(searchedIpData));

                 this.remove(resultGrid);
                 this.add(newGrid);
                 resultGrid = newGrid;

                 exportButton.setEnabled(false);
        }
        
        else {
            for (InvIPDataSearch usedIp : usedIps) {
                for (InvIPDataSearch staticIp : staticIpList) {
                    if (staticIp.getIpAddress().equals(usedIp.getIpAddress())) {
                        staticIp.setIpStatus(usedIp.getIpStatus());
                        staticIp.setMask(usedIp.getMask());
                    }
                }
            }

            Grid<InvIPDataSearch> newGrid = new Grid<>(InvIPDataSearch.class, false);
            newGrid.addColumn(InvIPDataSearch::getIpAddress).setHeader("IP");
            newGrid.addColumn(InvIPDataSearch::getMask).setHeader("Mask");
            newGrid.addColumn(InvIPDataSearch::getIpStatus).setHeader("Status");
            newGrid.getColumns().forEach(col -> col.setAutoWidth(true));
            newGrid.setItems(staticIpList);

            this.remove(resultGrid);
            this.add(newGrid);
            resultGrid = newGrid;

            exportButton.setEnabled(true);
        }

        progressBar.setVisible(false);
    }

    private void exportToCsv() {
        List<InvIPDataSearch> gridItems = new ArrayList<>(resultGrid.getDataProvider().fetch(new Query<>()).collect(Collectors.toList()));
        StringBuilder csvContent = new StringBuilder("IP,Mask,Status\n");
        for (InvIPDataSearch ipData : gridItems) {
            csvContent.append(ipData.getIpAddress())
                    .append(",")
                    .append(ipData.getMask())
                    .append(",")
                    .append(ipData.getIpStatus())
                    .append("\n");
        }

        StreamResource csvResource = new StreamResource("ip_data.csv", () -> new ByteArrayInputStream(csvContent.toString().getBytes(StandardCharsets.UTF_8)));
        Anchor downloadLink = new Anchor(csvResource, "Download CSV");
        downloadLink.getElement().setAttribute("download", true);
        downloadLink.setText("Download CSV");

        this.add(downloadLink);

        Notification.show("CSV Export successful!");
    }
    
    private List<InvIPDataSearch> generateStaticIpList(String baseIp) {
        List<InvIPDataSearch> ipDataList = new ArrayList<>();
        for (int i = 1; i <= 255; i++) {
            InvIPDataSearch ipData = new InvIPDataSearch();
            ipData.setIpAddress(baseIp + "." + i);
            ipData.setMask("255.255.255.0");
            ipData.setIpStatus(IPStatus.Free);
            ipDataList.add(ipData);
        }
        return ipDataList;
    }
    
	public String getSelectedVersionId() {
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		return selectedVersion.getIdVersion();
	}

}


