package com.nettom.ace.ucmdb.domain.model.rsvp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.UserDemandsTrafficTypes;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.TrafficSourceNode;

@Entity
@Table(name = "RSVP")
public class Rsvp extends TrafficSourceNode<Rsvp> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	private UserDemandsTrafficTypes flowType;
	private Float flowLoad;
	private String name;
	private String router;
	private String destination;
	private String vpnId;

	/** Default Constructor */
	public Rsvp() {
		super();
		setNeType(PossibleNodeType.RsvpTraffic);
		 
	}

	/** Minimal Constructor */
	public Rsvp(String id) {
		this();
		setId(id);
	}

//	public Rsvp(String versionId, String id) {
//		this(id);
//		setVersionId(versionId);
//	}

	@Id
	@Column(name = "rsvpid", nullable = false, length = 100)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@PropertyUI(displayName = "Flow Type", order = 4)
	@Column(name = "flowtype")
	public UserDemandsTrafficTypes getFlowType() {
		return flowType;
	}

	public void setFlowType(UserDemandsTrafficTypes flowType) {
		this.flowType = flowType;
	}

	@PropertyUI(displayName = "Flow Load", order = 2)
	@Column(name = "flowload")
	public Float getFlowLoad() {
		return flowLoad;
	}

	public void setFlowLoad(Float flowLoad) {
		this.flowLoad = flowLoad;
	}

	@PropertyUI(displayName = "Destination", order = 3)
	@Column(name = "destinationid")
	@XmlIDREF
	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
 		this.destination = destination;
	}

	@PropertyUI(displayName = "Name", order = 0)
	@Column(name = "name", length = 100)
	public String getName() {
		return name;
	}

	public void setName(String rsvpIdentifier) {
		this.name = rsvpIdentifier;
	}

	@Column(name = "route", length = 4000)
	public String getRoute() {
		return route;
	}

	public void setRoute(String route) {
		this.route = route;
	}

	@PropertyUI(displayName = "Object Id", order = 1)
	@Column(name = "objectid", length = 100)
	public String getObjectId() {
		return this.objectId;
	}

	@PropertyUI(displayName = "Router Id", order = 5)
	@Column(name = "routerid")
	@XmlIDREF
	public String getRouter() {
		return router;
	}

	public void setRouter(String router) {
		this.router = router;
	}

	@PropertyUI(displayName = "Vpn Id", order = 6)
	@Column(name = "vpnid", length = 100)
	public String getVpnId() {
		return vpnId;
	}

	public void setVpnId(String vpnId) {
		this.vpnId = vpnId;
	}

	@Column(name = "VersionId", length = 100)
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	// ********** Functions from Bean

	@Override
	@Transient
	@XmlTransient
	public String getRouteL1LinkIDsSeparatedwithColon() {
		return getRoute();
	}

	@Override
	public void setRouteL1LinkIDsSeparatedwithColon(String routeL1LinkIDsSeparatedwithColon) {
		setRoute(routeL1LinkIDsSeparatedwithColon);
	}

	@Override
	public TelecomNodeBean<?> copy() {
		return null;
	}

	@Override
	@Transient
	public String getCatalogType() {
		return null;
	}

	public static String getRsvpKey(String vpnId, String sourceId, String destinationId,
			UserDemandsTrafficTypes flowType) {
		StringBuffer sb = new StringBuffer();
		sb.append(vpnId);
		sb.append("_");
		sb.append(sourceId);
		sb.append("_");
		sb.append(destinationId);
		sb.append("_");
		sb.append(flowType);
		return sb.toString();
	}

	@Override
	@Transient
	public Rsvp getNptView() {
		return this;
	}

}
