package com.nettom.ace.ucmdb.domain.service.common;

import java.util.HashMap;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.network.Adm;
import com.nettom.ace.ucmdb.domain.model.network.CapacityPlanningInfo;
import com.nettom.ace.ucmdb.domain.model.network.Idu;
import com.nettom.ace.ucmdb.domain.model.network.Wdm;
import com.nettom.ace.ucmdb.domain.model.network.threeg.AtmSwitch;
import com.nettom.ace.ucmdb.domain.model.network.threeg.EthernetSwitch;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Router;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.service.AdmService;
import com.nettom.ace.ucmdb.domain.service.AtmSwitchServcie;
import com.nettom.ace.ucmdb.domain.service.EthernetSwitchService;
import com.nettom.ace.ucmdb.domain.service.IduService;
import com.nettom.ace.ucmdb.domain.service.RouterService;
import com.nettom.ace.ucmdb.domain.service.WdmService;

public class CapacityPlanningInfoServerCsvHandler extends ServerCsvHandler {

	private Map<String, Map<String, InvNode>> objectIdsMap = new HashMap<String, Map<String, InvNode>>();

	private IduService iduService;
	private AdmService admService;
	private RouterService routerService;
	private EthernetSwitchService ethernetSwitchService;
	private AtmSwitchServcie atmSwitchService;
	private WdmService wdmService;

	public CapacityPlanningInfoServerCsvHandler(Attribute[] attributes, String versionId, IduService iduService,
			AdmService admService, RouterService routerService, EthernetSwitchService ethernetSwitchService,
			WdmService wdmService) {
		super(attributes, versionId);
		objectIdsMap = versionService.getNptObjectsMapByNodeType(versionId);

		this.iduService = iduService;
		this.admService = admService;
		this.routerService = routerService;
		this.ethernetSwitchService = ethernetSwitchService;
		this.wdmService = wdmService;
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {

		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				String nodeType = valueTab[0];
				String nodeName = valueTab[1];
				String maxVc12CCStr = valueTab[2];
				String maxVc3CCStr = valueTab[3];
				String maxVc4CCStr = valueTab[4];
				String maxMbpsSwitchingStr = valueTab[5];

				if (nodeType == null || nodeType.isEmpty()) {
//					buffer.append("Node type is not found for line: " + _lineNumber + "\n");
					addError("ucmdb.exception.node.type.should.be.filled"/* , NeTypes.GlobalValidationError */,
							Category.MISSING_DATA, _lineNumber, nodeName);
					return;
				} else {
					if (PossibleNodeType.valueOfType(nodeType) == null) {
//						buffer.append("Node type is incorrect for : " + nodeType + "\n");
						addError("ucmdb.exception.node.type.is.not.found"/* , NeTypes.GlobalValidationError */,
								Category.MISSING_DATA, _lineNumber, nodeName);
						return;
					}
				}

				if (nodeName == null || nodeName.isEmpty()) {
//					buffer.append("Node name should be field for line: " + _lineNumber + "\n");
					addError("ucmdb.exception.node.name.should.be.filled",
							/* NeTypes.GlobalValidationError, */ Category.MISSING_DATA, _lineNumber, nodeName);
					return;
				}

				InvNode telecomNode = findNptObject(nodeType, nodeName);
				if (telecomNode == null) {
//					buffer.append("Node not found for : " + nodeName + "\n");
					addError("ucmdb.exception.node.not.found"
					/* ,NeTypes.GlobalValidationError */, Category.MISSING_DATA, _lineNumber, nodeName);
					return;
				}

				Long maxVc12CC = 0l, maxVc3CC = 0l, maxVc4CC = 0l;
				Float maxMbpsSwitching = 0f;
				if (maxVc12CCStr != null && !maxVc12CCStr.trim().isEmpty()) {
					try {
						maxVc12CC = Long.valueOf(maxVc12CCStr);
					} catch (NumberFormatException e) {
//						buffer.append("MaxVc12 Cross Connection should be integer for node " + nodeName + "\n");
						addError("ucmdb.exception.maxvc12.cross.connection.should.be.integer"
						/* ,NeTypes.GlobalValidationError */, Category.SHOULD_BE_NUMERIC, _lineNumber, nodeName);

					}
				}
				if (maxVc3CCStr != null && !maxVc3CCStr.trim().isEmpty()) {
					try {
						maxVc3CC = Long.valueOf(maxVc3CCStr);
					} catch (NumberFormatException e) {
//						buffer.append("MaxVc3 Cross Connection should be integer for node " + nodeName + "\n");
						addError("ucmdb.exception.maxvc3.cross.connection.should.be.integer"
						/* ,NeTypes.GlobalValidationError */, Category.SHOULD_BE_NUMERIC, _lineNumber, nodeName);

					}
				}
				if (maxVc4CCStr != null && !maxVc4CCStr.trim().isEmpty()) {
					try {
						maxVc4CC = Long.valueOf(maxVc4CCStr);
					} catch (NumberFormatException e) {
//						buffer.append("MaxVc4 Cross Connection should be integer for node " + nodeName + "\n");
						addError("ucmdb.exception.maxvc4.cross.connection.should.be.integer"
						/* ,NeTypes.GlobalValidationError */, Category.SHOULD_BE_NUMERIC, _lineNumber, nodeName);

					}
				}
				if (maxMbpsSwitchingStr != null && !maxMbpsSwitchingStr.trim().isEmpty()) {
					try {
						maxMbpsSwitching = Float.valueOf(maxMbpsSwitchingStr);
					} catch (NumberFormatException e) {
//						buffer.append("MaxVc4 Cross Connection should be number for node " + nodeName + "\n");
						addError("ucmdb.exception.maxvc4.cross.connection.should.be.number"
						/* ,NeTypes.GlobalValidationError */, Category.SHOULD_BE_NUMERIC, nodeName);

					}
				}

				CapacityPlanningInfo capacityPlanningInfo = new CapacityPlanningInfo(maxVc12CC, maxVc3CC, maxVc4CC,
						maxMbpsSwitching);
				saveCapacityPlanningInfo(telecomNode, capacityPlanningInfo);
			} catch (Exception e) {
				getLogger().error("Error in line " + _lineNumber, e);
			}
		}
	}

	@Override
	public void endDocument() {
		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

	private InvNode findNptObject(String nodeType, String objectId) {
		Map<String, InvNode> oMap = objectIdsMap.get(nodeType);

		if (oMap != null) {
			InvNode oNode = oMap.get(objectId);
			return oNode;
		}

		return null;
	}

	private void saveCapacityPlanningInfo(InvNode node, CapacityPlanningInfo capacityPlanningInfo)
			throws UcmdbException {
		if (node.getNodeType().equals(PossibleNodeType.IDU)) {
			Idu idu = iduService.findByNameAndVersionId(node.getName(), versionId);

			if (idu != null) {
				idu.fillCapacityPlanningInfo(capacityPlanningInfo);
				iduService.save(idu);
			}
		} else if (node.getNodeType().equals(PossibleNodeType.ADM)) {
			Adm adm = admService.findByNameAndVersionId(node.getName(), versionId);

			if (adm != null) {
				adm.fillCapacityPlanningInfo(capacityPlanningInfo);
				admService.save(adm);
			}
		} else if (node.getNodeType().equals(PossibleNodeType.Router)) {
			Router router = routerService.findByNameAndVersionId(node.getName(), versionId);

			if (router != null) {
				router.fillCapacityPlanningInfo(capacityPlanningInfo);
				routerService.save(router);
			}
		} else if (node.getNodeType().equals(PossibleNodeType.EthernetSwitch)) {
			EthernetSwitch ethernetSwitch = ethernetSwitchService.findByNameAndVersionId(node.getName(), versionId);

			if (ethernetSwitch != null) {
				ethernetSwitch.fillCapacityPlanningInfo(capacityPlanningInfo);
				ethernetSwitchService.save(ethernetSwitch);
			}
		} else if (node.getNodeType().equals(PossibleNodeType.ATMSwitch)) {
			AtmSwitch atmSwitch = atmSwitchService.findByNameAndVersionId(node.getName(), versionId);

			if (atmSwitch != null) {
				atmSwitch.fillCapacityPlanningInfo(capacityPlanningInfo);
				atmSwitchService.save(atmSwitch);
			}
		} else if (node.getNodeType().equals(PossibleNodeType.WDM)) {
			Wdm wdm = wdmService.findByNameAndVersionId(node.getName(), versionId);

			if (wdm != null) {
				wdm.fillCapacityPlanningInfo(capacityPlanningInfo);
				wdmService.save(wdm);
			}
		}

//		UcmdbServiceProvider.getInstance().getInvCapacityPlanningInfoService()
//				.saveInvCapacityPlanningInfo(capacityPlanningInfo.toInvCapacityPlanningInfo());
	}
}