package com.nettom.ace.ucmdb.ui.form.osp;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Map.Entry;

import com.mobinets.nep.client.app.HasLogger;
import com.nettom.ace.ucmdb.domain.manager.dwdm.PhysicalConnectivityManager;
import com.nettom.ace.ucmdb.domain.model.dto.PhysicalConnectivityDTO;
import com.nettom.ace.ucmdb.domain.model.logicalview.LVLink;
import com.nettom.ace.ucmdb.domain.model.logicalview.LVNode;
import com.nettom.ace.ucmdb.domain.service.dwdm.OspConnectionService;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class PhysicalConnectivityViewer extends VerticalLayout implements HasLogger {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private OspConnectionService ospConnectionService;
	private PhysicalConnectivityManager physicalConnectivityManager;

	HorizontalLayout pathLayout = new HorizontalLayout();

	private String sourceId;
	PhysicalConnectivityDTO physicalConnectivityDTO = null;

	public PhysicalConnectivityViewer(String sourceId) {
		getLogger().info("Physical connectivty view for : " + sourceId);
		HorizontalLayout emptyComp=new HorizontalLayout();
		emptyComp.setWidthFull();
		emptyComp.setHeight("100px");
		add(emptyComp);

 		add(pathLayout);
		this.sourceId = sourceId;
		this.ospConnectionService = UcmdbServiceProvider.getInstance().getOspConnectionService();
		this.physicalConnectivityManager = UcmdbServices.getInstance().getPhysicalConnectivityManager();
		initData();
		initUi();
        setPadding(false);
        setMargin(false);
		setWidthFull();
		setHeightFull();
		getStyle().set("border", "2px solid #E6EAFF");
	}

	protected static final String H_20_PX = "20px";

	protected HorizontalLayout toolBarLayout() {
		HorizontalLayout actionsLayout = new HorizontalLayout();
		actionsLayout.setWidthFull();
		actionsLayout.getStyle().set("border", "2px solid #E6EAEE");
		actionsLayout.getStyle().set("background-color", "#F7F7F7");
 		actionsLayout.setHeight("33px");
		actionsLayout.setAlignItems(Alignment.START);
		actionsLayout.setJustifyContentMode(JustifyContentMode.START);
 		actionsLayout.add(new Span("Physical connectivty"));
 		return actionsLayout;
	}

	private void initUi() {
		setWidthFull();

		if (physicalConnectivityDTO != null) {
			Map<String, LVLink> links = physicalConnectivityDTO.getTelecomNodeLayer().getEdges();
			LinkedHashSet<LVNode> nodesSet = new LinkedHashSet<LVNode>();
			for (Entry<String, LVNode> node : physicalConnectivityDTO.getTelecomNodeLayer().getVertexes().entrySet()) {

				nodesSet.add(node.getValue());

			}
			for (Iterator iterator = nodesSet.iterator(); iterator.hasNext();) {
				LVNode lvNode = (LVNode) iterator.next();
				buildNode(lvNode);
				if (iterator.hasNext()) {
					pathLayout.add(createArrow("images/arrow_dashboard.png", "link", ""));
				}

			}

		}

	}

	private void buildNode(LVNode node) {

		pathLayout.add(createNode(getIcon(node), node.getName(), node.getName(), false));
	}

	private void initData() {
		try {
			physicalConnectivityDTO = this.physicalConnectivityManager
					.fillLayer(UcmdbConstantUtils.getSelectedVersionId(), sourceId);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (physicalConnectivityDTO != null) {
			for (Entry<String, LVNode> node : physicalConnectivityDTO.getTelecomNodeLayer().getVertexes().entrySet()) {
				getLogger().info(" node name : " + node.getValue().getName());
			}
		}

	}

	private VerticalLayout createNode(String imageUrl, String type, String altText, boolean isInactive) {
		VerticalLayout nodeLayout = new VerticalLayout();
		Span titleSpan = new Span(type);
		Image icon = new Image(imageUrl, altText);

		titleSpan.getStyle().set("font-size", "12px").set("font-weight", "bold");
//	    titleSpan.getStyle().set("white-space", "nowrap");
		icon.getStyle().set("width", "60px");
		icon.getStyle().set("height", "60px");
		nodeLayout.add(titleSpan, icon);

		if (isInactive) {
			titleSpan.getStyle().set("color", "red");
			titleSpan.getElement().getStyle().set("cursor", "pointer");
			titleSpan.getElement().setProperty("title", "Click to see details");
			 
 		}

		return nodeLayout;
	}

	private VerticalLayout createArrow(String imageUrl, String altText, String arrowText) {
		VerticalLayout arrowLayout = new VerticalLayout();
		Image arrow = new Image(imageUrl, altText);
		arrow.getStyle().set("width", "100px");
		Span textSpan = new Span(arrowText);
		textSpan.getStyle().set("font-size", "12px").set("font-style", "italic");
		textSpan.getStyle().set("white-space", "nowrap");
		arrowLayout.getStyle().set("display", "inline-block");
		arrowLayout.setAlignItems(FlexComponent.Alignment.CENTER);
		arrowLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
		arrowLayout.add(arrow, textSpan);

		return arrowLayout;
	}

	String getIcon(LVNode node) {
		switch (node.getNodeType()) {
		case Router:
			return "images/router-60x60.png"; //router-48x48.png
		case MDF:
			return "images/mdfLarge.png";
		case ODF:
			return "images/dxxMap.GIF";
		case MultiTechnologyAccess:
			return "images/mtanLarge.png";
		case Optical_Splitter:
			return "images/opticalSplitter_Icon.png";
		case XDSL_BOX:
			return "images/GGSNmap.GIF";
		case ONT:
			return "images/ontLarge.png";
		default:
			break;
		}
		return "images/MiscTraffic-60x60.png";
	}
}
