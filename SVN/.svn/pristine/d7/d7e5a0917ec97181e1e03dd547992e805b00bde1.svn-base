package com.nettom.ace.ucmdb.domain.model.network.zone;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;


@Entity
@Table(name = "AREA_LEVEL")
public class AreaLevel extends Followed implements Serializable,Comparable<AreaLevel>{

	private static final long serialVersionUID = -5571214693772726712L;
	private Integer levelNumber;
	private String name;
	
	public AreaLevel() {
	
	}
	
	public AreaLevel(Integer levelNumber, String name) {
		super();
		this.levelNumber = levelNumber;
		this.name = name;
	}
	
	@Id
	@Column(name = "ID")
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "LEVEL_NUMBER")
	public Integer getLevelNumber() {
		return levelNumber;
	}

	public void setLevelNumber(Integer levelNumber) {
		this.levelNumber = levelNumber;
	}
	
	@Column(name = "NAME")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	@Override
	public String toString() {
		return getName();
	}
	
	@Override
	public int compareTo(AreaLevel target) {
		if(target!=null && target.getLevelNumber()!=null && this.getLevelNumber()!=null)
			return this.getLevelNumber().compareTo(target.getLevelNumber());
		return 0;
	}
	
	public static Map<String,AreaLevel> getAreaLevelsById(List<AreaLevel> areaLevels){
		Map<String,AreaLevel> res = new HashMap<String,AreaLevel>();
		if(areaLevels!=null && areaLevels.size()>0){
			for (AreaLevel areaLevel : areaLevels) {
				res.put(areaLevel.getId(), areaLevel);
			}
		}
		return res;
	}
	
	public static Map<String,AreaLevel> getAreaLevelsByUpperName(List<AreaLevel> areaLevels){
		Map<String,AreaLevel> res = new HashMap<String,AreaLevel>();
		if(areaLevels!=null && areaLevels.size()>0){
			for (AreaLevel areaLevel : areaLevels) {
				res.put(areaLevel.getName().toUpperCase(), areaLevel);
			}
		}
		return res;
	}	
	
	public static Map<String,AreaLevel> getAreaLevelsByName(List<AreaLevel> areaLevels){
		Map<String,AreaLevel> res = new HashMap<String,AreaLevel>();
		if(areaLevels!=null && areaLevels.size()>0){
			for (AreaLevel areaLevel : areaLevels) {
				res.put(areaLevel.getName(), areaLevel);
			}
		}
		return res;
	}
	
	public static List<Integer> getAreaLevelsNumbers(List<AreaLevel> areaLevels){
		List<Integer> res = new ArrayList<>();
		if(areaLevels!=null && areaLevels.size()>0){
			for (AreaLevel areaLevel : areaLevels) {
				if(areaLevel.getLevelNumber()!=null)
					res.add(areaLevel.getLevelNumber());
			}
			Collections.sort(res);
		}
		return res;
	}
	
	public static Map<Integer,AreaLevel> getAreaLevelsByLevelNumber(List<AreaLevel> areaLevels){
		Map<Integer,AreaLevel> res = new HashMap<Integer,AreaLevel>();
		if(areaLevels!=null && areaLevels.size()>0){
			for (AreaLevel areaLevel : areaLevels) {
				res.put(areaLevel.getLevelNumber(), areaLevel);
			}
		}
		return res;
	}
	
	public static LinkedHashMap<Integer,String> getAreaLevelNamesByLevelNumberDesc(List<AreaLevel> areaLevels){
		LinkedHashMap<Integer,String> res = new LinkedHashMap<Integer,String>();
		if(areaLevels!=null && areaLevels.size()>0){
			Collections.sort(areaLevels, Collections.reverseOrder());
			for (AreaLevel areaLevel : areaLevels) {
				res.put(areaLevel.getLevelNumber(), areaLevel.getName());
			}
		}
		return res;
	}
	
	public static List<String> getAreaLevelNamesSortedByLevel(List<AreaLevel> areaLevels){
		List<String> res = new ArrayList<String>();
		if(areaLevels!=null && areaLevels.size()>0){
			Collections.sort(areaLevels);
			for (AreaLevel areaLevel : areaLevels) {
				res.add(areaLevel.getName());
			}
		}
		return res;
	}
	
}
