package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.NepStatusAttribute;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.network.ConfiguredRing;
import com.nettom.ace.ucmdb.domain.model.network.ConfiguredRing.RingCapacity;
import com.nettom.ace.ucmdb.domain.model.network.ConfiguredRing.RingTechnology;
import com.nettom.ace.ucmdb.domain.model.network.QConfiguredRing;
import com.nettom.ace.ucmdb.domain.model.network.QRingNE;
import com.nettom.ace.ucmdb.domain.model.network.RingNE;
import com.nettom.ace.ucmdb.domain.model.network.RingNE.RingNeRole;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.service.NetStatusService;
import com.nettom.ace.ucmdb.domain.service.network.ConfiguredRingService;
import com.nettom.ace.ucmdb.domain.service.network.RingNEService;

public class ConfiguredRingServerCsvHandler extends ServerCsvHandler {

	private Map<String, ConfiguredRing> configuredRings;
	private Map<PossibleNodeType, Map<String, InvNode>> cachedNodeByObjectId;
	private Map<String, NetStatus> netStatusByUpperName;
	private Map<String, ConfiguredRing> ringNeByNeKeys;

	private static final Log log = LogFactory.getLog(ConfiguredRingServerCsvHandler.class);

	private NetStatusService netStatusService;
	private ConfiguredRingService configuredRingService;
	private RingNEService ringNEService;

	public ConfiguredRingServerCsvHandler(Attribute[] attributes, String versionId, NetStatusService netStatusService,
			ConfiguredRingService configuredRingService, RingNEService ringNEService) {
		super(attributes, versionId);
		this.netStatusService = netStatusService;
		this.configuredRingService = configuredRingService;
		this.ringNEService = ringNEService;
	}

	@Override
	public void startDocument() {
		super.startDocument();
		configuredRings = new HashMap<String, ConfiguredRing>();
		cachedNodeByObjectId = new HashMap<PossibleNodeType, Map<String, InvNode>>();
		netStatusByUpperName = NetStatus.getNetStatusByUpperName(getActiveNetStatuss(PointElementType.CONFIGURED_RING));
		ringNeByNeKeys = configuredRingService.ringByNekeys(
				configuredRingService.findAnyMatching(QConfiguredRing.configuredRing.versionId.eq(versionId)));
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {
		super.line(_cols, _lineNumber);
		if (valueTab != null) {
			try {
				String ring = NptUtils.trimAll(valueTab[0]);
				String technology = NptUtils.trimAll(valueTab[1]);
				String capacity = NptUtils.trimAll(valueTab[2]);
				String description = NptUtils.trimAll(valueTab[3]);
				String status = NptUtils.trimAll(valueTab[4]);
				String neId = NptUtils.trimAll(valueTab[5]);
				String isMaster = NptUtils.trimAll(valueTab[6]);
				String isBackUp = NptUtils.trimAll(valueTab[7]);
				try {
					validateConfiguredRing(ring, technology, capacity, description, status, neId, isMaster, isBackUp);
				} catch (UcmdbException e) {
					addError(e.getMessage() + "At Line " + _lineNumber, Category.INVALID_FORMAT, _lineNumber);
					return;
				}

				RingCapacity ringCapacity = RingCapacity.ringCapacityFromString(capacity);
				Float realCapacity = null;

				try {
					realCapacity = new Float(capacity);
				} catch (Exception e) {
					realCapacity = null;
				}
				if (ringCapacity == null && realCapacity == null) {
					addError("ucmdb.error.handler.invalid.capacity.at.line", Category.INVALID_FORMAT, _lineNumber,
							String.valueOf(_lineNumber));
					return;
				}
				NetStatus netStatus = null;

				if (status != null && !status.isEmpty())
					netStatus = netStatusByUpperName.get(status.toUpperCase());

				RingTechnology ringTechnology = RingTechnology.ringTechnologyFromString(technology);
				ConfiguredRing configuredRing = new ConfiguredRing();
				if (!configuredRings.containsKey(ring.toUpperCase())) {
					configuredRings.put(ring.toUpperCase(), configuredRing);
				}

				RingNeRole neRole = null;
				Boolean isMasterNe = NptUtils.parseBoolean(isMaster);
				Boolean isBasterNe = NptUtils.parseBoolean(isBackUp);
				PossibleNodeType nodeType = ConfiguredRing.getPossibleNodeTypeByRingTechnology(ringTechnology);
				if (nodeType == null) {
					addError("ucmdb.error.handler.invalid.node.type.at.line", Category.INVALID_FORMAT, _lineNumber,
							String.valueOf(_lineNumber));
					return;
				}
				if (configuredRings.containsKey(ring.toUpperCase())) {
					configuredRing = configuredRings.get(ring.toUpperCase());
					if (isMasterNe && !ringNEService.hasMasterNE(configuredRing.getId()))
						neRole = RingNeRole.Master;
					else if (isBasterNe && !ringNEService.hasBackUpNE(configuredRing.getId()))
						neRole = RingNeRole.Backup;
					else
						neRole = RingNeRole.NONE;
//					configuredRing.getRingNEs().add(new RingNE(nodeType, neId, neRole, versionId));
				}

				System.out.println(configuredRings.keySet());
			} catch (Exception e) {
				log.error(e);
			}
		}
	}

	@Override
	public void endDocument() {
		if (configuredRings.size() != 0) {
			ConfiguredRing ring;
			for (String UpperRingName : configuredRings.keySet()) {
				try {
					ConfiguredRing configureRing = null;
					if (configuredRings.get(UpperRingName).getId() == null) {
						configureRing = configuredRings.get(UpperRingName);
						configureRing.setName(NptUtils.trimAll(valueTab[0]));
						configureRing.setObjectId(NptUtils.trimAll(valueTab[0]));
						configureRing.setRingTechnology(
								RingTechnology.ringTechnologyFromString(NptUtils.trimAll(valueTab[1])));
						configureRing
								.setNamedCapacity(RingCapacity.ringCapacityFromString(NptUtils.trimAll(valueTab[2])));
						configureRing.setDescription(NptUtils.trimAll(valueTab[3]));
						configureRing.setNetStatus(NptUtils.trimAll(valueTab[4]));
					}
					ring = processConfiguredRing(configureRing);
					if (ring != null) {
						if (ring.getId() == null)
							configuredRingService.saveConfiguredRing(ring, true);
						else
							configuredRingService.saveConfiguredRing(ring, true);
						ringNeByNeKeys.put(configuredRingService.getNesKey(ring.getId()), ring);
					}
				} catch (UcmdbException e) {
					addError(e.getMessage(), Category.INVALID_FORMAT);
					continue;
				}
			}
		}
		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

	private ConfiguredRing processConfiguredRing(ConfiguredRing csvConfiguredRing) {
		ConfiguredRing result = null;
		ConfiguredRing serverRing = null;
		String neKeys = null;
		serverRing = configuredRingService.findByObjectIdAndVersionId(csvConfiguredRing.getObjectId(), versionId);
		if (serverRing == null)
			serverRing = configuredRingService.findByNameAndVersionId(csvConfiguredRing.getName(), versionId);
		result = new ConfiguredRing(csvConfiguredRing.getObjectId(), csvConfiguredRing.getName(),
				csvConfiguredRing.getRingTechnology(), csvConfiguredRing.getNamedCapacity(),
				csvConfiguredRing.getRealCapacity(), versionId, csvConfiguredRing.getDescription(),
				csvConfiguredRing.getNetStatus());
		if (serverRing != null)
			result.setId(serverRing.getId());
//		result.setRingNEs(new HashSet<>());
		InvNode node;
		if (csvConfiguredRing.getId() != null) {
			for (RingNE ringNE : ringNEService.findAnyMatching(QRingNE.ringNE.neId.eq(csvConfiguredRing.getId()))) {
				node = null;
				if (cachedNodeByObjectId.containsKey(ringNE.getNeType()))
					node = cachedNodeByObjectId.get(ringNE.getNeType()).get(ringNE.getNeId().toUpperCase());
				if (node == null)
					node = versionService.findByObjectIdAndNodeTypeAndVersionId(ringNE.getNeId(), ringNE.getNeType(),
							versionId);
				if (node != null) {
					if (!cachedNodeByObjectId.containsKey(node.getNodeType()))
						cachedNodeByObjectId.put(node.getNodeType(), new HashMap<String, InvNode>());
					cachedNodeByObjectId.get(node.getNodeType()).put(node.getObjectId().toUpperCase(), node);
//				result.getRingNEs().add(new RingNE(node.getNodeType(), node.getId(), ringNE.getNeRole(), versionId));
				} else {
					addError("ucmdb.error.handler.invalid.for.configured.ring", Category.INVALID_FORMAT,
							ringNE.getNeId(), csvConfiguredRing.getName());
				}
			}
		}
		if (result.getId() != null)
			neKeys = configuredRingService.getNesKey(result.getId());
		ConfiguredRing sameNesRing = null;
		if (neKeys != null && !neKeys.isEmpty()) {
			if (ringNeByNeKeys.containsKey(neKeys)) {
				sameNesRing = ringNeByNeKeys.get(neKeys);
				if (!sameNesRing.getId().equals(result.getId())) {
					addError("ucmdb.error.handler.has.same.ring", Category.INVALID_FORMAT, csvConfiguredRing.getName(),
							sameNesRing.getName());
					return null;
				}
			}
		}
		return result;
	}

	public Collection<NetStatus> getActiveNetStatuss(PointElementType elementType) {
		List<NetStatus> netStatussRes = new ArrayList<>();
		Collection<NepStatusAttribute> nepStatusAttributes = getNepStatusAttributesByElementType(elementType);
		if (nepStatusAttributes != null && nepStatusAttributes.size() > 0) {
			NetStatus netStatus = null;
			for (NepStatusAttribute attribute : nepStatusAttributes)
				if (attribute.getIsActive()) {
					netStatus = netStatusService.loadById(attribute.getNepStatus());
					if (netStatus != null)
						netStatussRes.add(netStatus);
				}
		}
		return netStatussRes;
	}

	public void validateConfiguredRing(String ring, String technology, String capacity, String description,
			String status, String neId, String isMaster, String isBackUp) throws UcmdbException {
		String message = "";
		message += "\n";
		boolean added = true;
		RingTechnology ringTechnology = null;
		RingCapacity ringCapacity = null;

		if (ring == null || ring.trim().isEmpty()) {
			message += UcmdbI18nManager.getTextParam("general.exception.missing.mandatory",
					UcmdbI18nManager.getText("npt.conf.ring")) + " ";
			added = false;
		}

		if (technology == null || technology.trim().isEmpty()) {
			message += UcmdbI18nManager.getTextParam("general.exception.missing.mandatory",
					UcmdbI18nManager.getText("npt.conf.ring.technology")) + " ";
			added = false;
		} else {
			ringTechnology = RingTechnology.ringTechnologyFromString(technology);
			if (ringTechnology == null)
				throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.invalid.value",
						UcmdbI18nManager.getText("npt.conf.ring.technology"), NeTypes.CONFIGURED_RING,
						Category.INVALID_BOARD));
		}

		if (capacity == null || capacity.trim().isEmpty()) {
			message += UcmdbI18nManager.getTextParam("general.exception.missing.mandatory",
					UcmdbI18nManager.getText("npt.conf.ring.capacity")) + " ";
			added = false;
		} else {
			List<RingCapacity> ringCapacities = ringTechnology.predefinedCapacities();
			if (ringCapacities != null) {

				ringCapacity = RingCapacity.ringCapacityFromString(capacity);
				if (ringCapacity == null) {
					message += UcmdbI18nManager.getTextParam("general.exception.missing.invalid.value",
							UcmdbI18nManager.getText("npt.conf.ring.capacity")) + " ";
					added = false;
				} else if (!ringCapacities.contains(ringCapacity)) {
					message += UcmdbI18nManager.getTextParam("general.exception.missing.invalid.value",
							UcmdbI18nManager.getText("npt.conf.ring.capacity")) + " ";
					added = false;
				}
			}
		}

		Boolean isMasterNe = NptUtils.parseBoolean(isMaster);
		Boolean isBackUpNe = NptUtils.parseBoolean(isBackUp);

		if (isMasterNe == null) {
			message += UcmdbI18nManager.getTextParam("general.exception.missing.mandatory",
					UcmdbI18nManager.getText("npt.conf.ring.status.isMaster")) + " ";
			added = false;
		}

		if (isBackUpNe == null) {
			message += UcmdbI18nManager.getTextParam("general.exception.missing.mandatory",
					UcmdbI18nManager.getText("npt.conf.ring.status.isBachUp")) + " ";
			added = false;
		}

		if (isMasterNe != null && isBackUpNe != null && isMasterNe.equals(true) && isBackUpNe.equals(true))
			message += "The Same Ne Could Not Be the " + UcmdbI18nManager.getText("npt.conf.ring.status.isMaster")
					+ " and the " + UcmdbI18nManager.getText("npt.conf.ring.status.isBachUp");

		if (!added) {
			UcmdbException e = new UcmdbException(message, NeTypes.CONFIGURED_RING, Category.MANDATORY_FIELD_MISSING);
			throw e;
		}
	}
}