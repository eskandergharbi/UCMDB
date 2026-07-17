package com.nettom.ace.ucmdb.ui.gis;

import java.util.List;

import org.springframework.beans.factory.ObjectProvider;

import com.nettom.ace.gis.ui.googlemap.config.GoogleMapConfiguration;
import com.nettom.ace.gis.ui.googlemap.vaadin.data.LayerUIDefinition;

public class GisContext {

	private final ObjectProvider<GoogleMapConfiguration> mapConfigProvider;
	private final ObjectProvider<List<LayerUIDefinition>> layersProvider;

	private GoogleMapConfiguration mapConfig; // cached per view
	private List<LayerUIDefinition> layers; // cached per view

	public GisContext(ObjectProvider<GoogleMapConfiguration> mapConfigProvider,
			ObjectProvider<List<LayerUIDefinition>> layersProvider) {
		this.mapConfigProvider = mapConfigProvider;
		this.layersProvider = layersProvider;
	}

	public GoogleMapConfiguration getMapConfig() {
		if (mapConfig == null) {
			mapConfig = mapConfigProvider.getObject();
		}
		return mapConfig;
	}

	public List<LayerUIDefinition> getLayers() {
		if (layers == null) {
			layers = layersProvider.getObject(); // will create prototypes that compose ACE_LAYERS
		}
		return layers;
	}
}
