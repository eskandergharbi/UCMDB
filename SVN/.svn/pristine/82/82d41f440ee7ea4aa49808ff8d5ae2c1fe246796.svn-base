package com.nettom.ace.ucmdb.api.service;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;
import com.nettom.ace.ucmdb.domain.service.VersionService;
import com.nettom.ace.ucmdb.utils.Degrees;
import com.nettom.ace.ucmdb.utils.MathematicalUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.bilgi.geokit.kernel.coordsys.GKCoordSysWarehouse;
import com.bilgi.geokit.kernel.coordsys.model.GKICoordinateSystem;
import com.mobinets.nep.api.model.CoordinateSystem;
import com.mobinets.nep.api.model.NepFault;
import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.mobinets.nep.api.model.SessionDetails;
import com.mobinets.nep.api.model.SiteCoordinateSystem;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeShelf;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.BoardBean;



public class CommonApi {

	protected String defaultVersionName;
	protected String specificVersionName;
	
	@Value("nep_api.default_coordinate_system_name")
	protected String defaultCoordinateSystemName;
	
	protected String defaultCoordinateSystemFormat;
	protected int defaultShelfIndex;
	protected int defaultCabinetIndex;
	protected static String useDefaultNepVersion = "[Default]";

	public void setDefaultVersionName(String defaultVersionName) {
		this.defaultVersionName = defaultVersionName;
	}

	public void setDefaultCoordinateSystemName(String defaultCoordinateSystemName) {
		this.defaultCoordinateSystemName = defaultCoordinateSystemName;
	}

	public String getSpecificVersionName() {
		return specificVersionName;
	}

	public void setSpecificVersionName(String specificVersionName) {
		this.specificVersionName = specificVersionName;
	}

	public void setDefaultCoordinateSystemFormat(String defaultCoordinateSystemFormat) {
		this.defaultCoordinateSystemFormat = defaultCoordinateSystemFormat;
	}

	public void setDefaultShelfIndex(int defaultShelfIndex) {
		this.defaultShelfIndex = defaultShelfIndex;
	}

	public void setDefaultCabinetIndex(int defaultCabinetIndex) {
		this.defaultCabinetIndex = defaultCabinetIndex;
	}

	/*
	 * protected void setAuthentication(String versionId) {
	 * 
	 * String actionId = null;
	 * 
	 * Authentication authentication =
	 * SecurityContextHolder.getContext().getAuthentication();
	 * 
	 * if (authentication != null && authentication.getPrincipal() instanceof
	 * Appuser) { Appuser appuser = (Appuser) authentication.getPrincipal();
	 * actionId = appuser.getActionId(); }
	 * 
	 * User user = new User(null, versionId, versionId, 1, null, null, null);
	 * HashMap<ModuleEnum, ModuleAccessEnum> moduleAccesses = new
	 * HashMap<ModuleEnum, ModuleAccessEnum>(); for (ModuleEnum module :
	 * ModuleEnum.values()) { moduleAccesses.put(module, ModuleAccessEnum.ADMIN); }
	 * UserPermissionCache userPermissionCache = new UserPermissionCache(user,
	 * moduleAccesses, null, null); Appuser appuser = new Appuser(user,
	 * userPermissionCache); appuser.setVersionData(new VersionData(versionId, null,
	 * true, false, VersionType.VALID, new Date(System.currentTimeMillis()),
	 * false)); appuser.setName("nep-api-client"); appuser.setImporterUser(false);
	 * appuser.setModule(ModuleEnum.TX); appuser.setActionId(actionId); NepAccessKey
	 * accessKey = new Appauthority(appuser); appuser.setAccessKey(accessKey);
	 * authentication = new UsernamePasswordAuthenticationToken(appuser, null);
	 * SecurityContextHolder.getContext().setAuthentication(authentication); }
	 */

	protected void checkDateFormat(Date date, String attributeName) throws NepFault {

		if (date == null)
			return;

		Calendar calendar = new GregorianCalendar();
		calendar.setTime(date);
		int year = calendar.get(Calendar.YEAR);
		int month = calendar.get(Calendar.MONTH) + 1;
		int day = calendar.get(Calendar.DAY_OF_MONTH);

		if (year > 2100 || year < 2000 || month < 1 || month > 12 || day < 1 || day > 31)
			throw new NepFault(NepFault.INVALID_DATE,
					"Illegal input for parameter " + attributeName + ", the correct format is yyyy-MM-dd");

	}
	
	@ToBeImplemented(comment="isDefaultVersion() should be implemented")
	protected Version resolveVersion(SessionDetails session) throws NepFault {

		String versionName = null;
		Version version = null;
		if (session != null && session.getVersion() != null && !session.getVersion().isEmpty()) {
			versionName = session.getVersion();
			version = UcmdbServiceProvider.getInstance().getVersionService().getVersionByName(versionName);
			if (version == null)
				throw new NepFault(NepFault.VERSION_NOT_FOUND,
						String.format("Version not found: '%s'", session.getVersion()));

		} else if (specificVersionName != null && !specificVersionName.isEmpty()
				&& !useDefaultNepVersion.equalsIgnoreCase(specificVersionName)) {
			version = UcmdbServiceProvider.getInstance().getVersionService().getVersionByName(specificVersionName);
			if (version == null)
				throw new NepFault(NepFault.DEFAULT_VERSION_NOT_FOUND,
						String.format("specific version not found: '%s'", specificVersionName));
		} else {
			versionName = defaultVersionName;// get default version from properties;
			if (versionName.equalsIgnoreCase(useDefaultNepVersion)) {
//				version = NepServices.getInstance().getNetworkService().getVersions().stream()
//						.filter(v -> v.isDefaultVersion()).findFirst().orElse(null);
				if (version == null)
					throw new NepFault(NepFault.DEFAULT_VERSION_NOT_FOUND,
							String.format("Default nep version not found"));
			} else {
				version = UcmdbServiceProvider.getInstance().getVersionService().getVersionByName(versionName);
			}
			if (version == null)
				throw new NepFault(NepFault.DEFAULT_VERSION_NOT_FOUND,
						String.format("Default version not found: '%s'", defaultVersionName));
		}

		return version;
	}

	protected String resolveCoordinateSystem(CoordinateSystem coordinateSystem) throws NepFault {

		String name = "";

		if (coordinateSystem != null && !coordinateSystem.getName().isEmpty()) {
			GKICoordinateSystem coordSys = GKCoordSysWarehouse
					.getGeographicCoordinateSystem(coordinateSystem.getName());
			if (coordSys == null)
				throw new NepFault(NepFault.COORDINATE_SYSTEM_NOT_FOUND,
						String.format("Coordinate system, not found: '%s'", coordinateSystem.getName()));
			name = coordinateSystem.getName();

		} else {
			GKICoordinateSystem coordSys = GKCoordSysWarehouse
					.getGeographicCoordinateSystem(defaultCoordinateSystemName);
			if (coordSys == null)
				throw new NepFault(NepFault.DEFAULT_COORDINATE_SYSTEM_NOT_FOUND,
						String.format("Default coordinate system, not found: '%s'", defaultCoordinateSystemName));

			name = defaultCoordinateSystemName;
		}

		return name;
	}

	protected String resolveCoordinateSystem(SiteCoordinateSystem siteCoordinateSystem) throws NepFault {

		String name = "";

		if (siteCoordinateSystem != null && !siteCoordinateSystem.getCo_ordinateSystem_name().isEmpty()) {
			GKICoordinateSystem coordSys = GKCoordSysWarehouse
					.getGeographicCoordinateSystem(siteCoordinateSystem.getCo_ordinateSystem_name());
			if (coordSys == null)
				throw new NepFault(NepFault.COORDINATE_SYSTEM_NOT_FOUND, String
						.format("Coordinate system not found: '%s'", siteCoordinateSystem.getCo_ordinateSystem_name()));
			name = siteCoordinateSystem.getCo_ordinateSystem_name();

		} else {
			GKICoordinateSystem coordSys = GKCoordSysWarehouse
					.getGeographicCoordinateSystem(defaultCoordinateSystemName);
			if (coordSys == null)
				throw new NepFault(NepFault.DEFAULT_COORDINATE_SYSTEM_NOT_FOUND,
						String.format("Default coordinate system not found: '%s'", defaultCoordinateSystemName));

			name = defaultCoordinateSystemName;
		}

		return name;
	}

	protected String resolveCoordinateSystemFormat(CoordinateSystem coordinateSystem) throws NepFault {
		String format = "";
		if (coordinateSystem != null && !coordinateSystem.getFormat().isEmpty()) {
			if (coordinateSystem.getFormat().equalsIgnoreCase("dd")
					|| coordinateSystem.getFormat().equalsIgnoreCase("dms"))
				format = coordinateSystem.getFormat();

			else
				throw new NepFault(NepFault.FORMAT_NOT_FOUND,
						String.format("Format not found: '%s'", coordinateSystem.getFormat()));
		} else {
			if (defaultCoordinateSystemFormat.equalsIgnoreCase("dd")
					|| defaultCoordinateSystemFormat.equalsIgnoreCase("dms"))
				format = defaultCoordinateSystemFormat;

			else
				throw new NepFault(NepFault.FORMAT_NOT_FOUND,
						String.format("Default format not found: '%s'", defaultCoordinateSystemFormat));

		}

		return format;
	}

	protected String resolveCoordinateSystemFormat(SiteCoordinateSystem siteCoordinateSystem) throws NepFault {
		String format = "";
		if (siteCoordinateSystem != null && !siteCoordinateSystem.getCo_ordinateSystem_format().isEmpty()) {
			if (siteCoordinateSystem.getCo_ordinateSystem_format().equalsIgnoreCase("dd")
					|| siteCoordinateSystem.getCo_ordinateSystem_format().equalsIgnoreCase("dms"))
				format = siteCoordinateSystem.getCo_ordinateSystem_format();

			else
				throw new NepFault(NepFault.FORMAT_NOT_FOUND,
						String.format("Format not found: '%s'", siteCoordinateSystem.getCo_ordinateSystem_format()));
		} else {
			if (defaultCoordinateSystemFormat.equalsIgnoreCase("dd")
					|| defaultCoordinateSystemFormat.equalsIgnoreCase("dms"))
				format = defaultCoordinateSystemFormat;

			else
				throw new NepFault(NepFault.FORMAT_NOT_FOUND,
						String.format("Default format not found: '%s'", defaultCoordinateSystemFormat));

		}

		return format;
	}

	protected boolean isDmsFormat(String format) {
		if (format.equalsIgnoreCase("dd"))
			return false;
		else
			return true;
	}

	protected PossibleNodeType resolveType(String neType) throws NepFault {

		PossibleNodeType type = PossibleNodeType.valueOfType(neType);

		if (type == null)
			throw new NepFault(NepFault.NE_TYPE_NOT_FOUND, "NE Type not found !");

		return type;
	}

	protected int resolveShelfIndex(Integer shelfIndex) {

		int shelf = 0;
		if (shelfIndex == null)
			shelf = defaultShelfIndex;
		else
			shelf = shelfIndex.intValue();
		return shelf;
	}

	protected int resolveCabinetIndex(Integer cabinetIndex) {

		int cabinet = 0;
		if (cabinetIndex == null || cabinetIndex == 0)
			cabinet = defaultCabinetIndex;
		else
			cabinet = cabinetIndex.intValue();
		return cabinet;
	}

	protected HashMap<String, Double> convertLocation(boolean locationFormatDMS, String longitude, String lattitude)
			throws NepFault {

		boolean falseData = false;
		Double longitudeValue = 0.0;
		Double lattitudeValue = 0.0;
		if (locationFormatDMS) {
			try {
				Degrees.parse(longitude);
			} catch (Exception e) {
				falseData = true;
			}

			try {
				Degrees.parse(lattitude);
			} catch (Exception e) {
				falseData = true;
			}
			// NE SW stuff
			if (longitude.contains("N") || longitude.contains("S") || longitude.contains("E")
					|| longitude.contains("W")) {
				try {
					Degrees.parse(longitude);
				} catch (Exception e) {
					falseData = true;
				}
			} else if (!longitude.contains("Â°") || !longitude.contains("'") || !longitude.contains("''")) {
				falseData = true;
			}
			if (lattitude.contains("N") || lattitude.contains("S") || lattitude.contains("E")
					|| lattitude.contains("W")) {
				try {
					Degrees.parse(lattitude);
				} catch (Exception e) {
					falseData = true;
				}
			} else if (!lattitude.contains("Â°") || !lattitude.contains("'") || !lattitude.contains("''")) {
				falseData = true;
			}
			if (!falseData) {

				if (longitude.contains("N") || longitude.contains("S") || longitude.contains("E")
						|| longitude.contains("W")) {
					try {
						longitudeValue = Degrees.parse(longitude);
					} catch (Exception e) {
						falseData = true;
					}
				} else {
					try {
						String[] firstPart = longitude.split("Â°");
						String degree = firstPart[0].trim();
						String[] secondPart = firstPart[1].split("'");
						String minute = secondPart[0].trim();
						String second = secondPart[1].trim();
						longitudeValue = MathematicalUtils.convertToDd(Integer.valueOf(degree), Integer.valueOf(minute),
								Double.valueOf(second));

					} catch (Exception e) {
						falseData = true;
					}
				}
				if (lattitude.contains("N") || lattitude.contains("S") || lattitude.contains("E")
						|| lattitude.contains("W")) {
					try {
						lattitudeValue = Degrees.parse(lattitude);
					} catch (Exception e) {
						falseData = true;
					}
				} else {
					try {
						String[] firstPart = lattitude.split("Â°");
						String degree = firstPart[0].trim();
						String[] secondPart = firstPart[1].split("'");
						String minute = secondPart[0].trim();
						String second = secondPart[1];
						lattitudeValue = MathematicalUtils.convertToDd(Integer.valueOf(degree), Integer.valueOf(minute),
								Double.valueOf(second));

					} catch (Exception e) {
						falseData = true;
					}
				}
			}
		} else {

			try {
				longitudeValue = NptUtils.parseDouble(longitude);
			} catch (Exception e) {
				falseData = true;
			}
			try {
				lattitudeValue = NptUtils.parseDouble(lattitude);
			} catch (Exception e) {
				falseData = true;
			}

		}

		if (falseData)
			throw new NepFault(NepFault.UNFORMATED_LONGTITUDE_LATITUDE, "Unformatted longitude/latitude");
		HashMap<String, Double> locationMap = new HashMap<>();
		locationMap.put("longitude", longitudeValue);
		locationMap.put("lattitude", lattitudeValue);

		return locationMap;
	}
	protected String resolveNodeObjectID(String elementId) {
		
		String array = resolveHwIndex(elementId);
		String nodeObjectId = array.split("/")[0];
		
		return nodeObjectId;
	}
	private String resolveHwIndex(String elementId) {
		
		String split[] = elementId.split("_", 2);
		String array = split[1];
		
		return array;
	}
	protected Object resolveObject(String fullId, ElementType type, String nodeObjectId, String versionId, String uniqueTypeId, String uniqueId) throws UcmdbException {
		
		String idWithoutObjectId = resolveHwIndex(fullId);
		int cabinetIndex, shelfIndex, slotIndex, subSlotIndex;
		
		List<NptObject<?>> nptObjects = UcmdbServiceProvider.getInstance().getVersionService().getTelecomNodesById(versionId, nodeObjectId, null, getAllTypes());
		
		for (NptObject<?> obj : nptObjects)
		{
			if(obj instanceof TelecomNodeBean<?>)
			{
				TelecomNodeBean<?> node = (TelecomNodeBean<?>) obj;
				Collection<ElementAdditionalInfo> infos = null;
				boolean test = false;
				switch (type)
				{
					case Board:
						cabinetIndex = resolveCabinetIndex(idWithoutObjectId);
						shelfIndex = resolveShelfIndex(idWithoutObjectId);
						slotIndex = resolveSlotIndex(idWithoutObjectId);
						subSlotIndex = resolveSubSlotIndex(idWithoutObjectId);
						NodeBoard board = UcmdbServiceProvider.getInstance().getNodeBoardService().findBoardByNodeAndCabinetAndSlot(versionId,nodeObjectId,type.name(),cabinetIndex,shelfIndex,slotIndex,subSlotIndex);
						infos = UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
								.getElementAdditionalInfo(versionId, nodeObjectId);
						test = testCondition(infos, uniqueTypeId, uniqueId);
						if(test)
							return board;
						
					case Shelf:
						cabinetIndex = resolveCabinetIndex(idWithoutObjectId);
						shelfIndex = resolveShelfIndex(idWithoutObjectId);
						NodeShelf shelf = UcmdbServiceProvider.getInstance().getNodeShelfService()
								.findShelfByNodeAndCabinet(nodeObjectId, type.name(), cabinetIndex, shelfIndex, versionId);
						infos = UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
								.getElementAdditionalInfo(versionId, nodeObjectId);
						test = testCondition(infos, uniqueTypeId, uniqueId);
						if(test)
							return shelf;
						
					case Cabinet:
						cabinetIndex = resolveCabinetIndex(idWithoutObjectId);
						NodeCabinet cabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService().findByCabinetIndexAndNodeId(nodeObjectId, cabinetIndex);
						test = testCondition(infos, uniqueTypeId, uniqueId);
						if(test)
							return cabinet;
						
					default:
						throw new UcmdbException("Object not found !");
				}
				
			}
			
		}
		
		return null;
		
	}
	private List<PossibleNodeType> getAllTypes() {
		
		List<PossibleNodeType> nodeTypes = new ArrayList<>();
		
		nodeTypes.addAll(getCoreTypes());
		nodeTypes.addAll(getFixTypes());
		nodeTypes.addAll(getGenericTypes());
		nodeTypes.addAll(getIpTypes());
		nodeTypes.addAll(getOspTypes());
		nodeTypes.addAll(getRanTypes());
		nodeTypes.addAll(getRanPassiveTypes());
		nodeTypes.addAll(getTransportTypes());
		nodeTypes.addAll(getTransportPassiveTypes());
		
		return nodeTypes;
	}
	private List<PossibleNodeType> getCoreTypes() {
		
		List<PossibleNodeType> nodeTypes = new ArrayList<>();
		
		nodeTypes.add(PossibleNodeType.COREELEMENT);
		nodeTypes.add(PossibleNodeType.IPCLK);
		nodeTypes.add(PossibleNodeType.MSC);
		nodeTypes.add(PossibleNodeType.SGW);
		nodeTypes.add(PossibleNodeType.SGSN);
		nodeTypes.add(PossibleNodeType.GGSN);
		nodeTypes.add(PossibleNodeType.MFS);
		nodeTypes.add(PossibleNodeType.TRAU);
		nodeTypes.add(PossibleNodeType.MSS);
		nodeTypes.add(PossibleNodeType.MGW);
		nodeTypes.add(PossibleNodeType.MME);
		nodeTypes.add(PossibleNodeType.TAC);
		nodeTypes.add(PossibleNodeType.HLR);
		nodeTypes.add(PossibleNodeType.CGP);
		nodeTypes.add(PossibleNodeType.HSS);
		nodeTypes.add(PossibleNodeType.PGW);
		
		return nodeTypes;
	}
	
	private List<PossibleNodeType> getFixTypes() {
		
		List<PossibleNodeType> nodeTypes = new ArrayList<>();
		
		nodeTypes.add(PossibleNodeType.Optical_Splitter);
		nodeTypes.add(PossibleNodeType.MDU);
		nodeTypes.add(PossibleNodeType.ONT);
		nodeTypes.add(PossibleNodeType.MultiTechnologyAccess);
		nodeTypes.add(PossibleNodeType.XDSL_BOX);
		nodeTypes.add(PossibleNodeType.XDSL_SPLITTER);
		
		return nodeTypes;
	}
	
	private List<PossibleNodeType> getGenericTypes() {
		
		List<PossibleNodeType> nodeTypes = new ArrayList<>();
		
		nodeTypes.add(PossibleNodeType.MiscTraffic);
		nodeTypes.add(PossibleNodeType.Cloud);
		
		return nodeTypes;
	}
	
	private List<PossibleNodeType> getIpTypes() {
		
		List<PossibleNodeType> nodeTypes = new ArrayList<>();
		
		nodeTypes.add(PossibleNodeType.Router);
		nodeTypes.add(PossibleNodeType.EthernetSwitch);
		
		return nodeTypes;
		
	}
	
	private List<PossibleNodeType> getOspTypes() {
		
		List<PossibleNodeType> nodeTypes = new ArrayList<>();
		
		nodeTypes.add(PossibleNodeType.SpliceModule);
		
		return nodeTypes;
	}
	
	private List<PossibleNodeType> getRanTypes() {
		
		List<PossibleNodeType> nodeTypes = new ArrayList<>();
		
		nodeTypes.add(PossibleNodeType.BTS);
		nodeTypes.add(PossibleNodeType.BSC);
		nodeTypes.add(PossibleNodeType.NodeB);
		nodeTypes.add(PossibleNodeType.eNodeB);
		nodeTypes.add(PossibleNodeType.RNC);
		nodeTypes.add(PossibleNodeType.RanBs);
		nodeTypes.add(PossibleNodeType.SRanController);
		nodeTypes.add(PossibleNodeType.TRX);
		nodeTypes.add(PossibleNodeType.CELL);
		
		return nodeTypes;
	}
	
	private List<PossibleNodeType> getRanPassiveTypes() {
		
		List<PossibleNodeType> nodeTypes = new ArrayList<>();
		
		nodeTypes.add(PossibleNodeType.AntennaSupport);
		nodeTypes.add(PossibleNodeType.RadioAntenna);
		nodeTypes.add(PossibleNodeType.ThreeGCell);
		nodeTypes.add(PossibleNodeType.Repeater);
		nodeTypes.add(PossibleNodeType.Combiner);
		nodeTypes.add(PossibleNodeType.Splitter);
		nodeTypes.add(PossibleNodeType.TMA);
		nodeTypes.add(PossibleNodeType.TMB);
		nodeTypes.add(PossibleNodeType.Feeder);
		nodeTypes.add(PossibleNodeType.Jumper);
		nodeTypes.add(PossibleNodeType.AntennaArm);
		nodeTypes.add(PossibleNodeType.AntennaSideArm);
		
		return nodeTypes;
	}
	
	private List<PossibleNodeType> getTransportTypes() {
		
		List<PossibleNodeType> nodeTypes = new ArrayList<>();
		
		nodeTypes.add(PossibleNodeType.DXX);
		nodeTypes.add(PossibleNodeType.ATMSwitch);
		nodeTypes.add(PossibleNodeType.ADM);
		nodeTypes.add(PossibleNodeType.SmartExtension);
		nodeTypes.add(PossibleNodeType.IDU);
		nodeTypes.add(PossibleNodeType.WDM);
		
		return nodeTypes;
	}
	
	private List<PossibleNodeType> getTransportPassiveTypes() {
		
		List<PossibleNodeType> nodeTypes = new ArrayList<>();
		
		nodeTypes.add(PossibleNodeType.DDF);
		nodeTypes.add(PossibleNodeType.MWANTENNA);
		nodeTypes.add(PossibleNodeType.FIBER_DISTRIBUTION_FRAME);
		nodeTypes.add(PossibleNodeType.COPPER_DISTRIBUTION_FRAME);
		
		return nodeTypes;
	}
	
	private int resolveCabinetIndex(String nodeObjectId) {
		String hwIds[] = nodeObjectId.split("/");
		String cabinet = hwIds[1];
		String split[] = cabinet.split("c");
		String indexPart = split[1];
		int cabinetIndex = indexPart != null && !indexPart.isEmpty() ? Integer.parseInt(indexPart) : 0;
		
		return cabinetIndex;
	}
	
	private int resolveShelfIndex(String nodeObjectId) {
		String hwIds[] = nodeObjectId.split("/");
		String shelf = hwIds[2];
		String split[] = shelf.split("sh");
		String indexPart = split[1];
		int shelfIndex = indexPart != null && !indexPart.isEmpty() ? Integer.parseInt(indexPart) : 0;
		
		return shelfIndex;
	}
	
	private int resolveSlotIndex(String nodeObjectId) {
		String hwIds[] = nodeObjectId.split("/");
		String slot = hwIds[3];
		String split[] = slot.split("s");
		String indexPart = split[1];
		int slotIndex = indexPart != null && !indexPart.isEmpty() ? Integer.parseInt(indexPart) : 0;
		
		return slotIndex;
	}
	
	private int resolveSubSlotIndex(String nodeObjectId) {
		String hwIds[] = nodeObjectId.split("/");
		String subSlot = hwIds[4];
		String split[] = subSlot.split("sb");
		String indexPart = split[1];
		
		if(indexPart.contains("_")) {
			String slotIndex[] = indexPart.split("_");
		 return	slotIndex != null && slotIndex.length>0 ? Integer.parseInt(slotIndex[0]) : 0;

			
		}
		int subSlotIndex = indexPart != null && !indexPart.isEmpty() ? Integer.parseInt(indexPart) : 0;
		
		return subSlotIndex;
	}
	private boolean testCondition(Collection<ElementAdditionalInfo> infos, String uniqueTypeId, String uniqueId) {
		for (ElementAdditionalInfo info : infos)
		{
			String attribute = info.getAttribute();
			String value = info.getValue();
			if(attribute.equalsIgnoreCase(uniqueTypeId) && value.equalsIgnoreCase(uniqueId))
				return true;
		}
		return false;
	}
	}
