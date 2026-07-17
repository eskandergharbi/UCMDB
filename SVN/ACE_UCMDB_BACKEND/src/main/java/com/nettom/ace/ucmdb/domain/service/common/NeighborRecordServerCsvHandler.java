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
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPData;
import com.nettom.ace.ucmdb.domain.model.neighboring.NeighborRecord.NeighboringStatus;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Router;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNeighbordRecord;
import com.nettom.ace.ucmdb.domain.service.IPDataService;
import com.nettom.ace.ucmdb.domain.service.NodeInterfaceService;
import com.nettom.ace.ucmdb.domain.service.VersionService;
import com.nettom.ace.ucmdb.domain.service.view.InvNeighbordRecordService;

public class NeighborRecordServerCsvHandler extends ServerCsvHandler {

	private Log log = LogFactory.getLog(NeighborRecordServerCsvHandler.class);

	private Map<String, Router> externalCodeAndRoutersMap;
	private Map<String, Router> objectIdAndRoutersMap;
	private Map<String, Router> routersByNameMap;

	private InvNeighbordRecordService invNeighborRecordService;
	private IPDataService ipDataService;
	private NodeInterfaceService nodeInterfaceService;
	private boolean autoReplaceValidRecords;

	public NeighborRecordServerCsvHandler(Attribute[] attributes, String versionId, IPDataService ipDataService,
			NodeInterfaceService nodeInterfaceService, InvNeighbordRecordService invNeighborRecordService,
			boolean autoReplaceValidRecords) {
		super(attributes, versionId);

		this.ipDataService = ipDataService;
		this.nodeInterfaceService = nodeInterfaceService;
		this.invNeighborRecordService = invNeighborRecordService;
		fillRoutersMaps(versionService);
		this.autoReplaceValidRecords = autoReplaceValidRecords;
	}

	private void fillRoutersMaps(VersionService versionService) {
		this.externalCodeAndRoutersMap = new HashMap<String, Router>();
		this.objectIdAndRoutersMap = new HashMap<String, Router>();
		this.routersByNameMap = new HashMap<String, Router>();

		for (Router routerBean : versionService.getRouters(versionId)) {
			if (routerBean.getExternalCode() != null && !routerBean.getExternalCode().trim().isEmpty())
				externalCodeAndRoutersMap.put(routerBean.getExternalCode(), routerBean);

			if (routerBean.getObjectId() != null && !routerBean.getObjectId().trim().isEmpty())
				objectIdAndRoutersMap.put(routerBean.getObjectId(), routerBean);

			if (routerBean.getNptName() != null)
				routersByNameMap.put(routerBean.getNptName(), routerBean);
		}
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {
		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				String localNode = valueTab[0];
				String localPortIp = valueTab[1];
				String farNode = valueTab[2];
				String farPortIp = valueTab[3];
				String description = valueTab[4];
				String holdTime = valueTab[5];
				String status = valueTab[6];
				String localPort = valueTab[7];
				String farPort = valueTab[8];

				StringBuffer message = new StringBuffer();
				boolean isOk = true;

				if (localNode == null || localNode.isEmpty() || farNode == null || farNode.isEmpty()) {
					isOk = false;
					message.append(
							UcmdbI18nManager.getText("ucmdb.exception.neighboring.local.far.node.should.be.filled"));
					addError("ucmdb.exception.neighboring.local.far.node.should.be.filled", NeTypes.NEIGHBOR_RECORD,
							Category.MISSING_DATA);
				}

				if (localPort == null || localPort.isEmpty() || farPort == null || farPort.isEmpty()) {
					if (localPortIp == null || localPortIp.isEmpty() || farPortIp == null || farPortIp.isEmpty()) {
						isOk = false;
						message.append(UcmdbI18nManager
								.getText("ucmdb.exception.neighboring.local.far.portIp.should.be.filled"));
						addError("ucmdb.exception.neighboring.local.far.portIp.should.be.filled",
								NeTypes.NEIGHBOR_RECORD, Category.MISSING_DATA);
						message.append(UcmdbI18nManager
								.getText("ucmdb.exception.neighboring.local.far.port.should.be.filled"));
						addError("ucmdb.exception.neighboring.local.far.port.should.be.filled", NeTypes.NEIGHBOR_RECORD,
								Category.MISSING_DATA);

					}
//					isOk = false;
//					message.append(I18nManager.getText("exception.neighboring.local.far.port.should.be.filled"));
//					ErrorHandler.getInstance().addImportError(I18nManager.getTextParam("exception.neighboring.local.far.port.should.be.filled"), NeTypes.NEIGHBOR_RECORD, Category.MISSING_DATA);
				}

//				if(localPortIp == null || localPortIp.isEmpty() || farPortIp == null || farPortIp.isEmpty())
//				{
//					isOk = false;
//					message.append(I18nManager.getText("exception.neighboring.local.far.portIp.should.be.filled"));
//					ErrorHandler.getInstance().addImportError(I18nManager.getTextParam("exception.neighboring.local.far.portIp.should.be.filled"), NeTypes.NEIGHBOR_RECORD, Category.MISSING_DATA);
//				}

				if (localPortIp.contains("/"))
					localPortIp = localPortIp.split("/")[0];

				if (farPortIp.contains("/"))
					farPortIp = farPortIp.split("/")[0];

				IPData ipAddress = ipDataService.findByVersionIdAndIpAddress(versionId, localPortIp);

				if (ipAddress == null || ipAddress.getIpAddress() == null) {
					message.append(
							UcmdbI18nManager.getText("ucmdb.exception.neighboring.local.far.portIp.should.be.filled"));
					addError("ucmdb.exception.neighboring.local.far.portIp.should.be.filled", NeTypes.NEIGHBOR_RECORD,
							Category.MISSING_DATA);
				}

				ipAddress = ipDataService.findByVersionIdAndIpAddress(versionId, farPortIp);

				if (ipAddress == null || ipAddress.getIpAddress() == null) {
					message.append(
							UcmdbI18nManager.getText("ucmdb.exception.neighboring.local.far.portIp.should.be.filled"));
					addError("ucmdb.exception.neighboring.local.far.portIp.should.be.filled", NeTypes.NEIGHBOR_RECORD,
							Category.MISSING_DATA);
				}

				if (status == null || status.isEmpty()
						|| NeighboringStatus.valueOfStatus(status).equals(NeighboringStatus.NONE))
					status = NeighboringStatus.PLANNED.toString();

				if (autoReplaceValidRecords)
					status = NeighboringStatus.VALID.toString();

				if (isOk) {
					List<String> neighbor = new ArrayList<String>();
					neighbor.add(0, localNode);
					neighbor.add(1, localPortIp);
					neighbor.add(2, farNode);
					neighbor.add(3, farPortIp);
					neighbor.add(4, description);
					neighbor.add(5, holdTime);
					neighbor.add(6, status);
					neighbor.add(7, localPort);
					neighbor.add(8, farPort);

					lineList.add(neighbor);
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
				InvNeighbordRecord neighborRecordToSave = null;

				List<InvNeighbordRecord> neighborRecordsToDelete = new ArrayList<InvNeighbordRecord>();
				Map<String, Map<String, InvNeighbordRecord>> neighborRecordsCache = new HashMap<String, Map<String, InvNeighbordRecord>>();
				List<String> csvNeighborKeys = new ArrayList<String>();

				for (int i = 0; i < lineList.size(); i++) {
					try {
						List<String> record = lineList.get(i);

						if (record != null) {
							Router localRouter = externalCodeAndRoutersMap.get(record.get(0));

							if (localRouter == null)
								localRouter = objectIdAndRoutersMap.get(record.get(0));

							if (localRouter == null)
								localRouter = routersByNameMap.get(record.get(0));

							if (localRouter == null) {
//								buffer.append(I18nManager.getTextParam(
//										"exception.neighboring.local.router.doesnt.exist", record.get(0)));
								addError("ucmdb.exception.neighboring.local.router.doesnt.exist",
										Category.NOT_FOUND_FOR, record.get(0));
								continue;
							}

							Router farRouter = externalCodeAndRoutersMap.get(record.get(2));

							if (farRouter == null)
								farRouter = objectIdAndRoutersMap.get(record.get(2));

							if (farRouter == null)
								farRouter = routersByNameMap.get(record.get(2));

							if (farRouter == null) {
//								buffer.append(I18nManager.getTextParam("exception.neighboring.far.router.doesnt.exist",
//										record.get(2)));
								addError("ucmdb.exception.neighboring.far.router.doesnt.exist", Category.NOT_FOUND_FOR,
										record.get(2));
								continue;
							}

							String localIp = null;
							String localPortCaption = null;

							NodeInterface localPort = nodeInterfaceService.getNodeInterface(localRouter.getId(),
									localRouter.getNeType(), record.get(7), versionId);

							if (localPort == null) {
								localPortCaption = versionService.getNeighborRecordPortCaptionByIp(versionId,
										record.get(1));
								if (localPortCaption == null) {
//									buffer.append("Local Port " + record.get(1) + " doesn't exist on node  "
//											+ localRouter.getName() + "  for neighbor record \n");
									addError("ucmdb.exception.local.port.not.exist",
											Category.NEIGHBOR_LOCALPORT_NOTFOUND, record.get(1), localRouter.getName());
									continue;
								} else
									localIp = record.get(1);
							} else {
								localPortCaption = localPort.getInterfaceName();

								IPData ip = null;

								if (localPort.getIpData() != null)
									ip = ipDataService.loadById(localPort.getIpData());

								if (ip != null && ip.getIpAddress() != null)
									localIp = ip.getIpAddress();
								else
									addError("ucmdb.exception.local.port.not.have.an.ipAddress",
											Category.NEIGHBOR_LOCALPORTIP_NOTFOUND, localPortCaption,
											localRouter.getName());
							}

							String farIp = null;
							String farPortCaption = null;
							
							NodeInterface farPort = nodeInterfaceService.getNodeInterface(farRouter.getId(),
									localRouter.getNeType(), record.get(8), versionId);
//							NodeInterfaceBean farPort = nodeInterfaceService.getNodeInterface(farRouter, record.get(8));

							if (farPort == null) {
								farPortCaption = versionService.getNeighborRecordPortCaptionByIp(versionId,
										record.get(3));
								if (farPortCaption == null) {
//									buffer.append("Far Port " + record.get(3) + " doesn't exist on node  "
//											+ farRouter.getName() + "  for neighbor record \n");
									addError("ucmdb.exception.far.port.not.exis", Category.NEIGHBOR_FARPORT_NOTFOUND,
											record.get(3), farRouter.getName());
									continue;
								} else
									farIp = record.get(3);
							} else {
								farPortCaption = farPort.getInterfaceName();

								IPData ip_ = null;

								if (farPort.getIpData() != null)
									ip_ = ipDataService.loadById(farPort.getIpData());

								if (ip_ != null && ip_.getIpAddress() != null)
									farIp = ip_.getIpAddress();

								else
									addError("ucmdb.exception.far.port.not.have.an.ipAddress",
											Category.NEIGHBOR_FARPORTIP_NOTFOUND, farPortCaption, farRouter.getName());
							}

							String key = localRouter.getID_NPT() + "_" + localPortCaption + "_" + farRouter.getID_NPT()
									+ "_" + farPortCaption;

							if (csvNeighborKeys.contains(key)) {
								String userKey = localRouter.getName() + "_" + localPortCaption + "_"
										+ farRouter.getName() + "_" + farPortCaption;
//								buffer.append(I18nManager.getTextParam("exception.neighboring.record.already.existing",
//										userKey, localRouter.getName()));
								addError("ucmdb.exception.neighboring.record.already.existing", Category.DUPLICATED,
										userKey, localRouter.getName());
								continue;
							}

							if (neighborRecordsCache.get(localRouter.getId()) == null)
								neighborRecordsCache.put(localRouter.getId(),
										getNeighborRecordsForLocalRouter(localRouter.getId(), neighborRecordsToDelete));

							neighborRecordToSave = neighborRecordsCache.get(localRouter.getID_NPT()).get(key);

							if (neighborRecordToSave == null)
								neighborRecordToSave = new InvNeighbordRecord();

							neighborRecordToSave.setNodeId(localRouter.getId());
							neighborRecordToSave.setFarNodeId(farRouter.getId());
							neighborRecordToSave.setLocalPortCaption(localPortCaption);
							neighborRecordToSave.setFarPortCaption(farPortCaption);
							neighborRecordToSave.setLocalPortIP(localIp);
							neighborRecordToSave.setFarPortIP(farIp);
							neighborRecordToSave.setDescription(record.get(4));
							neighborRecordToSave.setHoldTime(record.get(5));
							neighborRecordToSave.setNeighboringStatus(NeighboringStatus.valueOfStatus(record.get(6)));
							neighborRecordToSave.setVersionId(versionId);
//							neighborRecordsToSave.add(neighborRecordToSave);
							csvNeighborKeys.add(key);
						}
					} catch (Exception e) {
//						buffer.append(e.getMessage());
						addError(e.getMessage(), NeTypes.NEIGHBOR_RECORD, Category.UNKNOWN_CATEGORY);
					}
				}

				invNeighborRecordService.saveInvNeighborRecord(neighborRecordToSave);
			} catch (UcmdbException e) {
//				buffer.append(e.getMessage());
				addError(e.getMessage(), NeTypes.NEIGHBOR_RECORD, e.getCat());
			} catch (Exception e) {
//				buffer.append(e.getMessage());
				addError(e.getMessage(), NeTypes.NEIGHBOR_RECORD, Category.UNKNOWN_CATEGORY);
			}
		}

		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

	private Map<String, InvNeighbordRecord> getNeighborRecordsForLocalRouter(String nodeId,
			List<InvNeighbordRecord> neighborRecordsToDelete) {
		Map<String, InvNeighbordRecord> map = new HashMap<String, InvNeighbordRecord>();

		for (InvNeighbordRecord neighborRecord : invNeighborRecordService.findByNodeIdAndVersionId(nodeId, versionId)) {
			if (autoReplaceValidRecords && NeighboringStatus.VALID.equals(neighborRecord.getNeighboringStatus()))
				neighborRecordsToDelete.add(neighborRecord);
			else {
				String key = invNeighborRecordService.getKey(neighborRecord);

				if (key != null && !key.isEmpty())
					map.put(key, neighborRecord);
			}
		}
		return map;
	}
}