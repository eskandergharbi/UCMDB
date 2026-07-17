package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType;
import com.nettom.ace.ucmdb.domain.model.catalog.CategoryType;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.Category;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.QAttribute;
import com.nettom.ace.ucmdb.domain.model.network.zone.ZoneCategory;
import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.Command;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.Parameter;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QParameter;
import com.nettom.ace.ucmdb.domain.model.treenode.IconNode.NODES;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class CsvAttributeProvider {

	public static LinkedList<Attribute> getAttributes(String nodeType, Category category,String commandId) {

		boolean isCabinet = ZoneCategory.CABINET_AREA_BOUNDARY.toString().equals(nodeType);
		boolean isExchange = ZoneCategory.EXCHANGE_AREA_BOUNDARY.toString().equals(nodeType);
		boolean isDP = ZoneCategory.DP_AREA_BOUNDARY.toString().equals(nodeType);

		LinkedList<Attribute> attributes = new LinkedList<>();

		if (nodeType.equals(NptConstants.SITE)) {
			attributes.add(new Attribute("siteId", getMessage("ucmdb.csv.attribute.site.id"), 0, "siteId"));
			attributes.add(new Attribute("siteName", getMessage("ucmdb.csv.attribute.site.name"), 1, "siteName"));
			attributes
					.add(new Attribute("longitude", getMessage("ucmdb.csv.attribute.site.longitude"), 2, "longitude"));
			attributes.add(new Attribute("latitude", getMessage("ucmdb.csv.attribute.site.latitude"), 3, "latitude"));
			attributes.add(new Attribute("address", getMessage("ucmdb.csv.attribute.site.address"), 4, "address"));
			attributes.add(new Attribute("city", getMessage("ucmdb.csv.attribute.site.city"), 5, "city"));
			attributes
					.add(new Attribute("isHubSite", getMessage("ucmdb.csv.attribute.site.ishubsite"), 6, "isHubSite"));
			attributes.add(new Attribute("parentHubSiteId", getMessage("ucmdb.csv.attribute.site.parenthubsiteid"), 7,
					"parentHubSiteId"));
			attributes
					.add(new Attribute("managedBy", getMessage("ucmdb.csv.attribute.site.managedby"), 8, "managedBy"));
			attributes.add(new Attribute("sitePriority", getMessage("ucmdb.csv.attribute.site.sitepriority"), 9,
					"sitePriority"));
			attributes
					.add(new Attribute("onAirDate", getMessage("ucmdb.csv.attribute.site.onairdate"), 10, "onAirDate"));
			attributes.add(new Attribute("siteCategory", getMessage("ucmdb.csv.attribute.site.sitecategory"), 11,
					"siteCategory"));
			attributes.add(new Attribute("status", getMessage("ucmdb.csv.attribute.site.status"), 12, "status"));
			attributes.add(new Attribute("provsionedDate", getMessage("ucmdb.csv.attribute.site.provsioneddate"), 13,
					"provsionedDate"));
			attributes.add(new Attribute("exchangeCode", getMessage("ucmdb.csv.attribute.site.exchangecode"), 14,
					"exchangeCode"));
			

		}	else if(nodeType.equals(NptConstants.TRANSMISSION_LINK))
		{
			attributes.add(new Attribute("ucmdb.import.conf.transmission.link.id", NptConstants.TRANSMISSION_LINK+NptConstants.idAttribute));
			attributes.add(new Attribute("ucmdb.import.conf.from.site", getMessage("ucmdb.import.conf.from.site")));
			attributes.add(new Attribute("ucmdb.import.conf.to.site", getMessage("ucmdb.import.conf.to.site")));
			attributes.add(new Attribute("ucmdb.import.conf.node1.type",getMessage("ucmdb.import.conf.node1.type")));
			attributes.add(new Attribute("ucmdb.import.conf.node1", getMessage("ucmdb.import.conf.node1")));
			attributes.add(new Attribute("ucmdb.import.conf.node2.type", getMessage("ucmdb.import.conf.node2.type")));
			attributes.add(new Attribute("ucmdb.import.conf.node2", getMessage("ucmdb.import.conf.node2")));
			attributes.add(new Attribute("ucmdb.import.conf.board1.type",getMessage("ucmdb.import.conf.board1.type")));
			
			attributes.add(new Attribute("ucmdb.import.conf.board2.type",getMessage("ucmdb.import.conf.board2.type")));
			attributes.add(new Attribute("ucmdb.import.node.interface1",getMessage("ucmdb.import.node.interface1")));
			attributes.add(new Attribute("ucmdb.import.node.interface2",getMessage("ucmdb.import.node.interface2")));
			
			attributes.add(new Attribute("ucmdb.import.conf.link.type", getMessage("ucmdb.import.conf.link.type")));
			
			attributes.add(new Attribute("ucmdb.import.conf.linkName", getMessage("ucmdb.import.conf.linkName")));
			
			attributes.add(new Attribute("ucmdb.import.conf.link_date",getMessage("ucmdb.import.conf.link_date")));
			
			attributes.add(new Attribute("ucmdb.import.conf.requester",getMessage("ucmdb.import.conf.requester")));
			attributes.add(new Attribute("ucmdb.import.conf.congestionThredshold",getMessage("ucmdb.import.conf.congestionThredshold")));
			
			attributes.add(new Attribute("ucmdb.import.conf.max.e1.links",getMessage("ucmdb.import.conf.max.e1.links")));
			
			attributes.add(new Attribute("ucmdb.import.conf.capacity",getMessage("ucmdb.import.conf.capacity")));
			
			attributes.add(new Attribute("ucmdb.import.conf.enabled_rlag",getMessage("ucmdb.import.conf.enabled_rlag")));
			
			attributes.add(new Attribute("ucmdb.import.conf.link.direction", getMessage("ucmdb.import.conf.link.direction")));
			attributes.add(new Attribute("ucmdb.import.conf.sourceIndex", getMessage("ucmdb.import.conf.sourceIndex")));
			attributes.add(new Attribute("ucmdb.import.conf.netStatus",  getMessage("ucmdb.import.conf.netStatus")));
		}else if(nodeType.equals(LogicalInterfaceType.BDI.toString()))
		{
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.objectId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.nodeType")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.interface")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ipData.ipAddress")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ipData.subnetMask")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ipDataV6.ipAddress")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ipDataV6.prefix")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.linkLocalAddress")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.vrf")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.description")));
			attributes.add(new Attribute("Encapsulation"));
			attributes.add(new Attribute("Split Horizon"));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.interface.physicalAddress")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.adminStatus")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.state")));
		}else
		if (nodeType.equals(NptConstants.BTS)) {
			attributes.add(new Attribute("btsId", getMessage("ucmdb.csv.attribute.bts.id"), 0, "btsId"));
			attributes.add(new Attribute("btsName", getMessage("ucmdb.csv.attribute.bts.name"), 1, "btsName"));
			attributes.add(new Attribute(NptConstants.siteAttribute));
			attributes.add(new Attribute("btsType", getMessage("ucmdb.csv.attribute.bts.type"), 2, "btsType"));
			attributes.add(new Attribute("Operator"));
			attributes.add(new Attribute("Parent Bsc"));

			// Dimensioning attributes
			attributes.add(new Attribute("Max # of TRXs"));
			attributes.add(new Attribute("Max # of Cells"));
			attributes.add(new Attribute("Max # of TRXs for each cell"));
			attributes.add(new Attribute("Max # of assigned PDCH Downlink"));
			attributes.add(new Attribute("Max # of assigned PDCH per cell Downlink"));
			attributes.add(new Attribute("Max # of Erlangs"));
			attributes.add(new Attribute("Max # of Erlangs per cell"));
			attributes.add(new Attribute("Max DL throughput (Kbps)"));
			attributes.add(new Attribute("Max DL throughput per cell (Kbps)"));
			attributes.add(new Attribute("Max UL throughput (Kbps)"));
			attributes.add(new Attribute("Max UL throughput per cell (Kbps)"));
			attributes.add(new Attribute("LAPD bandwidth(Kbps)"));
			attributes.add(new Attribute("OML bandwidth (Kbps)"));
			attributes.add(new Attribute("Dynamic Abic support"));
			attributes.add(new Attribute("Max # Outgoing ports"));
			attributes.add(new Attribute("Max # assigned PDCH Uplink"));
			attributes.add(new Attribute("Max # assigned PDCH for each cell in Uplink"));

		} else if (nodeType.equals(NptConstants.OSP_PATHWAY)) {
			attributes.add(
					new Attribute("fromSite", getMessage("ucmdb.csv.attribute.osp-pathway.from.site"), 0, "fromSite"));
			attributes.add(new Attribute("toSite", getMessage("ucmdb.csv.attribute.osp-pathway.to.site"), 1, "toSite"));
			attributes.add(new Attribute("ospPathway", getMessage("ucmdb.csv.attribute.osp-pathway"), 2, "ospPathway"));
			attributes.add(new Attribute("type", getMessage("ucmdb.csv.attribute.type"), 3, "type"));
			attributes.add(new Attribute("Coordinate", getMessage("ucmdb.csv.attribute.osp-pathway.coordinate"), 4,
					"coordinate"));
			attributes.add(new Attribute("foCableType", getMessage("ucmdb.csv.attribute.osp-pathway.fo.cable.type"), 5,
					"foCableType"));
		} else if (nodeType.equals(NptConstants.FOCABLE)) {
			attributes.add(
					new Attribute("foCable", getMessage("ucmdb.csv.attribute.osp-pathway.fo.cable"), 0, "foCable"));
			attributes.add(new Attribute("foCableType", getMessage("ucmdb.csv.attribute.type"), 1, "foCableType"));
			attributes.add(
					new Attribute("ospPathways", getMessage("ucmdb.csv.attribute.osp-pathways"), 2, "ospPathways"));
		} else if (nodeType.equals(NptConstants.COAX_CABLE)) {
			attributes
					.add(new Attribute("coaxCableName", getMessage("ucmdb.csv.attribute.coax.cable"), 0, "coaxCable"));
			attributes.add(new Attribute("coaxCableType", getMessage("ucmdb.csv.attribute.type"), 1, "coaxCableType"));
			attributes.add(
					new Attribute("ospPathways", getMessage("ucmdb.csv.attribute.osp-pathways"), 2, "ospPathways"));
		} else if (nodeType.equals(NptConstants.XDSL_BOX)) {
			attributes.add(new Attribute("xdslBoxId", getMessage("ucmdb.csv.attribute.xdsl.box.id"), 0, "xdslBoxId"));
			attributes.add(
					new Attribute("xdslBoxName", getMessage("ucmdb.csv.attribute.xdsl.box.name"), 1, "xdslBoxName"));
			attributes.add(new Attribute("siteId", getMessage("ucmdb.csv.attribute.site.id"), 2, "siteId"));
			attributes.add(
					new Attribute("xdslBoxType", getMessage("ucmdb.csv.attribute.xdsl.box.type"), 3, "xdslBoxType"));
		} else if (nodeType.equals(NptConstants.XDSL_SPLITTER)) {
			attributes.add(new Attribute("xdslSplitterId", getMessage("ucmdb.csv.attribute.xdsl.splitter.id"), 0,
					"xdslSplitterId"));
			attributes.add(new Attribute("xdslSplitterName", getMessage("ucmdb.csv.attribute.xdsl.splitter.name"), 1,
					"xdslSplitterName"));
			attributes.add(new Attribute("siteId", getMessage("ucmdb.csv.attribute.site.id"), 2, "siteId"));
			attributes.add(new Attribute("xdslSplitterType", getMessage("ucmdb.csv.attribute.xdsl.splitter.type"), 3,
					"xdslSplitterType"));
		} else if (nodeType.equals(NptConstants.FIBER_DISTRIBUTION_FRAME)) {
			attributes.add(new Attribute("id", getMessage("ucmdb.csv.attribute.id"), 0, "id"));
			attributes.add(new Attribute("name", getMessage("ucmdb.csv.attribute.name"), 1, "name"));
			attributes.add(new Attribute("siteId", getMessage("ucmdb.csv.attribute.site.id"), 2, "siteId"));
			attributes.add(new Attribute("type", getMessage("ucmdb.csv.attribute.type"), 3, "type"));
			attributes.add(new Attribute("parenttype",
					getMessage("ucmdb.csv.attribute.fiber.distriution.frame.parent.type"), 4, "parenttype"));
			attributes.add(new Attribute("parent", getMessage("ucmdb.csv.attribute.fiber.distriution.frame.parent"), 5,
					"parent"));
			attributes.add(new Attribute("changedBy",
					getMessage("ucmdb.csv.attribute.fiber.distriution.frame.changedBy"), 6, "changedBy"));
			attributes.add(new Attribute("workArea",
					getMessage("ucmdb.csv.attribute.fiber.distriution.frame.work.area"), 7, "workArea"));
			attributes.add(
					new Attribute("work", getMessage("ucmdb.csv.attribute.fiber.distriution.frame.work"), 8, "work"));
			attributes.add(new Attribute("workBy", getMessage("ucmdb.csv.attribute.fiber.distriution.frame.work.by"), 9,
					"workBy"));
			attributes.add(new Attribute("code", getMessage("ucmdb.csv.attribute.fiber.code"), 10, "code"));
			attributes.add(new Attribute("code2", getMessage("ucmdb.csv.attribute.fiber.code2"), 11, "code2"));
			attributes.add(new Attribute("exchange", getMessage("ucmdb.csv.attribute.exchange"), 12, "exchange"));
		} else if (nodeType.equals(NptConstants.COPPERCABLE)) {
			attributes.add(
					new Attribute("copperCable", getMessage("ucmdb.csv.attribute.copper.cable"), 0, "copperCable"));
			attributes.add(
					new Attribute("copperCableType", getMessage("ucmdb.csv.attribute.type"), 1, "copperCableType"));
			attributes.add(
					new Attribute("ospPathways", getMessage("ucmdb.csv.attribute.osp-pathways"), 2, "ospPathways"));
		} else if (nodeType.equals(NptConstants.MDU)) {
			attributes.add(new Attribute("id", getMessage("ucmdb.csv.attribute.mdu.id"), 0, "id"));
			attributes.add(new Attribute("name", getMessage("ucmdb.csv.attribute.mdu.name"), 1, "name"));
			attributes.add(new Attribute("siteId", getMessage("ucmdb.csv.attribute.site.id"), 2, "siteId"));
			attributes.add(new Attribute("type", getMessage("ucmdb.csv.attribute.mdu.type"), 3, "type"));
			attributes.add(new Attribute("exchange", getMessage("ucmdb.csv.attribute.exchange"), 4, "exchange"));
		} else if (nodeType.equals(NptConstants.COPPER_DISTRIBUTION_FRAME)) {
			attributes.add(new Attribute("id", getMessage("ucmdb.csv.attribute.fiber.distriution.frame.id"), 0, "id"));
			attributes.add(
					new Attribute("name", getMessage("ucmdb.csv.attribute.fiber.distriution.frame.name"), 1, "name"));
			attributes.add(new Attribute("siteId", getMessage("ucmdb.csv.attribute.site.id"), 2, "siteId"));
			attributes.add(new Attribute("type", getMessage("ucmdb.csv.attribute.type"), 3, "type"));
			attributes.add(new Attribute("changedBy",
					getMessage("ucmdb.csv.attribute.fiber.distriution.frame.changedBy"), 4, "changedBy"));
			attributes.add(new Attribute("workArea",
					getMessage("ucmdb.csv.attribute.fiber.distriution.frame.work.area"), 5, "workArea"));
			attributes.add(
					new Attribute("work", getMessage("ucmdb.csv.attribute.fiber.distriution.frame.work"), 6, "work"));
			attributes.add(new Attribute("workBy", getMessage("ucmdb.csv.attribute.fiber.distriution.frame.work.by"), 7,
					"workBy"));
			attributes.add(new Attribute("parentName",
					getMessage("ucmdb.csv.attribute.fiber.distriution.frame.parent.name"), 8, "parentName"));
			attributes.add(new Attribute("parenttype",
					getMessage("ucmdb.csv.attribute.fiber.distriution.frame.parent.type"), 9, "parenttype"));
			attributes.add(new Attribute("code", getMessage("ucmdb.csv.attribute.code"), 10, "code"));
			attributes.add(new Attribute("code2", getMessage("ucmdb.csv.attribute.code2"), 11, "code2"));
			attributes.add(new Attribute("exchange", getMessage("ucmdb.csv.attribute.exchange"), 12, "exchange"));
		} else if (nodeType.equals(NptConstants.ONT)) {
			attributes.add(new Attribute("id", getMessage("ucmdb.csv.attribute.id"), 0, "id"));
			attributes.add(new Attribute("name", getMessage("ucmdb.csv.attribute.name"), 1, "name"));
			attributes.add(new Attribute("siteId", getMessage("ucmdb.csv.attribute.site.id"), 2, "siteId"));
			attributes.add(new Attribute("type", getMessage("ucmdb.csv.attribute.type"), 3, "type"));
			attributes.add(
					new Attribute("exchangeCode", getMessage("ucmdb.csv.attribute.exchange.code"), 4, "exchangeCode"));
		} else if (nodeType.equals(NptConstants.MULTI_TECHNOLOGY_ACCESS)) {
			attributes.add(new Attribute("id", getMessage("ucmdb.csv.attribute.id"), 0, "id"));
			attributes.add(new Attribute("name", getMessage("ucmdb.csv.attribute.name"), 1, "name"));
			attributes.add(new Attribute("siteId", getMessage("ucmdb.csv.attribute.site.id"), 2, "siteId"));
			attributes.add(new Attribute("type", getMessage("ucmdb.csv.attribute.type"), 3, "type"));
			attributes.add(
					new Attribute("exchangeCode", getMessage("ucmdb.csv.attribute.exchange.code"), 4, "exchangeCode"));
		} else if (nodeType.equals(NptConstants.OPTICAL_SPLITTER)) {
			attributes.add(new Attribute(nodeType + NptConstants.idAttribute));
			attributes.add(new Attribute(nodeType + NptConstants.nameAttribute));
			attributes.add(new Attribute(nodeType + NptConstants.siteAttribute));
			attributes.add(new Attribute(nodeType + NptConstants.typeAttribute));
			attributes.add(
					new Attribute("exchangeCode", getMessage("ucmdb.csv.attribute.exchange.code"), 4, "exchangeCode"));
			attributes.add(new Attribute("code", getMessage("ucmdb.csv.attribute.code"), 5, "code"));
			attributes.add(new Attribute("code2", getMessage("ucmdb.csv.attribute.code2"), 6, "code2"));
		} else if (nodeType.equals(NptConstants.MDF_CABINET)) {
			attributes.add(
					new Attribute("cabinetName", getMessage("ucmdb.csv.attribute.cabinet.name"), 0, "cabinetName"));
			attributes.add(new Attribute("rowsSize", getMessage("ucmdb.csv.attribute.rows.size"), 1, "rowsSize"));
			attributes.add(new Attribute("columnSize", getMessage("ucmdb.csv.attribute.column.size"), 2, "columnSize"));
			attributes.add(new Attribute("copperDistributionFrameId",
					getMessage("ucmdb.csv.attribute.copper.distribution.frame.id"), 3, "copperDistributionFrameId"));
			attributes.add(new Attribute("rowStartIndex", getMessage("ucmdb.csv.attribute.row.start.index"), 4,
					"rowStartIndex"));
			attributes.add(new Attribute("columnStartIndex", getMessage("ucmdb.csv.attribute.column.start.index"), 5,
					"columnStartIndex"));
		} else if (nodeType.equals(NptConstants.MDF_MAGAZINE)) {
			attributes.add(
					new Attribute("magazineName", getMessage("ucmdb.csv.attribute.magazine.name"), 0, "magazineName"));
			attributes.add(
					new Attribute("cabinetName", getMessage("ucmdb.csv.attribute.cabinet.name"), 1, "cabinetName"));
			attributes.add(new Attribute("copperDistributionFrameId",
					getMessage("ucmdb.csv.attribute.copper.distribution.frame.id"), 2, "copperDistributionFrameId"));
			attributes.add(
					new Attribute("magazineType", getMessage("ucmdb.csv.attribute.magazine.type"), 3, "magazineType"));
			attributes.add(new Attribute("nodeInterfaceType", getMessage("ucmdb.csv.attribute.node.interface.type"), 4,
					"nodeInterfaceType"));
			attributes.add(new Attribute("startRow", getMessage("ucmdb.csv.attribute.start.row"), 5, "startRow"));
			attributes.add(
					new Attribute("startColumn", getMessage("ucmdb.csv.attribute.start.column"), 6, "startColumn"));
			attributes.add(new Attribute("rowsSize", getMessage("ucmdb.csv.attribute.rows.size"), 7, "rowsSize"));
			attributes.add(new Attribute("columnSize", getMessage("ucmdb.csv.attribute.column.size"), 8, "columnSize"));
			attributes.add(new Attribute("impedance", getMessage("ucmdb.csv.attribute.impedance"), 9, "impedance"));
			attributes.add(new Attribute("subscriber", getMessage("ucmdb.csv.attribute.subscriber"), 10, "subscriber"));
		} else if (nodeType.equals(NptConstants.IDU)) {
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.idu.idu-id")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.idu.idu-name")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.idu.site-id")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.idu.idu-type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.idu.ne-id")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.idu.has-routing-table")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.idu.has-static-protocol")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.idu.has-ospf-protocol")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.idu.has-isis-protocol")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.idu.has-xpic")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.idu.is-tunnel-node")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.idu.far-end-site")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.idu.satellite-category")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.idu.docket-no")));
		} else if (nodeType.equals(NptConstants.ODF_CABINET)) {
			attributes.add(new Attribute("Cabinet Name"));
			attributes.add(new Attribute("Rows Size"));
			attributes.add(new Attribute("Column Size"));
			attributes.add(new Attribute("Fiber Distribution Frame Id"));
			attributes.add(new Attribute("Row Start Index"));
			attributes.add(new Attribute("Column Start Index"));
		} else if (nodeType.equals(NptConstants.ODF_MAGAZINE)) {
			attributes.add(new Attribute("Magazine Name"));
			attributes.add(new Attribute("Cabinet Name"));
			attributes.add(new Attribute("Fiber Distribution Frame Id"));
			attributes.add(new Attribute("Magazine Type"));
			attributes.add(new Attribute("Node Interface Type"));
			attributes.add(new Attribute("Start Row"));
			attributes.add(new Attribute("Start Column"));
			attributes.add(new Attribute("Rows Size"));
			attributes.add(new Attribute("Columns Size"));
		} else if (nodeType.equals(NptConstants.MDF_PORT)) {
			attributes.add(new Attribute("Port Name"));
			attributes.add(new Attribute("Row Index"));
			attributes.add(new Attribute("Column Index"));
			attributes.add(new Attribute("Copper Distribution Frame Id"));
			attributes.add(new Attribute("Color"));
			attributes.add(new Attribute("Description"));
			attributes.add(new Attribute("Cabinet Name"));
			attributes.add(new Attribute("BSW"));
			attributes.add(new Attribute("BSW Pair"));
		} else if (nodeType.equals(NptConstants.ODF_PORT)) {
			attributes.add(new Attribute("Port Name"));
			attributes.add(new Attribute("Row Index"));
			attributes.add(new Attribute("Column Index"));
			attributes.add(new Attribute("Fiber Distribution Frame Id"));
			attributes.add(new Attribute("Color"));
			attributes.add(new Attribute("Description"));
			attributes.add(new Attribute("Cabinet Name"));
			attributes.add(new Attribute("Magazine Name"));
			attributes.add(new Attribute("ATB name"));
			attributes.add(new Attribute("ATB Longitude"));
			attributes.add(new Attribute("ATB Latitude"));
			attributes.add(new Attribute("ATB Size"));
		} else if (nodeType.equals(NptConstants.BSC)) {
			attributes.add(new Attribute(NptConstants.idAttribute));
			attributes.add(new Attribute(NptConstants.nameAttribute));
			attributes.add(new Attribute(NptConstants.siteAttribute));
			attributes.add(new Attribute(NptConstants.typeAttribute));
			attributes.add(new Attribute("Operator"));

			// Dimensioning Attributes
			attributes.add(new Attribute("Max # of Cells"));
			attributes.add(new Attribute("Max # of Erlangs"));
			attributes.add(new Attribute("Max # of TRXs"));
			attributes.add(new Attribute("Max # of PCU cards"));
			attributes.add(new Attribute("Max # of BTSs"));
			attributes.add(new Attribute("Max # of LAPD 16 kbps channels"));
			attributes.add(new Attribute("Max # of E1 interfaces"));
			attributes.add(new Attribute("Max # of STM interfaces"));
			attributes.add(new Attribute("Max # of Ethernet interfaces"));
			attributes.add(new Attribute("Max # of PS users supported"));
			attributes.add(new Attribute("Max # of CS users supported"));
			attributes.add(new Attribute("Max DownLink Throughput (kbps)"));
			attributes.add(new Attribute("Max # of Abis ports"));
			attributes.add(new Attribute("Max # of Ater-CS ports"));
			attributes.add(new Attribute("Max # of Gb ports"));
			attributes.add(new Attribute("Max UpLink Throughput (kbps)"));

		}else if(nodeType.equals(NptConstants.MUXRATIO))
		{
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.mux.nodeType")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.mux.objectId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.mux.applyMux")));
			//attribVal[2].addDescription("<html><font color=\"red\"><b>* Yes or No</font></html>");
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.mux.muxMode")));
			//attribVal[3].addDescription("<html><font color=\"red\"><b>* rule_based or multiplexing_per_cos</font></html>");
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.mux.muxRatio")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.mux.af11MuxRatio")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.mux.af12MuxRatio")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.mux.beRatio")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.mux.muxParam1")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.mux.muxParam2")));
		} else if (nodeType.equals(NptConstants.ADM)) {
			attributes.add(new Attribute(NptConstants.idAttribute));
			attributes.add(new Attribute(NptConstants.nameAttribute));
			attributes.add(new Attribute(NptConstants.siteAttribute));
			attributes.add(new Attribute(NptConstants.typeAttribute));
			attributes.add(new Attribute(getMessage("ucmdb.csv.attribute.routing.table")));
			attributes.add(new Attribute(getMessage("ucmdb.csv.attribute.static.protocol")));
			attributes.add(new Attribute(getMessage("ucmdb.csv.attribute.ospf.protocol")));
			attributes.add(new Attribute(getMessage("ucmdb.csv.attribute.isis.protocol")));
			attributes.add(new Attribute(getMessage("ucmdb.csv.attribute.isTunnelNode")));
		} else if (nodeType.equals(NptConstants.Smart_Extension)) {
			attributes.add(new Attribute(NptConstants.idAttribute));
			attributes.add(new Attribute(NptConstants.nameAttribute));
			attributes.add(new Attribute(NptConstants.siteAttribute));
			attributes.add(new Attribute(NptConstants.typeAttribute));
		} else if (nodeType.equals(NptConstants.WDM)) {
			attributes.add(new Attribute(NptConstants.idAttribute));
			attributes.add(new Attribute(NptConstants.nameAttribute));
			attributes.add(new Attribute(NptConstants.siteAttribute));
			attributes.add(new Attribute(NptConstants.typeAttribute));
			attributes.add(new Attribute(getMessage("ucmdb.csv.attribute.routing.table")));
			attributes.add(new Attribute(getMessage("ucmdb.csv.attribute.static.protocol")));
			attributes.add(new Attribute(getMessage("ucmdb.csv.attribute.ospf.protocol")));
			attributes.add(new Attribute(getMessage("ucmdb.csv.attribute.isis.protocol")));
			attributes.add(new Attribute(getMessage("ucmdb.csv.attribute.isTunnelNode")));
		} else if (nodeType.equals(NptConstants.ETHERNETSWITCH)) {
			attributes.add(new Attribute(NptConstants.idAttribute));
			attributes.add(new Attribute(NptConstants.nameAttribute));
			attributes.add(new Attribute(NptConstants.siteAttribute));
			attributes.add(new Attribute(NptConstants.typeAttribute));
			attributes.add(new Attribute(NptConstants.ethAttribute));
			attributes.add(new Attribute(getMessage("ucmdb.csv.attribute.routing.table")));
			attributes.add(new Attribute(getMessage("ucmdb.csv.attribute.static.protocol")));
			attributes.add(new Attribute(getMessage("ucmdb.csv.attribute.ospf.protocol")));
			attributes.add(new Attribute(getMessage("ucmdb.csv.attribute.isis.protocol")));
			attributes.add(new Attribute(getMessage("ucmdb.csv.attribute.isTunnelNode")));
			attributes.add(new Attribute(NptConstants.totalPower));
			attributes.add(new Attribute(NptConstants.powerThreshold));
		} else if (nodeType.equals(NptConstants.ROUTER)) {
			attributes.add(new Attribute(NptConstants.idAttribute));
			attributes.add(new Attribute(NptConstants.nameAttribute));
			attributes.add(new Attribute(NptConstants.siteAttribute));
			attributes.add(new Attribute(NptConstants.typeAttribute));
			attributes.add(new Attribute(NptConstants.ethAttribute));
			attributes.add(new Attribute(getMessage("ucmdb.csv.attribute.isTunnelNode")));
			attributes.add(new Attribute(NptConstants.totalPower));
			attributes.add(new Attribute(NptConstants.powerThreshold));
		} else if (nodeType.equals(NptConstants.ATM)) {
			attributes.add(new Attribute(NptConstants.idAttribute));
			attributes.add(new Attribute(NptConstants.nameAttribute));
			attributes.add(new Attribute(NptConstants.siteAttribute));
			attributes.add(new Attribute(NptConstants.typeAttribute));
			attributes.add(new Attribute(NptConstants.ethAttribute));
			attributes.add(new Attribute(getMessage("ucmdb.csv.attribute.routing.table")));
			attributes.add(new Attribute(getMessage("ucmdb.csv.attribute.static.protocol")));
			attributes.add(new Attribute(getMessage("ucmdb.csv.attribute.ospf.protocol")));
			attributes.add(new Attribute(getMessage("ucmdb.csv.attribute.isis.protocol")));
		} else if (nodeType.equals(NptConstants.DXX)) {
			attributes.add(new Attribute(NptConstants.idAttribute));
			attributes.add(new Attribute(NptConstants.nameAttribute));
			attributes.add(new Attribute(NptConstants.siteAttribute));
			attributes.add(new Attribute(NptConstants.typeAttribute));
		} else if (nodeType.equals(NptConstants.Misc_Traffic)) {
			attributes.add(new Attribute(NptConstants.idAttribute));
			attributes.add(new Attribute(NptConstants.nameAttribute));
			attributes.add(new Attribute(NptConstants.siteAttribute));
			attributes.add(new Attribute(NptConstants.DEFAULT_BOARD_TYPE));
			attributes.add(new Attribute(NptConstants.MODEL));
		} else if (nodeType.equals(NptConstants.TRIBUTARY)) {
			attributes.add(
					new Attribute(getMessage("window.importTributariesConfigurationFromCsvAction.transmission.link")));
			attributes
					.add(new Attribute(getMessage("window.importTributariesConfigurationFromCsvAction.traffic.name")));
			attributes.add(new Attribute(getMessage("window.importTributariesConfigurationFromCsvAction.tributary")));
			attributes.add(new Attribute(getMessage("window.importTributariesConfigurationFromCsvAction.port.type")));// E1
																														// or
																														// ETH
																														// or
																														// VC3
																														// or
																														// VC12
																														// or
																														// VC4
		} else if (nodeType.equals(NptConstants.ZONES) || isExchange || isCabinet || isDP) {
			attributes.add(new Attribute(getMessage("npt.conf.zone.name")));
			attributes.add(new Attribute(getMessage("npt.conf.node.status")));
			attributes.add(new Attribute(getMessage("npt.conf.import.zoneList.zoneType")));
			attributes.add(new Attribute(getMessage("npt.conf.zone.zoneCategory")));
			attributes.add(new Attribute(getMessage("npt.conf.zone.parentName")));
		} else if (nodeType.equals(NptConstants.EXCHANGE)) {
			attributes.add(new Attribute(getMessage("npt.conf.import.area")));
			attributes.add(new Attribute(getMessage("npt.conf.import.exc")));
			attributes.add(new Attribute(getMessage("npt.conf.import.name")));
			attributes.add(new Attribute(getMessage("npt.conf.import.exchType")));
			attributes.add(new Attribute(getMessage("npt.conf.import.system")));
			attributes.add(new Attribute(getMessage("npt.conf.import.capacity")));
			attributes.add(new Attribute(getMessage("npt.conf.import.slmc")));
			attributes.add(new Attribute(getMessage("npt.conf.import.section")));
			attributes.add(new Attribute(getMessage("npt.conf.import.warea")));
			attributes.add(new Attribute(getMessage("npt.conf.import.note")));
			attributes.add(new Attribute(getMessage("npt.conf.import.note2")));
			attributes.add(new Attribute(getMessage("npt.conf.import.note3")));
			attributes.add(new Attribute(getMessage("npt.conf.import.note4")));
			attributes.add(new Attribute(getMessage("npt.conf.import.note5")));
			attributes.add(new Attribute(getMessage("npt.conf.import.net")));
			attributes.add(new Attribute(getMessage("npt.conf.import.singord")));
			attributes.add(new Attribute(getMessage("npt.conf.import.motherExc")));
			attributes.add(new Attribute(getMessage("npt.conf.import.exchLoc")));
			attributes.add(new Attribute(getMessage("npt.conf.import.exchRegion")));
			attributes.add(new Attribute(getMessage("npt.conf.import.g3eFid")));
			attributes.add(new Attribute(getMessage("npt.conf.import.gfname")));
			attributes.add(new Attribute(getMessage("npt.conf.import.featureType")));
			attributes.add(new Attribute(getMessage("npt.conf.import.gdis")));
			attributes.add(new Attribute(getMessage("npt.conf.import.site")));
			attributes.add(new Attribute("Installation Date"));
			attributes.add(new Attribute("Status"));
			attributes.add(new Attribute("Zone"));
			attributes.add(new Attribute("Company"));
			attributes.add(new Attribute("Code2"));
			attributes.add(new Attribute("Job State"));
		} else if (nodeType.equals(NptConstants.RNC)) {
			attributes.add(new Attribute(getMessage("ucmdb.conf.rnc.object-id")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.rnc.name")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.rnc.site-id")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.rnc.type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.rnc.operator")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.rnc.eth-vc-mapping")));
			/*attributes.add(new Attribute(getMessage("ucmdb.conf.rnc.id")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ran.rnc.maxnbofNodebs")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ran.rnc.maxnbofcells")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ran.rnc.maxnbearlangs")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ran.rnc.maxnbusers")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ran.rnc.maxCsDLTrput")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ran.rnc.maxPsDLTrput")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ran.rnc.maxDLTrput")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ran.rnc.maxCsULTrput")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ran.rnc.maxPsULTrput")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ran.rnc.maxULTrput")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ran.rnc.availablechanelementsdownlink")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ran.rnc.availablechanelementsuplink")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ran.rnc.maxiublicense")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ran.rnc.maxIubTrputPerES")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ran.rnc.maxIubTrputPerMS")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ran.rnc.spusForRnc.mainSpu")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ran.rnc.spusForRnc.slot")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ran.rnc.spusForRnc.bhca")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ran.rnc.spusForRnc.spuType")));*/
		} else if (nodeType.equals(NptConstants.MDF_PORT)) {
			attributes.add(new Attribute("Port Name"));
			attributes.add(new Attribute("Row Index"));
			attributes.add(new Attribute("Column Index"));
			attributes.add(new Attribute("Copper Distribution Frame Id"));
			attributes.add(new Attribute("Color"));
			attributes.add(new Attribute("Description"));
			attributes.add(new Attribute("Cabinet Name"));
			attributes.add(new Attribute("BSW"));
			attributes.add(new Attribute("BSW Pair"));
		} else if (nodeType.equals(NptConstants.ODF_PORT)) {
			attributes.add(new Attribute("Port Name"));
			attributes.add(new Attribute("Row Index"));
			attributes.add(new Attribute("Column Index"));
			attributes.add(new Attribute("Fiber Distribution Frame Id"));
			attributes.add(new Attribute("Color"));
			attributes.add(new Attribute("Description"));
			attributes.add(new Attribute("Cabinet Name"));
			attributes.add(new Attribute("Magazine Name"));
			attributes.add(new Attribute("ATB name"));
			attributes.add(new Attribute("ATB Longitude"));
			attributes.add(new Attribute("ATB Latitude"));
			attributes.add(new Attribute("ATB Size"));
		} else if (nodeType.equals(NptConstants.ENODEB)) {
			attributes.add(new Attribute(NptConstants.idAttribute));
			attributes.add(new Attribute(NptConstants.nameAttribute));
			attributes.add(new Attribute(NptConstants.siteAttribute));
			attributes.add(new Attribute(NptConstants.typeAttribute));
			attributes.add(new Attribute("Operator"));
			attributes.add(new Attribute("Parent MMEs"));
			attributes.add(new Attribute("Parent SGWs"));
			attributes.add(new Attribute("Maximum # of cells"));
			attributes.add(new Attribute("Maximum # of outgoing ports"));
			attributes.add(new Attribute("Maximum # of users supported"));
			attributes.add(new Attribute("Uplink Peak throughput"));
			attributes.add(new Attribute("Downlink Peak throughput"));
			attributes.add(new Attribute("Max Power In Downlink"));
		} else if (nodeType.equals(NptConstants.CORE_ELEMENT)) {
			attributes.add(new Attribute(NptConstants.idAttribute));
			attributes.add(new Attribute(NptConstants.nameAttribute));
			attributes.add(new Attribute(NptConstants.siteAttribute));
			attributes.add(new Attribute(NptConstants.typeAttribute));
			attributes.add(new Attribute("Funtional Roles"));
			attributes.add(new Attribute("PreCfg"));
			attributes.add(new Attribute("External Code"));
		} else if (nodeType.equals(NptConstants.MSC)) {			
			attributes.add(new Attribute("objectId", NptConstants.idAttribute, 0, "objectId"));
			attributes.add(new Attribute("name", NptConstants.nameAttribute, 1, "name"));
			attributes.add(new Attribute("siteId", NptConstants.siteAttribute, 2, "siteId"));
			attributes.add(new Attribute("mscType", NptConstants.typeAttribute, 3, "mscType"));

			attributes.add(new Attribute("mscPool", "Msc Pool", 4, "mscPool"));
			attributes.add(new Attribute("maxNbErlangs", "Max # of Erlangs", 5, "maxNbErlangs"));                           
			attributes.add(new Attribute("maxNbCsSubscribers", "Max # of Subscribers", 6, "maxNbCsSubscribers"));          
			attributes.add(new Attribute("maxBscs", "Max # of BSCs", 7, "maxBscs"));                                        
			attributes.add(new Attribute("maxRncs", "Max # of RNCs", 8, "maxRncs"));                                        
			attributes.add(new Attribute("maxPagingCap", "Max paging capacity", 9, "maxPagingCap"));                        
			attributes.add(new Attribute("mscBhca", "Msc BHCA", 10, "mscBhca"));                                            
			attributes.add(new Attribute("max2GNbErlangs", "Max # 2G Erlangs", 11, "max2GNbErlangs"));                      
			attributes.add(new Attribute("maxNb2GCells", "Max # 2G Cells", 12, "maxNb2GCells"));                            
			attributes.add(new Attribute("maxNb2GCsSubscribers", "Max # 2G Cs Subscribers", 13, "maxNb2GCsSubscribers"));   
			attributes.add(new Attribute("maxNbBcchSdcch", "Max # BCCH/SDCCH", 14, "maxNbBcchSdcch"));                     
			attributes.add(new Attribute("maxNbTrxs", "Max # of TRXs", 15, "maxNbTrxs"));                                   
			attributes.add(new Attribute("maxNbErlangs4each2GLA", "Max # 2G Erlangs for each Location area", 16, "maxNbErlangs4each2GLA"));                 
			attributes.add(new Attribute("maxNb2GCells4eachLA", "Max # 2G Cells for each Location area", 17, "maxNb2GCells4eachLA"));                       
			attributes.add(new Attribute("maxNbCsSubscribers4each2GLA", "Max # 2G Cs Subscribers for each Location area", 18, "maxNbCsSubscribers4each2GLA")); 
			attributes.add(new Attribute("maxNbBcchSdcch4eachLA", "Max # 2G BCCH/SDCCH for each Location area", 19, "maxNbBcchSdcch4eachLA"));             
			attributes.add(new Attribute("maxNbTrx4eachLA", "Max # 2G TRXs for each Location area", 20, "maxNbTrx4eachLA"));                                
			attributes.add(new Attribute("max3GNbErlangs", "Max # 3G Erlangs", 21, "max3GNbErlangs"));                      
			attributes.add(new Attribute("maxNb3GCells", "Max # 3G Cell", 22, "maxNb3GCells"));                             
			attributes.add(new Attribute("maxNb3GCsSubscribers", "Max # 3G Cs Subscribers", 23, "maxNb3GCsSubscribers"));   
			attributes.add(new Attribute("maxNbErlangs4each3GLA", "Max # 3G Erlangs for each Location Area", 24, "maxNbErlangs4each3GLA"));                
			attributes.add(new Attribute("maxNb3GCells4eachLA", "Max # 3G Cells for each Location Area", 25, "maxNb3GCells4eachLA"));                      
			attributes.add(new Attribute("maxNbCsSubscribers4each3GLA", "Max # 3G Cs Subscribers for each Location Area", 26, "maxNbCsSubscribers4each3GLA")); 
		} else if (nodeType.equals(NptConstants.PGW)) {
			attributes.add(new Attribute("objectId",getMessage("ucmdb.conf.import.pgw.objectid"),0,"objectId"));

			attributes.add(new Attribute("name",getMessage("ucmdb.conf.import.pgw.pgwname"),1,"name"));

			attributes.add(new Attribute("elementNodeId",getMessage("ucmdb.conf.import.pgw.pgwid"),2,"elementNodeId"));

			attributes.add(new Attribute("siteId",getMessage("ucmdb.conf.import.pgw.siteid"),3,"site"));

			attributes.add(new Attribute("type",getMessage("ucmdb.conf.import.pgw.pgw-type"),4,"type"));

			attributes.add(new Attribute("maxNbThroughput",getMessage("ucmdb.conf.import.pgw.max-throughput"),5,"maxNbThroughput"));
			
		} else if (nodeType.equals(NptConstants.IPCLK)) {
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ipclk.objectId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ipclk.name")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ipclk.clockId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ipclk.siteId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ipclk.type")));
		} else if (nodeType.equals(NptConstants.SGSN)) {
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sgsn.objectId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sgsn.name")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sgsn.maxAttachedSubscribers")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sgsn.maxNb2gCells")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sgsn.maxNb2gPsSubscribers")));

			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sgsn.maxNb2gThroughput")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sgsn.maxNb3gCells")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sgsn.maxNb3gPsSubscribers")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sgsn.maxNb3gThroughput")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sgsn.maxNbAssignedPdch")));

			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sgsn.maxNbAssignedPdch4eachRA")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sgsn.maxNbBcchSdcch")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sgsn.maxNbBcchSdcch4eachRA")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sgsn.maxNbCells4each2GRA")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sgsn.maxNbCells4each3GRA")));

			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sgsn.maxNbOfBscs")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sgsn.maxNbOfRncs")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sgsn.maxNbPsSubscribers4each2GRA")));
			// attributes.add(new
			// Attribute(getMessage("ucmdb.conf.import.sgsn.maxNb3gPsSubscribersForEachRoutingArea")));
			// attributes.add(new
			// Attribute(getMessage("ucmdb.conf.import.sgsn.maxNbTrxsForEachRoutingArea")));

			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sgsn.maxNbTrxs")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sgsn.maxThroughput")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sgsn.maxTrputKbps4each2GRA")));
			// attributes.add(new
			// Attribute(getMessage("ucmdb.conf.import.sgsn.maxNb3gThroughputForEachRoutingArea")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sgsn.maxPagingCapacity")));

			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sgsn.site.id")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sgsn.type")));
			// attributes.add(new
			// Attribute(getMessage("ucmdb.conf.import.sgsn.maxTrputKbps4each2GRA")));
		} else if (nodeType.equals(NptConstants.GGSN)) {
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ggsn.objectId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ggsn.name")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ggsn.maxNbThroughput")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ggsn.site.id")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ggsn.type")));
		} else if (nodeType.equals(NptConstants.SGW)) {
			attributes.add(new Attribute("objectId",getMessage("ucmdb.conf.import.sgw.objectId"),0,"objectId"));

			attributes.add(new Attribute("name",getMessage("ucmdb.conf.import.sgw.name"),1,"name"));

			attributes.add(new Attribute("maxNbThroughput",getMessage("ucmdb.conf.import.sgw.maxNbThroughput"),2,"maxNbThroughput"));

			attributes.add(new Attribute("siteId",getMessage("ucmdb.conf.import.sgw.site.id"),3,"site"));

			attributes.add(new Attribute("type",getMessage("ucmdb.conf.import.sgw.type"),4,"sgwType"));

			attributes.add(new Attribute("operator",getMessage("ucmdb.conf.import.sgw.operator"),5,"operator"));

			attributes.add(new Attribute("ethVCMapping",getMessage("ucmdb.conf.import.sgw.eth.vc.mapping"),6,"ethVCMapping"));


		} else if (nodeType.equals(NptConstants.MGW)) {

			attributes.add(new Attribute("objectId", getMessage("ucmdb.conf.import.mgw.objectId"), 0, "objectId"));
			attributes.add(new Attribute("name", getMessage("ucmdb.conf.import.mgw.name"), 1, "name"));
			attributes.add(new Attribute("siteId", getMessage("ucmdb.conf.import.mgw.site.id"), 2, "siteId"));
			attributes.add(new Attribute("typeName", getMessage("ucmdb.conf.import.mgw.type"), 3, "typeName"));
			attributes.add(new Attribute("softwareVersion", getMessage("ucmdb.conf.import.mgw.software.version"), 4, "softwareVersion"));
			attributes.add(new Attribute("mgwBhca", getMessage("ucmdb.conf.import.mgw.bhca"), 5, "mgwBhca"));
			attributes.add(new Attribute("simCallsMgw", getMessage("ucmdb.conf.import.mgw.simultaneous.calls.per"), 6, "simCallsMgw"));
			attributes.add(new Attribute("maxNbErlangs", getMessage("ucmdb.conf.import.mgw.max.erlangs"), 7, "maxNbErlangs"));


		} else if (nodeType.equals(NptConstants.MFS)) {
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.mfs.objectId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.mfs.name")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.mfs.site.id")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.mfs.type")));

		} else if (nodeType.equals(NptConstants.MSS)) {
			attributes.add(new Attribute("objectId", getMessage("ucmdb.conf.import.mss.objectId"), 0, "objectId"));
			attributes.add(new Attribute("name", getMessage("ucmdb.conf.import.mss.name"), 1, "name"));
			attributes.add(new Attribute("siteId", getMessage("ucmdb.conf.import.mss.site.id"), 2, "siteId"));
			attributes.add(new Attribute("mssType", getMessage("ucmdb.conf.import.mss.type"), 3, "mssType"));

			attributes.add(new Attribute("maxErlangs", getMessage("ucmdb.conf.import.mss.maxErlangs"), 4, "maxErlangs"));
			attributes.add(new Attribute("maxSubscribers", getMessage("ucmdb.conf.import.mss.maxSubscribers"), 5, "maxSubscribers"));
			attributes.add(new Attribute("maxBscs", getMessage("ucmdb.conf.import.mss.maxBscs"), 6, "maxBscs"));
			attributes.add(new Attribute("maxRncs", getMessage("ucmdb.conf.import.mss.maxRncs"), 7, "maxRncs"));
			attributes.add(new Attribute("maxLinksInterfaceBoard", getMessage("ucmdb.conf.import.mss.maxLinksInterfaceBoard"), 8, "maxLinksInterfaceBoard"));
			attributes.add(new Attribute("maxLinksSignalingBoard", getMessage("ucmdb.conf.import.mss.maxLinksSignalingBoard"), 9, "maxLinksSignalingBoard"));
			attributes.add(new Attribute("maxPagingCap", getMessage("ucmdb.conf.import.mss.maxPagingCap"), 10, "maxPagingCap"));
			attributes.add(new Attribute("maxSignalingCards", getMessage("ucmdb.conf.import.mss.maxSignalingCards"), 11, "maxSignalingCards"));
			attributes.add(new Attribute("maxInterfaceCards", getMessage("ucmdb.conf.import.mss.maxInterfaceCards"), 12, "maxInterfaceCards"));
			attributes.add(new Attribute("maxE1PerBoard", getMessage("ucmdb.conf.import.mss.maxE1PerBoard"), 13, "maxE1PerBoard"));
			attributes.add(new Attribute("maxStmPerBoard", getMessage("ucmdb.conf.import.mss.maxStmPerBoard"), 14, "maxStmPerBoard"));
			attributes.add(new Attribute("maxSignalLinksPerBoard", getMessage("ucmdb.conf.import.mss.maxSignalLinksPerBoard"), 15, "maxSignalLinksPerBoard"));
			attributes.add(new Attribute("mssBhca", getMessage("ucmdb.conf.import.mss.mssBhca"), 16, "mssBhca"));

			attributes.add(new Attribute("max2GErlangs", getMessage("ucmdb.conf.import.mss.max2GErlangs"), 17, "max2GErlangs"));
			attributes.add(new Attribute("max2GCells", getMessage("ucmdb.conf.import.mss.max2GCells"), 18, "max2GCells"));
			attributes.add(new Attribute("max2GSubscribers", getMessage("ucmdb.conf.import.mss.max2GSubscribers"), 19, "max2GSubscribers"));
			attributes.add(new Attribute("maxBcchSdcch", getMessage("ucmdb.conf.import.mss.maxBcchSdcch"), 20, "maxBcchSdcch"));
			attributes.add(new Attribute("maxTrxs", getMessage("ucmdb.conf.import.mss.maxTrxs"), 21, "maxTrxs"));

			attributes.add(new Attribute("max2GErlangs4EachLocArea", getMessage("ucmdb.conf.import.mss.max2GErlangs4EachLocArea"), 22, "max2GErlangs4EachLocArea"));
			attributes.add(new Attribute("max2GCells4EachLocArea", getMessage("ucmdb.conf.import.mss.max2GCells4EachLocArea"), 23, "max2GCells4EachLocArea"));
			attributes.add(new Attribute("max2GSubscribers4EachLocArea", getMessage("ucmdb.conf.import.mss.max2GSubscribers4EachLocArea"), 24, "max2GSubscribers4EachLocArea"));
			attributes.add(new Attribute("maxBcchSdcch4EachLocArea", getMessage("ucmdb.conf.import.mss.maxBcchSdcch4EachLocArea"), 25, "maxBcchSdcch4EachLocArea"));
			attributes.add(new Attribute("maxTrxs4EachLocArea", getMessage("ucmdb.conf.import.mss.maxTrxs4EachLocArea"), 26, "maxTrxs4EachLocArea"));

			attributes.add(new Attribute("max3GErlangs", getMessage("ucmdb.conf.import.mss.max3GErlangs"), 27, "max3GErlangs"));
			attributes.add(new Attribute("max3GCells", getMessage("ucmdb.conf.import.mss.max3GCells"), 28, "max3GCells"));
			attributes.add(new Attribute("max3GSubscribers", getMessage("ucmdb.conf.import.mss.max3GSubscribers"), 29, "max3GSubscribers"));
			attributes.add(new Attribute("max3GErlangs4EachLocArea", getMessage("ucmdb.conf.import.mss.max3GErlangs4EachLocArea"), 30, "max3GErlangs4EachLocArea"));
			attributes.add(new Attribute("max3GCells4EachLocArea", getMessage("ucmdb.conf.import.mss.max3GCells4EachLocArea"), 31, "max3GCells4EachLocArea"));
			attributes.add(new Attribute("max3GSubscribers4EachLocArea", getMessage("ucmdb.conf.import.mss.max3GSubscribers4EachLocArea"), 32, "max3GSubscribers4EachLocArea"));


		} else if (nodeType.equals(NptConstants.HSS)) {
			attributes.add(new Attribute("objectId", getMessage("ucmdb.conf.import.hss.objectId"), 0, "objectId"));          
			attributes.add(new Attribute("name", getMessage("ucmdb.conf.import.hss.hssName"), 1, "name"));                   
			attributes.add(new Attribute("siteId", getMessage("ucmdb.conf.import.hss.siteId"), 2, "siteId"));                 
			attributes.add(new Attribute("hssType", getMessage("ucmdb.conf.import.hss.hssType"), 3, "hssType"));              
			attributes.add(new Attribute("elementNodeId", getMessage("ucmdb.conf.import.hss.HssId"), 4, "elementNodeId"));    
			attributes.add(new Attribute("maxNbSubscribers", getMessage("ucmdb.conf.import.hss.maxNbOfSubscribers"), 5, "maxNbSubscribers")); 
		} else if (nodeType.equals(NptConstants.HLR)) {

			attributes.add(new Attribute("objectId", getMessage("ucmdb.conf.import.hlr.objectId"), 0, "objectId"));          
			attributes.add(new Attribute("name", getMessage("ucmdb.conf.import.hlr.hlrName"), 1, "name"));                    
			attributes.add(new Attribute("elementNodeId", getMessage("ucmdb.conf.import.hlr.hlrId"), 2, "elementNodeId"));    
			attributes.add(new Attribute("siteId", getMessage("ucmdb.conf.import.hlr.siteId"), 3, "siteId"));                 
			attributes.add(new Attribute("hlrType", getMessage("ucmdb.conf.import.hlr.hlrType"), 4, "hlrType"));              
			attributes.add(new Attribute("maxNbSubscribers", getMessage("ucmdb.conf.import.hlr.maxNbOfSubscribers"), 5, "maxNbSubscribers")); 
		} else if (nodeType.equals(NptConstants.RAN_BS)) {
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ran-bs.objectId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ran-bs.name")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ran-bs.siteId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ran-bs.type")));
			// attributes.add(new
			// Attribute(getMessage("ucmdb.conf.import.ran-bs.softwareVersion")));
			// attributes.add(new
			// Attribute(getMessage("ucmdb.conf.import.ran-bs.technologySupported")));
			// attributes.add(new
			// Attribute(getMessage("ucmdb.conf.import.ran-bs.additionalInformation")));

		} else if (nodeType.equals(NptConstants.NODEB)) {
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.nodeb.objectId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.nodeb.name")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.nodeb.siteId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.nodeb.type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.nodeb.maxnbofcells")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.nodeb.maxnbearlangs")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.nodeb.maxnbofpsusers")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.nodeb.maxnbofcsusers")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.nodeb.maxCsDLTrput")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.nodeb.maxCsULTrput")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.nodeb.maxPsDLTrput")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.nodeb.maxPsULTrput")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.nodeb.maxDLTrput")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.nodeb.availablechannelelementsDownlink")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.nodeb.availablechannelelementsUplink")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.nodeb.availableCesPerCellinDownLink")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.nodeb.availableCesPerCellinUpLink")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.nodeb.maxTransmitPowerPerCell")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.nodeb.maxRtwpPerCell")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.nodeb.maxTransmitPower")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.nodeb.operator")));
			// attributes.add(new
			// Attribute(getMessage("ucmdb.conf.import.nodeb.parentRnc")));

		} else if (nodeType.equals(NptConstants.ROLE2G)) {

			attributes.add(new Attribute(getMessage("RAN-BS Object ID")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ran-bs.name")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ran-bs.siteId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ran-bs.type")));
			attributes.add(new Attribute("btsId", getMessage("ucmdb.csv.attribute.bts.id"), 0, "btsId"));
			attributes.add(new Attribute("btsName", getMessage("ucmdb.csv.attribute.bts.name"), 1, "btsName"));

			attributes.add(new Attribute("Max # of TRXs"));
			attributes.add(new Attribute("Max # of Cells"));
			attributes.add(new Attribute("Max # of TRXs for each cell"));
			attributes.add(new Attribute("Max # of assigned PDCH Downlink"));
			attributes.add(new Attribute("Max # of assigned PDCH per cell Downlink"));
			attributes.add(new Attribute("Max # of Erlangs"));
			attributes.add(new Attribute("Max # of Erlangs per cell"));
			attributes.add(new Attribute("Max DL throughput (Kbps)"));
			attributes.add(new Attribute("Max DL throughput per cell (Kbps)"));

			attributes.add(new Attribute("Max UL throughput (Kbps)"));
			attributes.add(new Attribute("Max UL throughput per cell (Kbps)"));
			attributes.add(new Attribute("LAPD bandwidth(Kbps)"));
			attributes.add(new Attribute("OML bandwidth (Kbps)"));
			attributes.add(new Attribute("Dynamic Abic support"));
			attributes.add(new Attribute("Max # Outgoing ports"));
			attributes.add(new Attribute("Max # assigned PDCH Uplink"));
			attributes.add(new Attribute("Max # assigned PDCH for each cell in Uplink"));
		}

		else if (nodeType.equals(NptConstants.ROLE3G)) {

			attributes.add(new Attribute(getMessage("RAN-BS Object ID")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ran-bs.name")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ran-bs.siteId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ran-bs.type")));
			attributes.add(new Attribute(getMessage("NodeB Object Id")));
			attributes.add(new Attribute(getMessage("NodeB Name")));
			attributes.add(new Attribute(getMessage("NodeB Maximum # of cells")));
			attributes.add(new Attribute(getMessage("NodeB Maximum # of Erlangs")));

			attributes.add(new Attribute(getMessage("NodeB Maximum # of PS users supported")));
			attributes.add(new Attribute(getMessage("NodeB Maximum # of CS users supported")));
			attributes.add(new Attribute(getMessage("NodeB Max CS DL throughput (kbps)")));
			attributes.add(new Attribute(getMessage("NodeB Max CS UL throughput (kbps)")));
			attributes.add(new Attribute(getMessage("NodeB Max PS DL throughput (kbps)")));
			attributes.add(new Attribute(getMessage("NodeB Max PS UL throughput (kbps)")));
			attributes.add(new Attribute(getMessage("NodeB Max DL throughput (kbps)")));
			attributes.add(new Attribute(getMessage("NodeB Max UL throughput (kbps)")));
			attributes.add(new Attribute(getMessage("NodeB Available Channel elements in Downlink")));
			attributes.add(new Attribute(getMessage("NodeB Available Channel elements in Uplink")));
			attributes.add(new Attribute(getMessage("Available CEs per cell in Downlink")));
			attributes.add(new Attribute(getMessage("Available CEs per cell in Uplink")));
			attributes.add(new Attribute(getMessage("Max Transmit Power per cell")));
			attributes.add(new Attribute(getMessage("Max RTWP per Cell")));
			attributes.add(new Attribute(getMessage("Max Transmit Power")));
		}

		else if (nodeType.equals(NptConstants.ROLE4G)) {
			attributes.add(new Attribute(getMessage("RAN-BS Object ID")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ran-bs.name")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ran-bs.siteId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ran-bs.type")));

			attributes.add(new Attribute(getMessage("ENodeB Object ID")));
			attributes.add(new Attribute(getMessage("ENodeB Name")));
			attributes.add(new Attribute(getMessage("ENodeB Maximum # of cells")));
			attributes.add(new Attribute(getMessage("ENodeB Maximum # outgoing ports")));
			attributes.add(new Attribute(getMessage("ENodeB Maximum # of users supported")));
			attributes.add(new Attribute(getMessage("ENodeB Uplink Peak throughput")));
			attributes.add(new Attribute(getMessage("ENodeB Downlink Peak throughput")));
			attributes.add(new Attribute(getMessage("ENodeB Max Power in Downlink")));

		}

		else if (nodeType.equals(NptConstants.MME)) {
			attributes.add(new Attribute("objectId",getMessage("ucmdb.conf.import.mme.objectId"),0,"objectId"));

			attributes.add(new Attribute("name",getMessage("ucmdb.conf.import.mme.name"),1,"name"));

			attributes.add(new Attribute("siteId",getMessage("ucmdb.conf.import.mme.site.id"),2,"siteId"));

			attributes.add(new Attribute("type",getMessage("ucmdb.conf.import.mme.type"),3,"type"));

		}

		else if (nodeType.equals(NptConstants.TRAU)) {
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.trau.objectId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.trau.name")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.trau.site.id")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.trau.type")));
		}

		else if (nodeType.equals(NptConstants.IPDATA)) {
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-data.ip-address")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-data.node-type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-data.interface-name")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-data.subinterface-index")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-data.subnet-mask")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-data.gateway")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-data.ip-status")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-data.description")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-data.requester")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-data.assigned-by")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-data.zone")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-data.date")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-data.site")));
		}

		else if (nodeType.equals(NptConstants.IPDATAV6)) {
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-data-v6.node-type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-data-v6.interface-name")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-data-v6.subinterface-index")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-data-v6.ip-address")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-data-v6.prefix")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-data-v6.gateway")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-data-v6.ip-status")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-data-v6.description")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-data-v6.requester")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-data-v6.assigned-by")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-data-v6.zone")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-data-v6.date")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-data-v6.site")));
		}

		else if (nodeType.equals(NptConstants.TRAUBOARD)) {
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.trau-board.objectId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.trau-board.name")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.trau-board.site.id")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.trau-board.type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.trau-board.nameWithinParent")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.trau-board.trauName")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.trau-board.allocatedPool")));
		}

		else if (nodeType.equals(NptConstants.BOARD)) {
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.board.node-type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.board.objectId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.board.cabinet")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.board.shelf")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.board.slot")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.board.index-on-slot")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.board.board-type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.board.caption")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.board.terminalId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.board.far-endId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.board.board-model")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.board.board-part-number")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.board.board-description")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.board.board-manufacturer")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.board.board-manufacturing-date")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.board.board-serial-number")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.board.board-dump-serial-number")));

		} else if (nodeType.equals(NptConstants.CABINET)) {
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.cabinet.node-type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.cabinet.objectId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.cabinet.cabinet-description")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.cabinet.cabinet-index")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.cabinet.cabinet-type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.cabinet.cabinet-manufacturer")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.cabinet.cabinet-manufacturing-date")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.cabinet.cabinet-part-number")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.cabinet.cabinet-sn")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.cabinet.cabinet-issue-number")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.cabinet.type-category")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.cabinet.siteId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.cabinet.site-name")));

		} else if (nodeType.equals(NptConstants.VLAN)) {
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.vlan.objectId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.vlan.node.type.model")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.s.vlan")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.vlan.level")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.vlan.sub.interface.index")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.vlan.type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.vlan.mode")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.vlan.encapsulation.type")));
		} else if (nodeType.equals(NptConstants.ReservedVlan)) {
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.reserved.vlan.node.name")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.reserved.vlan.vlan.tag")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.reserved.vlan.description")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.reserved.vlan.requester")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.reserved.vlan.assigned.by")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.reserved.vlan.date")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.reserved.vlan.node.type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.reserved.vlan.zone")));
		} else if (nodeType.equals(NODES.SERVICE_INSTANCE_INTERFACE.toString())) {
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.serviceInstance.node")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.serviceInstance.node.type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.serviceInstance.physicalinterface")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.serviceInstance.serviceInstance")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.serviceInstance.type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.serviceInstance.bridgedomain")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.serviceInstance.encapsulation")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.serviceInstance.vid")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.serviceInstance.state")));
		} else if (nodeType.equals(NptConstants.SUBINTERFACE)) {
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.subInterface.objectId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.subInterface.node.type.model")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.subInterface.parentInterface.name")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.subInterface.index")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.subInterface.ipAddress")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.subInterface.subnetMask")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.subInterface.ipAddressV6")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.subInterface.prefix")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.subInterface.linkLocal")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.subInterface.vlanId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.subInterface.mac")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.subInterface.cvlanId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.subInterface.encapsulation.type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.subInterface.adminStatus")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.subInterface.interfaceState")));
		}

		else if (nodeType.equals(NptConstants.SHELF)) {
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.shelf.node-type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.shelf.objectId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.shelf.cabinet-index")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.shelf.shelf-index")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.shelf.shelf-description")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.shelf.shelf-type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.shelf.ru-index")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.shelf.shelf-manufacturer")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.shelf.shelf-manufacturing-date")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.shelf.shelf-part-number")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.shelf.shelf-sn")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.shelf.shelf-issue-number")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.shelf.type-category")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.shelf.siteId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.shelf.site-name")));

		}

		else if (nodeType.equals(NptConstants.PORT)) {
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.port.node-type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.port.objectId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.port.cabinet-index")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.port.shelf-index")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.port.slot")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.port.index-on-slot")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.port.index-on-board")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.port.interface-name")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.port.interface-type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.port.line-state")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.port.s-vlan")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.port.c-vlan")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.port.vlan-set-trunk")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.port.mac")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.port.external-state")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.port.possible-level")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.port.interface-status")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.port.sfp-description")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.port.admin-state")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.port.station-name")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.port.physical-interface")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.port.siteId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.port.site.name")));

		} else if (nodeType.equals(NptConstants.IPRANGE)) {
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-range.from")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-range.to")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-range.mask")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-range.status")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-range.description")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-range.requester")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-range.assigned-by")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-range.zone")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-range.site")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ip-range.date")));

		}

		else if (nodeType.equals(NptConstants.PASSIVE_ELEMENT)) {
			if (category != null) {
				List<com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute> attributeList = UcmdbServiceProvider
						.getInstance().getAttributeService()
						.findAnyMatching(QAttribute.attribute.category.eq(category.getId()));

				if (attributeList == null) {
					attributeList = new ArrayList<>();
				}
				com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute a = null;
				if (category.getType().equals(CategoryType.NODE)) {

					Attribute objIdAttr = new Attribute("ObjectID");
					objIdAttr.setClazz(String.class);
					objIdAttr.setCol(0);
					attributes.add(objIdAttr);

					Attribute parentAttr = new Attribute("Parent Name");
					parentAttr.setClazz(String.class);
					parentAttr.setCol(1);
					attributes.add(parentAttr);

					Attribute siteAttr = new Attribute("Site Id");
					siteAttr.setClazz(String.class);
					siteAttr.setCol(2);
					attributes.add(siteAttr);

					Attribute statusAttr = new Attribute("Status");
					statusAttr.setClazz(String.class);
					statusAttr.setCol(3);
					attributes.add(statusAttr);

					Collections.sort(attributeList,
							new Comparator<com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute>() {
								@Override
								public int compare(
										com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute o1,
										com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute o2) {
									if (o1 != null && o2 != null) {
										return o1.getName().compareTo(o2.getName());
									}
									return Integer.MIN_VALUE;
								}
							});

					for (int i = 0; i < attributeList.size(); i++) {
						a = attributeList.get(i);
						Attribute newAttr = new Attribute(a.getName());
						if (a.getAttributeType() != null)
							newAttr.setClazz(a.getAttributeType().getEquivalentJavaClass());
						newAttr.setCol(i + 4);
						attributes.add(newAttr);
					}
					return attributes;
				} else {

					Attribute objIdAttr = new Attribute("ObjectID");
					objIdAttr.setClazz(String.class);
					objIdAttr.setCol(0);
					attributes.add(objIdAttr);

					Attribute manufacturerAttr = new Attribute("Manufacturer");
					manufacturerAttr.setClazz(String.class);
					manufacturerAttr.setCol(1);
					attributes.add(manufacturerAttr);

					for (int i = 0; i < attributeList.size(); i++) {
						a = attributeList.get(i);
						Attribute newAttr = new Attribute(a.getName());
						newAttr.setClazz(a.getAttributeType().getEquivalentJavaClass());
						newAttr.setCol(i + 2);
						attributes.add(newAttr);
					}
				}
			}
		}

		else if (nodeType.equals(NptConstants.ADDITIONALINFO)) {
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.additional.info.object.id")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.additional.info.object.type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.additional.info.attribute")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.additional.info.value")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.additional.info.category")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.additional.info.note")));
		}

		else if (nodeType.equals(NptConstants.REGIONS) || isExchange || isCabinet || isDP) {
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.region.name")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.region.abbreviation")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.region.level")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.region.parent")));
		}

		else if (nodeType.equals(NptConstants.ZONE) || isExchange || isCabinet || isDP) {
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.zone.id")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.zone.name")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.zone.type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.zone.parent.id")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.zone.parent.name")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.zone.area")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.zone.x")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.zone.y")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.zone.order")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.zone.boundary.type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.zone.zone.category")));
		}
		
		else if(nodeType.equals(NptConstants.CCINFORMATION)) {
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.cc.information.object.id")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.cc.information.node.type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.cc.information.cc1")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.cc.information.cc2")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.cc.information.trib.detail1")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.cc.information.trib.detail2")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.cc.information.transmission.mode")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.cc.information.description")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.cc.information.bpcc1")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.cc.information.bpcc2")));
		}
		
		else if(nodeType.equals(NptConstants.CONFIGURED_RING)) {
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ring")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ring.technology")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ring.capacity")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ring.description")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ring.status")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ring.status.neId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ring.status.isMaster")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ring.status.isBachUp")));
		}
		
		else if(nodeType.equals(NptConstants.NAMING_CONVENTION)) {
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.naming.rules.node.type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.naming.rules.type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.naming.rule")));
		}
		
		else if(nodeType.equals(NptConstants.PORT_CONNECTION))
		{
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.portConnection.src.ne.id")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.portConnection.src.ne.type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.portConnection.src.ne.port.key")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.portConnection.far.ne.id")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.portConnection.far.ne.type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.portConnection.far.ne.port.key")));
		}
		else if(nodeType.equals(NptConstants.SRANCONTROLLER))
		{
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sran.controller.object.id")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sran.controller.name")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sran.controller.id")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sran.controller.site.id")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sran.controller.type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sran.controller.status")));
		}
		else if (nodeType.equals(NptConstants.DeviceManagement)) {
			
			attributes.add(new Attribute(UcmdbI18nManager.getText("ucmdb.conf.objectId")));
			attributes.add(new Attribute(UcmdbI18nManager.getText("ucmdb.conf.nodeType")));
			attributes.add(new Attribute(UcmdbI18nManager.getText("ucmdb.conf.loopbackinterface.name")));
			attributes.add(new Attribute(UcmdbI18nManager.getText("ucmdb.conf.loopbackinterface.ipAddress")));
			attributes.add(new Attribute(UcmdbI18nManager.getText("ucmdb.conf.loopbackinterface.mask")));
			attributes.add(new Attribute(UcmdbI18nManager.getText("ucmdb.conf.loopbackinterface.gateway")));
			attributes.add(new Attribute(UcmdbI18nManager.getText("ucmdb.conf.loopbackinterface.vlan")));
			attributes.add(new Attribute(UcmdbI18nManager.getText("ucmdb.conf.loopbackinterface.description")));
			attributes.add(new Attribute(UcmdbI18nManager.getText("ucmdb.conf.adminStatus")));
			attributes.add(new Attribute(UcmdbI18nManager.getText("ucmdb.conf.state")));
		}
		else if(nodeType.equals(NptConstants.GNODEB))
		{
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.gnodeb.object.id")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.gnodeb.name")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.gnodeb.site.id")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.gnodeb.type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.gnodeb.operator")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.gnodeb.parent.mme")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.gnodeb.parent.sgw")));
			
		}
		else if(nodeType.equals(NptConstants.SITE_COMPONENT))
		{
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.site-component.node-id")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.site-component.node-type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.site-component.physical-id")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.site-component.comments")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.site-component.tx-medium")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.site-component.north-bound-tx-type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.site-component.total-number-of-physical-sites-connected")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.site-component.total-number-of-links")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.site-component.far-end-site-ids")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.site-component.no-of-1plus1-links")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.site-component.ring-details")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.site-component.north-bound")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.site-component.msan-gponid")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.site-component.ranid")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.site-component.power-type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.site-component.battery-backup-status")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.site-component.engineer")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.site-component.site-type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.site-component.tower-type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.site-component.tower-height")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.site-component.coloc-other-operator")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.site-component.indoor-outdoor")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.site-component.access")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.site-component.key-required")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.site-component.key-location")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.site-component.remarks")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.site-component.km-from-hub-location")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.site-component.data-owner")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.site-component.site-classification")));
		}
		else if(nodeType.equals(NptConstants.RSVP))
		{
			attributes.add(new Attribute(getMessage("ucmdb.conf.rsvp.objectId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.rsvp.sourceNode.objectId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.rsvp.destinationNode.objectId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.rsvp.flowType")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.rsvp.flowLoad")));
		}
		else if(nodeType.equals(NptConstants.HSRP))
		{
			attributes.add(new Attribute(getMessage("ucmdb.conf.hsrp.objectId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.hsrp.nodeType")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.hsrp.nodeInterfaceName")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.hsrp.subInterfaceIndex")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.hsrp.ipAddress")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.hsrp.subnetMask")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.hsrp.gateway")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.hsrp.hsrpGroup")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.hsrp.hsrpPriority")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.hsrp.vlanId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.hsrp.hsrpType")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.hsrp.track")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.hsrp.reducation")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.hsrp.authentication")));
		}
		
		else if(nodeType.equals(NptConstants.LOGICAL_CONFIGUEARION))
		{
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.logical-configuearion.objectId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.logical-configuearion.nodeType")));
			if (commandId != null) {
	            Command command = UcmdbServiceProvider.getInstance().getCommandService().loadById(commandId);
	            if (command != null) {
	                List<Parameter> parameters = UcmdbServiceProvider.getInstance().getParameterService()
	                        .findAnyMatching(QParameter.parameter.command.eq(command.getId()));
	                for (Parameter p : parameters) {
	                    attributes.add(new Attribute(p.getDisplayName()));
	                }
	            }
	        }
		}
		else if(nodeType.equals(NODES.NEIGHBOR_RECORD.toString()))
		{
			attributes.add(new Attribute(getMessage("ucmdb.conf.neighboring.local.node"))); 
			attributes.add(new Attribute(getMessage("ucmdb.conf.neighboring.local.ip"))); 
			attributes.add(new Attribute(getMessage("ucmdb.conf.neighboring.far.node"))); 
			attributes.add(new Attribute(getMessage("ucmdb.conf.neighboring.far.ip")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.neighboring.description")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.neighboring.hold.time")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.neighboring.status")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.neighboring.local.port")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.neighboring.far.port")));
		}
		else if(nodeType.equals(NptConstants.IPROUTINGTABLE))
		{
			attributes.add(new Attribute(getMessage("ucmdb.conf.ip.routing.table.objectId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ip.routing.table.nodetypemodel")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ip.routing.table.routing.Protocol")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ip.routing.table.network")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ip.routing.table.mask")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ip.routing.table.next.hop.ip")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ip.routing.table.admin.cost")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ip.routing.table.metric")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ip.routing.table.local.interface")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ip.routing.table.age")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ip.routing.table.description")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.ip.routing.table.status")));
		}
		else if(nodeType.equals(NptConstants.CAPACITY_PLANNING_INFO))
		{
			attributes.add(new Attribute(getMessage("ucmdb.conf.capacity.planning.info.nodeType")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.capacity.planning.info.object.name")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.capacity.planning.info.maxE1.VC12")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.capacity.planning.info.maxVC3")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.capacity.planning.info.maxVC4")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.capacity.planning.info.max.mbps.switching")));
		}
		else if (nodeType.equals(NptConstants.PROBE)){
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.probe.routerId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.probe.probeId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.probe.probeName")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.probe.probeType")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.probe.probeOwner")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.probe.routerProbeName")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.probe.destinationIpAddress")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.probe.destinationHost")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.probe.frequency")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.probe.numberOfPackets")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.probe.description")));
		}
		else if(nodeType.equals(NptConstants.EricssonTeminalID))
		{
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ericssonTerminalId.idu")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ericssonTerminalId.slot")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ericsson.terminalId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ericssonTerminalId.farEndId")));
		}
		else if(nodeType.equals(NptConstants.INTERFACE_CONFIG))
		{
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.interface.config.ne.type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.interface.config.ne.object.id")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.interface.config.interface")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.interface.config.status")));
		}
		else if(nodeType.equals(NptConstants.SITE_WAREHOUSE_ASSOCIATION))
		{
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sitewarehouseassociation.siteidname")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.sitewarehouseassociation.warehouseidname")));
		}
		else if(nodeType.equals(NptConstants.CUSTOM_NE_ASSOCIATION))
		{
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.customNe.NeType")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.customNe.NeID")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.customerNeRelation.customerId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.salNeRelation.sla.category")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.customNe.service.account")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.customNe.configured.Ring")));
		}else if(nodeType.equals(NptConstants.PortChannel) || nodeType.equals(NptConstants.IpTrunk) || nodeType.equals(NptConstants.EthernetTrunk) || nodeType.equals(NptConstants.MpGroup) || "LAG".equals(nodeType) || "Service".equals(nodeType) || nodeType.equals(NptConstants.CPOSTRUNK_INTERFACE)|| nodeType.equals(NptConstants.GLOBALMPGROUP_INTERFACE))
		{
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.objectId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.nodeType")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.interface")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ipData.ipAddress")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ipData.subnetMask")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ipDataV6.ipAddress")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ipDataV6.prefix")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.linkLocalAddress")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.vrf")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.description")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.vlan.vlanId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.vlan.trunk")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.interface.physicalAddress")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.vlan.cvlanId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.adminStatus")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.state")));
		}else if(nodeType.equals(NptConstants.PHYSICAL_CONFIGURATION)) {
			attributes.add(new Attribute(getMessage("ucmdb.physical-configuration.import.node-type")));
			attributes.add(new Attribute(getMessage("ucmdb.physical-configuration.import.objectId")));
			attributes.add(new Attribute(getMessage("ucmdb.physical-configuration.import.cabinet")));
			attributes.add(new Attribute(getMessage("ucmdb.physical-configuration.import.shelf")));
			attributes.add(new Attribute(getMessage("ucmdb.physical-configuration.import.slot")));
			attributes.add(new Attribute(getMessage("ucmdb.physical-configuration.import.index-on-slot")));
			attributes.add(new Attribute(getMessage("ucmdb.physical-configuration.import.board-type")));
			attributes.add(new Attribute(getMessage("ucmdb.physical-configuration.import.protection-board")));
			attributes.add(new Attribute(getMessage("ucmdb.physical-configuration.import.merged-board")));
			attributes.add(new Attribute(getMessage("ucmdb.physical-configuration.import.interface-type")));
			attributes.add(new Attribute(getMessage("ucmdb.physical-configuration.import.index-on-board")));
			attributes.add(new Attribute(getMessage("ucmdb.physical-configuration.import.line-state")));
			attributes.add(new Attribute(getMessage("ucmdb.physical-configuration.import.transceiver-description")));
			attributes.add(new Attribute(getMessage("ucmdb.physical-configuration.import.terminal-id")));
			attributes.add(new Attribute(getMessage("ucmdb.physical-configuration.import.far-end-id")));
			attributes.add(new Attribute(getMessage("ucmdb.physical-configuration.import.caption")));
			attributes.add(new Attribute(getMessage("ucmdb.physical-configuration.import.admin-state")));
			attributes.add(new Attribute(getMessage("ucmdb.physical-configuration.import.support-pmp")));
			attributes.add(new Attribute(getMessage("ucmdb.physical-configuration.import.support-xpic")));
			attributes.add(new Attribute(getMessage("ucmdb.physical-configuration.import.xpic-board")));
			attributes.add(new Attribute(getMessage("ucmdb.physical-configuration.import.interface-status")));
		}else if(nodeType.equals(NptConstants.RING_INTERFACE))
		{
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.objectId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.nodeType")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.interface")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ipData.ipAddress")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ipData.subnetMask")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ipDataV6.ipAddress")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ipDataV6.prefix")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.linkLocalAddress")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.vrf")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.description")));
			attributes.add(new Attribute("RPR Total Bandwith"));
			attributes.add(new Attribute("East RPR Fairness A1"));
			attributes.add(new Attribute("West RPR Fairness A1"));
			attributes.add(new Attribute("East Fairness Alloced-Bandwith"));
			attributes.add(new Attribute("West Fairness Alloced-Bandwith"));
			attributes.add(new Attribute("East RPR Fairness Weight"));
			attributes.add(new Attribute("West RPR Fairness Weight"));
			attributes.add(new Attribute("East RPR Fairness Reserved-Bandwith"));
			attributes.add(new Attribute("West RPR Fairness Reserved-Bandwith"));
			attributes.add(new Attribute("Local MAC Address"));
			attributes.add(new Attribute("East Neighbor's MAC Address"));
			attributes.add(new Attribute("West Neighbor's MAC Address"));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.interface.physicalAddress")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.adminStatus")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.state")));
		}else if(nodeType.equals(NptConstants.LOOPBACK) || nodeType.equals(NptConstants.Virtual_Ethernet))
		{
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.objectId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.nodeType")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.interface")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ipData.ipAddress")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ipData.subnetMask")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ipDataV6.ipAddress")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ipDataV6.prefix")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.linkLocalAddress")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.vrf")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.description")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.interface.physicalAddress")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.adminStatus")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.state")));
		}else if(nodeType.equals(NptConstants.Tunnel))
		{
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.objectId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.nodeType")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.interface")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ipData.ipAddress")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ipData.subnetMask")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ipDataV6.ipAddress")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ipDataV6.prefix")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.linkLocalAddress")));
			attributes.add( new Attribute(getMessage("ucmdb.conf.import.vrf")));
			attributes.add( new Attribute(getMessage("ucmdb.conf.import.description")));
			attributes.add( new Attribute(getMessage("ucmdb.conf.import.protocol")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.destination")));
			attributes.add( new Attribute(getMessage("ucmdb.conf.import.path")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.metric")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.interfaceId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.interface.physicalAddress")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.adminStatus")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.state")));
		} else if(nodeType.equals(NptConstants.VLANInterface))
		{
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.objectId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.nodeType")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.interface")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ipData.ipAddress")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ipData.subnetMask")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ipDataV6.ipAddress")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.ipDataV6.prefix")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.linkLocalAddress")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.vrf")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.description")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.vlan.vlanId")));
			
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.interface.physicalAddress")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.vlan.cvlanId")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.vlan.type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.adminStatus")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.state")));
		}

		else if(nodeType.equals(NptConstants.GROUP))
		{
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.group.name")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.group.color")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.group.lineWidth")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.group.lineStroke")));
		}
		
		else if(nodeType.equals(NptConstants.CATEGORY))
		{
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.category.name")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.category.description")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.parent.category")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.category.type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.category.attribute-name")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.category.attribute-type")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.category.mandatory")));
		}

		else if(nodeType.equals(NptConstants.OPERATOR))
		{
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.operator.name")));
			attributes.add(new Attribute(getMessage("ucmdb.conf.import.operator.color")));
			
		}
		return attributes;
	}

	public static String getMessage(String translationName) {
		return UcmdbI18nManager.getText(translationName);
	}

}
