package com.nettom.ace.ucmdb.domain.model.network.view;

import java.util.HashSet;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlList;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
public abstract class NetworkView extends Followed {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	public enum NetworkViewType {
		
		DEFAULT_VIEW, SDH_BACKBONE_VIEW, ACCESS_MW_VIEW, IP_VIEW, HUB_SITE_VIEW, LIST_HUB_SITE_VIEW, CUSTOM_NETWORK_VIEW, MSC_TO_MSC_VIEW, BSC_MSC_VIEW, RNC_MSC_VIEW, RNC_SGSN_VIEW, EXECUTION_STATUS_VIEW, TRLINK_VIEW, CUSTOM_FILTER_VIEW,technology, IDUS_HUB_SITE_VIEW, SITE_INTERCONNECTION_VIEW,RING_VIEW,MULTIPLE_CUSTOM_VIEW,GROUP_VIEW,ZONE_VIEW,VLAN_VIEW, HIGHER_MANAGEMENT_CONTROL_VIEW;
		
		public String toString() {
			
			switch (this)
			{
				case DEFAULT_VIEW:
					return "Default Network View";
				case SDH_BACKBONE_VIEW:
					return "SDH Backbone View";
				case ACCESS_MW_VIEW:
					return "Access MW View";
				case IP_VIEW:
					return "IP View";
				case HUB_SITE_VIEW:
					return "Hub Site View";
				case CUSTOM_NETWORK_VIEW:
					return "";
				case LIST_HUB_SITE_VIEW:
					return "List Hub Site View";
				case MSC_TO_MSC_VIEW:
					return "MSC To MSC View";
				case BSC_MSC_VIEW:
					return "BSC To MSC View";
				case RNC_MSC_VIEW:
					return "RNC To MSC View";
				case RNC_SGSN_VIEW:
					return "RNC To SGSN View";
				case EXECUTION_STATUS_VIEW:
					return "Execution Status View";
					
				case TRLINK_VIEW:
					return "Transmission Link Type View";
				case CUSTOM_FILTER_VIEW:
					return "Filter View";
				case technology:
					return "Used Technology";
				case IDUS_HUB_SITE_VIEW:
					return "Idu Hub Site View";
				case SITE_INTERCONNECTION_VIEW:
					return "Site Interconnection View";
				case RING_VIEW :
					return "Ring View";
				case MULTIPLE_CUSTOM_VIEW:
					return "Custom Views";
				case GROUP_VIEW:
					return "Group View";
				case ZONE_VIEW:
					return "Zone View";
				case VLAN_VIEW:
					return "Vlan View";
				case HIGHER_MANAGEMENT_CONTROL_VIEW:
					return "Higher Management Control View";
				default:
					return "";
			}
		}
	};
	
	private Set<NetworkViewElement> elements = new HashSet<NetworkViewElement>();
	
	private Set<LogicalViewLayer> layers = new HashSet<LogicalViewLayer>();
	
	private NetworkViewType networkViewType;
	
	private byte[] diagramData;
	
	/** Default Constructor */
	protected NetworkView() {
		super();
	}
	
	/** Minimal Constructor */
	protected NetworkView(NetworkViewType networkViewType) {
		setNetworkViewType(networkViewType);
	}
	
	// Property accessors
	@Id
	@Column(name = "NetworkViewID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "networkViewType")
	@Enumerated(EnumType.STRING)
	public NetworkViewType getNetworkViewType() {
		return networkViewType;
	}
	
	protected void setNetworkViewType(NetworkViewType networkViewType) {
		this.networkViewType = networkViewType;
	}
	
	public String toString() {
		
		return networkViewType == null ? "" : networkViewType.toString();
	}
	
	@OneToMany(fetch = FetchType.EAGER)
	@JoinColumn(name = "NetworkViewID", insertable = false, updatable = false)
	@XmlIDREF
	@XmlElement(name = "NetworkViewElement")
	@XmlList
	public Set<NetworkViewElement> getElements() {
		return elements;
	}
	
	public void setElements(Set<NetworkViewElement> pieces) {
		this.elements = pieces;
	}

	public byte[] getDiagramData() {
		return diagramData;
	}

	public void setDiagramData(byte[] diagramData) {
		this.diagramData = diagramData;
	}

	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, mappedBy="networkView")
	public Set<LogicalViewLayer> getLayers() {
		return layers;
	}

	public void setLayers(Set<LogicalViewLayer> layers) {
		this.layers = layers;
	}
	
	@Transient
	public boolean isSnapshotView(){
		//TODO
		// later on we have to use the NetworkViewType SNAPSHOT_VIEW instead of externalCode
		//externalCode is used for testing
		return getExternalCode() != null && getExternalCode().equals("SNAPSHOT");
	}
	
	public void setSnapshotView(boolean flag){
		//TODO
		// later on we have to use the NetworkViewType SNAPSHOT_VIEW instead of externalCode
		//externalCode is used for testing
		if(flag)
			setExternalCode("SNAPSHOT");
		else
			setExternalCode(null);
	}
	
	@Override
	public Object clone() {		
		NetworkView nv = (NetworkView)super.clone();
		nv.setId(null);
		
		for(NetworkViewElement nve: elements){
			nve.setId(null);
			nve.setNetworkView(this);
		}
		
		for(LogicalViewLayer lvl: layers){
			lvl.setId(null);
			lvl.setNetworkView(this);
			for(LogicalViewLayerStyle lvls: lvl.getStyles()){
				lvls.setId(null);
				lvls.setLayer(lvl);
			}
		}
		
		
		return nv;
	}
}
