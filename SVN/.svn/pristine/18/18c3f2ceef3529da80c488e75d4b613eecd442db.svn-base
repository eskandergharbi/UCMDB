package com.nettom.ace.ucmdb.ui.page;

import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.dto.CircuitTrafficDetailsDto;
import com.nettom.ace.ucmdb.domain.dto.CircuitTrafficDetailsPageDto;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTraffic;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTrafficDestination;
import com.nettom.ace.ucmdb.domain.model.network.E1Cable;
import com.nettom.ace.ucmdb.domain.model.network.Node;
import com.nettom.ace.ucmdb.domain.model.network.Route;
import com.nettom.ace.ucmdb.domain.model.network.RouteHop;
import com.nettom.ace.ucmdb.domain.model.service.model.DetailTrLink;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class CircuitDetailsGraph extends HorizontalLayout {
	
	CircuitTraffic circuitTraffic;
	List<CircuitTrafficDetailsDto> circuitDetailsDtos;
	Map<Integer, List<DetailTrLink>> trLinkDetails;
	CircuitTrafficDetailsPageDto details;
	Route route;
	
	public CircuitDetailsGraph(CircuitTraffic circuitTraffic, CircuitTrafficDetailsPageDto details) {
		this.circuitTraffic = circuitTraffic;
		this.circuitDetailsDtos = details.getTrafficDetails();
		this.route = details.getRoute();
		this.trLinkDetails = details.getTrLinkDetails();
		
		this.details = details;
		add(getInInterface(),getPath(),	getOutInterface());
		
		getStyle()
    	.set("overflow-x", "auto")
    	.set("white-space", "nowrap");
		
		setWidthFull();
	}
	
	
	public VerticalLayout getInInterface() {
		VerticalLayout layout = new VerticalLayout();
		if(circuitTraffic.getInInterface() != null)
		{
			Label label = new Label("In Interface: " + circuitTraffic.getInInterface());
			label.getStyle().set("border", "1px solid lightblue").set("padding", "8px"); 
			layout.add(label);
		}
		
		if(circuitTraffic.getInTribDetail() != null && !circuitTraffic.getInTribDetail().isEmpty())
		{
			layout.add(new Label("In Trib Details: " + circuitTraffic.getInTribDetail()));
		}
		
//		if(detailRouteModel != null && detailRouteModel.getIntDdfPorts() != null && !detailRouteModel.getIntDdfPorts().isEmpty())
//		{
//			inInterfaces += "<b>In DDF Port:</b> " + detailRouteModel.getIntDdfPorts() + "&#32;&#32;&#32;<br/>";
//		}
		if(details != null && details.getInDdfPort() != null && !details.getInDdfPort().isEmpty())
		{
//			inInterfaces += "<b>In DDF Port:</b> " + detailRouteModel.getIntDdfPorts() + "&#32;&#32;&#32;<br/>";
			layout.add(new Label("Out Ddf Port: " + details.getInDdfPort()));
		}
		
		layout.setWidth(null); 
		layout.getStyle().set("white-space", "nowrap");
		
		return layout;
	}
	
	public VerticalLayout getOutInterface() {
		VerticalLayout layout = new VerticalLayout();
		if(circuitTraffic.getOutInterface() != null)
		{
			Label label = new Label("Out Interface: " + circuitTraffic.getOutInterface());
			label.getStyle().set("border", "1px solid lightblue").set("padding", "8px"); 
			layout.add(label);
		}
		
		if(circuitTraffic.getOutTribDetail() != null && !circuitTraffic.getOutTribDetail().isEmpty())
		{
			layout.add(new Label("In Trib Details: " + circuitTraffic.getOutTribDetail()));
		}
		
		if(details != null && details.getOutDdfPort() != null && !details.getOutDdfPort().isEmpty())
		{
//			inInterfaces += "<b>In DDF Port:</b> " + detailRouteModel.getIntDdfPorts() + "&#32;&#32;&#32;<br/>";
			layout.add(new Label("Out Ddf Port: " + details.getOutDdfPort()));
		}
		layout.setWidth(null); 
		layout.getStyle().set("white-space", "nowrap");
		return layout;
	}
	
	public VerticalLayout getSiteOrNodeLabel(Node object, boolean isIPRoute, boolean isDisplayActualDemand, Float actual, Float planned) {
		VerticalLayout layout = new VerticalLayout();
		
		Image img = null;
		String nodeName = "";
		String siteName = null;
		
//		if(object instanceof Site)
//		{
//			siteName = ((Site) object).getName();
//		}

			
		img = getPossibleNodeImageIcon(object.getNeType());
//		newimg = img.getScaledInstance(30, 30, java.awt.Image.SCALE_SMOOTH);
//		imgNode = new ImageIcon(newimg);
		layout.add(img);
		nodeName = object.getName();
			
//		String table = "<html><body><table><tr align='center'><td>" + nodeName + "</td></tr>";
		layout.add(new Label(nodeName));
		
		if(isDisplayActualDemand && planned != null)
		{
			String actualDemand = "Actual Demand : Not available";
			if(actual != null)
				actualDemand = "Actual Demand : " + actual;
			
			layout.add(new Label(actualDemand));
			layout.add(new Label("Planned Demand: " + planned));
//			table += "<tr align='center'><td>" + actualDemand + "</td></tr>";
//			table += "<tr align='center'><td>" + "Planned Demand : " + planned + "</td></tr>";
		}
//		table += "</table></body></html>";
			
//			nodeName = table;
			
//		}
//		if(siteName != null)
//		{
//			lbl = new JLabel("<html><b>" + captureText(siteName, 30) + "</b></html>");
//		}
//		else
//		{
//			lbl = new JLabel(nodeName, imgNode, JLabel.CENTER);
//			lbl.setVerticalTextPosition(JLabel.BOTTOM);
//			lbl.setHorizontalTextPosition(JLabel.CENTER);
//			if(isIPRoute)
//				setPopupMenu((TelecomNodeBean<?>) object, lbl, versionId,versionService);
//		}
		
		layout.setAlignItems(Alignment.CENTER);
		layout.setWidth(null); 
		layout.getStyle().set("white-space", "nowrap");
		return layout;
	}
	
 	public static Image getPossibleNodeImageIcon(PossibleNodeType nodeType) {
		switch (nodeType)
		{
		case IDU:
			return new Image("images/idularge.png", "idu");
		case BTS:
				return new Image("images/idularge.png", "bts");
		case BSC:
				return new Image("images/idularge.png", "bsc");
		case NodeB:
				return new Image("images/idularge.png", "nodeb");
		case RNC:
			return new Image("images/idularge.png", "rnc");
		case Router:
			return new Image("images/idularge.png", "router");
		case ATMSwitch:
			return new Image("images/idularge.png", "atm switch");
		case EthernetSwitch:
			return new Image("images/idularge.png", "eth switch");
		case SmartExtension:
			return new Image("images/idularge.png", "smartExtension");
		case ADM:
			return new Image("images/idularge.png", "adm");
		case DXX:
			return new Image("images/idularge.png", "Dxx");
		case ODF:
			return new Image("images/idularge.png", "ODF");
		case DDF:
			return new Image("images/idularge.png", "DDF");
		case DDF_GSM:
			return new Image("images/idularge.png", "GSM");
		case DDF_UMTS:
			return new Image("images/idularge.png", "UMTS");
		case MGW:
			return new Image("images/idularge.png", "Mgw");
		case MDF:
			return new Image("images/idularge.png", "Mdf");
		case MSS:
			return new Image("images/idularge.png", "Mss");
		case MSC:
			return new Image("images/idularge.png", "Msc");
		case WDM:
			return new Image("images/idularge-16x16.png", "wdm");
		case MultiTechnologyAccess:
			return new Image("images/idularge.png", "MTA");
		case MDU:
			return new Image("images/idularge.png", "mdu");
		case ONT:
			return new Image("images/idularge.png", "ont");
		case XDSL_BOX:
			return new Image("images/idularge.png", "xdsl box");
		case XDSL_SPLITTER:
			return new Image("images/idularge.png", "xdsl splitter");
		case Optical_Splitter:
			return new Image("images/idularge.png", "optical splitter");
		case SpliceModule:
			return new Image("images/idularge.png", "idu");
		case Cloud:
			return new Image("images/idularge.png", "cloud");
		default:
			return new Image("images/idularge.png", "idu");
	}// End of switch (nodeType)
	}
	
 	public HorizontalLayout getDetailHopTrLink(RouteHop routeHop, int index, boolean displayDfdPort) {
 		
 		VerticalLayout inInterface = new VerticalLayout();
 		VerticalLayout outInterface = new VerticalLayout();
 		VerticalLayout trLinkDetailsLayout = new VerticalLayout();
 		
 	
		String dfdPort = "";
			
		if(routeHop.getTransmissionLinks().size() > 0 && routeHop.getTransmissionLinks().get(0) instanceof E1Cable)
		{
			for (int i = 0; i < routeHop.getTransmissionLinks().size(); i++)
			{
				if(trLinkDetails.get(index).size() == 0)
					return new HorizontalLayout();
//				
				DetailTrLink detailTrLink = trLinkDetails.get(index).get(i);
//				
				if(!detailTrLink.getInterface1().isEmpty() && !detailTrLink.getInterface2().isEmpty())
				{
//					builderInterfaces1.append(getInterfaceLabel(detailTrLink.getInterface1(), null));
					Label label = new Label(detailTrLink.getInterface1());
					label.getStyle().set("border", "1px solid lightblue").set("padding", "8px");
					inInterface.add(label);
//					if(displayDfdPort)
//					{
//						if(!detailTrLink.getDfdPort1().isEmpty())
//						{
//							builderDfd1.append(getInterfaceLabel(dfdPort, null));
//						}
//					}
					
					if(displayDfdPort)
					{
						if(!detailTrLink.getDfdPort1().isEmpty())
						{
							inInterface.add(new Label(detailTrLink.getDfdPort1()));
						}
					}
					
					
					Label label2 = new Label(detailTrLink.getInterface2());
					label2.getStyle().set("border", "1px solid lightblue").set("padding", "8px");
					outInterface.add(label2);

					if(displayDfdPort)
					{
						if(!detailTrLink.getDfdPort2().isEmpty())
						{
							outInterface.add(new Label(detailTrLink.getDfdPort2()));
						}
					}
				}
//				
//				if(i <= routeHop.getTransmissionLinks().size() - 1)
//				{
////					builderInterfaces1.nextLine();
////					builderInterfaces2.nextLine();
////					builderDfd1.nextLine();
////					builderDfd2.nextLine();
//				}
			}
//			
//			builder3.append(builderInterfaces1.getPanel());
			String label = routeHop.getTransmissionLinks().size() + " X " + "E1";
			trLinkDetailsLayout.add(new Label(label));
//			builder3.append(new JLabel(label));
//			builder3.append(builderInterfaces2.getPanel());
//			if(displayDfdPort)
//			{
//				builder3.nextLine();
//				builder3.append(builderDfd1.getPanel());
//				builder3.append(new JLabel(""));
//				builder3.append(builderDfd2.getPanel());
//			}
//						trLinkDetailsLayout.setWidth(null); 
			trLinkDetailsLayout.getStyle().set("white-space", "nowrap");
			trLinkDetailsLayout.setAlignItems(Alignment.CENTER);
			trLinkDetailsLayout.getStyle().set("border", "1px solid lightblue").set("padding", "8px");
//			return builder3.getPanel();
		}
		else
		{
//			if(detailRouteModel.getTrLinksDetails().get(index).size() == 0)
//				return builder3.getPanel();
			
			DetailTrLink detailTrLink = trLinkDetails.get(index).get(0);
			
			if(!detailTrLink.getInterface1().isEmpty() && !detailTrLink.getInterface2().isEmpty())
			{
//				builderInterfaces1.append(getInterfaceLabel(detailTrLink.getInterface1(), null));
				Label label = new Label(detailTrLink.getInterface1());
				label.getStyle().set("border", "1px solid lightblue").set("padding", "8px");
				inInterface.add(label);
				if(displayDfdPort)
				{
					if(!detailTrLink.getDfdPort1().isEmpty())
					{
						inInterface.add(new Label(detailTrLink.getDfdPort1()));
					}
				}
				
//				builderInterfaces2.append(getInterfaceLabel(detailTrLink.getInterface2(), null));
				Label label2 = new Label(detailTrLink.getInterface2());
				label2.getStyle().set("border", "1px solid lightblue").set("padding", "8px");
				outInterface.add(label2);
				if(displayDfdPort)
				{
					if(!detailTrLink.getDfdPort2().isEmpty())
					{
//						builderDfd2.append(getInterfaceLabel(dfdPort, null));
						outInterface.add(new Label(detailTrLink.getDfdPort2()));
					}
				}
			}
			
//			builder3.append(builderInterfaces1.getPanel());
//			builder3.append(getTrLinkLable(detailTrLink.getTrLinkLabel()));
			
			String[] labels = detailTrLink.getTrLinkLabel().split("\\|\\|");
			
			for (String label : labels) {
				trLinkDetailsLayout.add(new Label(label));
			}
			
			
			trLinkDetailsLayout.setWidth(null); 
			trLinkDetailsLayout.getStyle().set("white-space", "nowrap");
			trLinkDetailsLayout.setAlignItems(Alignment.CENTER);
			trLinkDetailsLayout.getStyle().set("border", "1px solid lightblue").set("padding", "8px");
//			builder3.append(builderInterfaces2.getPanel());
			
//			return builder3.getPanel();
		}
		return new HorizontalLayout(inInterface, trLinkDetailsLayout, outInterface); 		
 	}

 	public HorizontalLayout getPath() {
 		boolean displayActualDemand = true;
 		HorizontalLayout layout = new HorizontalLayout();
 		
 		List<RouteHop> hops = route.getHops();
 		DetailTrLink detailTrLink = null;;
 		for (int i = 0; i < hops.size(); i++)
		{
			RouteHop hop = hops.get(i);
			boolean continueDrawing = true;
			
			if(hop.getFromNode() instanceof CircuitTraffic || hop.getToNode() instanceof CircuitTrafficDestination)
				continueDrawing = false;
			
			if(continueDrawing)
			{
				if(trLinkDetails.get(i).size() > 0)
				{
					detailTrLink = trLinkDetails.get(i).get(0);
//					
//					if(drawOnlySite && ((TelecomNodeBean<?>)detailTrLink.getNode1()).getSite().equals(((TelecomNodeBean<?>)detailTrLink.getNode2()).getSite()))
//						continue;
//					
//					drawOnlySite ? ((TelecomNodeBean<?>)detailTrLink.getNode1()).getSite() :
					layout.add(getSiteOrNodeLabel(detailTrLink.getNode1(),true, displayActualDemand, 0f, details.getPlannedDemand()));
//					
					layout.add(getDetailHopTrLink(hops.get(i), i, false));
					if(displayActualDemand)
						displayActualDemand = false;
				}else
				{
////					builder.append(new JLabel("XXXXXX"));
////					builder.append(new JPanel());
				}
			}
		}
		
 		if (detailTrLink != null)
 			layout.add(getSiteOrNodeLabel(detailTrLink.getNode2(),true, displayActualDemand, 0f, details.getPlannedDemand()));
//		builder.append(getSiteOrNodeLabel(drawOnlySite ? ((TelecomNodeBean<?>)detailTrLink.getNode2()).getSite() : detailTrLink.getNode2(), versionId, version, false));
 		return layout;
 	}
}
