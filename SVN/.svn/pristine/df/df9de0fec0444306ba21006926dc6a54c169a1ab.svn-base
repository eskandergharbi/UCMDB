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
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.customer.data.element.ElementHsrp;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPData;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.HsrpRecord;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.HsrpRecord.HsrpType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.AbstractInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.service.HsrpRecordService;
import com.nettom.ace.ucmdb.domain.service.LogicalInterfaceService;
import com.nettom.ace.ucmdb.domain.service.NodeInterfaceService;
import com.nettom.ace.ucmdb.utils.IPAddressValidation;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class HSRPServerCsvHandler extends ServerCsvHandler {

	private static final Log log = LogFactory.getLog(HSRPServerCsvHandler.class);

	private HsrpRecordService hsrpRecordService;
	private LogicalInterfaceService logicalInterfaceService;
	private NodeInterfaceService nodeInterfaceService;

	protected Map<String, List<List<String>>> lineList;
	private Map<String, InvNode> telNodes = new HashMap<String, InvNode>();// group the hsrp data
																			// by telecom node

	private IPAddressValidation ipValidation;

	public HSRPServerCsvHandler(Attribute[] attributes, String versionId, HsrpRecordService hsrpRecordService,
			NodeInterfaceService nodeInterfaceService, LogicalInterfaceService logicalInterfaceService) {
		super(attributes, versionId);

		this.hsrpRecordService = hsrpRecordService;
		this.nodeInterfaceService = nodeInterfaceService;
		this.logicalInterfaceService = logicalInterfaceService;

		lineList = new HashMap<String, List<List<String>>>();
		ipValidation = new IPAddressValidation();
	}

	@Override
	public void line(Object object, int lineNumber) {
		String[] cols = new String[0];

		if (object instanceof ElementHsrp)
			cols = buildValues((ElementHsrp) object);

		line(cols, lineNumber);
	}

	protected String[] buildValues(ElementHsrp element) {
		String[] cols = new String[14];

		cols[0] = strValue(element.getObjectId());
		cols[1] = strValue(element.getNodeType());
		cols[2] = strValue(element.getNodeInterfaceName());
		cols[3] = strValue(element.getSubInterfaceIndex());
		cols[4] = strValue(element.getIpAddress());
		cols[5] = strValue(element.getSubnetMask());
		cols[6] = strValue(element.getGateway());
		cols[7] = strValue(element.getHsrpGroup());
		cols[8] = strValue(element.getHsrppriority());
		cols[9] = strValue(element.getVlanId());
		cols[10] = strValue(element.getHsrpType());
		cols[11] = strValue(element.getTrack());
		cols[12] = strValue(element.getReduction());
		cols[13] = strValue(element.getAuthentication());

		if (attribute == null || attribute.length == 0) {
			attribute = new Attribute[14];
			for (int i = 0; i < attribute.length; i++) {
				attribute[i] = new Attribute("");
				attribute[i].setCol(i);
			}
		}

		return cols;
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {
		super.line(_cols, _lineNumber);
		if (valueTab != null) {
			try {
				boolean result = true;
				boolean isOk = true;
				StringBuffer message = new StringBuffer();

				String objectId = valueTab[0].trim();
				String nodeType = valueTab[1].trim();
				String nodeInterfaceName = valueTab[2].trim();
				String subInterfaceIndex = valueTab[3].trim();
				String ipAddress = valueTab[4].trim();
				String subnetMask = valueTab[5].trim();
				String gateway = valueTab[6].trim();
				String hsrpGroup = valueTab[7].trim();
				String hsrppriority = valueTab[8].trim();
				String vlanId = valueTab[9].trim();
				String hsrpType = valueTab[10].trim();
				String track = valueTab[11].trim();
				String reduction = valueTab[12].trim();
				String authentication = valueTab[13].trim();
				if (objectId.trim().isEmpty() && nodeType.trim().isEmpty() && nodeInterfaceName.trim().isEmpty()
						&& subInterfaceIndex.trim().isEmpty() && ipAddress.trim().isEmpty()
						&& subnetMask.trim().isEmpty() && gateway.trim().isEmpty() && hsrpGroup.trim().isEmpty()
						&& hsrppriority.trim().isEmpty() && vlanId.trim().isEmpty() && hsrpType.trim().isEmpty())
					return;

				try {
					testHSRP(objectId, nodeType, nodeInterfaceName, subInterfaceIndex, ipAddress, subnetMask, gateway,
							hsrpGroup, hsrppriority, vlanId, hsrpType, reduction);
				} catch (UcmdbException e) {
					isOk = false;
					message.append(e.getMessage());
				}

				InvNode telecomNode = null;
				if (objectId != null) {
					telecomNode = versionService.findByObjectIdAndNodeTypeAndVersionId(objectId,
							PossibleNodeType.valueOfType(nodeType), versionId);
					if (telecomNode == null) {
						message.append(UcmdbI18nManager.getTextParam("exception.nodeNotFound", objectId));
						isOk = false;
					}

					else if (!(PossibleNodeType.valueOfType(nodeType).equals(PossibleNodeType.Router))) {
						message.append(UcmdbI18nManager.getText("exception.ipInterfacehsrp.hsrpOnlyForRouter"));
						isOk = false;
					}
				}

				result = isOk && test(ipAddress, subnetMask, message);

				if (result == true) {
//					buffer.append(message.toString());
//				else {
					telNodes.put(telecomNode.getId(), telecomNode);
					List<List<String>> lists = lineList.get(telecomNode.getId());

					if (lists == null) {
						lists = new ArrayList<List<String>>();
						lineList.put(telecomNode.getId(), lists);
					}

					List<String> ipDataVal = new ArrayList<String>();
					ipDataVal.add(0, nodeInterfaceName);
					ipDataVal.add(1, subInterfaceIndex);
					ipDataVal.add(2, ipAddress);
					ipDataVal.add(3, subnetMask);
					ipDataVal.add(4, gateway);
					ipDataVal.add(5, hsrpGroup);
					ipDataVal.add(6, hsrppriority);
					ipDataVal.add(7, vlanId);
					ipDataVal.add(8, hsrpType);
					ipDataVal.add(9, track);
					ipDataVal.add(10, reduction);
					ipDataVal.add(11, authentication);
					lists.add(ipDataVal);
				}
			} catch (Exception e) {
				log.error(e);
			}
		}

	}

	@Override
	public void endDocument() {
		if (lineList.size() != 0) {
			try {
				for (String telnodeId : lineList.keySet()) {
					InvNode node = telNodes.get(telnodeId);

					List<List<String>> lists = lineList.get(telnodeId);
					for (List<String> list : lists) {
						String nodeInterfaceName = list.get(0);
						String subInterfaceIndex = list.get(1);
						String ipAddress = list.get(2);
						String subnetMask = list.get(3);
						String gateway = list.get(4);
						String group = list.get(5);
						String priority = list.get(6);
						String vlan = list.get(7);
						String hsrpType = list.get(8);
						String track = list.get(9);
						String reduction = list.get(10);
						String authentication = list.get(11);

						Integer hsrpGroup = group.isEmpty() ? null : Integer.parseInt(group);
						Integer hsrpPriority = priority.isEmpty() ? null : Integer.parseInt(priority);
						Integer hsrpReduction = reduction.isEmpty() ? null : Integer.parseInt(reduction);
						Long vlanId = vlan.isEmpty() ? null : Long.parseLong(vlan);
						String interfaceId = null, subInterfaceId = null;
						AbstractInterface abstractInterface = null;// can be LoopBackInterface or NodeIntreface
						SubInterface subInterface = null;

						try {
							Integer index = null;
							if (subInterfaceIndex != null && !subInterfaceIndex.trim().isEmpty())
								index = Integer.valueOf(subInterfaceIndex);

							// search for LoopBack interface
							LogicalInterface loopbackInterface = versionService
									.getLogicalInterfaceByNodeAndName(versionId, node.getId(), nodeInterfaceName);
							if (loopbackInterface != null) {
								interfaceId = loopbackInterface.getId();
								abstractInterface = loopbackInterface;
							} else {
								NodeInterfaceBean nodeI = nodeInterfaceService.getNodeInterface(node,
										nodeInterfaceName);

								if (nodeI == null) {
									UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam(
											"exception.interface.notFoundforNode", nodeInterfaceName, node.getName()));
									e.setCat(Category.NOT_FOUND_FOR);
									throw e;
								}

								interfaceId = nodeI.getId();
								abstractInterface = nodeI.getNodeInterface();

								if (index != null) {
									SubInterface subI = logicalInterfaceService.getSubInterfaceByIndex(versionId, node,
											nodeInterfaceName, index);
									if (subI == null) {
										UcmdbException e = new UcmdbException(
												UcmdbI18nManager.getTextParam("exception.subInterfaceNotFound", index,
														nodeInterfaceName, node.getName()));
										e.setCat(Category.MISSING_INTERFACE);
										throw e;
									}
									subInterfaceId = subI.getId();
									subInterface = subI;
								}
							}

							validateIp(ipAddress, subnetMask, gateway);

							IPData hsrpIp = null;

							hsrpIp = UcmdbServiceProvider.getInstance().getIpDataService()
									.findByVersionIdAndIpAddress(versionId, ipAddress);

							if (hsrpIp == null)
								hsrpIp = new IPData();
							
							hsrpIp.setIpAddress(ipAddress);
							hsrpIp.setMask(subnetMask);
							hsrpIp.setGateway(gateway);

							HsrpRecord hsrpRecord = null;

							if (hsrpRecordService.findByVersionIdAndNepInterfaceId(versionId, interfaceId).size() > 0)
								hsrpRecord = hsrpRecordService.findByVersionIdAndNepInterfaceId(versionId, interfaceId)
										.get(0);
							else
								hsrpRecord = new HsrpRecord();

							hsrpRecord.setNepInterfaceId(interfaceId);
							hsrpRecord.setParentInterfaceId(subInterfaceId);
							hsrpRecord.setVlanId(vlanId);
							hsrpRecord.setHsrpGroup(hsrpGroup);
							hsrpRecord.setHsrpPriority(hsrpPriority);
							hsrpRecord.setHsrpType(HsrpType.valueOf(hsrpType));
							hsrpRecord.setTrack(track);
							hsrpRecord.setReduction(hsrpReduction);
							hsrpRecord.setAuthentication(authentication);

							hsrpRecordService.saveHsrpRecord(node, hsrpRecord, hsrpIp, versionId, false);
						} catch (UcmdbException e) {
//							buffer.append("\n" + e.getMessage());
							addError(e.getMessage(), NeTypes.IPDATA, e.getCat());
							if (Category.IP_ALREADY_USED.equals(e.getCat()) && telNodes != null
									&& telNodes.containsKey(telnodeId) && telNodes.get(telnodeId) != null
									&& telNodes.get(telnodeId).getName() != null)
								addError(e.getMessage(), Category.IP_ALREADY_USED, ipAddress,
										telNodes.get(telnodeId) != null ? telNodes.get(telnodeId).getName() : null);
						}
					}
				}
			} catch (Exception e) {
				throw new RuntimeException(e);
			}
		}

		if (!getErrorList().isEmpty() && getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

	private void validateIp(String ipAddress, String subnetMask, String gateway) throws UcmdbException {
		try {
			ipValidation.validateIpData(ipAddress, subnetMask, gateway, false);
		} catch (Exception e) {
			throw new UcmdbException(e.getMessage());
		}
	}

	public void testHSRP(String objectId, String nodeType, String nodeInterfaceName, String subInterfaceIndex,
			String ipAddress, String subnetMask, String gateway, String hsrpGroup, String hsrppriority, String vlanId,
			String hsrpType, String reduction) throws UcmdbException {

		String message = UcmdbI18nManager.getTextParam("exception.ipData.missing.data", ipAddress);
		boolean added = true;

		if (objectId == null || objectId.isEmpty()) {
			message += "\n" + UcmdbI18nManager.getText("exception.objectId.notNull");
			added = false;
		} else if (objectId.length() > 100) {
			message = "\n" + UcmdbI18nManager.getText("exception.objectId.less.characters");
			added = false;
		}

		if (nodeType == null || nodeType.isEmpty()) {
			message += "\n" + UcmdbI18nManager.getText("exception.nodeType.notNull");
			added = false;
		} else if (nodeType.length() > 100) {
			message = "\n" + UcmdbI18nManager.getText("exception.nodeType.less.characters");

			added = false;
		}

		if (nodeInterfaceName == null || nodeInterfaceName.isEmpty()) {
			message += "\n" + UcmdbI18nManager.getText("exception.nodeInterface.name.notNull");
			added = false;
		} else if (nodeInterfaceName.length() > 100) {
			message = "\n" + UcmdbI18nManager.getText("exception.nodeInterface.name.less.characters");
			added = false;
		}

		if (subInterfaceIndex != null && !subInterfaceIndex.trim().isEmpty()) {
			try {
				Integer.parseInt(subInterfaceIndex);
			} catch (NumberFormatException e) {
				message += "\n" + UcmdbI18nManager.getText("exception.subInterfaceIndex.wrongFormat");
				added = false;
			}
		}

		if (hsrpGroup != null && !hsrpGroup.trim().isEmpty()) {
			try {
				Integer.parseInt(hsrpGroup);
			} catch (NumberFormatException e) {
				message += "\n" + UcmdbI18nManager.getText("exception.hsrp.group.wrongFormat");
				added = false;
			}
		}

		if (hsrppriority != null && !hsrppriority.trim().isEmpty()) {
			try {
				Integer.parseInt(hsrppriority);
			} catch (NumberFormatException e) {
				message += "\n" + UcmdbI18nManager.getText("exception.hsrp.priority.wrongFormat");
				added = false;
			}
		}

		if (vlanId != null && !vlanId.trim().isEmpty()) {
			try {
				Long.parseLong(vlanId);
			} catch (NumberFormatException e) {
				message += "\n" + UcmdbI18nManager.getText("exception.hsrp.vlanId.wrongFormat");
				added = false;
			}
		}

		HsrpType type = HsrpType.valueOf(hsrpType);
		if (type == null) {
			message += "\n" + UcmdbI18nManager.getText("exception.hsrp.hsrpType.invalid");
			added = false;
		}

		if (reduction != null && !reduction.trim().isEmpty()) {
			try {
				Integer.parseInt(reduction);
			} catch (NumberFormatException e) {
				message += "\n" + UcmdbI18nManager.getText("exception.hsrp.reduction.wrongFormat");
				added = false;
			}
		}

		if (!added) {
			UcmdbException e = new UcmdbException(message);
			throw e;
		}
	}
}