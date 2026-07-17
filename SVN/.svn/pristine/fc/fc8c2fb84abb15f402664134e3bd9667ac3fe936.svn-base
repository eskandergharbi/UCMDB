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
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.NepObject;




@Entity
@Table(name = "LOGICAL_VIEW_LAYER")
public class LogicalViewLayer extends NepObject {
	private static final long serialVersionUID = 3442443242757365778L;

	public enum LayerType {
		OrganizationLayer, TelecomNode, LinkLayer, LeasedLineLink("Leased Line Layer"), InternalLink("Internal Link Layer"), MwLink("MW Link Layer"), WdmLink(
				"Wdm Link Layer"), EthernetLink("Ethernet Link Layer"), SdhLink("SDH Link Layer"), TranmissionLink("Transmission Link"), Level3Link("L3 Link Layer"), VpnLayer, RanLayer, TunnelLayer, LambdaRouteLayer, LambdaServiceLayer, ConceptualLayer, OspLayer;

		String caption = "";

		private LayerType() {
			this("");
		}

		private LayerType(String caption) {
			this.caption = caption;
		}

		@Override
		public String toString() {
			if (caption != null && !caption.isEmpty())
				return caption;

			return super.toString();
		}
	}

	private String name;
	private LayerType layerType;
	private boolean visible = true;
	private boolean condensed;
	private boolean condensedPhysical;
	private boolean labelVisible;
	private String nepStatus;
	
	private NetworkView networkView;

	private Set<LogicalViewLayerStyle> styles = new HashSet<LogicalViewLayerStyle>();

	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return this.id;
	}

	@Column(name = "LAYER_NAME")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "VISIBLE")
	public boolean isVisible() {
		return visible;
	}

	public void setVisible(boolean visible) {
		this.visible = visible;
	}

	public void setLayerType(LayerType layerType) {
		this.layerType = layerType;
	}

	@Column(name = "LAYER_TYPE")
	@Enumerated(EnumType.STRING)
	public LayerType getLayerType() {
		return layerType;
	}

	@Column(name = "CONDENSED")
	public boolean isCondensed() {
		return condensed;
	}

	public void setCondensed(boolean condensed) {
		this.condensed = condensed;
	}

	@Column(name = "LABEL_VISIBLE")
	public boolean isLabelVisible() {
		return labelVisible;
	}

	public void setLabelVisible(boolean labelVisible) {
		this.labelVisible = labelVisible;
	}
	
	@Column(name = "NEP_STATUS")
	public String getNepStatus() {
		return nepStatus;
	}
	
	public void setNepStatus(String nepStatus) {
		this.nepStatus = nepStatus;
	}

	public boolean equals(Object layer) {
		if (layer instanceof LogicalViewLayer) {
			LogicalViewLayer logicalViewLayer = (LogicalViewLayer) layer;
			return this.name.equals(logicalViewLayer.getName());
		}
		else
			return false;
	}

	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, mappedBy = "layer")
	public Set<LogicalViewLayerStyle> getStyles() {
		return styles;
	}

	public void setStyles(Set<LogicalViewLayerStyle> styles) {
		this.styles = styles;
	}

	public void copy(LogicalViewLayer other) {
		this.setName(other.getName());
		this.setLayerType(other.getLayerType());
		this.setVisible(other.isVisible());
		this.setLabelVisible(other.isLabelVisible());
		this.setCondensed(other.isCondensed());
		this.setCondensedPhysical(other.isCondensedPhysical());
		this.styles.clear();
		this.styles.addAll(other.getStyles());
		this.setNepStatus(other.getNepStatus());

	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "NETWORK_VIEW_ID", referencedColumnName = "NetworkViewID")
	public NetworkView getNetworkView() {
		return networkView;
	}

	public void setNetworkView(NetworkView networkView) {
		this.networkView = networkView;
	}

	@Column(name = "CONDENSED_PHYSICAL")
	public boolean isCondensedPhysical() {
		return condensedPhysical;
	}

	public void setCondensedPhysical(boolean condensedPhysical) {
		this.condensedPhysical = condensedPhysical;
	}
	
	
	
	
}

