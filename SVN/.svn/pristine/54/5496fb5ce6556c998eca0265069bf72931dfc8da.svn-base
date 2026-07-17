package com.nettom.ace.ucmdb.ui.form;


import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;

import com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvIPDataV6;
import com.nettom.ace.ucmdb.domain.service.view.InvIPDataV6Service;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.progressbar.ProgressBar;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.provider.Query;
import com.vaadin.flow.server.StreamResource;

public class IPv6SearchPanel extends VerticalLayout {
    private static final long serialVersionUID = 1L;

    @Autowired
    private InvIPDataV6Service invIPDataV6Service;

    private Grid<InvIPDataV6> resultGrid;
    private TextField ipField;
    private ProgressBar progressBar;
    private Button searchButton;
    private Button exportButton;

    public IPv6SearchPanel(InvIPDataV6Service invIPDataV6Service) {
        this.invIPDataV6Service = invIPDataV6Service;
        setupLayout();
    }

    private void setupLayout() {
        ipField = new TextField("IPv6 Address");
        ipField.setWidth("400px"); 
        searchButton = new Button("Search", e -> performSearch());

        HorizontalLayout searchLayout = new HorizontalLayout(ipField, searchButton);
        searchLayout.setDefaultVerticalComponentAlignment(Alignment.END);

        exportButton = new Button("Export");
        exportButton.addClickListener(e -> exportToCSV());
        exportButton.setEnabled(false);

        progressBar = new ProgressBar();
        progressBar.setVisible(false);

        resultGrid = new Grid<>(InvIPDataV6.class, false);
        resultGrid.addColumn(InvIPDataV6::getIpAddress).setHeader("IP Address");
        resultGrid.addColumn(InvIPDataV6::getPrefix).setHeader("Prefix");
        resultGrid.addColumn(InvIPDataV6::getGateway).setHeader("Gateway");
        resultGrid.addColumn(InvIPDataV6::getObjectId).setHeader("Object ID");
        resultGrid.addColumn(InvIPDataV6::getName).setHeader("Name");
        resultGrid.addColumn(InvIPDataV6::getNodeType).setHeader("Node Type");
        resultGrid.addColumn(InvIPDataV6::getTypeCategory).setHeader("Type Category");
        resultGrid.addColumn(InvIPDataV6::getInterfaceName).setHeader("Interface Name");
        resultGrid.addColumn(InvIPDataV6::getResultSubInterfaceIndex).setHeader("Interface Index");
        resultGrid.addColumn(InvIPDataV6::getVpnName).setHeader("VRF");
        resultGrid.addColumn(InvIPDataV6::getVlanId).setHeader("S-Vlan");
        resultGrid.addColumn(InvIPDataV6::getDumpsDescription).setHeader("Description");
        resultGrid.addColumn(InvIPDataV6::getIpStatus).setHeader("IP Status");
        resultGrid.addColumn(InvIPDataV6::getRange).setHeader("IP Range");
        resultGrid.addColumn(InvIPDataV6::getDescription).setHeader("IPAM Description");
        resultGrid.addColumn(InvIPDataV6::getRequester).setHeader("Requester");
        resultGrid.addColumn(InvIPDataV6::getAssignedBy).setHeader("Assigned By");
        resultGrid.addColumn(InvIPDataV6::getZoneName).setHeader("Zone");
        resultGrid.addColumn(InvIPDataV6::getIpDate).setHeader("Date");
        resultGrid.addColumn(InvIPDataV6::getSiteName).setHeader("Site");
        resultGrid.getColumns().forEach(col -> col.setAutoWidth(true));

        HorizontalLayout gridFooter = new HorizontalLayout();
        gridFooter.setWidthFull();
        gridFooter.setDefaultVerticalComponentAlignment(Alignment.END);
        gridFooter.add(exportButton);
        gridFooter.setJustifyContentMode(JustifyContentMode.END);
        add(searchLayout, progressBar, resultGrid, gridFooter);
    }

    private void performSearch() {
        progressBar.setVisible(true);
        searchButton.setEnabled(false);

        String searchIp = ipField.getValue();
        StringBuilder errorMessage = new StringBuilder();

        if (searchIp == null || searchIp.isEmpty()) {
        	ipField.setErrorMessage("IP address field cannot be empty.");
        } else if (!IPAddressV6Validation.validateAddressFormat(searchIp) &&
                   !IPAddressV6Validation.isLinkLocalAddress(searchIp)) {
        	ipField.setErrorMessage("IP address is in the wrong format.");
        } else {
            if (!"0000:0000:0000:0000:0000:0000:0000:0000".equals(searchIp)) {
			    InvIPDataV6 searchResult = invIPDataV6Service.findByIpAddressAndVersionId(searchIp, getSelectedVersionId());

			    if (searchResult != null) {
			        resultGrid.setItems(searchResult);
			    } else {
			        InvIPDataV6 freeIp = new InvIPDataV6();
			        freeIp.setIpAddress(searchIp);
			        freeIp.setIpStatus(IPStatus.Free);
			        resultGrid.setItems(freeIp);
			    }
			    exportButton.setEnabled(true);
			}
        }

        if (errorMessage.length() > 0) {
            Notification.show(errorMessage.toString(), 5000, Notification.Position.MIDDLE);
        }

        progressBar.setVisible(false);
        searchButton.setEnabled(true);
    }

    private void exportToCSV() {
        List<InvIPDataV6> gridItems = new ArrayList<>(resultGrid.getDataProvider().fetch(new Query<>()).collect(Collectors.toList()));

        StringBuilder csvContent = new StringBuilder("IP Address,Prefix,Gateway,Object ID,Name,Node Type,Type Category," +
                "Interface Name,Interface Index,VRF,S-Vlan,Description,IP Status,IP Range,IPAM Description,Requester," +
                "Assigned By,Zone,Date,Site\n");

        for (InvIPDataV6 ipData : gridItems) {
            csvContent.append(toCsvValue(ipData.getIpAddress()))
                    .append(",")
                    .append(toCsvValue(ipData.getPrefix()))
                    .append(",")
                    .append(toCsvValue(ipData.getGateway()))
                    .append(",")
                    .append(toCsvValue(ipData.getObjectId()))
                    .append(",")
                    .append(toCsvValue(ipData.getName()))
                    .append(",")
                    .append(toCsvValue(ipData.getNodeType()))
                    .append(",")
                    .append(toCsvValue(ipData.getTypeCategory()))
                    .append(",")
                    .append(toCsvValue(ipData.getInterfaceName()))
                    .append(",")
                    .append(toCsvValue(ipData.getResultSubInterfaceIndex()))
                    .append(",")
                    .append(toCsvValue(ipData.getVpnName()))
                    .append(",")
                    .append(toCsvValue(ipData.getVlanId()))
                    .append(",")
                    .append(toCsvValue(ipData.getDumpsDescription()))
                    .append(",")
                    .append(toCsvValue(ipData.getIpStatus() != null ? ipData.getIpStatus().toString() : ""))
                    .append(",")
                    .append(toCsvValue(ipData.getRange()))
                    .append(",")
                    .append(toCsvValue(ipData.getDescription()))
                    .append(",")
                    .append(toCsvValue(ipData.getRequester()))
                    .append(",")
                    .append(toCsvValue(ipData.getAssignedBy()))
                    .append(",")
                    .append(toCsvValue(ipData.getZoneName()))
                    .append(",")
                    .append(toCsvValue(ipData.getIpDate() != null ? ipData.getIpDate().toString() : ""))
                    .append(",")
                    .append(toCsvValue(ipData.getSiteName()))
                    .append("\n");
        }

        StreamResource csvResource = new StreamResource("ipv6_data.csv", () -> new ByteArrayInputStream(csvContent.toString().getBytes(StandardCharsets.UTF_8)));

        Anchor downloadLink = new Anchor(csvResource, "");
        downloadLink.getElement().setAttribute("download", true);

        this.add(downloadLink);
        downloadLink.getElement().callFunction("click");

        Notification.show("CSV Export successful!");
    }

    private String toCsvValue(Object value) {
        return value == null ? "" : value.toString().replace(",", " ");
    }

    
    public String getSelectedVersionId() {
        Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
        return selectedVersion.getIdVersion();
    }
}



