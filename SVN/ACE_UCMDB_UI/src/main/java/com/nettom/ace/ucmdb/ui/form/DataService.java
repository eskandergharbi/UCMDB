package com.nettom.ace.ucmdb.ui.form;

import java.util.HashMap;
import java.util.Map;
public class DataService {

    public static Map<String, String[]> getLinks() {
        Map<String, String[]> links = new HashMap<>();
        links.put("Liverpool Broadband Link", new String[]{"Active", "-37.8136", "144.9631"});
        links.put("Palmestron City Broadband Link", new String[]{"Active", "-33.8688", "151.2093"});
        links.put("Sydney Harbour Broadband Link", new String[]{"Active", "-27.4698", "153.0251"});
        links.put("Adelaide Broadband Link", new String[]{"Active", "-34.9285", "138.6007"});
        links.put("Revesby Sydney Broadband Link", new String[]{"Active", "-42.8821", "147.3272"});
        links.put("Darwin Broadband Link", new String[]{"Active", "-12.4634", "130.8456"});
        links.put("Perth Broadband Link", new String[]{"Inactive", "-31.9505", "115.8605"});
        return links;
    }

    public static Map<String, String[]> getNodeData(String key) {
        Map<String, String[]> nodeData = new HashMap<>();
        if ("Liverpool Broadband Link".equals(key)) {
            nodeData.put("Node1", new String[]{"C18-batroun2", "images/MiscTraffic-60x60.png", "MiscTraffic: NewALP-VolP-SonusSlP-01", "-33.92148579569054", "150.92216473266402"});
            nodeData.put("Arrow1", new String[]{"images/arrow_dashboard.png", "Arrow", "Alu Hybrid Default"});
            nodeData.put("Node2", new String[]{"Batroun", "images/MiscTraffic-60x60.png", "Multi Technology Access: AZI-OLT-01", "-33.93391458777986", "150.91450559177864"});
            nodeData.put("Arrow2", new String[]{"images/arrow_dashboard.png", "Arrow", "FO Ethernet"});
            nodeData.put("Node3", new String[]{"53-(14-1_Maad_MPI)", "images/wdm-60x60.png", "WDM: AL-JAM-6800", "-33.95140234352793", "150.87528731496818"});
            nodeData.put("Arrow3", new String[]{"images/arrow_dashboard.png", "Arrow", "Huawei Hybrid 183Mbps"});
            nodeData.put("Node4", new String[]{"HARELIAS-MAAD", "images/router-60x60.png", "Router: RM-ALIAM", "-33.98880593873627", "150.8537172627224"});
            nodeData.put("Arrow4", new String[]{"images/arrow_dashboard.png", "Arrow", "FO Ethernet"});
            nodeData.put("Node5", new String[]{"MWFPMaad", "images/router-60x60.png", "Router: RM-ALIAM-X3E1", "-34.02863079788789\", \"150.82381332741144\""});
            nodeData.put("Arrow5", new String[]{"images/arrow_dashboard.png", "Arrow", "FO FE"});
            nodeData.put("Node6", new String[]{"MiscTraffic-60x608", "images/MiscTraffic-60x60.png", "MiscTraffic: Client_B1252", "-34.02863079788789", "150.82281332741144"});
        } else if ("Palmestron City Broadband Link".equals(key)) {
            nodeData.put("Node1", new String[]{"Sydney-Node1", "images/MiscTraffic-60x60.png", "MiscTraffic: NewALP-VoIP-SonusSIP-02", "-12.477858151451057", "130.98147792414508"});
            nodeData.put("Arrow1", new String[]{"images/arrow_dashboard.png", "Arrow", "Alu Hybrid Default"});
            nodeData.put("Node2", new String[]{"Sydney-Node2", "images/Router-60x60.png", "Router: RM-ALEZZ-X3E1", "-12.483616107935022", "130.98647003033665"});
            nodeData.put("Arrow2", new String[]{"images/arrow_dashboard.png", "Arrow", "FO Ethernet"});
            nodeData.put("Node3", new String[]{"Sydney-Node3", "images/router-60x60.png", "Router: RM-ALIAM-X3P1", "-12.487722347168432", "130.9883583054588"});
            nodeData.put("Arrow3", new String[]{"images/arrow_dashboard.png", "Arrow", "Huawei Hybrid 183Mbps"});
            nodeData.put("Node4", new String[]{"Sydney-Node4", "images/router-60x60.png", "Router: RM-ALNAL-801", "-12.499035118065445", "130.98578338483765"});
            nodeData.put("Arrow4", new String[]{"images/arrow_dashboard.png", "Arrow", "FO Ethernet"});
            nodeData.put("Node5", new String[]{"Sydney-Node5", "images/wdm-60x60.png", "WDM: AL-JAM-2374", "-12.507582216614695", "130.98355178696605"});
            nodeData.put("Arrow5", new String[]{"images/arrow_dashboard.png", "Arrow", "FO FE"});
            nodeData.put("Node6", new String[]{"Sydney-MiscTraffic-60x60", "images/MiscTraffic-60x60.png", "MiscTraffic: Client_B3242", "-12.513866667471515", "130.97977523672174"});
        } else if ("Sydney Harbour Broadband Link".equals(key)) {
            nodeData.put("Node1", new String[]{"Brisbane-Node1", "images/MiscTraffic-60x60.png", "MiscTraffic: NewALP-VoIP-SonusSIP-03", "-33.81160028910864", "151.17474681670237"});
            nodeData.put("Arrow1", new String[]{"images/arrow_dashboard.png", "Arrow", "Alu Hybrid Default"});
            nodeData.put("Node2", new String[]{"Brisbane-Node2", "images/wdm-60x60.png", "WDM: AL-JAM-3004", "-33.82806758030778", "151.20992944335202"});
            nodeData.put("Arrow2", new String[]{"images/arrow_dashboard.png", "Arrow", "FO Ethernet"});
            nodeData.put("Node3", new String[]{"Brisbane-Node3", "images/wdm-60x60.png", "WDM: SHB-2404", "-33.8238138338389", "151.2424692435867"});
            nodeData.put("Arrow3", new String[]{"images/arrow_dashboard.png", "Arrow", "Huawei Hybrid 183Mbps"});
            nodeData.put("Node4", new String[]{"Brisbane-Node4", "images/router-60x60.png", "Router: RM-ALSTA-X3E1", "-33.78936441714933", "151.25634408226546"});
            nodeData.put("Arrow4", new String[]{"images/arrow_dashboard.png", "Arrow", "FO Ethernet"});
            nodeData.put("Node5", new String[]{"Brisbane-Node5", "images/router-60x60.png", "Router: RM-ALSTA-XX43", "-33.75888365617207", "151.27269657070826"});
            nodeData.put("Arrow5", new String[]{"images/arrow_dashboard.png", "Arrow", "FO FE"});
            nodeData.put("Node6", new String[]{"Brisbane-MiscTraffic-60x60", "images/MiscTraffic-60x60.png", "MiscTraffic: Client_B1011", "-33.75133044028168", "151.23255864453043"});
        } else if ("Adelaide Broadband Link".equals(key)) {
            nodeData.put("Node1", new String[]{"Adelaide-Node1", "images/MiscTraffic-60x60.png", "MiscTraffic: NewALP-VoIP-SonusSIP-04", "-34.90763493283544, 138.58381491988257"});
            nodeData.put("Arrow1", new String[]{"images/arrow_dashboard.png", "Arrow", "Alu Hybrid Default"});
            nodeData.put("Node2", new String[]{"Adelaide-Node2", "images/MiscTraffic-60x60.png", "Optical splitter: AZI-OptSplitter", "-34.9667392666698, 138.573515237825"});
            nodeData.put("Arrow2", new String[]{"images/arrow_dashboard.png", "Arrow", "FO Ethernet"});
            nodeData.put("Node3", new String[]{"Adelaide-Node3", "images/router-60x60.png", "Router: RM-ATA-X3E2", "-35.02523870077369", "138.55840903747398"});
            nodeData.put("Arrow3", new String[]{"images/arrow_dashboard.png", "Arrow", "Huawei Hybrid 183Mbps"});
            nodeData.put("Node4", new String[]{"Adelaide-Node4", "images/wdm-60x60.png", "WDM:SHB-6576", "-35.076953332544086", "138.5487960010836"});
            nodeData.put("Arrow4", new String[]{"images/arrow_dashboard.png", "Arrow", "FO Ethernet"});
            nodeData.put("Node5", new String[]{"Adelaide-Node5", "images/router-60x60.png", "Router: RM-APL-487", "-35.12526564846651", "138.52476340961604"});
            nodeData.put("Arrow5", new String[]{"images/arrow_dashboard.png", "Arrow", "FO FE"});
            nodeData.put("Node6", new String[]{"Adelaide-MiscTraffic-60x60", "images/MiscTraffic-60x60.png", "MiscTraffic: Client_B0052", "-35.187018724532955", "138.4924910725561"});
        } else if ("Revesby Sydney Broadband Link".equals(key)) {
            nodeData.put("Node1", new String[]{"Hobart-Node1", "images/MiscTraffic-60x60.png", "MiscTraffic: NewALP-VoIP-SonusSIP-05", "-34.086673523623965", "151.007727572656"});
            nodeData.put("Arrow1", new String[]{"images/arrow_dashboard.png", "Arrow", "Alu Hybrid Default"});
            nodeData.put("Node2", new String[]{"Hobart-Node2", "images/router-60x60.png", "Router: RM-ALEZZ-X3E1", "-34.053533696806504", "150.971530854986"});
            nodeData.put("Arrow2", new String[]{"images/arrow_dashboard.png", "Arrow", "FO Ethernet"});
            nodeData.put("Node3", new String[]{"Hobart-Node3", "images/wdm-60x60.png", "WDM: SHB-3274", "-34.02689408697918", "151.00558434595183"});
            nodeData.put("Arrow3", new String[]{"images/arrow_dashboard.png", "Arrow", "Huawei Hybrid 183Mbps"});
            nodeData.put("Node4", new String[]{"Hobart-Node4", "images/router-60x60.png", "Router: RM-ALNAL-801", "-33.997284708606294", "151.02534966054492"});
            nodeData.put("Arrow4", new String[]{"images/arrow_dashboard.png", "Arrow", "FO Ethernet"});
            nodeData.put("Node5", new String[]{"Hobart-Node5", "images/router-60x60.png", "Router: RM-ALS-X3E1", "-33.96252987614009", "151.03678020296704"});
            nodeData.put("Arrow5", new String[]{"images/arrow_dashboard.png", "Arrow", "FO FE"});
            nodeData.put("Node6", new String[]{"Hobart-MiscTraffic-60x60", "images/MiscTraffic-60x60.png", "MiscTraffic: Client_B1932", "-33.94031364763832", "151.0361244711865"});
        } else if ("Darwin Broadband Link".equals(key)) {
            nodeData.put("Node1", new String[]{"Darwin-Node1", "images/MiscTraffic-60x60.png", "MiscTraffic: NewALP-VoIP-SonusSIP-06", "-12.47989322862029", "130.98392485020958"});
            nodeData.put("Arrow1", new String[]{"images/arrow_dashboard.png", "Arrow", "Alu Hybrid Default"});
            nodeData.put("Node2", new String[]{"Darwin-Node2", "images/router-60x60.png", "Router: RM-ALE22-X3E1", "-12.440610490349638", "130.9436643179675"});
            nodeData.put("Arrow2", new String[]{"images/arrow_dashboard.png", "Arrow", "FO Ethernet"});
            nodeData.put("Node3", new String[]{"Darwin-Node3", "images/wdm-60x60.png", "WDM:SUB-6432", "-12.437165549496648", "130.93308106736885"});
            nodeData.put("Arrow3", new String[]{"images/arrow_dashboard.png", "Arrow", "Huawei Hybrid 183Mbps"});
            nodeData.put("Node4", new String[]{"Darwin-Node4", "images/router-60x60.png", "Router: RM-ALSTA-X3E1", "-12.424246614256912", "130.8847949861796"});
            nodeData.put("Arrow4", new String[]{"images/arrow_dashboard.png", "Arrow", "FO Ethernet"});
            nodeData.put("Node5", new String[]{"Darwin-Node5", "images/wdm-60x60.png", "WDM:SHB-6800", "-12.430706161995328", "130.8528247499962"});
            nodeData.put("Arrow5", new String[]{"images/arrow_dashboard.png", "Arrow", "FO FE"});
            nodeData.put("Node6", new String[]{"Darwin-MiscTraffic-60x60", "images/MiscTraffic-60x60.png", "MiscTraffic: Client_B1052", "-12.437165549211961", "130.8325401863488"});
        } else if ("Perth Broadband Link".equals(key)) {
            nodeData.put("Node1", new String[]{"Perth-Node1", "images/MiscTraffic-60x60.png", "MiscTraffic: NewALP-VoIP-SonusSIP-07", "-31.949933132878538", "115.86388814969592"});
            nodeData.put("Arrow1", new String[]{"images/arrow_dashboard.png", "Arrow", "Alu Hybrid Default"});
            nodeData.put("Node2", new String[]{"Perth-Node2", "images/router-60x60.png", "Router: RM-ALNAL-801", "-31.973292002034473", "115.89512723599174"});
            nodeData.put("Arrow2", new String[]{"images/arrow_dashboard.png", "Arrow", "FO Ethernet"});
            nodeData.put("Node3", new String[]{"Perth-Node3", "images/wdm-60x60.png", "WDM: New-ALP", "-32.015951510818994", "115.92848422644325"});
            nodeData.put("Arrow3", new String[]{"images/arrow_dashboard.png", "Arrow", "Huawei Hybrid 183Mbps"});
            nodeData.put("Node4", new String[]{"Perth-Node4", "images/router-60x60.png", "Router: RM-LPL-821", "-32.050513601087", "115.97984340221781"});
            nodeData.put("Arrow4", new String[]{"images/arrow_dashboard.png", "Arrow", "FO Ethernet"});
            nodeData.put("Node5", new String[]{"Perth-Node5", "images/wdm-60x60.png", "WDM: AL-JALM-3300", "-32.11197492492186", "116.0121414408811"});
            nodeData.put("Arrow5", new String[]{"images/arrow_dashboard.png", "Arrow", "FO FE"});
            nodeData.put("Node6", new String[]{"Perth-MiscTraffic-60x60", "images/MiscTraffic-60x60.png", "MiscTraffic: Client_B8325", "-32.173843069472234", "116.04920476433587"});
        }
        return nodeData;
    }

    public static Map<String, String[]> getSubscribers(String link) {
        Map<String, String[]> subscribers = new HashMap<>();
        if ("Liverpool Broadband Link".equals(link)) {
            subscribers.put("ACME Corp", new String[] {"info@acme.com", "323 George St, Sydney"});
            subscribers.put("Tech Solutions Ltd", new String[] {"info@techsolutions.com", "246 Liverpool St, Sydney"});
            subscribers.put("Example Company", new String[] {"info@example.com", "123 Example St, Liverpool"});
            subscribers.put("XYZ Corporation", new String[] {"info@xyzcorp.com", "456 Example Ave, Liverpool"});
            subscribers.put("Liverpool Industries", new String[] {"info@liverpoolindustries.com", "789 Liverpool Rd, Liverpool"});
            subscribers.put("Connect IT Services", new String[] {"info@connectit.com", "555 High St, Liverpool"});
        } else if ("Palmestron City Broadband Link".equals(link)) {
            subscribers.put("City IT Solutions", new String[] {"info@cityit.com", "1 Palmestron Ave, Palmestron City"});
            subscribers.put("Data Innovations Inc", new String[] {"info@datainnovations.com", "456 Broad St, Palmestron City"});
            subscribers.put("Palmestron Tech Group", new String[] {"info@palmestrontech.com", "789 Palm Dr, Palmestron City"});
            subscribers.put("Citywide Enterprises", new String[] {"info@citywideenterprises.com", "101 Centre St, Palmestron City"});
            subscribers.put("Palmestron Services Ltd", new String[] {"info@palmestronservices.com", "123 Central Ave, Palmestron City"});
            subscribers.put("Tech Pro Solutions", new String[] {"info@techprosolutions.com", "567 East Rd, Palmestron City"});
        } else if ("Sydney Harbour Broadband Link".equals(link)) {
            subscribers.put("Harbour Tech Solutions", new String[] {"info@harbourtech.com", "789 Harbour Dr, Sydney"});
            subscribers.put("Sydney Enterprises", new String[] {"info@sydneyenterprises.com", "345 Bridge Rd, Sydney"});
            subscribers.put("Sydney Harbour Group", new String[] {"info@sydneyharbourgroup.com", "101 Harbour St, Sydney"});
            subscribers.put("Sydney Networking Solutions", new String[] {"info@sydneynetworking.com", "456 Harbour Ave, Sydney"});
            subscribers.put("Harbour IT Services", new String[] {"info@harbourit.com", "123 Harbour Rd, Sydney"});
            subscribers.put("Sydney Innovations Ltd", new String[] {"info@sydneyinnovations.com", "567 Harbour St, Sydney"});
        } else if ("Adelaide Broadband Link".equals(link)) {
            subscribers.put("Adelaide Solutions Group", new String[] {"info@adelaidesolutions.com", "101 Adelaide Ave, Adelaide"});
            subscribers.put("South Coast IT", new String[] {"info@southcoastit.com", "789 Coastal St, Adelaide"});
            subscribers.put("Adelaide Tech Innovations", new String[] {"info@adelaideinnovations.com", "456 Adelaide Rd, Adelaide"});
            subscribers.put("Adelaide Networks Ltd", new String[] {"info@adelaide-networks.com", "123 Adelaide Ave, Adelaide"});
            subscribers.put("Adelaide IT Services", new String[] {"info@adelaideit.com", "567 Central St, Adelaide"});
            subscribers.put("Adelaide Systems Ltd", new String[] {"info@adelaidesystems.com", "789 North Ave, Adelaide"});
        } else if ("Revesby Sydney Broadband Link".equals(link)) {
            subscribers.put("Sydney West Solutions", new String[] {"info@sydneywest.com", "12 West Rd, Revesby"});
            subscribers.put("East Coast IT", new String[] {"info@eastcoastit.com", "567 East St, Revesby"});
            subscribers.put("Revesby Networks Ltd", new String[] {"info@revesbynetworks.com", "101 Revesby Ave, Revesby"});
            subscribers.put("Revesby IT Solutions", new String[] {"info@revesbyit.com", "456 Revesby Rd, Revesby"});
            subscribers.put("Westside Technologies", new String[] {"info@westside.com", "123 Westside Ave, Revesby"});
            subscribers.put("Revesby Systems Ltd", new String[] {"info@revesbysystems.com", "789 Revesby St, Revesby"});
        } else if ("Darwin Broadband Link".equals(link)) {
            subscribers.put("Darwin Tech Group", new String[] {"info@darwintech.com", "1 Darwin Rd, Darwin"});
            subscribers.put("Northern Innovations", new String[] {"info@northerninnovations.com", "789 Northern St, Darwin"});
            subscribers.put("Darwin Solutions Inc", new String[] {"info@darwinsolutions.com", "456 Darwin Rd, Darwin"});
            subscribers.put("Darwin IT Services", new String[] {"info@darwinitservices.com", "101 Darwin Ave, Darwin"});
            subscribers.put("Darwin Networks Ltd", new String[] {"info@darwin-networks.com", "123 Darwin St, Darwin"});
            subscribers.put("Darwin Enterprises", new String[] {"info@darwinenterprises.com", "567 Darwin Ave, Darwin"});
        } else if ("Perth Broadband Link".equals(link)) {
            subscribers.put("Perth IT Solutions", new String[] {"info@perthit.com", "1 Perth St, Perth"});
            subscribers.put("Western Australia Tech", new String[] {"info@watech.com", "789 WA Ave, Perth"});
            subscribers.put("Perth Networks Ltd", new String[] {"info@perthnetworks.com", "456 Perth St, Perth"});
            subscribers.put("Perth Innovations Inc", new String[] {"info@perthinnovations.com", "101 WA Rd, Perth"});
            subscribers.put("Perth IT Services", new String[] {"info@perthitservices.com", "123 Perth Ave, Perth"});
            subscribers.put("Perth Systems Ltd", new String[] {"info@perthsystems.com", "567 Perth St, Perth"});
        }
        return subscribers;
    }


}
