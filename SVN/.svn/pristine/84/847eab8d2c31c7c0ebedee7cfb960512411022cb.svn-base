package com.nettom.ace.ucmdb.domain.model.catalog.preferences;


import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity(name = "SATELLITE_CATEGORY")
public class SatelliteCategory extends Followed {

	private static final long serialVersionUID = 6858437516720394062L;

	private String name;
	private String description;

	/**
	 * Default Constructor
	 */
	public SatelliteCategory(){

	}

	public SatelliteCategory(String id){
		this.id = id;
	}

	@Override
	@Id
	@Column(name = "ID")
	public String getId() {
		return id;
	}

	@Override
	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "NAME")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Transient
	public static Set<String> getNamesSetByUpperCase(List<SatelliteCategory> satelliteCategories){
		Set<String> satelliteCategoryNames=new HashSet<String>();
		if(satelliteCategories==null)
			return satelliteCategoryNames;
		for (SatelliteCategory satelliteCategory : satelliteCategories) {
			if(satelliteCategory.getName() != null)
				satelliteCategoryNames.add(satelliteCategory.getName().toUpperCase().trim());
		}
		return satelliteCategoryNames;
	}


	public static Map<String,SatelliteCategory> getSatelliteCategoriesById(List<SatelliteCategory> satelliteCategories){
		Map<String,SatelliteCategory> res = new HashMap<>();
		if(satelliteCategories==null)
			return res;
		for (SatelliteCategory satelliteCategory : satelliteCategories) {
			if(satelliteCategory.getId() != null)
				res.put(satelliteCategory.getId(),satelliteCategory);
		}
		return res;
	}

	public static Map<String,SatelliteCategory> getSatelliteCategoriesByUpperName(List<SatelliteCategory> satelliteCategories){
		Map<String,SatelliteCategory> res = new HashMap<>();
		if(satelliteCategories==null)
			return res;
		for (SatelliteCategory satelliteCategory : satelliteCategories) {
			if(satelliteCategory.getName() != null)
				res.put(satelliteCategory.getName().toUpperCase(),satelliteCategory);
		}
		return res;
	}

	@Transient
	public static Set<String> getIdsSet(List<SatelliteCategory> satelliteCategories){
		Set<String> satelliteCategoryIds=new HashSet<String>();
		if(satelliteCategories==null)
			return satelliteCategoryIds;
		for (SatelliteCategory satelliteCategory : satelliteCategories) {
			if(satelliteCategory.getId() != null)
				satelliteCategoryIds.add(satelliteCategory.getId());
		}
		return satelliteCategoryIds;
	}
}

