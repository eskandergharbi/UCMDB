package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity
@Table(name = "PCUCARDTYPE")
public class PcuCardType extends NodeType{

	/**
	 * 
	 */
	private static final long serialVersionUID = -4603716221506363990L;
	
	// Fields
		private Long maxNbAssignedPdch;
		private Long maxNbPrpCards;
		private Long maxNbSim16KbpsGprsChannels;
		private Float maxNbSimActivePdch;
		private Float maxGprsDLTrput;
		
		// Constructors
		
		/** default constructor */
		public PcuCardType() {
		}
		
		/** minimal constructor */
		public PcuCardType(String id) {
			this.id = id;
		}
		
		// Property accessors
		@Id
		@Column(name = "PcuCardTypeID", nullable = false)
		public String getId() {
			return this.id;
		}
		
		public void setId(String id) {
			this.id = id;
		}
		
//		@ManyToOne(fetch = FetchType.LAZY)
//		@JoinColumn(name = "CatalogID")
//		@XmlIDREF
//		public NpsCatalog getCatalog() {
//			return this.catalog;
//		}
	//	
//		public void setCatalog(NpsCatalog catalog) {
//			this.catalog = catalog;
//		}
		
		@Column(name = "Name", length = 100)
		public String getName() {
			return this.name;
		}
		
		public void setName(String name) {
			this.name = name;
		}
		
		@Column(name = "MaxNbAssignedPdch")
		public Long getMaxNbAssignedPdch() {
			return maxNbAssignedPdch;
		}
		
		public void setMaxNbAssignedPdch(Long maxNbAssignedPdch) {
			this.maxNbAssignedPdch = maxNbAssignedPdch;
		}
		
		@Column(name = "MaxNbPrpCards")
		public Long getMaxNbPrpCards() {
			return maxNbPrpCards;
		}
		
		public void setMaxNbPrpCards(Long maxNbPrpCards) {
			this.maxNbPrpCards = maxNbPrpCards;
		}
		
		@Column(name = "MaxNbSim16KbpsGprsChannels")
		public Long getMaxNbSim16KbpsGprsChannels() {
			return maxNbSim16KbpsGprsChannels;
		}
		
		public void setMaxNbSim16KbpsGprsChannels(Long maxNbSim16KbpsGprsChannels) {
			this.maxNbSim16KbpsGprsChannels = maxNbSim16KbpsGprsChannels;
		}
		
		@Column(name = "MaxNbSimActivePdch")
		public Float getMaxNbSimActivePdch() {
			return maxNbSimActivePdch;
		}
		
		public void setMaxNbSimActivePdch(Float maxNbSimActivePdch) {
			this.maxNbSimActivePdch = maxNbSimActivePdch;
		}
		
		@Column(name = "MaxGprsDLTrput")
		public Float getMaxGprsDLTrput() {
			return maxGprsDLTrput;
		}
		
		public void setMaxGprsDLTrput(Float maxGprsDLTrput) {
			this.maxGprsDLTrput = maxGprsDLTrput;
		}
		

}
