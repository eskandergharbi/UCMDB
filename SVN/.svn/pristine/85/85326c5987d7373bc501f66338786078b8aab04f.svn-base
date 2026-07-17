package com.nettom.ace.ucmdb.domain.model.dimension;

import java.time.LocalDateTime;

import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.UserDemandsTrafficTypes;

/**
 * @author gmarta It is The Traffic allocation interface. All the attributes
 *         needed for traffic unit creation, saving and calculation on a hop.
 *         Specifies the traffic value on hop allocated for a traffic node
 *
 */
public interface DimTraffic extends Cloneable {

	public String getId();// internal id

	public abstract String getNodeId();// the last node in route till the current hop

	public abstract String getGroupId();// the traffic node routed, exp: bts piece, circuit...

	public abstract String getTrafficNodeId();// the big node of the traffic node ex: the BTS of the bts piece

	public abstract String getTrLinkId();// the link on each the traffic is allocated

	public abstract String getL1LinkId();// the level1link that holds the routing on link

	public abstract Float getTraffic();// the traffic allocated on link

	public abstract void setTraffic(Float traffic);

	public abstract UserDemandsTrafficTypes getTrafficType();// the traffic type RT, CTRL, BTS Traffic, PR, INT, BE

	public abstract String getKey();// special key

	public String getVersionId();

	public String getMultiplexedId();// the last node which had applied multiplexing on link

	public void setMultiplexedId(String multiplexedId);

	public abstract Float getClassifiedTraffic();// the value remaining as classified traffic(description in class
													// NonDedicatedTrafficClassificationOnLink)

	public abstract void setClassifiedTraffic(Float classifiedTraffic);

	public Object clone();

	public LocalDateTime getInsertdate();

	public void setInsertdate(LocalDateTime date);

	public void setChangedate(LocalDateTime date);

	public abstract boolean isNonDedicatedTraffic();// method return true if the traffic is PR, INT or BE else return
													// false
}
