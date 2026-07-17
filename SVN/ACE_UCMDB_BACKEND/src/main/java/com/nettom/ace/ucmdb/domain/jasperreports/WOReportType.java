package com.nettom.ace.ucmdb.domain.jasperreports;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public enum WOReportType {
	
	COVER_PAGE(0), GLOBAL_REPORT(1), BOM(4), TOPOLOGY(7), META_INFO(8), INTERFACE(9), VPN(10), TRAFFIC(11), ROUTING(12), NEIGHBORING(13), BGP_ROUTE_REFLECTOR(16), LAMBDA_ROUTE(14), LAMBDA_SERVICE(15), MW_CONFIGURATION(
	        16), PASSIVE_ELEMENT(3), CUSTOM_VIEW(6),PROVISIONING(17), ROUTEMAP(18), ELINE(19),QOS(20),CUSTOMER_SERVICE(5);
	
	private Integer defaultOrder = 0;
	
	private WOReportType(Integer defaultOrder) {
		this.defaultOrder = defaultOrder;
	}
	
	public boolean supportsMultipleReports() {
		
		switch (this)
		{
			case LAMBDA_ROUTE:
			case LAMBDA_SERVICE:
			case MW_CONFIGURATION:
			case CUSTOM_VIEW:
				return true;
			default:
				return false;
		}
	}
	
	public String getDisplayName() {
		
		switch (this)
		{
			case COVER_PAGE:
				return "Cover Page";
			case GLOBAL_REPORT:
				return "Global Report";
			case BOM:
				return "BoM";
			case TOPOLOGY:
				return "Topology";
			case META_INFO:
				return "Meta Information";
			case INTERFACE:
				return "Interface configuration";
			case VPN:
				return "VPN";
			case TRAFFIC:
				return "Traffic";
			case ROUTING:
				return "Routing Reports";
			case NEIGHBORING:
				return "Neighboring Record";
			case BGP_ROUTE_REFLECTOR:
				return "BGP Route Reflector";
			case LAMBDA_ROUTE:
				return "Lambda Route Reports";
			case LAMBDA_SERVICE:
				return "Lambda Service Reports";
			case MW_CONFIGURATION:
				return "MW Configuration Report";
			case PASSIVE_ELEMENT:
				return "Passive Elements";
			case CUSTOM_VIEW:
				return "Custom Views";
			case PROVISIONING:
				return "Provisioning";
			case ROUTEMAP:
				return "Route Policy";
			case ELINE:
				return "E-Line";
			case QOS:
				return "QOS";
			case CUSTOMER_SERVICE:
				return "Customer Service";
			default:
				return "";
		}
		
	}
	
	public static List<WOReportType> getDefaultList() {
		
		ArrayList<WOReportType> result = new ArrayList<WOReportType>();
		
		for (WOReportType type : WOReportType.values())
			result.add(type);
		
		Collections.sort(result, new Comparator<WOReportType>() {
			
			@Override
			public int compare(WOReportType o1, WOReportType o2) {
				return o1.getDefaultOrder().compareTo(o2.getDefaultOrder());
			}
			
		});
		return result;
	}
	
	public Integer getDefaultOrder() {
		return defaultOrder;
	}
	
	public String toString() {
		return getDisplayName();
	}
	
}

