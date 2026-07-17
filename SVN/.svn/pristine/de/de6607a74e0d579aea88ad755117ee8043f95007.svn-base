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
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.PortConnection;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.service.NodeInterfaceService;
import com.nettom.ace.ucmdb.domain.service.physicalconfiguration.PortConnectionService;

public class PortConnectionServerCsvHandler extends ServerCsvHandler {

	private PortConnectionService portConnectionService;
	private NodeInterfaceService nodeInterfaceService;

	private List<PortConnection> portConnections;

	public PortConnectionServerCsvHandler(Attribute[] attributes, String versionId,
			NodeInterfaceService nodeInterfaceService, PortConnectionService portConnectionService) {
		super(attributes, versionId);
		portConnections = new ArrayList<PortConnection>();
		this.portConnectionService = portConnectionService;
		this.nodeInterfaceService = nodeInterfaceService;
	}

	private static final Log log = LogFactory.getLog(PortConnectionServerCsvHandler.class);

	@Override
	public void startDocument() {
		super.startDocument();
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {
		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				String srcNeId = NptUtils.trimAll(valueTab[0]);
				String srcNeType = NptUtils.trimAll(valueTab[1]);
				String srcPortKey = NptUtils.trimAll(valueTab[2]);
				String farNeId = NptUtils.trimAll(valueTab[3]);
				String farNeType = NptUtils.trimAll(valueTab[4]);
				String farPortKey = NptUtils.trimAll(valueTab[5]);

				if (srcNeId.trim().isEmpty() && srcNeType.trim().isEmpty() && srcPortKey.trim().isEmpty()
						&& farNeId.trim().isEmpty() && farNeType.trim().isEmpty() && farPortKey.trim().isEmpty())
					return;

				boolean isOk = true;
				StringBuffer message = new StringBuffer();
				NodeInterfaceBean srcPort = null;
				NodeInterfaceBean farPort = null;
				try {

					testPortConnection(srcNeId, srcNeType, srcPortKey, farNeId, farNeType, farPortKey);
					InvNode srcNode = versionService.findByObjectIdAndNodeTypeAndVersionId(srcNeId,
							PossibleNodeType.valueOfType(srcNeType), versionId);

					if (srcNode == null) {
						isOk = false;
						addError("ucmdb.conf.portConnection.src.node.is.not.found", Category.TEMPLATE_NOT_FOUND, _lineNumber);
					}

					InvNode farNode = versionService.findByObjectIdAndNodeTypeAndVersionId(farNeId,
							PossibleNodeType.valueOfType(farNeType), versionId);
					if (farNode == null) {
						isOk = false;
						addError("ucmdb.conf.portConnection.far.node.is.not.found", Category.TEMPLATE_NOT_FOUND, _lineNumber);
					}

					srcPort = nodeInterfaceService.getNodeInterfaceByKey(srcNode, srcPortKey);

					if (srcPort == null)
						srcPort = nodeInterfaceService.getNodeInterfaceByName(versionId, srcNode, srcPortKey);
					if (srcPort == null) {
						isOk = false;
						addError("ucmdb.conf.portConnection.src.port.is.not.found", Category.TEMPLATE_NOT_FOUND, _lineNumber);
					}

					farPort = nodeInterfaceService.getNodeInterfaceByKey(farNode, farPortKey);

					if (farPort == null)
						farPort = nodeInterfaceService.getNodeInterfaceByName(versionId, farNode, farPortKey);

					if (farPort == null) {
						isOk = false;
						addError("ucmdb.conf.portConnection.far.port.is.not.found", Category.TEMPLATE_NOT_FOUND, _lineNumber);
					}

				} catch (UcmdbException e) {
					isOk = false;
					addError(e.getMessage() + " At row Number" + _lineNumber, e.getCat(), _lineNumber);
				}

				if (isOk)
					portConnections.add(new PortConnection(srcNeId, PossibleNodeType.valueOf(srcNeType),
							srcPort.getKey(), farNeId, PossibleNodeType.valueOf(farNeType), farPort.getKey()));

			} catch (Exception e) {
				log.error(e);
			}
		}
	}

	@Override
	public void endDocument() {
		Map<String, PortConnection> existingPortConnectionList = new HashMap<>();
		for (PortConnection portConnection : portConnectionService.findAll())
			existingPortConnectionList.put(portConnection.getPortConnectionKey(), portConnection);

		List<PortConnection> portConnectionsRes = new ArrayList<PortConnection>();

		if (portConnections.size() != 0) {
			try {

				for (PortConnection portConnection : portConnections) {
					if (existingPortConnectionList.containsKey(portConnection.getPortConnectionKey())) {
						PortConnection existingPortConnection = existingPortConnectionList
								.get(portConnection.getPortConnectionKey());
						portConnection.setId(existingPortConnection.getId());
					}

					portConnectionsRes.add(portConnection);
				}

				if (portConnectionsRes.size() > 0)
					portConnectionService.savePortConnections(portConnectionsRes, new ArrayList<>(), true);

			} catch (UcmdbException e) {
				addError(e.getMessage(), e.getCat());
			}
		}

		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

	public void testPortConnection(String srcNeId, String srcNeType, String srcPortKey, String farNeId,
			String farNeType, String farPortKey) throws UcmdbException {
		String message = "";
		message += "\n";
		boolean added = true;

		if (srcNeId == null || srcNeId.isEmpty()) {
			message += UcmdbI18nManager.getTextParam("general.exception.missing.mandatory",
					UcmdbI18nManager.getText("npt.conf.portConnection.src.ne.id")) + " ";
			added = false;
		}
		if (srcNeType == null) {
			message += UcmdbI18nManager.getTextParam("general.exception.missing.mandatory",
					UcmdbI18nManager.getText("npt.conf.portConnection.src.ne.type")) + " ";
			added = false;
		}
		if (srcPortKey == null || srcPortKey.isEmpty()) {
			message += UcmdbI18nManager.getTextParam("general.exception.missing.mandatory",
					UcmdbI18nManager.getText("npt.conf.portConnection.src.ne.port.key")) + " ";
			added = false;
		}

		if (farNeId == null || farNeId.isEmpty()) {
			message += UcmdbI18nManager.getTextParam("general.exception.missing.mandatory",
					UcmdbI18nManager.getText("npt.conf.portConnection.far.ne.id")) + " ";
			added = false;
		}
		if (farNeType == null) {
			message += UcmdbI18nManager.getTextParam("general.exception.missing.mandatory",
					UcmdbI18nManager.getText("npt.conf.portConnection.far.ne.type")) + " ";
			added = false;
		}
		if (farPortKey == null || farPortKey.isEmpty()) {
			message += UcmdbI18nManager.getTextParam("general.exception.missing.mandatory",
					UcmdbI18nManager.getText("npt.conf.portConnection.far.ne.port.key")) + " ";
			added = false;
		}
		if (PossibleNodeType.valueOfType(srcNeType) == null) {
			message += UcmdbI18nManager.getTextParam("general.exception.error.invalid",
					UcmdbI18nManager.getText("npt.conf.portConnection.src.ne.type")) + " ";
			added = false;
		}
		if (PossibleNodeType.valueOfType(farNeType) == null) {
			message += UcmdbI18nManager.getTextParam("general.exception.error.invalid",
					UcmdbI18nManager.getText("npt.conf.portConnection.far.ne.type")) + " ";
			added = false;
		}
	}
}