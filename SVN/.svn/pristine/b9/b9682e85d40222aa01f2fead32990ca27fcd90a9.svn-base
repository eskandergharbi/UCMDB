package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.RoutingProtocolType;
import com.nettom.ace.ucmdb.domain.model.catalog.RouterType;
import com.nettom.ace.ucmdb.domain.model.network.Wdm;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Router;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IPRoutingTableRecord;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.RoutingTableRecord;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAdm;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAtmSwitch;
import com.nettom.ace.ucmdb.domain.model.view.network.InvEthernetSwitch;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIdu;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.service.RouterService;
import com.nettom.ace.ucmdb.domain.service.RoutingTableRecordService;
import com.nettom.ace.ucmdb.domain.service.WdmService;
import com.nettom.ace.ucmdb.domain.service.catalog.RouterTypeService;
import com.nettom.ace.ucmdb.domain.service.view.InvAdmService;
import com.nettom.ace.ucmdb.domain.service.view.InvAtmSwitchService;
import com.nettom.ace.ucmdb.domain.service.view.InvEthernetSwitchService;
import com.nettom.ace.ucmdb.domain.service.view.InvIduService;
import com.nettom.ace.ucmdb.utils.IPAddressValidation;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class IpRoutingTableServerCsvHandler extends ServerCsvHandler {

	private static final Log log = LogFactory.getLog(IpRoutingTableServerCsvHandler.class);

	private RoutingTableRecordService routingTableRecordService;
	private WdmService wdmService;
	private RouterService routerService;
	private RouterTypeService routerTypeService;
	private InvEthernetSwitchService invEthernetSwitchService;
	private InvAdmService invAdmService;
	private InvIduService invIduService;
	private InvAtmSwitchService invAtmSwitchService;

	public IpRoutingTableServerCsvHandler(Attribute[] attributes, String versionId, RouterTypeService routerTypeService,
			WdmService wdmService/*, RouterService routerService*/, RoutingTableRecordService routingTableRecordService,
			InvAdmService invAdmService, InvEthernetSwitchService invEthernetSwitchService, InvIduService invIduService,
			InvAtmSwitchService invAtmSwitchService) {
		super(attributes, versionId);
		this.routerTypeService = routerTypeService;
		this.wdmService = wdmService;
//		this.routerService = routerService;
		this.routingTableRecordService = routingTableRecordService;
		this.invAdmService = invAdmService;
		this.invEthernetSwitchService = invEthernetSwitchService;
		this.invIduService = invIduService;
		this.invAtmSwitchService = invAtmSwitchService;
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {
		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				boolean result = true;
				StringBuffer message = new StringBuffer();

				String objectId = valueTab[0];
				String nodeType = valueTab[1];
				String routingProtocol = valueTab[2];
				String networkIp = valueTab[3];
				String mask = valueTab[4];
				String nextHopIp = valueTab[5];
				String adminCost = valueTab[6];
				String metric = valueTab[7];
				String localInterface = valueTab[8];
				String age = valueTab[9];
				String description = valueTab[10];
				String status = valueTab[11];

				try {
					testIpRoutingTableRecord(objectId, nodeType, routingProtocol, networkIp, mask, nextHopIp, adminCost,
							metric);
				} catch (UcmdbException e) {
					result = false;
					message.append(e.getMessage());
				}

				if (result == true) {
//					buffer.append(message.toString());
//				else {
					List<String> row = new ArrayList<String>();
					row.add(0, objectId);
					row.add(1, nodeType);
					row.add(2, routingProtocol);
					row.add(3, networkIp == null ? "" : networkIp);
					row.add(4, mask == null ? "" : mask);
					row.add(5, nextHopIp);
					row.add(6, adminCost);
					row.add(7, metric);
					row.add(8, localInterface);
					row.add(9, age);
					row.add(10, description);
					row.add(11, status);
					lineList.add(row);
				}
			} catch (Exception e) {
				e.printStackTrace();
				log.error(e);
			}
		}

	}

	@Override
	public void endDocument() {
		Map<String, Integer> ordersMap = new HashMap<String, Integer>();
		if (lineList.size() != 0) {
			try {
				for (int i = 0; i < lineList.size(); i++) {
					List<String> list = lineList.get(i);
					if (list != null) {
						try {
							String objectId = list.get(0);
							String nodeType = list.get(1);
							InvNode node = versionService.findByObjectIdAndNodeTypeAndVersionId(objectId,
									PossibleNodeType.valueOfType(nodeType), versionId);

							if (node == null)
								throw new UcmdbException(
										UcmdbI18nManager.getTextParam("exception.nodeNotFound", objectId) + "\n");

							if (node.getNodeType().equals(PossibleNodeType.Router)) {

								Router router = routerService.findByVersionIdAndElementId(versionId, node.getId());
								RouterType routerType = null;

								if (router != null) {
									if (router.getType() != null)
										routerType = routerTypeService.findById(router.getType());

									if (!UcmdbServiceProvider.getInstance().getRouterService()
											.getIpRoutingTableSupport(router.getType()))
										throw new UcmdbException(UcmdbI18nManager.getTextParam(
												"exception.ipRoutingTable.router.type.capability",
												routerType.getName()));

								}

							} else if (node.getNodeType().equals(PossibleNodeType.EthernetSwitch)) {
								InvEthernetSwitch invEthernetSwitch = invEthernetSwitchService
										.findByVersionIdAndElementId(versionId, node.getId());

								if (invEthernetSwitch != null)
									if (!invEthernetSwitchService.isRoutingTableEnabled(invEthernetSwitch))
										throw new UcmdbException(UcmdbI18nManager.getTextParam(
												"exception.ipRoutingTable.ethernetswitch.capability",
												invEthernetSwitch.getName()));

							} else if (node.getNodeType().equals(PossibleNodeType.ADM)) {
								InvAdm invAdm = invAdmService.findByVersionIdAndElementId(versionId, node.getId());

								if (invAdm != null)
									if (!invAdmService.isRoutingTableEnabled(invAdm))
										throw new UcmdbException(UcmdbI18nManager.getTextParam(
												"exception.ipRoutingTable.adm.capability", invAdm.getName()));

							} else if (node.getNodeType().equals(PossibleNodeType.ATMSwitch)) {
								InvAtmSwitch invAtmSwitch = invAtmSwitchService.findByVersionIdAndElementId(versionId,
										node.getId());

								if (invAtmSwitch != null)
									if (!invAtmSwitchService.isRoutingTableEnabled(invAtmSwitch))
										throw new UcmdbException(UcmdbI18nManager.getTextParam(
												"exception.ipRoutingTable.atm.capability", invAtmSwitch.getName()));

							} else if (node.getNodeType().equals(PossibleNodeType.WDM)) {
								Wdm wdm = wdmService.findByVersionIdAndElementId(versionId, node.getId());
								if (wdm != null)
									if (!wdm.getRoutingTableAbility())
										throw new UcmdbException(UcmdbI18nManager.getTextParam(
												"exception.ipRoutingTable.wdm.capability", wdm.getName()));

							} else if (node.getNodeType().equals(PossibleNodeType.IDU)) {
								InvIdu invIdu = invIduService.findByVersionIdAndElementId(versionId, node.getId());

								if (invIdu != null)
									if (!invIduService.isRoutingTableEnabled(invIdu))
										throw new UcmdbException(UcmdbI18nManager.getTextParam(
												"exception.ipRoutingTable.idu.capability", invIdu.getName()));
							}

							String routingProtocol = list.get(2);
							RoutingProtocolType protocolType = null;

							if (routingProtocol != null && !routingProtocol.isEmpty())
								protocolType = RoutingProtocolType.valueOfRoutingProtocolType(routingProtocol);

							String status = list.get(11);
							DataStatus dataStatus = null;

							if (status != null && !status.isEmpty())
								dataStatus = DataStatus.valueOfDataStatus(status);

							if (dataStatus == null)
								dataStatus = DataStatus.PLANNED;

							String network = list.get(3);
							String mask = list.get(4);
							String nxtHop = list.get(5);

							if (protocolType == null) {
								if (node.getNodeType().equals(PossibleNodeType.Router)) {
									throw new UcmdbException(UcmdbI18nManager.getTextParam(
											"exception.mplsService.missing.routing.protocol", node.getName()));
								} else {
									if (network == null || mask == null || network.isEmpty() || mask.isEmpty()
											|| network.equals("0.0.0.0") || mask.equals("0.0.0.0")) {
										network = "0.0.0.0";
										mask = "0.0.0.0";
										protocolType = RoutingProtocolType.CANDIDATEDEFAULT;
									} else
										protocolType = RoutingProtocolType.STATICPROTOCOL;
								}
							}

							IPRoutingTableRecord ipRoutingTableRecord = null;

							for (RoutingTableRecord record : versionService
									.getValidRoutingTableRecordsByNodeId(versionId, node.getId())) {
								if (((((IPRoutingTableRecord) record).getDestinationIP() == null && network == null)
										|| ((IPRoutingTableRecord) record).getDestinationIP().equalsIgnoreCase(network))
										&& ((((IPRoutingTableRecord) record).getMask() == null && mask == null)
												|| ((IPRoutingTableRecord) record).getMask().equalsIgnoreCase(mask))
										&& ((((IPRoutingTableRecord) record).getNextHopIP() != null && nxtHop != null
												&& ((IPRoutingTableRecord) record).getNextHopIP()
														.equalsIgnoreCase(nxtHop))
												|| ((IPRoutingTableRecord) record).getNextHopIP() == null
														&& nxtHop == null)) {
									ipRoutingTableRecord = (IPRoutingTableRecord) record;
									break;
								}
							}

							if (ipRoutingTableRecord == null)
								ipRoutingTableRecord = new IPRoutingTableRecord();

							ipRoutingTableRecord.setNodeId(node.getId());
							ipRoutingTableRecord.setNodeType(node.getNodeType());
							ipRoutingTableRecord.setRoutingProtocolType(protocolType);
							ipRoutingTableRecord.setDestinationIP(network);
							ipRoutingTableRecord.setMask(mask);
							ipRoutingTableRecord.setNextHopIP(nxtHop);

							if (list.get(6) == null || list.get(6).isEmpty())
								ipRoutingTableRecord.setAdminCost(Double.parseDouble(list.get(6)));

							if (list.get(7) == null || list.get(7).isEmpty())
								ipRoutingTableRecord.setAdminCost(Double.parseDouble(list.get(7)));

							ipRoutingTableRecord.setSrcInterface(list.get(8));
							ipRoutingTableRecord.setAge(list.get(9));
							ipRoutingTableRecord.setDescription(list.get(10));
							ipRoutingTableRecord.setStatus(dataStatus);
							ipRoutingTableRecord.setVersionid(versionId);

							if (ordersMap.get(node.getId()) == null) {
								ipRoutingTableRecord.setRecordOrder(0);
								ordersMap.put(node.getId(), 0);
							} else {
								int order = ordersMap.get(node.getId());
								ipRoutingTableRecord.setRecordOrder(order++);
								ordersMap.put(node.getId(), order);
							}

							routingTableRecordService.saveRoutingTableRecord(ipRoutingTableRecord, false);
						} catch (UcmdbException e) {
//							buffer.append("\n" + e.getMessage());
							addError(e.getMessage(), NeTypes.IPDATA, e.getCat());
						}
					}
				}
			} catch (Exception e) {
				throw new RuntimeException(e);
			}
		}

		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

	public void testIpRoutingTableRecord(String objectId, String nodeType, String routingProtocol, String networkIp,
			String mask, String nextHopIp, String adminCost, String metric) throws UcmdbException {

		if (objectId == null || objectId.isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getText("exception.routing.table.missing.objectid"));

		if (nodeType == null || nodeType.isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getText("exception.routing.table.missing.node.type"));

		if (routingProtocol != null && !routingProtocol.isEmpty()) {
			RoutingProtocolType routingProtocolType = RoutingProtocolType.valueOfRoutingProtocolType(routingProtocol);
			if (routingProtocolType == null)
				throw new UcmdbException(UcmdbI18nManager
						.getTextParam("exception.routing.table.undefined.routing.protocol", routingProtocol));
		}

		IPAddressValidation ipAddressValidation = new IPAddressValidation();

		if (networkIp != null && !networkIp.isEmpty() && mask != null && !mask.isEmpty())
			try {
				ipAddressValidation.validateNetworkIpAndMask(networkIp, mask, true);
			} catch (Exception e) {
				throw new UcmdbException(e.getMessage());
			}

		if (nextHopIp != null && nextHopIp.isEmpty())
			try {
				ipAddressValidation.validateAddressFormat(nextHopIp);
			} catch (Exception e) {
				throw new UcmdbException(e.getMessage());
			}

		if (metric != null && !metric.trim().isEmpty())
			try {
				double d = Double.parseDouble(metric);
				if (d < 0)
					throw new NumberFormatException();
			} catch (NumberFormatException e) {
				throw new UcmdbException(UcmdbI18nManager.getText("exception.routing.table.metric.wrongFormat"));
			}

		if (adminCost != null && !adminCost.trim().isEmpty())
			try {
				double d = Double.parseDouble(adminCost);
				if (d < 0)
					throw new NumberFormatException();
			} catch (NumberFormatException e) {
				throw new UcmdbException(UcmdbI18nManager.getText("exception.routing.table.admin.cost.wrongFormat"));
			}
	}
}