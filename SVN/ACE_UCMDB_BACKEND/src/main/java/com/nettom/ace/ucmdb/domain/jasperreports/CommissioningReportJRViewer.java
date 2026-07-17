
package com.nettom.ace.ucmdb.domain.jasperreports;

import java.io.InputStream;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.view.JRViewer;

public class CommissioningReportJRViewer extends JRViewer {

	public CommissioningReportJRViewer(InputStream is, boolean isXML) throws JRException {
		super(is, isXML);
		// TODO Auto-generated constructor stub
	}
	private static final long serialVersionUID = 1L;

	private JRViewerCommentSupport commentSupport;
	private Object setCommentBtn;

	
}
