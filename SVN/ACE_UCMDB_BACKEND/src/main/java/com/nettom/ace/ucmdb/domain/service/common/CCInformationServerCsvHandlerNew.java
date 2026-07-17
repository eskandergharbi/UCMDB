package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.CircuitTransMode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.CCInformation;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.service.CCInformationService;

public class CCInformationServerCsvHandlerNew extends ServerCsvHandler {
	private static final Log log = LogFactory.getLog(MiscTrafficServerCsvHandler.class);

//	private Map<String, Map<String, TelecomNodeBean<?>>> nptObjectsMapByNodeType;
	private boolean overrideExisting = true;
	private Map<String, List<CCInformation>> ccInformationsMap = new HashMap<String, List<CCInformation>>();

	private CCInformationService ccInformationService;

	public CCInformationServerCsvHandlerNew(Attribute[] attribute, String versionId,
			CCInformationService ccInformationService) {
		super(attribute, versionId);
		this.ccInformationService = ccInformationService;
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {

		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				String objectId = valueTab[0];
				String nodeType = valueTab[1];
				String cc1 = valueTab[2];
				String cc2 = valueTab[3];
				String tribDetails1 = valueTab[4];
				String tribDetails2 = valueTab[5];
				String transmissionMode = valueTab[6];
				String desciption = valueTab[7];
				String bpcc1 = valueTab[8];
				String bpcc2 = valueTab[9];

				if (nodeType == null || PossibleNodeType.valueOfType(nodeType.trim()) == null) {
					addError("ucmdb.exception.ccInfo.nodeType.shouldBeField", Category.ERROR_CATEGORY, _lineNumber,
							nodeType, String.valueOf(_lineNumber));
					return;
				}

				Map<String, InvNode> map = versionService.getNptObjectsMapByNodeType(versionId).get(nodeType);
				if (map == null) {
					addError("ucmdb.exception.ccInfo.nodeObjectId.shouldBeField", Category.ERROR_CATEGORY, _lineNumber,
							objectId, String.valueOf(_lineNumber));
					return;
				}

				InvNode node = map.get(objectId);
				if (node == null) {
					addError("ucmdb.exception.ccInfo.nodeObjectId.notFound", Category.ERROR_CATEGORY, _lineNumber,
							objectId, String.valueOf(_lineNumber));
					return;
				}

				if (transmissionMode != null && !transmissionMode.trim().isEmpty()
						&& CircuitTransMode.valueOfCircuitTransMode(transmissionMode) == null) {
					addError("ucmdb.exception.ccInfo.transmissionMode.shouldBeValid", _lineNumber);
					return;
				}

				if ((cc1 == null || cc1.isEmpty()) || (cc2 == null || cc2.isEmpty())) {
					addError("ucmdb.exception.ccInfo.cc1Cc2.shouldBeField", _lineNumber);
					return;
				}

				if ((tribDetails1 == null || tribDetails1.isEmpty())
						&& (tribDetails2 == null || tribDetails2.isEmpty())) {
					addError("ucmdb.exception.ccInfo.trib1Trib2.shouldBeField", _lineNumber);
					return;
				}

				CCInformation cc = new CCInformation();
				cc.setDesciption(desciption);
				cc.setNodeId(node.getId());
				cc.setTransmissionMode(CircuitTransMode.valueOfCircuitTransMode(transmissionMode));
				cc.setTribDetails1(tribDetails1);
				cc.setTribDetails2(tribDetails2);
				cc.setCc1(cc1);
				cc.setCc2(cc2);
				cc.setBpcc1(bpcc1);
				cc.setBpcc2(bpcc2);
				cc.setVersionId(versionId);

				String nodeId = node.getId();
				if (ccInformationsMap.get(nodeId) == null)
					ccInformationsMap.put(nodeId, new ArrayList<CCInformation>());

				ccInformationsMap.get(nodeId).add(cc);
			} catch (Exception e) {
				log.error(e);
			}
		}
	}

	@Override
	public void endDocument() {

		if (ccInformationsMap.size() != 0) {
			try {
				List<CCInformation> allCcInformation = new ArrayList<CCInformation>();
				for (String nodeId : ccInformationsMap.keySet()) {
					List<CCInformation> ccInformations = ccInformationsMap.get(nodeId);
					TelecomNodeBean<?> node = versionService.getTelecomNode(versionId, nodeId);

					Map<String, CCInformation> ccinfosMap = new HashMap<String, CCInformation>();

					if (!overrideExisting)
						for (CCInformation nodeCCInfo : ccInformationService.findByNodeIdAndVersionId(nodeId,
								versionId))
							ccinfosMap.put(generateKey(nodeCCInfo), nodeCCInfo);

					for (CCInformation newCC : ccInformations) {
						newCC.setNodeId(node.getObjectId());
						ccinfosMap.put(generateKey(newCC), newCC);
					}

					allCcInformation.addAll(ccinfosMap.values());
				}

//				CcInformationSaver saver = new CcInformationSaver(networkService, addService, versionId, addPersister,
//						deletePersister);
				save(allCcInformation);
			} catch (Exception e) {
				throw new RuntimeException(e);
			}
		}
		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

	private String generateKey(CCInformation cc) {
		return cc.getCc1() + cc.getCc2() + cc.getTribDetails1() + cc.getTribDetails2();
	}

	public void save(List<CCInformation> ccInformations) {
		boolean save = true;
		Map<String, InvNode> nodesByExternalCode = versionService.getTelecomNodesByExternalCode(versionId);
		Map<String, InvNode> nodesByObjectId = versionService.getTelecomNodesByObjectId(versionId);
		Map<String, Map<String, CCInformation>> ccs = new HashMap<String, Map<String, CCInformation>>();
		ccInformations = sortCCInfoByDesc(ccInformations);
		for (CCInformation ccInfo : ccInformations) {
			save = true;
			CCInformation cc = new CCInformation();
			cc.setId(UUID.randomUUID().toString().replaceAll("-", "").toUpperCase());
			cc.setVersionId(versionId);
			cc.setDesciption(ccInfo.getDesciption());
			cc.setTransmissionMode(ccInfo.getTransmissionMode());
			cc.setTribDetails1((ccInfo.getTribDetails1() == null || ccInfo.getTribDetails1().isEmpty()) ? null
					: ccInfo.getTribDetails1());
			cc.setTribDetails2((ccInfo.getTribDetails2() == null || ccInfo.getTribDetails2().isEmpty()) ? null
					: ccInfo.getTribDetails2());
			cc.setCc1(ccInfo.getCc1());
			cc.setCc2(ccInfo.getCc2());
			cc.setBpcc1(ccInfo.getBpcc1());
			cc.setBpcc2(ccInfo.getBpcc2());

			InvNode nodeBean = nodesByExternalCode.get(ccInfo.getNodeId());
			if (nodeBean == null) {
				nodeBean = nodesByObjectId.get(ccInfo.getNodeId());
			}
			String nodeType = "";
			String nodeObjectId = "";
			if (nodeBean != null) {
				cc.setNodeId(nodeBean.getId());
				Map<String, CCInformation> nodeCcInfos = ccs.get(nodeBean.getId());
				if (nodeCcInfos == null) {
					nodeCcInfos = new HashMap<String, CCInformation>();
					ccs.put(nodeBean.getId(), nodeCcInfos);
				}
				nodeCcInfos.put(cc.getId(), cc);
				nodeType = nodeBean.getNodeType().toString();
				nodeObjectId = nodeBean.getObjectId();

			} else {
				addError("ucmdb.error.handler.undefinedNode", Category.MISSING_NODE, ccInfo.getNodeId());
				save = false;
			}

			if (save)
				ccInformationService.save(cc);
		}
		// Replace old CC Infos with new ones
		for (String nodeId : ccs.keySet()) {
			TelecomNodeBean<?> node = versionService.getTelecomNode(versionId, nodeId);
			if (node != null) {
				Map<String, CCInformation> newCcInfos = ccs.get(nodeId);

				if (ccInformationService.findByNodeIdAndVersionId(nodeId, versionId) != null)
					for (CCInformation oldCC : ccInformationService.findByNodeIdAndVersionId(nodeId, versionId))
						ccInformationService.delete(oldCC);
				ccInformationService.save(newCcInfos.values().iterator().next());
			}
		}
	}

	private List<CCInformation> sortCCInfoByDesc(List<CCInformation> ccInfos) {

		Collections.sort(ccInfos, new Comparator<CCInformation>() {

			public int compare(CCInformation o1, CCInformation o2) {

				String key1 = getCCInfoKey(o1);
				String key2 = getCCInfoKey(o2);

				return key1.compareTo(key2);
			}

			private String getCCInfoKey(CCInformation ccInfo) {
				return ccInfo.getNodeId() + ":" + ccInfo.getDesciption() + ":" + ccInfo.getCc1() + ":" + ccInfo.getCc2()
						+ ":" + ccInfo.getTribDetails1() + ":" + ccInfo.getTribDetails2();
			}
		});
		return ccInfos;
	}
}