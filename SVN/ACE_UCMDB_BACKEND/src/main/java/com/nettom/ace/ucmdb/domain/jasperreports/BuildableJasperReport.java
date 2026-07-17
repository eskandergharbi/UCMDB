
package com.nettom.ace.ucmdb.domain.jasperreports;

import java.io.File;

import net.sf.dynamicreports.jasper.builder.JasperReportBuilder;

public interface BuildableJasperReport {
	public File buildReport();

	public boolean isViewAvailable();

	public /*JPanel*/ Object getReportPanel();

	public JasperReportBuilder getReportBuilder();

	public String getReportName();

}
