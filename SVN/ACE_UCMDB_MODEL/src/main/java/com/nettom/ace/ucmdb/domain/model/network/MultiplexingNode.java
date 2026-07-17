package com.nettom.ace.ucmdb.domain.model.network;


import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.CapacityPlanningElement;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.dimension.DimMultiplexingNode;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.LdpGracefulRestart;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.LspTriggerPolicy;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MultiplexingMode;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.TunnelMode;

public abstract class MultiplexingNode<T extends Followed> extends CrossConnection<T> implements DimMultiplexingNode,MplsNode,CapacityPlanningElement {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	protected Float multiplexingRatio;
	protected MultiplexingMode multiplexingMode = MultiplexingMode.MULTIPLEXING_PER_COS;
	protected Long af11MuxRatio = 100L;
	protected Long af12MuxRatio = 100L;
	protected Long beMuxRatio = 100L;
	
	protected Boolean applyMux = true;
	protected Float muxParam1 = 0.2f;
	protected Float muxParam2 = 0.8f;
	
	private MplsAttributes mplsAttributes = new MplsAttributes();
	private CapacityPlanningInfo capacityPlanningInfo = new CapacityPlanningInfo();
	
	/** Default Constructor */
	public MultiplexingNode() {
		super();
	}
	
	public abstract Long getAf11MuxRatio();
	
	public abstract void setAf11MuxRatio(Long af11MuxRatio);
	
	public abstract Long getAf12MuxRatio();
	
	public abstract void setAf12MuxRatio(Long af12MuxRatio);
	
	public abstract Long getBeMuxRatio();
	
	public abstract void setBeMuxRatio(Long beMuxRatio);
	
	public abstract Boolean getApplyMux();
	
	public abstract void setApplyMux(Boolean applyMux);
	
	public abstract Float getMuxParam1();
	
	public abstract void setMuxParam1(Float muxParam1);
	
	public abstract Float getMuxParam2();
	
	public abstract void setMuxParam2(Float muxParam2);
	
	public abstract MultiplexingMode getMultiplexingMode();
	
	public abstract Float getMultiplexingRatio();
	
	public abstract void setMultiplexingRatio(Float muxRatio);
	
	public abstract void setMultiplexingMode(MultiplexingMode multiplexingMode);
	
	public abstract Boolean getEnablePW();
	
	public abstract void setEnablePW(Boolean enablePW);
 
	
	public String getLsrId() {
		return mplsAttributes.getLsrId();
	}
	
	public void setLsrId(String lsrId) {
		mplsAttributes.setLsrId(lsrId);
	}
	
	public LspTriggerPolicy getLspTriggerPolicy() {
		return mplsAttributes.getLspTriggerPolicy();
	}
	
	public void setLspTriggerPolicy(LspTriggerPolicy lspTriggerPolicy) {
		mplsAttributes.setLspTriggerPolicy(lspTriggerPolicy);
	}
	
	public TunnelMode getTunnelMode() {
		return mplsAttributes.getTunnelMode();
	}
	
	public void setTunnelMode(TunnelMode tunnelMode) {
		mplsAttributes.setTunnelMode(tunnelMode);
	}
	
	public String getMd5Password() {
		return mplsAttributes.getMd5Password();
	}
	
	public void setMd5Password(String md5Password) {
		mplsAttributes.setMd5Password(md5Password);
	}
	
	public LdpGracefulRestart getLdpGracefulRestart() {
		return mplsAttributes.getLdpGracefulRestart();
	}
	
	public void setLdpGracefulRestart(LdpGracefulRestart ldpGracefulRestart) {
		mplsAttributes.setLdpGracefulRestart(ldpGracefulRestart);
	}
	
	public String getPrefixListId() {
		return mplsAttributes.getPrefixListId();
	}
	
	public void setPrefixListId(String prefixListId) {
		mplsAttributes.setPrefixListId(prefixListId);
	}
	
	public String getBgpIp() {
		return mplsAttributes.getBgpIp();
	}
	
	public void setBgpIp(String bgpIp) {
		mplsAttributes.setBgpIp(bgpIp);
	}
	
	@Override
	public void fillMplsAttributes(MplsAttributes mplsAttributes) {
		// update mpls attributes
		setLsrId(mplsAttributes.getLsrId());
		setLspTriggerPolicy(mplsAttributes.getLspTriggerPolicy());
		setPrefixListId(mplsAttributes.getPrefixListId());
		setBgpIp(mplsAttributes.getBgpIp());
		setTunnelMode(mplsAttributes.getTunnelMode());
		setMd5Password(mplsAttributes.getMd5Password());
		setLdpGracefulRestart(mplsAttributes.getLdpGracefulRestart());
	}
	
	public Long getMaxE1Vc12CrossConnection() {
		return capacityPlanningInfo.getMaxE1Vc12CrossConnection();
	}

	public void setMaxE1Vc12CrossConnection(Long maxE1Vc12CrossConnection) {
		this.capacityPlanningInfo.setMaxE1Vc12CrossConnection(maxE1Vc12CrossConnection);
	}

	public Long getMaxVc3CrossConnection() {
		return capacityPlanningInfo.getMaxVc3CrossConnection();
	}

	public void setMaxVc3CrossConnection(Long maxVc3CrossConnection) {
		this.capacityPlanningInfo.setMaxVc3CrossConnection(maxVc3CrossConnection);
	}

	public Long getMaxVc4CrossConnection() {
		return capacityPlanningInfo.getMaxVc4CrossConnection();
	}

	public void setMaxVc4CrossConnection(Long maxVc4CrossConnection) {
		this.capacityPlanningInfo.setMaxVc4CrossConnection(maxVc4CrossConnection);
	}

	public Float getMaxMbpsSwitching() {
		return capacityPlanningInfo.getMaxMbpsSwitching();
	}

	public void setMaxMbpsSwitching(Float maxMbpsSwitching) {
		this.capacityPlanningInfo.setMaxMbpsSwitching(maxMbpsSwitching);
	}

	public void fillCapacityPlanningInfo(CapacityPlanningInfo capacityPlanningInfo) {
		setMaxE1Vc12CrossConnection(capacityPlanningInfo.getMaxE1Vc12CrossConnection());
		setMaxVc3CrossConnection(capacityPlanningInfo.getMaxVc3CrossConnection());
		setMaxVc4CrossConnection(capacityPlanningInfo.getMaxVc4CrossConnection());
		setMaxMbpsSwitching(capacityPlanningInfo.getMaxMbpsSwitching());
	}
	
	@Transient
	public CapacityPlanningInfo getCapacityPlanningInfo(){
		return capacityPlanningInfo;
	}
	
	@Transient
	public MplsAttributes getMplsAttributes(){
		return mplsAttributes;
	}
	
	
	
	//*************** Functions from beans
	
	@Transient
	@XmlTransient
	public Boolean getEthOverMlppp() {
		return false;
	}
	
	public void setEthOverMlppp(boolean ethOverMlppp) {		
	}
	
		
	

}
