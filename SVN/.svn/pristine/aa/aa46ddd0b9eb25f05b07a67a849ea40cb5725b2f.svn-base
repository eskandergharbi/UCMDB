package com.nettom.ace.ucmdb.domain.model.network;


import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.model.common.PersistentEntity;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MultiplexingMode;

@Entity
@Table(name = "UCMDB_MULTIPLEXING_RATIO_VW")
public class MultiplexingRatioVw  implements PersistentEntity<String>  {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String id;
    private String objectId;  
    private String site;
    private String neType;
    private Boolean applyMux;
    private MultiplexingMode multiplexingMode;
    private Float multiplexingRatio;
    private Long af11MuxRatio;
    private Long af12MuxRatio;
    private Long beMuxRatio;
    private Float muxParam1;
    private Float muxParam2;
    private String versionId;
    @Id
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getObjectId() {
		return objectId;
	}
	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}
	@Column(name="SiteID")
	public String getSite() {
		return site;
	}
	public void setSite(String site) {
		this.site = site;
	}
	public String getNeType() {
		return neType;
	}
	public void setNeType(String neType) {
		this.neType = neType;
	}
	public Boolean getApplyMux() {
		return applyMux;
	}
	public void setApplyMux(Boolean applyMux) {
		this.applyMux = applyMux;
	}
	public MultiplexingMode getMultiplexingMode() {
		return multiplexingMode;
	}
	public void setMultiplexingMode(MultiplexingMode multiplexingMode) {
		this.multiplexingMode = multiplexingMode;
	}
	public Float getMultiplexingRatio() {
		return multiplexingRatio;
	}
	public void setMultiplexingRatio(Float multiplexingRatio) {
		this.multiplexingRatio = multiplexingRatio;
	}
	public Long getAf11MuxRatio() {
		return af11MuxRatio;
	}
	public void setAf11MuxRatio(Long af11MuxRatio) {
		this.af11MuxRatio = af11MuxRatio;
	}
	public Long getAf12MuxRatio() {
		return af12MuxRatio;
	}
	public void setAf12MuxRatio(Long af12MuxRatio) {
		this.af12MuxRatio = af12MuxRatio;
	}
	public Long getBeMuxRatio() {
		return beMuxRatio;
	}
	public void setBeMuxRatio(Long beMuxRatio) {
		this.beMuxRatio = beMuxRatio;
	}
	public Float getMuxParam1() {
		return muxParam1;
	}
	public void setMuxParam1(Float muxParam1) {
		this.muxParam1 = muxParam1;
	}
	public Float getMuxParam2() {
		return muxParam2;
	}
	public void setMuxParam2(Float muxParam2) {
		this.muxParam2 = muxParam2;
	}
	public String getVersionId() {
		return versionId;
	}
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

   
}
