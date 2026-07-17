
package com.nettom.ace.ucmdb.domain.jasperreports;

import net.sf.dynamicreports.jasper.builder.JasperReportBuilder;
import net.sf.jasperreports.view.JRViewer;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.model.networkservice.enums.NetworkServiceTechnology;

import net.sf.dynamicreports.report.builder.FieldBuilder;
import net.sf.dynamicreports.report.builder.column.ComponentColumnBuilder;
import net.sf.dynamicreports.report.builder.component.HorizontalListBuilder;
import net.sf.dynamicreports.report.builder.component.ImageBuilder;
import net.sf.dynamicreports.report.builder.component.VerticalListBuilder;
import net.sf.dynamicreports.report.builder.style.StyleBuilder;
import net.sf.dynamicreports.report.constant.HorizontalAlignment;
import net.sf.dynamicreports.report.constant.Markup;
import net.sf.dynamicreports.report.builder.DynamicReports;

import static net.sf.dynamicreports.report.builder.DynamicReports.cmp;
import static net.sf.dynamicreports.report.builder.DynamicReports.col;
import static net.sf.dynamicreports.report.builder.DynamicReports.field;
import static net.sf.dynamicreports.report.builder.DynamicReports.report;
import static net.sf.dynamicreports.report.builder.DynamicReports.stl;
import static net.sf.dynamicreports.report.builder.DynamicReports.type;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import java.io.File;
import java.net.URL;

public class NetworkServiceProvisionningWoReport extends AbstractBuildableJasperReport {

	private static final Log log = LogFactory.getLog(NetworkServiceProvisionningWoReport.class);
	private final String WOLOGO = "/static/images/Omantel-LOGO.png";

	private final static int LINE_BREAK_LENGHT = 12;
	
	private TransferredNetworkServiceProvisionningWOInfo serviceProvisionning;
	
		//-----------------------------------------------RequestDeatils--------------------------------------------------
		private final String requestFromLbl = UcmdbI18nManager.getText("ucmdb.networkservice.request.requestfrom");
		private final String requestDateLbl  = UcmdbI18nManager.getText("ucmdb.networkservice.request.requestdate");
		private final String refNoLbl  = UcmdbI18nManager.getText("ucmdb.networkservice.request.refno");
		private final String letterRegNoLbl  = UcmdbI18nManager.getText("ucmdb.networkservice.request.letterReg");
		private final String subjectLbl  = UcmdbI18nManager.getText("ucmdb.networkservice.request.subject");
		private final String modifyByLbl  = UcmdbI18nManager.getText("ucmdb.networkservice.request.modifiedby");
		private final String modifyDateLbl  = UcmdbI18nManager.getText("ucmdb.networkservice.request.modifydate");
		
		//---------------------------------------------ServiceDetails-----------------------------------------------------
		private final String serviceTypeLbl=UcmdbI18nManager.getText("ucmdb.networkservice.details.servicetype");
		private final String backConnectionLbl=UcmdbI18nManager.getText("ucmdb.networkservice.details.backtobackconn");
		private final String createdByLbl=UcmdbI18nManager.getText("ucmdb.networkservice.request.createdby");
		private final String externalCircuitIdLbl=UcmdbI18nManager.getText("ucmdb.networkservice.details.externalcircuitid");
		private final String customerNameLbl=UcmdbI18nManager.getText("ucmdb.networkservice.details.customername");
		private final String remarkLbl=UcmdbI18nManager.getText("ucmdb.networkservice.details.remark");
		private final String serviceAccountLbl=UcmdbI18nManager.getText("ucmdb.networkservice.details.serviceaccountno");
		private final String bandwidthLbl=UcmdbI18nManager.getText("ucmdb.networkservice.details.bandwidth");
		private final String createdDateLbl=UcmdbI18nManager.getText("ucmdb.networkservice.request.createdate");
		private final String externalBearerIdLbl=UcmdbI18nManager.getText("ucmdb.networkservice.details.externalbearerid");
		private final String siteNameLbl=UcmdbI18nManager.getText("ucmdb.networkservice.details.sitename");
		private final String siteCommentLbl=UcmdbI18nManager.getText("ucmdb.networkservice.details.sitecomment");

		private Map<String,JasperReportBuilder> reportsByWorkOrderNumber;

		public NetworkServiceProvisionningWoReport(TransferredNetworkServiceProvisionningWOInfo serviceProvisionningList, WorkorderConfiguration filter,Map<String,JasperReportBuilder> reportsByWorkOrderNumber) {
			super(filter, "InterfaceConfiguration");
			this.serviceProvisionning = serviceProvisionningList;
			this.reportsByWorkOrderNumber=reportsByWorkOrderNumber;
		}

		private JasperReportBuilder createRequestDetailsReport(TransferredNetworkServiceProvisionningWOInfo info) {
			FieldBuilder<String> requesterField = field("requester", type.stringType());
			FieldBuilder<String> requestDateField = field("requestDate", type.stringType());
			FieldBuilder<String> subjectField = field("subject", type.stringType());


			VerticalListBuilder mainTable = cmp.verticalList(createNodeRow(requestFromLbl, requesterField), createNodeRow(requestDateLbl, requestDateField), createNodeRow(subjectLbl, subjectField)).setStyle(
					stl.style().setBorder(stl.penThin()));
			FieldBuilder<String> refNbField = field("refNb", type.stringType());
			FieldBuilder<String> letterRegNbField = field("letterRegNb", type.stringType());

			VerticalListBuilder additionalTable = cmp.verticalList(createNodeRow(refNoLbl, refNbField), createNodeRow(letterRegNoLbl, letterRegNbField)).setStyle(
					stl.style().setBorder(stl.penThin()));

			VerticalListBuilder emptyList = cmp.verticalList();
			ComponentColumnBuilder column1 = col.componentColumn("mainTable", mainTable);
			ComponentColumnBuilder column2 = col.componentColumn("additionalTable", additionalTable);
			Collection<TransferredNetworkServiceProvisionningWOInfo> infos =new ArrayList<>();
			infos.add(info);
			if(NetworkServiceTechnology.SDH.equals(info.getTechnology()) || NetworkServiceTechnology.SDH_HP.equals(info.getTechnology())){
				ComponentColumnBuilder emptyColumn = col.componentColumn("emptyColumn", emptyList);
				report = report().setTemplate(Templates.reportTemplate)
						.fields(requesterField, requestDateField, subjectField, refNbField, letterRegNbField)
						.columns(column1, emptyColumn.setWidth(10), column2)
						.title(Templates.createTitle2Component(UcmdbI18nManager.getText("ucmdb.networkservice.request.details.title")))
						.setDataSource(infos)
						.setShowColumnTitle(false);
			}else{
				report = report().setTemplate(Templates.reportTemplate)
						.fields(requesterField, requestDateField, subjectField)
						.columns(column1)
						.title(Templates.createTitle2Component(UcmdbI18nManager.getText("ucmdb.networkservice.request.details.title")))
						.setDataSource(infos)
						.setShowColumnTitle(false);
			}

			return report;
		}
		private VerticalListBuilder createServiceDetailsReport(TransferredNetworkServiceProvisionningWOInfo info) {

			FieldBuilder<String> serviceTypeField = field("serviceType", type.stringType());
			FieldBuilder<String> backConnectionField = field("backConnection", type.stringType());
			FieldBuilder<String> createdByField = field("createdBy", type.stringType());
			FieldBuilder<String> externalCircuitIdField = field("externalCircuitId", type.stringType());
			FieldBuilder<String> customerNameField = field("customerName", type.stringType());
			FieldBuilder<String> remarkField = field("remark", type.stringType());
			FieldBuilder<String> serviceAccountField = field("serviceAccount", type.stringType());
			FieldBuilder<String> bandwidthField = field("bandwidth", type.stringType());
			FieldBuilder<String> externalBearerIdField = field("externalBearerId", type.stringType());
			FieldBuilder<String> siteNameField = field("siteName", type.stringType());
			FieldBuilder<String> siteCommentField = field("siteComment", type.stringType());
			FieldBuilder<String> createdDateField = field("createdDate", type.stringType());
			FieldBuilder<String> modifyByField = field("modifyBy", type.stringType());
			FieldBuilder<String> modifyDateField = field("modifyDate", type.stringType());
			VerticalListBuilder leftTable;
			VerticalListBuilder rightTable ;
			
			if(NetworkServiceTechnology.SDH.equals(info.getTechnology()) || NetworkServiceTechnology.SDH_HP.equals(info.getTechnology())){

				leftTable=cmp.verticalList(
						createNodeRow(serviceTypeLbl, serviceTypeField), createNodeRow(backConnectionLbl, backConnectionField), createNodeRow(createdByLbl, createdByField),createNodeRow(modifyByLbl, modifyByField),
						createNodeRow(externalCircuitIdLbl, externalCircuitIdField)
						).setStyle(stl.style().setBorder(stl.penThin()));

				rightTable=cmp.verticalList(
						createNodeRow(serviceAccountLbl, serviceAccountField), createNodeRow(bandwidthLbl, bandwidthField),
						createNodeRow(createdDateLbl, createdDateField),createNodeRow(modifyDateLbl, modifyDateField), createNodeRow(externalBearerIdLbl, externalBearerIdField)
						).setStyle(stl.style().setBorder(stl.penThin()));
			}else{
				leftTable=cmp.verticalList(
						createNodeRow(serviceTypeLbl, serviceTypeField), createNodeRow(backConnectionLbl, backConnectionField), createNodeRow(createdByLbl, createdByField),createNodeRow(modifyByLbl, modifyByField),
						 createNodeRow(siteNameLbl, siteNameField)
						).setStyle(stl.style().setBorder(stl.penThin()));

				rightTable=cmp.verticalList(
						createNodeRow(serviceAccountLbl, serviceAccountField), createNodeRow(bandwidthLbl, bandwidthField),
						createNodeRow(createdDateLbl, createdDateField),createNodeRow(modifyDateLbl, modifyDateField), createNodeRow(siteCommentLbl, siteCommentField)
						).setStyle(stl.style().setBorder(stl.penThin()));
			}

			ComponentColumnBuilder leftTableColumn = col.componentColumn("leftTable", leftTable);
			ComponentColumnBuilder rightTableColumn = col.componentColumn("rightTable", rightTable);
			Collection<TransferredNetworkServiceProvisionningWOInfo> infos =new ArrayList<>();
			infos.add(info);
			report = report().setTemplate(Templates.reportTemplate)
					.fields(serviceTypeField, backConnectionField, createdByField, externalCircuitIdField,serviceAccountField,bandwidthField,
							externalBearerIdField,siteNameField,siteCommentField,createdDateField)
					.columns(leftTableColumn, rightTableColumn)
					.title(Templates.createTitle2Component(UcmdbI18nManager.getText("ucmdb.networkservice.service.details.title")))
					.setDataSource(infos)
					.setShowColumnTitle(false);
			
			VerticalListBuilder customerRemarkmainTable = cmp.verticalList(createNodeRowWithWidth(customerNameLbl, customerNameField,20), createNodeRowWithWidth(remarkLbl, remarkField,20)).setStyle(
					stl.style().setBorder(stl.penThin()));
			JasperReportBuilder customerRemarkreport = report().setTemplate(Templates.reportTemplate)
					.fields(customerNameField, remarkField)
					.columns(col.componentColumn("", customerRemarkmainTable))
					.setDataSource(infos)
					.setShowColumnTitle(false);

			return cmp.verticalList(cmp.subreport(report),cmp.subreport(customerRemarkreport));
		}
		private HorizontalListBuilder createEmptyNodeRow(){
			StyleBuilder nameStyle = stl.style().bold().setLeftPadding(5).setRightBorder(stl.penThin());
			StyleBuilder valueStyle = stl.style().setHorizontalAlignment(HorizontalAlignment.LEFT);
			return cmp.horizontalList(cmp.text("").setStyle(nameStyle).setWidth(50).setHeight(25), 
					cmp.horizontalGap(7), 
					cmp.text("").setStyle(valueStyle).setStyle(stl.style().setMarkup(Markup.HTML)))
					.setStyle(stl.style().setBorder(stl.penThin()));
		}


		private HorizontalListBuilder createNodeRow(String label, FieldBuilder<?> field){
			return createNodeRowWithWidth(label, field,51);
		}

		private HorizontalListBuilder createNodeRowWithWidth(String label, FieldBuilder<?> field,int width) {
			StyleBuilder nameStyle = stl.style().bold().setLeftPadding(5).setRightBorder(stl.penThin());
			StyleBuilder valueStyle = stl.style().setHorizontalAlignment(HorizontalAlignment.LEFT);
			return cmp.horizontalList(cmp.text(label).setStyle(nameStyle).setWidth(width).setHeight(25), 
					cmp.horizontalGap(7), 
					cmp.text(field).setStyle(valueStyle).setStyle(stl.style().setMarkup(Markup.HTML)))
					.setStyle(stl.style().setBorder(stl.penThin()));
		}

		private ImageBuilder createImage(TransferredNetworkServiceProvisionningWOInfo info) {
			File f = new File(System.getProperty("java.io.tmpdir"));
			String fileName = f.getPath() + "/_topology_" + info.getaEndNode() + ".png";
			ImageBuilder img = null;
			//NodeDiagramPanel connectivityView = initNodeDiagramPanel(info);
			/*if(connectivityView==null)
				return null;
			connectivityView.exportToImage(fileName);
			*/
			try {
				BufferedImage image = ImageIO.read(new File(fileName));
				ImageIcon icon = new ImageIcon(image);
				int width = icon.getIconWidth();
				int height = icon.getIconHeight();
				img = cmp.image(image).setDimension(width, height);				
			}
			catch(Exception e) {
				log.error("Error While Loading image"+e.getMessage());
			}
			return img.setHorizontalAlignment(HorizontalAlignment.CENTER);
			//return img;
		}

		private ImageBuilder loadImage(String logoImage) {
		    ImageBuilder img = null;
		    if (logoImage == null || logoImage.isEmpty()) {
		        log.error("Logo image path is null or empty");
		        return null;
		    }
		    try {
		        URL imageUrl = getClass().getResource(logoImage);
		        if (imageUrl == null) {
		            throw new Exception("Failed to load image: " + logoImage);
		        }
		        BufferedImage image = ImageIO.read(imageUrl);
		        if (image == null) {
		            throw new Exception("Failed to load image: " + logoImage);
		        }
		        ImageIcon icon = new ImageIcon(image);
		        int width = icon.getIconWidth() / 3;
		        int height = icon.getIconHeight() / 3;
		        img = cmp.image(image).setDimension(width, height);
		    } catch (Exception e) {
		        log.error("Error While Loading image: " + e.getMessage());
		        return null;
		    }
		    return img.setHorizontalAlignment(HorizontalAlignment.RIGHT);
		}
		private VerticalListBuilder connectionDetailsReport(TransferredNetworkServiceProvisionningWOInfo info) throws Exception{
			HorizontalListBuilder horBuilder=cmp.horizontalList();
			FieldBuilder<String> connectionDetailsAEndDataField = field("connectionDetailsAEndData", type.stringType());
			FieldBuilder<String> connectionDetailsZEndDataField = field("connectionDetailsZEndData", type.stringType());
			horBuilder.add(cmp.verticalList(cmp.verticalGap(10),cmp.text(connectionDetailsAEndDataField).setStyle(stl.style().setFontSize(8))).setFixedHeight(100),createImage(info),cmp.verticalList(cmp.verticalGap(10),cmp.text(connectionDetailsZEndDataField).setStyle(stl.style().setFontSize(8)).setFixedHeight(100)));
			return cmp.verticalList(Templates.createTitleComponent(UcmdbI18nManager.getText("ucmdb.networkservice.service.trafficplan.title")),horBuilder);
		}
		public static String addNewLinesEveryNCharacter(String String,int n){
			if(String==null)
				return null;
			if(String.length()<n)
				return String;
			return String.replaceAll("(.{"+n+"})", "$1\n");
		}

		/*private ServiceProvisioningNodeDiagramPanel initNodeDiagramPanel(LightNetworkServiceProvisionningWOInfo info){
			if(info.getaEndNode()!=null && info.getzEndNode()!=null && info.getaEndAggPort()!=null && info.getaEndAggPort()!=null) {
				NetworkViewEditorData	networkViewEditorData=new NetworkViewEditorData();
				Map<String, LVNode> nodesMap=new HashMap<String, LVNode>(); 
				LVNode aLVNode=null;
				LVNode zLVNode=null;
				if(info.getaEndNode()!=null){
					aLVNode= new LVNode(info.getaEndNode().getID_NPT(), info.getaEndNode().getObjectId(), info.getaEndNode().getName(), info.getaEndNode().getNodeType(),info.getaEndNode().getTypeCategory()!=null? info.getaEndNode().getTypeCategory().toString():"", "<html></html>");
					nodesMap.put(info.getaEndNode().getID_NPT(), aLVNode);
				}
				String zEndPortKey = info.getzEndAggPort().getKey();
				String zEndPortDesc = info.getzEndAggPort().getDescription();
				if(info.getzEndNode()!=null){
					zLVNode=new LVNode(info.getzEndNode().getID_NPT(), info.getzEndNode().getObjectId(), info.getzEndNode().getName(), info.getzEndNode().getNodeType(),info.getzEndNode().getTypeCategory()!=null? info.getzEndNode().getTypeCategory().toString():"", "<html></html>");
					Boolean aNodeEqZNode= aLVNode!=null && aLVNode.getName()!=null && aLVNode.getName().equalsIgnoreCase(zLVNode.getName());
					if(aNodeEqZNode){
						Boolean areIPsHavingSamePorts = (NetworkServiceTechnology.IP.equals(info.getTechnology()) && (info.getaEndAggPort().getKey() != null&& info.getaEndAggPort().getKey().equalsIgnoreCase(info.getzEndAggPort().getKey())));
						if (areIPsHavingSamePorts){
							zLVNode.setName("");
							zLVNode.setNodeType(PossibleNodeType.MPI);
							zEndPortKey = "";
							zEndPortDesc="";
						}
						else {
							Boolean areSDHsHavingSameTribPorts = ((NetworkServiceTechnology.SDH.equals(info.getTechnology())|| NetworkServiceTechnology.SDH_HP.equals(info.getTechnology())))
									&& (info.getConnectionDetailsAEndData()!=null && info.getConnectionDetailsAEndData().equalsIgnoreCase(info.getConnectionDetailsZEndData()));
							
							if(areSDHsHavingSameTribPorts){					
								Boolean haveSameAggPorts = true;
								if(info.getaEndAggPort().getKey() != null && info.getzEndAggPort().getKey() != null && !info.getaEndAggPort().getKey().equalsIgnoreCase(info.getzEndAggPort().getKey()))
									haveSameAggPorts = false;

								if(haveSameAggPorts){
									zLVNode.setName("");
									zLVNode.setNodeType(PossibleNodeType.MPI);
									info.setConnectionDetailsZEndData("");
									zEndPortKey = "";
									zEndPortDesc="";
								}
							}
						}
					}
					nodesMap.put(info.getzEndNode().getID_NPT(),zLVNode);
				}

				Map<String, LVLink> linksMap = new HashMap<String, LVLink>();
				linksMap.put(info.getaEndAggPort().getKey(),new LVLink(aLVNode,zLVNode,"",aLVNode.getName()+"-"+zLVNode.getName(),addNewLinesEveryNCharacter( info.getaEndAggPort().getDescription(),LINE_BREAK_LENGHT), addNewLinesEveryNCharacter(zEndPortDesc,LINE_BREAK_LENGHT), "", "", "", "", "", "", info.getaEndAggPort().getKey(),
						zEndPortKey, "",info.getLinkData(), false, "", "","", "",
						"", "", "", "", "", null)) ;
				Map<String, Set<String>> telecomNodeLinksMap=new HashMap<String, Set<String>>();
				Set<String>interfaceids=new HashSet<String>();
				interfaceids.add(info.getaEndAggPort().getKey());
				if(info.getaEndNode()!=null)
					telecomNodeLinksMap.put(info.getaEndNode().getID_NPT(), interfaceids);
				if(info.getzEndNode()!=null)
					telecomNodeLinksMap.put(info.getzEndNode().getID_NPT(), interfaceids);
				LVData lvdata=new LVData(NetworkViewType.CUSTOM_NETWORK_VIEW, nodesMap, linksMap, telecomNodeLinksMap);
				networkViewEditorData.setLvData(lvdata);
				CustomNetworkView view=	new CustomNetworkView();
				view.setNetworkViewName(NetworkViewType.CUSTOM_NETWORK_VIEW.toString());
				networkViewEditorData.setNetworkView(view);
				ServiceProvisioningNodeDiagramPanel nodeDiagramPanel=new ServiceProvisioningNodeDiagramPanel(info.getaEndNode().getID_NPT(), info.getaEndNode().getName(),info.getaEndNode().getTypeCategory()!=null? info.getaEndNode().getTypeCategory().toString():"", networkViewEditorData);
				return nodeDiagramPanel;
			}
			return null;
		}
		*/
		@Override
		protected JasperReportBuilder buildReportBuilder() {
			VerticalListBuilder mainReportList = cmp.verticalList();
			VerticalListBuilder subreportList = cmp.verticalList(Templates.createTitleComponent(serviceProvisionning.getTitle()));

			subreportList.add(cmp.subreport(createRequestDetailsReport(serviceProvisionning)),cmp.verticalGap(10));
			VerticalListBuilder connectionDetailsReport;
			try {
				connectionDetailsReport = connectionDetailsReport(serviceProvisionning);
				subreportList.add(connectionDetailsReport,cmp.verticalGap(10));
			} catch (Exception e) {
				log.error("Error While Loading Connection Details Report "+e.getMessage());
			}

			subreportList.add(createServiceDetailsReport(serviceProvisionning),cmp.verticalGap(10));
			subreportList.add(cmp.text(UcmdbI18nManager.getText("ucmdb.networkservice.generateWo.msg")).setStyle(stl.style().underline().italic()).setHorizontalAlignment(HorizontalAlignment.CENTER));
			addCommentComponent(subreportList);
			mainReportList.add(subreportList);	
			mainReportList.add(cmp.pageBreak());
			Collection<TransferredNetworkServiceProvisionningWOInfo> infos =new ArrayList<>();
			infos.add(serviceProvisionning);
			JasperReportBuilder report= report()
					.setReportName(getReportName())
					.setTemplate(Templates.reportTemplate)
					.title(cmp.verticalList(loadImage(WOLOGO),Templates.createTitle2Component(UcmdbI18nManager.getText("ucmdb.networkservice.provisioning.title"))))
					.detail(mainReportList)
					.setDataSource(infos);
			if(reportsByWorkOrderNumber!=null)
				reportsByWorkOrderNumber.put(serviceProvisionning.getTitle(),report);
			return report;
		}
}
