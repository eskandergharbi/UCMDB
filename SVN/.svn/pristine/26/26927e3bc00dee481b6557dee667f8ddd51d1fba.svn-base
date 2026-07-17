package com.nettom.ace.ucmdb.ui.form;

import java.util.LinkedHashMap;
import java.util.Map;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.jasperreports.AbstractBuildableJasperReport;
import com.nettom.ace.ucmdb.domain.jasperreports.WOReportType;
import com.nettom.ace.ucmdb.domain.jasperreports.WorkorderConfiguration;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.tabs.Tabs;

public abstract class AbstractCommissioningReportPanel <T extends WorkorderConfiguration> extends Component{

	/**
	 * 
	 */
	private static final long serialVersionUID = -3827302402785997429L;
	
	protected final static String TAB_CAPTION_GLOBAL_REPORT = "Global Report";
	protected static final String TAB_CAPTION_BOM = UcmdbI18nManager.getText("ucmdb.commisionningReport.bom.title");
	protected static final String TAB_CAPTION_CUSTOMER_SERVICE = UcmdbI18nManager.getText("ucmdb.commisionningReport.customerservice.title");
	protected static final String TAB_CAPTION_TOPOLOGY = UcmdbI18nManager.getText("ucmdb.commisionningReport.report.topology.title");
	protected static final String TAB_CAPTION_METAINFO = UcmdbI18nManager.getText("ucmdb.commisionningReport.report.metInfo.title");
	protected static final String TAB_CAPTION_INTERFACE = UcmdbI18nManager.getText("ucmdb.commisionningReport.report.interfaceConfig.title");
	protected final static String TAB_CAPTION_COVER_PAGE = "Cover Page";
	protected final static String TAB_CAPTION_VPN = "VPN";
	protected final static String TAB_CAPTION_TRAFFIC = "Traffic";
	protected final static String TAB_CAPTION_ROUTING_REPORTS = "Routing Reports";
	protected final static String TAB_CAPTION_NEIGHBORING = "Neighboring Record";
	protected final static String TAB_CAPTION_BGP_ROUTE_REFLECTOR = "BGP Route Reflector";
	protected final static String TAB_CAPTION_CUSTOM_VIEWS = "Custom Views";
	protected final static String TAB_CAPTION_PASSIVE_ELEMENTS = "Passive Elements";
	protected final static String TAB_CAPTION_MW_CONFIGURATION = "MW Configuration Report";
	protected final static String TAB_CAPTION_PROVISIONING = "Provisioning";
	protected final static String TAB_CAPTION_QOS=UcmdbI18nManager.getText("ucmdb.qosConfigurationItem.qos");
	protected static final String TAB_ELINE = "E-Line";
	
	protected T configuration; 
	protected Tabs tabbedPanel;//JideTabbedPane
	//protected CoverPageInfo coverPageInfo;
	//protected CustomViewReport customViewTable;
	//protected JTabbedPane customViewPanel;
	
	
	private Map<String, AbstractBuildableJasperReport> reportsMap = new LinkedHashMap<String, AbstractBuildableJasperReport>();
	
	public AbstractCommissioningReportPanel() {
		//tabbedPanel = new JideTabbedPane();
		tabbedPanel = new Tabs();
	}
	
	
	final protected void addReport(String reportName,WOReportType reportType, AbstractBuildableJasperReport report) {
		report.setReportType(reportType);
		reportsMap.put(reportName, report); 
	}
	

}
