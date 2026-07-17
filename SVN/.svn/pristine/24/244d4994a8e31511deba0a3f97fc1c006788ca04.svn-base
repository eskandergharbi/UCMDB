package com.nettom.ace.ucmdb.domain.service.common;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.LightNptObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.threeg.EthernetSwitch;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QEthernetSwitch;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QRouter;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Router;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.vlan.QReservedVlan;
import com.nettom.ace.ucmdb.domain.model.vlan.ReservedVlan;
import com.nettom.ace.ucmdb.domain.model.vlan.Vlan;
import com.nettom.ace.ucmdb.domain.service.EthernetSwitchService;
import com.nettom.ace.ucmdb.domain.service.RouterService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.VlanService;
import com.nettom.ace.ucmdb.domain.service.vlan.ReservedVlanService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class ReservedVlanServerCsvHandler extends ServerCsvHandler {
	private static final Log log = LogFactory.getLog(ReservedVlanServerCsvHandler.class);

	private Map<PossibleNodeType, Map<String/* object Id */, String/* node Id */>> telecomNodeBeansMap;

	private Map<String/* zone name */, NpsZone> zones;

	private List<ReservedVlan> reservedVlans = new ArrayList<ReservedVlan>();

	private SimpleDateFormat dateFormat = new SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy");

	private PossibleNodeType possibleNodeType;

	private RouterService routerService;
	private EthernetSwitchService ethernetSwitchService;
	private SiteService siteService;
	private ReservedVlanService reservedVlanService;
	private VlanService vlanService;

	public ReservedVlanServerCsvHandler(Attribute[] attribute, String versionId, RouterService routerService,
			EthernetSwitchService ethernetSwitchService, SiteService siteService, VlanService vlanService,
			ReservedVlanService reservedVlanService) {
		super(attribute, versionId);
		this.routerService = routerService;
		this.ethernetSwitchService = ethernetSwitchService;
		this.siteService = siteService;
		this.reservedVlanService = reservedVlanService;
		this.vlanService = vlanService;
	}

	private void fillZones() {
		zones = new HashMap<String, NpsZone>();
		for (NpsZone zone : UcmdbServiceProvider.getInstance().getNpsZoneService().findAll())
			zones.put(zone.getName(), zone);
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {
		super.line(_cols, _lineNumber);
		if (valueTab != null) {
			try {
				String nodeName = valueTab[0];

				String vlanTagString = valueTab[1];
				String description = resolveString(valueTab[2]);
				String requester = resolveString(valueTab[3]);
				String assignedBy = resolveString(valueTab[4]);

				String dateValue = valueTab[5];
				String nodeType = valueTab[6];
				String zoneName = resolveString(valueTab[7]);

				possibleNodeType = findNodeType(nodeType);

				Integer vlanTag = convertToInteger(vlanTagString);

				Date date = reformatDate(dateValue);

				NpsZone zone = null;
				if (zoneName != null) {
					if (zones == null)
						fillZones();
					zone = zones.get(zoneName);
				}

				String nodeId = resolveNode(nodeName);

				ReservedVlan reservedVlan = new ReservedVlan();

				reservedVlan.setAssingnedBy(assignedBy);
				if (date != null)
					reservedVlan.setDate(date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime());
				reservedVlan.setDescription(description);
				reservedVlan.setNodeId(nodeId);
				reservedVlan.setNodeType(possibleNodeType);
				reservedVlan.setRequester(requester);
				reservedVlan.setVlan(vlanTagString);
//				Vlan vlan = new Vlan(vlanTag);
//				reservedVlan.setVlan(vlan.getId());
				if (zone != null && zone.getId() != null)
					reservedVlan.setZone(zone.getId());

				reservedVlans.add(reservedVlan);

			} catch (UcmdbException e) {
				addError("Data has successfully saved except the following elements :\n", e.getCat(), _lineNumber);
			}
		}
	}

	/**
	 * convert string to possibleNodetype if is matching
	 * 
	 * @param nodeType
	 * @return
	 * @throws NptException
	 */
	private PossibleNodeType findNodeType(String nodeType) throws UcmdbException {

		try {
			return PossibleNodeType.valueOf(nodeType);
		} catch (Exception e)

		{
			log.error(nodeType + " doesn't belong to possibleType enum");
			throw new UcmdbException();
		}

	}

	/**
	 * convert string to integer
	 * 
	 * @param vlanTag
	 * @return
	 * @throws NptException
	 */
	private Integer convertToInteger(String vlanTag) throws UcmdbException {
		try {
			return Integer.parseInt(vlanTag);
		} catch (NumberFormatException e) {
			throw new UcmdbException("VlanTag  ' " + vlanTag + " ' should be a number");
		}
	}

	/**
	 * return null if string is null or empty
	 */
	private String resolveString(String text) {
		if (text == null || text.trim().isEmpty())
			return null;
		return text;

	}

	/**
	 * reform date
	 * 
	 * @param date
	 * @return
	 */
	private Date reformatDate(String date) {
		try {

			if (date == null || date.isEmpty())
				return null;

			return dateFormat.parse(date);
		} catch (ParseException e) {
			log.error(e.getMessage());
			return null;
		}
	}

	/**
	 * check if node is exist
	 * 
	 * @param nodeName
	 * @return
	 * @throws NptException
	 */
	private String resolveNode(String nodeName) throws UcmdbException {

		if (telecomNodeBeansMap == null)
			telecomNodeBeansMap = new HashMap<PossibleNodeType, Map<String, String>>();

		Map<String/* object Id */, String/* node Id */> nodesMap = telecomNodeBeansMap.get(possibleNodeType);

		// check if nodesMap is null
		if (nodesMap == null) {
			// if nodesMap is null fill it lazly
			nodesMap = new HashMap<String, String/* node Id */>();
			for (LightNptObject lightNptObject : getElementAsLightObject(versionId, possibleNodeType))
				nodesMap.put(lightNptObject.getName(), lightNptObject.getID_NPT());

			telecomNodeBeansMap.put(possibleNodeType, nodesMap);
		}

		String telecomNodeBeanId = resolveString(nodesMap.get(nodeName));

		if (telecomNodeBeanId == null)
			throw new UcmdbException("No matching node to " + nodeName);
		return telecomNodeBeanId;

	}

	@Override
	public void endDocument() {
		if (reservedVlans.size() != 0) {
			try {
				saveReservedVlanFromImporter(reservedVlans, versionId);
			} catch (UcmdbException e) {
				addError(e.getMessage(), e.getCat());
			}
		}

		if (!getErrorList().isEmpty() && getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

	public void saveReservedVlanFromImporter(List<ReservedVlan> reservedVlans, String versionId) throws UcmdbException {

		// map contains as key vlantag and nodeid ,value as ReservedVlan
		Map<String, ReservedVlan> map = new HashMap<String, ReservedVlan>();

		for (ReservedVlan reservedVlan : reservedVlans) {
			Vlan vlan = vlanService.findByVersionIdAndVlanTag(versionId,
					convertToInteger(reservedVlan.getVlan()));
			
			reservedVlan.setVlan(vlan.getId());

			if (vlan != null && vlan.getId() != null) {
				String key = vlan.getVlanTag() + "_" + reservedVlan.getNodeId();
				map.put(key, reservedVlan);
			}
		}

		// check if ReservedVlan is already exist to update it
		for (ReservedVlan reservedVlan : reservedVlanService
				.findAnyMatching(QReservedVlan.reservedVlan.versionId.eq(versionId))) {
			Vlan vlan = vlanService.loadById(reservedVlan.getVlan());

			if (vlan != null && vlan.getId() != null) {
				String key = vlan.getVlanTag() + "_" + reservedVlan.getNodeId();
				ReservedVlan newReservedVlan = map.get(key);
				if (newReservedVlan != null /* && newReservedVlan.isVlanTagEqual(vlan.getVlanTag()) */
						&& newReservedVlan.getNodeId().equals(reservedVlan.getNodeId()))
					newReservedVlan.setId(reservedVlan.getId());
			}
		}

		reservedVlanService.saveReservedVlan(reservedVlans, null, versionId);
	}

	public List<LightNptObject> getElementAsLightObject(String versionId, PossibleNodeType nodeType) {
		switch (nodeType) {
		case Router:
			return getRouterAsLightObject(versionId);
		case EthernetSwitch:
			return getEthernetSwitchAsLightObject(versionId);
		default:
			break;
		}

		return new ArrayList<LightNptObject>();
	}

	public List<LightNptObject> getRouterAsLightObject(String versionId) {
		List<LightNptObject> list = new ArrayList<LightNptObject>();
		for (Router routerBean : routerService.findAnyMatching(QRouter.router.versionId.eq(versionId))) {
			LightNptObject lightNptObject = new LightNptObject(routerBean.getID_NPT(), routerBean.getObjectId(),
					PossibleNodeType.Router);
			Site site = siteService.findByIdAndVersionId(routerBean.getSite(), versionId);
			if (site != null && site.getId() != null)
				lightNptObject.setSiteId(site.getObjectId());
			list.add(lightNptObject);
		}
		return list;

	}

	public List<LightNptObject> getEthernetSwitchAsLightObject(String versionId) {
		List<LightNptObject> list = new ArrayList<LightNptObject>();
		for (EthernetSwitch ethernetSwitchBean : ethernetSwitchService
				.findAnyMatching(QEthernetSwitch.ethernetSwitch.versionId.eq(versionId))) {
			LightNptObject lightNptObject = new LightNptObject(ethernetSwitchBean.getID_NPT(),
					ethernetSwitchBean.getObjectId(), PossibleNodeType.EthernetSwitch);
			Site site = siteService.findByIdAndVersionId(ethernetSwitchBean.getSite(), versionId);
			if (site != null && site.getId() != null)
				lightNptObject.setSiteId(site.getObjectId());
			list.add(lightNptObject);
		}
		return list;

	}
}
