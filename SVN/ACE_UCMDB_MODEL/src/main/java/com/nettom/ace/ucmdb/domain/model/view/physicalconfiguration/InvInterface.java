package com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNepObject;

@Entity
@Table(name = "UCMDB_NODE_INTERFACE_REPORT_VW")
public class InvInterface extends InvNepObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3473993857826198980L;

	private String versionId;
	private String objectId;
	private String nodeName;
	private String nodeType;
	private String model;
	private String siteId;
	private String zoneName;
	private String hubSiteObjectId;
	private int numberOfProtectionLineNotConnected;
	private int numberOfTimeSignalConnected;
	private int numberOfTimeSignalNotConnected;
	private int numberOfVoaConnected;
	private int numberOfVoaNotConnected;
	private int numberOfWdmEvenBandConnected;
	private int numberOfWdmEvenBandNotConnected;
	private int numberOfWdmInConnected;
	private int numberOfWdmInNotConnected;
	private int numberOfWdmOddBandConnected;
	private int numberOfWdmOddBandNotConnected;
	private int numberOfWdmOutConnected;
	private int numberOfWdmOutNotConnected;
	private int numberOfXgponConnected;
	private int numberOfXgponNotConnected;
	private int numberOfNgponConnected;
	private int numberOfNgponNotConnected;
	private int numberOf10gponConnected;
	private int numberOf10gponNotConnected;
	private int numberOfOntConnected;
	private int numberOfOntNotConnected;
	private int numberOfOltConnected;
	private int numberOfOltNotConnected;
	private int numberOfPosConnected;
	private int numberOfPosNotConnected;
	private int numberOfCposConnected;
	private int numberOfCposNotConnected;
	private int numberOfExpiConnected;
	private int numberOfExpiNotConnected;
	private int numberOfExpoConnected;
	private int numberOfExpoNotConnected;
	private int numberOfAmConnected;
	private int numberOfAmNotConnected;
	private int numberOfDmConnected;
	private int numberOfDmNotConnected;
	private int numberOfXdslConnected;
	private int numberOfXdslNotConnected;
	private int numberOfHdslConnected;
	private int numberOfHdslNotConnected;
	private int numberOfVdslConnected;
	private int numberOfVdslNotConnected;
	private int numberOfRprConnected;
	private int numberOfRprNotConnected;
	private int numberOfComboConnected;
	private int numberOfComboNotConnected;
	private int numberOfGfastConnected;
	private int numberOfGfastNotConnected;
	private int numberOfShdslConnected;
	private int numberOfShdslNotConnected;
	private int numberOfIfConnected;

	@Id
	@Column(name = "node_id", nullable = false)
	@Override
	public String getId() {
		return super.getId();
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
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
	@Column(name = "NAME")
	public String getNodeName() {
		return nodeName;
	}

	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}

	@PropertyUI(displayName = "Model", order = 3)
	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	@PropertyUI(displayName = "Parent Site", order = 4)
	@Column(name = "SITE_ID")
	public String getSiteId() {
		return siteId;
	}

	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}

	@PropertyUI(displayName = "Zone", order = 5)
	@Column(name = "ZONE_NAME")
	public String getZoneName() {
		return zoneName;
	}

	public void setZoneName(String zoneName) {
		this.zoneName = zoneName;
	}

	@PropertyUI(displayName = "Hub Site", order = 6)
	@Column(name = "HUB_SITE_OBJECT_ID")
	public String getHubSiteObjectId() {
		return hubSiteObjectId;
	}

	public void setHubSiteObjectId(String hubSiteObjectId) {
		this.hubSiteObjectId = hubSiteObjectId;
	}

	@PropertyUI(displayName = "Number Of Protection Line Not Connected", order = 7)
	@Column(name = "NUMBEROFPROTECTION_LINECONNECTED")
	public int getNumberOfProtectionLineNotConnected() {
	    return numberOfProtectionLineNotConnected;
	}

	@PropertyUI(displayName = "Number Of Time Signal Connected", order = 8)
	public int getNumberOfTimeSignalConnected() {
	    return numberOfTimeSignalConnected;
	}

	@PropertyUI(displayName = "Number Of Time Signal Not Connected", order = 9)
	public int getNumberOfTimeSignalNotConnected() {
	    return numberOfTimeSignalNotConnected;
	}

	@PropertyUI(displayName = "Number Of Voa Connected", order = 10)
	public int getNumberOfVoaConnected() {
	    return numberOfVoaConnected;
	}

	@PropertyUI(displayName = "Number Of Voa Not Connected", order = 11)
	public int getNumberOfVoaNotConnected() {
	    return numberOfVoaNotConnected;
	}

	@PropertyUI(displayName = "Number Of Wdm Even Band Connected", order = 12)
	public int getNumberOfWdmEvenBandConnected() {
	    return numberOfWdmEvenBandConnected;
	}

	@PropertyUI(displayName = "Number Of Wdm Even Band Not Connected", order = 13)
	public int getNumberOfWdmEvenBandNotConnected() {
	    return numberOfWdmEvenBandNotConnected;
	}

	@PropertyUI(displayName = "Number Of Wdm In Connected", order = 14)
	public int getNumberOfWdmInConnected() {
	    return numberOfWdmInConnected;
	}

	@PropertyUI(displayName = "Number Of Wdm In Not Connected", order = 15)
	public int getNumberOfWdmInNotConnected() {
	    return numberOfWdmInNotConnected;
	}

	@PropertyUI(displayName = "Number Of Wdm Odd Band Connected", order = 16)
	public int getNumberOfWdmOddBandConnected() {
	    return numberOfWdmOddBandConnected;
	}

	@PropertyUI(displayName = "Number Of Wdm Odd Band Not Connected", order = 17)
	public int getNumberOfWdmOddBandNotConnected() {
	    return numberOfWdmOddBandNotConnected;
	}

	@PropertyUI(displayName = "Number Of Wdm Out Connected", order = 18)
	public int getNumberOfWdmOutConnected() {
	    return numberOfWdmOutConnected;
	}

	@PropertyUI(displayName = "Number Of Wdm Out Not Connected", order = 19)
	public int getNumberOfWdmOutNotConnected() {
	    return numberOfWdmOutNotConnected;
	}

	@PropertyUI(displayName = "Number Of Xgpon Connected", order = 20)
	public int getNumberOfXgponConnected() {
	    return numberOfXgponConnected;
	}

	@PropertyUI(displayName = "Number Of Xgpon Not Connected", order = 21)
	public int getNumberOfXgponNotConnected() {
	    return numberOfXgponNotConnected;
	}

	@PropertyUI(displayName = "Number Of Ngpon Connected", order = 22)
	public int getNumberOfNgponConnected() {
	    return numberOfNgponConnected;
	}

	@PropertyUI(displayName = "Number Of Ngpon Not Connected", order = 23)
	public int getNumberOfNgponNotConnected() {
	    return numberOfNgponNotConnected;
	}

	@PropertyUI(displayName = "Number Of 10gpon Connected", order = 24)
	public int getNumberOf10gponConnected() {
	    return numberOf10gponConnected;
	}

	@PropertyUI(displayName = "Number Of 10gpon Not Connected", order = 25)
	public int getNumberOf10gponNotConnected() {
	    return numberOf10gponNotConnected;
	}

	@PropertyUI(displayName = "Number Of Ont Connected", order = 26)
	public int getNumberOfOntConnected() {
	    return numberOfOntConnected;
	}

	@PropertyUI(displayName = "Number Of Ont Not Connected", order = 27)
	public int getNumberOfOntNotConnected() {
	    return numberOfOntNotConnected;
	}

	@PropertyUI(displayName = "Number Of Olt Connected", order = 28)
	public int getNumberOfOltConnected() {
	    return numberOfOltConnected;
	}

	@PropertyUI(displayName = "Number Of Olt Not Connected", order = 29)
	public int getNumberOfOltNotConnected() {
	    return numberOfOltNotConnected;
	}

	@PropertyUI(displayName = "Number Of Pos Connected", order = 30)
	public int getNumberOfPosConnected() {
	    return numberOfPosConnected;
	}

	@PropertyUI(displayName = "Number Of Pos Not Connected", order = 31)
	public int getNumberOfPosNotConnected() {
	    return numberOfPosNotConnected;
	}

	@PropertyUI(displayName = "Number Of Cpos Connected", order = 32)
	public int getNumberOfCposConnected() {
	    return numberOfCposConnected;
	}

	@PropertyUI(displayName = "Number Of Cpos Not Connected", order = 33)
	public int getNumberOfCposNotConnected() {
	    return numberOfCposNotConnected;
	}

	@PropertyUI(displayName = "Number Of Expi Connected", order = 34)
	public int getNumberOfExpiConnected() {
	    return numberOfExpiConnected;
	}

	@PropertyUI(displayName = "Number Of Expi Not Connected", order = 35)
	public int getNumberOfExpiNotConnected() {
	    return numberOfExpiNotConnected;
	}

	@PropertyUI(displayName = "Number Of Expo Connected", order = 36)
	public int getNumberOfExpoConnected() {
	    return numberOfExpoConnected;
	}

	@PropertyUI(displayName = "Number Of Expo Not Connected", order = 37)
	public int getNumberOfExpoNotConnected() {
	    return numberOfExpoNotConnected;
	}

	@PropertyUI(displayName = "Number Of Am Connected", order = 38)
	public int getNumberOfAmConnected() {
	    return numberOfAmConnected;
	}

	@PropertyUI(displayName = "Number Of Am Not Connected", order = 39)
	public int getNumberOfAmNotConnected() {
	    return numberOfAmNotConnected;
	}

	@PropertyUI(displayName = "Number Of Dm Connected", order = 40)
	public int getNumberOfDmConnected() {
	    return numberOfDmConnected;
	}

	@PropertyUI(displayName = "Number Of Dm Not Connected", order = 41)
	public int getNumberOfDmNotConnected() {
	    return numberOfDmNotConnected;
	}

	@PropertyUI(displayName = "Number Of Xdsl Connected", order = 42)
	public int getNumberOfXdslConnected() {
	    return numberOfXdslConnected;
	}

	@PropertyUI(displayName = "Number Of Xdsl Not Connected", order = 43)
	public int getNumberOfXdslNotConnected() {
	    return numberOfXdslNotConnected;
	}

	@PropertyUI(displayName = "Number Of Hdsl Connected", order = 44)
	public int getNumberOfHdslConnected() {
	    return numberOfHdslConnected;
	}

	@PropertyUI(displayName = "Number Of Hdsl Not Connected", order = 45)
	public int getNumberOfHdslNotConnected() {
	    return numberOfHdslNotConnected;
	}

	@PropertyUI(displayName = "Number Of Vdsl Connected", order = 46)
	public int getNumberOfVdslConnected() {
	    return numberOfVdslConnected;
	}

	@PropertyUI(displayName = "Number Of Vdsl Not Connected", order = 47)
	public int getNumberOfVdslNotConnected() {
	    return numberOfVdslNotConnected;
	}

	@PropertyUI(displayName = "Number Of Rpr Connected", order = 48)
	public int getNumberOfRprConnected() {
	    return numberOfRprConnected;
	}

	@PropertyUI(displayName = "Number Of Rpr Not Connected", order = 49)
	public int getNumberOfRprNotConnected() {
	    return numberOfRprNotConnected;
	}

	@PropertyUI(displayName = "Number Of Combo Connected", order = 50)
	public int getNumberOfComboConnected() {
	    return numberOfComboConnected;
	}

	@PropertyUI(displayName = "Number Of Combo Not Connected", order = 51)
	public int getNumberOfComboNotConnected() {
	    return numberOfComboNotConnected;
	}

	@PropertyUI(displayName = "Number Of Gfast Connected", order = 52)
	public int getNumberOfGfastConnected() {
	    return numberOfGfastConnected;
	}

	@PropertyUI(displayName = "Number Of Gfast Not Connected", order = 53)
	public int getNumberOfGfastNotConnected() {
	    return numberOfGfastNotConnected;
	}

	@PropertyUI(displayName = "Number Of Shdsl Connected", order = 54)
	public int getNumberOfShdslConnected() {
	    return numberOfShdslConnected;
	}

	@PropertyUI(displayName = "Number Of Shdsl Not Connected", order = 55)
	public int getNumberOfShdslNotConnected() {
	    return numberOfShdslNotConnected;
	}

	@PropertyUI(displayName = "Number Of If Connected", order = 56)
	public int getNumberOfIfConnected() {
	    return numberOfIfConnected;
	}

	public void setNumberOfProtectionLineNotConnected(int numberOfProtectionLineNotConnected) {
		this.numberOfProtectionLineNotConnected = numberOfProtectionLineNotConnected;
	}

	public void setNumberOfTimeSignalConnected(int numberOfTimeSignalConnected) {
		this.numberOfTimeSignalConnected = numberOfTimeSignalConnected;
	}

	public void setNumberOfTimeSignalNotConnected(int numberOfTimeSignalNotConnected) {
		this.numberOfTimeSignalNotConnected = numberOfTimeSignalNotConnected;
	}

	public void setNumberOfVoaConnected(int numberOfVoaConnected) {
		this.numberOfVoaConnected = numberOfVoaConnected;
	}

	public void setNumberOfVoaNotConnected(int numberOfVoaNotConnected) {
		this.numberOfVoaNotConnected = numberOfVoaNotConnected;
	}

	public void setNumberOfWdmEvenBandConnected(int numberOfWdmEvenBandConnected) {
		this.numberOfWdmEvenBandConnected = numberOfWdmEvenBandConnected;
	}

	public void setNumberOfWdmEvenBandNotConnected(int numberOfWdmEvenBandNotConnected) {
		this.numberOfWdmEvenBandNotConnected = numberOfWdmEvenBandNotConnected;
	}

	public void setNumberOfWdmInConnected(int numberOfWdmInConnected) {
		this.numberOfWdmInConnected = numberOfWdmInConnected;
	}

	public void setNumberOfWdmInNotConnected(int numberOfWdmInNotConnected) {
		this.numberOfWdmInNotConnected = numberOfWdmInNotConnected;
	}

	public void setNumberOfWdmOddBandConnected(int numberOfWdmOddBandConnected) {
		this.numberOfWdmOddBandConnected = numberOfWdmOddBandConnected;
	}

	public void setNumberOfWdmOddBandNotConnected(int numberOfWdmOddBandNotConnected) {
		this.numberOfWdmOddBandNotConnected = numberOfWdmOddBandNotConnected;
	}

	public void setNumberOfWdmOutConnected(int numberOfWdmOutConnected) {
		this.numberOfWdmOutConnected = numberOfWdmOutConnected;
	}

	public void setNumberOfWdmOutNotConnected(int numberOfWdmOutNotConnected) {
		this.numberOfWdmOutNotConnected = numberOfWdmOutNotConnected;
	}

	public void setNumberOfXgponConnected(int numberOfXgponConnected) {
		this.numberOfXgponConnected = numberOfXgponConnected;
	}

	public void setNumberOfXgponNotConnected(int numberOfXgponNotConnected) {
		this.numberOfXgponNotConnected = numberOfXgponNotConnected;
	}

	public void setNumberOfNgponConnected(int numberOfNgponConnected) {
		this.numberOfNgponConnected = numberOfNgponConnected;
	}

	public void setNumberOfNgponNotConnected(int numberOfNgponNotConnected) {
		this.numberOfNgponNotConnected = numberOfNgponNotConnected;
	}

	public void setNumberOf10gponConnected(int numberOf10gponConnected) {
		this.numberOf10gponConnected = numberOf10gponConnected;
	}

	public void setNumberOf10gponNotConnected(int numberOf10gponNotConnected) {
		this.numberOf10gponNotConnected = numberOf10gponNotConnected;
	}

	public void setNumberOfOntConnected(int numberOfOntConnected) {
		this.numberOfOntConnected = numberOfOntConnected;
	}

	public void setNumberOfOntNotConnected(int numberOfOntNotConnected) {
		this.numberOfOntNotConnected = numberOfOntNotConnected;
	}

	public void setNumberOfOltConnected(int numberOfOltConnected) {
		this.numberOfOltConnected = numberOfOltConnected;
	}

	public void setNumberOfOltNotConnected(int numberOfOltNotConnected) {
		this.numberOfOltNotConnected = numberOfOltNotConnected;
	}

	public void setNumberOfPosConnected(int numberOfPosConnected) {
		this.numberOfPosConnected = numberOfPosConnected;
	}

	public void setNumberOfPosNotConnected(int numberOfPosNotConnected) {
		this.numberOfPosNotConnected = numberOfPosNotConnected;
	}

	public void setNumberOfCposConnected(int numberOfCposConnected) {
		this.numberOfCposConnected = numberOfCposConnected;
	}

	public void setNumberOfCposNotConnected(int numberOfCposNotConnected) {
		this.numberOfCposNotConnected = numberOfCposNotConnected;
	}

	public void setNumberOfExpiConnected(int numberOfExpiConnected) {
		this.numberOfExpiConnected = numberOfExpiConnected;
	}

	public void setNumberOfExpiNotConnected(int numberOfExpiNotConnected) {
		this.numberOfExpiNotConnected = numberOfExpiNotConnected;
	}

	public void setNumberOfExpoConnected(int numberOfExpoConnected) {
		this.numberOfExpoConnected = numberOfExpoConnected;
	}

	public void setNumberOfExpoNotConnected(int numberOfExpoNotConnected) {
		this.numberOfExpoNotConnected = numberOfExpoNotConnected;
	}

	public void setNumberOfAmConnected(int numberOfAmConnected) {
		this.numberOfAmConnected = numberOfAmConnected;
	}

	public void setNumberOfAmNotConnected(int numberOfAmNotConnected) {
		this.numberOfAmNotConnected = numberOfAmNotConnected;
	}

	public void setNumberOfDmConnected(int numberOfDmConnected) {
		this.numberOfDmConnected = numberOfDmConnected;
	}

	public void setNumberOfDmNotConnected(int numberOfDmNotConnected) {
		this.numberOfDmNotConnected = numberOfDmNotConnected;
	}

	public void setNumberOfXdslConnected(int numberOfXdslConnected) {
		this.numberOfXdslConnected = numberOfXdslConnected;
	}

	public void setNumberOfXdslNotConnected(int numberOfXdslNotConnected) {
		this.numberOfXdslNotConnected = numberOfXdslNotConnected;
	}

	public void setNumberOfHdslConnected(int numberOfHdslConnected) {
		this.numberOfHdslConnected = numberOfHdslConnected;
	}

	public void setNumberOfHdslNotConnected(int numberOfHdslNotConnected) {
		this.numberOfHdslNotConnected = numberOfHdslNotConnected;
	}

	public void setNumberOfVdslConnected(int numberOfVdslConnected) {
		this.numberOfVdslConnected = numberOfVdslConnected;
	}

	public void setNumberOfVdslNotConnected(int numberOfVdslNotConnected) {
		this.numberOfVdslNotConnected = numberOfVdslNotConnected;
	}

	public void setNumberOfRprConnected(int numberOfRprConnected) {
		this.numberOfRprConnected = numberOfRprConnected;
	}

	public void setNumberOfRprNotConnected(int numberOfRprNotConnected) {
		this.numberOfRprNotConnected = numberOfRprNotConnected;
	}

	public void setNumberOfComboConnected(int numberOfComboConnected) {
		this.numberOfComboConnected = numberOfComboConnected;
	}

	public void setNumberOfComboNotConnected(int numberOfComboNotConnected) {
		this.numberOfComboNotConnected = numberOfComboNotConnected;
	}

	public void setNumberOfGfastConnected(int numberOfGfastConnected) {
		this.numberOfGfastConnected = numberOfGfastConnected;
	}

	public void setNumberOfGfastNotConnected(int numberOfGfastNotConnected) {
		this.numberOfGfastNotConnected = numberOfGfastNotConnected;
	}

	public void setNumberOfShdslConnected(int numberOfShdslConnected) {
		this.numberOfShdslConnected = numberOfShdslConnected;
	}

	public void setNumberOfShdslNotConnected(int numberOfShdslNotConnected) {
		this.numberOfShdslNotConnected = numberOfShdslNotConnected;
	}

	public void setNumberOfIfConnected(int numberOfIfConnected) {
		this.numberOfIfConnected = numberOfIfConnected;
	}

	
}
