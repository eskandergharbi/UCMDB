package com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNepObject;

@Entity
@Table(name = "UCMDB_BOARD_OCCUPANCY_VW")
public class InvBoardOccupancy extends InvNepObject{

	/**
	 * 
	 */
	private static final long serialVersionUID = 527865536638443394L;
	private String nodeType;
	private String versionId;
	private String objectId;
	private String name;
	private String model;
	private String parentSite;
	private String zone;
	private String boardTypeCode;
	private String nodeBoardLocation;
	private String interfaceName;
	private String siteId;
	private int gethUsedPorts;
	private int gethFreePorts;
	private int gethTotalCount;
	private int gethUsagePercentage;
    private int xdslTotalCount;
    private int xdslUsagePercentage;
    private int fethUsedPorts;
    private int fethFreePorts;
    private int fethTotalCount;
    private int fethUsagePercentage;
    private int shdslUsedPorts;
    private int shdslFreePorts;
    private int shdslTotalCount;
    private int shdslUsagePercentage;
    private int e1UsedPorts;
    private int e1FreePorts;
    private int e1TotalCount;
    private int e1UsagePercentage;
    private int lambdaWdmOscUsedPorts;
    private int lambdaWdmOscFreePorts;
    private int lambdaWdmOscTotalCount;
    private int lambdaWdmOscUsagePercentage;
    private int ethUsedPorts;
    private int ethFreePorts;
    private int ethTotalCount;
    private int ethUsagePercentage;
    private int wdmUsedPorts;
    private int wdmFreePorts;
    private int wdmTotalCount;
    private int wdmUsagePercentage;
    private int cposUsedPorts;
    private int cposFreePorts;
    private int cposTotalCount;
    private int cposUsagePercentage;
    private int monInUsedPorts;
    private int monInFreePorts;
    private int monInTotalCount;
    private int monInUsagePercentage;
    private int otu3UsedPorts;
    private int otu3FreePorts;
    private int otu3TotalCount;
    private int otu3UsagePercentage;
    private int sfpUsedPorts;
    private int sfpFreePorts;
    private int sfpTotalCount;
    private int sfpUsagePercentage;
    private int unknownUsedPorts;
    private int unknownFreePorts;
    private int unknownTotalCount;
    private int unknownUsagePercentage;
    private int gponUsedPorts10;
    private int gponFreePorts10;
    private int gponTotalCount10;
    private int gponUsagePercentage10;
	
	@Id
	@Column(name = "node_id", nullable = false)
	public String getId() {
		return this.id;
	}

	@PropertyUI(displayName = "Node Type", order = 0)
	@Column(name = "NODE_TYPE")
	public String getNodeType() {
		return nodeType;
	}

	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}

	@PropertyUI(displayName = "Node ID", order = 1)
	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@PropertyUI(displayName = "Node Name", order = 2)
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@PropertyUI(displayName = "Port", order = 3)
	public String getInterfaceName() {
		return interfaceName;
	}

	public void setInterfaceName(String interfaceName) {
		this.interfaceName = interfaceName;
	}
	
	@PropertyUI(displayName = "Site ID", order = 4)
	@Column(name = "SITE_ID")
	public String getSiteId() {
		return siteId;
	}

	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}

	
	@PropertyUI(displayName = "Model", order = 5)
	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	@PropertyUI(displayName = "Parent Site", order = 6)
	@Column(name = "HUB_SITE_OBJECT_ID")
	public String getParentSite() {
		return parentSite;
	}

	public void setParentSite(String parentSite) {
		this.parentSite = parentSite;
	}

	@PropertyUI(displayName = "Zone", order = 7)
	@Column(name = "ZONE_NAME")
	public String getZone() {
		return zone;
	}

	public void setZone(String zone) {
		this.zone = zone;
	}

	@PropertyUI(displayName = "Board Type", order = 8)
	public String getBoardTypeCode() {
		return boardTypeCode;
	}

	public void setBoardTypeCode(String boardTypeCode) {
		this.boardTypeCode = boardTypeCode;
	}

	@PropertyUI(displayName = "Board Location", order = 9)
	@Column(name = "NODE_BOARD_LOCATION")
	public String getNodeBoardLocation() {
		return nodeBoardLocation;
	}

	public void setNodeBoardLocation(String nodeBoardLocation) {
		this.nodeBoardLocation = nodeBoardLocation;
	}

	@PropertyUI(displayName = "GETH Total Count", order = 10)
	public int getGethTotalCount() {
		return gethTotalCount;
	}

	public void setGethTotalCount(int gethTotalCount) {
		this.gethTotalCount = gethTotalCount;
	}

	@PropertyUI(displayName = "GETH Used Ports", order = 11)
	public int getGethUsedPorts() {
		return gethUsedPorts;
	}

	public void setGethUsedPorts(int gethUsedPorts) {
		this.gethUsedPorts = gethUsedPorts;
	}

	@PropertyUI(displayName = "GETH Free Ports", order = 12)
	public int getGethFreePorts() {
		return gethFreePorts;
	}

	public void setGethFreePorts(int gethFreePorts) {
		this.gethFreePorts = gethFreePorts;
	}

	
	@PropertyUI(displayName = "GETH Usage %", order = 13)
	public int getGethUsagePercentage() {
		return gethUsagePercentage;
	}

	public void setGethUsagePercentage(int gethUsagePercentage) {
		this.gethUsagePercentage = gethUsagePercentage;
	}

	

	@PropertyUI(displayName = "XDSL Total Count", order = 14)
	public int getXdslTotalCount() {
		return xdslTotalCount;
	}

	@PropertyUI(displayName = "XDSL Usage %", order = 15)
	public int getXdslUsagePercentage() {
		return xdslUsagePercentage;
	}

	@PropertyUI(displayName = "FETH Used Ports", order = 16)
	public int getFethUsedPorts() {
		return fethUsedPorts;
	}

	@PropertyUI(displayName = "FETH Free Ports", order = 17)
	public int getFethFreePorts() {
		return fethFreePorts;
	}

	@PropertyUI(displayName = "FETH Total Count", order = 18)
	public int getFethTotalCount() {
		return fethTotalCount;
	}

	@PropertyUI(displayName = "FETH Usage %", order = 19)
	public int getFethUsagePercentage() {
		return fethUsagePercentage;
	}

	@PropertyUI(displayName = "SHDSL Used Ports", order = 20)
	public int getShdslUsedPorts() {
		return shdslUsedPorts;
	}
	
	@PropertyUI(displayName = "SHDSL Free Ports", order = 21)
	public int getShdslFreePorts() {
		return shdslFreePorts;
	}

	@PropertyUI(displayName = "SHDSL Total Count", order = 22)
	public int getShdslTotalCount() {
		return shdslTotalCount;
	}

	@PropertyUI(displayName = "SHDSL Usage %", order = 23)
	public int getShdslUsagePercentage() {
		return shdslUsagePercentage;
	}

	
	@PropertyUI(displayName = "E1 Used Ports", order = 24)
	public int getE1UsedPorts() {
		return e1UsedPorts;
	}

	@PropertyUI(displayName = "E1 Free Ports", order = 25)
	public int getE1FreePorts() {
		return e1FreePorts;
	}
	
	@PropertyUI(displayName = "E1 Total Count", order = 26)
	public int getE1TotalCount() {
		return e1TotalCount;
	}

	@PropertyUI(displayName = "E1 Usage %", order = 27)
	public int getE1UsagePercentage() {
		return e1UsagePercentage;
	}

	@PropertyUI(displayName = "Lambda WDM OSC Used Ports", order = 28)
	public int getLambdaWdmOscUsedPorts() {
		return lambdaWdmOscUsedPorts;
	}

	@PropertyUI(displayName = "Lambda WDM OSC Free Ports", order = 29)
	public int getLambdaWdmOscFreePorts() {
		return lambdaWdmOscFreePorts;
	}

	@PropertyUI(displayName = "Lambda WDM OSC Total Count", order = 30)
	public int getLambdaWdmOscTotalCount() {
		return lambdaWdmOscTotalCount;
	}
	/*
	@PropertyUI(displayName = "Lambda WDM OSC Usage %", order = 31)
	public int getLambdaWdmOscUsagePercentage() {
		return lambdaWdmOscUsagePercentage;
	}

	@PropertyUI(displayName = "ETH Used Ports", order = 32)
	public int getEthUsedPorts() {
		return ethUsedPorts;
	}

	@PropertyUI(displayName = "ETH Free Ports", order = 33)
	public int getEthFreePorts() {
		return ethFreePorts;
	}

	@PropertyUI(displayName = "ETH Total Count", order = 34)
	public int getEthTotalCount() {
		return ethTotalCount;
	}

	@PropertyUI(displayName = "ETH Usage %", order = 35)
	public int getEthUsagePercentage() {
		return ethUsagePercentage;
	}

	
	@PropertyUI(displayName = "WDM Used Ports", order = 36)
	public int getWdmUsedPorts() {
		return wdmUsedPorts;
	}

	@PropertyUI(displayName = "WDM Free Ports", order = 37)
	public int getWdmFreePorts() {
		return wdmFreePorts;
	}

	@PropertyUI(displayName = "WDM Total Count", order = 38)
	public int getWdmTotalCount() {
		return wdmTotalCount;
	}

	@PropertyUI(displayName = "WDM Usage %", order = 39)
	public int getWdmUsagePercentage() {
		return wdmUsagePercentage;
	}

	
	@PropertyUI(displayName = "CPOS Used Ports", order = 40)
	public int getCposUsedPorts() {
		return cposUsedPorts;
	}

	@PropertyUI(displayName = "CPOS Free Ports", order = 41)
	public int getCposFreePorts() {
		return cposFreePorts;
	}

	@PropertyUI(displayName = "CPOS Total Count", order = 42)
	public int getCposTotalCount() {
		return cposTotalCount;
	}

	@PropertyUI(displayName = "CPOS Usage %", order = 43)
	public int getCposUsagePercentage() {
		return cposUsagePercentage;
	}

	@PropertyUI(displayName = "Monitoring In Used Ports", order = 44)
	public int getMonInUsedPorts() {
		return monInUsedPorts;
	}

	@PropertyUI(displayName = "Monitoring In Free Ports", order = 45)
	public int getMonInFreePorts() {
		return monInFreePorts;
	}

	@PropertyUI(displayName = "Monitoring In Total Count", order = 46)
	public int getMonInTotalCount() {
		return monInTotalCount;
	}

	@PropertyUI(displayName = "Monitoring In Usage %", order = 47)
	public int getMonInUsagePercentage() {
		return monInUsagePercentage;
	}

	@PropertyUI(displayName = "OTU3 Used Ports", order = 48)
	public int getOtu3UsedPorts() {
		return otu3UsedPorts;
	}

	@PropertyUI(displayName = "OTU3 Free Ports", order = 49)
	public int getOtu3FreePorts() {
		return otu3FreePorts;
	}

	@PropertyUI(displayName = "OTU3 Total Count", order = 50)
	public int getOtu3TotalCount() {
		return otu3TotalCount;
	}

	@PropertyUI(displayName = "OTU3 Usage %", order = 51)
	public int getOtu3UsagePercentage() {
		return otu3UsagePercentage;
	}

	@PropertyUI(displayName = "SFP Used Ports", order = 52)
	public int getSfpUsedPorts() {
		return sfpUsedPorts;
	}

	@PropertyUI(displayName = "SFP Free Ports", order = 53)
	public int getSfpFreePorts() {
		return sfpFreePorts;
	}

	@PropertyUI(displayName = "SFP Total Count", order = 54)
	public int getSfpTotalCount() {
		return sfpTotalCount;
	}

	@PropertyUI(displayName = "SFP Usage %", order = 55)
	public int getSfpUsagePercentage() {
		return sfpUsagePercentage;
	}

	@PropertyUI(displayName = "Unknown Used Ports", order = 56)
	public int getUnknownUsedPorts() {
		return unknownUsedPorts;
	}

	@PropertyUI(displayName = "Unknown Free Ports", order = 57)
	public int getUnknownFreePorts() {
		return unknownFreePorts;
	}

	@PropertyUI(displayName = "Unknown Total Count", order = 58)
	public int getUnknownTotalCount() {
		return unknownTotalCount;
	}

	@PropertyUI(displayName = "Unknown Usage %", order = 59)
	public int getUnknownUsagePercentage() {
		return unknownUsagePercentage;
	}

	@PropertyUI(displayName = " 10GPON Used Ports", order = 60)
	public int getGponUsedPorts10() {
		return gponUsedPorts10;
	}

	@PropertyUI(displayName = " 10GPON Free Ports", order = 61)
	public int getGponFreePorts10() {
		return gponFreePorts10;
	}

	@PropertyUI(displayName = " 10GPON Total Count", order = 62)
	public int getGponTotalCount10() {
		return gponTotalCount10;
	}

	@PropertyUI(displayName = " 10GPON Usage %", order = 63)
	public int getGponUsagePercentage10() {
		return gponUsagePercentage10;
	}

*/
	
	public void setXdslTotalCount(int xdslTotalCount) {
		this.xdslTotalCount = xdslTotalCount;
	}

	public void setXdslUsagePercentage(int xdslUsagePercentage) {
		this.xdslUsagePercentage = xdslUsagePercentage;
	}

	public void setFethUsedPorts(int fethUsedPorts) {
		this.fethUsedPorts = fethUsedPorts;
	}

	public void setFethFreePorts(int fethFreePorts) {
		this.fethFreePorts = fethFreePorts;
	}

	public void setFethTotalCount(int fethTotalCount) {
		this.fethTotalCount = fethTotalCount;
	}

	public void setFethUsagePercentage(int fethUsagePercentage) {
		this.fethUsagePercentage = fethUsagePercentage;
	}

	public void setShdslUsedPorts(int shdslUsedPorts) {
		this.shdslUsedPorts = shdslUsedPorts;
	}

	public void setShdslFreePorts(int shdslFreePorts) {
		this.shdslFreePorts = shdslFreePorts;
	}

	public void setShdslTotalCount(int shdslTotalCount) {
		this.shdslTotalCount = shdslTotalCount;
	}

	public void setShdslUsagePercentage(int shdslUsagePercentage) {
		this.shdslUsagePercentage = shdslUsagePercentage;
	}

	public void setE1UsedPorts(int e1UsedPorts) {
		this.e1UsedPorts = e1UsedPorts;
	}

	public void setE1FreePorts(int e1FreePorts) {
		this.e1FreePorts = e1FreePorts;
	}

	public void setE1TotalCount(int e1TotalCount) {
		this.e1TotalCount = e1TotalCount;
	}

	public void setE1UsagePercentage(int e1UsagePercentage) {
		this.e1UsagePercentage = e1UsagePercentage;
	}

	public void setLambdaWdmOscUsedPorts(int lambdaWdmOscUsedPorts) {
		this.lambdaWdmOscUsedPorts = lambdaWdmOscUsedPorts;
	}

	public void setLambdaWdmOscFreePorts(int lambdaWdmOscFreePorts) {
		this.lambdaWdmOscFreePorts = lambdaWdmOscFreePorts;
	}

	public void setLambdaWdmOscTotalCount(int lambdaWdmOscTotalCount) {
		this.lambdaWdmOscTotalCount = lambdaWdmOscTotalCount;
	}

	public void setLambdaWdmOscUsagePercentage(int lambdaWdmOscUsagePercentage) {
		this.lambdaWdmOscUsagePercentage = lambdaWdmOscUsagePercentage;
	}

	public void setEthUsedPorts(int ethUsedPorts) {
		this.ethUsedPorts = ethUsedPorts;
	}

	public void setEthFreePorts(int ethFreePorts) {
		this.ethFreePorts = ethFreePorts;
	}

	public void setEthTotalCount(int ethTotalCount) {
		this.ethTotalCount = ethTotalCount;
	}

	public void setEthUsagePercentage(int ethUsagePercentage) {
		this.ethUsagePercentage = ethUsagePercentage;
	}

	public void setWdmUsedPorts(int wdmUsedPorts) {
		this.wdmUsedPorts = wdmUsedPorts;
	}

	public void setWdmFreePorts(int wdmFreePorts) {
		this.wdmFreePorts = wdmFreePorts;
	}

	public void setWdmTotalCount(int wdmTotalCount) {
		this.wdmTotalCount = wdmTotalCount;
	}

	public void setWdmUsagePercentage(int wdmUsagePercentage) {
		this.wdmUsagePercentage = wdmUsagePercentage;
	}

	public void setCposUsedPorts(int cposUsedPorts) {
		this.cposUsedPorts = cposUsedPorts;
	}

	public void setCposFreePorts(int cposFreePorts) {
		this.cposFreePorts = cposFreePorts;
	}

	public void setCposTotalCount(int cposTotalCount) {
		this.cposTotalCount = cposTotalCount;
	}

	public void setCposUsagePercentage(int cposUsagePercentage) {
		this.cposUsagePercentage = cposUsagePercentage;
	}

	public void setMonInUsedPorts(int monInUsedPorts) {
		this.monInUsedPorts = monInUsedPorts;
	}

	public void setMonInFreePorts(int monInFreePorts) {
		this.monInFreePorts = monInFreePorts;
	}

	public void setMonInTotalCount(int monInTotalCount) {
		this.monInTotalCount = monInTotalCount;
	}

	public void setMonInUsagePercentage(int monInUsagePercentage) {
		this.monInUsagePercentage = monInUsagePercentage;
	}

	public void setOtu3UsedPorts(int otu3UsedPorts) {
		this.otu3UsedPorts = otu3UsedPorts;
	}

	public void setOtu3FreePorts(int otu3FreePorts) {
		this.otu3FreePorts = otu3FreePorts;
	}

	public void setOtu3TotalCount(int otu3TotalCount) {
		this.otu3TotalCount = otu3TotalCount;
	}

	public void setOtu3UsagePercentage(int otu3UsagePercentage) {
		this.otu3UsagePercentage = otu3UsagePercentage;
	}

	public void setSfpUsedPorts(int sfpUsedPorts) {
		this.sfpUsedPorts = sfpUsedPorts;
	}

	public void setSfpFreePorts(int sfpFreePorts) {
		this.sfpFreePorts = sfpFreePorts;
	}

	public void setSfpTotalCount(int sfpTotalCount) {
		this.sfpTotalCount = sfpTotalCount;
	}

	public void setSfpUsagePercentage(int sfpUsagePercentage) {
		this.sfpUsagePercentage = sfpUsagePercentage;
	}

	public void setUnknownUsedPorts(int unknownUsedPorts) {
		this.unknownUsedPorts = unknownUsedPorts;
	}

	public void setUnknownFreePorts(int unknownFreePorts) {
		this.unknownFreePorts = unknownFreePorts;
	}

	public void setUnknownTotalCount(int unknownTotalCount) {
		this.unknownTotalCount = unknownTotalCount;
	}

	public void setUnknownUsagePercentage(int unknownUsagePercentage) {
		this.unknownUsagePercentage = unknownUsagePercentage;
	}

	public void setGponUsedPorts10(int gponUsedPorts10) {
		this.gponUsedPorts10 = gponUsedPorts10;
	}

	public void setGponFreePorts10(int gponFreePorts10) {
		this.gponFreePorts10 = gponFreePorts10;
	}

	public void setGponTotalCount10(int gponTotalCount10) {
		this.gponTotalCount10 = gponTotalCount10;
	}

	public void setGponUsagePercentage10(int gponUsagePercentage10) {
		this.gponUsagePercentage10 = gponUsagePercentage10;
	}

	public String getVersionId() {
		return versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	

}
