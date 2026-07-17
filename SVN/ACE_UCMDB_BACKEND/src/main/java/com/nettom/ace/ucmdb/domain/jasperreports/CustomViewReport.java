/*
 * package com.nettom.ace.ucmdb.domain.jasperreports;
 * 
 * 
 * import static net.sf.dynamicreports.report.builder.DynamicReports.cmp; import
 * static net.sf.dynamicreports.report.builder.DynamicReports.report;
 * 
 * import java.awt.image.BufferedImage; import java.util.ArrayList; import
 * java.util.Collection; import java.util.HashMap; import
 * java.util.LinkedHashMap; import java.util.Map;
 * 
 *
 * 
 * import net.sf.dynamicreports.jasper.builder.JasperReportBuilder; import
 * net.sf.dynamicreports.report.builder.component.ComponentBuilder; import
 * net.sf.dynamicreports.report.builder.component.VerticalListBuilder; import
 * net.sf.dynamicreports.report.constant.ImageScale; import
 * net.sf.dynamicreports.report.constant.PageOrientation; import
 * net.sf.dynamicreports.report.constant.PageType;
 * 
 * 
 * 
 * public class CustomViewReport {
 * 
 * private Collection<LogicalViewData> logicalViewData; private
 * WorkorderConfiguration filter; private Map<String,
 * AbstractBuildableJasperReport> reports = new LinkedHashMap<String,
 * AbstractBuildableJasperReport>(); private static Map<String, BufferedImage>
 * cachedLogicalViewImages = new HashMap<String, BufferedImage>();
 * 
 * public CustomViewReport(Collection<LogicalViewData> logicalViewData,
 * WorkorderConfiguration filter) { this.logicalViewData = logicalViewData;
 * this.filter = filter; }
 * 
 * public JTabbedPane buildCustomViewsReport() {
 * 
 * JTabbedPane tabbedPane = new JTabbedPane();
 * 
 * final Collection<WOReportModel> ds = new ArrayList<WOReportModel>();
 * ds.add(new WOReportModel());
 * 
 * try { if(logicalViewData != null) { for (LogicalViewData
 * networkViewEditorData : logicalViewData) { CustomNetworkView customView =
 * (CustomNetworkView) networkViewEditorData.getNetworkView(); final String
 * networkViewName = customView.getNetworkViewName().replace(":", "-"); String
 * versionName =
 * NptServiceProvider.getInstance().getVersionService().getVersionName(
 * customView.getVersionId()); final String customViewKey = versionName + "_" +
 * networkViewName;
 * 
 * if(networkViewEditorData != null) { BufferedImage lvImage; if
 * (cachedLogicalViewImages.containsKey(customViewKey)){ lvImage =
 * cachedLogicalViewImages.get(customViewKey); } else {
 * NetworkViewGraphEditorPanel networkViewPanel = new
 * NetworkViewGraphEditorPanel(customView.getVersionId(), networkViewEditorData
 * , networkViewEditorData.getNetworkView().toString(), false); lvImage =
 * networkViewPanel.exportBufferedImage();
 * cachedLogicalViewImages.put(customViewKey, lvImage); } final BufferedImage
 * image = lvImage;
 * 
 * if(image != null) { AbstractBuildableJasperReport buildableJasperReport = new
 * AbstractBuildableJasperReport(filter, customViewKey) {
 * 
 * @Override protected JasperReportBuilder buildReportBuilder() {
 * VerticalListBuilder verticalListBuilder = cmp.verticalList();
 * 
 * ComponentBuilder<?, ?> s = Templates.createTitle2Component("Custom View:" +
 * networkViewName); verticalListBuilder.add(s);
 * addCommentComponent(verticalListBuilder); JasperReportBuilder report =
 * report().setReportName(getReportName()); report =
 * report.setPageFormat(PageType.A4, image.getWidth() < image.getHeight() ?
 * PageOrientation.PORTRAIT : PageOrientation.LANDSCAPE)
 * .detail(verticalListBuilder, cmp.verticalGap(5),
 * cmp.image(image).setImageScale(ImageScale.FILL_FRAME).setImageScale(
 * ImageScale.REAL_HEIGHT)); report = report.setDataSource(ds); return report; }
 * };
 * 
 * 
 * buildableJasperReport.buildReportViewer();
 * buildableJasperReport.setReportType(WOReportType.CUSTOM_VIEW);
 * reports.put(buildableJasperReport.getReportName(), buildableJasperReport);
 * tabbedPane.add(customViewKey, buildableJasperReport.getReportPanel()); } } }
 * }
 * 
 * } catch(Exception e) { e.printStackTrace(); }
 * 
 * return tabbedPane; }
 * 
 * public Map<String, AbstractBuildableJasperReport> getReports() { return
 * reports; }
 * 
 * public static void clearCachedLogicalViewImages(){
 * cachedLogicalViewImages.clear(); } }
 */