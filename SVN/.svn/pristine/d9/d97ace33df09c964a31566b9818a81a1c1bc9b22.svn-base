package com.nettom.ace.ucmdb.domain.model.network.fourg;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
@Table(name = "RADIOCHANNELBANDWIDTH")
public class RadioChannelBandwidth extends NepObject{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1866739747959170552L;
	
	 private Float channelBandwidth;
	    private String earfcn;
		// Constructors
		/** default constructor */
		public RadioChannelBandwidth() {
		}
		
		public RadioChannelBandwidth(String id) {
			this.id = id;
		}
		
		@Id
		@Column(name = "BANDWIDTHID", nullable = false)
		public String getId() {
			return this.id;
		}
		
		public void setId(String id) {
			this.id = id;
		}
		
		
		@Column(name = "CHANNELBANDWIDTHS")
		public Float getChannelBandwidth() {
			return channelBandwidth;
		}
		
		public void setChannelBandwidth(Float channelBandwidth) {
			this.channelBandwidth = channelBandwidth;
		}
		
		@Column(name = "EarfcnDataID")
		@XmlIDREF
		public String getEarfcn() {
			return earfcn;
		}

		public void setEarfcn(String earfcn) {
			this.earfcn = earfcn;
		}
		
		/*
		 * public enum RadioChannelBandwidthIndexes implements
		 * IndexableDef<RadioChannelBandwidth> {
		 * 
		 * ChannelBandwith { public Object getIndexedValue(RadioChannelBandwidth record)
		 * { return record.getChannelBandwidth(); }
		 * 
		 * @Override public String getIndexName() { return "getChannelBandwidth"; } },
		 * 
		 * 
		 * Earfcn { public Object getIndexedValue(RadioChannelBandwidth record) { return
		 * record.getEarfcn(); }
		 * 
		 * @Override public String getIndexName() { return "getEarfcn"; } } }
		 */
		

}
