
package com.nettom.ace.ucmdb.domain.jasperreports;

import static net.sf.dynamicreports.report.builder.DynamicReports.cmp;
import static net.sf.dynamicreports.report.builder.DynamicReports.stl;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import net.sf.dynamicreports.jasper.builder.JasperReportBuilder;
import net.sf.dynamicreports.report.builder.component.VerticalListBuilder;
import net.sf.dynamicreports.report.builder.style.StyleBuilder;
import net.sf.dynamicreports.report.constant.Markup;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.view.JRViewer;

public abstract class AbstractBuildableJasperReport implements BuildableJasperReport {
	
	private static final Log log = LogFactory.getLog(AbstractBuildableJasperReport.class);
	
	protected JasperReportBuilder report;
	protected CommissioningReportJRViewer reportViewer;
	protected WorkorderConfiguration workorderConfiguration;
	protected String reportName;
	protected WOReportType reportType;
	
	
	public AbstractBuildableJasperReport(WorkorderConfiguration workorderConfiguration, String reportName) {
		this.workorderConfiguration = workorderConfiguration;
		this.reportName = reportName;
	}
	
	@Override
	final public File buildReport() {
		report = buildReportBuilder();
		JasperPrint jasperPrint;
		File file=new File(reportName+".pdf");
		FileOutputStream fileOutputStream=null ;
		try
		{     fileOutputStream=new FileOutputStream(file) ;
			  report.toPdf(fileOutputStream);
 			//JRViewerCommentSupport commentSupport = getJrViewerCommentSupport();
			//reportViewer = new CommissioningReportJRViewer(jasperPrint, commentSupport);
			redrawViewPanel();
		}
		catch(Exception e)
		{   
			log.error(e.getMessage(), e);
		}finally {
			try {
				
				fileOutputStream.close();
				
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return file;
		}
		
	}
	
	@Override
	public JasperReportBuilder getReportBuilder() {
		return report;
	}
	
	@Override
	public boolean isViewAvailable() {
		return reportViewer != null;
	}
	
	@Override
	public Object getReportPanel() {
		return null;
	}
	
	@Override
	public String getReportName() {
		return reportName;
	}
	
	private void redrawViewPanel() {
		/*viewPanel.removeAll();
		viewPanel.add(reportViewer);
		
		viewPanel.revalidate();
		viewPanel.repaint();*/
	}
	
	abstract protected JasperReportBuilder buildReportBuilder();
	
	protected JRViewerCommentSupport getJrViewerCommentSupport() {
		return new JRViewerCommentSupport() {
			
			@Override
			public void setComment(String comment) {
				if(workorderConfiguration != null && reportName != null)
				{
					String replacedtext = comment;
					Pattern REMOVE_TAGS = Pattern.compile("<.+?>");
					Matcher m = REMOVE_TAGS.matcher(replacedtext);
					replacedtext = m.replaceAll("");
					if(replacedtext.trim().isEmpty())
					{
						workorderConfiguration.getCommentsMap().remove(reportName);
					}
					else
					{
						workorderConfiguration.getCommentsMap().put(reportName, comment);
					}
					
					buildReport();
					redrawViewPanel();
				}
			}
			
			@Override
			public String getHtmlComment() {
				if(workorderConfiguration != null && reportName != null)
					return workorderConfiguration.getCommentsMap().get(reportName);
				return null;
			}
			
			@Override
			public String getComment() {
				if(workorderConfiguration != null && reportName != null)
					return workorderConfiguration.getCommentsMap().get(reportName);
				return null;
			}
		};
	}
	
	protected void addCommentComponent(VerticalListBuilder subReportList) {
		StyleBuilder htmlStyle = stl.style().setMarkup(Markup.HTML).setBackgroundColor(new Color(247, 252, 224)).setTopPadding(5).setBottomPadding(10);
		if(workorderConfiguration != null && reportName != null && workorderConfiguration.getCommentsMap().get(reportName) != null
		        && !workorderConfiguration.getCommentsMap().get(reportName).isEmpty())
		{
			String text = workorderConfiguration.getCommentsMap().get(reportName);
			subReportList.add(cmp.verticalGap(20), cmp.text("Comments:").setStyle(stl.style().bold().italic()), cmp.verticalGap(5));
			subReportList.add(cmp.text(text).setStyle(htmlStyle), cmp.verticalGap(20));
		}
	}
	
	public WOReportType getReportType() {
		return reportType;
	}
	
	public void setReportType(WOReportType reportType) {
		this.reportType = reportType;
	}
	
	/*protected JasperReportBuilder generateBoardCaptionReport(Collection<BoardCaptionInfo> ds) {
		
		if(!ds.isEmpty())
		{
			TextColumnBuilder<Integer> slotCol = col.column("Slot", "slot", type.integerType()).setHorizontalAlignment(HorizontalAlignment.LEFT).setWidth(30);
			TextColumnBuilder<String> boardTypeCol = col.column("BoardType", "boardType", type.stringType()).setHorizontalAlignment(HorizontalAlignment.LEFT).setWidth(30);
			TextColumnBuilder<String> captionCol = col.column("Caption", "caption", type.stringType()).setHorizontalAlignment(HorizontalAlignment.LEFT).setWidth(60);
			LinkedHashSet<TextColumnBuilder<?>> columns = new LinkedHashSet<TextColumnBuilder<?>>();
			columns.add(slotCol);
			columns.add(boardTypeCol);
			columns.add(captionCol);
			JasperReportBuilder builder = Templates.createReport(null, ds, columns);
			return builder;
		}
		return null;
	}*/
	
	/*protected JasperReportBuilder generateBoardCaptionReport(NodeCommissioningReportModel reportModel, int cabinet, int shelf) {
		
		Collection<BoardCaptionInfo> ds = new ArrayList<BoardCaptionInfo>();
		for (BoardCaptionInfo info : reportModel.getBoardCaptionInfos())
		{
			if(info.getCabinet() == cabinet && info.getShelf() == shelf)
				ds.add(info);
		}
		
		return generateBoardCaptionReport(ds);
	}
	
	protected GraphicalConfigurationPanel<?> preparePhysicalConfigurationPanel(String nodeId, String versionId) {
		
		VersionServiceGateway versionService = SelVersion.getVersionService();
		TelecomNodeBean<?> tel = versionService.getTelecomNode(versionId, nodeId);
		GraphicalConfigurationPanel<?> demandsPanel = null;
		ShowPhysicalConfigurationAction<?> showPhysicalConfigurationAction = new ShowPhysicalConfigurationAction<TelecomNodeBean<?>>(null, null, null, true, null, false);
		
		try
		{
			demandsPanel = showPhysicalConfigurationAction.showPhysicalConf(tel, false);
			if(demandsPanel != null)
			{
				if(!demandsPanel.isContentBuilt())
					demandsPanel.buildContent();
				if(demandsPanel.getConfigurationPanel() != null){
					demandsPanel.pack();
					JPanel pnl = demandsPanel.getConfigurationPanel().getComponent();
					pnl.setSize(pnl.getWidth() + 10, pnl.getHeight() + 10);
				}

			}
		}
		catch(Exception e)
		{
			//e.printStackTrace();
		}
		
		return demandsPanel;
	}
	*/
}
