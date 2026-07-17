package com.nettom.ace.ucmdb.domain.model.catalog.transmission;

import javax.persistence.Entity;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.NptObjectEntry;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;

@Entity
public class InternalLinkType extends TransmissionLinkType implements IElementWithAdditionalInfo, NptObjectEntry {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Constructors
	
	/** default constructor */
	public InternalLinkType() {
		
	}

	@Override
	@Transient
	public boolean isInternalLink() {
		return true;
	}
	
	@Override
	@Transient
	public boolean isLeasedLineLink() {
		return false;
	}
	
	
	@Override
	public Integer getEndOfLife() {
		return 0;
	}
	
	
	public Long getMaxBandwidth(String trModeStr) {
		
		Long maxBandwidth = null;
		if(trModeStr.equals(TransmissionMode.E1.toString()))
			maxBandwidth = new Long(2);
		else if(trModeStr.equals(TransmissionMode.E2.toString()))
			maxBandwidth = new Long(8);
		else if(trModeStr.equals(TransmissionMode.E3.toString()))
			maxBandwidth = new Long(34);
		else if(trModeStr.equals(TransmissionMode.E4.toString()))
			maxBandwidth = new Long(140);
		else if(trModeStr.equals(TransmissionMode.STM1.toString()))
			maxBandwidth = new Long(155);
		else if(trModeStr.equals(TransmissionMode.STM4.toString()))
			maxBandwidth = new Long(622);
		else if(trModeStr.equals(TransmissionMode.STM16.toString()))
			maxBandwidth = new Long(2500);
		else if(trModeStr.equals(TransmissionMode.STM64.toString()))
			maxBandwidth = new Long(10000);
		else if(trModeStr.equals(TransmissionMode.STM256.toString()))
			maxBandwidth = new Long(40000);
		else if(trModeStr.equals(TransmissionMode.ETHERNET.toString()))
			maxBandwidth = new Long(10);
		else if(trModeStr.equals(TransmissionMode.FETH.toString()))
			maxBandwidth = new Long(100);
		else if(trModeStr.equals(TransmissionMode.GETH.toString()))
			maxBandwidth = new Long(1000);
		else if(trModeStr.equals(TransmissionMode.TENGETH.toString()))
			maxBandwidth = new Long(10000);
		else if(trModeStr.equals(TransmissionMode.FICON.toString()))
			maxBandwidth = new Long(10000);
		else if(trModeStr.equals(TransmissionMode.FC100.toString()))
			maxBandwidth = new Long(1100);
		else if(trModeStr.equals(TransmissionMode.FC200.toString()))
			maxBandwidth = new Long(2200);
		else if(trModeStr.equals(TransmissionMode.FC400.toString()))
			maxBandwidth = new Long(4300);
		else if(trModeStr.equals(TransmissionMode.FC800.toString()))
			maxBandwidth = new Long(8500);
		else if(trModeStr.equals(TransmissionMode.FC1200.toString()))
			maxBandwidth = new Long(10520);
		else if(trModeStr.equals(TransmissionMode.FICON.toString()))
			maxBandwidth = new Long(1010);
		else if(trModeStr.equals(TransmissionMode.FICON4G.toString()))
			maxBandwidth = new Long(4250);
		else if(trModeStr.equals(TransmissionMode.FICON8G.toString()))
			maxBandwidth = new Long(8500);
		else if(trModeStr.equals(TransmissionMode.FICONEXPRESS.toString()))
			maxBandwidth = new Long(2125);
		else if(trModeStr.equals(TransmissionMode.HD_SDI.toString()))
			maxBandwidth = new Long(1485);
		else if(trModeStr.equals(TransmissionMode.DVB_ASI.toString()))
			maxBandwidth = new Long(270);
		else if(trModeStr.equals(TransmissionMode.SDI.toString()))
			maxBandwidth = new Long(270);
		else if(trModeStr.equals(TransmissionMode.FDDI.toString()))
			maxBandwidth = new Long(125);
		else if(trModeStr.equals(TransmissionMode._3G_SDI.toString()))
			maxBandwidth = new Long(2970);
		else if(trModeStr.equals(TransmissionMode.ODU0.toString()))
			maxBandwidth = new Long(2245);
		else if(trModeStr.equals(TransmissionMode.ODU1.toString()))
			maxBandwidth = new Long(2499);
		else if(trModeStr.equals(TransmissionMode.ODU2.toString()))
			maxBandwidth = new Long(10038);
		else if(trModeStr.equals(TransmissionMode.ODU2e.toString()))
			maxBandwidth = new Long(10400);
		else if(trModeStr.equals(TransmissionMode.ODU3.toString()))
			maxBandwidth = new Long(40320);
		else if(trModeStr.equals(TransmissionMode.ODU3e2.toString()))
			maxBandwidth = new Long(43850);
		else if(trModeStr.equals(TransmissionMode.ODU4.toString()))
			maxBandwidth = new Long(104795);
		else if(trModeStr.equals(TransmissionMode._10GPON.toString()))
			maxBandwidth = Long.valueOf("10000");
		else if(trModeStr.equals(TransmissionMode.GPON.toString()))
			maxBandwidth = Long.valueOf("2500");
		else if(trModeStr.equals(TransmissionMode.XGPON.toString()))
			maxBandwidth = Long.valueOf("10000");
		else if(trModeStr.equals(TransmissionMode.NGPON.toString()))
			maxBandwidth = Long.valueOf("40000");
		else if(trModeStr.equals(TransmissionMode.FortyGETH.toString()))
			maxBandwidth = new Long(40000);
		else if(trModeStr.equals(TransmissionMode.HundredGETH.toString()))
			maxBandwidth = new Long(100000);
		
		return maxBandwidth;
		
	}
	@Transient
	@Override
	@XmlTransient
	public String getElementName() {
		return getName();
	}
	@Transient
	@Override
	@XmlTransient
	public String getElementId() {
		return getId();
	}


}
