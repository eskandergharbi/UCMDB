package com.nettom.ace.ucmdb.domain.model.physicalconfiguration;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.NptObjectImpl;
import com.nettom.ace.ucmdb.domain.model.UserTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.AdminStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PortDirection;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TranceiverMode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionDirection;
import com.nettom.ace.ucmdb.domain.model.catalog.BoardTypePort;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance.INodeInterface;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.AuthenticationType;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.PortChannelMode;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithName;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.AbstractInterface.RingInterfaceConfiguration;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.CPOSChannelType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface;
import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine.ConnectorType;
import com.nettom.ace.ucmdb.domain.model.utils.VlanUtils;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;

public class NodeInterfaceBean extends NptObjectImpl<NodeInterface>
		implements INodeInterface, IElementWithAdditionalInfo, IElementWithName {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	private NodeInterface nodeInterface;
	private BoardBean boardBean;
	private InvNode node;
	private Boolean hasFunctionnality;
    private List<BoardTypePort> boardTypePorts;
    private String nodeId;
	public NodeInterfaceBean(String id) {
		this.nodeInterface = new NodeInterface();
		this.nodeInterface.setId(id);
	}

	public NodeInterfaceBean(BoardBean boardBean, NodeInterface nodeInterface) {
		this.boardBean = boardBean;
		this.nodeInterface = nodeInterface;
	}
 
	public NodeInterfaceBean(String nodeId, NodeInterface nodeInterface) {
		this.nodeId = nodeId;
		this.nodeInterface = nodeInterface;
	}
	public NodeInterfaceBean(BoardBean boardBean, int indexOnBoard, NodeInterfaceType nodeInterfaceType) {

		super();

		this.boardBean = boardBean;
		this.nodeInterface = new NodeInterface();
		this.setBoardId(boardBean.getID_NPT());
		setIndexOnBoard(indexOnBoard);
		setNodeState(InterfaceState.UP);
		setHasFunctionnality(true);
	}

	public NodeInterfaceBean(String nodeId, int indexOnBoard, NodeInterfaceType nodeInterfaceType) {

		super();

		this.nodeId = nodeId;
		this.nodeInterface = new NodeInterface();
		setIndexOnBoard(indexOnBoard);
		setNodeState(InterfaceState.UP);
		setHasFunctionnality(true);
	}

	public NodeInterfaceBean(BoardBean boardBean, int indexOnBoard, NodeInterfaceType nodeInterfaceType,
			boolean internal) {
		super();
		this.boardBean = boardBean;
		this.nodeInterface = new NodeInterface();
		setIndexOnBoard(indexOnBoard);
		setNodeState(InterfaceState.UP);
		setHasFunctionnality(true);
	}

	public NodeInterfaceBean(BoardBean boardBean, String id, int indexOnBoard, NodeInterfaceType nodeInterfaceType,
			Set<String> trLinkIds, InterfaceState interfaceState) {

		this(boardBean, indexOnBoard, nodeInterfaceType);

		setId(id);

		if (trLinkIds != null)
			nodeInterface.setTrlinks(trLinkIds);
		setNodeState(interfaceState);
		setHasFunctionnality(true);
	}

	@Override
	public String getId() {
		if (node != null && getKey() != null)

			return node.getId() + "-" + getKey();

		return nodeInterface.getId();
	}

	public void setId(String id) {
		this.nodeInterface.setId(id);
	}

	public PossibleNodeType getNodeType() {
		if (getBoardBean() != null)
			return getBoardBean().getNode().getNodeType();
		return node.getNodeType();
	}

	public void setNodeType(PossibleNodeType nodeType) {
		if (getBoardBean() != null && getBoardBean().getNode() != null)
			getBoardBean().getNode().setNodeType(nodeType);

		node.setNodeType(nodeType);
	}

	public InvNode getNode() {
		if (node != null)
			return node;
		if (getBoardBean() != null)
			return getBoardBean().getNode();
		return node;
	}

	public void setNode(InvNode node) {
		if (getBoardBean() != null)
			getBoardBean().setNode(node);
		this.node = node;
	}

	public int getCabinet() {
		return boardBean.getCabinet();
	}

	public void setCabinet(int cabinet) {
		if (getBoardBean() != null)
			boardBean.setCabinet(cabinet);
	}

	public int getShelf() {
		return boardBean.getShelf();
	}

	public void setShelf(int shelf) {
		if (boardBean != null)
			boardBean.setShelf(shelf);
	}

	public Integer getIndexOnCartRidge() {
		return boardBean.getIndexOnCartRidge();
	}

	public int getSlot() {
		return boardBean.getSlot();
	}

	public void setSlot(int slot) {
		if (boardBean != null)
			boardBean.setSlot(slot);
	}

	public int getIndexOnSlot() {
		return boardBean.getIndexOnSlot();
	}

	public void setIndexOnSlot(int indexOnSlot) {
		if (boardBean != null)
			boardBean.setIndexOnSlot(indexOnSlot);
	}

	public int getIndexOnBoard() {
		return nodeInterface.getInterfaceIndex();
	}

	public void setIndexOnBoard(int indexOnBoard) {
		if (nodeInterface != null)
			this.nodeInterface.setInterfaceIndex(indexOnBoard);
	}

	public String getNodeInterfaceName() {
		return nodeInterface.getInterfaceName();
	}

	public static String getActualInterfaceCaption(String interfaceCaption) {
		if (interfaceCaption == null || interfaceCaption.isEmpty())
			return interfaceCaption;

		for (String interfaceType : NptConstants.NODE_INTERFACES_TYPES) {
			interfaceCaption = interfaceCaption.replaceAll(interfaceType,
					interfaceType + NptConstants.NODE_INTERFACE_TYPE_SEPERATOR);
		}
		return interfaceCaption;
	}

	public String getInterfaceCaption() {
		return "";
	}

	public void setNodeInterfaceName(String nodeInterfaceName) {
		this.nodeInterface.setInterfaceName(nodeInterfaceName);
	}

	@Override
	public NodeInterfaceType getInterfaceType() {
		return nodeInterface.getInterfaceType();
	}

	public void setInterfaceType(NodeInterfaceType nodeInterfaceType) {
		this.nodeInterface.setInterfaceType(nodeInterfaceType);
	}

	public UserTypes.InterfaceState getNodeState() {
		return nodeInterface.getNodeState();
	}

	public void setNodeState(UserTypes.InterfaceState state) {
		nodeInterface.setNodeState(state);
	}

	public String getIpData() {
		return nodeInterface.getIpData();
	}

	public void setIpData(String ip) {
		nodeInterface.setIpData(ip);
	}

	public String getVlanId() {
		return nodeInterface.getVlanId();
	}

	public String getCVlanId() {
		return nodeInterface.getCVlanId();
	}

	public void setVlanId(String vlanID) {
		nodeInterface.setVlanId(vlanID);
	}

	public void setCVlanId(String vlanID) {
		nodeInterface.setCVlanId(vlanID);
	}

	public String getVlanSetTrunk() {
		return nodeInterface.getVlanSetTrunk();
	}

	public void setVlanSetTrunk(String vlanSetTrunk) {
		nodeInterface.setVlanSetTrunk(vlanSetTrunk);
	}

	public String getPhysicalAddress() {
		return nodeInterface.getPhysicalAddress();
	}

	public void setPhysicalAddress(String physicalAddress) {
		nodeInterface.setPhysicalAddress(physicalAddress);
	}

	public String getExternalStateDescription() {
		return nodeInterface.getExternalStateDescription();
	}

	public void setExternalStateDescription(String externalStateDescription) {
		nodeInterface.setExternalStateDescription(externalStateDescription);
	}

	public UserTypes.PossibleIsisLevel getPossibleLevel() {
		return nodeInterface.getPossibleLevel();
	}

	public void setPossibleLevel(UserTypes.PossibleIsisLevel level) {
		nodeInterface.setPossibleLevel(level);
	}

	public String getSfpDescription() {
		return this.nodeInterface.getSfpDescription();
	}

	public void setSfpDescription(String sfpDescription) {
		this.nodeInterface.setSfpDescription(sfpDescription);
	}

	public UserTypes.AdminStatus getAdminStatus() {

		AdminStatus adminStatus = nodeInterface.getAdminStatus();

		return adminStatus == null ? AdminStatus.NOSHUTDOWN : adminStatus;
	}

	public void setAdminStatus(UserTypes.AdminStatus adminStatus) {
		this.nodeInterface.setAdminStatus(adminStatus);
	}

	public String getBoardId() {
		if (nodeInterface.getNodeBoardId() != null)
			return nodeInterface.getNodeBoardId();
		return getBoardBean().getId_Npt();
	}

	public void setBoardId(String boardId) {
		nodeInterface.setNodeBoardId(boardId);
	}

	public boolean isDown() {

		if (nodeInterface.getNodeState() != null && (nodeInterface.getNodeState() == InterfaceState.DOWN
				|| nodeInterface.getNodeState() == InterfaceState.DOWNDISABLED
				|| nodeInterface.getNodeState() == InterfaceState.DOWNERRDISABLED
				|| nodeInterface.getNodeState() == InterfaceState.DOWNFAULTY
				|| nodeInterface.getNodeState() == InterfaceState.DOWNMONITORING
				|| nodeInterface.getNodeState() == InterfaceState.DOWNNOTCONNECTED))
			return true;
		else
			return false;
	}

	public Collection<SubInterface> getSubInterfaces() {
		return nodeInterface.getSubInterfaces();
	}

	public void setSubInterfaces(Collection<SubInterface> subInterfaces) {
		nodeInterface.setSubInterfaces(subInterfaces);
	}

	public NodeInterface getNodeInterface() {
		return nodeInterface;
	}

	public void setNodeInterface(NodeInterface nodeInterface) {
		this.nodeInterface = nodeInterface;
	}

	public TransmissionDirection getTransmissionDirection() {
		return nodeInterface.getTransmissionDirection();
	}

	public void setDirection(TransmissionDirection direction) {
		nodeInterface.setTransmissionDirection(direction);
	}

	public String getLambdaName() {
		return nodeInterface.getLambdaName();
	}

	public void setLambdaName(String lambdaName) {
		this.nodeInterface.setLambdaName(lambdaName);
	}

	public PortDirection getPortDirection() {
		return nodeInterface.getPortDirection();
	}

	public void setPortDirection(PortDirection portDirection) {
		this.nodeInterface.setPortDirection(portDirection);
	}

	public String getDescription() {
		return this.nodeInterface.getDescription();
	}

	public void setDescription(String description) {
		this.nodeInterface.setDescription(description);
	}

	public String getIpOspfCost() {
		return this.nodeInterface.getIpOspfCost();
	}

	public void setIpOspfCost(String ipOspfCost) {
		this.nodeInterface.setIpOspfCost(ipOspfCost);
	}

	public String getCapacity() {
		return this.nodeInterface.getCapacity();
	}

	public void setCapacity(String capacity) {
		this.nodeInterface.setCapacity(capacity);
	}

	public OspConnection getBackConnection() {
		return nodeInterface.getBackConnection();
	}

	

	public OspConnection getFrontConnection() {
		return nodeInterface.getFrontConnection();
	}

	

	@Override
	public String toString() {
		return getKey();
	}

	public String getValue() {
//		String name = "";
//		
//		if(getInterfaceType() != null)
//			name += getInterfaceType() + " ";
//		
//		name += getKey();
//		
//		return name;

		StringBuffer name = new StringBuffer("");

		if (getInterfaceType() != null)
			name.append(getInterfaceType()).append(" ");

		name.append(getKey());

		return name.toString();
	}

	public String getKey() {
		if (getIndexOnCartRidge() != null)
			return getInterfaceKey(getCabinet(), getShelf(), getIndexOnCartRidge(), getSlot(), getIndexOnSlot(),
					getIndexOnBoard());
		return getInterfaceKey(getCabinet(), getShelf(), getSlot(), getIndexOnSlot(), getIndexOnBoard());
	}

	public static String getInterfaceKey(int cabinet, int shelf, int slot, int board, int port) {
		StringBuffer key = new StringBuffer("");
		key.append(cabinet).append("/");
		key.append(shelf).append("/");
		key.append(slot).append("/");
		key.append(board).append("/");
		key.append(port);
		return key.toString();
	}

	public static String getInterfaceKey(int cabinet, int shelf, Integer indexOnCartRidge, int slot, int board,
			int port) {

		String key = "";
		key += cabinet + "/";
		key += shelf + "/";
		if (indexOnCartRidge != null)
			key += indexOnCartRidge + "/";
		key += slot + "/";
		key += board + "/";
		key += port;
		return key;
	}

	@Override
	public int compareTo(Object nodeInterfaceBean) {
		if (nodeInterfaceBean != null) {
			NodeInterfaceBean o = (NodeInterfaceBean) nodeInterfaceBean;
			if (o.getNode() != null && getNode() != null)
				if (!getNode().getName().equals(o.getNode().getName()))
					return getNode().getName().compareTo(o.getNode().getName());

			if (getInterfaceType() == null)
				return -1;

			else if (o.getInterfaceType() == null)
				return 1;

			else if (getInterfaceType().toString().equals(o.getInterfaceType().toString())) {
				if (getCabinet() > o.getCabinet())
					return 1;

				if (getCabinet() < o.getCabinet())
					return -1;

				if (getShelf() > o.getShelf())
					return 1;

				if (getShelf() < o.getShelf())
					return -1;

				if (getSlot() > o.getSlot())
					return 1;

				if (getSlot() < o.getSlot())
					return -1;

				if (getIndexOnSlot() > o.getIndexOnSlot())
					return 1;
				if (getIndexOnSlot() < o.getIndexOnSlot())
					return -1;

				if (getIndexOnBoard() > o.getIndexOnBoard())
					return 1;
				if (getIndexOnBoard() < o.getIndexOnBoard())
					return -1;

				return 0;
			} else
				return getInterfaceType().toString().compareTo(o.getInterfaceType().toString());
		}

		return 1;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((getKey() == null) ? 0 : getKey().hashCode());
		result = prime * result + ((getNode() == null) ? 0 : getNode().hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {

		if (obj == null)
			return false;

		if (!(obj instanceof NodeInterfaceBean))
			return false;

		NodeInterfaceBean interface2 = (NodeInterfaceBean) obj;

		if (getNode() == null || interface2.getNode() == null)
			return getKey().equals(interface2.getKey());

		return (getKey().equals(interface2.getKey()) && getNode().equals(interface2.getNode()));
	}

	public BoardBean getBoardBean() {
		return boardBean;
	}

	public void setBoardBean(BoardBean boardBean) {
		this.boardBean = boardBean;
	}

	public boolean isShutdown() {

		AdminStatus adminStatus = getAdminStatus();

		if (adminStatus == null)

			return false;

		if (adminStatus.toInt() == AdminStatus.SHUTDOWN.toInt())

			return true;

		return false;

	}

	public boolean isConfigured() {
		boolean hasVLanId = getVlanId() == null ? false : true;
		boolean hasIp = getIpData() == null ? false : true;
		boolean hasSubInterface = (getSubInterfaces() == null || getSubInterfaces().size() == 0) ? false : true;
		boolean description = (getDescription() == null || (getDescription().trim().isEmpty())) ? false : true;
		boolean hasIpV6 = getIpDataV6() == null ? false : true;
		boolean hasLinkLocal = getLinkLocalAddress() == null ? false : true;
		return (hasVLanId || hasIp || hasSubInterface || description || hasIpV6 || hasLinkLocal);
	}

	public void setShutDown(boolean isShutDown) {

		if (isShutDown)
			nodeInterface.setAdminStatus(AdminStatus.SHUTDOWN);
		else
			nodeInterface.setAdminStatus(AdminStatus.NOSHUTDOWN);
	}

	public String getRouteMap() {
		return nodeInterface.getRouteMap();
	}

	public void setRouteMap(String routeMap) {
		nodeInterface.setRouteMap(routeMap);
	}

	public Set<String> getTrlinkIds() {

		return nodeInterface.getTrlinkIds();
	}

	public void addTrlink(String id) {
		nodeInterface.addTrlink(id);

	}

	public void removeTrlink(String id) {
		nodeInterface.removeTrlink(id);
	}

	/**
	 * @return false if List contains trlink id is null or size ==0
	 */
	public boolean hasConnection() {
		return nodeInterface.hasConnection();
	}

	public String getFirstLinkId() {
		if (hasConnection())
			return getTrlinkIds().iterator().next();
		return "";
	}

	/**
	 * @param linkIds
	 * @return String if the 2 interfaces have a common link, method return the link
	 *         id. null if no common link find between the 2 interfaces
	 */
	public String getCommonLink(Set<String> linkIds) {
		return nodeInterface.getCommonLink(linkIds);
	}

	public boolean trlinIdsContains(String linkId) {
		return getTrlinkIds().contains(linkId);
	}

	public Boolean getHasFunctionnality() {

		if (hasFunctionnality != null)
			return hasFunctionnality;

		return true;
	}

	public void setHasFunctionnality(Boolean hasFunctionnality) {
		this.hasFunctionnality = hasFunctionnality;
	}

	public Float getMinOptPwrOutput() {
		return nodeInterface.getMinOptPwrOutput();
	}

	public Float getMinOptRecSensibility() {
		return nodeInterface.getMinOptRecSensibility();
	}

	public String getAcronym() {
		return nodeInterface.getAcronym();
	}

	public String getPartnumber() {
		return nodeInterface.getPartnumber();
	}

	public String getSoftwareVersion() {
		return nodeInterface.getSoftwareVersion();
	}

	public String getTransceiverDesc() {
		return nodeInterface.getTransceiverDesc();
	}

	public String getSerial() {
		return nodeInterface.getSerial();
	}

	public Integer getChannel() {
		return nodeInterface.getChannel();
	}

	public Float getDispersionTolerance() {
		return nodeInterface.getDispersionTolerance();
	}

	public Float getMaxOpPwrOutput() {
		return nodeInterface.getMaxOpPwrOutput();
	}

	public Float getMaxOptRecSensibility() {
		return nodeInterface.getMaxOptRecSensibility();
	}

	public Float getMaxOutExtinction() {
		return nodeInterface.getMaxOutExtinction();
	}

	public Float getMaxPwrConsumption() {
		return nodeInterface.getMaxPwrConsumption();
	}

	public Float getMinOutExtinction() {
		return nodeInterface.getMinOutExtinction();
	}

	public Float getMinPwrConsumption() {
		return nodeInterface.getMinPwrConsumption();
	}

	public ConnectorType getConnector() {
		return nodeInterface.getConnector();
	}

	public TranceiverMode getMode() {
		return nodeInterface.getMode();
	}

	public Float getLoss() {
		return nodeInterface.getLoss();
	}

	public Float getOsnrTolerance() {
		return nodeInterface.getOsnrTolerance();
	}

	public Float getChromaticDispersion() {
		return nodeInterface.getChromaticDispersion();
	}

	public Float getFrequency() {
		return nodeInterface.getFrequency();
	}

	public Integer getLambda() {
		return nodeInterface.getLambda();
	}

	public Float getDistance() {
		return nodeInterface.getDistance();
	}

	public void setMinOptPwrOutput(Float minOptPwrOutput) {
		nodeInterface.setMinOptPwrOutput(minOptPwrOutput);
	}

	public void setMinOptRecSensibility(Float minOptRecSensibility) {
		nodeInterface.setMinOptRecSensibility(minOptRecSensibility);
	}

	public void setAcronym(String acronym) {
		nodeInterface.setAcronym(acronym);
	}

	public void setPartnumber(String partnumber) {
		nodeInterface.setPartnumber(partnumber);
	}

	public void setSoftwareVersion(String softwareVersion) {
		nodeInterface.setSoftwareVersion(softwareVersion);
	}

	public void setTransceiverDesc(String transceiverDesc) {
		nodeInterface.setTransceiverDesc(transceiverDesc);
	}

	public void setSerial(String serial) {
		nodeInterface.setSerial(serial);
	}

	public void setChannel(Integer channel) {
		nodeInterface.setChannel(channel);
	}

	public void setCPOSChannelType(CPOSChannelType channelType) {
		nodeInterface.setCposChannelType(channelType);
	}

	public CPOSChannelType getCPOSChannelType() {
		return nodeInterface.getCposChannelType();
	}

	public void setDispersionTolerance(Float dispersionTolerance) {
		nodeInterface.setDispersionTolerance(dispersionTolerance);
	}

	public void setMaxOpPwrOutput(Float maxOpPwrOutput) {
		nodeInterface.setMaxOpPwrOutput(maxOpPwrOutput);
	}

	public void setMaxOptRecSensibility(Float maxOptRecSensibility) {
		nodeInterface.setMaxOptRecSensibility(maxOptRecSensibility);
	}

	public void setMaxOutExtinction(Float maxOutExtinction) {
		nodeInterface.setMaxOutExtinction(maxOutExtinction);
	}

	public void setMaxPwrConsumption(Float maxPwrConsumption) {
		nodeInterface.setMaxPwrConsumption(maxPwrConsumption);
	}

	public void setMinOutExtinction(Float minOutExtinction) {
		nodeInterface.setMinOutExtinction(minOutExtinction);
	}

	public void setMinPwrConsumption(Float minPwrConsumption) {
		nodeInterface.setMinPwrConsumption(minPwrConsumption);
	}

	public void setConnector(ConnectorType connector) {
		nodeInterface.setConnector(connector);
	}

	public void setMode(TranceiverMode mode) {
		nodeInterface.setMode(mode);
	}

	public void setLoss(Float loss) {
		nodeInterface.setLoss(loss);
	}

	public void setOsnrTolerance(Float osnrTolerance) {
		nodeInterface.setOsnrTolerance(osnrTolerance);
	}

	public void setChromaticDispersion(Float chromaticDispersion) {
		nodeInterface.setChromaticDispersion(chromaticDispersion);
	}

	public void setFrequency(Float frequency) {
		nodeInterface.setFrequency(frequency);
	}

	public void setLambda(Integer lambda) {
		nodeInterface.setLambda(lambda);
	}

	public void setDistance(Float distance) {
		nodeInterface.setDistance(distance);
	}

	@Override
	public String getID_NPT() {
		return getId();
	}

	public String getName() {
		return getNodeInterfaceName();
	}

	@Override
	@Transient
	public String getEntryName() {
		return getName();
	}

	@Override
	@Transient
	public String getNptName() {
		return getName();
	}

	@Override
	public NodeInterface getNptView() {
		return getNodeInterface();
	}

	public String getNodeInterfaceStatus() {
		return nodeInterface.getNodeInterfaceStatus();
	}

	public void setNodeInterfaceStatus(String nodeInterfaceStatus) {
		nodeInterface.setNodeInterfaceStatus(nodeInterfaceStatus);
	}

	@Override
	public Integer getInterfaceIndex() {
		return nodeInterface.getInterfaceIndex();
	}

	public String getPortChannelId() {
		return nodeInterface.getPortChannelId();
	}

	public void setPortChannelId(String portChannelId) {
		nodeInterface.setPortChannelId(portChannelId);
	}

	public PortChannelMode getPortChannelMode() {
		return nodeInterface.getPortChannelMode();
	}

	public void setPortChannelMode(PortChannelMode portChannelMode) {
		nodeInterface.setPortChannelMode(portChannelMode);
	}

//	public NodeInterfaceProtectionResult fillNodeInterfaceProtectionResult()
//	{
//		String interfacekey = getKey();
//		String portCaption = getPortCaption();
//		NodeInterfaceProtectionResult oResult = new NodeInterfaceProtectionResult(portCaption, PortStatus.WITHOUTSTATUS, null, getNode().getID_NPT());
//		if(getNode().getTelPhyInfo().getInterfaceProtectionList() != null)
//		{
//			for(InterfaceProtection o : getNode().getTelPhyInfo().getInterfaceProtectionList())
//			{
//				if(o.getMainInterfaceKey().equals(interfacekey))
//				{
//					oResult = new NodeInterfaceProtectionResult(portCaption, PortStatus.MAIN, o, getNode().getID_NPT());
//					break;
//				}
//				if(o.getAssociatedInterfaceKey().equals(interfacekey))
//				{
//					oResult = new NodeInterfaceProtectionResult(portCaption, PortStatus.PROTECTION, o, getNode().getID_NPT());
//					break;
//				}
//			}
//		}
//		return oResult;
//	}

	public Float getActualDemandsMbps() {
		return nodeInterface.getActualDemandsMbps();
	}

	public void setActualDemandsMbps(Float actualDemandsMbps) {
		this.nodeInterface.setActualDemandsMbps(actualDemandsMbps);
	}

	public Boolean getEnableMplsConfiguration() {
		return nodeInterface.getEnableMplsConfiguration();
	}

	public void setEnableMplsConfiguration(Boolean enableMplsConfiguration) {
		nodeInterface.setEnableMplsConfiguration(enableMplsConfiguration);
	}

	public Boolean getEnableMplsLdp() {
		return nodeInterface.getEnableMplsLdp();
	}

	public void setEnableMplsLdp(Boolean enableMplsLdp) {
		nodeInterface.setEnableMplsLdp(enableMplsLdp);
	}

	public Integer getDelay() {
		return nodeInterface.getDelay();
	}

	public void setDelay(Integer delay) {
		nodeInterface.setDelay(delay);
	}

	public Integer getEnableMtu() {
		return nodeInterface.getEnableMtu();
	}

	public void setEnableMtu(Integer enableMtu) {
		nodeInterface.setEnableMtu(enableMtu);
	}

	public Boolean getMplsTsvpTe() {
		return nodeInterface.getMplsTsvpTe();
	}

	public void setMplsTsvpTe(Boolean mplsTsvpTe) {
		nodeInterface.setMplsTsvpTe(mplsTsvpTe);
	}

	public AuthenticationType getAuthentication() {
		return nodeInterface.getAuthentication();
	}

	public void setAuthentication(AuthenticationType authentication) {
		nodeInterface.setAuthentication(authentication);
	}

	public String getAuthenticationKey() {
		return nodeInterface.getAuthenticationKey();
	}

	public void setAuthenticationKey(String authenticationKey) {
		nodeInterface.setAuthenticationKey(authenticationKey);
	}

	public String getKeychainName() {
		return nodeInterface.getKeychainName();
	}

	public void setKeychainName(String keychainName) {
		nodeInterface.setKeychainName(keychainName);
	}

	public Boolean getEnableHello() {
		return nodeInterface.getEnableHello();
	}

	public void setEnableHello(Boolean enableHello) {
		nodeInterface.setEnableHello(enableHello);
	}

	public Boolean getEnableMplsTe() {
		return nodeInterface.getEnableMplsTe();
	}

	public void setEnableMplsTe(Boolean enableMplsTe) {
		nodeInterface.setEnableMplsTe(enableMplsTe);
	}

	public Integer getMplsl2vcId() {
		return nodeInterface.getMplsl2vcId();
	}

	public void setMplsl2vcIp(Integer id) {
		nodeInterface.setMplsl2vcId(id);
	}

	public String getMplsl2vcIp() {
		return nodeInterface.getMplsL2vcIp();
	}

	public void setMplsl2cvIp(String ip) {
		nodeInterface.setMplsL2vcIp(ip);
	}

	public String getDumpsScript() {
		return nodeInterface.getDumpsScript();
	}

	public void setDumpsScript(String dumpsScript) {
		nodeInterface.setDumpsScript(dumpsScript);
	}

	public String getCommandLine() {
		return nodeInterface.getCommandLine();
	}

	public void setCommandLine(String commandLine) {
		nodeInterface.setCommandLine(commandLine);
	}

	@Override
	public String getElementName() {
		return getName();
	}

	@Override
	public String getElementId() {
		return getID_NPT();
	}

	public boolean isTransceiver() {
		return getNptView().isTransceiver();
	}

	public String getRealPortName() {
		return nodeInterface.getRealPortName();
	}

	public void setRealPortName(String realPortName) {
		nodeInterface.setRealPortName(realPortName);
	}

	public TreeSet<Integer> getInterfaceVlans() {
		return nodeInterface.getInterfaceVlans();
	}

	public void removeVlans(String vlans) {

		String vlanString = VlanUtils.updateVlans(vlans, null, getVlanId(), getVlanSetTrunk());
		setVlanId(null);
		setCVlanId(null);
		setVlanSetTrunk(vlanString);
	}

	public void addVlans(String vlans) {

		String vlanString = VlanUtils.updateVlans(null, vlans, getVlanId(), getVlanSetTrunk());
		setVlanId(null);
		setCVlanId(null);
		setVlanSetTrunk(vlanString);
	}

	public String getMaxModulation() {
		return nodeInterface.getMaxModulation();
	}

	public void setMaxModulation(String maxModulation) {
		nodeInterface.setMaxModulation(maxModulation);
	}

	public String getLogicalPortName() {
		return nodeInterface.getLogicalPortName();
	}

	public void setLogicalPortName(String logicalPortName) {
		this.nodeInterface.setLogicalPortName(logicalPortName);
	}

	public boolean isStm() {
		return false; // getInterfaceType().isStmType();
	}

	public NodeInterfaceType getInterfaceTypeOrDefault(NodeInterfaceType interfaceType) {

		if (nodeInterface.getInterfaceType() != null)
			return nodeInterface.getInterfaceType();
		return interfaceType;
	}

	@Override
	public boolean hasAdditionalInfo() {
		return false;
	}

	public String getStationName() {
		return nodeInterface.getStationName();
	}

	public void setStationName(String stationName) {
		this.nodeInterface.setStationName(stationName);
	}

	public Integer getLogicalInterface() {
		return nodeInterface.getLogicalInterface();
	}

	public void setLogicalInterface(int logicalInterface) {
		this.nodeInterface.setLogicalInterface(logicalInterface);
	}

	public RingInterfaceConfiguration getPhysicalInterface() {
		return nodeInterface.getPhysicalInterface();
	}

	public void setPhysicalInterface(RingInterfaceConfiguration physicalInterface) {
		this.nodeInterface.setPhysicalInterface(physicalInterface);
	}

	@Override
	public String getIpDataV6() {
		return nodeInterface.getIpDataV6();
	}

	public void setIpDataV6(String ip) {
		nodeInterface.setIpDataV6(ip);
	}

	@Override
	public String getLinkLocalAddress() {
		return nodeInterface.getLinkLocalAddress();
	}

	public void setLinkLocalAddress(String linkLocalAddress) {
		nodeInterface.setLinkLocalAddress(linkLocalAddress);
	}

	public String getElementAdditionalInfoKey() {
		return getNode().getObjectId() + "/c" + getCabinet() + "/sh" + getShelf() + "/s" + getSlot() + "/sb"
				+ getIndexOnSlot() + "/p" + getIndexOnBoard();
	}

	public String getConnectionFormatId() {

		if (getNode() != null)
			return getNode().getId() + "-" + getKey();
		return getKey();
	}
	public String getNodeInterfaceNameWithTechnology(){
		NodeInterfaceType interfaceType = getInterfaceType();
		String name = getNodeInterfaceName();
		String customName = "";
		
		if(interfaceType.toString().equals(NodeInterfaceType.COMBO.toString()))
		{
			String technologiesCode = getNodeInterfaceTechnologies();
			if(technologiesCode != null && !technologiesCode.isEmpty())
			customName = name.replace(NodeInterfaceType.COMBO.toString(), technologiesCode);
		}
		if(!customName.isEmpty())
		{
			return customName;
		}
		if(!name.isEmpty())
		return name;
		return getKey(); 
	}
	public String getNodeInterfaceTechnologies() {
		List<BoardTypePort> ports = getBoardTypePorts();
		String technology = "";
		if (ports != null)
		{
			for (BoardTypePort boardTypePort : ports)
			{
				if (boardTypePort.getPortIndex() == getIndexOnBoard()) {
					technology = boardTypePort.getTechnology();
					break;
				}
			}
		}
		return technology;
	}

	public List<BoardTypePort> getBoardTypePorts() {
		return boardTypePorts;
	}
	
	public void setBoardTypePorts(List<BoardTypePort> boardTypePorts) {
		this.boardTypePorts = boardTypePorts;
	}	
	public Set<NodeInterfaceType> getTechnologies() {
		Set<NodeInterfaceType> technologies = new HashSet<NodeInterfaceType>();
		String technologyCode = getNodeInterfaceTechnologies();
		if (technologyCode != null && !technologyCode.isEmpty())
		{
			String[] strings = technologyCode.split("/");
			for (String str : strings)
			{
				NodeInterfaceType nodeInterfaceType = NodeInterfaceType.fromString(str);
				if(nodeInterfaceType != null)
				{
					technologies.add(nodeInterfaceType);
				}
			}
		}
		return technologies;
	}

	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}
	
	public void setDumpsSerialNumber(String dumpsSerialNumber) {
		this.nodeInterface.setDumpsSerialNumber(dumpsSerialNumber);
	}

	public String getDumpsSerialNumber() {
	return nodeInterface.getDumpsSerialNumber();
}
	
}