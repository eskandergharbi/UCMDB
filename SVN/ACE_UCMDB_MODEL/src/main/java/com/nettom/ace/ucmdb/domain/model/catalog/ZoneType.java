package com.nettom.ace.ucmdb.domain.model.catalog;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
@Table(name = "UCMDB_ZONETYPE_VW")
public class ZoneType extends NepObject{

	/**
	 * 
	 */
	private static final long serialVersionUID = 5189138271284280921L;
	private String name;
	
	@Id
	@Column(name = "ZONETYPEID")
	@Override
	public String getId() {
		return super.getId();
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	@Transient 
	public static Map<String,ZoneType> getZoneTypesByUpperName(Collection<ZoneType> zoneTypes){
		Map<String,ZoneType> res =new HashMap<String,ZoneType>();
		if(zoneTypes!=null){
			for (ZoneType zoneType : zoneTypes) {
				if(zoneType.getName()!=null)
				res.put(zoneType.getName().toUpperCase(), zoneType);
			}
		}
		return res;
	}
	

}
