package com.nettom.ace.ucmdb.ui.views;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.network.zone.NpsArea;
import com.vaadin.flow.component.combobox.ComboBox;

public class RegionSelectionComponent {
	private List<NpsArea> regionsByLevel;
	private ComboBox<NpsArea> region;
	private Integer level;
	private Integer index;
	private boolean isInit;

	public RegionSelectionComponent(Integer index, Integer level, String regionLbl, NpsArea selectedRegion,
			RegionsSearchForm parentForm) {
		this.index=index;
		this.level=level;
		region = new ComboBox<NpsArea>();
		region.setItems(new ArrayList<NpsArea>());
		region.addFocusListener(listener->{
			

			parentForm.onRegionSelection(level, index);
			
		});
			
			
		region.setLabel(regionLbl);
		region.addValueChangeListener(listener -> {
			
				if(!isInit)
				parentForm.onRegionChanged(this.level,this.index);
				isInit=false;
				
			});
	}

	public void clearRegion() {
		region.clear();
	}

	public List<NpsArea> getRegionsByLevel() {
		return regionsByLevel;
	}

	public void setRegionsByLevel(List<NpsArea> regionsByLevel) {
		this.regionsByLevel = regionsByLevel;
	}

	public void showRegions() {
		if (regionsByLevel != null) {
			region.setItems(regionsByLevel);
		}
	}

	/*public NpsArea getSelectedRegion() {
		return selectedRegion;
	}
	public void setSelectedRegion(NpsArea selectedRegion) {
		this.selectedRegion = selectedRegion;
		/*if(selectedRegion!=null)
			region.setValue(selectedRegion);
		else
			region.clear();
	}*/
	public NpsArea  getRegion() {
		return region.getValue();
	}
	public void setRegion(NpsArea selectedRegion,boolean isInit) {
		this.isInit = isInit;
		if(selectedRegion!=null)
		region.setValue(selectedRegion);
		else
			region.clear();
	}

	public ComboBox<NpsArea> getRegionCombo() {
		return region;
	}
}
