package com.nettom.ace.ucmdb.ui.views;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.zone.AreaLevel;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsArea;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.nettom.ace.ucmdb.ui.common.CommonForm;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.data.provider.ListDataProvider;

public class RegionsSearchForm extends CommonForm {

	private static final long serialVersionUID = 1L;
	private static final String ERROR_LOADING = getTranslation("ucmdb.view.error.while.loading");
	private LinkedHashMap<Integer, String> areasByLevelNumber;
	private ComboBox<NpsZone> cityCombo;
	private RegionSelectionComponent [] regionSelectionComponents;

	private Map<Integer, Map<String, List<NpsArea>>> childrenAreasByParentIdByLevel;
	private List<NpsArea> allAreas =Collections.emptyList();
	private Map<String, NpsArea> areasById;
	private Map<Integer, List<NpsArea>> areasByLevel;

	private Integer levelNumberCount;
	private List<NpsArea> level1Areas;
	private DataProvider<NpsZone,String> possibleCities;
	private NpsArea rootArea;
	private VerticalLayout error = new VerticalLayout();
	private Double longitude;
	private Double latitude;
	private Button detectCityBtn;
	private boolean isInit=true;
	public RegionsSearchForm(NpsZone city,Double longitude, Double latitude)  {
		getFormLayout().setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 3, LabelsPosition.TOP));
		setWidthFull();
		this.longitude=longitude;
		this.latitude=latitude;

		initData();
		initComponent(city);

	}

	private void initData() {
		try {
			// Load all areas levels
			areasByLevelNumber = AreaLevel
					.getAreaLevelNamesByLevelNumberDesc(UcmdbServices.getInstance().getAreaLevelService().findAll());
			levelNumberCount = areasByLevelNumber != null ? areasByLevelNumber.size() : null;
			// Load all areas
			allAreas = UcmdbServices.getInstance().getNpsAreaService().findAll();

		} catch (Exception e) {
			System.out.println(ERROR_LOADING + e.getMessage());

		}

		// grouping areas
		childrenAreasByParentIdByLevel = new HashMap<>();
		areasById = new HashMap<>();
		areasByLevel = new HashMap<>();
		List<NpsArea> childrenAreas;
		for (NpsArea area : allAreas) {
			areasById.put(area.getId(), area);

			if (!areasByLevel.containsKey(area.getAreaLevel()))
				areasByLevel.put(area.getAreaLevel(), new ArrayList<>());
			areasByLevel.get(area.getAreaLevel()).add(area);
		}

		for (Integer level : areasByLevel.keySet()) {
			if (level > 1) {
				for (NpsArea area : areasByLevel.get(level)) {
					childrenAreas = new ArrayList<>();
					for (NpsArea childrenArea : areasByLevel.get(level - 1)) {
						if (childrenArea.getParentAreaId() != null
								&& childrenArea.getParentAreaId().equalsIgnoreCase(area.getId()))
							childrenAreas.add(childrenArea);
					}

					if (!childrenAreasByParentIdByLevel.containsKey(level))
						childrenAreasByParentIdByLevel.put(level, new HashMap<>());

					childrenAreasByParentIdByLevel.get(level).put(area.getId(), childrenAreas);
				}
			}
		}
	}
	private void initComponent(NpsZone city) {
		cityCombo = new ComboBox<NpsZone>();
		cityCombo.setLabel(UcmdbServices.getInstance().getNepGeneralPreferencesService().getZoneLabelFromPreferences());
		cityCombo.setItemLabelGenerator(new ItemLabelGenerator<NpsZone>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(NpsZone item) {
				if (item != null && item.getName() != null)
					return item.getName();

				return "";
			}
		});
		cityCombo.setDataProvider(new ListDataProvider<>(new ArrayList<NpsZone>()));
		cityCombo.addValueChangeListener(listener->{
			onCitySelected(listener.getValue(),isInit);
			isInit=false;

		});
		regionSelectionComponents=new RegionSelectionComponent[areasByLevelNumber.size()];

		if(areasByLevelNumber!=null && !areasByLevelNumber.isEmpty()){
			for(Integer i:areasByLevelNumber.keySet()){
				regionSelectionComponents[levelNumberCount-i]= new RegionSelectionComponent(levelNumberCount-i,i,areasByLevelNumber.get(i), null, this);
			}
		}

		for (int j = 0; j < regionSelectionComponents.length; j++) {
			getFormLayout().add(regionSelectionComponents[j].getRegionCombo());
		};
		if(city!=null) {
			cityCombo.setValue(city);
		}


		cityCombo.addFocusListener(listener -> {
			error.setVisible(false);
			error.removeAll();
			onCitySelection();
		});
		List<ButtonVariant> themeVariants = new ArrayList<ButtonVariant>();
		themeVariants.add(ButtonVariant.LUMO_ERROR);
		themeVariants.add(ButtonVariant.LUMO_TERTIARY_INLINE);
		detectCityBtn = new Button();
		detectCityBtn.getElement().setProperty("title", "Detect city");
		detectCityBtn.setIcon(new IronIcon("vaadin", "search"));
		detectCityBtn.addThemeVariants(ButtonVariant.LUMO_ICON);
		detectCityBtn.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		detectCityBtn.addClickListener(listener->{
			error.setVisible(false);
			error.removeAll();
			try
			{
				NpsZone zone = UcmdbServices.getInstance().getNpsZoneService().detectZone(longitude, latitude);
				cityCombo.setValue(zone);
				onCitySelected(zone,isInit);

			}catch(UcmdbException e){
				Span errorMsg = new Span(UcmdbConstant.ERROR_SEARCH_ZONE+" "+e.getMessage());
				errorMsg.addClassName("color-red");
				error.add(errorMsg);
				error.setVisible(true);

			}
		});
		HorizontalLayout hr = new HorizontalLayout(cityCombo,detectCityBtn);
		hr.setFlexGrow(1, cityCombo);
		hr.setFlexGrow(0, detectCityBtn);
		hr.setAlignItems(Alignment.BASELINE);
		getFormLayout().add(hr);
		error.setVisible(false);
		getFormLayout().add(error,3);
	}

	public void onRegionChanged(Integer level,Integer index) {
		cityCombo.clear();
		//regionSelectionComponents[index].clearRegion();
		if(level>1){
			int i=level-1;
			while(i>=1){
				regionSelectionComponents[index+1].setRegion(null,isInit);
				i--;
				index++;
			}
		}

	}

	public void onRegionSelection(Integer targetLevel,Integer index) {
		List<NpsArea> possibleRegions=new ArrayList<>();
		if(targetLevel<levelNumberCount){
			Integer i=targetLevel+1;
			NpsArea rootArea=null;
			while(i<=levelNumberCount){
				if(regionSelectionComponents[levelNumberCount-i].getRegion()!=null){
					rootArea=regionSelectionComponents[levelNumberCount-i].getRegion();
					break;
				}
				i++;
			}

			if(rootArea==null)
				possibleRegions=areasByLevel.get(targetLevel);

			else
				possibleRegions=getLeafAreasByLevel(rootArea, targetLevel);

		}
		else{
			//for the highest level get all areas
			possibleRegions=areasByLevel.get(targetLevel);
		}
		regionSelectionComponents[index].setRegionsByLevel(possibleRegions);
		regionSelectionComponents[index].showRegions();
	}

	public List<NpsArea> getLeafAreasByLevel(NpsArea rootArea,Integer targetLevel){
		List<NpsArea> res = new ArrayList<>();
		if(rootArea.getAreaLevel()> targetLevel){
			Integer areaLevel= rootArea.getAreaLevel();
			Set<String> parentAreaIds= new HashSet<>();
			parentAreaIds.add(rootArea.getId());
			List<NpsArea> chidlAreasRes= new ArrayList<>();
			Map<String,List<NpsArea>> childAreas= new HashMap<>();

			//Loop over the parents to get All Level1 child areas
			while(areaLevel>targetLevel){
				List<NpsArea> areas= new ArrayList<>();
				childAreas=childrenAreasByParentIdByLevel.get(areaLevel);
				if(childAreas!=null && !parentAreaIds.isEmpty()){
					for (String parentAreaId : parentAreaIds) {
						if(childAreas.containsKey(parentAreaId)){
							areas.addAll(childAreas.get(parentAreaId));
						}
					}
					parentAreaIds.clear();
				}
				for (NpsArea npsArea : areas) {
					if(npsArea.getAreaLevel()>targetLevel){
						parentAreaIds.add(npsArea.getId());
					}else
						chidlAreasRes.add(npsArea);
				}
				areaLevel--;
			}
			res.addAll(chidlAreasRes);
		}else{
			res.add(rootArea);
		}
		return res;
	}


	public void onCitySelection() {
		level1Areas=new ArrayList<>();
		Integer i=1;
		rootArea=null;

		while(i<=levelNumberCount){
			if(regionSelectionComponents[levelNumberCount-i].getRegion()!=null){
				rootArea=regionSelectionComponents[levelNumberCount-i].getRegion();
				break;
			}
			i++;
		}

		if(rootArea==null)
			try {
				possibleCities=UcmdbServices.getInstance().getUcmdbDataProvider().fetchNpsZonesWithoutZonesCategory();
			} catch (Exception e) {
				System.out.println(e.getMessage());
			}
		else{
			level1Areas=getLeafAreasByLevel(rootArea, 1);
			Set<String> areaIds=new HashSet<>();
			for(NpsArea area:level1Areas)
				areaIds.add(area.getId());

			try {
				possibleCities=UcmdbServices.getInstance().getUcmdbDataProvider().fetchNpsZone(areaIds);
			} catch (Exception e) {
				System.out.println(e.getMessage());
			}

		}





		cityCombo.setDataProvider(possibleCities);
	}

	public RegionSelectionComponent[] getRegionSelectionComponents() {
		return regionSelectionComponents;
	}

	public String getRegionNameByLevel(Integer areaLevel) {
		if(areaLevel!=null){
			int cmpIndex= regionSelectionComponents.length-areaLevel;
			if(cmpIndex >=0 && cmpIndex<regionSelectionComponents.length){
				return regionSelectionComponents[cmpIndex].getRegion()!=null?regionSelectionComponents[cmpIndex].getRegion().getName():null;
			}
		}
		return null;
	}
	public void onCitySelected(NpsZone selectedCity,boolean isInit) {
		if(selectedCity!=null && levelNumberCount!=null && levelNumberCount>1){
			NpsArea selectedRegion=null;
			if(selectedCity.getArea()!=null)
				selectedRegion=areasById.get(selectedCity.getArea());
			regionSelectionComponents[levelNumberCount-1].setRegion(selectedRegion,isInit);

			for(Integer i=2;i<=levelNumberCount;i++){
				if(selectedRegion != null)
				{
					String parentRegionId = selectedRegion.getParentAreaId();
					selectedRegion = areasById.get(parentRegionId);
					regionSelectionComponents[levelNumberCount - i].setRegion(selectedRegion,isInit);
				}
			}
		}

	}

	public Button getDetectCityBtn() {
		return detectCityBtn;
	}

	public VerticalLayout getError() {
		return error;
	}

	public ComboBox<NpsZone> getCityCombo() {
		return cityCombo;
	}
}
