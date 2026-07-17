/*
 * package com.nettom.ace.ucmdb.domain.jasperreports;
 * 
 * 
 * 
 * import java.io.Serializable; import java.util.ArrayList; import
 * java.util.Collection; import java.util.HashMap; import java.util.LinkedList;
 * import java.util.List; import java.util.Map; import java.util.Set;
 * 
 * import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
 * 
 * 
 * 
 * public class NodeCommissioningReportModel implements Serializable {
 * 
 * private final static long serialVersionUID = -3777942672926043321L;
 * 
 * private String nodeId; private String objectId; private String name; private
 * String model; private String ip; private PossibleNodeType nodeType;
 * 
 * private String siteObjectId; private String siteName; private String
 * siteAddress; private CustomerServiceInfo customerServiceInfo;
 * 
 * private NetworkViewEditorData connectivityData;//showing the connectivity of
 * the equipment within the site
 * 
 * 
 * @toBeCompared private List<ShelfInfo> shelves;
 * 
 * @toBeCompared private List<ShelfInfo> decomissionedShelves;
 * 
 * @toBeCompared private Collection<BoardInfo> boards;
 * 
 * @toBeCompared private Collection<BoardInfo> decomissionedBoards;
 * 
 * @toBeCompared private Collection<TransceiverInfo> transceivers;
 * 
 * @toBeCompared private Collection<TransceiverInfo> decomissionedTransceivers;
 * 
 * @toBeCompared private Collection<TerminalIdInfo> terminalIds;
 * 
 * @toBeCompared private Collection<AdditionalInfo> bomAdditionalInfos;
 * 
 * @toBeCompared private Map<String, Collection<AdditionalInfo>>
 * additionalInfos;
 * 
 * @toBeCompared private Collection<LinkInfo> internalLinkInfos;
 * 
 * @toBeCompared private Collection<LinkInfo> transmissionLinkInfos;
 * 
 * @toBeCompared private Collection<DecomissionedLinkInfo>
 * decomissionedInternalLinkInfos = new ArrayList<DecomissionedLinkInfo>();
 * 
 * @toBeCompared private Collection<DecomissionedLinkInfo>
 * decomissionedTransmissionLinkInfos = new ArrayList<DecomissionedLinkInfo>();
 * 
 * @toBeCompared private Collection<CablingInfo> ddfCablingInfos;
 * 
 * @toBeCompared private Collection<CablingInfo> odfCablingInfos;
 * 
 * @toBeCompared private Collection<TrafficInfo> trafficInfos;
 * 
 * @toBeCompared private Collection<InterfaceInfo> interfaceConfigurations;
 * 
 * @toBeCompared private Collection<PortProtectionInfo>
 * portProtectionConfigurations;
 * 
 * @toBeCompared private Collection<PhysicalRingConfiguration>
 * physicalRingConfigurations;
 * 
 * @toBeCompared private Collection<LogicalRingConfiguration>
 * logicalRingConfigurations;
 * 
 * @toBeCompared private Collection<IpInfo> ipInfos;
 * 
 * @toBeCompared private Collection<VRFInfo> vrfInfos;
 * 
 * @toBeCompared private Collection<OspfInterfaceInfo> ospfInterfaceInfos;
 * 
 * @toBeCompared private Collection<VlanInfo> vlanIfos;
 * 
 * @toBeCompared private Collection<RouteMapInfo> routeMapInfos;
 * 
 * @toBeCompared private Collection<VRFConfiguration> vrfConfigs;
 * 
 * @toBeCompared private Collection<StaticRoutingProtocol>
 * staticRoutingProtocols;
 * 
 * @toBeCompared private Collection<HsrpVrrpInfo> hsrpInfos;
 * 
 * @toBeCompared private Collection<HsrpVrrpInfo> vrrpInfos;
 * 
 * @toBeCompared private Collection<OspfProcessInfo> ospfProcessInfos;
 * 
 * @toBeCompared private Collection<BgpAndFamilyInfo> bgpAndFamilyInfos;
 * 
 * @toBeCompared private Collection<MplsConfigurationInfo>
 * mplsConfigurationInfos;
 * 
 * @toBeCompared private Collection<IsisInterfaceConfigurationInfo>
 * isisInterfaceConfigurationInfos;
 * 
 * @toBeCompared private Collection<IsisProcessInfo> isisProcessInfos = new
 * ArrayList<IsisProcessInfo>(); private Collection<StaticRoutingInfo>
 * staticRoutingInfos; private Collection<VpnRouterInstanceInfo>
 * vpnRouterInstanceInfos;
 * 
 * @toBeCompared private Collection<QosCirInfo> qosCirInfos;
 * 
 * @toBeCompared private Collection<InterfaceAssociationInfo>
 * interfaceAssociationInfos;
 * 
 * @toBeCompared private Collection<MplsInterfaceConfigurationInfo>
 * mplsInterfaceConfigurationInfos;
 * 
 * @toBeCompared private Collection<QosConfigurationInfo> qosConfigurationInfos;
 * 
 * @toBeCompared private Collection<QosConfigurationInfo>
 * physicalInterfaceQosConfigurationInfos = new
 * ArrayList<QosConfigurationInfo>();
 * 
 * @toBeCompared private Collection<QosConfigurationInfo>
 * logicalInterfaceQosConfigurationInfos = new
 * ArrayList<QosConfigurationInfo>();
 * 
 * @toBeCompared private Collection<QosConfigurationInfo>
 * subInterfaceQosConfigurationInfos = new ArrayList<QosConfigurationInfo>();
 * 
 * @toBeCompared private ManufacturerValue manufacturer;
 * 
 * @toBeCompared private boolean generateVplsReport = true;
 * 
 * @toBeCompared private boolean generateVplsCommonAttributes = true;
 * 
 * @toBeCompared private boolean generateUnicastReport = true;
 * 
 * @toBeCompared private boolean generateUnicastCommonAttributes = true;
 * 
 * @toBeCompared private List<NeighborRecordInfo> neighborRecordsInfo = new
 * ArrayList<NeighborRecordInfo>();
 * 
 * @toBeCompared private List<BGPRouteReflectorRecordInfo>
 * bgpRouteReflectorRecordsInfo = new ArrayList<BGPRouteReflectorRecordInfo>();
 * 
 * @toBeCompared private List<AccessListInfo> accessListInfo = new
 * ArrayList<AccessListInfo>();
 * 
 * @toBeCompared private List<AdvancedAccessListInfo> advancedAccessListInfos =
 * new ArrayList<AdvancedAccessListInfo>();
 * 
 * @toBeCompared private List<AccessListAttributes> accessListAttributes = new
 * ArrayList<AccessListAttributes>();
 * 
 * @toBeCompared private List<AccessListAttributes> standardAccessListAttributes
 * = new ArrayList<AccessListAttributes>();
 * 
 * @toBeCompared private List<LambdaRouteInfo> lambdaRouteInfo = new
 * ArrayList<LambdaRouteInfo>();
 * 
 * @toBeCompared private String clusterId;
 * 
 * @toBeCompared private String reflectorLoopback0;
 * 
 * @toBeCompared private List<SignalFlowInfo> signalFlowInfos;
 * 
 * @toBeCompared private List<LambdaServiceInfo> lambdaServiceInfos;
 * 
 * @toBeCompared private List<MwConfiguartionInfo> mwConfiguartionInfos;
 * 
 * @toBeCompared private Collection<LogicalViewData> customViewsData = new
 * ArrayList<LogicalViewData>();
 * 
 * @toBeCompared private List<L2VpnKompellaInfos> l2VpnKompellaInfos;
 * 
 * @toBeCompared private List<L2VpnMartiniInfos> l2VpnMartiniInfos;
 * 
 * @toBeCompared private List<ProvisioningControllerInfo>
 * provisioningControllerInfos;
 * 
 * @toBeCompared private List<ProvisioningIpVlanInfo> provisioningIpVlanInfos;
 * 
 * @toBeCompared private List<ProvisioningIpClockInfo> provisioningIpClockInfos;
 * 
 * @toBeCompared private List<ProvisioningRouteAggregationInfo>
 * provisioningRouteAggregationInfos;
 * 
 * @toBeCompared private List<ProvisioningRouteInfo> _2GRoutes;
 * 
 * @toBeCompared private List<ProvisioningRouteInfo> _3GRoutes;
 * 
 * @toBeCompared private String routeMapsScript;
 * 
 * @toBeCompared private Collection<RouteMapProcessInfo> routeMapProcessInfos;
 * 
 * @toBeCompared private List<BoardCaptionInfo> boardCaptionInfos = new
 * ArrayList<NodeCommissioningReportModel.BoardCaptionInfo>();
 * 
 * @toBeCompared private List<ELineInfo> eLineInfos = new
 * ArrayList<NodeCommissioningReportModel.ELineInfo>();
 * 
 * @toBeCompared private List<DecomissionedL3LinkInfo> decomissionedL3LinkInfos
 * = new ArrayList<DecomissionedL3LinkInfo>();
 * 
 * @toBeCompared private List<DecomissionedInterfaceInfo>
 * decomissionedInterfaceInfos = new ArrayList<DecomissionedInterfaceInfo>();
 * 
 * @toBeCompared private List<DecomissionedSubinterfaceInfo>
 * decomissionedSubinterfaceInfos = new
 * ArrayList<DecomissionedSubinterfaceInfo>();
 * 
 * @toBeCompared private HashMap<String, List<FreeCommandInfo>>
 * tunnelMplsAdditionalInfo = new HashMap<String, List<FreeCommandInfo>>();
 * 
 * public NodeCommissioningReportModel() {
 * 
 * }
 * 
 * public NodeCommissioningReportModel(String nodeId, String nodeObjectId,
 * String nodeName, String nodeModel, String ip, String siteObjectId, String
 * siteName, String siteAddress, List<ShelfInfo> shelves, Collection<BoardInfo>
 * boards, Collection<TransceiverInfo> transceivers, Collection<TerminalIdInfo>
 * terminalIds, Collection<AdditionalInfo> additionalInfos,
 * Collection<PortProtectionInfo> portProtectionConfigurations,
 * Collection<HsrpVrrpInfo> hsrpInfos, Collection<HsrpVrrpInfo> vrrpInfos,
 * List<SignalFlowInfo> signalFlowInfos, List<L2VpnKompellaInfos>
 * l2VpnKompellaInfos, List<L2VpnMartiniInfos>
 * l2VpnMartiniInfos,CustomerServiceInfo customerServiceInfo) { super();
 * this.nodeId = nodeId; this.objectId = nodeObjectId; this.name = nodeName;
 * this.model = nodeModel; this.ip = ip; this.siteObjectId = siteObjectId;
 * this.siteName = siteName; this.siteAddress = siteAddress; this.shelves =
 * shelves; this.boards = boards; this.transceivers = transceivers;
 * this.terminalIds = terminalIds; this.bomAdditionalInfos = additionalInfos;
 * this.setPortProtectionConfigurations(portProtectionConfigurations);
 * this.hsrpInfos = hsrpInfos; this.vrrpInfos = vrrpInfos; this.signalFlowInfos
 * = signalFlowInfos; this.l2VpnMartiniInfos = l2VpnMartiniInfos;
 * this.l2VpnKompellaInfos = l2VpnKompellaInfos; this.customerServiceInfo =
 * customerServiceInfo; }
 * 
 * public String getNodeId() { return nodeId; }
 * 
 * public void setNodeId(String nodeId) { this.nodeId = nodeId; }
 * 
 * public PossibleNodeType getNodeType() { return nodeType; }
 * 
 * public void setNodeType(PossibleNodeType nodeType) { this.nodeType =
 * nodeType; }
 * 
 * public String getIp() { return ip; }
 * 
 * public void setIp(String ip) { this.ip = ip; }
 * 
 * public String getSiteObjectId() { return siteObjectId; }
 * 
 * public void setSiteObjectId(String siteObjectId) { this.siteObjectId =
 * siteObjectId; }
 * 
 * public String getSiteName() { return siteName; }
 * 
 * public void setSiteName(String siteName) { this.siteName = siteName; }
 * 
 * public String getSiteAddress() { return siteAddress; }
 * 
 * public void setSiteAddress(String siteAddress) { this.siteAddress =
 * siteAddress; }
 * 
 * public String getObjectId() { return objectId; }
 * 
 * public void setObjectId(String objectId) { this.objectId = objectId; }
 * 
 * public String getName() { return name; }
 * 
 * public void setName(String name) { this.name = name; }
 * 
 * public String getModel() { return model; }
 * 
 * public void setModel(String model) { this.model = model; }
 * 
 * public NetworkViewEditorData getConnectivityData() { return connectivityData;
 * }
 * 
 * public void setConnectivityData(NetworkViewEditorData connectivityData) {
 * this.connectivityData = connectivityData; }
 * 
 * public List<ShelfInfo> getShelves() { if(shelves != null) return shelves;
 * return new ArrayList<NodeCommissioningReportModel.ShelfInfo>(); }
 * 
 * public void setShelves(List<ShelfInfo> shelves) { this.shelves = shelves; }
 * 
 * public List<ShelfInfo> getDecomissionedShelves() { return
 * decomissionedShelves; }
 * 
 * public void setDecomissionedShelves(List<ShelfInfo> decomissionedShelves) {
 * this.decomissionedShelves = decomissionedShelves; }
 * 
 * public Collection<BoardInfo> getDecomissionedBoards() { return
 * decomissionedBoards; }
 * 
 * public void setDecomissionedBoards(Collection<BoardInfo> decomissionedBoards)
 * { this.decomissionedBoards = decomissionedBoards; }
 * 
 * public Collection<TransceiverInfo> getDecomissionedTransceivers() { return
 * decomissionedTransceivers; }
 * 
 * public void setDecomissionedTransceivers(Collection<TransceiverInfo>
 * decomissionedTransceivers) { this.decomissionedTransceivers =
 * decomissionedTransceivers; }
 * 
 * public Collection<BoardInfo> getBoards() { if(boards != null) return boards;
 * return new ArrayList<BoardInfo>(); }
 * 
 * public void setBoards(Collection<BoardInfo> boards) { this.boards = boards; }
 * 
 * public Collection<TransceiverInfo> getTransceivers() { if(transceivers !=
 * null) return transceivers; return new ArrayList<TransceiverInfo>(); }
 * 
 * public void setTransceivers(Collection<TransceiverInfo> transceivers) {
 * this.transceivers = transceivers; }
 * 
 * public Collection<TerminalIdInfo> getTerminalIds() { if(terminalIds != null)
 * return terminalIds; return new
 * ArrayList<NodeCommissioningReportModel.TerminalIdInfo>(); }
 * 
 * public void setTerminalIds(Collection<TerminalIdInfo> terminalIds) {
 * this.terminalIds = terminalIds; }
 * 
 * public Map<String, Collection<AdditionalInfo>> getAdditionalInfos() { return
 * additionalInfos; }
 * 
 * public void setAdditionalInfos(Map<String, Collection<AdditionalInfo>>
 * additionalInfos) { this.additionalInfos = additionalInfos; }
 * 
 * public Collection<LinkInfo> getInternalLinkInfos() { if(internalLinkInfos !=
 * null) return internalLinkInfos; return new ArrayList<LinkInfo>(); }
 * 
 * public void setInternalLinkInfos(Collection<LinkInfo> internalLinkInfos) {
 * this.internalLinkInfos = internalLinkInfos; }
 * 
 * public Collection<LinkInfo> getTransmissionLinkInfos() {
 * if(transmissionLinkInfos != null) return transmissionLinkInfos; return new
 * ArrayList<LinkInfo>(); }
 * 
 * public void setTransmissionLinkInfos(Collection<LinkInfo>
 * transmissionLinkInfos) { this.transmissionLinkInfos = transmissionLinkInfos;
 * }
 * 
 * public Collection<DecomissionedLinkInfo> getDecomissionedInternalLinkInfos()
 * { if(decomissionedInterfaceInfos != null) return
 * decomissionedInternalLinkInfos; return new
 * ArrayList<DecomissionedLinkInfo>(); }
 * 
 * public void
 * setDecomissionedInternalLinkInfos(Collection<DecomissionedLinkInfo>
 * decomissionedInternalLinkInfos) { this.decomissionedInternalLinkInfos =
 * decomissionedInternalLinkInfos; }
 * 
 * public Collection<DecomissionedLinkInfo>
 * getDecomissionedTransmissionLinkInfos() { return
 * decomissionedTransmissionLinkInfos; }
 * 
 * public void
 * setDecomissionedTransmissionLinkInfos(Collection<DecomissionedLinkInfo>
 * decomissionedTransmissionLinkInfos) { this.decomissionedTransmissionLinkInfos
 * = decomissionedTransmissionLinkInfos; }
 * 
 * public Collection<CablingInfo> getDdfCablingInfos() { if(ddfCablingInfos !=
 * null) return ddfCablingInfos; return new
 * ArrayList<NodeCommissioningReportModel.CablingInfo>(); }
 * 
 * public void setDdfCablingInfos(Collection<CablingInfo> ddfCablingInfos) {
 * this.ddfCablingInfos = ddfCablingInfos; }
 * 
 * public Collection<CablingInfo> getOdfCablingInfos() { if(odfCablingInfos !=
 * null) return odfCablingInfos; return new
 * ArrayList<NodeCommissioningReportModel.CablingInfo>(); }
 * 
 * public void setOdfCablingInfos(Collection<CablingInfo> odfCablingInfos) {
 * this.odfCablingInfos = odfCablingInfos; }
 * 
 * public Collection<TrafficInfo> getTrafficInfos() { return trafficInfos; }
 * 
 * public void setTrafficInfos(Collection<TrafficInfo> trafficInfos) {
 * this.trafficInfos = trafficInfos; }
 * 
 * public Collection<IpInfo> getIpInfos() { return ipInfos; }
 * 
 * public void setIpInfos(Collection<IpInfo> ipInfos) { this.ipInfos = ipInfos;
 * }
 * 
 * public Collection<VRFInfo> getVrfInfos() { return vrfInfos; }
 * 
 * public void setVrfInfos(Collection<VRFInfo> vrfInfos) { this.vrfInfos =
 * vrfInfos; }
 * 
 * public Collection<VlanInfo> getVlanIfos() { return vlanIfos; }
 * 
 * public void setVlanIfos(Collection<VlanInfo> vlanIfos) { this.vlanIfos =
 * vlanIfos; }
 * 
 * public Collection<RouteMapInfo> getRouteMapInfos() { return routeMapInfos; }
 * 
 * public void setRouteMapInfos(Collection<RouteMapInfo> routeMapInfos) {
 * this.routeMapInfos = routeMapInfos; }
 * 
 * public Collection<InterfaceInfo> getInterfaceConfigurations() { return
 * interfaceConfigurations; }
 * 
 * public void setInterfaceConfigurations(Collection<InterfaceInfo>
 * interfaceConfigurations) { this.interfaceConfigurations =
 * interfaceConfigurations; }
 * 
 * public Collection<AdditionalInfo> getBomAdditionalInfos() {
 * if(bomAdditionalInfos != null) return bomAdditionalInfos; return new
 * ArrayList<AdditionalInfo>(); }
 * 
 * public void setBomAdditionalInfos(Collection<AdditionalInfo>
 * bomAdditionalInfos) { this.bomAdditionalInfos = bomAdditionalInfos; }
 * 
 * public Collection<VRFConfiguration> getVrfConfigs() { return vrfConfigs; }
 * 
 * public void setVrfConfigs(Collection<VRFConfiguration> vrfConfigs) {
 * this.vrfConfigs = vrfConfigs; }
 * 
 * public Collection<PortProtectionInfo> getPortProtectionConfigurations() {
 * return portProtectionConfigurations; }
 * 
 * public void setPortProtectionConfigurations(Collection<PortProtectionInfo>
 * portProtectionConfigurations) { this.portProtectionConfigurations =
 * portProtectionConfigurations; }
 * 
 * public Collection<StaticRoutingProtocol> getStaticRoutingProtocols() { return
 * staticRoutingProtocols; }
 * 
 * public void setStaticRoutingProtocols(Collection<StaticRoutingProtocol>
 * staticRoutingProtocols) { this.staticRoutingProtocols =
 * staticRoutingProtocols; }
 * 
 * public Collection<OspfEntries> getOspfRecords() { return ospfRecords; }
 * 
 * public void setOspfRecords(Collection<OspfEntries> ospfRecords) {
 * this.ospfRecords = ospfRecords; }
 * 
 * 
 * public String getRouteMapsScript() { return routeMapsScript; }
 * 
 * public void setRouteMapsScript(String routeMapsScript) { this.routeMapsScript
 * = routeMapsScript; }
 * 
 * public Collection<RouteMapProcessInfo> getRouteMapProcessInfos() { return
 * routeMapProcessInfos; }
 * 
 * public void setRouteMapProcessInfos(Collection<RouteMapProcessInfo>
 * routeMapProcessInfos) { this.routeMapProcessInfos = routeMapProcessInfos; }
 * 
 * public Collection<HsrpVrrpInfo> getHsrpInfos() { return hsrpInfos; }
 * 
 * public void setHsrpInfos(Collection<HsrpVrrpInfo> hsrpInfos) { this.hsrpInfos
 * = hsrpInfos; }
 * 
 * public Collection<HsrpVrrpInfo> getVrrpInfos() { return vrrpInfos; }
 * 
 * public void setVrrpInfos(Collection<HsrpVrrpInfo> vrrpInfos) { this.vrrpInfos
 * = vrrpInfos; }
 * 
 * public ManufacturerValue getManufacturer() { return manufacturer; }
 * 
 * public void setManufacturer(ManufacturerValue manufacturer) {
 * this.manufacturer = manufacturer; }
 * 
 * public void setQosConfigurationInfos(Collection<QosConfigurationInfo>
 * qosConfigurationInfos) { this.qosConfigurationInfos = qosConfigurationInfos;
 * }
 * 
 * public Collection<QosConfigurationInfo> getQosConfigurationInfos() { return
 * qosConfigurationInfos; }
 * 
 * public <T extends QosConfigurationInfo> Collection<T>
 * getQosConfigurationInfos(Class<T> clazz) { List<T> res = new ArrayList<T>();
 * for (QosConfigurationInfo configurationInfo : getQosConfigurationInfos()) {
 * if(configurationInfo.getClass().equals(clazz)) res.add((T)
 * configurationInfo); } return res; }
 * 
 * public <T extends QosConfigurationInfo> Collection<T>
 * getAllInterfaceQosConfigurationInfos(Class<T> clazz) { List<T> res = new
 * ArrayList<T>(); Collection<QosConfigurationInfo> all = new
 * ArrayList<QosConfigurationInfo>();
 * all.addAll(getPhysicalInterfaceQosConfigurationInfos());
 * all.addAll(getLogicalInterfaceQosConfigurationInfos());
 * all.addAll(getSubInterfaceQosConfigurationInfos()); for (QosConfigurationInfo
 * configurationInfo : all) { if(configurationInfo.getClass().equals(clazz))
 * res.add((T) configurationInfo); } return res; }
 * 
 * public <T extends QosConfigurationInfo> Collection<T>
 * getPhysicalInterfaceQosConfigurationInfos(Class<T> clazz) { List<T> res = new
 * ArrayList<T>(); for (QosConfigurationInfo configurationInfo :
 * getPhysicalInterfaceQosConfigurationInfos()) {
 * if(configurationInfo.getClass().equals(clazz)) res.add((T)
 * configurationInfo); } return res; }
 * 
 * public <T extends QosConfigurationInfo> Collection<T>
 * getLogicalInterfaceQosConfigurationInfos(Class<T> clazz) { List<T> res = new
 * ArrayList<T>(); for (QosConfigurationInfo configurationInfo :
 * getLogicalInterfaceQosConfigurationInfos()) {
 * if(configurationInfo.getClass().equals(clazz)) res.add((T)
 * configurationInfo); } return res; }
 * 
 * public <T extends QosConfigurationInfo> Collection<T>
 * getSubInterfaceQosConfigurationInfos(Class<T> clazz) { List<T> res = new
 * ArrayList<T>(); for (QosConfigurationInfo configurationInfo :
 * getSubInterfaceQosConfigurationInfos()) {
 * if(configurationInfo.getClass().equals(clazz)) res.add((T)
 * configurationInfo); } return res; }
 * 
 * public Collection<QosConfigurationInfo>
 * getPhysicalInterfaceQosConfigurationInfos() { return
 * physicalInterfaceQosConfigurationInfos; }
 * 
 * public void
 * setPhysicalInterfaceQosConfigurationInfos(Collection<QosConfigurationInfo>
 * physicalInterfaceQosConfigurationInfos) {
 * this.physicalInterfaceQosConfigurationInfos =
 * physicalInterfaceQosConfigurationInfos; }
 * 
 * public Collection<QosConfigurationInfo>
 * getLogicalInterfaceQosConfigurationInfos() { return
 * logicalInterfaceQosConfigurationInfos; }
 * 
 * public void
 * setLogicalInterfaceQosConfigurationInfos(Collection<QosConfigurationInfo>
 * logicalInterfaceQosConfigurationInfos) {
 * this.logicalInterfaceQosConfigurationInfos =
 * logicalInterfaceQosConfigurationInfos; }
 * 
 * public Collection<QosConfigurationInfo>
 * getSubInterfaceQosConfigurationInfos() { return
 * subInterfaceQosConfigurationInfos; }
 * 
 * public void
 * setSubInterfaceQosConfigurationInfos(Collection<QosConfigurationInfo>
 * subInterfaceQosConfigurationInfos) { this.subInterfaceQosConfigurationInfos =
 * subInterfaceQosConfigurationInfos; }
 * 
 * public Collection<OspfProcessInfo> getOspfProcessInfo() { return
 * ospfProcessInfos; }
 * 
 * public void setOspfProcessInfo(Collection<OspfProcessInfo> ospfProcessInfos)
 * { this.ospfProcessInfos = ospfProcessInfos; }
 * 
 * public Collection<BgpAndFamilyInfo> getBgpAndFamilyInfo() { return
 * bgpAndFamilyInfos; }
 * 
 * public void setBgpAndFamilyInfo(Collection<BgpAndFamilyInfo>
 * bgpAndFamilyInfos) { this.bgpAndFamilyInfos = bgpAndFamilyInfos; }
 * 
 * public Collection<MplsConfigurationInfo> getMplsConfigurationInfo() { return
 * mplsConfigurationInfos; }
 * 
 * public void setMplsConfigurationInfo(Collection<MplsConfigurationInfo>
 * mplsConfigurationInfos) { this.mplsConfigurationInfos =
 * mplsConfigurationInfos; }
 * 
 * public Collection<OspfInterfaceInfo> getOspfInterfaceInfos() { return
 * ospfInterfaceInfos; }
 * 
 * public void setOspfInterfaceInfos(Collection<OspfInterfaceInfo>
 * ospfInterfaceInfos) { this.ospfInterfaceInfos = ospfInterfaceInfos; }
 * 
 * public Collection<IsisInterfaceConfigurationInfo>
 * getIsisInterfaceConfigurationInfos() { return
 * isisInterfaceConfigurationInfos; }
 * 
 * public void
 * setIsisInterfaceConfigurationInfos(Collection<IsisInterfaceConfigurationInfo>
 * isisInterfaceConfigurationInfos) { this.isisInterfaceConfigurationInfos =
 * isisInterfaceConfigurationInfos; }
 * 
 * public Collection<IsisProcessInfo> getIsisProcessInfos() { return
 * isisProcessInfos; }
 * 
 * public void setIsisProcessInfos(Collection<IsisProcessInfo> isisProcessInfos)
 * { this.isisProcessInfos = isisProcessInfos; }
 * 
 * public Collection<StaticRoutingInfo> getStaticRoutingInfos() { return
 * staticRoutingInfos; }
 * 
 * public void setStaticRoutingInfos(Collection<StaticRoutingInfo>
 * staticRoutingInfos) { this.staticRoutingInfos = staticRoutingInfos; }
 * 
 * public Collection<VpnRouterInstanceInfo> getVpnRouterInstanceInfos() { return
 * this.vpnRouterInstanceInfos; }
 * 
 * public void setVpnRouterInstanceInfos(Collection<VpnRouterInstanceInfo>
 * vpnRouterInstanceInfos) { this.vpnRouterInstanceInfos =
 * vpnRouterInstanceInfos; }
 * 
 * public Collection<QosCirInfo> getQosCirInfos() { return qosCirInfos; }
 * 
 * public void setQosCirInfos(Collection<QosCirInfo> qosCirInfos) {
 * this.qosCirInfos = qosCirInfos; }
 * 
 * public List<NeighborRecordInfo> getNeighborRecordsInfo() { return
 * neighborRecordsInfo; }
 * 
 * public void setNeighborRecordsInfo(List<NeighborRecordInfo>
 * neighborRecordsInfo) { this.neighborRecordsInfo = neighborRecordsInfo; }
 * 
 * public List<BGPRouteReflectorRecordInfo> getBgpRouteReflectorRecordsInfo() {
 * return bgpRouteReflectorRecordsInfo; }
 * 
 * public void setBgpRouteReflectorRecordsInfo(List<BGPRouteReflectorRecordInfo>
 * bgpRouteReflectorRecordsInfo) { this.bgpRouteReflectorRecordsInfo =
 * bgpRouteReflectorRecordsInfo; }
 * 
 * public List<AccessListInfo> getAccessListInfo() { return accessListInfo; }
 * 
 * public void setAccessListInfo(List<AccessListInfo> accessListInfo) {
 * this.accessListInfo = accessListInfo; }
 * 
 * public List<AdvancedAccessListInfo> getAdvancedAccessListInfos() { return
 * advancedAccessListInfos; }
 * 
 * public void setAdvancedAccessListInfos(List<AdvancedAccessListInfo>
 * advancedAccessListInfos) { this.advancedAccessListInfos =
 * advancedAccessListInfos; }
 * 
 * public List<AccessListAttributes> getAccessListAttributes() { return
 * accessListAttributes; }
 * 
 * public void setAccessListAttributes(List<AccessListAttributes>
 * accessListAttributes) { this.accessListAttributes = accessListAttributes; }
 * 
 * public List<LambdaRouteInfo> getLambdaRouteInfo() { return lambdaRouteInfo; }
 * 
 * public void setLambdaRouteInfo(List<LambdaRouteInfo> lambdaRouteInfo) {
 * this.lambdaRouteInfo = lambdaRouteInfo; }
 * 
 * public String getClusterId() { return clusterId; }
 * 
 * public void setClusterId(String clusterId) { this.clusterId = clusterId; }
 * 
 * public String getReflectorLoopback0() { return reflectorLoopback0; }
 * 
 * public void setReflectorLoopback0(String reflectorLoopback0) {
 * this.reflectorLoopback0 = reflectorLoopback0; }
 * 
 * public List<BoardCaptionInfo> getBoardCaptionInfos() { return
 * boardCaptionInfos; }
 * 
 * public void setBoardCaptionInfos(List<BoardCaptionInfo> boardCaptionInfos) {
 * this.boardCaptionInfos = boardCaptionInfos; }
 * 
 * public List<ProvisioningControllerInfo> getProvisioningControllerInfos() {
 * return provisioningControllerInfos; }
 * 
 * public void setProvisioningControllerInfos(List<ProvisioningControllerInfo>
 * provisioningControllerInfos) { this.provisioningControllerInfos =
 * provisioningControllerInfos; }
 * 
 * public List<ProvisioningIpVlanInfo> getProvisioningIpVlanInfos() { return
 * provisioningIpVlanInfos; }
 * 
 * public void setProvisioningIpVlanInfos(List<ProvisioningIpVlanInfo>
 * provisioningIpVlanInfos) { this.provisioningIpVlanInfos =
 * provisioningIpVlanInfos; }
 * 
 * public List<ProvisioningIpClockInfo> getProvisioningIpClockInfos() { return
 * provisioningIpClockInfos; }
 * 
 * public void setProvisioningIpClockInfos(List<ProvisioningIpClockInfo>
 * provisioningIpClockInfos) { this.provisioningIpClockInfos =
 * provisioningIpClockInfos; }
 * 
 * public List<ProvisioningRouteAggregationInfo>
 * getProvisioningRouteAggregationInfos() { return
 * provisioningRouteAggregationInfos; }
 * 
 * public void
 * setProvisioningRouteAggregationInfos(List<ProvisioningRouteAggregationInfo>
 * provisioningRouteAggregationInfos) { this.provisioningRouteAggregationInfos =
 * provisioningRouteAggregationInfos; }
 * 
 * public List<ProvisioningRouteInfo> get_2GRoutes() { return _2GRoutes; }
 * 
 * public void set_2GRoutes(List<ProvisioningRouteInfo> _2gRoutes) { _2GRoutes =
 * _2gRoutes; }
 * 
 * public List<ProvisioningRouteInfo> get_3GRoutes() { return _3GRoutes; }
 * 
 * public void set_3GRoutes(List<ProvisioningRouteInfo> _3gRoutes) { _3GRoutes =
 * _3gRoutes; }
 * 
 * public List<AccessListAttributes> getStandardAccessListAttributes() { return
 * standardAccessListAttributes; }
 * 
 * public void setStandardAccessListAttributes(List<AccessListAttributes>
 * standardAccessListAttributes) { this.standardAccessListAttributes =
 * standardAccessListAttributes; }
 * 
 * public class ShelfInfo implements Serializable,Comparable<ShelfInfo> {
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = -7705694522384066000L;
 * 
 * @toBeCompared(isKey=true) private String shelfType;
 * 
 * @toBeCompared(isKey=true) private Integer ruIndex;
 * 
 * @toBeCompared(isKey=true) private Integer index;
 * 
 * @toBeCompared(isKey=true) private Integer cabinetIndex;
 * 
 * @toBeCompared(isKey=true) private Integer numberOfCabinets;
 * 
 * public ShelfInfo(String shelfType, Integer ruIndex, Integer index, Integer
 * cabinetIndex, Integer numberOfCabinets) { super(); this.shelfType =
 * shelfType; this.ruIndex = ruIndex; this.index = index; this.cabinetIndex =
 * cabinetIndex; this.numberOfCabinets = numberOfCabinets; }
 * 
 * public String getShelfType() { return shelfType; }
 * 
 * public void setShelfType(String shelfType) { this.shelfType = shelfType; }
 * 
 * public Integer getRuIndex() { return ruIndex; }
 * 
 * public void setRuIndex(Integer ruIndex) { this.ruIndex = ruIndex; }
 * 
 * public Integer getIndex() { return index; }
 * 
 * public void setIndex(Integer index) { this.index = index; }
 * 
 * public Integer getCabinetIndex() { return cabinetIndex; }
 * 
 * public void setCabinetIndex(Integer cabinetIndex) { this.cabinetIndex =
 * cabinetIndex; }
 * 
 * @Override public int compareTo(ShelfInfo o) { if(o == null) return 1; else
 * if(index == null) return -1; else return index.compareTo(o.index); }
 * 
 * public Integer getNumberOfCabinets() { return numberOfCabinets; }
 * 
 * public void setNumberOfCabinets(Integer numberOfCabinets) {
 * this.numberOfCabinets = numberOfCabinets; } }
 * 
 * public class RouteMapProcessInfo implements Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = 5207267352801789896L;
 * 
 * @toBeCompared(isKey=true) private String name;
 * 
 * @toBeCompared private String action;
 * 
 * @toBeCompared private String sequence;
 * 
 * @toBeCompared private List<Attribute> commandInfos;
 * 
 * public RouteMapProcessInfo() {
 * 
 * }
 * 
 * public String getName() { return name; }
 * 
 * public void setName(String name) { this.name = name; }
 * 
 * public String getAction() { return action; }
 * 
 * public void setAction(String action) { this.action = action; }
 * 
 * public String getSequence() { return sequence; }
 * 
 * public void setSequence(String sequence) { this.sequence = sequence; }
 * 
 * public List<Attribute> getCommandInfos() { return commandInfos; }
 * 
 * public void setCommandInfos(List<Attribute> commandInfos) { this.commandInfos
 * = commandInfos; }
 * 
 * }
 * 
 * public class TerminalIdInfo implements Serializable {
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = 3631269381154344192L;
 * 
 * @toBeCompared(isKey = true) private Integer slot;
 * 
 * @toBeCompared(isKey = true) private String terminalId;
 * 
 * @toBeCompared(isKey = true) private String farEndId;
 * 
 * public TerminalIdInfo(Integer slotIndex, String terminalId, String farEndId)
 * { super(); this.slot = slotIndex; this.terminalId = terminalId; this.farEndId
 * = farEndId; }
 * 
 * public Integer getSlot() { return slot; }
 * 
 * public void setSlot(Integer slotIndex) { this.slot = slotIndex; }
 * 
 * public String getTerminalId() { return terminalId; }
 * 
 * public void setTerminalId(String terminalId) { this.terminalId = terminalId;
 * }
 * 
 * public String getFarEndId() { return farEndId; }
 * 
 * public void setFarEndId(String farEndId) { this.farEndId = farEndId; } }
 * 
 * public class CablingInfo implements Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = -3475316749975403711L;
 * 
 * @toBeCompared(isKey = true) private String nodeInterface;
 * 
 * @toBeCompared(isKey = true) private String cabinet;
 * 
 * @toBeCompared(isKey = true) private String port;
 * 
 * public CablingInfo(String localInterface, String cabinet, String port) {
 * super(); this.nodeInterface = localInterface; this.cabinet = cabinet;
 * this.port = port; }
 * 
 * public String getNodeInterface() { return nodeInterface; }
 * 
 * public void setNodeInterface(String nodeInterface) { this.nodeInterface =
 * nodeInterface; }
 * 
 * public String getCabinet() { return cabinet; }
 * 
 * public void setCabinet(String cabinet) { this.cabinet = cabinet; }
 * 
 * public String getPort() { return port; }
 * 
 * public void setPort(String port) { this.port = port; } }
 * 
 * public class TrafficInfo implements Serializable {
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = 8919091446789548096L;
 * 
 * @toBeCompared(isKey = true) private String inInterface;
 * 
 * @toBeCompared(isKey = true) private String circuitName;
 * 
 * @toBeCompared(isKey = true) private String circuitType;
 * 
 * @toBeCompared(isKey = true) private Float load;
 * 
 * @toBeCompared(isKey = true) private String transmissionMode;
 * 
 * public TrafficInfo(String inInterface, String circuitName, String
 * circuitType, Float load, String transmissionMode) { super(); this.inInterface
 * = inInterface; this.circuitName = circuitName; this.circuitType =
 * circuitType; this.load = load; this.transmissionMode = transmissionMode; }
 * 
 * public String getInInterface() { return inInterface; }
 * 
 * public void setInInterface(String inInterface) { this.inInterface =
 * inInterface; }
 * 
 * public String getCircuitName() { return circuitName; }
 * 
 * public void setCircuitName(String circuitName) { this.circuitName =
 * circuitName; }
 * 
 * public String getCircuitType() { return circuitType; }
 * 
 * public void setCircuitType(String circuitType) { this.circuitType =
 * circuitType; }
 * 
 * public Float getLoad() { return load; }
 * 
 * public void setLoad(Float load) { this.load = load; }
 * 
 * public String getTransmissionMode() { return transmissionMode; }
 * 
 * public void setTransmissionMode(String transmissionMode) {
 * this.transmissionMode = transmissionMode; } }
 * 
 * public class IpInfo implements Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = 5816484558020714030L;
 * 
 * @toBeCompared(isKey = true) private String nodeInterface;
 * 
 * @toBeCompared private String ipAddress;
 * 
 * @toBeCompared private String subnetMask;
 * 
 * @toBeCompared private String gateway;
 * 
 * public IpInfo(String nodeInterface, String ipAddress, String subnetMask,
 * String gateway) { super(); this.nodeInterface = nodeInterface; this.ipAddress
 * = ipAddress; this.subnetMask = subnetMask; this.gateway = gateway; }
 * 
 * public String getNodeInterface() { return nodeInterface; }
 * 
 * public void setNodeInterface(String nodeInterface) { this.nodeInterface =
 * nodeInterface; }
 * 
 * public String getIpAddress() { return ipAddress; }
 * 
 * public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }
 * 
 * public String getSubnetMask() { return subnetMask; }
 * 
 * public void setSubnetMask(String subnetMask) { this.subnetMask = subnetMask;
 * }
 * 
 * public String getGateway() { return gateway; }
 * 
 * public void setGateway(String gateway) { this.gateway = gateway; } }
 * 
 * public class VlanInfo implements Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = 1534717810155075248L;
 * 
 * @toBeCompared(isKey = true) private String vlanInterface;
 * 
 * @toBeCompared(isKey = true) private String vlanId;
 * 
 * @toBeCompared(isKey = true) private String mode;// trunk or access
 * 
 * public VlanInfo(String vlanInterface, String vlanId, String mode) { super();
 * this.vlanInterface = vlanInterface; this.vlanId = vlanId; this.mode = mode; }
 * 
 * public String getVlanInterface() { return vlanInterface; }
 * 
 * public void setVlanInterface(String vlanInterface) { this.vlanInterface =
 * vlanInterface; }
 * 
 * public String getVlanId() { return vlanId; }
 * 
 * public void setVlanId(String vlanId) { this.vlanId = vlanId; }
 * 
 * public String getMode() { return mode; }
 * 
 * public void setMode(String mode) { this.mode = mode; } }
 * 
 * public class VRFInfo implements Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = 1319284488680884509L;
 * 
 * @toBeCompared(isKey = true) private String vrfInterface;
 * 
 * @toBeCompared(isKey = true) private String vrfName;
 * 
 * @toBeCompared(isKey = true) private String rd;
 * 
 * public VRFInfo(String vrfInterface, String vrfName, String rd) { super();
 * this.vrfInterface = vrfInterface; this.vrfName = vrfName; this.rd = rd; }
 * 
 * public String getVrfInterface() { return vrfInterface; }
 * 
 * public void setVrfInterface(String vrfInterface) { this.vrfInterface =
 * vrfInterface; }
 * 
 * public String getVrfName() { return vrfName; }
 * 
 * public void setVrfName(String vrfName) { this.vrfName = vrfName; }
 * 
 * public String getRd() { return rd; }
 * 
 * public void setRd(String rd) { this.rd = rd; } }
 * 
 * public class RouteMapInfo implements Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = -2221629071121959493L;
 * 
 * @toBeCompared private String routeMapInterface;
 * 
 * @toBeCompared(isKey = true) private String routeMapName;
 * 
 * public RouteMapInfo(String routeMapInterface, String routeMapName) { super();
 * this.routeMapInterface = routeMapInterface; this.routeMapName = routeMapName;
 * }
 * 
 * public String getRouteMapInterface() { return routeMapInterface; }
 * 
 * public void setRouteMapInterface(String routeMapInterface) {
 * this.routeMapInterface = routeMapInterface; }
 * 
 * public String getRouteMapName() { return routeMapName; }
 * 
 * public void setRouteMapName(String routeMapName) { this.routeMapName =
 * routeMapName; } }
 * 
 * public class VRFConfiguration implements Serializable {
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = 4795107284579797958L;
 * 
 * @toBeCompared(isKey=true) protected String vpnName;
 * 
 * @toBeCompared private String vrfRd;
 * 
 * @toBeCompared private String rtImport;
 * 
 * @toBeCompared private String rtExport;
 * 
 * @toBeCompared private String vrfDescription;
 * 
 * @toBeCompared protected String mode;
 * 
 * @toBeCompared protected String cos;
 * 
 * @toBeCompared protected String color;
 * 
 * @toBeCompared protected String domain;
 * 
 * @toBeCompared protected List<QosCirInfo> qosCirInfos;
 * 
 * public VRFConfiguration() {
 * 
 * }
 * 
 * public VRFConfiguration(String vpnName, String vrfRd, String vrfRtImport,
 * String vrfRtExport, String vrfDescription, String mode,String cos,String
 * color,String domain, List<QosCirInfo> qosCirInfos) { super(); this.vpnName =
 * vpnName; this.vrfRd = vrfRd; this.rtImport = vrfRtImport; this.rtExport =
 * vrfRtExport; this.vrfDescription = vrfDescription; this.qosCirInfos =
 * qosCirInfos; this.mode = mode; this.cos = cos; this.color = color;
 * this.domain = domain; }
 * 
 * public String getVpnName() { return vpnName; }
 * 
 * public void setVpnName(String vpnName) { this.vpnName = vpnName; }
 * 
 * public String getVrfRd() { return vrfRd; }
 * 
 * public void setVrfRd(String vrfRd) { this.vrfRd = vrfRd; }
 * 
 * public String getRtImport() { return rtImport; }
 * 
 * public void setRtImport(String vrfRtImport) { this.rtImport = vrfRtImport; }
 * 
 * public String getRtExport() { return rtExport; }
 * 
 * public void seRtExport(String vrfRtExport) { this.rtExport = vrfRtExport; }
 * 
 * public String getVrfDescription() { return vrfDescription; }
 * 
 * public void setVrfDescription(String vrfDescription) { this.vrfDescription =
 * vrfDescription; }
 * 
 * public List<QosCirInfo> getQosCirInfos() { return qosCirInfos; }
 * 
 * public void setQosCirInfos(List<QosCirInfo> qosCirInfos) { this.qosCirInfos =
 * qosCirInfos; }
 * 
 * public String getMode() { return mode; }
 * 
 * public void setMode(String mode) { this.mode = mode; }
 * 
 * public String getCos() { return cos; }
 * 
 * public void setCos(String cos) { this.cos = cos; }
 * 
 * public String getColor() { return color; }
 * 
 * public void setColor(String color) { this.color = color; }
 * 
 * public String getDomain() { return domain; }
 * 
 * public void setDomain(String domain) { this.domain = domain; }
 * 
 * }
 * 
 * public class PortProtectionInfo implements Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = 7384547850313251544L;
 * 
 * @toBeCompared(isKey = true) private String mainPortCaption;
 * 
 * @toBeCompared(isKey = true) private String protectionPortCaption;
 * 
 * public PortProtectionInfo(String mainPortCaption, String
 * protectionPortCaption) { super(); this.setMainPortCaption(mainPortCaption);
 * this.setProtectionPortCaption(protectionPortCaption); }
 * 
 * public String getMainPortCaption() { return mainPortCaption; }
 * 
 * public void setMainPortCaption(String mainPortCaption) { this.mainPortCaption
 * = mainPortCaption; }
 * 
 * public String getProtectionPortCaption() { return protectionPortCaption; }
 * 
 * public void setProtectionPortCaption(String protectionPortCaption) {
 * this.protectionPortCaption = protectionPortCaption; } }
 * 
 * public class OspfProcessInfo implements Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = -200875744412183515L;
 * 
 * @toBeCompared(isKey = true) private String key;
 * 
 * @toBeCompared private String value;
 * 
 * @toBeCompared private String vpn;
 * 
 * @toBeCompared private String id;
 * 
 * @toBeCompared private List<OspfCommandInfo> commands;
 * 
 * @toBeCompared private List<OspfEntryInfo> ospfEntriesInfo;
 * 
 * @toBeCompared private List<FreeCommandInfo> freeCommandsInfo;
 * 
 * @toBeCompared private List<NextHopInfo> nextHopsInfo;
 * 
 * public OspfProcessInfo() {
 * 
 * }
 * 
 * public OspfProcessInfo(String key, String value) { super(); this.key = key;
 * this.value = value; }
 * 
 * public String getKey() { return key; }
 * 
 * public void setKey(String key) { this.key = key; }
 * 
 * public String getValue() { return value; }
 * 
 * public void setValue(String value) { this.value = value; }
 * 
 * public String getVpn() { return vpn; }
 * 
 * public void setVpn(String vpn) { this.vpn = vpn; }
 * 
 * public List<OspfCommandInfo> getCommands() { return commands; }
 * 
 * public void setCommands(List<OspfCommandInfo> commands) { this.commands =
 * commands; }
 * 
 * public List<OspfEntryInfo> getOspfEntriesInfo() { return ospfEntriesInfo; }
 * 
 * public void setOspfEntriesInfo(List<OspfEntryInfo> ospfEntriesInfo) {
 * this.ospfEntriesInfo = ospfEntriesInfo; }
 * 
 * public List<FreeCommandInfo> getFreeCommandsInfo() { return freeCommandsInfo;
 * }
 * 
 * public void setFreeCommandsInfo(List<FreeCommandInfo> freeCommandsInfo) {
 * this.freeCommandsInfo = freeCommandsInfo; }
 * 
 * public String getId() { return id; }
 * 
 * public void setId(String id) { this.id = id; }
 * 
 * public List<NextHopInfo> getNextHopsInfo() { return nextHopsInfo; }
 * 
 * public void setNextHopsInfo(List<NextHopInfo> nextHopsInfo) {
 * this.nextHopsInfo = nextHopsInfo; } }
 * 
 * public class BgpAndFamilyInfo implements Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = -5904611164078502870L; private
 * String key; private String value;
 * 
 * @toBeCompared private List<BgpVpnAggregateInfo> unicastAggregateInfo;
 * 
 * @toBeCompared private List<Attribute> unicastAttributes;
 * 
 * @toBeCompared private List<BgpPeerInfo> unicastPeers;
 * 
 * @toBeCompared private List<Attribute> vplsAttributes;
 * 
 * @toBeCompared private List<Attribute> vpnV4Atributes;
 * 
 * @toBeCompared private List<BgpPeerInfo> vpnV4Peers;
 * 
 * @toBeCompared private List<BgpPeerInfo> vplsPeers;
 * 
 * @toBeCompared private List<BgpVpnInfo> vpnInfos;
 * 
 * @toBeCompared private List<Attribute> bgpMainAttributes;
 * 
 * @toBeCompared private List<BgpPeerInfo> bgpPeers;
 * 
 * public BgpAndFamilyInfo() {
 * 
 * }
 * 
 * public BgpAndFamilyInfo(String key, String value) { super(); this.key = key;
 * this.value = value; }
 * 
 * public String getKey() { return key; }
 * 
 * public void setKey(String key) { this.key = key; }
 * 
 * public String getValue() { return value; }
 * 
 * public void setValue(String value) { this.value = value; }
 * 
 * public List<Attribute> getUnicastAttributes() { return unicastAttributes; }
 * 
 * public void setUnicastAttributes(List<Attribute> unicastAttributes) {
 * this.unicastAttributes = unicastAttributes; }
 * 
 * public List<BgpVpnAggregateInfo> getUnicastAggregateInfo() { return
 * unicastAggregateInfo; }
 * 
 * public void setUnicastAggregateInfo(List<BgpVpnAggregateInfo>
 * unicastAggregateInfo) { this.unicastAggregateInfo = unicastAggregateInfo; }
 * 
 * public List<BgpPeerInfo> getUnicastPeers() { return unicastPeers; }
 * 
 * public void setUnicastPeers(List<BgpPeerInfo> unicastPeers) {
 * this.unicastPeers = unicastPeers; }
 * 
 * public List<Attribute> getVplsAttributes() { return vplsAttributes; }
 * 
 * public void setVplsAttributes(List<Attribute> vplsAttributes) {
 * this.vplsAttributes = vplsAttributes; }
 * 
 * public List<BgpPeerInfo> getVplsPeers() { return vplsPeers; }
 * 
 * public void setVplsPeers(List<BgpPeerInfo> vplsPeers) { this.vplsPeers =
 * vplsPeers; }
 * 
 * public List<BgpVpnInfo> getVpnInfos() { return vpnInfos; }
 * 
 * public void setVpnInfos(List<BgpVpnInfo> vpnInfos) { this.vpnInfos =
 * vpnInfos; }
 * 
 * public List<Attribute> getBgpMainAttributes() { return bgpMainAttributes; }
 * 
 * public void setBgpMainAttributes(List<Attribute> bgpMainAttributes) {
 * this.bgpMainAttributes = bgpMainAttributes; }
 * 
 * public List<BgpPeerInfo> getBgpPeers() { return bgpPeers; }
 * 
 * public void setBgpPeers(List<BgpPeerInfo> bgpPeers) { this.bgpPeers =
 * bgpPeers; }
 * 
 * public List<Attribute> getVpnV4Atributes() { return vpnV4Atributes; }
 * 
 * public void setVpnV4Atributes(List<Attribute> vpnV4Atributes) {
 * this.vpnV4Atributes = vpnV4Atributes; }
 * 
 * public List<BgpPeerInfo> getVpnV4Peers() { return vpnV4Peers; }
 * 
 * public void setVpnV4Peers(List<BgpPeerInfo> vpnV4Peers) { this.vpnV4Peers =
 * vpnV4Peers; }
 * 
 * }
 * 
 * public class MplsConfigurationInfo implements Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = -7658447006905865342L; private
 * String key; private String value;
 * 
 * @toBeCompared private List<MplsMainConfigurationInfo> mainConfComamnds;
 * 
 * @toBeCompared private List<MplsLdpConfInfo> lpdCommandInfos;
 * 
 * @toBeCompared private List<MplsExplicitPathInfo> mplsExplicitPathInfos;
 * 
 * @toBeCompared private List<Md5Info> md5Infos;
 * 
 * @toBeCompared private List<MplsLdpRemotePeerInfo> mplsRemotePeerInfos;
 * 
 * @toBeCompared private List<MplsLdpVpnInstanceInfo> mplsLdpVpnInstance;
 * 
 * public MplsConfigurationInfo() {
 * 
 * }
 * 
 * public MplsConfigurationInfo(String key, String value) { super(); this.key =
 * key; this.value = value; }
 * 
 * public String getKey() { return key; }
 * 
 * public void setKey(String key) { this.key = key; }
 * 
 * public String getValue() { return value; }
 * 
 * public void setValue(String value) { this.value = value; }
 * 
 * public List<MplsMainConfigurationInfo> getMainConfCommands() { return
 * mainConfComamnds; }
 * 
 * public void setMainConfComamnds(List<MplsMainConfigurationInfo>
 * mainConfComamnds) { this.mainConfComamnds = mainConfComamnds; }
 * 
 * public List<MplsLdpConfInfo> getLdpCommandInfos() { return lpdCommandInfos; }
 * 
 * public void setLpdCommandInfos(List<MplsLdpConfInfo> lpdCommandInfos) {
 * this.lpdCommandInfos = lpdCommandInfos; }
 * 
 * public List<MplsExplicitPathInfo> getMplsExplicitPathInfos() { return
 * mplsExplicitPathInfos; }
 * 
 * public void setMplsExplicitPathInfos(List<MplsExplicitPathInfo>
 * mplsExplicitPathInfos) { this.mplsExplicitPathInfos = mplsExplicitPathInfos;
 * }
 * 
 * public List<Md5Info> getMd5Infos() { return md5Infos; }
 * 
 * public void setMd5Infos(List<Md5Info> md5Infos) { this.md5Infos = md5Infos; }
 * 
 * public List<MplsLdpRemotePeerInfo> getMplsRemotePeerInfos() { return
 * mplsRemotePeerInfos; }
 * 
 * public void setMplsRemotePeerInfos(List<MplsLdpRemotePeerInfo>
 * mplsRemotePeerInfos) { this.mplsRemotePeerInfos = mplsRemotePeerInfos; }
 * 
 * public List<MplsLdpVpnInstanceInfo> getMplsLdpVpnInstance() { return
 * mplsLdpVpnInstance; }
 * 
 * public void setMplsLdpVpnInstance(List<MplsLdpVpnInstanceInfo>
 * mplsLdpVpnInstance) { this.mplsLdpVpnInstance = mplsLdpVpnInstance; } }
 * 
 * public class MplsInterfaceConfigurationInfo implements Serializable {
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = 2978814052591151918L;
 * 
 * @toBeCompared(isKey=true) private String interfaceName;
 * 
 * @toBeCompared private String enableMplsConfiguration;
 * 
 * @toBeCompared private String enableMplsLdp;
 * 
 * @toBeCompared private String delay;
 * 
 * @toBeCompared private String enableMtu;
 * 
 * @toBeCompared private String mplsTsvpTe;
 * 
 * @toBeCompared private String authentication;
 * 
 * @toBeCompared private String authenticationKey;
 * 
 * @toBeCompared private String keychainName;
 * 
 * @toBeCompared private String enableHello;
 * 
 * @toBeCompared private String enableMplsTe;
 * 
 * @toBeCompared private String l2vcIp;
 * 
 * @toBeCompared private String l2vcid;
 * 
 * public MplsInterfaceConfigurationInfo(String interfaceName, String
 * enableMplsConfiguration, String enableMplsLdp, String delay, String
 * enableMtu, String mplsTsvpTe, String authentication, String
 * authenticationKey, String keychainName, String enableHello, String
 * enableMplsTe, String l2vcid, String l2vcIp) { super(); this.interfaceName =
 * interfaceName; this.enableMplsConfiguration = enableMplsConfiguration;
 * this.enableMplsLdp = enableMplsLdp; this.delay = delay; this.enableMtu =
 * enableMtu; this.mplsTsvpTe = mplsTsvpTe; this.authentication =
 * authentication; this.authenticationKey = authenticationKey; this.keychainName
 * = keychainName; this.enableHello = enableHello; this.enableMplsTe =
 * enableMplsTe; this.l2vcid = l2vcid; this.l2vcIp = l2vcIp; }
 * 
 * public String getInterfaceName() { return interfaceName; }
 * 
 * public void setInterfaceName(String interfaceName) { this.interfaceName =
 * interfaceName; }
 * 
 * public String getEnableMplsConfiguration() { return enableMplsConfiguration;
 * }
 * 
 * public void setEnableMplsConfiguration(String enableMplsConfiguration) {
 * this.enableMplsConfiguration = enableMplsConfiguration; }
 * 
 * public String getEnableMplsLdp() { return enableMplsLdp; }
 * 
 * public void setEnableMplsLdp(String enableMplsLdp) { this.enableMplsLdp =
 * enableMplsLdp; }
 * 
 * public String getDelay() { return delay; }
 * 
 * public void setDelay(String delay) { this.delay = delay; }
 * 
 * public String getEnableMtu() { return enableMtu; }
 * 
 * public void setEnableMtu(String enableMtu) { this.enableMtu = enableMtu; }
 * 
 * public String getMplsTsvpTe() { return mplsTsvpTe; }
 * 
 * public void setMplsTsvpTe(String mplsTsvpTe) { this.mplsTsvpTe = mplsTsvpTe;
 * }
 * 
 * public String getAuthentication() { return authentication; }
 * 
 * public void setAuthentication(String authentication) { this.authentication =
 * authentication; }
 * 
 * public String getAuthenticationKey() { return authenticationKey; }
 * 
 * public void setAuthenticationKey(String authenticationKey) {
 * this.authenticationKey = authenticationKey; }
 * 
 * public String getKeychainName() { return keychainName; }
 * 
 * public void setKeychainName(String keychainName) { this.keychainName =
 * keychainName; }
 * 
 * public String getEnableHello() { return enableHello; }
 * 
 * public void setEnableHello(String enableHello) { this.enableHello =
 * enableHello; }
 * 
 * public String getEnableMplsTe() { return enableMplsTe; }
 * 
 * public void setEnableMplsTe(String enableMplsTe) { this.enableMplsTe =
 * enableMplsTe; }
 * 
 * public String getL2vcIp() { return l2vcIp; }
 * 
 * public void setL2vcIp(String l2vcIp) { this.l2vcIp = l2vcIp; }
 * 
 * public String getL2vcid() { return l2vcid; }
 * 
 * public void setL2vcid(String l2vcid) { this.l2vcid = l2vcid; }
 * 
 * }
 * 
 * public class InterfaceAssociationInfo implements Serializable {
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = 5584789208545557033L;
 * 
 * @toBeCompared(isKey= true) private String interfaceName;
 * 
 * @toBeCompared private String interfaceAssociatedName;
 * 
 * @toBeCompared private String mode;
 * 
 * public InterfaceAssociationInfo(String interfaceName, String
 * interfaceAssociatedName, String mode) { super(); this.interfaceName =
 * interfaceName; this.interfaceAssociatedName = interfaceAssociatedName;
 * this.mode = mode; }
 * 
 * public String getInterfaceName() { return interfaceName; }
 * 
 * public void setInterfaceName(String interfaceName) { this.interfaceName =
 * interfaceName; }
 * 
 * public String getInterfaceAssociatedName() { return interfaceAssociatedName;
 * }
 * 
 * public void setInterfaceAssociatedName(String interfaceAssociatedName) {
 * this.interfaceAssociatedName = interfaceAssociatedName; }
 * 
 * public String getMode() { return mode; }
 * 
 * public void setMode(String mode) { this.mode = mode; } }
 * 
 * public class HsrpVrrpInfo implements Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = -1416054123816005442L;
 * 
 * @toBeCompared(isKey=true) private String interfaceName;
 * 
 * @toBeCompared private String ipAddresse;
 * 
 * @toBeCompared private String vrrpHsrpIpAddresse;
 * 
 * @toBeCompared private String mask;
 * 
 * @toBeCompared private String priority;
 * 
 * @toBeCompared private String group;
 * 
 * @toBeCompared private String tracked;
 * 
 * @toBeCompared private String reduction;
 * 
 * @toBeCompared private String authentication;
 * 
 * public HsrpVrrpInfo(String interfaceName, String ipAddresse, String
 * vrrpHsrpIpAddresse, String mask, String priority, String group, String
 * tracked, String reduction, String authentication) { super();
 * this.interfaceName = interfaceName; this.ipAddresse = ipAddresse;
 * this.vrrpHsrpIpAddresse = vrrpHsrpIpAddresse; this.mask = mask; this.priority
 * = priority; this.group = group; this.tracked = tracked; this.reduction =
 * reduction; this.authentication = authentication; }
 * 
 * public String getInterfaceName() { return interfaceName; }
 * 
 * public void setInterfaceName(String interfaceName) { this.interfaceName =
 * interfaceName; }
 * 
 * public String getIpAddresse() { return ipAddresse; }
 * 
 * public void setIpAddresse(String ipAddresse) { this.ipAddresse = ipAddresse;
 * }
 * 
 * public String getVrrpHsrpIpAddresse() { return vrrpHsrpIpAddresse; }
 * 
 * public void setVrrpHsrpIpAddresse(String vrrpHsrpIpAddresse) {
 * this.vrrpHsrpIpAddresse = vrrpHsrpIpAddresse; }
 * 
 * public String getMask() { return mask; }
 * 
 * public void setMask(String mask) { this.mask = mask; }
 * 
 * public String getPriority() { return priority; }
 * 
 * public void setPriority(String priority) { this.priority = priority; }
 * 
 * public String getGroup() { return group; }
 * 
 * public void setGroup(String group) { this.group = group; }
 * 
 * public String getTracked() { return tracked; }
 * 
 * public void setTracked(String tracked) { this.tracked = tracked; }
 * 
 * public String getReduction() { return reduction; }
 * 
 * public void setReduction(String reduction) { this.reduction = reduction; }
 * 
 * public String getAuthentication() { return authentication; }
 * 
 * public void setAuthentication(String authentication) { this.authentication =
 * authentication; } }
 * 
 * public class OspfInterfaceInfo implements Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = 7247285873830457867L;
 * 
 * @toBeCompared(isKey=true) private String interfaceName;
 * 
 * @toBeCompared private String ospfType;
 * 
 * @toBeCompared private String ospfMode;
 * 
 * @toBeCompared private String ospfTextType;
 * 
 * @toBeCompared(isKey=true) private String ospfkeyId;
 * 
 * @toBeCompared private String ospfKeychainName;
 * 
 * @toBeCompared private String ospfCost;
 * 
 * @toBeCompared private String ospfIdpSync;
 * 
 * @toBeCompared private String timerLdpSync;
 * 
 * @toBeCompared private String ospfTimerHello;
 * 
 * @toBeCompared private String ospfTimerDead;
 * 
 * public OspfInterfaceInfo(String interfaceName, String ospfType, String
 * ospfMode, String ospfTextType, String ospfkeyId, String ospfKeychainName,
 * String ospfCost, String ospfIdpSync, String timerLdpSync, String
 * ospfTimerHello, String ospfTimerDead) { super(); this.interfaceName =
 * interfaceName; this.ospfType = ospfType; this.ospfMode = ospfMode;
 * this.ospfTextType = ospfTextType; this.ospfkeyId = ospfkeyId;
 * this.ospfKeychainName = ospfKeychainName; this.ospfCost = ospfCost;
 * this.ospfIdpSync = ospfIdpSync; this.timerLdpSync = timerLdpSync;
 * this.ospfTimerHello = ospfTimerHello; this.ospfTimerDead = ospfTimerDead; }
 * 
 * public String getInterfaceName() { return interfaceName; }
 * 
 * public void setInterfaceName(String interfaceName) { this.interfaceName =
 * interfaceName; }
 * 
 * public String getOspfType() { return ospfType; }
 * 
 * public void setOspfType(String ospfType) { this.ospfType = ospfType; }
 * 
 * public String getOspfMode() { return ospfMode; }
 * 
 * public void setOspfMode(String ospfMode) { this.ospfMode = ospfMode; }
 * 
 * public String getOspfTextType() { return ospfTextType; }
 * 
 * public void setOspfTextType(String ospfTextType) { this.ospfTextType =
 * ospfTextType; }
 * 
 * public String getOspfkeyId() { return ospfkeyId; }
 * 
 * public void setOspfkeyId(String ospfkeyId) { this.ospfkeyId = ospfkeyId; }
 * 
 * public String getOspfKeychainName() { return ospfKeychainName; }
 * 
 * public void setOspfKeychainName(String ospfKeychainName) {
 * this.ospfKeychainName = ospfKeychainName; }
 * 
 * public String getOspfCost() { return ospfCost; }
 * 
 * public void setOspfCost(String ospfCost) { this.ospfCost = ospfCost; }
 * 
 * public String getOspfIdpSync() { return ospfIdpSync; }
 * 
 * public void setOspfIdpSync(String ospfIdpSync) { this.ospfIdpSync =
 * ospfIdpSync; }
 * 
 * public String getTimerLdpSync() { return timerLdpSync; }
 * 
 * public void setTimerLdpSync(String timerLdpSync) { this.timerLdpSync =
 * timerLdpSync; }
 * 
 * public String getOspfTimerHello() { return ospfTimerHello; }
 * 
 * public void setOspfTimerHello(String ospfTimerHello) { this.ospfTimerHello =
 * ospfTimerHello; }
 * 
 * public String getOspfTimerDead() { return ospfTimerDead; }
 * 
 * public void setOspfTimerDead(String ospfTimerDead) { this.ospfTimerDead =
 * ospfTimerDead; }
 * 
 * }
 * 
 * public class IsisInterfaceConfigurationInfo implements Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = 3193492197062170940L;
 * 
 * @toBeCompared(isKey=true) private String interfaceName;
 * 
 * @toBeCompared(isKey=true) private String processId;
 * 
 * @toBeCompared private String circuitType;
 * 
 * @toBeCompared private String isisLevel;
 * 
 * @toBeCompared private String authenticationMode;
 * 
 * @toBeCompared private String cost;
 * 
 * @toBeCompared private String timerHello;
 * 
 * @toBeCompared private String timerHoldingMultiplier;
 * 
 * @toBeCompared private String timerLdpCost;
 * 
 * @toBeCompared private String isisComment;
 * 
 * public IsisInterfaceConfigurationInfo(String interfaceName, String processId,
 * String circuitType, String isisLevel, String authenticationMode, String cost,
 * String timerHello, String timerHoldingMultiplier, String timerLdpCost, String
 * isisComment) { this.setInterfaceName(interfaceName); this.processId =
 * processId; this.circuitType = circuitType; this.isisLevel = isisLevel;
 * this.authenticationMode = authenticationMode; this.cost = cost;
 * this.timerHello = timerHello; this.timerHoldingMultiplier =
 * timerHoldingMultiplier; this.timerLdpCost = timerLdpCost; this.isisComment =
 * isisComment; }
 * 
 * public String getProcessId() { return processId; }
 * 
 * public void setProcessId(String processId) { this.processId = processId; }
 * 
 * public String getIsisLevel() { return isisLevel; }
 * 
 * public void setIsisLevel(String isisLevel) { this.isisLevel = isisLevel; }
 * 
 * public String getCircuitType() { return circuitType; }
 * 
 * public void setCircuitType(String circuitType) { this.circuitType =
 * circuitType; }
 * 
 * public String getAuthenticationMode() { return authenticationMode; }
 * 
 * public void setAuthenticationMode(String authenticationMode) {
 * this.authenticationMode = authenticationMode; }
 * 
 * public String getCost() { return cost; }
 * 
 * public void setCost(String cost) { this.cost = cost; }
 * 
 * public String getTimerHello() { return timerHello; }
 * 
 * public void setTimerHello(String timerHello) { this.timerHello = timerHello;
 * }
 * 
 * public String getTimerHoldingMultiplier() { return timerHoldingMultiplier; }
 * 
 * public void setTimerHoldingMultiplier(String timerHoldingMultiplier) {
 * this.timerHoldingMultiplier = timerHoldingMultiplier; }
 * 
 * public String getTimerLdpCost() { return timerLdpCost; }
 * 
 * public void setTimerLdpCost(String timerLdpCost) { this.timerLdpCost =
 * timerLdpCost; }
 * 
 * public String getIsisComment() { return isisComment; }
 * 
 * public void setIsisComment(String comment) { this.isisComment = comment; }
 * 
 * public String getInterfaceName() { return interfaceName; }
 * 
 * public void setInterfaceName(String interfaceName) { this.interfaceName =
 * interfaceName; } }
 * 
 * public class StaticRoutingInfo implements Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = 9147729590123680038L; private
 * String key; private String value;
 * 
 * public StaticRoutingInfo(String key, String value) { super(); this.key = key;
 * this.value = value; }
 * 
 * public String getKey() { return key; }
 * 
 * public void setKey(String key) { this.key = key; }
 * 
 * public String getValue() { return value; }
 * 
 * public void setValue(String value) { this.value = value; } }
 * 
 * public class IsisProcessInfo implements Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = -7243331697388840141L; private
 * String key; private String value;
 * 
 * @toBeCompared(isKey=true) private String id;
 * 
 * @toBeCompared private String vpn;
 * 
 * @toBeCompared private List<IsisCommandInfo> commands;
 * 
 * @toBeCompared private List<NextHopInfo> hops;
 * 
 * @toBeCompared private List<IsisPreferenceInfo> preferences;
 * 
 * @toBeCompared private List<FreeCommandInfo> freeCommands;
 * 
 * public IsisProcessInfo(String key, String value) { super(); this.key = key;
 * this.value = value; }
 * 
 * public IsisProcessInfo() {
 * 
 * }
 * 
 * public String getKey() { return key; }
 * 
 * public void setKey(String key) { this.key = key; }
 * 
 * public String getValue() { return value; }
 * 
 * public void setValue(String value) { this.value = value; }
 * 
 * public List<IsisCommandInfo> getCommands() { return commands; }
 * 
 * public void setCommands(List<IsisCommandInfo> commands) { this.commands =
 * commands; }
 * 
 * public List<NextHopInfo> getHops() { return hops; }
 * 
 * public void setHops(List<NextHopInfo> hops) { this.hops = hops; }
 * 
 * public List<IsisPreferenceInfo> getPreferences() { return preferences; }
 * 
 * public void setPreferences(List<IsisPreferenceInfo> preferences) {
 * this.preferences = preferences; }
 * 
 * public List<FreeCommandInfo> getFreeCommands() { return freeCommands; }
 * 
 * public void setFreeCommands(List<FreeCommandInfo> freeCommands) {
 * this.freeCommands = freeCommands; }
 * 
 * public String getId() { return id; }
 * 
 * public void setId(String id) { this.id = id; }
 * 
 * public String getVpn() { return vpn; }
 * 
 * public void setVpn(String vpn) { this.vpn = vpn; }
 * 
 * }
 * 
 * public boolean isGenerateVplsReport() { return generateVplsReport; }
 * 
 * public void setGenerateVplsReport(boolean generateVplsReport) {
 * this.generateVplsReport = generateVplsReport; }
 * 
 * public boolean isGenerateUnicastReport() { return generateUnicastReport; }
 * 
 * public void setGenerateUnicastReport(boolean generateUnicastReport) {
 * this.generateUnicastReport = generateUnicastReport; }
 * 
 * public boolean isGenerateVplsCommonAttributes() { return
 * generateVplsCommonAttributes; }
 * 
 * public void setGenerateVplsCommonAttributes(boolean
 * generateVplsCommonAttributes) { this.generateVplsCommonAttributes =
 * generateVplsCommonAttributes; }
 * 
 * public Collection<MplsInterfaceConfigurationInfo>
 * getMplsInterfaceConfigurationInfos() { return
 * mplsInterfaceConfigurationInfos; }
 * 
 * public void
 * setMplsInterfaceConfigurationInfos(Collection<MplsInterfaceConfigurationInfo>
 * mplsInterfaceConfigurationInfos) { this.mplsInterfaceConfigurationInfos =
 * mplsInterfaceConfigurationInfos; }
 * 
 * public Collection<InterfaceAssociationInfo> getInterfaceAssociationInfos() {
 * return interfaceAssociationInfos; }
 * 
 * public void setInterfaceAssociationInfos(Collection<InterfaceAssociationInfo>
 * interfaceAssociationInfos) { this.interfaceAssociationInfos =
 * interfaceAssociationInfos; }
 * 
 * public boolean isGenerateUnicastCommonAttributes() { return
 * generateUnicastCommonAttributes; }
 * 
 * public void setGenerateUnicastCommonAttributes(boolean
 * generateUnicastCommonAttributes) { this.generateUnicastCommonAttributes =
 * generateUnicastCommonAttributes; }
 * 
 * public List<SignalFlowInfo> getSignalFlowInfos() { return signalFlowInfos; }
 * 
 * public void setSignalFlowInfos(List<SignalFlowInfo> signalFlowInfos) {
 * this.signalFlowInfos = signalFlowInfos; }
 * 
 * public List<LambdaServiceInfo> getLambdaServiceInfos() { return
 * lambdaServiceInfos; }
 * 
 * public void setLambdaServiceInfos(List<LambdaServiceInfo> lambdaServiceInfos)
 * { this.lambdaServiceInfos = lambdaServiceInfos; }
 * 
 * public List<L2VpnKompellaInfos> getL2VpnKompellaInfos() { return
 * l2VpnKompellaInfos; }
 * 
 * public void setL2VpnKompellaInfos(List<L2VpnKompellaInfos>
 * l2VpnKompellaInfos) { this.l2VpnKompellaInfos = l2VpnKompellaInfos; }
 * 
 * public List<L2VpnMartiniInfos> getL2VpnMartiniInfos() { return
 * l2VpnMartiniInfos; }
 * 
 * public void setL2VpnMartiniInfos(List<L2VpnMartiniInfos> l2VpnMartiniInfos) {
 * this.l2VpnMartiniInfos = l2VpnMartiniInfos; }
 * 
 * public class BoardCaptionInfo implements Serializable {
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = -2173223100014600613L;
 * 
 * @toBeCompared(isKey=true) private int cabinet;
 * 
 * @toBeCompared(isKey=true) private int shelf;
 * 
 * @toBeCompared(isKey=true) private int slot;
 * 
 * @toBeCompared private String boardType;
 * 
 * @toBeCompared private String caption;
 * 
 * public BoardCaptionInfo() { super(); }
 * 
 * public int getSlot() { return slot; }
 * 
 * public void setSlot(int slot) { this.slot = slot; }
 * 
 * public String getBoardType() { return boardType; }
 * 
 * public void setBoardType(String boardType) { this.boardType = boardType; }
 * 
 * public String getCaption() { return caption; }
 * 
 * public void setCaption(String caption) { this.caption = caption; }
 * 
 * public int getCabinet() { return cabinet; }
 * 
 * public void setCabinet(int cabinet) { this.cabinet = cabinet; }
 * 
 * public int getShelf() { return shelf; }
 * 
 * public void setShelf(int shelf) { this.shelf = shelf; }
 * 
 * }
 * 
 * public class SignalFlowInfo implements Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = 7599936198994212767L;
 * 
 * @toBeCompared(isKey=true) private String port1;
 * 
 * @toBeCompared(isKey=true) private String caption1;
 * 
 * @toBeCompared(isKey=true) private String port2;
 * 
 * @toBeCompared(isKey=true) private String caption2; private String
 * description; private String signaFlowId;
 * 
 * @toBeCompared(isKey=true) private String port1Type;
 * 
 * @toBeCompared(isKey=true) private String port2Type;
 * 
 * @toBeCompared(isKey=true) private String nodeName;
 * 
 * public SignalFlowInfo(String port1, String caption1, String port2, String
 * caption2, String description, String signaFlowId) { super(); this.port1 =
 * port1; this.caption1 = caption1; this.port2 = port2; this.caption2 =
 * caption2; this.description = description; this.setSignaFlowId(signaFlowId); }
 * 
 * public String getPort1() { return port1; }
 * 
 * public void setPort1(String port1) { this.port1 = port1; }
 * 
 * public String getCaption1() { return caption1; }
 * 
 * public void setCaption1(String caption1) { this.caption1 = caption1; }
 * 
 * public String getPort2() { return port2; }
 * 
 * public void setPort2(String port2) { this.port2 = port2; }
 * 
 * public String getCaption2() { return caption2; }
 * 
 * public void setCaption2(String caption2) { this.caption2 = caption2; }
 * 
 * public String getDescription() { return description; }
 * 
 * public void setDescription(String description) { this.description =
 * description; }
 * 
 * public String getSignaFlowId() { return signaFlowId; }
 * 
 * public void setSignaFlowId(String signaFlowId) { this.signaFlowId =
 * signaFlowId; }
 * 
 * public String getPort1Type() { return port1Type; }
 * 
 * public void setPort1Type(String port1Type) { this.port1Type = port1Type; }
 * 
 * public String getPort2Type() { return port2Type; }
 * 
 * public void setPort2Type(String port2Type) { this.port2Type = port2Type; }
 * 
 * public String getNodeName() { return nodeName; }
 * 
 * public void setNodeName(String nodeName) { this.nodeName = nodeName; }
 * 
 * }
 * 
 * public class VpnRouterInstanceInfo extends VRFConfiguration implements
 * Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = -8803969772941874911L; private
 * String key; private String value;
 * 
 * public VpnRouterInstanceInfo(String key, String value) { super(); this.key =
 * key; this.value = value; }
 * 
 * public String getKey() { return key; }
 * 
 * public void setKey(String key) { this.key = key; }
 * 
 * public String getValue() { return value; }
 * 
 * public void setValue(String value) { this.value = value; }
 * 
 * }
 * 
 * public class BGPRouteReflectorRecordInfo implements Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = -2523282230936853998L;
 * 
 * @toBeCompared(isKey=true) private String peer;
 * 
 * @toBeCompared(isKey=true) private String loopback0;
 * 
 * @toBeCompared(isKey=true) private String connectInterface;
 * 
 * @toBeCompared(isKey=true) private String asNumber;
 * 
 * @toBeCompared private String description;
 * 
 * public BGPRouteReflectorRecordInfo() { }
 * 
 * public BGPRouteReflectorRecordInfo(String peer, String loopback0, String
 * connectInterface, String asNumber, String description) { super(); this.peer =
 * peer; this.loopback0 = loopback0; this.connectInterface = connectInterface;
 * this.asNumber = asNumber; this.description = description; }
 * 
 * public String getPeer() { return peer; }
 * 
 * public void setPeer(String peer) { this.peer = peer; }
 * 
 * public String getLoopback0() { return loopback0; }
 * 
 * public void setLoopback0(String loopback0) { this.loopback0 = loopback0; }
 * 
 * public String getConnectInterface() { return connectInterface; }
 * 
 * public void setConnectInterface(String connectiInterface) {
 * this.connectInterface = connectiInterface; }
 * 
 * public String getAsNumber() { return asNumber; }
 * 
 * public void setAsNumber(String asNumber) { this.asNumber = asNumber; }
 * 
 * public String getDescription() { return description; }
 * 
 * public void setDescription(String description) { this.description =
 * description; }
 * 
 * }
 * 
 * public class AccessListInfo implements Serializable {
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = 7834255150487138729L;
 * 
 * @toBeCompared(isKey=true) protected String identifier;
 * 
 * @toBeCompared protected String sequence;
 * 
 * @toBeCompared protected Boolean isAny;
 * 
 * @toBeCompared protected String sourceIp;
 * 
 * @toBeCompared protected String wildcard;
 * 
 * @toBeCompared protected String description;
 * 
 * @toBeCompared protected String Action;
 * 
 * @toBeCompared protected String status;
 * 
 * public AccessListInfo() { super(); }
 * 
 * public String getIdentifier() { return identifier; }
 * 
 * public void setIdentifier(String identifier) { this.identifier = identifier;
 * }
 * 
 * public String getSequence() { return sequence; }
 * 
 * public void setSequence(String sequence) { this.sequence = sequence; }
 * 
 * public Boolean getIsAny() { return isAny; }
 * 
 * public void setAny(Boolean isAny) { this.isAny = isAny; }
 * 
 * public String getSourceIp() { return sourceIp; }
 * 
 * public void setSourceIp(String sourceIp) { this.sourceIp = sourceIp; }
 * 
 * public String getWildcard() { return wildcard; }
 * 
 * public void setWildcard(String wildcard) { this.wildcard = wildcard; }
 * 
 * public String getDescription() { return description; }
 * 
 * public void setDescription(String description) { this.description =
 * description; }
 * 
 * public String getAction() { return Action; }
 * 
 * public void setAction(String action) { Action = action; }
 * 
 * public String getStatus() { return status; }
 * 
 * public void setStatus(String status) { this.status = status; }
 * 
 * }
 * 
 * public class AdvancedAccessListInfo extends AccessListInfo implements
 * Serializable {
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = 3729299462650514525L;
 * 
 * @toBeCompared(isKey=true) private String protocol;
 * 
 * @toBeCompared private String destinationIp;
 * 
 * @toBeCompared private String wildcard2;
 * 
 * @toBeCompared private String sourceCompareTool;
 * 
 * @toBeCompared private Boolean isDestAny;
 * 
 * @toBeCompared private String destCompareTool;
 * 
 * @toBeCompared private String sourcePort;
 * 
 * @toBeCompared private String destPort;
 * 
 * @toBeCompared private String options;
 * 
 * @toBeCompared private String log;
 * 
 * public AdvancedAccessListInfo() { super(); }
 * 
 * public String getProtocol() { return protocol; }
 * 
 * public void setProtocol(String protocol) { this.protocol = protocol; }
 * 
 * public String getDestinationIp() { return destinationIp; }
 * 
 * public void setDestinationIp(String destinationIp) { this.destinationIp =
 * destinationIp; }
 * 
 * public String getWildcard2() { return wildcard2; }
 * 
 * public void setWildcard2(String wildcard2) { this.wildcard2 = wildcard2; }
 * 
 * public String getSourceCompareTool() { return sourceCompareTool; }
 * 
 * public void setSourceCompareTool(String sourceCompareTool) {
 * this.sourceCompareTool = sourceCompareTool; }
 * 
 * public Boolean getIsDestAny() { return isDestAny; }
 * 
 * public void setIsDestAny(Boolean isDestAny) { this.isDestAny = isDestAny; }
 * 
 * public String getDestCompareTool() { return destCompareTool; }
 * 
 * public void setDestCompareTool(String destCompareTool) { this.destCompareTool
 * = destCompareTool; }
 * 
 * public String getSourcePort() { return sourcePort; }
 * 
 * public void setSourcePort(String sourcePort) { this.sourcePort = sourcePort;
 * }
 * 
 * public String getDestPort() { return destPort; }
 * 
 * public void setDestPort(String destPort) { this.destPort = destPort; }
 * 
 * public String getOptions() { return options; }
 * 
 * public void setOptions(String options) { this.options = options; }
 * 
 * public String getLog() { return log; }
 * 
 * public void setLog(String log) { this.log = log; } }
 * 
 * public enum AccessListAttributes { identifier, sequence, sourceIp, wildcard,
 * action, status, protocol, destinationIP, wildcard2, description,
 * sourceCompareTool, isDestAny, isAny, destCompareTool, sourcePort, destPort,
 * options, log;
 * 
 * public String tosString() { switch (this) { case identifier: return
 * "Identifier"; case sequence: return "Sequence"; case sourceIp: return
 * "Source IP"; case wildcard: return "Wildcard"; case wildcard2: return
 * "Wildcard2"; case action: return "Action"; case status: return "Status"; case
 * protocol: return "Protocol"; case destinationIP: return "Destination IP";
 * case description: return "Description"; case sourceCompareTool: return
 * "Source Compare Tool"; case isDestAny: return "Is Destination Any"; case
 * isAny: return "Is Any"; case destCompareTool: return
 * "Destination Compare Tool"; case sourcePort: return "Source Port"; case
 * destPort: return "Destination Port"; case options: return "Options"; case
 * log: return "Log"; default: return ""; } } }
 * 
 * public class OspfCommandInfo implements Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = 2447045991602611295L;
 * 
 * @toBeCompared(isKey=true) public OspfCommandName commandName;
 * 
 * @toBeCompared public List<Attribute> attributes;
 * 
 * public OspfCommandInfo(OspfCommandName commandName, List<Attribute>
 * attributes) { this.commandName = commandName; this.attributes = attributes; }
 * 
 * public OspfCommandName getCommandName() { return commandName; }
 * 
 * public void setCommandName(OspfCommandName commandName) { this.commandName =
 * commandName; }
 * 
 * public List<Attribute> getAttributes() { return attributes; }
 * 
 * public void setAttributes(List<Attribute> attributes) { this.attributes =
 * attributes; }
 * 
 * }
 * 
 * public class IsisCommandInfo implements Serializable {
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = 2973091969943493563L;
 * 
 * @toBeCompared(isKey=true) public IsisCommandName commandName;
 * 
 * @toBeCompared public List<Attribute> attributes;
 * 
 * public IsisCommandInfo(IsisCommandName commandName, List<Attribute>
 * attributes) { this.commandName = commandName; this.attributes = attributes; }
 * 
 * public IsisCommandName getCommandName() { return commandName; }
 * 
 * public void setCommandName(IsisCommandName commandName) { this.commandName =
 * commandName; }
 * 
 * public List<Attribute> getAttributes() { return attributes; }
 * 
 * public void setAttributes(List<Attribute> attributes) { this.attributes =
 * attributes; }
 * 
 * }
 * 
 * public class Attribute implements Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = 7538529472779892911L;
 * 
 * @toBeCompared(isKey=true) public String name;
 * 
 * @toBeCompared public String value;
 * 
 * public Attribute(String name, String value) { this.name = name; this.value =
 * value; }
 * 
 * public Attribute(Object name, Object value) { this.name = name.toString();
 * this.value = value.toString(); }
 * 
 * public String getName() { return name; }
 * 
 * public void setName(String name) { this.name = name; }
 * 
 * public String getValue() { return value; }
 * 
 * public void setValue(String value) { this.value = value; } }
 * 
 * public class NextHopInfo implements Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = -8422644825502673576L;
 * 
 * @toBeCompared(isKey=true) public String networkIp;
 * 
 * @toBeCompared(isKey=true) public Integer weight;
 * 
 * @toBeCompared(isKey=true) public String processId;
 * 
 * public NextHopInfo(String processId, String networkIp, Integer weight) {
 * this.networkIp = networkIp; this.weight = weight; this.processId = processId;
 * }
 * 
 * public String getNetworkIp() { return networkIp; }
 * 
 * public void setNetworkIp(String networkIp) { this.networkIp = networkIp; }
 * 
 * public Integer getWeight() { return weight; }
 * 
 * public void setWeight(Integer weight) { this.weight = weight; }
 * 
 * public String getProcessId() { return processId; }
 * 
 * public void setProcessId(String processId) { this.processId = processId; } }
 * 
 * public class OspfEntryInfo implements Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = 6208757606971867900L;
 * 
 * @toBeCompared(isKey=true) public String networkIp;
 * 
 * @toBeCompared(isKey=true) public String genericMask;
 * 
 * @toBeCompared(isKey=true) public String area; public String description;
 * 
 * @toBeCompared(isKey=true) public String processId;
 * 
 * public OspfEntryInfo(String processId, String networkIp, String genericMask,
 * String area, String description) { this.networkIp = networkIp;
 * this.genericMask = genericMask; this.area = area; this.description =
 * description; this.processId = processId; }
 * 
 * public String getNetworkIp() { return networkIp; }
 * 
 * public void setNetworkIp(String networkIp) { this.networkIp = networkIp; }
 * 
 * public String getGenericMask() { return genericMask; }
 * 
 * public void setGenericMask(String genericMask) { this.genericMask =
 * genericMask; }
 * 
 * public String getArea() { return area; }
 * 
 * public void setArea(String area) { this.area = area; }
 * 
 * public String getDescription() { return description; }
 * 
 * public void setDescription(String description) { this.description =
 * description; }
 * 
 * public String getProcessId() { return processId; }
 * 
 * public void setProcessId(String processId) { this.processId = processId; } }
 * 
 * public class FreeCommandInfo implements Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = 3887381940063588779L;
 * 
 * @toBeCompared(isKey=true) public String attribute;
 * 
 * @toBeCompared public String value;
 * 
 * @toBeCompared public String parentName;
 * 
 * public FreeCommandInfo(String parentName, String attribute, String value) {
 * 
 * this.attribute = attribute; this.value = value; this.parentName = parentName;
 * }
 * 
 * public String getAttribute() { return attribute; }
 * 
 * public void setAttribute(String attribute) { this.attribute = attribute; }
 * 
 * public String getValue() { return value; }
 * 
 * public void setValue(String value) { this.value = value; }
 * 
 * public String getParentName() { return parentName; }
 * 
 * public void setParentName(String parentName) { this.parentName = parentName;
 * }
 * 
 * }
 * 
 * public class IsisPreferenceInfo implements Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = 474310113574960958L;
 * 
 * @toBeCompared(isKey=true) public String preference;
 * 
 * @toBeCompared(isKey=true) public String policyName;
 * 
 * @toBeCompared(isKey=true) public Integer processId;
 * 
 * public IsisPreferenceInfo(String preference, String policyName, Integer
 * processId) { this.preference = preference; this.policyName = policyName;
 * this.processId = processId; }
 * 
 * public String getPreference() { return preference; }
 * 
 * public void setPreference(String preference) { this.preference = preference;
 * }
 * 
 * public String getPolicyName() { return policyName; }
 * 
 * public void setPolicyName(String policyName) { this.policyName = policyName;
 * }
 * 
 * public Integer getProcessId() { return processId; }
 * 
 * public void setProcessId(Integer processId) { this.processId = processId; } }
 * 
 * public class LambdaRouteInfo implements Serializable {
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = 2074570867650641751L; private
 * String id;
 * 
 * @toBeCompared(isKey=true) private String name;
 * 
 * @toBeCompared private String frequency;
 * 
 * @toBeCompared private String index;
 * 
 * @toBeCompared private List<LambdaServiceInfo> services;
 * 
 * @toBeCompared private Set<SignalFlowInfo> signalFlows;
 * 
 * @toBeCompared private String site1Name;
 * 
 * @toBeCompared private String node1;
 * 
 * @toBeCompared private String shelf1;
 * 
 * @toBeCompared private String slot1;
 * 
 * @toBeCompared private String board1;
 * 
 * @toBeCompared private String interface1;
 * 
 * @toBeCompared private String site2Name;
 * 
 * @toBeCompared private String node2;
 * 
 * @toBeCompared private String shelf2;
 * 
 * @toBeCompared private String slot2;
 * 
 * @toBeCompared private String board2;
 * 
 * @toBeCompared private String interface2;
 * 
 * @toBeCompared private String passThroughNodes;
 * 
 * public LambdaRouteInfo() { }
 * 
 * public String getId() { return id; }
 * 
 * public void setId(String id) { this.id = id; }
 * 
 * public String getName() { return name; }
 * 
 * public void setName(String name) { this.name = name; }
 * 
 * public String getFrequency() { return frequency; }
 * 
 * public void setFrequency(String frequency) { this.frequency = frequency; }
 * 
 * public String getIndex() { return index; }
 * 
 * public void setIndex(String index) { this.index = index; }
 * 
 * public List<LambdaServiceInfo> getServices() { return services; }
 * 
 * public void setServices(List<LambdaServiceInfo> services) { this.services =
 * services; }
 * 
 * public String getSite1Name() { return site1Name; }
 * 
 * public void setSite1Name(String site1Name) { this.site1Name = site1Name; }
 * 
 * public String getNode1() { return node1; }
 * 
 * public void setNode1(String node1) { this.node1 = node1; }
 * 
 * public String getShelf1() { return shelf1; }
 * 
 * public void setShelf1(String shelf1) { this.shelf1 = shelf1; }
 * 
 * public String getSlot1() { return slot1; }
 * 
 * public void setSlot1(String slot1) { this.slot1 = slot1; }
 * 
 * public String getBoard1() { return board1; }
 * 
 * public void setBoard1(String board1) { this.board1 = board1; }
 * 
 * public String getInterface1() { return interface1; }
 * 
 * public void setInterface1(String interface1) { this.interface1 = interface1;
 * }
 * 
 * public String getSite2Name() { return site2Name; }
 * 
 * public void setSite2Name(String site2Name) { this.site2Name = site2Name; }
 * 
 * public String getNode2() { return node2; }
 * 
 * public void setNode2(String node2) { this.node2 = node2; }
 * 
 * public String getShelf2() { return shelf2; }
 * 
 * public void setShelf2(String shelf2) { this.shelf2 = shelf2; }
 * 
 * public String getSlot2() { return slot2; }
 * 
 * public void setSlot2(String slot2) { this.slot2 = slot2; }
 * 
 * public String getBoard2() { return board2; }
 * 
 * public void setBoard2(String board2) { this.board2 = board2; }
 * 
 * public String getInterface2() { return interface2; }
 * 
 * public void setInterface2(String interface2) { this.interface2 = interface2;
 * }
 * 
 * public String getPassThroughNodes() { return passThroughNodes; }
 * 
 * public void setPassThroughNodes(String passThroughNodes) {
 * this.passThroughNodes = passThroughNodes; }
 * 
 * public Set<SignalFlowInfo> getSignalFlows() { return signalFlows; }
 * 
 * public void setSignalFlows(Set<SignalFlowInfo> signalFlows) {
 * this.signalFlows = signalFlows; } }
 * 
 * // public class LambdaRouteServiceInfo implements Serializable { // //
 * private String serviceType; // private String serviceName; // // public
 * LambdaRouteServiceInfo() { // } // // public LambdaRouteServiceInfo(String
 * serviceType, String serviceName) { // super(); // this.serviceType =
 * serviceType; // this.serviceName = serviceName; // } // // public String
 * getServiceType() { // return serviceType; // } // // public void
 * setServiceType(String serviceType) { // this.serviceType = serviceType; // }
 * // // public String getServiceName() { // return serviceName; // } // //
 * public void setServiceName(String serviceName) { // this.serviceName =
 * serviceName; // } // // // }
 * 
 * public class LambdaServiceInfo implements Serializable {
 *//**
	 * 
	 */
/*
 * private static final long serialVersionUID = -599182756949572718L; private
 * String id;
 * 
 * @toBeCompared(isKey=true) private String name;
 * 
 * @toBeCompared private String type;
 * 
 * @toBeCompared private String inClient;
 * 
 * @toBeCompared private String outClient;
 * 
 * @toBeCompared private String lambdas;
 * 
 * @toBeCompared private String path;
 * 
 * @toBeCompared private String startSite;
 * 
 * @toBeCompared private String endSite;
 * 
 * @toBeCompared private String startNode;
 * 
 * @toBeCompared private String endNode;
 * 
 * @toBeCompared private List<SignalFlowInfo> flowInfos;
 * 
 * public LambdaServiceInfo(String id, String name, String type, String
 * inClient, String outClient) { super(); this.id = id; this.name = name;
 * this.type = type; this.inClient = inClient; this.outClient = outClient; }
 * 
 * public LambdaServiceInfo() { super(); }
 * 
 * public String getId() { return id; }
 * 
 * public void setId(String id) { this.id = id; }
 * 
 * public String getName() { return name; }
 * 
 * public void setName(String name) { this.name = name; }
 * 
 * public String getType() { return type; }
 * 
 * public void setType(String type) { this.type = type; }
 * 
 * public String getInClient() { return inClient; }
 * 
 * public void setInClient(String inClient) { this.inClient = inClient; }
 * 
 * public String getOutClient() { return outClient; }
 * 
 * public void setOutClient(String outClient) { this.outClient = outClient; }
 * 
 * public String getLambdas() { return lambdas; }
 * 
 * public void setLambdas(String lambdas) { this.lambdas = lambdas; }
 * 
 * public String getPath() { return path; }
 * 
 * public void setPath(String path) { this.path = path; }
 * 
 * public String getStartSite() { return startSite; }
 * 
 * public void setStartSite(String startSite) { this.startSite = startSite; }
 * 
 * public String getEndSite() { return endSite; }
 * 
 * public void setEndSite(String endSite) { this.endSite = endSite; }
 * 
 * public String getStartNode() { return startNode; }
 * 
 * public void setStartNode(String startNode) { this.startNode = startNode; }
 * 
 * public String getEndNode() { return endNode; }
 * 
 * public void setEndNode(String endNode) { this.endNode = endNode; }
 * 
 * public List<SignalFlowInfo> getFlowInfos() { return flowInfos; }
 * 
 * public void setFlowInfos(List<SignalFlowInfo> flowInfos) { this.flowInfos =
 * flowInfos; } }
 * 
 * public Collection<LogicalViewData> getCustomViewsData() { return
 * customViewsData; }
 * 
 * public void setCustomViewsData(Collection<LogicalViewData> customViewsData) {
 * this.customViewsData = customViewsData; }
 * 
 * public class MplsMainConfigurationInfo implements Serializable {
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = -1375200569345460037L;
 * 
 * @toBeCompared(isKey=true) private MplsMainConfCommand name;
 * 
 * @toBeCompared private List<Attribute> attributes;
 * 
 * public MplsMainConfigurationInfo(MplsMainConfCommand name, List<Attribute>
 * attributes) { this.name = name; this.attributes = attributes; }
 * 
 * public MplsMainConfCommand getName() { return name; }
 * 
 * public void setName(MplsMainConfCommand name) { this.name = name; }
 * 
 * public List<Attribute> getAttributes() { return attributes; }
 * 
 * public void setAttributes(List<Attribute> attributes) { this.attributes =
 * attributes; } }
 * 
 * public class MplsLdpConfInfo implements Serializable {
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = 6173123582507743618L;
 * 
 * @toBeCompared(isKey=true) private MplsLdpConfCommand name;
 * 
 * @toBeCompared private List<Attribute> attributes;
 * 
 * public MplsLdpConfInfo(MplsLdpConfCommand name, List<Attribute> attributes) {
 * this.name = name; this.attributes = attributes; }
 * 
 * public MplsLdpConfCommand getName() { return name; }
 * 
 * public void setName(MplsLdpConfCommand name) { this.name = name; }
 * 
 * public List<Attribute> getAttributes() { return attributes; }
 * 
 * public void setAttributes(List<Attribute> attributes) { this.attributes =
 * attributes; } }
 * 
 * public class Md5Info implements Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = -8396077648449304879L;
 * 
 * @toBeCompared(isKey=true) private String md5PasswordType;
 * 
 * @toBeCompared(isKey=true) private String peerLsrId;
 * 
 * @toBeCompared(isKey=true) private String password;
 * 
 * public Md5Info(String md5PasswordType, String peerLsrId, String password) {
 * this.md5PasswordType = md5PasswordType; this.peerLsrId = peerLsrId;
 * this.password = password; }
 * 
 * public String getMd5PasswordType() { return md5PasswordType; }
 * 
 * public void setMd5PasswordType(String md5PasswordType) { this.md5PasswordType
 * = md5PasswordType; }
 * 
 * public String getPeerLsrId() { return peerLsrId; }
 * 
 * public void setPeerLsrId(String peerLsrId) { this.peerLsrId = peerLsrId; }
 * 
 * public String getPassword() { return password; }
 * 
 * public void setPassword(String password) { this.password = password; } }
 * 
 * public class MplsLdpRemotePeerInfo implements Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = -7917726836607412639L;
 * 
 * @toBeCompared(isKey=true) private String name;
 * 
 * @toBeCompared(isKey=true) private String remoteIp;
 * 
 * @toBeCompared(isKey=true) private String pwe3;
 * 
 * public MplsLdpRemotePeerInfo(String name, String remoteIp, String pwe3) {
 * this.name = name; this.remoteIp = remoteIp; this.pwe3 = pwe3; }
 * 
 * public String getName() { return name; }
 * 
 * public void setName(String name) { this.name = name; }
 * 
 * public String getRemoteIp() { return remoteIp; }
 * 
 * public void setRemoteIp(String remoteIp) { this.remoteIp = remoteIp; }
 * 
 * public String getPwe3() { return pwe3; }
 * 
 * public void setPwe3(String pwe3) { this.pwe3 = pwe3; } }
 * 
 * public class MplsLdpVpnInstanceInfo implements Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = -6421231218883739072L;
 * 
 * @toBeCompared(isKey=true) private String name;
 * 
 * public MplsLdpVpnInstanceInfo(String name) { this.name = name; }
 * 
 * public String getName() { return name; }
 * 
 * public void setName(String name) { this.name = name; } }
 * 
 * public class MplsExplicitPathInfo implements Serializable {
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = -9165161580498847392L;
 * 
 * @toBeCompared(isKey=true) private String name;
 * 
 * @toBeCompared private List<MplsHopInfo> hops;
 * 
 * public MplsExplicitPathInfo(String name, List<MplsHopInfo> hops) { this.name
 * = name; this.hops = hops; }
 * 
 * public String getName() { return name; }
 * 
 * public void setName(String name) { this.name = name; }
 * 
 * public List<MplsHopInfo> getHops() { return hops; }
 * 
 * public void setHops(List<MplsHopInfo> hops) { this.hops = hops; } }
 * 
 * public class MplsHopInfo implements Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = -5384212023949568323L;
 * 
 * @toBeCompared(isKey=true) private String ip;
 * 
 * @toBeCompared private String include;
 * 
 * @toBeCompared private String connection;
 * 
 * @toBeCompared private String exclude;
 * 
 * @toBeCompared(isKey=true) private String pathName;
 * 
 * public MplsHopInfo(String ip, String include, String connection, String
 * exclude, String pathName) {
 * 
 * this.ip = ip; this.include = include; this.connection = connection;
 * this.exclude = exclude; this.pathName = pathName; }
 * 
 * public String getIp() { return ip; }
 * 
 * public void setIp(String ip) { this.ip = ip; }
 * 
 * public String getInclude() { return include; }
 * 
 * public void setInclude(String include) { this.include = include; }
 * 
 * public String getConnection() { return connection; }
 * 
 * public void setConnection(String connection) { this.connection = connection;
 * }
 * 
 * public String getExclude() { return exclude; }
 * 
 * public void setExclude(String exclude) { this.exclude = exclude; }
 * 
 * public String getPathName() { return pathName; }
 * 
 * public void setPathName(String pathName) { this.pathName = pathName; } }
 * 
 * public enum MplsMainConfCommand { mpls("Mpls"), mplsL2vpn("mpls l2vpn"),
 * mplsLdp("mpls ldp"), mplsLsrId("mpls lsr-id"), mplsPassive("mpls-passive"),
 * bandwidth("bandwidth"), lspTrigger("lsp-trigger"), mplsBfd("MPLS bfd"),
 * mplsBfdTrigger( "mpls bdf-triger"), mplsTe("mpls te"),
 * mplsRsvpTe("mplsRsvpTe");
 * 
 * public String value;
 * 
 * private MplsMainConfCommand(String value) { this.value = value; }
 * 
 * public String toString() { return this.value; }
 * 
 * }
 * 
 * public enum MplsLdpConfCommand { autoFrrLspTrigger("auto-frr lsp-trigger"),
 * gracefulRestart("graceful-restart"), lsrId("lsr-id"),
 * mplsLdpTimerHelloHold("mpls ldp timer hello-hold"), ;
 * 
 * public String value;
 * 
 * private MplsLdpConfCommand(String value) { this.value = value; }
 * 
 * public String toString() { return this.value; } }
 * 
 * public class L2VpnKompellaInfos extends VRFConfiguration implements
 * Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = 8816523784873998086L; private
 * String rd; private String rtImport; private String rtExport; private String
 * ceId; private String range; private String defaultOffset; private String
 * multiHomingPreference; private String signaling; private String description;
 * 
 * public L2VpnKompellaInfos() {
 * 
 * }
 * 
 * public L2VpnKompellaInfos(String vpnName, String rd, String rtImport, String
 * rtExport, String ceId, String range, String defaultOffset, String
 * multiHomingPreference, String description, String mode, String cos, String
 * color, String domain, String signaling, List<QosCirInfo> qosCirInfos) {
 * super(); this.vpnName = vpnName; this.rd = rd; this.rtImport = rtImport;
 * this.rtExport = rtExport; this.ceId = ceId; this.range = range;
 * this.defaultOffset = defaultOffset; this.multiHomingPreference =
 * multiHomingPreference; this.description = description; this.signaling =
 * signaling; this.qosCirInfos = qosCirInfos; this.mode = mode; this.cos = cos;
 * this.color = color; this.domain = domain; }
 * 
 * public String getVpnName() { return vpnName; }
 * 
 * public void setVpnName(String vpnName) { this.vpnName = vpnName; }
 * 
 * public String getRd() { return rd; }
 * 
 * public void setRd(String rd) { this.rd = rd; }
 * 
 * public String getRtImport() { return rtImport; }
 * 
 * public void setRtImport(String rtImport) { this.rtImport = rtImport; }
 * 
 * public String getRtExport() { return rtExport; }
 * 
 * public void setRtExport(String rtExport) { this.rtExport = rtExport; }
 * 
 * public String getCeId() { return ceId; }
 * 
 * public void setCeId(String ceId) { this.ceId = ceId; }
 * 
 * public String getRange() { return range; }
 * 
 * public void setRange(String range) { this.range = range; }
 * 
 * public String getDefaultOffset() { return defaultOffset; }
 * 
 * public void setDefaultOffset(String defaultOffset) { this.defaultOffset =
 * defaultOffset; }
 * 
 * public String getMultiHomingPreference() { return multiHomingPreference; }
 * 
 * public void setMultiHomingPreference(String multiHomingPreference) {
 * this.multiHomingPreference = multiHomingPreference; }
 * 
 * public String getDescription() { return description; }
 * 
 * public void setDescription(String description) { this.description =
 * description; }
 * 
 * public List<QosCirInfo> getQosCirInfos() { return qosCirInfos; }
 * 
 * public void setQosCirInfos(List<QosCirInfo> qosCirInfos) { this.qosCirInfos =
 * qosCirInfos; }
 * 
 * public String getSignaling() { return signaling; }
 * 
 * public void setSignaling(String signaling) { this.signaling = signaling; }
 * 
 * }
 * 
 * public class L2VpnMartiniInfos extends VRFConfiguration implements
 * Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = -2849964424669804396L; private
 * String vsiName; private String vsiId; private String signaling; private
 * String peers; private String description;
 * 
 * public L2VpnMartiniInfos() {
 * 
 * }
 * 
 * public L2VpnMartiniInfos(String vsiName, String vsiId, String signaling,
 * String description, String mode, String cos, String color, String domain,
 * String peers, List<QosCirInfo> qosCirInfos) { super(); this.vsiName =
 * vsiName; this.vsiId = vsiId; this.signaling = signaling; this.description =
 * description; this.mode = mode; this.cos = cos; this.color = color;
 * this.domain = domain; this.peers = peers; this.qosCirInfos = qosCirInfos; }
 * 
 * public String getVsiName() { return vsiName; }
 * 
 * public void setVsiName(String vsiName) { this.vsiName = vsiName; }
 * 
 * public String getVsiId() { return vsiId; }
 * 
 * public void setVsiId(String vsiId) { this.vsiId = vsiId; }
 * 
 * public String getSignaling() { return signaling; }
 * 
 * public void setSignaling(String signaling) { this.signaling = signaling; }
 * 
 * public String getDescription() { return description; }
 * 
 * public void setDescription(String description) { this.description =
 * description; }
 * 
 * public String getPeers() { return peers; }
 * 
 * public void setPeers(String peers) { this.peers = peers; }
 * 
 * public List<QosCirInfo> getQosCirInfos() { return qosCirInfos; }
 * 
 * public void setQosCirInfos(List<QosCirInfo> qosCirInfos) { this.qosCirInfos =
 * qosCirInfos; }
 * 
 * }
 * 
 * public enum OspfCommandName { bfdAllInterfaces("bfd all-interfaces"),
 * defaultRouteAdvertise("default-route-advertise"),
 * importRoute("import-route"), silentInterface("silent-interface"),
 * spfScheduleInterval( "spf-schedule-interval"),
 * lsaOriginateInterval("lsa-originate-interval"),
 * lsaArrivalInterval("lsa-arrivalInterval"),
 * gracefulRestart("graceful-restart"); public String value;
 * 
 * private OspfCommandName(String value) { this.value = value; }
 * 
 * public String toString() { return this.value; } }
 * 
 * public List<MwConfiguartionInfo> getMwConfiguartionInfos() { return
 * mwConfiguartionInfos; }
 * 
 * public void setMwConfiguartionInfos(List<MwConfiguartionInfo>
 * mwConfiguartionInfos) { this.mwConfiguartionInfos = mwConfiguartionInfos; }
 * 
 * public class MwConfiguartionInfo implements Serializable {
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = 7425245795835088430L; // General
 * Information private String node1InternalId, node2InternalId; private String
 * node1Id; private String node1Name; private String node1Model; private String
 * node1Ip; private String site1Id; private String site1Name; private String
 * site1Address; private String node2Id; private String node2Name; private
 * String node2Model; private String node2Ip; private String site2Id; private
 * String site2Name; private String site2Address;
 * 
 * // Boards private String srn1; private String sn1; private String ssn1;
 * private String pn1; private String boardType1; private String xpicSn1;
 * private String srn2; private String sn2; private String ssn2; private String
 * pn2; private String boardType2; private String xpicSn2;
 * 
 * // civil work private MwLinkCivilWorkData mwLinkCivilWorkData; // Frequency
 * Plan private MwLinkFrequencyPlanData mwLinkFrequencyPlanData;
 * 
 * private String name; private int cabinetIndex1; private int shelfIndex1;
 * private int cabinetIndex2; private int shelfIndex2; private String
 * shelfType1; private String shelfType2; private boolean hasGeneralInfo =
 * false; private boolean hasBoardsInfo = false; private boolean hasEquipmLayout
 * = false;
 * 
 * private List<BoardCaptionInfo> boardCaptionInfos1 = new
 * ArrayList<NodeCommissioningReportModel.BoardCaptionInfo>(); private
 * List<BoardCaptionInfo> boardCaptionInfos2 = new
 * ArrayList<NodeCommissioningReportModel.BoardCaptionInfo>();
 * 
 * public String getNode1Id() { return node1Id; }
 * 
 * public void setNode1Id(String node1Id) { this.node1Id = node1Id; }
 * 
 * public String getNode1Name() { return node1Name; }
 * 
 * public void setNode1Name(String node1Name) { this.node1Name = node1Name; }
 * 
 * public String getNode1Model() { return node1Model; }
 * 
 * public void setNode1Model(String node1Model) { this.node1Model = node1Model;
 * }
 * 
 * public String getNode1Ip() { return node1Ip; }
 * 
 * public void setNode1Ip(String node1Ip) { this.node1Ip = node1Ip; }
 * 
 * public String getSite1Id() { return site1Id; }
 * 
 * public void setSite1Id(String site1Id) { this.site1Id = site1Id; }
 * 
 * public String getSite1Name() { return site1Name; }
 * 
 * public void setSite1Name(String site1Name) { this.site1Name = site1Name; }
 * 
 * public String getSite1Address() { return site1Address; }
 * 
 * public void setSite1Address(String site1Address) { this.site1Address =
 * site1Address; }
 * 
 * public String getNode2Id() { return node2Id; }
 * 
 * public void setNode2Id(String node2Id) { this.node2Id = node2Id; }
 * 
 * public String getNode2Name() { return node2Name; }
 * 
 * public void setNode2Name(String node2Name) { this.node2Name = node2Name; }
 * 
 * public String getNode2Model() { return node2Model; }
 * 
 * public void setNode2Model(String node2Model) { this.node2Model = node2Model;
 * }
 * 
 * public String getNode2Ip() { return node2Ip; }
 * 
 * public void setNode2Ip(String node2Ip) { this.node2Ip = node2Ip; }
 * 
 * public String getSite2Id() { return site2Id; }
 * 
 * public void setSite2Id(String site2Id) { this.site2Id = site2Id; }
 * 
 * public String getSite2Name() { return site2Name; }
 * 
 * public void setSite2Name(String site2Name) { this.site2Name = site2Name; }
 * 
 * public String getSite2Address() { return site2Address; }
 * 
 * public void setSite2Address(String site2Address) { this.site2Address =
 * site2Address; }
 * 
 * public String getSrn1() { return srn1; }
 * 
 * public void setSrn1(String srn1) { this.srn1 = srn1; }
 * 
 * public String getSn1() { return sn1; }
 * 
 * public void setSn1(String sn1) { this.sn1 = sn1; }
 * 
 * public String getSsn1() { return ssn1; }
 * 
 * public void setSsn1(String ssn1) { this.ssn1 = ssn1; }
 * 
 * public String getPn1() { return pn1; }
 * 
 * public void setPn1(String pn1) { this.pn1 = pn1; }
 * 
 * public String getBoardType1() { return boardType1; }
 * 
 * public void setBoardType1(String boardType1) { this.boardType1 = boardType1;
 * }
 * 
 * public String getXpicSn1() { return xpicSn1; }
 * 
 * public void setXpicSn1(String xpicSn1) { this.xpicSn1 = xpicSn1; }
 * 
 * public String getSrn2() { return srn2; }
 * 
 * public void setSrn2(String srn2) { this.srn2 = srn2; }
 * 
 * public String getSn2() { return sn2; }
 * 
 * public void setSn2(String sn2) { this.sn2 = sn2; }
 * 
 * public String getSsn2() { return ssn2; }
 * 
 * public void setSsn2(String ssn2) { this.ssn2 = ssn2; }
 * 
 * public String getPn2() { return pn2; }
 * 
 * public void setPn2(String pn2) { this.pn2 = pn2; }
 * 
 * public String getBoardType2() { return boardType2; }
 * 
 * public void setBoardType2(String boardType2) { this.boardType2 = boardType2;
 * }
 * 
 * public String getXpicSn2() { return xpicSn2; }
 * 
 * public void setXpicSn2(String xpicSn2) { this.xpicSn2 = xpicSn2; }
 * 
 * public MwLinkCivilWorkData getMwLinkCivilWorkData() { return
 * mwLinkCivilWorkData; }
 * 
 * public void setMwLinkCivilWorkData(MwLinkCivilWorkData mwLinkCivilWorkData) {
 * this.mwLinkCivilWorkData = mwLinkCivilWorkData; }
 * 
 * public MwLinkFrequencyPlanData getMwLinkFrequencyPlanData() { return
 * mwLinkFrequencyPlanData; }
 * 
 * public void setMwLinkFrequencyPlanData(MwLinkFrequencyPlanData
 * mwLinkFrequencyPlanData) { this.mwLinkFrequencyPlanData =
 * mwLinkFrequencyPlanData; }
 * 
 * public String getName() { return name; }
 * 
 * public void setName(String name) { this.name = name; }
 * 
 * public boolean isHasGeneralInfo() { return hasGeneralInfo; }
 * 
 * public void setHasGeneralInfo(boolean hasGeneralInfo) { this.hasGeneralInfo =
 * hasGeneralInfo; }
 * 
 * public boolean isHasBoardsInfo() { return hasBoardsInfo; }
 * 
 * public void setHasBoardsInfo(boolean hasBoardsInfo) { this.hasBoardsInfo =
 * hasBoardsInfo; }
 * 
 * public boolean isHasEquipmLayout() { return hasEquipmLayout; }
 * 
 * public void setHasEquipmLayout(boolean hasEquipmLayout) {
 * this.hasEquipmLayout = hasEquipmLayout; }
 * 
 * public int getCabinetIndex1() { return cabinetIndex1; }
 * 
 * public void setCabinetIndex1(int cabinetIndex1) { this.cabinetIndex1 =
 * cabinetIndex1; }
 * 
 * public int getShelfIndex1() { return shelfIndex1; }
 * 
 * public void setShelfIndex1(int shelfIndex1) { this.shelfIndex1 = shelfIndex1;
 * }
 * 
 * public int getCabinetIndex2() { return cabinetIndex2; }
 * 
 * public void setCabinetIndex2(int cabinetIndex2) { this.cabinetIndex2 =
 * cabinetIndex2; }
 * 
 * public int getShelfIndex2() { return shelfIndex2; }
 * 
 * public void setShelfIndex2(int shelfIndex2) { this.shelfIndex2 = shelfIndex2;
 * }
 * 
 * public String getShelfType1() { return shelfType1; }
 * 
 * public void setShelfType1(String shelfType1) { this.shelfType1 = shelfType1;
 * }
 * 
 * public String getShelfType2() { return shelfType2; }
 * 
 * public void setShelfType2(String shelfType2) { this.shelfType2 = shelfType2;
 * }
 * 
 * public List<BoardCaptionInfo> getBoardCaptionInfos1() { return
 * boardCaptionInfos1; }
 * 
 * public void setBoardCaptionInfos1(List<BoardCaptionInfo> boardCaptionInfos1)
 * { this.boardCaptionInfos1 = boardCaptionInfos1; }
 * 
 * public List<BoardCaptionInfo> getBoardCaptionInfos2() { return
 * boardCaptionInfos2; }
 * 
 * public void setBoardCaptionInfos2(List<BoardCaptionInfo> boardCaptionInfos2)
 * { this.boardCaptionInfos2 = boardCaptionInfos2; }
 * 
 * public String getNode1InternalId() { return node1InternalId; }
 * 
 * public void setNode1InternalId(String node1InternalId) { this.node1InternalId
 * = node1InternalId; }
 * 
 * public String getNode2InternalId() { return node2InternalId; }
 * 
 * public void setNode2InternalId(String node2InternalId) { this.node2InternalId
 * = node2InternalId; } }
 * 
 * public enum IsisCommandName {
 * 
 * areaAuthentificationMode("area-authentification-mode"), autCost("auto-cost"),
 * bandwidthReference("bandwidth-reference"),
 * bfdAllInterfaces("bfd all-interfaces"), circuitCost("circuit-cost"),
 * circuitDefaultTage( "circuit default-tag"), costStyle("cost-style"),
 * defaultRouteAdvertise("default-route-advertise"), description("description"),
 * domainAuthentificationMode( "domain-authentification-mode"),
 * filterPolicyExport("filter-policy export"),
 * filterPolicyImport("filter-policy import"), flashFlood("flash-flood"),
 * FRR("FRR"), frrPolicy("frr-policy"), gracefulRestart( "graceful-restart"),
 * importRoute("import-route"), importRouteIsis("importe-route isis"),
 * IsName("Is-name"), IsLevel("Is-level"), localMt("local-mt"),
 * localMtFilterPolicy( "local-mt filter-policy"),
 * logPeerChange("log-peer-change"), loopFreeAlternate("loop-free-alternate"),
 * lspFragmentsExtend("lsp-fragments-extend"), lspLength("lsp-length"),
 * maximumLoadBalancing( "maximum load-balancing"), NSAPNET("NSAP/NET"),
 * prefixPriority("prefix-priority"), setOverload("set-overload"),
 * snpAgentTrapEnableFeatureNameIsis(
 * "snp-agent trap enable feature-name isis"), spfPriority("spf-priority"),
 * spfSliceSize("spf-slice-size"), summary("summary"),
 * timerLspGeneration("timer lsp-generation"), timerLspMaxAge(
 * "timer lsp-max-age"), timerLspRefresh("timer lsp-refresh"),
 * timerSpf("timer-spf"), trafficEng("traffic-eng"),
 * virtualSystem("virtual-system"); public String value;
 * 
 * private IsisCommandName(String value) { this.value = value; }
 * 
 * public String toString() { return this.value; } }
 * 
 * public enum BgpUnicastCommand { autoFrr("Auto-frr"),
 * activeRouteAdviser("active-route-advertise"), bestRoute("Bestroute"),
 * clusterId("cluster-id"), defaultLocalPreference("default local-preference"),
 * defaultMed( "default med"), defaultRouteImported("Default-route-imported"),
 * filterPolicyImport("filter-policy import"),
 * filterPolicyExport("filter-policy export"), filterPolicyExportProtocol(
 * "filter-policy export Protocol"),
 * filterPolicyExportProcessId("filter-policy export Process-id"),
 * nextHopRecursiveLookupName("nexthop recursive-lookup"),
 * preference("preference");
 * 
 * public String value;
 * 
 * private BgpUnicastCommand(String value) { this.value = value; }
 * 
 * public String toString() { return this.value; } }
 * 
 * public enum BgpVplsCommand { clusterid("cluster-id"),
 * policyVpnTarget("policy vpn-target"),
 * extcommFilterNumber("extcomm-filter-number"),
 * extcommFilterName("extcomm-filter-name");
 * 
 * public String value;
 * 
 * private BgpVplsCommand(String value) { this.value = value; }
 * 
 * public String toString() { return this.value; } }
 * 
 * public class BgpPeerInfo implements Serializable {
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = 4723754097219734581L; private
 * String peer; private String peerCommand; private String value;
 * 
 * public BgpPeerInfo(String peer, String peerCommand, String value) { this.peer
 * = peer; this.peerCommand = peerCommand; this.value = value; }
 * 
 * public String getPeer() { return peer; }
 * 
 * public void setPeer(String peer) { this.peer = peer; }
 * 
 * public String getPeerCommand() { return peerCommand; }
 * 
 * public void setPeerCommand(String peerCommand) { this.peerCommand =
 * peerCommand; }
 * 
 * public String getValue() { return value; }
 * 
 * public void setValue(String value) { this.value = value; } }
 * 
 * public enum BgpVpnAttributes { vpn("vpn"), preference("preference"),
 * defaultRoute("default-route"), preferenceValue("preference value"); public
 * String value;
 * 
 * private BgpVpnAttributes(String value) { this.value = value; }
 * 
 * public String toString() { return this.value; } }
 * 
 * public enum BgpVpnImporteRouteAttributes { protocol("Protocol"),
 * processId("Process-id"), med("Med"), routePolicy("Route-policy"); public
 * String value;
 * 
 * private BgpVpnImporteRouteAttributes(String value) { this.value = value; }
 * 
 * public String toString() { return this.value; } }
 * 
 * public class BgpVpnInfo implements Serializable {
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = -7148192077915661482L; public
 * List<Attribute> attributes; private List<BgpVpnImporteRouteInfo>
 * importeRoutes; private List<BgpVpnAggregateInfo> aggregates;
 * 
 * public BgpVpnInfo() {
 * 
 * }
 * 
 * public List<Attribute> getAttributes() { return attributes; }
 * 
 * public void setAttributes(List<Attribute> attributes) { this.attributes =
 * attributes; }
 * 
 * public List<BgpVpnImporteRouteInfo> getImporteRoutes() { return
 * importeRoutes; }
 * 
 * public void setImporteRoutes(List<BgpVpnImporteRouteInfo> importeRoutes) {
 * this.importeRoutes = importeRoutes; }
 * 
 * public List<BgpVpnAggregateInfo> getAggregates() { return aggregates; }
 * 
 * public void setAggregates(List<BgpVpnAggregateInfo> aggregates) {
 * this.aggregates = aggregates; }
 * 
 * }
 * 
 * public class BgpVpnImporteRouteInfo implements Serializable {
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = -7114590816453928470L; public
 * List<Attribute> attributes; public String protocol; public String processId;
 * public String med; public String routePolicy;
 * 
 * public BgpVpnImporteRouteInfo() {
 * 
 * }
 * 
 * public List<Attribute> getAttributes() { return attributes; }
 * 
 * public void setAttributes(List<Attribute> attributes) { this.attributes =
 * attributes; }
 * 
 * public String getProtocol() { return protocol; }
 * 
 * public void setProtocol(String protocol) { this.protocol = protocol; }
 * 
 * public String getProcessId() { return processId; }
 * 
 * public void setProcessId(String processId) { this.processId = processId; }
 * 
 * public String getMed() { return med; }
 * 
 * public void setMed(String med) { this.med = med; }
 * 
 * public String getRoutePolicy() { return routePolicy; }
 * 
 * public void setRoutePolicy(String routePolicy) { this.routePolicy =
 * routePolicy; } }
 * 
 * public class BgpVpnAggregateInfo implements Serializable {
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = 7497997692336409078L; public
 * List<Attribute> attributes; public String address; public String length;
 * public String mask; public String asSet; public String attributePolicy;
 * public String detailSuppressed; public String originPolicy; public String
 * suppressPolicy;
 * 
 * public BgpVpnAggregateInfo() {
 * 
 * }
 * 
 * public List<Attribute> getAttributes() { return attributes; }
 * 
 * public void setAttributes(List<Attribute> attributes) { this.attributes =
 * attributes; }
 * 
 * public String getAddress() { return address; }
 * 
 * public void setAddress(String address) { this.address = address; }
 * 
 * public String getLength() { return length; }
 * 
 * public void setLength(String length) { this.length = length; }
 * 
 * public String getMask() { return mask; }
 * 
 * public void setMask(String mask) { this.mask = mask; }
 * 
 * public String getAsSet() { return asSet; }
 * 
 * public void setAsSet(String asSet) { this.asSet = asSet; }
 * 
 * public String getAttributePolicy() { return attributePolicy; }
 * 
 * public void setAttributePolicy(String attributePolicy) { this.attributePolicy
 * = attributePolicy; }
 * 
 * public String getDetailSuppressed() { return detailSuppressed; }
 * 
 * public void setDetailSuppressed(String detailSuppressed) {
 * this.detailSuppressed = detailSuppressed; }
 * 
 * public String getOriginPolicy() { return originPolicy; }
 * 
 * public void setOriginPolicy(String originPolicy) { this.originPolicy =
 * originPolicy; }
 * 
 * public String getSuppressPolicy() { return suppressPolicy; }
 * 
 * public void setSuppressPolicy(String suppressPolicy) { this.suppressPolicy =
 * suppressPolicy; } }
 * 
 * public enum BgpVpnV4Attribute {
 * 
 * autoFrr("auto-frr"), asPathIgnore("asPathIgnore"),
 * defaultLocalPreference("default local-preference"),
 * defaultMed("default-med"), importPolicy("filter-policy import"),
 * exportPolicy( "filter-policy export"),
 * nextHopRecursiveLookup("nexthop recursive-lookup"),
 * policyVpnTarget("policy vpn-target"), clusterId("cluster-id"),
 * rrFilter("extcomm-filter"); public String value;
 * 
 * private BgpVpnV4Attribute(String value) { this.value = value; }
 * 
 * public String toString() { return this.value; }
 * 
 * public static BgpVpnV4Attribute fromString(String value) { if(value!=null) {
 * if(value.equals("auto-frr")) return autoFrr; if(value.equals("asPathIgnore"))
 * return asPathIgnore; if(value.equals("default local-preference")) return
 * defaultLocalPreference; if(value.equals("default-med")) return defaultMed;
 * if(value.equals("filter-policy import")) return importPolicy;
 * if(value.equals("filter-policy export")) return exportPolicy;
 * if(value.equals("nexthop recursive-lookup")) return nextHopRecursiveLookup;
 * if(value.equals("policy vpn-target")) return policyVpnTarget;
 * if(value.equals("cluster-id")) return clusterId;
 * if(value.equals("extcomm-filter")) return rrFilter; } return null; } }
 * 
 * public enum BgpMainCommand { bgpASNumber("BGP AS Number"),
 * routerId("router-id"), gracefulRestart("graceful-restart"), group("group");
 * 
 * public String value;
 * 
 * private BgpMainCommand(String value) { this.value = value; }
 * 
 * public String toString() { return this.value; } }
 * 
 * public class ELineInfo implements Serializable {
 * 
 *//**
	* 
	*/
/*
 * private static final long serialVersionUID = -8045379441328389981L; private
 * String name, serviceId; private String startNode, startNodeInInterface;
 * private String endNode, endNodeOutInterface; private String inCVLan, inSVlan,
 * outCVlan, outSVLan; private String customer, siteComment, serviceType;
 * private List<ELineDetails> elineDetails = new
 * LinkedList<NodeCommissioningReportModel.ELineDetails>();
 * 
 * public String getName() { return name; }
 * 
 * public void setName(String name) { this.name = name; }
 * 
 * public String getServiceId() { return serviceId; }
 * 
 * public void setServiceId(String serviceId) { this.serviceId = serviceId; }
 * 
 * public String getStartNode() { return startNode; }
 * 
 * public void setStartNode(String startNode) { this.startNode = startNode; }
 * 
 * public String getStartNodeInInterface() { return startNodeInInterface; }
 * 
 * public void setStartNodeInInterface(String startNodeInInterface) {
 * this.startNodeInInterface = startNodeInInterface; }
 * 
 * public String getEndNode() { return endNode; }
 * 
 * public void setEndNode(String endNode) { this.endNode = endNode; }
 * 
 * public String getEndNodeOutInterface() { return endNodeOutInterface; }
 * 
 * public void setEndNodeOutInterface(String endNodeOutInterface) {
 * this.endNodeOutInterface = endNodeOutInterface; }
 * 
 * public String getInCVLan() { return inCVLan; }
 * 
 * public void setInCVLan(String inCVLan) { this.inCVLan = inCVLan; }
 * 
 * public String getInSVlan() { return inSVlan; }
 * 
 * public void setInSVlan(String inSVlan) { this.inSVlan = inSVlan; }
 * 
 * public String getOutCVlan() { return outCVlan; }
 * 
 * public void setOutCVlan(String outCVlan) { this.outCVlan = outCVlan; }
 * 
 * public String getOutSVLan() { return outSVLan; }
 * 
 * public void setOutSVLan(String outSVLan) { this.outSVLan = outSVLan; }
 * 
 * public List<ELineDetails> getElineDetails() { return elineDetails; }
 * 
 * public void setElineDetails(List<ELineDetails> elineDetails) {
 * this.elineDetails = elineDetails; }
 * 
 * public String getCustomer() { return customer; }
 * 
 * public void setCustomer(String customer) { this.customer = customer; }
 * 
 * public String getSiteComment() { return siteComment; }
 * 
 * public void setSiteComment(String siteComment) { this.siteComment =
 * siteComment; }
 * 
 * public String getServiceType() { return serviceType; }
 * 
 * public void setServiceType(String serviceType) { this.serviceType =
 * serviceType; }
 * 
 * }
 * 
 * public class ELineDetails implements Serializable {
 * 
 *//**
	* 
	*//*
		 * private static final long serialVersionUID = 1902422855050340112L; private
		 * String node, port, vlan;
		 * 
		 * public String getNode() { return node; }
		 * 
		 * public void setNode(String node) { this.node = node; }
		 * 
		 * public String getPort() { return port; }
		 * 
		 * public void setPort(String port) { this.port = port; }
		 * 
		 * public String getVlan() { return vlan; }
		 * 
		 * public void setVlan(String vlan) { this.vlan = vlan; }
		 * 
		 * }
		 * 
		 * public List<ELineInfo> getELineInfos() { return eLineInfos; }
		 * 
		 * public void setELineInfos(List<ELineInfo> eLineInfos) { this.eLineInfos =
		 * eLineInfos; }
		 * 
		 * public List<DecomissionedL3LinkInfo> getDecomissionedL3LinkInfos() { return
		 * decomissionedL3LinkInfos; }
		 * 
		 * public void setDecomissionedL3LinkInfos(List<DecomissionedL3LinkInfo>
		 * decomissionedL3LinkInfos) { this.decomissionedL3LinkInfos =
		 * decomissionedL3LinkInfos; }
		 * 
		 * public List<DecomissionedInterfaceInfo> getDecomissionedInterfaceInfos() {
		 * return decomissionedInterfaceInfos; }
		 * 
		 * public void setDecomissionedInterfaceInfos(List<DecomissionedInterfaceInfo>
		 * decomissionedInterfaceInfos) { this.decomissionedInterfaceInfos =
		 * decomissionedInterfaceInfos; }
		 * 
		 * public List<DecomissionedSubinterfaceInfo>
		 * getDecomissionedSubinterfaceInfos() { return decomissionedSubinterfaceInfos;
		 * }
		 * 
		 * public void
		 * setDecomissionedSubinterfaceInfos(List<DecomissionedSubinterfaceInfo>
		 * decomissionedSubinterfaceInfos) { this.decomissionedSubinterfaceInfos =
		 * decomissionedSubinterfaceInfos; }
		 * 
		 * public HashMap<String, List<FreeCommandInfo>> getTunnelMplsAdditionalInfo() {
		 * return tunnelMplsAdditionalInfo; }
		 * 
		 * public void setTunnelMplsAdditionalInfo(HashMap<String,
		 * List<FreeCommandInfo>> tunnelMplsAdditionalInfo) {
		 * this.tunnelMplsAdditionalInfo = tunnelMplsAdditionalInfo; }
		 * 
		 * public Collection<PhysicalRingConfiguration> getPhysicalRingConfigurations()
		 * { return physicalRingConfigurations; }
		 * 
		 * public void
		 * setPhysicalRingConfigurations(Collection<PhysicalRingConfiguration>
		 * physicalRingConfigurations) { this.physicalRingConfigurations =
		 * physicalRingConfigurations; }
		 * 
		 * public Collection<LogicalRingConfiguration> getLogicalRingConfigurations() {
		 * return logicalRingConfigurations; }
		 * 
		 * public void setLogicalRingConfigurations(Collection<LogicalRingConfiguration>
		 * logicalRingConfigurations) { this.logicalRingConfigurations =
		 * logicalRingConfigurations; }
		 * 
		 * public CustomerServiceInfo getCustomerServiceInfo() { return
		 * customerServiceInfo; }
		 * 
		 * public void setCustomerServiceInfo(CustomerServiceInfo customerServiceInfo) {
		 * this.customerServiceInfo = customerServiceInfo; }
		 * 
		 * }
		 * 
		 */